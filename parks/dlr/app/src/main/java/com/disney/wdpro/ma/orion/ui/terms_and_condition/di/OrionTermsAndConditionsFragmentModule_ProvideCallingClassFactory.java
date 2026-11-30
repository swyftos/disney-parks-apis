package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionTermsAndConditionsFragmentModule module;

    private OrionTermsAndConditionsFragmentModule_ProvideCallingClassFactory(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule) {
        this.module = orionTermsAndConditionsFragmentModule;
    }

    public static OrionTermsAndConditionsFragmentModule_ProvideCallingClassFactory create(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule) {
        return new OrionTermsAndConditionsFragmentModule_ProvideCallingClassFactory(orionTermsAndConditionsFragmentModule);
    }

    public static String provideCallingClass(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule) {
        return (String) i.e(orionTermsAndConditionsFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
