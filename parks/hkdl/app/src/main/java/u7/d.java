package u7;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z5.e0;
import z5.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d extends u7.b {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final List<b> h;
    public final boolean i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;

    public static final class b {
        public final int a;
        public final long b;
        public final long c;

        private b(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }
    }

    private d(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j2;
        this.g = j3;
        this.h = Collections.unmodifiableList(list);
        this.i = z5;
        this.j = j4;
        this.k = i;
        this.l = i2;
        this.m = i3;
    }

    static d d(e0 e0Var, long j, o0 o0Var) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int iQ;
        int iQ2;
        boolean z5;
        long jS = e0Var.S();
        boolean z10 = (e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jS2 = -9223372036854775807L;
        if (z10) {
            list = list2;
            j2 = -9223372036854775807L;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i = 0;
            iQ = 0;
            iQ2 = 0;
        } else {
            int iQ3 = e0Var.Q();
            boolean z11 = (iQ3 & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
            boolean z12 = (iQ3 & 64) != 0;
            boolean z13 = (iQ3 & 32) != 0;
            boolean z14 = (iQ3 & 16) != 0;
            long jE = (!z12 || z14) ? -9223372036854775807L : g.e(e0Var, j);
            if (!z12) {
                int iQ4 = e0Var.Q();
                ArrayList arrayList = new ArrayList(iQ4);
                int i2 = 0;
                while (i2 < iQ4) {
                    int iQ5 = e0Var.Q();
                    long jE2 = !z14 ? g.e(e0Var, j) : -9223372036854775807L;
                    arrayList.add(new b(iQ5, jE2, o0Var.b(jE2)));
                    i2++;
                    iQ4 = iQ4;
                }
                list2 = arrayList;
            }
            if (z13) {
                long jQ = e0Var.Q();
                boolean z15 = (128 & jQ) != 0;
                jS2 = ((((jQ & 1) << 32) | e0Var.S()) * 1000) / 90;
                z5 = z15;
            } else {
                z5 = false;
            }
            int iY = e0Var.Y();
            long j3 = jE;
            j2 = jS2;
            jS2 = j3;
            iQ = e0Var.Q();
            iQ2 = e0Var.Q();
            i = iY;
            z4 = z5;
            z = z11;
            z2 = z12;
            list = list2;
            z3 = z14;
        }
        return new d(jS, z10, z, z2, z3, jS2, o0Var.b(jS2), list, z4, j2, i, iQ, iQ2);
    }

    @Override // u7.b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f + ", programSplicePlaybackPositionUs= " + this.g + " }";
    }
}
