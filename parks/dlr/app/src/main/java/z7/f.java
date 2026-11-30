package z7;

import h6.c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f extends z7.b {
    public final List<c> a;

    public static final class b {
        public final int a;
        public final long b;

        private b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    public static final class c {
        public final long a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final long e;
        public final List<b> f;
        public final boolean g;
        public final long h;
        public final int i;
        public final int j;
        public final int k;

        private c(long j, boolean z, boolean z2, boolean z3, List<b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.a = j;
            this.b = z;
            this.c = z2;
            this.d = z3;
            this.f = Collections.unmodifiableList(list);
            this.e = j2;
            this.g = z4;
            this.h = j3;
            this.i = i;
            this.j = i2;
            this.k = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c b(c0 c0Var) {
            ArrayList arrayList;
            boolean z;
            boolean z2;
            long j;
            boolean z3;
            long j2;
            int i;
            int i2;
            int iQ;
            boolean z4;
            long jS;
            long jS2 = c0Var.S();
            boolean z10 = true;
            if ((c0Var.Q() & 128) == 0) {
                z10 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z10) {
                arrayList = arrayList2;
                z = false;
                z2 = false;
                j = -9223372036854775807L;
                z3 = false;
                j2 = -9223372036854775807L;
                i = 0;
                i2 = 0;
                iQ = 0;
            } else {
                int iQ2 = c0Var.Q();
                boolean z11 = (iQ2 & 128) != 0;
                boolean z12 = (iQ2 & 64) != 0 ? z10 : false;
                boolean z13 = (iQ2 & 32) != 0 ? z10 : false;
                long jS3 = z12 ? c0Var.S() : -9223372036854775807L;
                if (!z12) {
                    int iQ3 = c0Var.Q();
                    ArrayList arrayList3 = new ArrayList(iQ3);
                    int i3 = 0;
                    while (i3 < iQ3) {
                        arrayList3.add(new b(c0Var.Q(), c0Var.S()));
                        i3++;
                        iQ3 = iQ3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z13) {
                    long jQ = c0Var.Q();
                    boolean z14 = (128 & jQ) != 0;
                    jS = ((((jQ & 1) << 32) | c0Var.S()) * 1000) / 90;
                    z4 = z14;
                } else {
                    z4 = false;
                    jS = -9223372036854775807L;
                }
                int iY = c0Var.Y();
                int iQ4 = c0Var.Q();
                boolean z15 = z11;
                z3 = z4;
                z = z15;
                iQ = c0Var.Q();
                long j3 = jS3;
                i = iY;
                i2 = iQ4;
                long j4 = jS;
                arrayList = arrayList2;
                z2 = z12;
                j = j3;
                j2 = j4;
            }
            return new c(jS2, z10, z, z2, arrayList, j, z3, j2, i, i2, iQ);
        }
    }

    private f(List<c> list) {
        this.a = Collections.unmodifiableList(list);
    }

    static f b(c0 c0Var) {
        int iQ = c0Var.Q();
        ArrayList arrayList = new ArrayList(iQ);
        for (int i = 0; i < iQ; i++) {
            arrayList.add(c.b(c0Var));
        }
        return new f(arrayList);
    }
}
