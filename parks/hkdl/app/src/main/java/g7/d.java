package g7;

import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d implements a {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    private d(int i, int i2, int i3, int i4, int i5, int i10, int i11) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i10;
        this.g = i11;
    }

    public static d c(e0 e0Var) {
        int iD = e0Var.D();
        e0Var.g0(12);
        int iD2 = e0Var.D();
        int iD3 = e0Var.D();
        int iD4 = e0Var.D();
        e0Var.g0(4);
        int iD5 = e0Var.D();
        int iD6 = e0Var.D();
        e0Var.g0(4);
        return new d(iD, iD2, iD3, iD4, iD5, iD6, e0Var.D());
    }

    public long a() {
        return t0.k1(this.e, ((long) this.c) * 1000000, this.d);
    }

    public int b() {
        int i = this.a;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        v.h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.a));
        return -1;
    }

    @Override // g7.a
    public int getType() {
        return 1752331379;
    }
}
