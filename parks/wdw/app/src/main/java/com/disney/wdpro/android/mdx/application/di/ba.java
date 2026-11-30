package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class ba implements jm0.e<PhotoPassPlusEnvironment> {
    private final aa module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private ba(aa aaVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = aaVar;
        this.wdwEnvironmentProvider = jVar;
    }

    public static ba a(aa aaVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new ba(aaVar, jVar);
    }

    public static PhotoPassPlusEnvironment c(aa aaVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (PhotoPassPlusEnvironment) jm0.i.e(aaVar.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassPlusEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
