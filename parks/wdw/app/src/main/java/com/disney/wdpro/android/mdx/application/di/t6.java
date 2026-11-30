package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class t6 implements jm0.e<com.disney.wdpro.android.mdx.application.settings.e> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.commons.settings.b> settingsProvider;

    private t6(f5 f5Var, jm0.j<com.disney.wdpro.commons.settings.b> jVar) {
        this.module = f5Var;
        this.settingsProvider = jVar;
    }

    public static t6 a(f5 f5Var, jm0.j<com.disney.wdpro.commons.settings.b> jVar) {
        return new t6(f5Var, jVar);
    }

    public static com.disney.wdpro.android.mdx.application.settings.e c(f5 f5Var, com.disney.wdpro.commons.settings.b bVar) {
        return (com.disney.wdpro.android.mdx.application.settings.e) jm0.i.e(f5Var.O(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.application.settings.e get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.settingsProvider.get());
    }
}
