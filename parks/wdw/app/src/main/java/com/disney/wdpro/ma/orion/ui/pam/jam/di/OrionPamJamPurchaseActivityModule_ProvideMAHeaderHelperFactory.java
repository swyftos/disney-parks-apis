package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamJamPurchaseActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionPamJamPurchaseActivityModule module;

    private OrionPamJamPurchaseActivityModule_ProvideMAHeaderHelperFactory(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule) {
        this.module = orionPamJamPurchaseActivityModule;
    }

    public static OrionPamJamPurchaseActivityModule_ProvideMAHeaderHelperFactory create(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule) {
        return new OrionPamJamPurchaseActivityModule_ProvideMAHeaderHelperFactory(orionPamJamPurchaseActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule) {
        return (MAHeaderHelper) i.e(orionPamJamPurchaseActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m555get() {
        return provideMAHeaderHelper(this.module);
    }
}
