package com.disney.wdpro.ma.orion.ui.confirm;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionConfirmedFragment_MembersInjector implements sk0.b<OrionSelectionConfirmedFragment> {
    private final j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final j<MADefaultImageLoader> imageLoaderProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<OrionSelectionConfirmedScreenConfig> screenConfigProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final j<MAViewModelFactory<OrionSelectionConfirmedViewModel>> viewModelFactoryProvider;

    private OrionSelectionConfirmedFragment_MembersInjector(j<MAViewModelFactory<OrionSelectionConfirmedViewModel>> jVar, j<MADefaultImageLoader> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4, j<MAAssetTypeRendererFactory> jVar5, j<OrionSelectionConfirmedScreenConfig> jVar6, j<MAHeaderHelper> jVar7, j<ScreenNavigationHelper> jVar8) {
        this.viewModelFactoryProvider = jVar;
        this.imageLoaderProvider = jVar2;
        this.peptasiaIconMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
        this.assetRendererFactoryProvider = jVar5;
        this.screenConfigProvider = jVar6;
        this.snowballHeaderHelperProvider = jVar7;
        this.screenNavigationHelperProvider = jVar8;
    }

    public static sk0.b<OrionSelectionConfirmedFragment> create(j<MAViewModelFactory<OrionSelectionConfirmedViewModel>> jVar, j<MADefaultImageLoader> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4, j<MAAssetTypeRendererFactory> jVar5, j<OrionSelectionConfirmedScreenConfig> jVar6, j<MAHeaderHelper> jVar7, j<ScreenNavigationHelper> jVar8) {
        return new OrionSelectionConfirmedFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectAssetRendererFactory(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionSelectionConfirmedFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectImageLoader(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionSelectionConfirmedFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectPeptasiaIconMapper(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionSelectionConfirmedFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectRendererFactory(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionSelectionConfirmedFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectScreenConfig(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, OrionSelectionConfirmedScreenConfig orionSelectionConfirmedScreenConfig) {
        orionSelectionConfirmedFragment.screenConfig = orionSelectionConfirmedScreenConfig;
    }

    public static void injectScreenNavigationHelper(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, ScreenNavigationHelper screenNavigationHelper) {
        orionSelectionConfirmedFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectSnowballHeaderHelper(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, MAHeaderHelper mAHeaderHelper) {
        orionSelectionConfirmedFragment.snowballHeaderHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, MAViewModelFactory<OrionSelectionConfirmedViewModel> mAViewModelFactory) {
        orionSelectionConfirmedFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment) {
        injectViewModelFactory(orionSelectionConfirmedFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionSelectionConfirmedFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionSelectionConfirmedFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectRendererFactory(orionSelectionConfirmedFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectAssetRendererFactory(orionSelectionConfirmedFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectScreenConfig(orionSelectionConfirmedFragment, (OrionSelectionConfirmedScreenConfig) this.screenConfigProvider.get());
        injectSnowballHeaderHelper(orionSelectionConfirmedFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        injectScreenNavigationHelper(orionSelectionConfirmedFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
