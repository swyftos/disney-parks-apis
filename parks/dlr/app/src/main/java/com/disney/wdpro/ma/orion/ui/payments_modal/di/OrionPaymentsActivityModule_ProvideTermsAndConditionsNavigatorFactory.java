package com.disney.wdpro.ma.orion.ui.payments_modal.di;

import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBindingHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory implements e<OrionTermsAndConditionsNavigator> {
    private final j<OrionTermsAndConditionsBindingHelper> bindingHelperProvider;
    private final OrionPaymentsActivityModule module;

    private OrionPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory(OrionPaymentsActivityModule orionPaymentsActivityModule, j<OrionTermsAndConditionsBindingHelper> jVar) {
        this.module = orionPaymentsActivityModule;
        this.bindingHelperProvider = jVar;
    }

    public static OrionPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory create(OrionPaymentsActivityModule orionPaymentsActivityModule, j<OrionTermsAndConditionsBindingHelper> jVar) {
        return new OrionPaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory(orionPaymentsActivityModule, jVar);
    }

    public static OrionTermsAndConditionsNavigator provideTermsAndConditionsNavigator(OrionPaymentsActivityModule orionPaymentsActivityModule, OrionTermsAndConditionsBindingHelper orionTermsAndConditionsBindingHelper) {
        return (OrionTermsAndConditionsNavigator) i.e(orionPaymentsActivityModule.provideTermsAndConditionsNavigator(orionTermsAndConditionsBindingHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTermsAndConditionsNavigator m719get() {
        return provideTermsAndConditionsNavigator(this.module, (OrionTermsAndConditionsBindingHelper) this.bindingHelperProvider.get());
    }
}
