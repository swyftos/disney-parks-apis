package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class od implements jm0.e<GuestParkingEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final md module;

    private od(md mdVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = mdVar;
        this.environmentProvider = jVar;
    }

    public static od a(md mdVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new od(mdVar, jVar);
    }

    public static GuestParkingEnvironment c(md mdVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (GuestParkingEnvironment) jm0.i.e(mdVar.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GuestParkingEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
