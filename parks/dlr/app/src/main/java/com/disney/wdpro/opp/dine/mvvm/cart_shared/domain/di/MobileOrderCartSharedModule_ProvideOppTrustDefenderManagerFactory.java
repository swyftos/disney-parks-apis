package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di;

import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartSharedModule_ProvideOppTrustDefenderManagerFactory implements e<OppTrustDefenderManager> {
    private final j<OppTrustDefenderManagerImpl> implProvider;
    private final MobileOrderCartSharedModule module;

    private MobileOrderCartSharedModule_ProvideOppTrustDefenderManagerFactory(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<OppTrustDefenderManagerImpl> jVar) {
        this.module = mobileOrderCartSharedModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartSharedModule_ProvideOppTrustDefenderManagerFactory create(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<OppTrustDefenderManagerImpl> jVar) {
        return new MobileOrderCartSharedModule_ProvideOppTrustDefenderManagerFactory(mobileOrderCartSharedModule, jVar);
    }

    public static OppTrustDefenderManager provideOppTrustDefenderManager(MobileOrderCartSharedModule mobileOrderCartSharedModule, OppTrustDefenderManagerImpl oppTrustDefenderManagerImpl) {
        return (OppTrustDefenderManager) i.e(mobileOrderCartSharedModule.provideOppTrustDefenderManager(oppTrustDefenderManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppTrustDefenderManager m71get() {
        return provideOppTrustDefenderManager(this.module, (OppTrustDefenderManagerImpl) this.implProvider.get());
    }
}
