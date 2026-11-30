package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.config.OrionFlexModsSelectionConfirmedScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsSelectionConfirmedModule_ProvideOrionFlexModsSelectionConfirmedScreenConfig$orion_ui_releaseFactory implements e<OrionFlexModsSelectionConfirmedScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionFlexModsSelectionConfirmedModule module;

    private OrionFlexModsSelectionConfirmedModule_ProvideOrionFlexModsSelectionConfirmedScreenConfig$orion_ui_releaseFactory(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionFlexModsSelectionConfirmedModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionFlexModsSelectionConfirmedModule_ProvideOrionFlexModsSelectionConfirmedScreenConfig$orion_ui_releaseFactory create(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule, j<OrionFlowConfiguration> jVar) {
        return new OrionFlexModsSelectionConfirmedModule_ProvideOrionFlexModsSelectionConfirmedScreenConfig$orion_ui_releaseFactory(orionFlexModsSelectionConfirmedModule, jVar);
    }

    public static OrionFlexModsSelectionConfirmedScreenConfig provideOrionFlexModsSelectionConfirmedScreenConfig$orion_ui_release(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionFlexModsSelectionConfirmedScreenConfig) i.e(orionFlexModsSelectionConfirmedModule.provideOrionFlexModsSelectionConfirmedScreenConfig$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsSelectionConfirmedScreenConfig m404get() {
        return provideOrionFlexModsSelectionConfirmedScreenConfig$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
