package com.renderheads.AVPro.Video;

import androidx.media3.exoplayer.trackselection.n;
import androidx.media3.exoplayer.trackselection.v;
import com.google.common.collect.j0;
import com.newrelic.agent.android.Agent;
import java.util.List;
import r6.b;
import s7.e;
import s7.f;
import s7.i;
import s7.m;
import s7.o;
import x5.c;
import x5.d0;
import x5.e0;
import x5.g;
import x5.g0;
import x5.h0;
import x5.k;
import x5.m0;
import x5.r;
import x5.t;
import x5.u;
import x5.x;
import x5.y;
import x5.z;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
final class PlayerEventListener implements z.d, b {
    private final String TAG = "AVProVideo";
    private n m_TrackSelector;

    public PlayerEventListener(n nVar) {
        this.m_TrackSelector = nVar;
    }

    public static String getAdaptiveSupportString(int i, int i2) {
        if (i < 2) {
            return "N/A";
        }
        if (i2 == 0) {
            return Agent.MONO_INSTRUMENTATION_FLAG;
        }
        if (i2 != 8) {
            return i2 != 16 ? "?" : "YES";
        }
        return "YES_NOT_SEAMLESS";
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
            return "I";
        }
        if (i == 2) {
            return "B";
        }
        if (i != 3) {
            return i != 4 ? "?" : "E";
        }
        return "R";
    }

    public static String getTrackStatusString(v vVar, e0 e0Var, int i) {
        return getTrackStatusString((vVar == null || vVar.getTrackGroup() != e0Var || vVar.indexOf(i) == -1) ? false : true);
    }

    private void printMetadata(u uVar, String str) {
        for (int i = 0; i < uVar.j(); i++) {
            s7.n nVarE = uVar.e(i);
            if (nVarE instanceof s7.n) {
                s7.n nVar = nVarE;
                String.format("%s: value=%s", ((i) nVar).a, nVar.c);
            } else if (nVarE instanceof o) {
                o oVar = (o) nVarE;
                String.format("%s: url=%s", ((i) oVar).a, oVar.c);
            } else if (nVarE instanceof m) {
                m mVar = (m) nVarE;
                String.format("%s: owner=%s", ((i) mVar).a, mVar.b);
            } else if (nVarE instanceof f) {
                f fVar = (f) nVarE;
                String.format("%s: mimeType=%s, filename=%s, description=%s", ((i) fVar).a, fVar.b, fVar.c, fVar.d);
            } else if (nVarE instanceof s7.a) {
                s7.a aVar = (s7.a) nVarE;
                String.format("%s: mimeType=%s, description=%s", ((i) aVar).a, aVar.b, aVar.c);
            } else if (nVarE instanceof e) {
                e eVar = (e) nVarE;
                String.format("%s: language=%s, description=%s", ((i) eVar).a, eVar.b, eVar.c);
            } else if (nVarE instanceof i) {
                String.format("%s", ((i) nVarE).a);
            } else if (nVarE instanceof p7.a) {
                p7.a aVar2 = (p7.a) nVarE;
                String.format("EMSG: scheme=%s, id=%d, value=%s", aVar2.a, Long.valueOf(aVar2.d), aVar2.b);
            }
        }
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(c cVar) {
        super.onAudioAttributesChanged(cVar);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
        super.onAudioSessionIdChanged(i);
    }

    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z.b bVar) {
        super.onAvailableCommandsChanged(bVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        super.onCues(list);
    }

    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(k kVar) {
        super.onDeviceInfoChanged(kVar);
    }

    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        super.onDeviceVolumeChanged(i, z);
    }

    public /* bridge */ /* synthetic */ void onEvents(z zVar, z.c cVar) {
        super.onEvents(zVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        super.onIsLoadingChanged(z);
    }

    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        super.onIsPlayingChanged(z);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
        super.onLoadingChanged(z);
    }

    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        super.onMaxSeekToPreviousPositionChanged(j);
    }

    public /* bridge */ /* synthetic */ void onMediaItemTransition(r rVar, int i) {
        super.onMediaItemTransition(rVar, i);
    }

    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(t tVar) {
        super.onMediaMetadataChanged(tVar);
    }

    public void onMetadata(u uVar) {
        uVar.toString();
    }

    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        super.onPlayWhenReadyChanged(z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(y yVar) {
        super.onPlaybackParametersChanged(yVar);
    }

    public void onPlaybackStateChanged(int i) {
    }

    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        super.onPlaybackSuppressionReasonChanged(i);
    }

    public void onPlayerError(x xVar) {
    }

    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(x xVar) {
        super.onPlayerErrorChanged(xVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        super.onPlayerStateChanged(z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(t tVar) {
        super.onPlaylistMetadataChanged(tVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        super.onPositionDiscontinuity(i);
    }

    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
    }

    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
        super.onRepeatModeChanged(i);
    }

    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
        super.onSeekBackIncrementChanged(j);
    }

    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        super.onSeekForwardIncrementChanged(j);
    }

    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        super.onShuffleModeEnabledChanged(z);
    }

    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        super.onSkipSilenceEnabledChanged(z);
    }

    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        super.onSurfaceSizeChanged(i, i2);
    }

    public /* bridge */ /* synthetic */ void onTimelineChanged(d0 d0Var, int i) {
        super.onTimelineChanged(d0Var, i);
    }

    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(g0 g0Var) {
        super.onTrackSelectionParametersChanged(g0Var);
    }

    public void onTracksChanged(h0 h0Var) {
        u uVar;
        j0 j0VarA = h0Var.a();
        for (int i = 0; i < j0VarA.size(); i++) {
            h0.a aVar = (h0.a) j0VarA.get(i);
            for (int i2 = 0; i2 < aVar.a; i2++) {
                getTrackStatusString(aVar.h(i2));
                t0.e0(aVar.c(i2));
                androidx.media3.common.a aVarB = aVar.b(i2);
                androidx.media3.common.a.h(aVarB);
                int i3 = aVarB.D;
                g gVar = aVarB.E;
                if (gVar != null) {
                    gVar.toString();
                }
            }
        }
        boolean z = false;
        for (int i4 = 0; !z && i4 < j0VarA.size(); i4++) {
            h0.a aVar2 = (h0.a) j0VarA.get(i4);
            for (int i5 = 0; !z && i5 < aVar2.a; i5++) {
                if (aVar2.h(i5) && (uVar = aVar2.b(i5).l) != null && uVar.j() > 0) {
                    printMetadata(uVar, "        ");
                    z = true;
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void onVideoSizeChanged(m0 m0Var) {
        super.onVideoSizeChanged(m0Var);
    }

    public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
        super.onVolumeChanged(f);
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    public /* bridge */ /* synthetic */ void onCues(y5.c cVar) {
        super.onCues(cVar);
    }

    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(z.e eVar, z.e eVar2, int i) {
        super.onPositionDiscontinuity(eVar, eVar2, i);
    }
}
