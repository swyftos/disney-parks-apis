package com.disney.wdpro.ma.das.ui.booking.party_selection.ui;

import com.disney.wdpro.ma.das.ui.common.ui.DasFragment_MembersInjector;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyFragment_MembersInjector implements bl0.b<DasBookingPartyFragment> {
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final dl0.j<n> crashHelperProvider;
    private final dl0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final dl0.j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final dl0.j<MAViewModelFactory<DasBookingPartyViewModel>> viewModelFactoryProvider;

    private DasBookingPartyFragment_MembersInjector(dl0.j<cl0.f<Object>> jVar, dl0.j<MAAssetTypeRendererFactory> jVar2, dl0.j<MAHeaderHelper> jVar3, dl0.j<n> jVar4, dl0.j<MAViewModelFactory<DasBookingPartyViewModel>> jVar5, dl0.j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        this.androidInjectorProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.snowballHeaderHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.bannerFactoryProvider = jVar6;
    }

    public static bl0.b<DasBookingPartyFragment> create(dl0.j<cl0.f<Object>> jVar, dl0.j<MAAssetTypeRendererFactory> jVar2, dl0.j<MAHeaderHelper> jVar3, dl0.j<n> jVar4, dl0.j<MAViewModelFactory<DasBookingPartyViewModel>> jVar5, dl0.j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar6) {
        return new DasBookingPartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBannerFactory(DasBookingPartyFragment dasBookingPartyFragment, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasBookingPartyFragment.bannerFactory = bannerFactory;
    }

    public static void injectViewModelFactory(DasBookingPartyFragment dasBookingPartyFragment, MAViewModelFactory<DasBookingPartyViewModel> mAViewModelFactory) {
        dasBookingPartyFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(DasBookingPartyFragment dasBookingPartyFragment) {
        dagger.android.support.f.a(dasBookingPartyFragment, (cl0.f) this.androidInjectorProvider.get());
        DasFragment_MembersInjector.injectRendererFactory(dasBookingPartyFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        DasFragment_MembersInjector.injectSnowballHeaderHelper(dasBookingPartyFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        DasFragment_MembersInjector.injectCrashHelper(dasBookingPartyFragment, (n) this.crashHelperProvider.get());
        injectViewModelFactory(dasBookingPartyFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectBannerFactory(dasBookingPartyFragment, (BannerFactory) this.bannerFactoryProvider.get());
    }
}
