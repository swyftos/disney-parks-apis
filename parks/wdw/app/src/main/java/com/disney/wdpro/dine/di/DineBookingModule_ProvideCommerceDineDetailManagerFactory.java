package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.couchbase.CommerceDineDetailRepository;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingModule_ProvideCommerceDineDetailManagerFactory implements e<CBCommerceDineDetailManager> {
    private final j<CommerceDineDetailRepository> commerceDineDetailRepositoryProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideCommerceDineDetailManagerFactory(DineBookingModule dineBookingModule, j<CommerceDineDetailRepository> jVar) {
        this.module = dineBookingModule;
        this.commerceDineDetailRepositoryProvider = jVar;
    }

    public static DineBookingModule_ProvideCommerceDineDetailManagerFactory create(DineBookingModule dineBookingModule, j<CommerceDineDetailRepository> jVar) {
        return new DineBookingModule_ProvideCommerceDineDetailManagerFactory(dineBookingModule, jVar);
    }

    public static CBCommerceDineDetailManager provideCommerceDineDetailManager(DineBookingModule dineBookingModule, CommerceDineDetailRepository commerceDineDetailRepository) {
        return (CBCommerceDineDetailManager) i.e(dineBookingModule.provideCommerceDineDetailManager(commerceDineDetailRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBCommerceDineDetailManager m107get() {
        return provideCommerceDineDetailManager(this.module, (CommerceDineDetailRepository) this.commerceDineDetailRepositoryProvider.get());
    }
}
