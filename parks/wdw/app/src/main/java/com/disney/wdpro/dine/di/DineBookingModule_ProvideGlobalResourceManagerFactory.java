package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.dine.service.manager.cms.GlobalResourceManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public GlobalResourceManager m116get() {
        return provideGlobalResourceManager(this.module, (CommerceGlobalRepository) this.repositoryProvider.get());
    }
}
