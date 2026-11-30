package com.disney.wdpro.mmdp.manage;

import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment_MembersInjector;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.manage.adapter.ManagePassesAdapter;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesFragment_MembersInjector implements sk0.b<MmdpManagePassesFragment> {
    private final j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> bannerFactoryProvider;
    private final j<HeaderActions> baseHeaderActionsProvider;
    private final j<ManagePassesAdapter> managePassesAdapterProvider;
    private final j<ViewModelFactory<MmdpManagePassesViewModel>> managePassesViewModelFactoryProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private MmdpManagePassesFragment_MembersInjector(j<HeaderActions> jVar, j<ManagePassesAdapter> jVar2, j<ViewModelFactory<MmdpManagePassesViewModel>> jVar3, j<ScreenNavigationHelper> jVar4, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar5) {
        this.baseHeaderActionsProvider = jVar;
        this.managePassesAdapterProvider = jVar2;
        this.managePassesViewModelFactoryProvider = jVar3;
        this.screenNavigationHelperProvider = jVar4;
        this.bannerFactoryProvider = jVar5;
    }

    public static sk0.b<MmdpManagePassesFragment> create(j<HeaderActions> jVar, j<ManagePassesAdapter> jVar2, j<ViewModelFactory<MmdpManagePassesViewModel>> jVar3, j<ScreenNavigationHelper> jVar4, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar5) {
        return new MmdpManagePassesFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectBannerFactory(MmdpManagePassesFragment mmdpManagePassesFragment, BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        mmdpManagePassesFragment.bannerFactory = bannerFactory;
    }

    public static void injectManagePassesAdapter(MmdpManagePassesFragment mmdpManagePassesFragment, ManagePassesAdapter managePassesAdapter) {
        mmdpManagePassesFragment.managePassesAdapter = managePassesAdapter;
    }

    public static void injectManagePassesViewModelFactory(MmdpManagePassesFragment mmdpManagePassesFragment, ViewModelFactory<MmdpManagePassesViewModel> viewModelFactory) {
        mmdpManagePassesFragment.managePassesViewModelFactory = viewModelFactory;
    }

    public static void injectScreenNavigationHelper(MmdpManagePassesFragment mmdpManagePassesFragment, ScreenNavigationHelper screenNavigationHelper) {
        mmdpManagePassesFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public void injectMembers(MmdpManagePassesFragment mmdpManagePassesFragment) {
        MmdpBaseFragment_MembersInjector.injectBaseHeaderActions(mmdpManagePassesFragment, (HeaderActions) this.baseHeaderActionsProvider.get());
        injectManagePassesAdapter(mmdpManagePassesFragment, (ManagePassesAdapter) this.managePassesAdapterProvider.get());
        injectManagePassesViewModelFactory(mmdpManagePassesFragment, (ViewModelFactory) this.managePassesViewModelFactoryProvider.get());
        injectScreenNavigationHelper(mmdpManagePassesFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectBannerFactory(mmdpManagePassesFragment, (BannerFactory) this.bannerFactoryProvider.get());
    }
}
