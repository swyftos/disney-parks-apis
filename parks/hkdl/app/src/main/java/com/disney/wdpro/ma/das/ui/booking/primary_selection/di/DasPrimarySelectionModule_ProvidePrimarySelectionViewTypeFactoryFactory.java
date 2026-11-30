package com.disney.wdpro.ma.das.ui.booking.primary_selection.di;

import com.disney.wdpro.ma.das.ui.booking.primary_selection.factory.DasPrimarySelectionViewTypeFactory;
import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPrimarySelectionModule_ProvidePrimarySelectionViewTypeFactoryFactory implements e<DasPrimarySelectionViewTypeFactory> {
    private final j<DasFlowConfiguration> dasFlowConfigurationProvider;
    private final DasPrimarySelectionModule module;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<DasUIComponentConfigProvider> uiComponentConfigProvider;

    private DasPrimarySelectionModule_ProvidePrimarySelectionViewTypeFactoryFactory(DasPrimarySelectionModule dasPrimarySelectionModule, j<MAAssetTypeRendererFactory> jVar, j<DasUIComponentConfigProvider> jVar2, j<DasFlowConfiguration> jVar3) {
        this.module = dasPrimarySelectionModule;
        this.rendererFactoryProvider = jVar;
        this.uiComponentConfigProvider = jVar2;
        this.dasFlowConfigurationProvider = jVar3;
    }

    public static DasPrimarySelectionModule_ProvidePrimarySelectionViewTypeFactoryFactory create(DasPrimarySelectionModule dasPrimarySelectionModule, j<MAAssetTypeRendererFactory> jVar, j<DasUIComponentConfigProvider> jVar2, j<DasFlowConfiguration> jVar3) {
        return new DasPrimarySelectionModule_ProvidePrimarySelectionViewTypeFactoryFactory(dasPrimarySelectionModule, jVar, jVar2, jVar3);
    }

    public static DasPrimarySelectionViewTypeFactory providePrimarySelectionViewTypeFactory(DasPrimarySelectionModule dasPrimarySelectionModule, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, DasUIComponentConfigProvider dasUIComponentConfigProvider, DasFlowConfiguration dasFlowConfiguration) {
        return (DasPrimarySelectionViewTypeFactory) i.e(dasPrimarySelectionModule.providePrimarySelectionViewTypeFactory(mAAssetTypeRendererFactory, dasUIComponentConfigProvider, dasFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPrimarySelectionViewTypeFactory m111get() {
        return providePrimarySelectionViewTypeFactory(this.module, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (DasUIComponentConfigProvider) this.uiComponentConfigProvider.get(), (DasFlowConfiguration) this.dasFlowConfigurationProvider.get());
    }
}
