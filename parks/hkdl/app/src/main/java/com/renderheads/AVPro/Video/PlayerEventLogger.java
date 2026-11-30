package com.renderheads.AVPro.Video;

import f6.d;
import g6.b;
import java.util.List;
import x5.g0;
import x5.k;
import x5.t;
import x5.x;
import x5.z;
import y5.c;
import z6.b0;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class PlayerEventLogger extends androidx.media3.exoplayer.util.a {
    private Player_ExoPlayer m_Player;

    public PlayerEventLogger(String str, Player_ExoPlayer player_ExoPlayer) {
        super(str);
        this.m_Player = player_ExoPlayer;
    }

    public /* bridge */ /* synthetic */ void onAudioCodecError(b.a aVar, Exception exc) {
        super/*g6.b*/.onAudioCodecError(aVar, exc);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(b.a aVar, String str, long j) {
        super/*g6.b*/.onAudioDecoderInitialized(aVar, str, j);
    }

    public /* bridge */ /* synthetic */ void onAudioSinkError(b.a aVar, Exception exc) {
        super/*g6.b*/.onAudioSinkError(aVar, exc);
    }

    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(b.a aVar, z.b bVar) {
        super/*g6.b*/.onAvailableCommandsChanged(aVar, bVar);
    }

    public /* bridge */ /* synthetic */ void onBandwidthEstimate(b.a aVar, int i, long j, long j2) {
        super/*g6.b*/.onBandwidthEstimate(aVar, i, j, j2);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(b.a aVar, List list) {
        super/*g6.b*/.onCues(aVar, list);
    }

    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(b.a aVar, k kVar) {
        super/*g6.b*/.onDeviceInfoChanged(aVar, kVar);
    }

    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(b.a aVar, int i, boolean z) {
        super/*g6.b*/.onDeviceVolumeChanged(aVar, i, z);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(b.a aVar) {
        super/*g6.b*/.onDrmKeysLoaded(aVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(b.a aVar) {
        super/*g6.b*/.onDrmSessionAcquired(aVar);
    }

    public /* bridge */ /* synthetic */ void onEvents(z zVar, b.b bVar) {
        super/*g6.b*/.onEvents(zVar, bVar);
    }

    public /* bridge */ /* synthetic */ void onLoadCanceled(b.a aVar, y yVar, b0 b0Var) {
        super/*g6.b*/.onLoadCanceled(aVar, yVar, b0Var);
    }

    public /* bridge */ /* synthetic */ void onLoadCompleted(b.a aVar, y yVar, b0 b0Var) {
        super/*g6.b*/.onLoadCompleted(aVar, yVar, b0Var);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadStarted(b.a aVar, y yVar, b0 b0Var) {
        super/*g6.b*/.onLoadStarted(aVar, yVar, b0Var);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(b.a aVar, boolean z) {
        super/*g6.b*/.onLoadingChanged(aVar, z);
    }

    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(b.a aVar, long j) {
        super/*g6.b*/.onMaxSeekToPreviousPositionChanged(aVar, j);
    }

    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(b.a aVar, t tVar) {
        super/*g6.b*/.onMediaMetadataChanged(aVar, tVar);
    }

    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(b.a aVar, x xVar) {
        super/*g6.b*/.onPlayerErrorChanged(aVar, xVar);
    }

    public /* bridge */ /* synthetic */ void onPlayerReleased(b.a aVar) {
        super/*g6.b*/.onPlayerReleased(aVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(b.a aVar, boolean z, int i) {
        super/*g6.b*/.onPlayerStateChanged(aVar, z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(b.a aVar, t tVar) {
        super/*g6.b*/.onPlaylistMetadataChanged(aVar, tVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(b.a aVar, int i) {
        super/*g6.b*/.onPositionDiscontinuity(aVar, i);
    }

    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(b.a aVar, long j) {
        super/*g6.b*/.onSeekBackIncrementChanged(aVar, j);
    }

    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(b.a aVar, long j) {
        super/*g6.b*/.onSeekForwardIncrementChanged(aVar, j);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onSeekStarted(b.a aVar) {
        super/*g6.b*/.onSeekStarted(aVar);
    }

    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(b.a aVar, g0 g0Var) {
        super/*g6.b*/.onTrackSelectionParametersChanged(aVar, g0Var);
    }

    public /* bridge */ /* synthetic */ void onVideoCodecError(b.a aVar, Exception exc) {
        super/*g6.b*/.onVideoCodecError(aVar, exc);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(b.a aVar, String str, long j) {
        super/*g6.b*/.onVideoDecoderInitialized(aVar, str, j);
    }

    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(b.a aVar, long j, int i) {
        super/*g6.b*/.onVideoFrameProcessingOffset(aVar, j, i);
    }

    public void onVideoInputFormatChanged(b.a aVar, androidx.media3.common.a aVar2, d dVar) {
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(b.a aVar, int i, int i2, int i3, float f) {
        super/*g6.b*/.onVideoSizeChanged(aVar, i, i2, i3, f);
    }

    public /* bridge */ /* synthetic */ void onCues(b.a aVar, c cVar) {
        super/*g6.b*/.onCues(aVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onLoadStarted(b.a aVar, y yVar, b0 b0Var, int i) {
        super/*g6.b*/.onLoadStarted(aVar, yVar, b0Var, i);
    }
}
