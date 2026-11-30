package com.disney.wdpro.mmdp.allset;

import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.allset.adapter.AllSetAdapter;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment_MembersInjector;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetFragment_MembersInjector implements sk0.b<MmdpAllSetFragment> {
    private final j<AllSetAdapter> allSetAdapterProvider;
    private final j<HeaderActions> baseHeaderActionsProvider;
    private final j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> errorBannerFactoryProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<ViewModelFactory<MmdpAllSetViewModel>> mmdpAllSetViewModelFactoryProvider;

    private MmdpAllSetFragment_MembersInjector(j<HeaderActions> jVar, j<HeaderActions> jVar2, j<ViewModelFactory<MmdpAllSetViewModel>> jVar3, j<AllSetAdapter> jVar4, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar5) {
        this.baseHeaderActionsProvider = jVar;
        this.headerActionsProvider = jVar2;
        this.mmdpAllSetViewModelFactoryProvider = jVar3;
        this.allSetAdapterProvider = jVar4;
        this.errorBannerFactoryProvider = jVar5;
    }

    public static sk0.b<MmdpAllSetFragment> create(j<HeaderActions> jVar, j<HeaderActions> jVar2, j<ViewModelFactory<MmdpAllSetViewModel>> jVar3, j<AllSetAdapter> jVar4, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar5) {
        return new MmdpAllSetFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectAllSetAdapter(MmdpAllSetFragment mmdpAllSetFragment, AllSetAdapter allSetAdapter) {
        mmdpAllSetFragment.allSetAdapter = allSetAdapter;
    }

    public static void injectErrorBannerFactory(MmdpAllSetFragment mmdpAllSetFragment, BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        mmdpAllSetFragment.errorBannerFactory = bannerFactory;
    }

    public static void injectHeaderActions(MmdpAllSetFragment mmdpAllSetFragment, HeaderActions headerActions) {
        mmdpAllSetFragment.headerActions = headerActions;
    }

    public static void injectMmdpAllSetViewModelFactory(MmdpAllSetFragment mmdpAllSetFragment, ViewModelFactory<MmdpAllSetViewModel> viewModelFactory) {
        mmdpAllSetFragment.mmdpAllSetViewModelFactory = viewModelFactory;
    }

    public void injectMembers(MmdpAllSetFragment mmdpAllSetFragment) {
        MmdpBaseFragment_MembersInjector.injectBaseHeaderActions(mmdpAllSetFragment, (HeaderActions) this.baseHeaderActionsProvider.get());
        injectHeaderActions(mmdpAllSetFragment, (HeaderActions) this.headerActionsProvider.get());
        injectMmdpAllSetViewModelFactory(mmdpAllSetFragment, (ViewModelFactory) this.mmdpAllSetViewModelFactoryProvider.get());
        injectAllSetAdapter(mmdpAllSetFragment, (AllSetAdapter) this.allSetAdapterProvider.get());
        injectErrorBannerFactory(mmdpAllSetFragment, (BannerFactory) this.errorBannerFactoryProvider.get());
    }
}
