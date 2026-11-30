package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.service.manager.VnManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderSynchronousModule_ProvideSyncVnManagerFactory implements tk0.e<VnManager> {
    private final tk0.j<VnManagerImpl> implProvider;
    private final MobileOrderSynchronousModule module;

    private MobileOrderSynchronousModule_ProvideSyncVnManagerFactory(MobileOrderSynchronousModule mobileOrderSynchronousModule, tk0.j<VnManagerImpl> jVar) {
        this.module = mobileOrderSynchronousModule;
        this.implProvider = jVar;
    }

    public static MobileOrderSynchronousModule_ProvideSyncVnManagerFactory create(MobileOrderSynchronousModule mobileOrderSynchronousModule, tk0.j<VnManagerImpl> jVar) {
        return new MobileOrderSynchronousModule_ProvideSyncVnManagerFactory(mobileOrderSynchronousModule, jVar);
    }

    public static VnManager provideSyncVnManager(MobileOrderSynchronousModule mobileOrderSynchronousModule, VnManagerImpl vnManagerImpl) {
        return (VnManager) tk0.i.e(mobileOrderSynchronousModule.provideSyncVnManager(vnManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnManager m1250get() {
        return provideSyncVnManager(this.module, (VnManagerImpl) this.implProvider.get());
    }
}
