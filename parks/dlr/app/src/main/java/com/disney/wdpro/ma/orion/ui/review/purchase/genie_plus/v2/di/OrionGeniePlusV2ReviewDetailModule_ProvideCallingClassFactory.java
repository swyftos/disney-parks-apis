package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideCallingClassFactory implements e<String> {
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideCallingClassFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        this.module = orionGeniePlusV2ReviewDetailModule;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideCallingClassFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideCallingClassFactory(orionGeniePlusV2ReviewDetailModule);
    }

    public static String provideCallingClass(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        return (String) i.e(orionGeniePlusV2ReviewDetailModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
