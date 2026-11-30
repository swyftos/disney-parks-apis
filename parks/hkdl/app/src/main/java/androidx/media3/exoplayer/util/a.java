package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.base.i;
import com.google.common.collect.j0;
import f6.d;
import h6.v;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import l6.h0;
import x5.d0;
import x5.m0;
import x5.r;
import x5.u;
import x5.x;
import x5.z;
import z5.t0;
import z6.b0;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a implements g6.b {
    private static final i COMMA_JOINER = i.i(", ");
    private static final String DEFAULT_TAG = "EventLogger";
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final NumberFormat TIME_FORMAT;
    private final d0.b period;
    private final long startTimeMs;
    private final String tag;
    private final d0.c window;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        TIME_FORMAT = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public a() {
        this(DEFAULT_TAG);
    }

    private static String channelConfigAsString(int i) {
        switch (i) {
            case 4:
                return "mono";
            case 12:
                return "stereo";
            case 204:
                return "quad";
            case 252:
                return "5.1";
            case 6396:
                return "7.1";
            case 737532:
                return "5.1.4";
            case 743676:
                return "7.1.4";
            case 3145980:
                return "5.1.2";
            case 3152124:
                return "7.1.2";
            case 202070268:
                return "9.1.4";
            case 205215996:
                return "9.1.6";
            default:
                return "0x" + Integer.toHexString(i);
        }
    }

    private static String encodingAsString(int i) {
        if (i == 30) {
            return "dts-uhd-p2";
        }
        if (i == 268435456) {
            return "pcm-16be";
        }
        if (i == 1073741824) {
            return "aac-er-bsac";
        }
        if (i == 1342177280) {
            return "pcm-24be";
        }
        if (i == 1610612736) {
            return "pcm-32be";
        }
        switch (i) {
            case 2:
                return "pcm-16";
            case 3:
                return "pcm-8";
            case 4:
                return "pcm-float";
            case 5:
                return "ac3";
            case 6:
                return "eac3";
            case 7:
                return "dts";
            case 8:
                return "dts-hd";
            case 9:
                return "mp3";
            case 10:
                return "aac-lc";
            case 11:
                return "aac-he-v1";
            case 12:
                return "aac-he-v2";
            default:
                switch (i) {
                    case 14:
                        return "truehd";
                    case 15:
                        return "aac-eld";
                    case 16:
                        return "aac-xhe";
                    case 17:
                        return "ac4";
                    case 18:
                        return "eac3-joc";
                    default:
                        switch (i) {
                            case 20:
                                return "opus";
                            case 21:
                                return "pcm-24";
                            case 22:
                                return "pcm-32";
                            default:
                                return String.valueOf(i);
                        }
                }
        }
    }

    private static String getAudioTrackConfigString(v.a aVar) {
        ArrayList arrayList = new ArrayList();
        if (aVar.a != -1) {
            arrayList.add("enc=" + encodingAsString(aVar.a));
        }
        arrayList.add("channelConf=" + channelConfigAsString(aVar.c));
        arrayList.add("sampleRate=" + aVar.b);
        arrayList.add("bufferSize=" + aVar.f);
        if (aVar.d) {
            arrayList.add("tunneling");
        }
        if (aVar.e) {
            arrayList.add("offload");
        }
        return COMMA_JOINER.e(arrayList);
    }

    private static String getDiscontinuityReasonString(int i) {
        switch (i) {
            case 0:
                return "AUTO_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            case 3:
                return "SKIP";
            case 4:
                return "REMOVE";
            case 5:
                return "INTERNAL";
            case 6:
                return "SILENCE_SKIP";
            default:
                return "?";
        }
    }

    private String getEventString(g6.b.a aVar, String str, String str2, Throwable th2) {
        String str3 = str + " [" + getEventTimeString(aVar);
        if (th2 instanceof x) {
            str3 = str3 + ", errorCode=" + ((x) th2).a();
        }
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        String strE = z5.v.e(th2);
        if (!TextUtils.isEmpty(strE)) {
            str3 = str3 + "\n  " + strE.replace("\n", "\n  ") + '\n';
        }
        return str3 + "]";
    }

    private String getEventTimeString(g6.b.a aVar) {
        String str = "window=" + aVar.c;
        if (aVar.d != null) {
            str = str + ", period=" + aVar.b.b(aVar.d.a);
            if (aVar.d.b()) {
                str = (str + ", adGroup=" + aVar.d.b) + ", ad=" + aVar.d.c;
            }
        }
        return "eventTime=" + getTimeString(aVar.a - this.startTimeMs) + ", mediaPos=" + getTimeString(aVar.e) + ", " + str;
    }

    private static String getMediaItemTransitionReasonString(int i) {
        if (i == 0) {
            return "REPEAT";
        }
        if (i == 1) {
            return "AUTO";
        }
        if (i != 2) {
            return i != 3 ? "?" : "PLAYLIST_CHANGED";
        }
        return "SEEK";
    }

    private static String getPlayWhenReadyChangeReasonString(int i) {
        if (i == 1) {
            return "USER_REQUEST";
        }
        if (i == 2) {
            return "AUDIO_FOCUS_LOSS";
        }
        if (i == 3) {
            return "AUDIO_BECOMING_NOISY";
        }
        if (i != 4) {
            return i != 5 ? "?" : "END_OF_MEDIA_ITEM";
        }
        return "REMOTE";
    }

    private static String getPlaybackSuppressionReasonString(int i) {
        if (i == 0) {
            return "NONE";
        }
        if (i == 1) {
            return "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        if (i != 3) {
            return i != 4 ? "?" : "SCRUBBING";
        }
        return "UNSUITABLE_AUDIO_OUTPUT";
    }

    private static String getRepeatModeString(int i) {
        if (i == 0) {
            return "OFF";
        }
        if (i != 1) {
            return i != 2 ? "?" : "ALL";
        }
        return "ONE";
    }

    private static String getStateString(int i) {
        if (i == 1) {
            return "IDLE";
        }
        if (i == 2) {
            return "BUFFERING";
        }
        if (i != 3) {
            return i != 4 ? "?" : "ENDED";
        }
        return "READY";
    }

    private static String getTimeString(long j) {
        return j == -9223372036854775807L ? "?" : TIME_FORMAT.format(j / 1000.0f);
    }

    private static String getTimelineChangeReasonString(int i) {
        if (i != 0) {
            return i != 1 ? "?" : "SOURCE_UPDATE";
        }
        return "PLAYLIST_CHANGED";
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printInternalError(g6.b.a aVar, String str, Exception exc) {
        loge(aVar, "internalError", str, exc);
    }

    private void printMetadata(u uVar, String str) {
        for (int i = 0; i < uVar.j(); i++) {
            logd(str + uVar.e(i));
        }
    }

    protected void logd(String str) {
        z5.v.b(this.tag, str);
    }

    protected void loge(String str) {
        z5.v.c(this.tag, str);
    }

    @Override // g6.b
    public void onAudioAttributesChanged(g6.b.a aVar, x5.c cVar) {
        logd(aVar, "audioAttributes", cVar.a + "," + cVar.b + "," + cVar.c + "," + cVar.d);
    }

    @Override // g6.b
    public void onAudioDecoderInitialized(g6.b.a aVar, String str, long j, long j2) {
        logd(aVar, "audioDecoderInitialized", str);
    }

    @Override // g6.b
    public void onAudioDecoderReleased(g6.b.a aVar, String str) {
        logd(aVar, "audioDecoderReleased", str);
    }

    @Override // g6.b
    public void onAudioDisabled(g6.b.a aVar, f6.c cVar) {
        logd(aVar, "audioDisabled");
    }

    @Override // g6.b
    public void onAudioEnabled(g6.b.a aVar, f6.c cVar) {
        logd(aVar, "audioEnabled");
    }

    @Override // g6.b
    public void onAudioInputFormatChanged(g6.b.a aVar, androidx.media3.common.a aVar2, d dVar) {
        logd(aVar, "audioInputFormat", androidx.media3.common.a.h(aVar2));
    }

    @Override // g6.b
    public void onAudioPositionAdvancing(g6.b.a aVar, long j) {
        logd(aVar, "audioPositionAdvancing", "since " + getTimeString(((j - System.currentTimeMillis()) + SystemClock.elapsedRealtime()) - this.startTimeMs));
    }

    @Override // g6.b
    public void onAudioSessionIdChanged(g6.b.a aVar, int i) {
        logd(aVar, "audioSessionId", Integer.toString(i));
    }

    @Override // g6.b
    public void onAudioTrackInitialized(g6.b.a aVar, v.a aVar2) {
        logd(aVar, "audioTrackInit", getAudioTrackConfigString(aVar2));
    }

    @Override // g6.b
    public void onAudioTrackReleased(g6.b.a aVar, v.a aVar2) {
        logd(aVar, "audioTrackReleased", getAudioTrackConfigString(aVar2));
    }

    @Override // g6.b
    public void onAudioUnderrun(g6.b.a aVar, int i, long j, long j2) {
        loge(aVar, "audioTrackUnderrun", i + ", " + j + ", " + j2, null);
    }

    @Override // g6.b
    public void onDownstreamFormatChanged(g6.b.a aVar, b0 b0Var) {
        logd(aVar, "downstreamFormat", androidx.media3.common.a.h(b0Var.c));
    }

    @Override // g6.b
    public void onDrmKeysLoaded(g6.b.a aVar, h0 h0Var) {
        logd(aVar, "drmKeysLoaded");
    }

    @Override // g6.b
    public void onDrmKeysRemoved(g6.b.a aVar) {
        logd(aVar, "drmKeysRemoved");
    }

    @Override // g6.b
    public void onDrmKeysRestored(g6.b.a aVar) {
        logd(aVar, "drmKeysRestored");
    }

    @Override // g6.b
    public void onDrmSessionAcquired(g6.b.a aVar, int i) {
        logd(aVar, "drmSessionAcquired", "state=" + i);
    }

    @Override // g6.b
    public void onDrmSessionManagerError(g6.b.a aVar, Exception exc) {
        printInternalError(aVar, "drmSessionManagerError", exc);
    }

    @Override // g6.b
    public void onDrmSessionReleased(g6.b.a aVar) {
        logd(aVar, "drmSessionReleased");
    }

    @Override // g6.b
    public void onDroppedSeeksWhileScrubbing(g6.b.a aVar, int i) {
        logd(aVar, "droppedSeeksWhileScrubbing", Integer.toString(i));
    }

    @Override // g6.b
    public void onDroppedVideoFrames(g6.b.a aVar, int i, long j) {
        logd(aVar, "droppedFrames", Integer.toString(i));
    }

    @Override // g6.b
    public void onIsLoadingChanged(g6.b.a aVar, boolean z) {
        logd(aVar, "loading", Boolean.toString(z));
    }

    @Override // g6.b
    public void onIsPlayingChanged(g6.b.a aVar, boolean z) {
        logd(aVar, "isPlaying", Boolean.toString(z));
    }

    @Override // g6.b
    public void onLoadError(g6.b.a aVar, y yVar, b0 b0Var, IOException iOException, boolean z) {
        printInternalError(aVar, "loadError", iOException);
    }

    @Override // g6.b
    public void onMediaItemTransition(g6.b.a aVar, r rVar, int i) {
        logd("mediaItem [" + getEventTimeString(aVar) + ", reason=" + getMediaItemTransitionReasonString(i) + "]");
    }

    @Override // g6.b
    public void onMetadata(g6.b.a aVar, u uVar) {
        logd("metadata [" + getEventTimeString(aVar));
        printMetadata(uVar, "  ");
        logd("]");
    }

    @Override // g6.b
    public void onPlayWhenReadyChanged(g6.b.a aVar, boolean z, int i) {
        logd(aVar, "playWhenReady", z + ", " + getPlayWhenReadyChangeReasonString(i));
    }

    @Override // g6.b
    public void onPlaybackParametersChanged(g6.b.a aVar, x5.y yVar) {
        logd(aVar, "playbackParameters", yVar.toString());
    }

    @Override // g6.b
    public void onPlaybackStateChanged(g6.b.a aVar, int i) {
        logd(aVar, "state", getStateString(i));
    }

    @Override // g6.b
    public void onPlaybackSuppressionReasonChanged(g6.b.a aVar, int i) {
        logd(aVar, "playbackSuppressionReason", getPlaybackSuppressionReasonString(i));
    }

    @Override // g6.b
    public void onPlayerError(g6.b.a aVar, x xVar) {
        loge(aVar, "playerFailed", xVar);
    }

    @Override // g6.b
    public void onPositionDiscontinuity(g6.b.a aVar, z.e eVar, z.e eVar2, int i) {
        logd(aVar, "positionDiscontinuity", "reason=" + getDiscontinuityReasonString(i) + ", PositionInfo:old [" + eVar + "], PositionInfo:new [" + eVar2 + "]");
    }

    @Override // g6.b
    public void onRenderedFirstFrame(g6.b.a aVar, Object obj, long j) {
        logd(aVar, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // g6.b
    public void onRendererReadyChanged(g6.b.a aVar, int i, int i2, boolean z) {
        logd(aVar, "rendererReady", "rendererIndex=" + i + ", " + t0.w0(i2) + ", " + z);
    }

    @Override // g6.b
    public void onRepeatModeChanged(g6.b.a aVar, int i) {
        logd(aVar, "repeatMode", getRepeatModeString(i));
    }

    @Override // g6.b
    public void onShuffleModeChanged(g6.b.a aVar, boolean z) {
        logd(aVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // g6.b
    public void onSkipSilenceEnabledChanged(g6.b.a aVar, boolean z) {
        logd(aVar, "skipSilenceEnabled", Boolean.toString(z));
    }

    @Override // g6.b
    public void onSurfaceSizeChanged(g6.b.a aVar, int i, int i2) {
        logd(aVar, "surfaceSize", "w=" + i + ", h=" + i2);
    }

    @Override // g6.b
    public void onTimelineChanged(g6.b.a aVar, int i) {
        int i2 = aVar.b.i();
        int iP = aVar.b.p();
        logd("timeline [" + getEventTimeString(aVar) + ", periodCount=" + i2 + ", windowCount=" + iP + ", reason=" + getTimelineChangeReasonString(i));
        for (int i3 = 0; i3 < Math.min(i2, 3); i3++) {
            aVar.b.f(i3, this.period);
            logd("  period [" + getTimeString(this.period.j()) + "]");
        }
        if (i2 > 3) {
            logd("  ...");
        }
        for (int i4 = 0; i4 < Math.min(iP, 3); i4++) {
            aVar.b.n(i4, this.window);
            logd("  window [" + getTimeString(this.window.d()) + ", seekable=" + this.window.h + ", dynamic=" + this.window.i + "]");
        }
        if (iP > 3) {
            logd("  ...");
        }
        logd("]");
    }

    @Override // g6.b
    public void onTracksChanged(g6.b.a aVar, x5.h0 h0Var) {
        u uVar;
        logd("tracks [" + getEventTimeString(aVar));
        j0 j0VarA = h0Var.a();
        for (int i = 0; i < j0VarA.size(); i++) {
            x5.h0.a aVar2 = (x5.h0.a) j0VarA.get(i);
            logd("  group [ id=" + aVar2.a().b);
            for (int i2 = 0; i2 < aVar2.a; i2++) {
                logd("    " + getTrackStatusString(aVar2.h(i2)) + " Track:" + i2 + ", " + androidx.media3.common.a.h(aVar2.b(i2)) + ", supported=" + t0.e0(aVar2.c(i2)));
            }
            logd("  ]");
        }
        boolean z = false;
        for (int i3 = 0; !z && i3 < j0VarA.size(); i3++) {
            x5.h0.a aVar3 = (x5.h0.a) j0VarA.get(i3);
            for (int i4 = 0; !z && i4 < aVar3.a; i4++) {
                if (aVar3.h(i4) && (uVar = aVar3.b(i4).l) != null && uVar.j() > 0) {
                    logd("  Metadata [");
                    printMetadata(uVar, "    ");
                    logd("  ]");
                    z = true;
                }
            }
        }
        logd("]");
    }

    @Override // g6.b
    public void onUpstreamDiscarded(g6.b.a aVar, b0 b0Var) {
        logd(aVar, "upstreamDiscarded", androidx.media3.common.a.h(b0Var.c));
    }

    @Override // g6.b
    public void onVideoDecoderInitialized(g6.b.a aVar, String str, long j, long j2) {
        logd(aVar, "videoDecoderInitialized", str);
    }

    @Override // g6.b
    public void onVideoDecoderReleased(g6.b.a aVar, String str) {
        logd(aVar, "videoDecoderReleased", str);
    }

    @Override // g6.b
    public void onVideoDisabled(g6.b.a aVar, f6.c cVar) {
        logd(aVar, "videoDisabled");
    }

    @Override // g6.b
    public void onVideoEnabled(g6.b.a aVar, f6.c cVar) {
        logd(aVar, "videoEnabled");
    }

    @Override // g6.b
    public void onVideoInputFormatChanged(g6.b.a aVar, androidx.media3.common.a aVar2, d dVar) {
        logd(aVar, "videoInputFormat", androidx.media3.common.a.h(aVar2));
    }

    @Override // g6.b
    public void onVideoSizeChanged(g6.b.a aVar, m0 m0Var) {
        StringBuilder sb = new StringBuilder("w=" + m0Var.a + ", h=" + m0Var.b);
        if (m0Var.d != 1.0f) {
            sb.append(", par=");
            sb.append(m0Var.d);
        }
        logd(aVar, "videoSize", sb.toString());
    }

    @Override // g6.b
    public void onVolumeChanged(g6.b.a aVar, float f) {
        logd(aVar, "volume", Float.toString(f));
    }

    public a(String str) {
        this.tag = str;
        this.window = new d0.c();
        this.period = new d0.b();
        this.startTimeMs = SystemClock.elapsedRealtime();
    }

    private void logd(g6.b.a aVar, String str) {
        logd(getEventString(aVar, str, null, null));
    }

    private void loge(g6.b.a aVar, String str, Throwable th2) {
        loge(getEventString(aVar, str, null, th2));
    }

    private void logd(g6.b.a aVar, String str, String str2) {
        logd(getEventString(aVar, str, str2, null));
    }

    private void loge(g6.b.a aVar, String str, String str2, Throwable th2) {
        loge(getEventString(aVar, str, str2, th2));
    }

    @Deprecated
    public a(androidx.media3.exoplayer.trackselection.u uVar) {
        this(DEFAULT_TAG);
    }

    @Deprecated
    public a(androidx.media3.exoplayer.trackselection.u uVar, String str) {
        this(str);
    }
}
