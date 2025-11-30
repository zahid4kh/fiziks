package ui.screens

import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.dp
import theme.getJetbrainsMonoFamily

@Composable
fun HomeScreen(
    onNavigateToCurrent: () -> Unit,
    onNavigateToVoltage: () -> Unit,
    onNavigateToResistance: () -> Unit,
    onNavigateToPower: () -> Unit
){
    val gridState = rememberLazyGridState()
    LazyVerticalGrid(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(10.dp),
        columns = GridCells.Adaptive(200.dp),
        state = gridState,
        verticalArrangement = Arrangement.spacedBy(5.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ){
        item {
            OutlinedCard(
                modifier = Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .clickable(onClick = { onNavigateToCurrent() })
                    .pointerHoverIcon(PointerIcon.Hand)
                    .animateItem(placementSpec = spring())
            ) {
                Text(
                    text = "Current",
                    fontFamily = getJetbrainsMonoFamily(),
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        item {
            OutlinedCard(
                modifier = Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .clickable(onClick = { onNavigateToVoltage() })
                    .pointerHoverIcon(PointerIcon.Hand)
                    .animateItem(placementSpec = spring())
            ) {
                Text(
                    text = "Voltage",
                    fontFamily = getJetbrainsMonoFamily(),
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        item {
            OutlinedCard(
                modifier = Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .clickable(onClick = { onNavigateToPower() })
                    .pointerHoverIcon(PointerIcon.Hand)
                    .animateItem(placementSpec = spring())
            ) {
                Text(
                    text = "Power",
                    fontFamily = getJetbrainsMonoFamily(),
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        item {
            OutlinedCard(
                modifier = Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .clickable(onClick = { onNavigateToResistance() })
                    .pointerHoverIcon(PointerIcon.Hand)
                    .animateItem(placementSpec = spring())
            ) {
                Text(
                    text = "Resistance",
                    fontFamily = getJetbrainsMonoFamily(),
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}