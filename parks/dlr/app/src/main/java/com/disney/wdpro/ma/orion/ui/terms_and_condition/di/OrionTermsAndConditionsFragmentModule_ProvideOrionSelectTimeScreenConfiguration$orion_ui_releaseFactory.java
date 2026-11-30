package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory implements e<OrionSelectionConfirmedScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionTermsAndConditionsFragmentModule module;

    private OrionTermsAndConditionsFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionTermsAndConditionsFragmentModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionTermsAndConditionsFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory create(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<OrionFlowConfiguration> jVar) {
        return new OrionTermsAndConditionsFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(orionTermsAndConditionsFragmentModule, jVar);
    }

    public static OrionSelectionConfirmedScreenConfig provideOrionSelectTimeScreenConfiguration$orion_ui_release(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionSelectionConfirmedScreenConfig) i.e(orionTermsAndConditionsFragmentModule.provideOrionSelectTimeScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedScreenConfig m963get() {
        return provideOrionSelectTimeScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
