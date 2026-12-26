/*
 * Copyright (c) 2026 Auxio Project
 * VolumeGuard.kt is part of Auxio.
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
 
package org.oxycblt.auxio.playback.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioManager
import android.os.Handler
import android.os.Looper
import androidx.core.content.ContextCompat
import androidx.media3.common.Player
import androidx.preference.PreferenceManager
import org.oxycblt.auxio.R
import org.oxycblt.auxio.util.getSystemServiceCompat
import timber.log.Timber as L

class VolumeGuard(private val context: Context, private val player: Player) :
    BroadcastReceiver(), Player.Listener {
    private val audioManager = context.getSystemServiceCompat(AudioManager::class)

    private var pausedByVolume = false

    private val handler = Handler(Looper.getMainLooper())

    private val resume = Runnable {
        if (pausedByVolume && !isMuted()) {
            pausedByVolume = false
            player.play()
        }
    }

    private fun isMuted(): Boolean = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC) == 0

    private fun isOn(key: Int): Boolean =
        PreferenceManager.getDefaultSharedPreferences(context)
            .getBoolean(context.getString(key), false)

    fun attach() {
        ContextCompat.registerReceiver(
            context,
            this,
            IntentFilter("android.media.VOLUME_CHANGED_ACTION"),
            ContextCompat.RECEIVER_NOT_EXPORTED,
        )
        player.addListener(this)
    }

    fun release() {
        handler.removeCallbacks(resume)
        player.removeListener(this)
        context.unregisterReceiver(this)
    }

    override fun onReceive(context: Context, intent: Intent) {
        L.d("Volume changed, muted = ${isMuted()}")
        if (isOn(R.string.set_key_volume_pause) && isMuted() && player.playWhenReady) {
            pausedByVolume = true
            player.pause()
        } else if (!isMuted() && pausedByVolume) {
            handler.removeCallbacks(resume)
            handler.postDelayed(resume, 500)
        }
    }

    override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
        if (playWhenReady) pausedByVolume = false
    }
}
