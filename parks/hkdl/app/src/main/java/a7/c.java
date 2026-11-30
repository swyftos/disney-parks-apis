package a7;

import e7.u0;
import z5.v;
import z6.a1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    @Override // a7.g.b
    public u0 d(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                v.c("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new e7.o();
            }
            if (i2 == iArr[i3]) {
                return this.b[i3];
            }
            i3++;
        }
    }
}
