package c7;

import b7.a1;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: classes13.dex */
public final class c implements g.b {
    private final int[] a;
    private final a1[] b;

    public c(int[] iArr, a1[] a1VarArr) {
        this.a = iArr;
        this.b = a1VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.b.length];
        int i = 0;
        while (true) {
            a1[] a1VarArr = this.b;
            if (i >= a1VarArr.length) {
                return iArr;
            }
            iArr[i] = a1VarArr[i].J();
            i++;
        }
    }

    public void b(long j) {
        for (a1 a1Var : this.b) {
            a1Var.c0(j);
        }
    }

    @Override // c7.g.b
    public u0 track(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                t.c("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new j7.o();
            }
            if (i2 == iArr[i3]) {
                return this.b[i3];
            }
            i3++;
        }
    }
}
