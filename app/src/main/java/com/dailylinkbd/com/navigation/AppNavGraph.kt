import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dailylinkbd.com.ui_views.screens.HomeScreen
import com.dailylinkbd.com.ui_views.screens.LinkListScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

    }
}

@Composable
fun GovtLinksApp(
    modifier: Modifier
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(
                modifier = modifier,
                onCategoryClick = { category ->
                    navController.navigate("links/$category")
                }
            )
        }

        composable("links/{category}") { backStackEntry ->

            val category = backStackEntry.arguments?.getString("category") ?: ""

            LinkListScreen(
                modifier = modifier,
                category = category
            )
        }
    }
}

