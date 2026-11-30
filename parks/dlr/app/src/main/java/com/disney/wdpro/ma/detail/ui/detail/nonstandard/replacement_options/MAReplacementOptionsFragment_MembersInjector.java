package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import com.disney.wdpro.facilityui.maps.provider.i;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import javax.inject.Named;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAReplacementOptionsFragment_MembersInjector implements sk0.b<MAReplacementOptionsFragment> {
    private final j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<ParkDestinationSpecificHandler> destinationSpecificHandlerProvider;
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;
    private final j<MAImageLoader> imageLoaderProvider;
    private final j<r> mapConfigurationProvider;
    private final j<i> mapProviderDelegateProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<MAViewModelFactory<MAReplacementOptionsViewModel>> viewModelFactoryProvider;

    private MAReplacementOptionsFragment_MembersInjector(j<MAViewModelFactory<MAReplacementOptionsViewModel>> jVar, j<r> jVar2, j<i> jVar3, j<MAImageLoader> jVar4, j<ScreenNavigationHelper> jVar5, j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar6, j<ParkDestinationSpecificHandler> jVar7, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar8) {
        this.viewModelFactoryProvider = jVar;
        this.mapConfigurationProvider = jVar2;
        this.mapProviderDelegateProvider = jVar3;
        this.imageLoaderProvider = jVar4;
        this.screenNavigationHelperProvider = jVar5;
        this.bannerFactoryProvider = jVar6;
        this.destinationSpecificHandlerProvider = jVar7;
        this.dynamicDataProvider = jVar8;
    }

    public static sk0.b<MAReplacementOptionsFragment> create(j<MAViewModelFactory<MAReplacementOptionsViewModel>> jVar, j<r> jVar2, j<i> jVar3, j<MAImageLoader> jVar4, j<ScreenNavigationHelper> jVar5, j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar6, j<ParkDestinationSpecificHandler> jVar7, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar8) {
        return new MAReplacementOptionsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectBannerFactory(MAReplacementOptionsFragment mAReplacementOptionsFragment, BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory) {
        mAReplacementOptionsFragment.bannerFactory = bannerFactory;
    }

    public static void injectDestinationSpecificHandler(MAReplacementOptionsFragment mAReplacementOptionsFragment, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        mAReplacementOptionsFragment.destinationSpecificHandler = parkDestinationSpecificHandler;
    }

    public static void injectDynamicData(MAReplacementOptionsFragment mAReplacementOptionsFragment, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        mAReplacementOptionsFragment.dynamicData = magicAccessDynamicData;
    }

    public static void injectImageLoader(MAReplacementOptionsFragment mAReplacementOptionsFragment, MAImageLoader mAImageLoader) {
        mAReplacementOptionsFragment.imageLoader = mAImageLoader;
    }

    public static void injectMapConfiguration(MAReplacementOptionsFragment mAReplacementOptionsFragment, r rVar) {
        mAReplacementOptionsFragment.mapConfiguration = rVar;
    }

    @Named("legacyDisneyMapProviderDelegate")
    public static void injectMapProviderDelegate(MAReplacementOptionsFragment mAReplacementOptionsFragment, i iVar) {
        mAReplacementOptionsFragment.mapProviderDelegate = iVar;
    }

    public static void injectScreenNavigationHelper(MAReplacementOptionsFragment mAReplacementOptionsFragment, ScreenNavigationHelper screenNavigationHelper) {
        mAReplacementOptionsFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectViewModelFactory(MAReplacementOptionsFragment mAReplacementOptionsFragment, MAViewModelFactory<MAReplacementOptionsViewModel> mAViewModelFactory) {
        mAReplacementOptionsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(MAReplacementOptionsFragment mAReplacementOptionsFragment) {
        injectViewModelFactory(mAReplacementOptionsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectMapConfiguration(mAReplacementOptionsFragment, (r) this.mapConfigurationProvider.get());
        injectMapProviderDelegate(mAReplacementOptionsFragment, (i) this.mapProviderDelegateProvider.get());
        injectImageLoader(mAReplacementOptionsFragment, (MAImageLoader) this.imageLoaderProvider.get());
        injectScreenNavigationHelper(mAReplacementOptionsFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectBannerFactory(mAReplacementOptionsFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectDestinationSpecificHandler(mAReplacementOptionsFragment, (ParkDestinationSpecificHandler) this.destinationSpecificHandlerProvider.get());
        injectDynamicData(mAReplacementOptionsFragment, (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
