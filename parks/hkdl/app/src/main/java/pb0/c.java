package pb0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c {
    public static final zb0.g0 a = c(16);
    public static final zb0.g0 b = c(32);
    public static final zb0.g0 c = b(16, 16);
    public static final zb0.g0 d = b(32, 16);
    public static final zb0.g0 e;
    public static final zb0.g0 f;
    public static final zb0.g0 g;
    public static final zb0.g0 h;

    static {
        zb0.a0 a0Var = zb0.a0.SHA256;
        e = a(16, 16, 32, 16, a0Var);
        f = a(32, 16, 32, 32, a0Var);
        zb0.g0.b bVarT = zb0.g0.Y().t(e0.d());
        zb0.o0 o0Var = zb0.o0.TINK;
        g = bVarT.s(o0Var).build();
        h = zb0.g0.Y().t(t1.d()).s(o0Var).build();
    }

    public static zb0.g0 a(int i, int i2, int i3, int i4, zb0.a0 a0Var) {
        zb0.j jVarBuild = zb0.j.W().t(zb0.k.U().s(i2).build()).s(i).build();
        return zb0.g0.Y().u(zb0.e.V().s(jVarBuild).t(zb0.c0.X().t(zb0.d0.W().s(a0Var).t(i4).build()).s(i3).build()).build().toByteString()).t(k.b()).s(zb0.o0.TINK).build();
    }

    public static zb0.g0 b(int i, int i2) {
        return zb0.g0.Y().u(zb0.m.V().s(i).t(zb0.n.U().s(i2).build()).build().toByteString()).t(p.c()).s(zb0.o0.TINK).build();
    }

    public static zb0.g0 c(int i) {
        return zb0.g0.Y().u(zb0.s.U().s(i).build().toByteString()).t(u.c()).s(zb0.o0.TINK).build();
    }
}
