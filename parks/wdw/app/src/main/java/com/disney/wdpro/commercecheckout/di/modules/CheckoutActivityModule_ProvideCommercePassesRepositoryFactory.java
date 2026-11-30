package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.couchbase.CommercePassesRepository;
import com.disney.wdpro.dash.couchbase.w;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CheckoutActivityModule_ProvideCommercePassesRepositoryFactory implements e<CommercePassesRepository> {
    private final j<w> databaseProvider;
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideCommercePassesRepositoryFactory(CheckoutActivityModule checkoutActivityModule, j<w> jVar) {
        this.module = checkoutActivityModule;
        this.databaseProvider = jVar;
    }

    public static CheckoutActivityModule_ProvideCommercePassesRepositoryFactory create(CheckoutActivityModule checkoutActivityModule, j<w> jVar) {
        return new CheckoutActivityModule_ProvideCommercePassesRepositoryFactory(checkoutActivityModule, jVar);
    }

    public static CommercePassesRepository provideCommercePassesRepository(CheckoutActivityModule checkoutActivityModule, w wVar) {
        return (CommercePassesRepository) i.e(checkoutActivityModule.provideCommercePassesRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommercePassesRepository m49get() {
        return provideCommercePassesRepository(this.module, (w) this.databaseProvider.get());
    }
}
