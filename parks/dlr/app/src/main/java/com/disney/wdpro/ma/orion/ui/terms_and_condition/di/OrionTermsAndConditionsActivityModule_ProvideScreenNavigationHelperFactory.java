package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsActivityModule_ProvideScreenNavigationHelperFactory implements e<ScreenNavigationHelper> {
    private final OrionTermsAndConditionsActivityModule module;

    private OrionTermsAndConditionsActivityModule_ProvideScreenNavigationHelperFactory(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule) {
        this.module = orionTermsAndConditionsActivityModule;
    }

    public static OrionTermsAndConditionsActivityModule_ProvideScreenNavigationHelperFactory create(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule) {
        return new OrionTermsAndConditionsActivityModule_ProvideScreenNavigationHelperFactory(orionTermsAndConditionsActivityModule);
    }

    public static ScreenNavigationHelper provideScreenNavigationHelper(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule) {
        return (ScreenNavigationHelper) i.e(orionTermsAndConditionsActivityModule.provideScreenNavigationHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m957get() {
        return provideScreenNavigationHelper(this.module);
    }
}
