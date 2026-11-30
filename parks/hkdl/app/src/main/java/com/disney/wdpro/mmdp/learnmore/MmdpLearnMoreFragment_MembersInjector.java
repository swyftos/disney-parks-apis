package com.disney.wdpro.mmdp.learnmore;

import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment_MembersInjector;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.learnmore.adapter.LearnMoreAdapter;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreFragment_MembersInjector implements bl0.b<MmdpLearnMoreFragment> {
    private final j<LearnMoreAdapter> adapterProvider;
    private final j<HeaderActions> baseHeaderActionsProvider;
    private final j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> errorBannerFactoryProvider;
    private final j<ViewModelFactory<MmdpLearnMoreViewModel>> viewModelFactoryProvider;

    private MmdpLearnMoreFragment_MembersInjector(j<HeaderActions> jVar, j<ViewModelFactory<MmdpLearnMoreViewModel>> jVar2, j<LearnMoreAdapter> jVar3, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar4) {
        this.baseHeaderActionsProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
        this.adapterProvider = jVar3;
        this.errorBannerFactoryProvider = jVar4;
    }

    public static bl0.b<MmdpLearnMoreFragment> create(j<HeaderActions> jVar, j<ViewModelFactory<MmdpLearnMoreViewModel>> jVar2, j<LearnMoreAdapter> jVar3, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar4) {
        return new MmdpLearnMoreFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAdapter(MmdpLearnMoreFragment mmdpLearnMoreFragment, LearnMoreAdapter learnMoreAdapter) {
        mmdpLearnMoreFragment.adapter = learnMoreAdapter;
    }

    public static void injectErrorBannerFactory(MmdpLearnMoreFragment mmdpLearnMoreFragment, BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        mmdpLearnMoreFragment.errorBannerFactory = bannerFactory;
    }

    public static void injectViewModelFactory(MmdpLearnMoreFragment mmdpLearnMoreFragment, ViewModelFactory<MmdpLearnMoreViewModel> viewModelFactory) {
        mmdpLearnMoreFragment.viewModelFactory = viewModelFactory;
    }

    public void injectMembers(MmdpLearnMoreFragment mmdpLearnMoreFragment) {
        MmdpBaseFragment_MembersInjector.injectBaseHeaderActions(mmdpLearnMoreFragment, (HeaderActions) this.baseHeaderActionsProvider.get());
        injectViewModelFactory(mmdpLearnMoreFragment, (ViewModelFactory) this.viewModelFactoryProvider.get());
        injectAdapter(mmdpLearnMoreFragment, (LearnMoreAdapter) this.adapterProvider.get());
        injectErrorBannerFactory(mmdpLearnMoreFragment, (BannerFactory) this.errorBannerFactoryProvider.get());
    }
}
