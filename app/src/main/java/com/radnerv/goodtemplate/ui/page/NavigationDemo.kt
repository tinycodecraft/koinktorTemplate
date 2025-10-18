package com.radnerv.goodtemplate.ui.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.radnerv.goodtemplate.ui.components.ShowPost
import com.radnerv.goodtemplate.ui.model.ScreenA
import com.radnerv.goodtemplate.ui.model.ScreenB
import com.radnerv.goodtemplate.ui.modelw.AuthViewModel
import com.radnerv.goodtemplate.ui.theme.spacing
import io.ktor.http.parametersOf
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun NavigationDemo(nav: NavHostController,defaultPage: Any ){
    NavHost(
        navController = nav,
        startDestination = defaultPage
    ) {
        composable<ScreenA> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(onClick = {
                    nav.navigate(
                        ScreenB(
                            key =1,
                            name = null,
                            age = 25
                        )
                    )
                }) {
                    Text(text = "Go to screen B")
                }
            }
        }
        composable<ScreenB> {
            val args = it.toRoute<ScreenB>()
            val viewmodel = koinViewModel<AuthViewModel> { parametersOf(args.key) }
            val stateOfScreenB by viewmodel.uiState.collectAsStateWithLifecycle()
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                if(stateOfScreenB.isLoading)
                {
                    Box(
                        Modifier.padding(innerPadding).fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }

                }
                else {
                    Column(
                        modifier = Modifier.padding(innerPadding).fillMaxSize(),
                        verticalArrangement = Arrangement.Top,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "${stateOfScreenB.data}, ${args.age} years old")



                        LazyVerticalGrid(
                            columns = GridCells.Adaptive(minSize = 400.dp),
                            modifier = Modifier,
                            contentPadding = PaddingValues(MaterialTheme.spacing.medium),
                            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.medium),
                            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.medium)

                        ) {

                            items(items= stateOfScreenB.posts) {
                                    post->
                                ShowPost(modifier = Modifier,post=post)
                            }

                        }
                    }

                }

            }


        }
    }
}


