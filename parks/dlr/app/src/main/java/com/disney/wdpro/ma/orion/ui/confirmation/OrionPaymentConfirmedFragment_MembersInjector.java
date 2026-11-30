package com.disney.wdpro.ma.orion.ui.confirmation;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragment_MembersInjector implements sk0.b<OrionPaymentConfirmedFragment> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<MADefaultImageLoader> imageLoaderProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<OrionOrderConfirmationScreenConfig> screenConfigProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final j<MAViewModelFactory<OrionPaymentConfirmedViewModel>> viewModelFactoryProvider;

    private OrionPaymentConfirmedFragment_MembersInjector(j<MAViewModelFactory<OrionPaymentConfirmedViewModel>> jVar, j<MADefaultImageLoader> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4, j<OrionOrderConfirmationScreenConfig> jVar5, j<MAHeaderHelper> jVar6, j<ScreenNavigationHelper> jVar7, j<MAAccessibilityManager> jVar8, j<o> jVar9) {
        this.viewModelFactoryProvider = jVar;
        this.imageLoaderProvider = jVar2;
        this.peptasiaIconMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
        this.screenConfigProvider = jVar5;
        this.snowballHeaderHelperProvider = jVar6;
        this.screenNavigationHelperProvider = jVar7;
        this.accessibilityManagerProvider = jVar8;
        this.crashHelperProvider = jVar9;
    }

    public static sk0.b<OrionPaymentConfirmedFragment> create(j<MAViewModelFactory<OrionPaymentConfirmedViewModel>> jVar, j<MADefaultImageLoader> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4, j<OrionOrderConfirmationScreenConfig> jVar5, j<MAHeaderHelper> jVar6, j<ScreenNavigationHelper> jVar7, j<MAAccessibilityManager> jVar8, j<o> jVar9) {
        return new OrionPaymentConfirmedFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectAccessibilityManager(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, MAAccessibilityManager mAAccessibilityManager) {
        orionPaymentConfirmedFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void injectCrashHelper(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, o oVar) {
        orionPaymentConfirmedFragment.crashHelper = oVar;
    }

    public static void injectImageLoader(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionPaymentConfirmedFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectPeptasiaIconMapper(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionPaymentConfirmedFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectRendererFactory(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionPaymentConfirmedFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectScreenConfig(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, OrionOrderConfirmationScreenConfig orionOrderConfirmationScreenConfig) {
        orionPaymentConfirmedFragment.screenConfig = orionOrderConfirmationScreenConfig;
    }

    public static void injectScreenNavigationHelper(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, ScreenNavigationHelper screenNavigationHelper) {
        orionPaymentConfirmedFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectSnowballHeaderHelper(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, MAHeaderHelper mAHeaderHelper) {
        orionPaymentConfirmedFragment.snowballHeaderHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, MAViewModelFactory<OrionPaymentConfirmedViewModel> mAViewModelFactory) {
        orionPaymentConfirmedFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment) {
        injectViewModelFactory(orionPaymentConfirmedFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionPaymentConfirmedFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionPaymentConfirmedFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectRendererFactory(orionPaymentConfirmedFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectScreenConfig(orionPaymentConfirmedFragment, (OrionOrderConfirmationScreenConfig) this.screenConfigProvider.get());
        injectSnowballHeaderHelper(orionPaymentConfirmedFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        injectScreenNavigationHelper(orionPaymentConfirmedFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectAccessibilityManager(orionPaymentConfirmedFragment, (MAAccessibilityManager) this.accessibilityManagerProvider.get());
        injectCrashHelper(orionPaymentConfirmedFragment, (o) this.crashHelperProvider.get());
    }
}
