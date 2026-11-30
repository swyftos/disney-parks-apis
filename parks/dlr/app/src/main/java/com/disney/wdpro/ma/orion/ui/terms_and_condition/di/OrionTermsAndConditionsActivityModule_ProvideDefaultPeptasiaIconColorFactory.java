package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionTermsAndConditionsActivityModule module;

    private OrionTermsAndConditionsActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule, j<Context> jVar) {
        this.module = orionTermsAndConditionsActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionTermsAndConditionsActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule, j<Context> jVar) {
        return new OrionTermsAndConditionsActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionTermsAndConditionsActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionTermsAndConditionsActivityModule orionTermsAndConditionsActivityModule, Context context) {
        return orionTermsAndConditionsActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m955get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
