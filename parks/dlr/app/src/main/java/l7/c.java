package l7;

import h6.c0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class c implements a {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    private c(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static c b(c0 c0Var) {
        int iD = c0Var.D();
        c0Var.g0(8);
        int iD2 = c0Var.D();
        int iD3 = c0Var.D();
        c0Var.g0(4);
        int iD4 = c0Var.D();
        c0Var.g0(12);
        return new c(iD, iD2, iD3, iD4);
    }

    public boolean a() {
        return (this.b & 16) == 16;
    }

    @Override // l7.a
    public int getType() {
        return 1751742049;
    }
}
