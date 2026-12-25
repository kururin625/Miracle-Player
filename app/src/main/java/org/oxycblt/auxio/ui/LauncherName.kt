/*
 * Copyright (c) 2026 Auxio Project
 * LauncherName.kt is part of Auxio.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
 
package org.oxycblt.auxio.ui

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

object LauncherName {
    fun apply(context: Context, useMusicPlayerName: Boolean) {
        val pm = context.packageManager
        val default = ComponentName(context, "org.oxycblt.auxio.LauncherDefault")
        val musicPlayer = ComponentName(context, "org.oxycblt.auxio.LauncherMusicPlayer")

        val (on, off) = if (useMusicPlayerName) musicPlayer to default else default to musicPlayer

        pm.setComponentEnabledSetting(
            on,
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP,
        )
        pm.setComponentEnabledSetting(
            off,
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP,
        )
    }
}
