package com.disney.wdpro.ma.orion.ui.pam.payments_modal.di;

import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBindingHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory implements e<OrionTermsAndConditionsNavigator> {
    private final j<OrionTermsAndConditionsBindingHelper> bindingHelperProvider;
    private final OrionPamPaymentsActivityModule module;

    private OrionPamPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory(OrionPamPaymentsActivityModule orionPamPaymentsActivityModule, j<OrionTermsAndConditionsBindingHelper> jVar) {
        this.module = orionPamPaymentsActivityModule;
        this.bindingHelperProvider = jVar;
    }

    public static OrionPamPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory create(OrionPamPaymentsActivityModule orionPamPaymentsActivityModule, j<OrionTermsAndConditionsBindingHelper> jVar) {
        return new OrionPamPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory(orionPamPaymentsActivityModule, jVar);
    }

    public static OrionTermsAndConditionsNavigator provideTermsAndConditionsNavigator(OrionPamPaymentsActivityModule orionPamPaymentsActivityModule, OrionTermsAndConditionsBindingHelper orionTermsAndConditionsBindingHelper) {
        return (OrionTermsAndConditionsNavigator) i.e(orionPamPaymentsActivityModule.provideTermsAndConditionsNavigator(orionTermsAndConditionsBindingHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTermsAndConditionsNavigator m575get() {
        return provideTermsAndConditionsNavigator(this.module, (OrionTermsAndConditionsBindingHelper) this.bindingHelperProvider.get());
    }
}
