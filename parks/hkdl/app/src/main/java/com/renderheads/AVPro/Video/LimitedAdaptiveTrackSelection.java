package com.renderheads.AVPro.Video;

import a7.f;
import a7.n;
import androidx.media3.exoplayer.upstream.d;
import com.google.common.collect.j0;
import java.util.List;
import x5.e0;
import z5.i;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class LimitedAdaptiveTrackSelection extends androidx.media3.exoplayer.trackselection.a {
    private VideoStreamLimiter m_VideoStreamLimiter;

    public final class Factory extends androidx.media3.exoplayer.trackselection.a.b {
        public final float bandwidthFraction;
        public final float bufferedFractionToLiveEdgeForQualityIncrease;
        public final i clock;
        public VideoStreamLimiter m_VideoStreamLimiter;
        public final int maxDurationForQualityDecreaseMs;
        public final int minDurationForQualityIncreaseMs;
        public final int minDurationToRetainAfterDiscardMs;

        public Factory(i iVar) {
            AVPLog.Debug("LimitedAdaptiveTrackSelection Factory constructor", new Object[0]);
            this.minDurationForQualityIncreaseMs = 10000;
            this.maxDurationForQualityDecreaseMs = 25000;
            this.minDurationToRetainAfterDiscardMs = 25000;
            this.bandwidthFraction = 0.7f;
            this.bufferedFractionToLiveEdgeForQualityIncrease = 0.75f;
            this.clock = iVar;
        }

        public final androidx.media3.exoplayer.trackselection.a createAdaptiveTrackSelection(e0 e0Var, int[] iArr, int i, d dVar, j0 j0Var) {
            AVPLog.Debug("LimitedAdaptiveTrackSelection Factory createAdaptiveTrackSelection", new Object[0]);
            LimitedAdaptiveTrackSelection limitedAdaptiveTrackSelection = new LimitedAdaptiveTrackSelection(e0Var, iArr, i, dVar, this.minDurationForQualityIncreaseMs, this.maxDurationForQualityDecreaseMs, this.minDurationToRetainAfterDiscardMs, 1000000, 1000000, this.bandwidthFraction, this.bufferedFractionToLiveEdgeForQualityIncrease, j0Var, this.clock);
            limitedAdaptiveTrackSelection.m_VideoStreamLimiter = this.m_VideoStreamLimiter;
            return limitedAdaptiveTrackSelection;
        }
    }

    public final class VideoStreamLimiter {
        public boolean m_bDirty;
        public int m_iMaxBitrate = 0;
        public int m_iMaxWidth = 0;
        public int m_iMaxHeight = 0;
    }

    public LimitedAdaptiveTrackSelection(e0 e0Var, int[] iArr, int i, d dVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List<androidx.media3.exoplayer.trackselection.a.a> list, i iVar) {
        super(e0Var, iArr, i, dVar, j, j2, j3, i2, i3, f, f2, list, iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    public boolean canSelectFormat(androidx.media3.common.a aVar, int i, long j) {
        boolean z;
        int i2;
        int i3;
        boolean zCanSelectFormat = super.canSelectFormat(aVar, i, j);
        VideoStreamLimiter videoStreamLimiter = this.m_VideoStreamLimiter;
        if (videoStreamLimiter != null) {
            int i4 = aVar.v;
            int i5 = aVar.w;
            int i6 = videoStreamLimiter.m_iMaxWidth;
            if ((i6 <= 0 || i4 <= i6) && (((i2 = videoStreamLimiter.m_iMaxHeight) <= 0 || i5 <= i2) && ((i3 = videoStreamLimiter.m_iMaxBitrate) <= 0 || i <= i3))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        return zCanSelectFormat && z;
    }

    public int evaluateQueueSize(long j, List<? extends n> list) {
        float f;
        int iEvaluateQueueSize = super.evaluateQueueSize(j, list);
        VideoStreamLimiter videoStreamLimiter = this.m_VideoStreamLimiter;
        if (!videoStreamLimiter.m_bDirty) {
            return super.evaluateQueueSize(j, list);
        }
        videoStreamLimiter.m_bDirty = false;
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                i = iEvaluateQueueSize;
                break;
            }
            n nVar = list.get(i);
            if (j <= ((f) nVar).g) {
                AVPLog.Debug("LimitedAdaptiveTrackSelection evaluateQueueSize: mediaDurationBeforeThisChunkS = " + ((((f) nVar).g - j) * 1.0E-6f), new Object[0]);
                long j2 = ((f) nVar).g - j;
                this.m_VideoStreamLimiter.getClass();
                if (j2 > 4000000) {
                    break;
                }
            }
            i++;
        }
        if (list.size() > 0) {
            n nVar2 = list.get(0);
            f = (((f) nVar2).h - ((f) nVar2).g) * 1.0E-6f;
        } else {
            f = 0.0f;
        }
        AVPLog.Debug("LimitedAdaptiveTrackSelection evaluateQueueSize: Limiter is DIRTY, parent wants to keep = " + iEvaluateQueueSize + " chunks, but we are actually going to keep " + i + " | fChunkTime = " + f, new Object[0]);
        return i;
    }

    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super/*androidx.media3.exoplayer.trackselection.r*/.onDiscontinuity();
    }

    public /* bridge */ /* synthetic */ void onRebuffer() {
        super/*androidx.media3.exoplayer.trackselection.r*/.onRebuffer();
    }

    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j, f fVar, List list) {
        return super/*androidx.media3.exoplayer.trackselection.r*/.shouldCancelChunkLoad(j, fVar, list);
    }

    public LimitedAdaptiveTrackSelection(e0 e0Var, int[] iArr, d dVar) {
        super(e0Var, iArr, dVar);
    }
}
