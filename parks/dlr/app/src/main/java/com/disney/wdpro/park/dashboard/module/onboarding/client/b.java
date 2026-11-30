package com.disney.wdpro.park.dashboard.module.onboarding.client;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements tk0.e<a> {
    private final j<com.disney.wdpro.support.permissions.b> bluetoothSettingsHelperProvider;

    private b(j<com.disney.wdpro.support.permissions.b> jVar) {
        this.bluetoothSettingsHelperProvider = jVar;
    }

    public static b a(j<com.disney.wdpro.support.permissions.b> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.support.permissions.b bVar) {
        return new a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.support.permissions.b) this.bluetoothSettingsHelperProvider.get());
    }
}
