package com.disney.wdpro.mmdp.partyselection;

import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment_MembersInjector;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.partyselection.adapter.MmdpPartySelectionAdapter;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragment_MembersInjector implements sk0.b<MmdpPartySelectionFragment> {
    private final j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> bannerFactoryProvider;
    private final j<HeaderActions> baseHeaderActionsProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<ViewModelFactory<MmdpPartySelectionViewModel>> mmdpPartySelectionViewModelFactoryProvider;
    private final j<MmdpPartySelectionAdapter> partySelectionAdapterProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private MmdpPartySelectionFragment_MembersInjector(j<HeaderActions> jVar, j<HeaderActions> jVar2, j<ScreenNavigationHelper> jVar3, j<ViewModelFactory<MmdpPartySelectionViewModel>> jVar4, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar5, j<MmdpPartySelectionAdapter> jVar6) {
        this.baseHeaderActionsProvider = jVar;
        this.headerActionsProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
        this.mmdpPartySelectionViewModelFactoryProvider = jVar4;
        this.bannerFactoryProvider = jVar5;
        this.partySelectionAdapterProvider = jVar6;
    }

    public static sk0.b<MmdpPartySelectionFragment> create(j<HeaderActions> jVar, j<HeaderActions> jVar2, j<ScreenNavigationHelper> jVar3, j<ViewModelFactory<MmdpPartySelectionViewModel>> jVar4, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar5, j<MmdpPartySelectionAdapter> jVar6) {
        return new MmdpPartySelectionFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBannerFactory(MmdpPartySelectionFragment mmdpPartySelectionFragment, BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        mmdpPartySelectionFragment.bannerFactory = bannerFactory;
    }

    public static void injectHeaderActions(MmdpPartySelectionFragment mmdpPartySelectionFragment, HeaderActions headerActions) {
        mmdpPartySelectionFragment.headerActions = headerActions;
    }

    public static void injectMmdpPartySelectionViewModelFactory(MmdpPartySelectionFragment mmdpPartySelectionFragment, ViewModelFactory<MmdpPartySelectionViewModel> viewModelFactory) {
        mmdpPartySelectionFragment.mmdpPartySelectionViewModelFactory = viewModelFactory;
    }

    public static void injectPartySelectionAdapter(MmdpPartySelectionFragment mmdpPartySelectionFragment, MmdpPartySelectionAdapter mmdpPartySelectionAdapter) {
        mmdpPartySelectionFragment.partySelectionAdapter = mmdpPartySelectionAdapter;
    }

    public static void injectScreenNavigationHelper(MmdpPartySelectionFragment mmdpPartySelectionFragment, ScreenNavigationHelper screenNavigationHelper) {
        mmdpPartySelectionFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public void injectMembers(MmdpPartySelectionFragment mmdpPartySelectionFragment) {
        MmdpBaseFragment_MembersInjector.injectBaseHeaderActions(mmdpPartySelectionFragment, (HeaderActions) this.baseHeaderActionsProvider.get());
        injectHeaderActions(mmdpPartySelectionFragment, (HeaderActions) this.headerActionsProvider.get());
        injectScreenNavigationHelper(mmdpPartySelectionFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectMmdpPartySelectionViewModelFactory(mmdpPartySelectionFragment, (ViewModelFactory) this.mmdpPartySelectionViewModelFactoryProvider.get());
        injectBannerFactory(mmdpPartySelectionFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectPartySelectionAdapter(mmdpPartySelectionFragment, (MmdpPartySelectionAdapter) this.partySelectionAdapterProvider.get());
    }
}
