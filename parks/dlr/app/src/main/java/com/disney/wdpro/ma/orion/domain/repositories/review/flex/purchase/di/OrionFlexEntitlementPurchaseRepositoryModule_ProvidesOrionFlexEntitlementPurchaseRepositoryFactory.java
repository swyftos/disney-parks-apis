package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.di;

import com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepository;
import com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexEntitlementPurchaseRepositoryModule_ProvidesOrionFlexEntitlementPurchaseRepositoryFactory implements e<OrionFlexEntitlementPurchaseRepository> {
    private final OrionFlexEntitlementPurchaseRepositoryModule module;
    private final j<OrionFlexEntitlementPurchaseRepositoryImpl> orionEntitlementRepositoryImplProvider;

    private OrionFlexEntitlementPurchaseRepositoryModule_ProvidesOrionFlexEntitlementPurchaseRepositoryFactory(OrionFlexEntitlementPurchaseRepositoryModule orionFlexEntitlementPurchaseRepositoryModule, j<OrionFlexEntitlementPurchaseRepositoryImpl> jVar) {
        this.module = orionFlexEntitlementPurchaseRepositoryModule;
        this.orionEntitlementRepositoryImplProvider = jVar;
    }

    public static OrionFlexEntitlementPurchaseRepositoryModule_ProvidesOrionFlexEntitlementPurchaseRepositoryFactory create(OrionFlexEntitlementPurchaseRepositoryModule orionFlexEntitlementPurchaseRepositoryModule, j<OrionFlexEntitlementPurchaseRepositoryImpl> jVar) {
        return new OrionFlexEntitlementPurchaseRepositoryModule_ProvidesOrionFlexEntitlementPurchaseRepositoryFactory(orionFlexEntitlementPurchaseRepositoryModule, jVar);
    }

    public static OrionFlexEntitlementPurchaseRepository providesOrionFlexEntitlementPurchaseRepository(OrionFlexEntitlementPurchaseRepositoryModule orionFlexEntitlementPurchaseRepositoryModule, OrionFlexEntitlementPurchaseRepositoryImpl orionFlexEntitlementPurchaseRepositoryImpl) {
        return (OrionFlexEntitlementPurchaseRepository) i.e(orionFlexEntitlementPurchaseRepositoryModule.providesOrionFlexEntitlementPurchaseRepository(orionFlexEntitlementPurchaseRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexEntitlementPurchaseRepository m93get() {
        return providesOrionFlexEntitlementPurchaseRepository(this.module, (OrionFlexEntitlementPurchaseRepositoryImpl) this.orionEntitlementRepositoryImplProvider.get());
    }
}
