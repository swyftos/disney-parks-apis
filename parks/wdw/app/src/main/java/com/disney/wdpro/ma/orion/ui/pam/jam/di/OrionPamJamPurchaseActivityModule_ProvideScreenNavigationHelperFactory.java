package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamJamPurchaseActivityModule_ProvideScreenNavigationHelperFactory implements e<ScreenNavigationHelper> {
    private final OrionPamJamPurchaseActivityModule module;

    private OrionPamJamPurchaseActivityModule_ProvideScreenNavigationHelperFactory(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule) {
        this.module = orionPamJamPurchaseActivityModule;
    }

    public static OrionPamJamPurchaseActivityModule_ProvideScreenNavigationHelperFactory create(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule) {
        return new OrionPamJamPurchaseActivityModule_ProvideScreenNavigationHelperFactory(orionPamJamPurchaseActivityModule);
    }

    public static ScreenNavigationHelper provideScreenNavigationHelper(OrionPamJamPurchaseActivityModule orionPamJamPurchaseActivityModule) {
        return (ScreenNavigationHelper) i.e(orionPamJamPurchaseActivityModule.provideScreenNavigationHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m556get() {
        return provideScreenNavigationHelper(this.module);
    }
}
