package u7;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f extends u7.b {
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
        public static c b(e0 e0Var) {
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
            long jS2 = e0Var.S();
            boolean z5 = true;
            if ((e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) == 0) {
                z5 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z5) {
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
                int iQ2 = e0Var.Q();
                boolean z10 = (iQ2 & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
                boolean z11 = (iQ2 & 64) != 0 ? z5 : false;
                boolean z12 = (iQ2 & 32) != 0 ? z5 : false;
                long jS3 = z11 ? e0Var.S() : -9223372036854775807L;
                if (!z11) {
                    int iQ3 = e0Var.Q();
                    ArrayList arrayList3 = new ArrayList(iQ3);
                    int i3 = 0;
                    while (i3 < iQ3) {
                        arrayList3.add(new b(e0Var.Q(), e0Var.S()));
                        i3++;
                        iQ3 = iQ3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z12) {
                    long jQ = e0Var.Q();
                    boolean z13 = (128 & jQ) != 0;
                    jS = ((((jQ & 1) << 32) | e0Var.S()) * 1000) / 90;
                    z4 = z13;
                } else {
                    z4 = false;
                    jS = -9223372036854775807L;
                }
                int iY = e0Var.Y();
                int iQ4 = e0Var.Q();
                boolean z14 = z10;
                z3 = z4;
                z = z14;
                iQ = e0Var.Q();
                long j3 = jS3;
                i = iY;
                i2 = iQ4;
                long j4 = jS;
                arrayList = arrayList2;
                z2 = z11;
                j = j3;
                j2 = j4;
            }
            return new c(jS2, z5, z, z2, arrayList, j, z3, j2, i, i2, iQ);
        }
    }

    private f(List<c> list) {
        this.a = Collections.unmodifiableList(list);
    }

    static f d(e0 e0Var) {
        int iQ = e0Var.Q();
        ArrayList arrayList = new ArrayList(iQ);
        for (int i = 0; i < iQ; i++) {
            arrayList.add(c.b(e0Var));
        }
        return new f(arrayList);
    }
}
