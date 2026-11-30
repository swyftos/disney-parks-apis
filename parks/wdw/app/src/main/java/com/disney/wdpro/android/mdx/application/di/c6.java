package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class c6 implements jm0.e<com.disney.wdpro.park.settings.u> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final f5 module;

    private c6(f5 f5Var, jm0.j<c5> jVar) {
        this.module = f5Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static c6 a(f5 f5Var, jm0.j<c5> jVar) {
        return new c6(f5Var, jVar);
    }

    public static com.disney.wdpro.park.settings.u c(f5 f5Var, c5 c5Var) {
        return (com.disney.wdpro.park.settings.u) jm0.i.e(f5Var.x(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.u get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
