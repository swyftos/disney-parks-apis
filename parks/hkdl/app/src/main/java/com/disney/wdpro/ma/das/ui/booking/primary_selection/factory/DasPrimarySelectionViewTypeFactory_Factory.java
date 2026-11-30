package com.disney.wdpro.ma.das.ui.booking.primary_selection.factory;

import com.disney.wdpro.ma.das.ui.booking.primary_selection.config.DasPrimarySelectionScreenConfig;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPrimarySelectionViewTypeFactory_Factory implements e<DasPrimarySelectionViewTypeFactory> {
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<DasPrimarySelectionScreenConfig> screenConfigProvider;
    private final j<DasUIComponentConfigProvider> uiComponentConfigProvider;

    private DasPrimarySelectionViewTypeFactory_Factory(j<MAAssetTypeRendererFactory> jVar, j<DasUIComponentConfigProvider> jVar2, j<DasPrimarySelectionScreenConfig> jVar3) {
        this.rendererFactoryProvider = jVar;
        this.uiComponentConfigProvider = jVar2;
        this.screenConfigProvider = jVar3;
    }

    public static DasPrimarySelectionViewTypeFactory_Factory create(j<MAAssetTypeRendererFactory> jVar, j<DasUIComponentConfigProvider> jVar2, j<DasPrimarySelectionScreenConfig> jVar3) {
        return new DasPrimarySelectionViewTypeFactory_Factory(jVar, jVar2, jVar3);
    }

    public static DasPrimarySelectionViewTypeFactory newInstance(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, DasUIComponentConfigProvider dasUIComponentConfigProvider, DasPrimarySelectionScreenConfig dasPrimarySelectionScreenConfig) {
        return new DasPrimarySelectionViewTypeFactory(mAAssetTypeRendererFactory, dasUIComponentConfigProvider, dasPrimarySelectionScreenConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPrimarySelectionViewTypeFactory m113get() {
        return newInstance((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (DasUIComponentConfigProvider) this.uiComponentConfigProvider.get(), (DasPrimarySelectionScreenConfig) this.screenConfigProvider.get());
    }
}
