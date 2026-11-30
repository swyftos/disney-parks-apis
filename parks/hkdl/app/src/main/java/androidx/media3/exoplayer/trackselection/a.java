package androidx.media3.exoplayer.trackselection;

import com.google.common.collect.j0;
import com.google.common.collect.r0;
import com.google.common.collect.t0;
import com.google.common.collect.x0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import x5.e0;
import z6.d0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a extends c {
    public static final float DEFAULT_BANDWIDTH_FRACTION = 0.7f;
    public static final float DEFAULT_BUFFERED_FRACTION_TO_LIVE_EDGE_FOR_QUALITY_INCREASE = 0.75f;
    public static final int DEFAULT_MAX_DURATION_FOR_QUALITY_DECREASE_MS = 25000;
    public static final int DEFAULT_MAX_HEIGHT_TO_DISCARD = 719;
    public static final int DEFAULT_MAX_WIDTH_TO_DISCARD = 1279;
    public static final int DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS = 10000;
    public static final int DEFAULT_MIN_DURATION_TO_RETAIN_AFTER_DISCARD_MS = 25000;
    private static final long MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 1000;
    private static final String TAG = "AdaptiveTrackSelection";
    private final j0<C0022a> adaptationCheckpoints;
    private final float bandwidthFraction;
    private final androidx.media3.exoplayer.upstream.d bandwidthMeter;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final z5.i clock;
    private a7.n lastBufferEvaluationMediaChunk;
    private long lastBufferEvaluationMs;
    private long latestBitrateEstimate;
    private final long maxDurationForQualityDecreaseUs;
    private final int maxHeightToDiscard;
    private final int maxWidthToDiscard;
    private final long minDurationForQualityIncreaseUs;
    private final long minDurationToRetainAfterDiscardUs;
    private float playbackSpeed;
    private int reason;
    private int selectedIndex;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.trackselection.a$a, reason: collision with other inner class name */
    public static final class C0022a {
        public final long a;
        public final long b;

        public C0022a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0022a)) {
                return false;
            }
            C0022a c0022a = (C0022a) obj;
            return this.a == c0022a.a && this.b == c0022a.b;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }
    }

    public static class b implements r.b {
        private final float bandwidthFraction;
        private final float bufferedFractionToLiveEdgeForQualityIncrease;
        private final z5.i clock;
        private final int maxDurationForQualityDecreaseMs;
        private final int maxHeightToDiscard;
        private final int maxWidthToDiscard;
        private final int minDurationForQualityIncreaseMs;
        private final int minDurationToRetainAfterDiscardMs;

        public b() {
            this(a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS, 25000, 25000, 0.7f);
        }

        protected a createAdaptiveTrackSelection(e0 e0Var, int[] iArr, int i, androidx.media3.exoplayer.upstream.d dVar, j0<C0022a> j0Var) {
            return new a(e0Var, iArr, i, dVar, this.minDurationForQualityIncreaseMs, this.maxDurationForQualityDecreaseMs, this.minDurationToRetainAfterDiscardMs, this.maxWidthToDiscard, this.maxHeightToDiscard, this.bandwidthFraction, this.bufferedFractionToLiveEdgeForQualityIncrease, j0Var, this.clock);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        @Override // androidx.media3.exoplayer.trackselection.r.b
        public final r[] createTrackSelections(r.a[] aVarArr, androidx.media3.exoplayer.upstream.d dVar, d0.b bVar, x5.d0 d0Var) {
            b bVar2;
            androidx.media3.exoplayer.upstream.d dVar2;
            r rVarCreateAdaptiveTrackSelection;
            j0 adaptationCheckpoints = a.getAdaptationCheckpoints(aVarArr);
            r[] rVarArr = new r[aVarArr.length];
            int i = 0;
            while (i < aVarArr.length) {
                r.a aVar = aVarArr[i];
                if (aVar != null) {
                    int[] iArr = aVar.b;
                    if (iArr.length == 0) {
                        bVar2 = this;
                        dVar2 = dVar;
                    } else {
                        if (iArr.length == 1) {
                            bVar2 = this;
                            rVarCreateAdaptiveTrackSelection = new s(aVar.a, iArr[0], aVar.c);
                            dVar2 = dVar;
                        } else {
                            bVar2 = this;
                            dVar2 = dVar;
                            rVarCreateAdaptiveTrackSelection = bVar2.createAdaptiveTrackSelection(aVar.a, iArr, aVar.c, dVar2, (j0) adaptationCheckpoints.get(i));
                        }
                        rVarArr[i] = rVarCreateAdaptiveTrackSelection;
                    }
                } else {
                    bVar2 = this;
                    dVar2 = dVar;
                }
                i++;
                this = bVar2;
                dVar = dVar2;
            }
            return rVarArr;
        }

        public b(int i, int i2, int i3, float f) {
            this(i, i2, i3, a.DEFAULT_MAX_WIDTH_TO_DISCARD, a.DEFAULT_MAX_HEIGHT_TO_DISCARD, f, 0.75f, z5.i.a);
        }

        public b(int i, int i2, int i3, int i4, int i5, float f) {
            this(i, i2, i3, i4, i5, f, 0.75f, z5.i.a);
        }

        public b(int i, int i2, int i3, float f, float f2, z5.i iVar) {
            this(i, i2, i3, a.DEFAULT_MAX_WIDTH_TO_DISCARD, a.DEFAULT_MAX_HEIGHT_TO_DISCARD, f, f2, iVar);
        }

        public b(int i, int i2, int i3, int i4, int i5, float f, float f2, z5.i iVar) {
            this.minDurationForQualityIncreaseMs = i;
            this.maxDurationForQualityDecreaseMs = i2;
            this.minDurationToRetainAfterDiscardMs = i3;
            this.maxWidthToDiscard = i4;
            this.maxHeightToDiscard = i5;
            this.bandwidthFraction = f;
            this.bufferedFractionToLiveEdgeForQualityIncrease = f2;
            this.clock = iVar;
        }
    }

    public a(e0 e0Var, int[] iArr, androidx.media3.exoplayer.upstream.d dVar) {
        this(e0Var, iArr, 0, dVar, 10000L, 25000L, 25000L, DEFAULT_MAX_WIDTH_TO_DISCARD, DEFAULT_MAX_HEIGHT_TO_DISCARD, 0.7f, 0.75f, j0.w(), z5.i.a);
    }

    private static void addCheckpoint(List<j0.a<C0022a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            j0.a<C0022a> aVar = list.get(i);
            if (aVar != null) {
                aVar.i(new C0022a(j, jArr[i]));
            }
        }
    }

    private int determineIdealSelectedIndex(long j, long j2) {
        long allocatedBandwidth = getAllocatedBandwidth(j2);
        int i = 0;
        for (int i2 = 0; i2 < this.length; i2++) {
            if (j == Long.MIN_VALUE || !isTrackExcluded(i2, j)) {
                androidx.media3.common.a format = getFormat(i2);
                if (canSelectFormat(format, format.j, allocatedBandwidth)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j0<j0<C0022a>> getAdaptationCheckpoints(r.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (r.a aVar : aVarArr) {
            if (aVar == null || aVar.b.length <= 1) {
                arrayList.add(null);
            } else {
                j0.a aVarM = j0.m();
                aVarM.i(new C0022a(0L, 0L));
                arrayList.add(aVarM);
            }
        }
        long[][] sortedTrackBitrates = getSortedTrackBitrates(aVarArr);
        int[] iArr = new int[sortedTrackBitrates.length];
        long[] jArr = new long[sortedTrackBitrates.length];
        for (int i = 0; i < sortedTrackBitrates.length; i++) {
            long[] jArr2 = sortedTrackBitrates[i];
            jArr[i] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        addCheckpoint(arrayList, jArr);
        j0<Integer> switchOrder = getSwitchOrder(sortedTrackBitrates);
        for (int i2 = 0; i2 < switchOrder.size(); i2++) {
            int iIntValue = ((Integer) switchOrder.get(i2)).intValue();
            int i3 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i3;
            jArr[iIntValue] = sortedTrackBitrates[iIntValue][i3];
            addCheckpoint(arrayList, jArr);
        }
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            if (arrayList.get(i4) != null) {
                jArr[i4] = jArr[i4] * 2;
            }
        }
        addCheckpoint(arrayList, jArr);
        j0.a aVarM2 = j0.m();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            j0.a aVar2 = (j0.a) arrayList.get(i5);
            aVarM2.i(aVar2 == null ? j0.w() : aVar2.m());
        }
        return aVarM2.m();
    }

    private long getAllocatedBandwidth(long j) {
        long totalAllocatableBandwidth = getTotalAllocatableBandwidth(j);
        if (this.adaptationCheckpoints.isEmpty()) {
            return totalAllocatableBandwidth;
        }
        int i = 1;
        while (i < this.adaptationCheckpoints.size() - 1 && ((C0022a) this.adaptationCheckpoints.get(i)).a < totalAllocatableBandwidth) {
            i++;
        }
        C0022a c0022a = (C0022a) this.adaptationCheckpoints.get(i - 1);
        C0022a c0022a2 = (C0022a) this.adaptationCheckpoints.get(i);
        long j2 = c0022a.a;
        float f = (totalAllocatableBandwidth - j2) / (c0022a2.a - j2);
        long j3 = c0022a.b;
        return j3 + ((long) (f * (c0022a2.b - j3)));
    }

    private long getLastChunkDurationUs(List<? extends a7.n> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        a7.n nVar = (a7.n) r0.h(list);
        long j = nVar.g;
        if (j != -9223372036854775807L) {
            long j2 = nVar.h;
            if (j2 != -9223372036854775807L) {
                return j2 - j;
            }
        }
        return -9223372036854775807L;
    }

    private long getNextChunkDurationUs(a7.o[] oVarArr, List<? extends a7.n> list) {
        int i = this.selectedIndex;
        if (i < oVarArr.length && oVarArr[i].next()) {
            a7.o oVar = oVarArr[this.selectedIndex];
            return oVar.a() - oVar.b();
        }
        for (a7.o oVar2 : oVarArr) {
            if (oVar2.next()) {
                return oVar2.a() - oVar2.b();
            }
        }
        return getLastChunkDurationUs(list);
    }

    private static long[][] getSortedTrackBitrates(r.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i = 0; i < aVarArr.length; i++) {
            r.a aVar = aVarArr[i];
            if (aVar == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[aVar.b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = aVar.b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    long j = aVar.a.a(iArr[i2]).j;
                    long[] jArr2 = jArr[i];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i2] = j;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    private static j0<Integer> getSwitchOrder(long[][] jArr) {
        t0 t0VarE = x0.c().a().e();
        for (int i = 0; i < jArr.length; i++) {
            long[] jArr2 = jArr[i];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i2 = 0;
                while (true) {
                    long[] jArr3 = jArr[i];
                    double dLog = 0.0d;
                    if (i2 >= jArr3.length) {
                        break;
                    }
                    long j = jArr3[i2];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i2] = dLog;
                    i2++;
                }
                int i3 = length - 1;
                double d = dArr[i3] - dArr[0];
                int i4 = 0;
                while (i4 < i3) {
                    double d2 = dArr[i4];
                    i4++;
                    t0VarE.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i4]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i));
                }
            }
        }
        return j0.q(t0VarE.values());
    }

    private long getTotalAllocatableBandwidth(long j) {
        long jB = this.bandwidthMeter.b();
        this.latestBitrateEstimate = jB;
        long j2 = (long) (jB * this.bandwidthFraction);
        long jF = this.bandwidthMeter.f();
        if (jF == -9223372036854775807L || j == -9223372036854775807L) {
            return (long) (j2 / this.playbackSpeed);
        }
        float f = j;
        return (long) ((j2 * Math.max((f / this.playbackSpeed) - jF, 0.0f)) / f);
    }

    private long minDurationForQualityIncreaseUs(long j, long j2) {
        if (j == -9223372036854775807L) {
            return this.minDurationForQualityIncreaseUs;
        }
        if (j2 != -9223372036854775807L) {
            j -= j2;
        }
        return Math.min((long) (j * this.bufferedFractionToLiveEdgeForQualityIncrease), this.minDurationForQualityIncreaseUs);
    }

    protected boolean canSelectFormat(androidx.media3.common.a aVar, int i, long j) {
        return ((long) i) <= j;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.r
    public void disable() {
        this.lastBufferEvaluationMediaChunk = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.r
    public void enable() {
        this.lastBufferEvaluationMs = -9223372036854775807L;
        this.lastBufferEvaluationMediaChunk = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.r
    public int evaluateQueueSize(long j, List<? extends a7.n> list) {
        int i;
        int i2;
        long jElapsedRealtime = this.clock.elapsedRealtime();
        if (!shouldEvaluateQueueSize(jElapsedRealtime, list)) {
            return list.size();
        }
        this.lastBufferEvaluationMs = jElapsedRealtime;
        this.lastBufferEvaluationMediaChunk = list.isEmpty() ? null : (a7.n) r0.h(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jO0 = z5.t0.o0(list.get(size - 1).g - j, this.playbackSpeed);
        long minDurationToRetainAfterDiscardUs = getMinDurationToRetainAfterDiscardUs();
        if (jO0 >= minDurationToRetainAfterDiscardUs) {
            androidx.media3.common.a format = getFormat(determineIdealSelectedIndex(jElapsedRealtime, getLastChunkDurationUs(list)));
            for (int i3 = 0; i3 < size; i3++) {
                a7.n nVar = list.get(i3);
                androidx.media3.common.a aVar = nVar.d;
                if (z5.t0.o0(nVar.g - j, this.playbackSpeed) >= minDurationToRetainAfterDiscardUs && aVar.j < format.j && (i = aVar.w) != -1 && i <= this.maxHeightToDiscard && (i2 = aVar.v) != -1 && i2 <= this.maxWidthToDiscard && i < format.w) {
                    return i3;
                }
            }
        }
        return size;
    }

    public long getLatestBitrateEstimate() {
        return this.latestBitrateEstimate;
    }

    protected long getMinDurationToRetainAfterDiscardUs() {
        return this.minDurationToRetainAfterDiscardUs;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public Object getSelectionData() {
        return null;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int getSelectionReason() {
        return this.reason;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.r
    public void onPlaybackSpeed(float f) {
        this.playbackSpeed = f;
    }

    protected boolean shouldEvaluateQueueSize(long j, List<? extends a7.n> list) {
        long j2 = this.lastBufferEvaluationMs;
        if (j2 == -9223372036854775807L || j - j2 >= MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
            return true;
        }
        return (list.isEmpty() || ((a7.n) r0.h(list)).equals(this.lastBufferEvaluationMediaChunk)) ? false : true;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends a7.n> list, a7.o[] oVarArr) {
        long jElapsedRealtime = this.clock.elapsedRealtime();
        long nextChunkDurationUs = getNextChunkDurationUs(oVarArr, list);
        int i = this.reason;
        if (i == 0) {
            this.reason = 1;
            this.selectedIndex = determineIdealSelectedIndex(jElapsedRealtime, nextChunkDurationUs);
            return;
        }
        int i2 = this.selectedIndex;
        int iIndexOf = list.isEmpty() ? -1 : indexOf(((a7.n) r0.h(list)).d);
        if (iIndexOf != -1) {
            i = ((a7.n) r0.h(list)).e;
            i2 = iIndexOf;
        }
        int iDetermineIdealSelectedIndex = determineIdealSelectedIndex(jElapsedRealtime, nextChunkDurationUs);
        if (iDetermineIdealSelectedIndex != i2 && !isTrackExcluded(i2, jElapsedRealtime)) {
            androidx.media3.common.a format = getFormat(i2);
            androidx.media3.common.a format2 = getFormat(iDetermineIdealSelectedIndex);
            long jMinDurationForQualityIncreaseUs = minDurationForQualityIncreaseUs(j3, nextChunkDurationUs);
            int i3 = format2.j;
            int i4 = format.j;
            if ((i3 > i4 && j2 < jMinDurationForQualityIncreaseUs) || (i3 < i4 && j2 >= this.maxDurationForQualityDecreaseUs)) {
                iDetermineIdealSelectedIndex = i2;
            }
        }
        if (iDetermineIdealSelectedIndex != i2) {
            i = 3;
        }
        this.reason = i;
        this.selectedIndex = iDetermineIdealSelectedIndex;
    }

    protected a(e0 e0Var, int[] iArr, int i, androidx.media3.exoplayer.upstream.d dVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List<C0022a> list, z5.i iVar) {
        long j4;
        super(e0Var, iArr, i);
        if (j3 < j) {
            z5.v.h(TAG, "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j4 = j;
        } else {
            j4 = j3;
        }
        this.bandwidthMeter = dVar;
        this.minDurationForQualityIncreaseUs = j * MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        this.maxDurationForQualityDecreaseUs = j2 * MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        this.minDurationToRetainAfterDiscardUs = j4 * MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        this.maxWidthToDiscard = i2;
        this.maxHeightToDiscard = i3;
        this.bandwidthFraction = f;
        this.bufferedFractionToLiveEdgeForQualityIncrease = f2;
        this.adaptationCheckpoints = j0.q(list);
        this.clock = iVar;
        this.playbackSpeed = 1.0f;
        this.reason = 0;
        this.lastBufferEvaluationMs = -9223372036854775807L;
        this.latestBitrateEstimate = -2147483647L;
    }
}
