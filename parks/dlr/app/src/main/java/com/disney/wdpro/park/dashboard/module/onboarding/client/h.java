package com.disney.wdpro.park.dashboard.module.onboarding.client;

import com.disney.wdpro.support.permissions.n;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class h implements tk0.e<g> {
    private final j<n> notificationsSettingsHelperProvider;

    private h(j<n> jVar) {
        this.notificationsSettingsHelperProvider = jVar;
    }

    public static h a(j<n> jVar) {
        return new h(jVar);
    }

    public static g c(n nVar) {
        return new g(nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((n) this.notificationsSettingsHelperProvider.get());
    }
}
