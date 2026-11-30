package com.disney.wdpro.ma.das.services.di;

import com.disney.wdpro.ma.das.services.auth.AuthenticationManagerSwidProvider;
import com.google.common.base.m;
import dl0.e;
import dl0.i;
import dl0.j;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory implements e<b> {
    private final j<AuthenticationManagerSwidProvider> defaultProvider;
    private final j<m<b>> overrideProvider;

    private DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory(j<m<b>> jVar, j<AuthenticationManagerSwidProvider> jVar2) {
        this.overrideProvider = jVar;
        this.defaultProvider = jVar2;
    }

    public static DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory create(j<m<b>> jVar, j<AuthenticationManagerSwidProvider> jVar2) {
        return new DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory(jVar, jVar2);
    }

    public static b providesGuestAuth$ma_das_services_release(m<b> mVar, AuthenticationManagerSwidProvider authenticationManagerSwidProvider) {
        return (b) i.e(DasGuestAuthModule.INSTANCE.providesGuestAuth$ma_das_services_release(mVar, authenticationManagerSwidProvider));
    }

    public b get() {
        return providesGuestAuth$ma_das_services_release((m) this.overrideProvider.get(), (AuthenticationManagerSwidProvider) this.defaultProvider.get());
    }
}
