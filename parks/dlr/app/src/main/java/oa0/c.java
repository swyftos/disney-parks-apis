package oa0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class c {
    public static final ya0.g0 a = c(16);
    public static final ya0.g0 b = c(32);
    public static final ya0.g0 c = b(16, 16);
    public static final ya0.g0 d = b(32, 16);
    public static final ya0.g0 e;
    public static final ya0.g0 f;
    public static final ya0.g0 g;
    public static final ya0.g0 h;

    static {
        ya0.a0 a0Var = ya0.a0.SHA256;
        e = a(16, 16, 32, 16, a0Var);
        f = a(32, 16, 32, 32, a0Var);
        ya0.g0.b bVarS = ya0.g0.X().s(e0.d());
        ya0.o0 o0Var = ya0.o0.TINK;
        g = bVarS.r(o0Var).e();
        h = ya0.g0.X().s(t1.d()).r(o0Var).e();
    }

    public static ya0.g0 a(int i, int i2, int i3, int i4, ya0.a0 a0Var) {
        ya0.j jVarE = ya0.j.V().s(ya0.k.T().r(i2).e()).r(i).e();
        return ya0.g0.X().t(ya0.e.U().r(jVarE).s(ya0.c0.W().s(ya0.d0.V().r(a0Var).s(i4).e()).r(i3).e()).e().toByteString()).s(k.b()).r(ya0.o0.TINK).e();
    }

    public static ya0.g0 b(int i, int i2) {
        return ya0.g0.X().t(ya0.m.U().r(i).s(ya0.n.T().r(i2).e()).e().toByteString()).s(p.c()).r(ya0.o0.TINK).e();
    }

    public static ya0.g0 c(int i) {
        return ya0.g0.X().t(ya0.s.T().r(i).e().toByteString()).s(u.c()).r(ya0.o0.TINK).e();
    }
}
