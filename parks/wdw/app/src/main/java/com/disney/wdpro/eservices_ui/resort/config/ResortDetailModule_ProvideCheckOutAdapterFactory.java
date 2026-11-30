package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideCheckOutAdapterFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final j<CheckoutDelegateAdapter> checkoutDelegateAdapterProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideCheckOutAdapterFactory(ResortDetailModule resortDetailModule, j<CheckoutDelegateAdapter> jVar) {
        this.module = resortDetailModule;
        this.checkoutDelegateAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideCheckOutAdapterFactory create(ResortDetailModule resortDetailModule, j<CheckoutDelegateAdapter> jVar) {
        return new ResortDetailModule_ProvideCheckOutAdapterFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideCheckOutAdapter(ResortDetailModule resortDetailModule, CheckoutDelegateAdapter checkoutDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideCheckOutAdapter(checkoutDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m280get() {
        return provideCheckOutAdapter(this.module, (CheckoutDelegateAdapter) this.checkoutDelegateAdapterProvider.get());
    }
}
