package com.disney.wdpro.ma.orion.ui.legal;

import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsFragment_MembersInjector implements sk0.b<OrionLegalDetailsFragment> {
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<MAViewModelFactory<OrionLegalDetailsViewModel>> viewModelFactoryProvider;

    private OrionLegalDetailsFragment_MembersInjector(j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar, j<MAViewModelFactory<OrionLegalDetailsViewModel>> jVar2) {
        this.bannerFactoryProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
    }

    public static sk0.b<OrionLegalDetailsFragment> create(j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar, j<MAViewModelFactory<OrionLegalDetailsViewModel>> jVar2) {
        return new OrionLegalDetailsFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectBannerFactory(OrionLegalDetailsFragment orionLegalDetailsFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionLegalDetailsFragment.bannerFactory = bannerFactory;
    }

    public static void injectViewModelFactory(OrionLegalDetailsFragment orionLegalDetailsFragment, MAViewModelFactory<OrionLegalDetailsViewModel> mAViewModelFactory) {
        orionLegalDetailsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionLegalDetailsFragment orionLegalDetailsFragment) {
        injectBannerFactory(orionLegalDetailsFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectViewModelFactory(orionLegalDetailsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
