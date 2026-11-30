package com.disney.wdpro.ma.das.ui.booking.legal;

import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsFragment_MembersInjector;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsViewModel;
import dagger.android.f;
import dagger.android.support.d;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasLegalFragment_MembersInjector implements b<DasLegalFragment> {
    private final j<f<Object>> androidInjectorProvider;
    private final j<f<Object>> androidInjectorProvider2;
    private final j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<MAViewModelFactory<MALegalDetailsViewModel>> viewModelFactoryProvider;

    private DasLegalFragment_MembersInjector(j<f<Object>> jVar, j<MAViewModelFactory<MALegalDetailsViewModel>> jVar2, j<f<Object>> jVar3, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar4) {
        this.androidInjectorProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
        this.androidInjectorProvider2 = jVar3;
        this.bannerFactoryProvider = jVar4;
    }

    public static b<DasLegalFragment> create(j<f<Object>> jVar, j<MAViewModelFactory<MALegalDetailsViewModel>> jVar2, j<f<Object>> jVar3, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar4) {
        return new DasLegalFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAndroidInjector(DasLegalFragment dasLegalFragment, f<Object> fVar) {
        dasLegalFragment.androidInjector = fVar;
    }

    public static void injectBannerFactory(DasLegalFragment dasLegalFragment, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasLegalFragment.bannerFactory = bannerFactory;
    }

    public void injectMembers(DasLegalFragment dasLegalFragment) {
        d.a(dasLegalFragment, (f) this.androidInjectorProvider.get());
        MALegalDetailsFragment_MembersInjector.injectViewModelFactory(dasLegalFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectAndroidInjector(dasLegalFragment, (f) this.androidInjectorProvider2.get());
        injectBannerFactory(dasLegalFragment, (BannerFactory) this.bannerFactoryProvider.get());
    }
}
