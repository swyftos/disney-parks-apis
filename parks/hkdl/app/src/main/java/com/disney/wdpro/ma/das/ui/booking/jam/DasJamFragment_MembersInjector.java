package com.disney.wdpro.ma.das.ui.booking.jam;

import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment_MembersInjector;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasJamFragment_MembersInjector implements bl0.b<DasJamFragment> {
    private final j<cl0.f<Object>> androidInjectorProvider;
    private final j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<n> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final j<MAViewModelFactory<DasJamViewModel>> viewModelFactoryProvider;

    private DasJamFragment_MembersInjector(j<cl0.f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<n> jVar4, j<MAViewModelFactory<DasJamViewModel>> jVar5, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6, j<DasDestination> jVar7) {
        this.androidInjectorProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.snowballHeaderHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.bannerFactoryProvider = jVar6;
        this.dasDestinationProvider = jVar7;
    }

    public static bl0.b<DasJamFragment> create(j<cl0.f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<n> jVar4, j<MAViewModelFactory<DasJamViewModel>> jVar5, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6, j<DasDestination> jVar7) {
        return new DasJamFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectBannerFactory(DasJamFragment dasJamFragment, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasJamFragment.bannerFactory = bannerFactory;
    }

    public static void injectDasDestination(DasJamFragment dasJamFragment, DasDestination dasDestination) {
        dasJamFragment.dasDestination = dasDestination;
    }

    public static void injectViewModelFactory(DasJamFragment dasJamFragment, MAViewModelFactory<DasJamViewModel> mAViewModelFactory) {
        dasJamFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(DasJamFragment dasJamFragment) {
        dagger.android.support.f.a(dasJamFragment, (cl0.f) this.androidInjectorProvider.get());
        DasFragment_MembersInjector.injectRendererFactory(dasJamFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        DasFragment_MembersInjector.injectSnowballHeaderHelper(dasJamFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        DasFragment_MembersInjector.injectCrashHelper(dasJamFragment, (n) this.crashHelperProvider.get());
        injectViewModelFactory(dasJamFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectBannerFactory(dasJamFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectDasDestination(dasJamFragment, (DasDestination) this.dasDestinationProvider.get());
    }
}
