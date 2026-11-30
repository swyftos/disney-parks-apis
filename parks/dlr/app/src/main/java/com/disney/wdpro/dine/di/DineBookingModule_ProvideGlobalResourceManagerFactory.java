package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.dine.service.manager.cms.GlobalResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideGlobalResourceManagerFactory implements e<GlobalResourceManager> {
    private final DineBookingModule module;
    private final j<CommerceGlobalRepository> repositoryProvider;

    private DineBookingModule_ProvideGlobalResourceManagerFactory(DineBookingModule dineBookingModule, j<CommerceGlobalRepository> jVar) {
        this.module = dineBookingModule;
        this.repositoryProvider = jVar;
    }

    public static DineBookingModule_ProvideGlobalResourceManagerFactory create(DineBookingModule dineBookingModule, j<CommerceGlobalRepository> jVar) {
        return new DineBookingModule_ProvideGlobalResourceManagerFactory(dineBookingModule, jVar);
    }

    public static GlobalResourceManager provideGlobalResourceManager(DineBookingModule dineBookingModule, CommerceGlobalRepository commerceGlobalRepository) {
        return (GlobalResourceManager) i.e(dineBookingModule.provideGlobalResourceManager(commerceGlobalRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalResourceManager m80get() {
        return provideGlobalResourceManager(this.module, (CommerceGlobalRepository) this.repositoryProvider.get());
    }
}
