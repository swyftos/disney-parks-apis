package com.disney.wdpro.mmdp.manage;

import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesContentRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsViewGooglePassesCtaEnabledUseCase;
import com.disney.wdpro.mmdp.manage.analytics.MmdpManagePassesAnalyticsHelper;
import com.disney.wdpro.mmdp.manage.factory.MmdpManagePassesViewFactory;
import com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesNavigationHelper;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogViewModel;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesViewModel_Factory implements tk0.e<MmdpManagePassesViewModel> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<MmdpGuestDigitalPassInformationRepository> digitalPassInformationRepositoryProvider;
    private final j<MmdpGuestPassesDetailRepository> guestPassesDetailProvider;
    private final j<MmdpIsViewGooglePassesCtaEnabledUseCase> isViewGooglePassesCtaEnabledProvider;
    private final j<MmdpManagePassesAnalyticsHelper> managePassesAnalyticsHelperProvider;
    private final j<MmdpManagePassesContentRepository> managePassesContentRepositoryProvider;
    private final j<MmdpManagePassesNavigationHelper> managePassesNavigationHelperProvider;
    private final j<MmdpManagePassesViewFactory> managePassesViewsFactoryProvider;
    private final j<MmdpNfcDisabledDialogViewModel> nfcDisabledDialogViewModelProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<MmdpThemesCache> themesCacheProvider;

    private MmdpManagePassesViewModel_Factory(j<com.disney.wdpro.httpclient.authentication.f> jVar, j<MmdpManagePassesContentRepository> jVar2, j<MmdpThemesCache> jVar3, j<MmdpGuestDigitalPassInformationRepository> jVar4, j<MmdpGuestPassesDetailRepository> jVar5, j<MmdpManagePassesAnalyticsHelper> jVar6, j<ScreenNavigationHelper> jVar7, j<MmdpManagePassesNavigationHelper> jVar8, j<MmdpManagePassesViewFactory> jVar9, j<MmdpIsViewGooglePassesCtaEnabledUseCase> jVar10, j<MmdpNfcDisabledDialogViewModel> jVar11) {
        this.authenticationManagerProvider = jVar;
        this.managePassesContentRepositoryProvider = jVar2;
        this.themesCacheProvider = jVar3;
        this.digitalPassInformationRepositoryProvider = jVar4;
        this.guestPassesDetailProvider = jVar5;
        this.managePassesAnalyticsHelperProvider = jVar6;
        this.screenNavigationHelperProvider = jVar7;
        this.managePassesNavigationHelperProvider = jVar8;
        this.managePassesViewsFactoryProvider = jVar9;
        this.isViewGooglePassesCtaEnabledProvider = jVar10;
        this.nfcDisabledDialogViewModelProvider = jVar11;
    }

    public static MmdpManagePassesViewModel_Factory create(j<com.disney.wdpro.httpclient.authentication.f> jVar, j<MmdpManagePassesContentRepository> jVar2, j<MmdpThemesCache> jVar3, j<MmdpGuestDigitalPassInformationRepository> jVar4, j<MmdpGuestPassesDetailRepository> jVar5, j<MmdpManagePassesAnalyticsHelper> jVar6, j<ScreenNavigationHelper> jVar7, j<MmdpManagePassesNavigationHelper> jVar8, j<MmdpManagePassesViewFactory> jVar9, j<MmdpIsViewGooglePassesCtaEnabledUseCase> jVar10, j<MmdpNfcDisabledDialogViewModel> jVar11) {
        return new MmdpManagePassesViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static MmdpManagePassesViewModel newInstance(com.disney.wdpro.httpclient.authentication.f fVar, MmdpManagePassesContentRepository mmdpManagePassesContentRepository, MmdpThemesCache mmdpThemesCache, MmdpGuestDigitalPassInformationRepository mmdpGuestDigitalPassInformationRepository, MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository, MmdpManagePassesAnalyticsHelper mmdpManagePassesAnalyticsHelper, ScreenNavigationHelper screenNavigationHelper, MmdpManagePassesNavigationHelper mmdpManagePassesNavigationHelper, MmdpManagePassesViewFactory mmdpManagePassesViewFactory, MmdpIsViewGooglePassesCtaEnabledUseCase mmdpIsViewGooglePassesCtaEnabledUseCase, MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel) {
        return new MmdpManagePassesViewModel(fVar, mmdpManagePassesContentRepository, mmdpThemesCache, mmdpGuestDigitalPassInformationRepository, mmdpGuestPassesDetailRepository, mmdpManagePassesAnalyticsHelper, screenNavigationHelper, mmdpManagePassesNavigationHelper, mmdpManagePassesViewFactory, mmdpIsViewGooglePassesCtaEnabledUseCase, mmdpNfcDisabledDialogViewModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesViewModel m220get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (MmdpManagePassesContentRepository) this.managePassesContentRepositoryProvider.get(), (MmdpThemesCache) this.themesCacheProvider.get(), (MmdpGuestDigitalPassInformationRepository) this.digitalPassInformationRepositoryProvider.get(), (MmdpGuestPassesDetailRepository) this.guestPassesDetailProvider.get(), (MmdpManagePassesAnalyticsHelper) this.managePassesAnalyticsHelperProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (MmdpManagePassesNavigationHelper) this.managePassesNavigationHelperProvider.get(), (MmdpManagePassesViewFactory) this.managePassesViewsFactoryProvider.get(), (MmdpIsViewGooglePassesCtaEnabledUseCase) this.isViewGooglePassesCtaEnabledProvider.get(), (MmdpNfcDisabledDialogViewModel) this.nfcDisabledDialogViewModelProvider.get());
    }
}
