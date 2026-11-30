package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.couchbase.CommercePassesRepository;
import com.disney.wdpro.commercecheckout.ui.managers.CBCommercePassesManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideCommercePassesManagerFactory implements e<CBCommercePassesManager> {
    private final CheckoutActivityModule module;
    private final j<CommercePassesRepository> repositoryProvider;

    private CheckoutActivityModule_ProvideCommercePassesManagerFactory(CheckoutActivityModule checkoutActivityModule, j<CommercePassesRepository> jVar) {
        this.module = checkoutActivityModule;
        this.repositoryProvider = jVar;
    }

    public static CheckoutActivityModule_ProvideCommercePassesManagerFactory create(CheckoutActivityModule checkoutActivityModule, j<CommercePassesRepository> jVar) {
        return new CheckoutActivityModule_ProvideCommercePassesManagerFactory(checkoutActivityModule, jVar);
    }

    public static CBCommercePassesManager provideCommercePassesManager(CheckoutActivityModule checkoutActivityModule, CommercePassesRepository commercePassesRepository) {
        return (CBCommercePassesManager) i.e(checkoutActivityModule.provideCommercePassesManager(commercePassesRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBCommercePassesManager m12get() {
        return provideCommercePassesManager(this.module, (CommercePassesRepository) this.repositoryProvider.get());
    }
}
