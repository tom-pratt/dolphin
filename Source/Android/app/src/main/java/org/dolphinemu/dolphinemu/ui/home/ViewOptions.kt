// SPDX-License-Identifier: GPL-2.0-or-later

package org.dolphinemu.dolphinemu.ui.home

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.dolphinemu.dolphinemu.features.settings.model.BooleanSetting
import org.dolphinemu.dolphinemu.features.settings.model.NativeConfig
import org.dolphinemu.dolphinemu.ui.components.FloatingNavigationBarStyle

sealed class NavigationPosition {
    data object Bottom : NavigationPosition()

    data class Side(val edge: Edge) : NavigationPosition()

    enum class Edge { Start, End }
}

enum class NavigationSize {
    Small,
    SmallCompact,
    Large,
    LargeCompact,
}

data class ViewOptions(
    val navigationPosition: NavigationPosition,
    val navigationSize: NavigationSize,
    val navigationStyle: FloatingNavigationBarStyle,
    val showTopBarMoreAction: Boolean,
    val showTitles: Boolean,
)

object ViewOptionsStore {
    private val _options = MutableStateFlow(
        ViewOptions(
            navigationPosition =
//                NavigationPosition.Side(NavigationPosition.Edge.End),
                NavigationPosition.Bottom,
            navigationSize = NavigationSize.Small,
            navigationStyle = FloatingNavigationBarStyle.Separated,
            showTopBarMoreAction = false,
            showTitles = BooleanSetting.MAIN_SHOW_GAME_TITLES.boolean,
        )
    )
    val options = _options.asStateFlow()

    fun setShowTitles(showTitles: Boolean) {
        BooleanSetting.MAIN_SHOW_GAME_TITLES.setBoolean(NativeConfig.LAYER_BASE, showTitles)
        _options.update { it.copy(showTitles = showTitles) }
    }
}
