package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.config.OrionFlexModsSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsSelectionConfirmedFragment_MembersInjector implements im0.b<OrionFlexModsSelectionConfirmedFragment> {
    private final jm0.j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final jm0.j<MADefaultImageLoader> imageLoaderProvider;
    private final jm0.j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final jm0.j<OrionFlexModsSelectionConfirmedScreenConfig> screenConfigProvider;
    private final jm0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final jm0.j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final jm0.j<MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel>> viewModelFactoryProvider;

    private OrionFlexModsSelectionConfirmedFragment_MembersInjector(jm0.j<MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel>> jVar, jm0.j<MADefaultImageLoader> jVar2, jm0.j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, jm0.j<MAAssetTypeRendererFactory> jVar4, jm0.j<MAAssetTypeRendererFactory> jVar5, jm0.j<OrionFlexModsSelectionConfirmedScreenConfig> jVar6, jm0.j<MAHeaderHelper> jVar7, jm0.j<ScreenNavigationHelper> jVar8) {
        this.viewModelFactoryProvider = jVar;
        this.imageLoaderProvider = jVar2;
        this.peptasiaIconMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
        this.assetRendererFactoryProvider = jVar5;
        this.screenConfigProvider = jVar6;
        this.snowballHeaderHelperProvider = jVar7;
        this.screenNavigationHelperProvider = jVar8;
    }

    public static im0.b<OrionFlexModsSelectionConfirmedFragment> create(jm0.j<MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel>> jVar, jm0.j<MADefaultImageLoader> jVar2, jm0.j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, jm0.j<MAAssetTypeRendererFactory> jVar4, jm0.j<MAAssetTypeRendererFactory> jVar5, jm0.j<OrionFlexModsSelectionConfirmedScreenConfig> jVar6, jm0.j<MAHeaderHelper> jVar7, jm0.j<ScreenNavigationHelper> jVar8) {
        return new OrionFlexModsSelectionConfirmedFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectAssetRendererFactory(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionFlexModsSelectionConfirmedFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectImageLoader(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionFlexModsSelectionConfirmedFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectPeptasiaIconMapper(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionFlexModsSelectionConfirmedFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectRendererFactory(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionFlexModsSelectionConfirmedFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectScreenConfig(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, OrionFlexModsSelectionConfirmedScreenConfig orionFlexModsSelectionConfirmedScreenConfig) {
        orionFlexModsSelectionConfirmedFragment.screenConfig = orionFlexModsSelectionConfirmedScreenConfig;
    }

    public static void injectScreenNavigationHelper(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, ScreenNavigationHelper screenNavigationHelper) {
        orionFlexModsSelectionConfirmedFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectSnowballHeaderHelper(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, MAHeaderHelper mAHeaderHelper) {
        orionFlexModsSelectionConfirmedFragment.snowballHeaderHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel> mAViewModelFactory) {
        orionFlexModsSelectionConfirmedFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment) {
        injectViewModelFactory(orionFlexModsSelectionConfirmedFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionFlexModsSelectionConfirmedFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionFlexModsSelectionConfirmedFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectRendererFactory(orionFlexModsSelectionConfirmedFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectAssetRendererFactory(orionFlexModsSelectionConfirmedFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectScreenConfig(orionFlexModsSelectionConfirmedFragment, (OrionFlexModsSelectionConfirmedScreenConfig) this.screenConfigProvider.get());
        injectSnowballHeaderHelper(orionFlexModsSelectionConfirmedFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        injectScreenNavigationHelper(orionFlexModsSelectionConfirmedFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
