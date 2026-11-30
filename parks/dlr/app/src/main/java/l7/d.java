package l7;

import h6.c0;
import h6.q0;
import h6.t;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    public static d c(c0 c0Var) {
        int iD = c0Var.D();
        c0Var.g0(12);
        int iD2 = c0Var.D();
        int iD3 = c0Var.D();
        int iD4 = c0Var.D();
        c0Var.g0(4);
        int iD5 = c0Var.D();
        int iD6 = c0Var.D();
        c0Var.g0(4);
        return new d(iD, iD2, iD3, iD4, iD5, iD6, c0Var.D());
    }

    public long a() {
        return q0.j1(this.e, ((long) this.c) * 1000000, this.d);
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
        t.h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.a));
        return -1;
    }

    @Override // l7.a
    public int getType() {
        return 1752331379;
    }
}
