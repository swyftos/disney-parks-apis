package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class i6 implements jm0.e<com.disney.wdpro.commons.settings.d> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final f5 module;

    private i6(f5 f5Var, jm0.j<c5> jVar) {
        this.module = f5Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static i6 a(f5 f5Var, jm0.j<c5> jVar) {
        return new i6(f5Var, jVar);
    }

    public static com.disney.wdpro.commons.settings.d c(f5 f5Var, c5 c5Var) {
        return (com.disney.wdpro.commons.settings.d) jm0.i.e(f5Var.D(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.d get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
