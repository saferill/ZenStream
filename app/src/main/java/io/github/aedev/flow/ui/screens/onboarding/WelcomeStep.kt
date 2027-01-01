@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package io.github.aedev.flow.ui.screens.onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.SlowMotionVideo
import androidx.compose.material.icons.outlined.SmartDisplay
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.graphics.shapes.RoundedPolygon
import io.github.aedev.flow.R
import io.github.aedev.flow.ui.components.shared.FlowLogo
import io.github.aedev.flow.ui.components.shared.FlowPopIn

internal val HeroStageSize = 300.dp
private val SatelliteIconSize = 24.dp
private val BrandLogoWidth = 26.dp
private val StageTopPadding = 24.dp
private val TextSpacing = 10.dp
private val BrandSpacing = 8.dp

private class Satellite(
    val shape: RoundedPolygon,
    val icon: ImageVector,
    val size: Dp,
    val offset: DpOffset,
)

private val Satellites =
    listOf(
        Satellite(MaterialShapes.Circle, Icons.Outlined.MusicNote, 56.dp, DpOffset((-112).dp, (-88).dp)),
        Satellite(MaterialShapes.Circle, Icons.Outlined.SmartDisplay, 52.dp, DpOffset(112.dp, (-96).dp)),
        Satellite(MaterialShapes.Circle, Icons.Outlined.SlowMotionVideo, 56.dp, DpOffset(114.dp, 92.dp)),
    )

@Composable
internal fun WelcomeStep(
    hero: HeroSlot,
    contentPadding: PaddingValues,
) {
    val primary = MaterialTheme.colorScheme.primary
    val outline = MaterialTheme.colorScheme.outline
    BookendLayout(
        contentPadding = contentPadding,
        stage = {
            // Concentric Zen ripple rings behind the hero emblem
            Box(
                Modifier
                    .size(292.dp)
                    .border(1.dp, primary.copy(alpha = 0.12f), CircleShape),
            )
            Box(
                Modifier
                    .size(254.dp)
                    .border(1.dp, primary.copy(alpha = 0.24f), CircleShape),
            )
            hero(HeroLarge)
            Satellites.forEachIndexed { index, satellite ->
                FlowPopIn(index + 1, Modifier.offset(satellite.offset.x, satellite.offset.y)) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, outline.copy(alpha = 0.55f)),
                        shadowElevation = 2.dp,
                        modifier = Modifier.size(satellite.size),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                satellite.icon,
                                contentDescription = null,
                                tint = primary,
                                modifier = Modifier.size(SatelliteIconSize),
                            )
                        }
                    }
                }
            }
        },
    ) {
        Surface(
            shape = CircleShape,
            color = primary.copy(alpha = 0.12f),
            border = BorderStroke(1.dp, primary.copy(alpha = 0.28f)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(BrandSpacing),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FlowLogo(Modifier.width(BrandLogoWidth))
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleMedium,
                    color = primary,
                )
            }
        }
        Text(
            text = stringResource(R.string.onboarding_welcome_title),
            style = MaterialTheme.typography.displaySmallEmphasized,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = stringResource(R.string.onboarding_welcome_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/**
 * The Welcome and Ready layout: a stage for the large hero at the top and the text at the bottom,
 * within thumb reach. It scrolls instead of overlapping when the window is short.
 */
@Composable
internal fun BookendLayout(
    contentPadding: PaddingValues,
    stage: @Composable () -> Unit,
    text: @Composable () -> Unit,
) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .verticalScroll(rememberScrollState())
                    .heightIn(min = maxHeight)
                    .padding(contentPadding),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().padding(top = StageTopPadding),
                contentAlignment = Alignment.Center,
            ) {
                Box(Modifier.size(HeroStageSize), contentAlignment = Alignment.Center) { stage() }
            }
            Column(verticalArrangement = Arrangement.spacedBy(TextSpacing)) { text() }
        }
    }
}
