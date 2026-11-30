package com.disney.wdpro.ma.das.ui.booking.primary_selection.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment_MembersInjector;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import dagger.android.f;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasPrimarySelectionFragment_MembersInjector implements sk0.b<DasPrimarySelectionFragment> {
    private final j<f<Object>> androidInjectorProvider;
    private final j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final j<MAViewModelFactory<DasPrimarySelectionViewModel>> viewModelFactoryProvider;

    private DasPrimarySelectionFragment_MembersInjector(j<f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<o> jVar4, j<MAViewModelFactory<DasPrimarySelectionViewModel>> jVar5, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        this.androidInjectorProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.snowballHeaderHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.bannerFactoryProvider = jVar6;
    }

    public static sk0.b<DasPrimarySelectionFragment> create(j<f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<o> jVar4, j<MAViewModelFactory<DasPrimarySelectionViewModel>> jVar5, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        return new DasPrimarySelectionFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBannerFactory(DasPrimarySelectionFragment dasPrimarySelectionFragment, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasPrimarySelectionFragment.bannerFactory = bannerFactory;
    }

    public static void injectViewModelFactory(DasPrimarySelectionFragment dasPrimarySelectionFragment, MAViewModelFactory<DasPrimarySelectionViewModel> mAViewModelFactory) {
        dasPrimarySelectionFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(DasPrimarySelectionFragment dasPrimarySelectionFragment) {
        dagger.android.support.d.a(dasPrimarySelectionFragment, (f) this.androidInjectorProvider.get());
        DasFragment_MembersInjector.injectRendererFactory(dasPrimarySelectionFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        DasFragment_MembersInjector.injectSnowballHeaderHelper(dasPrimarySelectionFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        DasFragment_MembersInjector.injectCrashHelper(dasPrimarySelectionFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(dasPrimarySelectionFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectBannerFactory(dasPrimarySelectionFragment, (BannerFactory) this.bannerFactoryProvider.get());
    }
}
