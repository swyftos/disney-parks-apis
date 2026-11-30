package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class q6 implements jm0.e<com.disney.wdpro.park.settings.y> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final f5 module;

    private q6(f5 f5Var, jm0.j<c5> jVar) {
        this.module = f5Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static q6 a(f5 f5Var, jm0.j<c5> jVar) {
        return new q6(f5Var, jVar);
    }

    public static com.disney.wdpro.park.settings.y c(f5 f5Var, c5 c5Var) {
        return (com.disney.wdpro.park.settings.y) jm0.i.e(f5Var.L(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.y get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
