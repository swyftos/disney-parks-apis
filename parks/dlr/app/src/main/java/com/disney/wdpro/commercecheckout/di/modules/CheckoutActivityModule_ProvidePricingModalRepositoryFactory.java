package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.couchbase.PricingModalRepository;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvidePricingModalRepositoryFactory implements e<PricingModalRepository> {
    private final j<w> databaseProvider;
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvidePricingModalRepositoryFactory(CheckoutActivityModule checkoutActivityModule, j<w> jVar) {
        this.module = checkoutActivityModule;
        this.databaseProvider = jVar;
    }

    public static CheckoutActivityModule_ProvidePricingModalRepositoryFactory create(CheckoutActivityModule checkoutActivityModule, j<w> jVar) {
        return new CheckoutActivityModule_ProvidePricingModalRepositoryFactory(checkoutActivityModule, jVar);
    }

    public static PricingModalRepository providePricingModalRepository(CheckoutActivityModule checkoutActivityModule, w wVar) {
        return (PricingModalRepository) i.e(checkoutActivityModule.providePricingModalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PricingModalRepository m19get() {
        return providePricingModalRepository(this.module, (w) this.databaseProvider.get());
    }
}
