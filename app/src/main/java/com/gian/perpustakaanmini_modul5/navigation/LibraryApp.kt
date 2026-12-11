package com.gian.perpustakaanmini_modul5.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gian.perpustakaanmini_modul5.data.BookRepository
import com.gian.perpustakaanmini_modul5.data.local.LibraryDatabase
import com.gian.perpustakaanmini_modul5.ui.theme.BookDetailScreen
import com.gian.perpustakaanmini_modul5.ui.theme.BookFormScreen
import com.gian.perpustakaanmini_modul5.ui.theme.BookListScreen
import com.gian.perpustakaanmini_modul5.ui.theme.FavoritesScreen
import com.gian.perpustakaanmini_modul5.ui.theme.HomeScreen
import com.gian.perpustakaanmini_modul5.viewmodel.LibraryViewModel
import com.gian.perpustakaanmini_modul5.viewmodel.LibraryViewModelFactory

private const val HOME = "home"
private const val CATALOG = "catalog"
private const val FAVORITES = "favorites"
private const val DETAIL = "detail/{bookId}"
private const val FORM = "form?bookId={bookId}"

private data class MainTab(val route: String, val label: String, val marker: String)

private val mainTabs = listOf(
    MainTab(HOME, "Beranda", "B"),
    MainTab(CATALOG, "Katalog", "K"),
    MainTab(FAVORITES, "Favorit", "F")
)

@Composable
fun LibraryApp() {
    val appContext = LocalContext.current.applicationContext
    val repository = BookRepository(LibraryDatabase.getInstance(appContext).bookDao())
    val vm: LibraryViewModel = viewModel(factory = LibraryViewModelFactory(repository))
    val state by vm.uiState.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    MaterialTheme {
        Scaffold(bottomBar = {
            if (mainTabs.any { it.route == currentRoute }) {
                NavigationBar {
                    mainTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = { navigateToTab(tab.route) },
                            icon = { Text(tab.marker) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = HOME,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(HOME) {
                    HomeScreen(
                        totalBooks = state.books.size,
                        totalFavorites = state.favoriteBooks.size,
                        onOpenCatalog = { navigateToTab(CATALOG) },
                        onAddBook = { navController.navigate("form") },
                        onSeedDemo = { vm.loadDemoBooks() }
                    )
                }

                composable(CATALOG) {
                    BookListScreen(
                        books = state.visibleBooks,
                        searchQuery = state.searchQuery,
                        favoriteIds = state.favoriteIds,
                        onQueryChange = vm::updateSearchQuery,
                        onBookClick = { id -> navController.navigate("detail/$id") },
                        onToggleFavorite = vm::toggleFavorite,
                        onAddBook = { navController.navigate("form") }
                    )
                }

                composable(FAVORITES) {
                    FavoritesScreen(
                        favoriteBooks = state.favoriteBooks,
                        onBookClick = { id -> navController.navigate("detail/$id") },
                        onRemoveFavorite = vm::toggleFavorite
                    )
                }

                composable(
                    route = DETAIL,
                    arguments = listOf(navArgument("bookId") { type = NavType.StringType })
                ) { entry ->
                    val id = entry.arguments?.getString("bookId")
                    val book = state.books.firstOrNull { it.id == id }
                    BookDetailScreen(
                        book = book,
                        isFavorite = book != null && book.id in state.favoriteIds,
                        onBack = { navController.popBackStack() },
                        onEdit = { id -> navController.navigate("form?bookId=$id") },
                        onDelete = { id -> vm.deleteBook(id); navController.popBackStack() },
                        onToggleFavorite = vm::toggleFavorite
                    )
                }

                composable(
                    route = FORM,
                    arguments = listOf(navArgument("bookId") {
                        type = NavType.StringType
                        nullable = true
                    })
                ) { entry ->
                    val id = entry.arguments?.getString("bookId")
                    val selected = state.books.firstOrNull { it.id == id }
                    if (selected != null && !state.isLoading) {
                        BookFormScreen(
                            book = selected,
                            onSave = { vm.saveBook(it); navController.popBackStack() },
                            onCancel = { navController.popBackStack() }
                        )
                    } else {
                        BookFormScreen(
                            book = null,
                            onSave = { vm.saveBook(it); navController.popBackStack() },
                            onCancel = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
