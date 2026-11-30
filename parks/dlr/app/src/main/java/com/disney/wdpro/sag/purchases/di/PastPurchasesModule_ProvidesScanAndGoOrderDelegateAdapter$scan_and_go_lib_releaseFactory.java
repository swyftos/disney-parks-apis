package com.disney.wdpro.sag.purchases.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PastPurchasesModule_ProvidesScanAndGoOrderDelegateAdapter$scan_and_go_lib_releaseFactory implements e<c<?, ?>> {
    private final PastPurchasesModule module;

    private PastPurchasesModule_ProvidesScanAndGoOrderDelegateAdapter$scan_and_go_lib_releaseFactory(PastPurchasesModule pastPurchasesModule) {
        this.module = pastPurchasesModule;
    }

    public static PastPurchasesModule_ProvidesScanAndGoOrderDelegateAdapter$scan_and_go_lib_releaseFactory create(PastPurchasesModule pastPurchasesModule) {
        return new PastPurchasesModule_ProvidesScanAndGoOrderDelegateAdapter$scan_and_go_lib_releaseFactory(pastPurchasesModule);
    }

    public static c<?, ?> providesScanAndGoOrderDelegateAdapter$scan_and_go_lib_release(PastPurchasesModule pastPurchasesModule) {
        return (c) i.e(pastPurchasesModule.providesScanAndGoOrderDelegateAdapter$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m278get() {
        return providesScanAndGoOrderDelegateAdapter$scan_and_go_lib_release(this.module);
    }
}
