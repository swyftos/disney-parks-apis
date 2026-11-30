package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideCallingClassFactory implements e<String> {
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideCallingClassFactory(OrionReviewSelectionModule orionReviewSelectionModule) {
        this.module = orionReviewSelectionModule;
    }

    public static OrionReviewSelectionModule_ProvideCallingClassFactory create(OrionReviewSelectionModule orionReviewSelectionModule) {
        return new OrionReviewSelectionModule_ProvideCallingClassFactory(orionReviewSelectionModule);
    }

    public static String provideCallingClass(OrionReviewSelectionModule orionReviewSelectionModule) {
        return (String) i.e(orionReviewSelectionModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
