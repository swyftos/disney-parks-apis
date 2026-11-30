package com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui;

import com.disney.wdpro.ma.das.ui.common.ui.DasFragment_MembersInjector;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyFragment_MembersInjector implements sk0.b<DasCancelPartyFragment> {
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final tk0.j<MAViewModelFactory<DasCancelPartyViewModel>> viewModelFactoryProvider;

    private DasCancelPartyFragment_MembersInjector(tk0.j<dagger.android.f<Object>> jVar, tk0.j<MAAssetTypeRendererFactory> jVar2, tk0.j<MAHeaderHelper> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<MAViewModelFactory<DasCancelPartyViewModel>> jVar5, tk0.j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        this.androidInjectorProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.snowballHeaderHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.bannerFactoryProvider = jVar6;
    }

    public static sk0.b<DasCancelPartyFragment> create(tk0.j<dagger.android.f<Object>> jVar, tk0.j<MAAssetTypeRendererFactory> jVar2, tk0.j<MAHeaderHelper> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<MAViewModelFactory<DasCancelPartyViewModel>> jVar5, tk0.j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        return new DasCancelPartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBannerFactory(DasCancelPartyFragment dasCancelPartyFragment, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasCancelPartyFragment.bannerFactory = bannerFactory;
    }

    public static void injectViewModelFactory(DasCancelPartyFragment dasCancelPartyFragment, MAViewModelFactory<DasCancelPartyViewModel> mAViewModelFactory) {
        dasCancelPartyFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(DasCancelPartyFragment dasCancelPartyFragment) {
        dagger.android.support.d.a(dasCancelPartyFragment, (dagger.android.f) this.androidInjectorProvider.get());
        DasFragment_MembersInjector.injectRendererFactory(dasCancelPartyFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        DasFragment_MembersInjector.injectSnowballHeaderHelper(dasCancelPartyFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        DasFragment_MembersInjector.injectCrashHelper(dasCancelPartyFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        injectViewModelFactory(dasCancelPartyFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectBannerFactory(dasCancelPartyFragment, (BannerFactory) this.bannerFactoryProvider.get());
    }
}
