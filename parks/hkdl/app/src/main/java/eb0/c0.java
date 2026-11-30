package eb0;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class c0 implements b {
    private final fb0.g0 a;
    private final fb0.g0 b;
    private final fb0.g0 c;

    c0(fb0.g0 g0Var, fb0.g0 g0Var2, fb0.g0 g0Var3) {
        this.a = g0Var;
        this.b = g0Var2;
        this.c = g0Var3;
    }

    private final b d() {
        return this.c.zza() != null ? (b) this.b.zza() : (b) this.a.zza();
    }

    @Override // eb0.b
    public final void a(e eVar) {
        d().a(eVar);
    }

    @Override // eb0.b
    public final Set<String> b() {
        return d().b();
    }

    @Override // eb0.b
    public final void c(e eVar) {
        d().c(eVar);
    }
}
