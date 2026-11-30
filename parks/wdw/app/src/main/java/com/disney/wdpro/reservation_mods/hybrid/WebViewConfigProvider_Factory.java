package com.disney.wdpro.reservation_mods.hybrid;

import com.disney.wdpro.reservation_mods.ReservationModsConfiguration;
import en.f;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class WebViewConfigProvider_Factory implements e<WebViewConfigProvider> {
    private final j<ReservationModsConfiguration> configurationProvider;
    private final j<f> decryptionHandlerProvider;

    private WebViewConfigProvider_Factory(j<ReservationModsConfiguration> jVar, j<f> jVar2) {
        this.configurationProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
    }

    public static WebViewConfigProvider_Factory create(j<ReservationModsConfiguration> jVar, j<f> jVar2) {
        return new WebViewConfigProvider_Factory(jVar, jVar2);
    }

    public static WebViewConfigProvider newInstance(ReservationModsConfiguration reservationModsConfiguration, f fVar) {
        return new WebViewConfigProvider(reservationModsConfiguration, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WebViewConfigProvider m103get() {
        return newInstance((ReservationModsConfiguration) this.configurationProvider.get(), (f) this.decryptionHandlerProvider.get());
    }
}
