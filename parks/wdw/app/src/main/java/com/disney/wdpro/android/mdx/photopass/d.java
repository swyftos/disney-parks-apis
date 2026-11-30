package com.disney.wdpro.android.mdx.photopass;

import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class d implements jm0.e<PhotoPassEnvironment> {
    private final b module;
    private final j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private d(b bVar, j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = bVar;
        this.wdwEnvironmentProvider = jVar;
    }

    public static d a(b bVar, j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new d(bVar, jVar);
    }

    public static PhotoPassEnvironment c(b bVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (PhotoPassEnvironment) i.e(bVar.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
