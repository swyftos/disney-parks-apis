package com.disney.wdpro.dine.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dine.couchbase.CommerceDineDetailRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideCommerceDineDetailRepositoryFactory implements e<CommerceDineDetailRepository> {
    private final j<w> databaseProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideCommerceDineDetailRepositoryFactory(DineBookingModule dineBookingModule, j<w> jVar) {
        this.module = dineBookingModule;
        this.databaseProvider = jVar;
    }

    public static DineBookingModule_ProvideCommerceDineDetailRepositoryFactory create(DineBookingModule dineBookingModule, j<w> jVar) {
        return new DineBookingModule_ProvideCommerceDineDetailRepositoryFactory(dineBookingModule, jVar);
    }

    public static CommerceDineDetailRepository provideCommerceDineDetailRepository(DineBookingModule dineBookingModule, w wVar) {
        return (CommerceDineDetailRepository) i.e(dineBookingModule.provideCommerceDineDetailRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceDineDetailRepository m72get() {
        return provideCommerceDineDetailRepository(this.module, (w) this.databaseProvider.get());
    }
}
