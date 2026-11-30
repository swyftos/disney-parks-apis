package com.disney.wdpro.dine.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dine.couchbase.CommerceGlobalRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingModule_ProvideCommerceGlobalRepositoryFactory implements e<CommerceGlobalRepository> {
    private final j<w> databaseProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideCommerceGlobalRepositoryFactory(DineBookingModule dineBookingModule, j<w> jVar) {
        this.module = dineBookingModule;
        this.databaseProvider = jVar;
    }

    public static DineBookingModule_ProvideCommerceGlobalRepositoryFactory create(DineBookingModule dineBookingModule, j<w> jVar) {
        return new DineBookingModule_ProvideCommerceGlobalRepositoryFactory(dineBookingModule, jVar);
    }

    public static CommerceGlobalRepository provideCommerceGlobalRepository(DineBookingModule dineBookingModule, w wVar) {
        return (CommerceGlobalRepository) i.e(dineBookingModule.provideCommerceGlobalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceGlobalRepository m109get() {
        return provideCommerceGlobalRepository(this.module, (w) this.databaseProvider.get());
    }
}
