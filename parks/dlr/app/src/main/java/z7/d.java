package z7;

import h6.c0;
import h6.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d extends z7.b {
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

    private d(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<b> list, boolean z10, long j4, int i, int i2, int i3) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j2;
        this.g = j3;
        this.h = Collections.unmodifiableList(list);
        this.i = z10;
        this.j = j4;
        this.k = i;
        this.l = i2;
        this.m = i3;
    }

    static d b(c0 c0Var, long j, l0 l0Var) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int iQ;
        int iQ2;
        boolean z10;
        long jS = c0Var.S();
        boolean z11 = (c0Var.Q() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jS2 = -9223372036854775807L;
        if (z11) {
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
            int iQ3 = c0Var.Q();
            boolean z12 = (iQ3 & 128) != 0;
            boolean z13 = (iQ3 & 64) != 0;
            boolean z14 = (iQ3 & 32) != 0;
            boolean z15 = (iQ3 & 16) != 0;
            long jC = (!z13 || z15) ? -9223372036854775807L : g.c(c0Var, j);
            if (!z13) {
                int iQ4 = c0Var.Q();
                ArrayList arrayList = new ArrayList(iQ4);
                int i2 = 0;
                while (i2 < iQ4) {
                    int iQ5 = c0Var.Q();
                    long jC2 = !z15 ? g.c(c0Var, j) : -9223372036854775807L;
                    arrayList.add(new b(iQ5, jC2, l0Var.b(jC2)));
                    i2++;
                    iQ4 = iQ4;
                }
                list2 = arrayList;
            }
            if (z14) {
                long jQ = c0Var.Q();
                boolean z16 = (128 & jQ) != 0;
                jS2 = ((((jQ & 1) << 32) | c0Var.S()) * 1000) / 90;
                z10 = z16;
            } else {
                z10 = false;
            }
            int iY = c0Var.Y();
            long j3 = jC;
            j2 = jS2;
            jS2 = j3;
            iQ = c0Var.Q();
            iQ2 = c0Var.Q();
            i = iY;
            z4 = z10;
            z = z12;
            z2 = z13;
            list = list2;
            z3 = z15;
        }
        return new d(jS, z11, z, z2, z3, jS2, l0Var.b(jS2), list, z4, j2, i, iQ, iQ2);
    }

    @Override // z7.b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f + ", programSplicePlaybackPositionUs= " + this.g + " }";
    }
}
