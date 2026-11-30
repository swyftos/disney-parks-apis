package com.disney.wdpro.ma.das.services.di;

import com.disney.wdpro.ma.das.services.auth.AuthenticationManagerSwidProvider;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import com.google.common.base.p;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes7.dex */
public final class DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory implements e<DisneyMagicAccessAuthProvider> {
    private final j<AuthenticationManagerSwidProvider> defaultProvider;
    private final j<p<DisneyMagicAccessAuthProvider>> overrideProvider;

    private DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory(j<p<DisneyMagicAccessAuthProvider>> jVar, j<AuthenticationManagerSwidProvider> jVar2) {
        this.overrideProvider = jVar;
        this.defaultProvider = jVar2;
    }

    public static DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory create(j<p<DisneyMagicAccessAuthProvider>> jVar, j<AuthenticationManagerSwidProvider> jVar2) {
        return new DasGuestAuthModule_Companion_ProvidesGuestAuth$ma_das_services_releaseFactory(jVar, jVar2);
    }

    public static DisneyMagicAccessAuthProvider providesGuestAuth$ma_das_services_release(p<DisneyMagicAccessAuthProvider> pVar, AuthenticationManagerSwidProvider authenticationManagerSwidProvider) {
        return (DisneyMagicAccessAuthProvider) i.e(DasGuestAuthModule.INSTANCE.providesGuestAuth$ma_das_services_release(pVar, authenticationManagerSwidProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyMagicAccessAuthProvider m20get() {
        return providesGuestAuth$ma_das_services_release((p) this.overrideProvider.get(), (AuthenticationManagerSwidProvider) this.defaultProvider.get());
    }
}
