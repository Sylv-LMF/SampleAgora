package com.example.sampleagora.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import com.example.sampleagora.R
//import io.agora.api.example.compose.R

import com.example.sampleagora.samples.ChannelEncryption
import com.example.sampleagora.samples.CustomAudioRender
import com.example.sampleagora.samples.CustomAudioSource
import com.example.sampleagora.samples.CustomVideoRender
import com.example.sampleagora.samples.CustomVideoSource
import com.example.sampleagora.samples.JoinChannelAudio
import com.example.sampleagora.samples.JoinChannelVideo
import com.example.sampleagora.samples.JoinChannelVideoToken
import com.example.sampleagora.samples.JoinMultiChannel
import com.example.sampleagora.samples.LiveStreaming
import com.example.sampleagora.samples.LocalVideoTranscoding
import com.example.sampleagora.samples.MediaMetadata
import com.example.sampleagora.samples.MediaPlayer
import com.example.sampleagora.samples.MediaRecorder
import com.example.sampleagora.samples.OriginAudioData
import com.example.sampleagora.samples.OriginVideoData
import com.example.sampleagora.samples.PictureInPictureEntrance
import com.example.sampleagora.samples.PlayAudioFiles
import com.example.sampleagora.samples.PreCallTest
import com.example.sampleagora.samples.RTMPStreaming
import com.example.sampleagora.samples.RhythmPlayer
import com.example.sampleagora.samples.ScreenSharing
import com.example.sampleagora.samples.SendDataStream
import com.example.sampleagora.samples.SpatialSound
import com.example.sampleagora.samples.VideoProcessExtension
import com.example.sampleagora.samples.VoiceEffects
import io.agora.api.example.compose.samples.HostAcrossChannel


data class Example(
    @StringRes val name: Int,
    val description: String = "",
    val content: @Composable (back: () -> Unit) -> Unit
)

val BasicExampleList = listOf(
    Example(R.string.example_join_channel_video_token) { JoinChannelVideoToken() },
    Example(R.string.example_join_channel_video) { JoinChannelVideo() },
    Example(R.string.example_join_channel_audio) { JoinChannelAudio() }
)

val AdvanceExampleList = listOf(
    Example(R.string.example_live_streaming) { LiveStreaming() },
    Example(R.string.example_rtmp_streaming) { RTMPStreaming() },
    Example(R.string.example_media_metadata) { MediaMetadata() },
    Example(R.string.example_voice_effects) { VoiceEffects() },
    Example(R.string.example_originaudiodata) { OriginAudioData() },
    Example(R.string.example_customaudiosource) { CustomAudioSource() },
    Example(R.string.example_customaudiorender) { CustomAudioRender() },
    Example(R.string.example_originvideodata) { OriginVideoData() },
    Example(R.string.example_customvideosource) { CustomVideoSource() },
    Example(R.string.example_customvideorender) { CustomVideoRender() },
    Example(R.string.example_pictureinpicture) { PictureInPictureEntrance(it) },
    Example(R.string.example_joinmultichannel) { JoinMultiChannel() },
    Example(R.string.example_channelencryption) { ChannelEncryption() },
    Example(R.string.example_playaudiofiles) { PlayAudioFiles() },
    Example(R.string.example_precalltest) { PreCallTest() },
    Example(R.string.example_mediarecorder) { MediaRecorder() },
    Example(R.string.example_mediaplayer) { MediaPlayer() },
    Example(R.string.example_screensharing) { ScreenSharing() },
    Example(R.string.example_videoprocessextension) { VideoProcessExtension() },
    Example(R.string.example_rhythmplayer) { RhythmPlayer() },
    Example(R.string.example_localvideotranscoding) { LocalVideoTranscoding() },
    Example(R.string.example_senddatastream) { SendDataStream() },
    Example(R.string.example_hostacrosschannel) { HostAcrossChannel() },
    Example(R.string.example_spatialsound) { SpatialSound() },
)