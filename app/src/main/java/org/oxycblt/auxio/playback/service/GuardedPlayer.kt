/*
 * Copyright (c) 2026 Auxio Project
 * GuardedPlayer.kt is part of Auxio.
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

import android.content.Context
import android.media.AudioManager
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.preference.PreferenceManager
import org.oxycblt.auxio.R
import org.oxycblt.auxio.util.getSystemServiceCompat
import org.oxycblt.auxio.util.showToast

@OptIn(UnstableApi::class)
class GuardedPlayer(private val context: Context, private val inner: ExoPlayer) :
    ExoPlayer by inner {
    private val audioManager = context.getSystemServiceCompat(AudioManager::class)

    private fun isMuted(): Boolean = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC) == 0

    private fun isOn(key: Int): Boolean =
        PreferenceManager.getDefaultSharedPreferences(context)
            .getBoolean(context.getString(key), false)

    private fun refuse(): Boolean {
        if (
            isOn(R.string.set_key_volume_pause) &&
                isOn(R.string.set_key_volume_block_play) &&
                isMuted()
        ) {
            context.showToast(R.string.msg_volume_muted)
            return true
        }
        return false
    }

    override fun play() {
        if (!refuse()) inner.play()
    }

    override fun setPlayWhenReady(playWhenReady: Boolean) {
        if (playWhenReady && refuse()) return
        inner.playWhenReady = playWhenReady
    }

    override fun getAudioSessionId(): Int = inner.audioSessionId
}
