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
import androidx.preference.PreferenceManager
import org.oxycblt.auxio.R

object LauncherName {
    fun apply(context: Context, useMusicPlayerName: Boolean, useMonoIcon: Boolean) {

        val pm = context.packageManager

        val wanted =
            when {
                useMusicPlayerName && useMonoIcon -> "LauncherMusicPlayerMono"
                useMusicPlayerName -> "LauncherMusicPlayer"
                useMonoIcon -> "LauncherDefaultMono"
                else -> "LauncherDefault"
            }

        val doors =
            listOf(
                "LauncherDefault",
                "LauncherMusicPlayer",
                "LauncherDefaultMono",
                "LauncherMusicPlayerMono",
            )

        // Switch the wanted door on first so the app never has no door at all.
        pm.setComponentEnabledSetting(
            ComponentName(context, "org.oxycblt.auxio.$wanted"),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP,
        )

        for (door in doors) {
            if (door != wanted) {
                pm.setComponentEnabledSetting(
                    ComponentName(context, "org.oxycblt.auxio.$door"),
                    PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                    PackageManager.DONT_KILL_APP,
                )
            }
        }
    }

    fun saved(context: Context, key: Int): Boolean =
        PreferenceManager.getDefaultSharedPreferences(context)
            .getBoolean(context.getString(key), false)

    fun appName(context: Context): String =
        if (saved(context, R.string.set_key_music_player_name))
            context.getString(R.string.info_app_name_generic)
        else context.getString(R.string.info_app_name)
}
