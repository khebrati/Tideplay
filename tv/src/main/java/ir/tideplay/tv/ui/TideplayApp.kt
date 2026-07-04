/*
 * Copyright 2024 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package ir.tideplay.tv.ui

import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.tv.material3.DrawerValue
import androidx.tv.material3.Icon
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.NavigationDrawer
import androidx.tv.material3.NavigationDrawerItem
import androidx.tv.material3.Text
import ir.tideplay.tv.R
import ir.tideplay.tv.ui.discover.DiscoverScreen
import ir.tideplay.tv.ui.episode.EpisodeScreen
import ir.tideplay.tv.ui.library.LibraryScreen
import ir.tideplay.tv.ui.player.PlayerScreen
import ir.tideplay.tv.ui.podcast.PodcastDetailsScreen
import ir.tideplay.tv.ui.profile.ProfileScreen
import ir.tideplay.tv.ui.search.SearchScreen
import ir.tideplay.tv.ui.settings.SettingsScreen
import ir.tideplay.tv.ui.theme.TideplayAppDefaults

@Composable
fun TideplayApp(TideplayAppState: TideplayAppState = rememberTideplayAppState()) {
    Route(TideplayAppState = TideplayAppState)
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
private fun GlobalNavigationContainer(
    TideplayAppState: TideplayAppState,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val (discover, library) = remember { FocusRequester.createRefs() }
    val currentRoute
        by TideplayAppState.currentRouteFlow.collectAsStateWithLifecycle(initialValue = null)

    NavigationDrawer(
        drawerContent = {
            val isClosed = it == DrawerValue.Closed
            Column(
                modifier = Modifier
                    .padding(TideplayAppDefaults.overScanMargin.drawer.intoPaddingValues())
                    .focusProperties {
                        enter = {
                            when (currentRoute) {
                                Screen.Discover.route -> discover
                                Screen.Library.route -> library
                                else -> FocusRequester.Default
                            }
                        }
                    }
                    .focusGroup(),
            ) {
                NavigationDrawerItem(
                    selected = isClosed && currentRoute == Screen.Profile.route,
                    onClick = TideplayAppState::navigateToProfile,
                    leadingContent = { Icon(painterResource(id = R.drawable.ic_person), contentDescription = null) },
                ) {
                    Column {
                        Text(text = "Name")
                        Text(
                            text = "Switch Account",
                            style = MaterialTheme.typography.labelSmall,
                        )
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                NavigationDrawerItem(
                    selected = isClosed && currentRoute == Screen.Search.route,
                    onClick = TideplayAppState::navigateToSearch,
                    leadingContent = {
                        Icon(
                            painterResource(id = R.drawable.ic_search),
                            contentDescription = null,
                        )
                    },
                ) {
                    Text(text = "Search")
                }
                NavigationDrawerItem(
                    selected = isClosed && currentRoute == Screen.Discover.route,
                    onClick = TideplayAppState::navigateToDiscover,
                    leadingContent = {
                        Icon(
                            painterResource(id = R.drawable.ic_home),
                            contentDescription = null,
                        )
                    },
                    modifier = Modifier.focusRequester(discover),
                ) {
                    Text(text = "Discover")
                }
                NavigationDrawerItem(
                    selected = isClosed && currentRoute == Screen.Library.route,
                    onClick = TideplayAppState::navigateToLibrary,
                    leadingContent = {
                        Icon(
                            painterResource(id = R.drawable.ic_video_library),
                            contentDescription = null,
                        )
                    },
                    modifier = Modifier.focusRequester(library),
                ) {
                    Text(text = "Library")
                }
                Spacer(modifier = Modifier.weight(1f))
                NavigationDrawerItem(
                    selected = isClosed && currentRoute == Screen.Settings.route,
                    onClick = TideplayAppState::navigateToSettings,
                    leadingContent = { Icon(painterResource(id = R.drawable.ic_settings), contentDescription = null) },
                ) {
                    Text(text = "Settings")
                }
            }
        },
        content = content,
        modifier = modifier,
    )
}

@Composable
private fun Route(TideplayAppState: TideplayAppState) {
    NavHost(navController = TideplayAppState.navHostController, Screen.Discover.route) {
        composable(Screen.Discover.route) {
            GlobalNavigationContainer(TideplayAppState = TideplayAppState) {
                DiscoverScreen(
                    showPodcastDetails = {
                        TideplayAppState.showPodcastDetails(it.uri)
                    },
                    playEpisode = {
                        TideplayAppState.playEpisode()
                    },
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }

        composable(Screen.Library.route) {
            GlobalNavigationContainer(TideplayAppState = TideplayAppState) {
                LibraryScreen(
                    navigateToDiscover = TideplayAppState::navigateToDiscover,
                    showPodcastDetails = {
                        TideplayAppState.showPodcastDetails(it.uri)
                    },
                    playEpisode = {
                        TideplayAppState.playEpisode()
                    },
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }

        composable(Screen.Search.route) {
            SearchScreen(
                onPodcastSelected = {
                    TideplayAppState.showPodcastDetails(it.uri)
                },
                modifier = Modifier
                    .padding(TideplayAppDefaults.overScanMargin.default.intoPaddingValues())
                    .fillMaxSize(),
            )
        }

        composable(Screen.Podcast.route) {
            PodcastDetailsScreen(
                backToHomeScreen = TideplayAppState::navigateToDiscover,
                playEpisode = {
                    TideplayAppState.playEpisode()
                },
                showEpisodeDetails = { TideplayAppState.showEpisodeDetails(it.uri) },
                modifier = Modifier
                    .padding(TideplayAppDefaults.overScanMargin.podcast.intoPaddingValues())
                    .fillMaxSize(),
            )
        }

        composable(Screen.Episode.route) {
            EpisodeScreen(
                playEpisode = {
                    TideplayAppState.playEpisode()
                },
                backToHome = TideplayAppState::backToHome,
            )
        }

        composable(Screen.Player.route) {
            PlayerScreen(
                backToHome = TideplayAppState::backToHome,
                modifier = Modifier.fillMaxSize(),
                showDetails = TideplayAppState::showEpisodeDetails,
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(TideplayAppDefaults.overScanMargin.default.intoPaddingValues()),
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(TideplayAppDefaults.overScanMargin.default.intoPaddingValues()),
            )
        }
    }
}
