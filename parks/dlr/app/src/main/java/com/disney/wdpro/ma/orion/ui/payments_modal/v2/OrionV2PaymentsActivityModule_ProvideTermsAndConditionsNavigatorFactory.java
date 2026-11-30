package com.disney.wdpro.ma.orion.ui.payments_modal.v2;

import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBindingHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionV2PaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory implements e<OrionTermsAndConditionsNavigator> {
    private final j<OrionTermsAndConditionsBindingHelper> bindingHelperProvider;
    private final OrionV2PaymentsActivityModule module;

    private OrionV2PaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory(OrionV2PaymentsActivityModule orionV2PaymentsActivityModule, j<OrionTermsAndConditionsBindingHelper> jVar) {
        this.module = orionV2PaymentsActivityModule;
        this.bindingHelperProvider = jVar;
    }

    public static OrionV2PaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory create(OrionV2PaymentsActivityModule orionV2PaymentsActivityModule, j<OrionTermsAndConditionsBindingHelper> jVar) {
        return new OrionV2PaymentsActivityModule_ProvideTermsAndConditionsNavigatorFactory(orionV2PaymentsActivityModule, jVar);
    }

    public static OrionTermsAndConditionsNavigator provideTermsAndConditionsNavigator(OrionV2PaymentsActivityModule orionV2PaymentsActivityModule, OrionTermsAndConditionsBindingHelper orionTermsAndConditionsBindingHelper) {
        return (OrionTermsAndConditionsNavigator) i.e(orionV2PaymentsActivityModule.provideTermsAndConditionsNavigator(orionTermsAndConditionsBindingHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTermsAndConditionsNavigator m720get() {
        return provideTermsAndConditionsNavigator(this.module, (OrionTermsAndConditionsBindingHelper) this.bindingHelperProvider.get());
    }
}
