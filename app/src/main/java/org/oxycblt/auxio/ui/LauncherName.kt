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