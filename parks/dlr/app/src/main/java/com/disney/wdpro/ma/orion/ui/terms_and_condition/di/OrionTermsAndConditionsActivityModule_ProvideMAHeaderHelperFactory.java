package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionTermsAndConditionsActivityModule module;

    private OrionTermsAndConditionsActivityModule_ProvideMAHeaderHelperFactory(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule) {
        this.module = orionTermsAndConditionsActivityModule;
    }

    public static OrionTermsAndConditionsActivityModule_ProvideMAHeaderHelperFactory create(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule) {
        return new OrionTermsAndConditionsActivityModule_ProvideMAHeaderHelperFactory(orionTermsAndConditionsActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule) {
        return (MAHeaderHelper) i.e(orionTermsAndConditionsActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m956get() {
        return provideMAHeaderHelper(this.module);
    }
}
