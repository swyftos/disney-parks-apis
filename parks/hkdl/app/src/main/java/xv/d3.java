package xv;

import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d3 implements dl0.e<b30.j> {
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final c2 module;

    private d3(c2 c2Var, dl0.j<js.j> jVar) {
        this.module = c2Var;
        this.experienceRepositoryProvider = jVar;
    }

    public static d3 a(c2 c2Var, dl0.j<js.j> jVar) {
        return new d3(c2Var, jVar);
    }

    public static b30.j c(c2 c2Var, Provider<js.j> provider) {
        return (b30.j) dl0.i.e(c2Var.A(provider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b30.j get() {
        return c(this.module, this.experienceRepositoryProvider);
    }
}
