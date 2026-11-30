package e7;

import android.os.SystemClock;
import e6.e0;
import h6.q0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public abstract class c implements r {
    protected final e0 a;
    protected final int b;
    protected final int[] c;
    private final int d;
    private final androidx.media3.common.a[] e;
    private final long[] f;
    private int g;
    private boolean h;

    public c(e0 e0Var, int... iArr) {
        this(e0Var, iArr, 0);
    }

    public static /* synthetic */ int f(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        return aVar2.j - aVar.j;
    }

    @Override // e7.r
    public boolean a(int i, long j) {
        return this.f[i] > j;
    }

    @Override // e7.r
    public boolean b(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zA) {
            zA = (i2 == i || a(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.f;
        jArr[i] = Math.max(jArr[i], q0.c(jElapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // e7.r
    public void disable() {
    }

    @Override // e7.v
    public final int e(androidx.media3.common.a aVar) {
        for (int i = 0; i < this.b; i++) {
            if (this.e[i] == aVar) {
                return i;
            }
        }
        return -1;
    }

    @Override // e7.r
    public void enable() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.a.equals(cVar.a) && Arrays.equals(this.c, cVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // e7.r
    public int evaluateQueueSize(long j, List<? extends c7.n> list) {
        return list.size();
    }

    @Override // e7.v
    public final androidx.media3.common.a getFormat(int i) {
        return this.e[i];
    }

    @Override // e7.v
    public final int getIndexInTrackGroup(int i) {
        return this.c[i];
    }

    @Override // e7.r
    public final androidx.media3.common.a getSelectedFormat() {
        return this.e[getSelectedIndex()];
    }

    @Override // e7.r
    public final int getSelectedIndexInTrackGroup() {
        return this.c[getSelectedIndex()];
    }

    @Override // e7.v
    public final e0 getTrackGroup() {
        return this.a;
    }

    public int hashCode() {
        if (this.g == 0) {
            this.g = (System.identityHashCode(this.a) * 31) + Arrays.hashCode(this.c);
        }
        return this.g;
    }

    @Override // e7.v
    public final int indexOf(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // e7.v
    public final int length() {
        return this.c.length;
    }

    @Override // e7.r
    public void onPlayWhenReadyChanged(boolean z) {
        this.h = z;
    }

    @Override // e7.r
    public void onPlaybackSpeed(float f) {
    }

    public c(e0 e0Var, int[] iArr, int i) {
        com.google.common.base.s.y(iArr.length > 0);
        this.d = i;
        this.a = (e0) com.google.common.base.s.s(e0Var);
        int length = iArr.length;
        this.b = length;
        this.e = new androidx.media3.common.a[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.e[i2] = e0Var.a(iArr[i2]);
        }
        Arrays.sort(this.e, new Comparator() { // from class: e7.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.f((androidx.media3.common.a) obj, (androidx.media3.common.a) obj2);
            }
        });
        this.c = new int[this.b];
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            if (i3 >= i4) {
                this.f = new long[i4];
                this.h = false;
                return;
            } else {
                this.c[i3] = e0Var.b(this.e[i3]);
                i3++;
            }
        }
    }
}
