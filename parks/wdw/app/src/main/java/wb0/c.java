package wb0;

/* JADX INFO: loaded from: classes34.dex */
public final class c {
    public static final gc0.g0 a = c(16);
    public static final gc0.g0 b = c(32);
    public static final gc0.g0 c = b(16, 16);
    public static final gc0.g0 d = b(32, 16);
    public static final gc0.g0 e;
    public static final gc0.g0 f;
    public static final gc0.g0 g;
    public static final gc0.g0 h;

    static {
        gc0.a0 a0Var = gc0.a0.SHA256;
        e = a(16, 16, 32, 16, a0Var);
        f = a(32, 16, 32, 32, a0Var);
        gc0.g0.b bVarS = gc0.g0.X().s(e0.d());
        gc0.o0 o0Var = gc0.o0.TINK;
        g = (gc0.g0) bVarS.r(o0Var).e();
        h = (gc0.g0) gc0.g0.X().s(t1.d()).r(o0Var).e();
    }

    public static gc0.g0 a(int i, int i2, int i3, int i4, gc0.a0 a0Var) {
        gc0.j jVar = (gc0.j) gc0.j.V().s((gc0.k) gc0.k.T().r(i2).e()).r(i).e();
        return (gc0.g0) gc0.g0.X().t(((gc0.e) gc0.e.U().r(jVar).s((gc0.c0) gc0.c0.W().s((gc0.d0) gc0.d0.V().r(a0Var).s(i4).e()).r(i3).e()).e()).toByteString()).s(k.b()).r(gc0.o0.TINK).e();
    }

    public static gc0.g0 b(int i, int i2) {
        return (gc0.g0) gc0.g0.X().t(((gc0.m) gc0.m.U().r(i).s((gc0.n) gc0.n.T().r(i2).e()).e()).toByteString()).s(p.c()).r(gc0.o0.TINK).e();
    }

    public static gc0.g0 c(int i) {
        return (gc0.g0) gc0.g0.X().t(((gc0.s) gc0.s.T().r(i).e()).toByteString()).s(u.c()).r(gc0.o0.TINK).e();
    }
}
