package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.couchbase.PricingModalRepository;
import com.disney.wdpro.commercecheckout.ui.managers.PricingModalResourceManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CheckoutActivityModule_ProvidePricingModalResourceManagerFactory implements e<PricingModalResourceManager> {
    private final CheckoutActivityModule module;
    private final j<PricingModalRepository> repositoryProvider;

    private CheckoutActivityModule_ProvidePricingModalResourceManagerFactory(CheckoutActivityModule checkoutActivityModule, j<PricingModalRepository> jVar) {
        this.module = checkoutActivityModule;
        this.repositoryProvider = jVar;
    }

    public static CheckoutActivityModule_ProvidePricingModalResourceManagerFactory create(CheckoutActivityModule checkoutActivityModule, j<PricingModalRepository> jVar) {
        return new CheckoutActivityModule_ProvidePricingModalResourceManagerFactory(checkoutActivityModule, jVar);
    }

    public static PricingModalResourceManager providePricingModalResourceManager(CheckoutActivityModule checkoutActivityModule, PricingModalRepository pricingModalRepository) {
        return (PricingModalResourceManager) i.e(checkoutActivityModule.providePricingModalResourceManager(pricingModalRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PricingModalResourceManager m56get() {
        return providePricingModalResourceManager(this.module, (PricingModalRepository) this.repositoryProvider.get());
    }
}
