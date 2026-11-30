package com.disney.wdpro.ma.das.ui.detail.ui;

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
public final class DasDetailFragment_MembersInjector implements bl0.b<DasDetailFragment> {
    private final j<cl0.f<Object>> androidInjectorProvider;
    private final j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<n> crashHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final j<MAViewModelFactory<DasDetailViewModel>> viewModelFactoryProvider;

    private DasDetailFragment_MembersInjector(j<cl0.f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<n> jVar4, j<MAViewModelFactory<DasDetailViewModel>> jVar5, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        this.androidInjectorProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.snowballHeaderHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.bannerFactoryProvider = jVar6;
    }

    public static bl0.b<DasDetailFragment> create(j<cl0.f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<n> jVar4, j<MAViewModelFactory<DasDetailViewModel>> jVar5, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        return new DasDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBannerFactory(DasDetailFragment dasDetailFragment, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasDetailFragment.bannerFactory = bannerFactory;
    }

    public static void injectViewModelFactory(DasDetailFragment dasDetailFragment, MAViewModelFactory<DasDetailViewModel> mAViewModelFactory) {
        dasDetailFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(DasDetailFragment dasDetailFragment) {
        dagger.android.support.f.a(dasDetailFragment, (cl0.f) this.androidInjectorProvider.get());
        DasFragment_MembersInjector.injectRendererFactory(dasDetailFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        DasFragment_MembersInjector.injectSnowballHeaderHelper(dasDetailFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        DasFragment_MembersInjector.injectCrashHelper(dasDetailFragment, (n) this.crashHelperProvider.get());
        injectViewModelFactory(dasDetailFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectBannerFactory(dasDetailFragment, (BannerFactory) this.bannerFactoryProvider.get());
    }
}
