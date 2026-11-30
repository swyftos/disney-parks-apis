package com.disney.wdpro.commercecheckout.di;

import com.disney.wdpro.commercecheckout.ui.couchbase.CommerceCheckoutRepository;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CommerceCheckoutModule_ProvideCommerceCheckoutRepositoryFactory implements e<CommerceCheckoutRepository> {
    private final j<w> databaseProvider;
    private final CommerceCheckoutModule module;

    private CommerceCheckoutModule_ProvideCommerceCheckoutRepositoryFactory(CommerceCheckoutModule commerceCheckoutModule, j<w> jVar) {
        this.module = commerceCheckoutModule;
        this.databaseProvider = jVar;
    }

    public static CommerceCheckoutModule_ProvideCommerceCheckoutRepositoryFactory create(CommerceCheckoutModule commerceCheckoutModule, j<w> jVar) {
        return new CommerceCheckoutModule_ProvideCommerceCheckoutRepositoryFactory(commerceCheckoutModule, jVar);
    }

    public static CommerceCheckoutRepository provideCommerceCheckoutRepository(CommerceCheckoutModule commerceCheckoutModule, w wVar) {
        return (CommerceCheckoutRepository) i.e(commerceCheckoutModule.provideCommerceCheckoutRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutRepository m2get() {
        return provideCommerceCheckoutRepository(this.module, (w) this.databaseProvider.get());
    }
}
