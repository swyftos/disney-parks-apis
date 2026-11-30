package com.disney.wdpro.commercecheckout.di;

import com.disney.wdpro.commercecheckout.ui.couchbase.CommerceCheckoutRepository;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CommerceCheckoutModule_ProvideCheckoutResourceManagerFactory implements e<CheckoutResourceManager> {
    private final CommerceCheckoutModule module;
    private final j<CommerceCheckoutRepository> repositoryProvider;

    private CommerceCheckoutModule_ProvideCheckoutResourceManagerFactory(CommerceCheckoutModule commerceCheckoutModule, j<CommerceCheckoutRepository> jVar) {
        this.module = commerceCheckoutModule;
        this.repositoryProvider = jVar;
    }

    public static CommerceCheckoutModule_ProvideCheckoutResourceManagerFactory create(CommerceCheckoutModule commerceCheckoutModule, j<CommerceCheckoutRepository> jVar) {
        return new CommerceCheckoutModule_ProvideCheckoutResourceManagerFactory(commerceCheckoutModule, jVar);
    }

    public static CheckoutResourceManager provideCheckoutResourceManager(CommerceCheckoutModule commerceCheckoutModule, CommerceCheckoutRepository commerceCheckoutRepository) {
        return (CheckoutResourceManager) i.e(commerceCheckoutModule.provideCheckoutResourceManager(commerceCheckoutRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutResourceManager m37get() {
        return provideCheckoutResourceManager(this.module, (CommerceCheckoutRepository) this.repositoryProvider.get());
    }
}
