package com.abapp.futurecode.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.abapp.futurecode.R
import com.abapp.futurecode.ui.components.BannerMessage
import com.abapp.futurecode.ui.components.SearchBarField
import com.abapp.futurecode.ui.components.ShimmerList
import com.abapp.futurecode.ui.components.UserCard
import com.abapp.futurecode.viewmodel.UserViewModel



@Composable
fun UserListScreen(
    viewModel: UserViewModel,
) {

    val uiState by viewModel.uiState.collectAsState()



    //load list
    LaunchedEffect(Unit) {
        viewModel.refresh()
    }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = stringResource(id = R.string.user_list_title),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )


        //search box
        SearchBarField(
            value = uiState.query,
            onValueChange = { viewModel.setQuery(it) },
            placeholder = stringResource(id = R.string.search_hint)
        )


        //if offline show text
        if (uiState.isOffline) {
            BannerMessage(
                text = stringResource(id = R.string.offline_banner),
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurface
            )
        }

        //show error
        uiState.errorMessage?.let { message ->
            BannerMessage(
                text = message,
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer
            )
        }



        //show list
        if (uiState.isLoading) {
            ShimmerList(items = 5)
        }

        else {

            //if list empty
            if (uiState.users.isEmpty()) {

                Spacer(modifier = Modifier.padding(top = 24.dp))

                Text(
                    text = stringResource(id = R.string.empty_state),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            //show list in lazy column
            else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.users) { user ->
                        UserCard(
                            user = user,
                            onClick = {
                                //call back
                            }
                        )
                    }
                }
            }
        }
    }
}
