package com.example.project.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.SaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.project.ui.component.FloatingBottomBar
import com.example.project.ui.navigation.Route
import com.example.project.ui.navigation.rememberEntryProvider
import com.example.project.ui.theme.ExampleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val backStack by mainViewModel.backStack.collectAsStateWithLifecycle()

            ExampleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    val entryProvider = rememberEntryProvider(mainViewModel)
                    val saveableStateHolder = rememberSaveableStateHolder()

                    val currentRoute = backStack.lastOrNull() as? Route

                    val showBottomBar = remember(currentRoute) {
                        currentRoute is Route.Home || currentRoute is Route.Screen1 ||
                                currentRoute is Route.Screen2 || currentRoute is Route.Screen3
                    }

                    Box(modifier = Modifier.fillMaxSize()) {
                        if (backStack.isNotEmpty()) {
                            NavDisplay(
                                backStack = backStack,
                                onBack = { mainViewModel.goBack() },
                                entryDecorators = listOf(
                                    remember(saveableStateHolder) {
                                        SaveableStateHolderNavEntryDecorator(saveableStateHolder)
                                    },
                                    rememberViewModelStoreNavEntryDecorator(),
                                ),
                                entryProvider = entryProvider,
                            )
                        }

                        if (showBottomBar) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                            ) {
                                FloatingBottomBar(
                                    currentRoute = currentRoute,
                                    onNavigate = { targetRoute ->
                                        mainViewModel.navigateTo(targetRoute)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}