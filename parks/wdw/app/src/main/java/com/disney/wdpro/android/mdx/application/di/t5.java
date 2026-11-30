package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.folio.business.FolioEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class t5 implements jm0.e<FolioEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private t5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static t5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new t5(f5Var, jVar);
    }

    public static FolioEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (FolioEnvironment) jm0.i.e(f5Var.o(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FolioEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
