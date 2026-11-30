package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import x5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class c implements r {
    private final long[] excludeUntilTimes;
    private final androidx.media3.common.a[] formats;
    protected final e0 group;
    private int hashCode;
    protected final int length;
    private boolean playWhenReady;
    protected final int[] tracks;
    private final int type;

    public c(e0 e0Var, int... iArr) {
        this(e0Var, iArr, 0);
    }

    public static /* synthetic */ int a(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        return aVar2.j - aVar.j;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void disable() {
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void enable() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.group.equals(cVar.group) && Arrays.equals(this.tracks, cVar.tracks)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int evaluateQueueSize(long j, List<? extends a7.n> list) {
        return list.size();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public boolean excludeTrack(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsTrackExcluded = isTrackExcluded(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.length && !zIsTrackExcluded) {
            zIsTrackExcluded = (i2 == i || isTrackExcluded(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zIsTrackExcluded) {
            return false;
        }
        long[] jArr = this.excludeUntilTimes;
        jArr[i] = Math.max(jArr[i], t0.c(jElapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final androidx.media3.common.a getFormat(int i) {
        return this.formats[i];
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final int getIndexInTrackGroup(int i) {
        return this.tracks[i];
    }

    protected final boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public final androidx.media3.common.a getSelectedFormat() {
        return this.formats[getSelectedIndex()];
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public final int getSelectedIndexInTrackGroup() {
        return this.tracks[getSelectedIndex()];
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final e0 getTrackGroup() {
        return this.group;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = (System.identityHashCode(this.group) * 31) + Arrays.hashCode(this.tracks);
        }
        return this.hashCode;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final int indexOf(androidx.media3.common.a aVar) {
        for (int i = 0; i < this.length; i++) {
            if (this.formats[i] == aVar) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public boolean isTrackExcluded(int i, long j) {
        return this.excludeUntilTimes[i] > j;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final int length() {
        return this.tracks.length;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void onPlayWhenReadyChanged(boolean z) {
        this.playWhenReady = z;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void onPlaybackSpeed(float f) {
    }

    public c(e0 e0Var, int[] iArr, int i) {
        com.google.common.base.p.y(iArr.length > 0);
        this.type = i;
        this.group = (e0) com.google.common.base.p.s(e0Var);
        int length = iArr.length;
        this.length = length;
        this.formats = new androidx.media3.common.a[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.formats[i2] = e0Var.a(iArr[i2]);
        }
        Arrays.sort(this.formats, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.a((androidx.media3.common.a) obj, (androidx.media3.common.a) obj2);
            }
        });
        this.tracks = new int[this.length];
        int i3 = 0;
        while (true) {
            int i4 = this.length;
            if (i3 >= i4) {
                this.excludeUntilTimes = new long[i4];
                this.playWhenReady = false;
                return;
            } else {
                this.tracks[i3] = e0Var.b(this.formats[i3]);
                i3++;
            }
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final int indexOf(int i) {
        for (int i2 = 0; i2 < this.length; i2++) {
            if (this.tracks[i2] == i) {
                return i2;
            }
        }
        return -1;
    }
}
