package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionReviewSelectionFragment_MembersInjector implements im0.b<OrionReviewSelectionFragment> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<MABannerFactory> maBannerFactoryProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigProvider;
    private final jm0.j<OrionPurchaseReviewScreenConfig> screenConfigProvider;
    private final jm0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final jm0.j<MAViewModelFactory<OrionReviewSelectionViewModel>> viewModelFactoryProvider;

    private OrionReviewSelectionFragment_MembersInjector(jm0.j<MAViewModelFactory<OrionReviewSelectionViewModel>> jVar, jm0.j<x> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<ScreenNavigationHelper> jVar4, jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar5, jm0.j<MABannerFactory> jVar6, jm0.j<OrionPurchaseReviewScreenConfig> jVar7, jm0.j<RemoteConfiguration> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<o> jVar10, jm0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar11, jm0.j<StickyEventBus> jVar12, jm0.j<UniversalCheckoutDataManager> jVar13) {
        this.viewModelFactoryProvider = jVar;
        this.timeProvider = jVar2;
        this.assetRendererFactoryProvider = jVar3;
        this.screenNavigationHelperProvider = jVar4;
        this.bannerFactoryProvider = jVar5;
        this.maBannerFactoryProvider = jVar6;
        this.screenConfigProvider = jVar7;
        this.remoteConfigProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.crashHelperProvider = jVar10;
        this.cmsDynamicDataProvider = jVar11;
        this.busProvider = jVar12;
        this.universalCheckoutDataManagerProvider = jVar13;
    }

    public static im0.b<OrionReviewSelectionFragment> create(jm0.j<MAViewModelFactory<OrionReviewSelectionViewModel>> jVar, jm0.j<x> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<ScreenNavigationHelper> jVar4, jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar5, jm0.j<MABannerFactory> jVar6, jm0.j<OrionPurchaseReviewScreenConfig> jVar7, jm0.j<RemoteConfiguration> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<o> jVar10, jm0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar11, jm0.j<StickyEventBus> jVar12, jm0.j<UniversalCheckoutDataManager> jVar13) {
        return new OrionReviewSelectionFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectAppVersionUtils(OrionReviewSelectionFragment orionReviewSelectionFragment, com.disney.wdpro.commons.utils.a aVar) {
        orionReviewSelectionFragment.appVersionUtils = aVar;
    }

    public static void injectAssetRendererFactory(OrionReviewSelectionFragment orionReviewSelectionFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionReviewSelectionFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectBannerFactory(OrionReviewSelectionFragment orionReviewSelectionFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionReviewSelectionFragment.bannerFactory = bannerFactory;
    }

    public static void injectBus(OrionReviewSelectionFragment orionReviewSelectionFragment, StickyEventBus stickyEventBus) {
        orionReviewSelectionFragment.bus = stickyEventBus;
    }

    public static void injectCmsDynamicData(OrionReviewSelectionFragment orionReviewSelectionFragment, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        orionReviewSelectionFragment.cmsDynamicData = magicAccessDynamicData;
    }

    public static void injectCrashHelper(OrionReviewSelectionFragment orionReviewSelectionFragment, o oVar) {
        orionReviewSelectionFragment.crashHelper = oVar;
    }

    public static void injectMaBannerFactory(OrionReviewSelectionFragment orionReviewSelectionFragment, MABannerFactory mABannerFactory) {
        orionReviewSelectionFragment.maBannerFactory = mABannerFactory;
    }

    public static void injectRemoteConfig(OrionReviewSelectionFragment orionReviewSelectionFragment, RemoteConfiguration remoteConfiguration) {
        orionReviewSelectionFragment.remoteConfig = remoteConfiguration;
    }

    public static void injectScreenConfig(OrionReviewSelectionFragment orionReviewSelectionFragment, OrionPurchaseReviewScreenConfig orionPurchaseReviewScreenConfig) {
        orionReviewSelectionFragment.screenConfig = orionPurchaseReviewScreenConfig;
    }

    public static void injectScreenNavigationHelper(OrionReviewSelectionFragment orionReviewSelectionFragment, ScreenNavigationHelper screenNavigationHelper) {
        orionReviewSelectionFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectTime(OrionReviewSelectionFragment orionReviewSelectionFragment, x xVar) {
        orionReviewSelectionFragment.time = xVar;
    }

    public static void injectUniversalCheckoutDataManager(OrionReviewSelectionFragment orionReviewSelectionFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        orionReviewSelectionFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public static void injectViewModelFactory(OrionReviewSelectionFragment orionReviewSelectionFragment, MAViewModelFactory<OrionReviewSelectionViewModel> mAViewModelFactory) {
        orionReviewSelectionFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionReviewSelectionFragment orionReviewSelectionFragment) {
        injectViewModelFactory(orionReviewSelectionFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectTime(orionReviewSelectionFragment, (x) this.timeProvider.get());
        injectAssetRendererFactory(orionReviewSelectionFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectScreenNavigationHelper(orionReviewSelectionFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectBannerFactory(orionReviewSelectionFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectMaBannerFactory(orionReviewSelectionFragment, (MABannerFactory) this.maBannerFactoryProvider.get());
        injectScreenConfig(orionReviewSelectionFragment, (OrionPurchaseReviewScreenConfig) this.screenConfigProvider.get());
        injectRemoteConfig(orionReviewSelectionFragment, (RemoteConfiguration) this.remoteConfigProvider.get());
        injectAppVersionUtils(orionReviewSelectionFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCrashHelper(orionReviewSelectionFragment, (o) this.crashHelperProvider.get());
        injectCmsDynamicData(orionReviewSelectionFragment, (MagicAccessDynamicData) this.cmsDynamicDataProvider.get());
        injectBus(orionReviewSelectionFragment, (StickyEventBus) this.busProvider.get());
        injectUniversalCheckoutDataManager(orionReviewSelectionFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
    }
}
