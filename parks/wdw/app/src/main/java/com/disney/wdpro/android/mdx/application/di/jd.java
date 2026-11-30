package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class jd implements jm0.e<ScanAndGoEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final hd module;

    private jd(hd hdVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = hdVar;
        this.environmentProvider = jVar;
    }

    public static jd a(hd hdVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new jd(hdVar, jVar);
    }

    public static ScanAndGoEnvironment c(hd hdVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (ScanAndGoEnvironment) jm0.i.e(hdVar.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScanAndGoEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
