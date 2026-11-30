package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderSynchronousModule_ProvidesSyncOppProfileManagerFactory implements tk0.e<OppProfileManager> {
    private final tk0.j<OppProfileManagerImpl> implProvider;
    private final MobileOrderSynchronousModule module;

    private MobileOrderSynchronousModule_ProvidesSyncOppProfileManagerFactory(MobileOrderSynchronousModule mobileOrderSynchronousModule, tk0.j<OppProfileManagerImpl> jVar) {
        this.module = mobileOrderSynchronousModule;
        this.implProvider = jVar;
    }

    public static MobileOrderSynchronousModule_ProvidesSyncOppProfileManagerFactory create(MobileOrderSynchronousModule mobileOrderSynchronousModule, tk0.j<OppProfileManagerImpl> jVar) {
        return new MobileOrderSynchronousModule_ProvidesSyncOppProfileManagerFactory(mobileOrderSynchronousModule, jVar);
    }

    public static OppProfileManager providesSyncOppProfileManager(MobileOrderSynchronousModule mobileOrderSynchronousModule, OppProfileManagerImpl oppProfileManagerImpl) {
        return (OppProfileManager) tk0.i.e(mobileOrderSynchronousModule.providesSyncOppProfileManager(oppProfileManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppProfileManager m1251get() {
        return providesSyncOppProfileManager(this.module, (OppProfileManagerImpl) this.implProvider.get());
    }
}
