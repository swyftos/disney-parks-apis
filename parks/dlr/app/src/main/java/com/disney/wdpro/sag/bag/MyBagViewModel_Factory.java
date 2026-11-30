package com.disney.wdpro.sag.bag;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory;
import com.disney.wdpro.sag.common.domain.usecase.IsTutorialAlreadySeenUseCase;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagViewModel_Factory implements tk0.e<MyBagViewModel> {
    private final tk0.j<ScanAndGoAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<MobileCheckoutCheckoutEventRecorder> checkoutEventRecorderProvider;
    private final tk0.j<ScanAndGoCopyProvider> copyProvider;
    private final tk0.j<ScanAndGoCrashHelper> crashHelperProvider;
    private final tk0.j<MobileCheckoutShoppingBagEventRecorder> eventRecorderProvider;
    private final tk0.j<MobileCheckoutEventRecorderResourceWrapper> eventRecorderResourceWrapperProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<IsTutorialAlreadySeenUseCase> isTutorialAlreadySeenUseCaseProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final tk0.j<ScanAndGoConfiguration> scanAndGoConfigurationProvider;
    private final tk0.j<MobileCheckoutScannerEventRecorder> scannerEventRecorderProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;
    private final tk0.j<ShoppingBagRepository> shoppingBagRepositoryProvider;
    private final tk0.j<ScanAndGoStoresRepository> storesRepositoryProvider;
    private final tk0.j<MyBagViewModelFactory> viewModelFactoryProvider;

    private MyBagViewModel_Factory(tk0.j<ScanAndGoSession> jVar, tk0.j<MyBagViewModelFactory> jVar2, tk0.j<ScanAndGoStoresRepository> jVar3, tk0.j<ScanAndGoAnalyticsHelper> jVar4, tk0.j<yn.l> jVar5, tk0.j<ShoppingBagRepository> jVar6, tk0.j<ProfileEnvironment> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<com.disney.wdpro.commons.monitor.l> jVar9, tk0.j<ScanAndGoConfiguration> jVar10, tk0.j<ScanAndGoCopyProvider> jVar11, tk0.j<MobileCheckoutShoppingBagEventRecorder> jVar12, tk0.j<MobileCheckoutScannerEventRecorder> jVar13, tk0.j<MobileCheckoutCheckoutEventRecorder> jVar14, tk0.j<MobileCheckoutEventRecorderResourceWrapper> jVar15, tk0.j<IsTutorialAlreadySeenUseCase> jVar16) {
        this.sessionProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
        this.storesRepositoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
        this.shoppingBagRepositoryProvider = jVar6;
        this.profileEnvironmentProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.locationMonitorProvider = jVar9;
        this.scanAndGoConfigurationProvider = jVar10;
        this.copyProvider = jVar11;
        this.eventRecorderProvider = jVar12;
        this.scannerEventRecorderProvider = jVar13;
        this.checkoutEventRecorderProvider = jVar14;
        this.eventRecorderResourceWrapperProvider = jVar15;
        this.isTutorialAlreadySeenUseCaseProvider = jVar16;
    }

    public static MyBagViewModel_Factory create(tk0.j<ScanAndGoSession> jVar, tk0.j<MyBagViewModelFactory> jVar2, tk0.j<ScanAndGoStoresRepository> jVar3, tk0.j<ScanAndGoAnalyticsHelper> jVar4, tk0.j<yn.l> jVar5, tk0.j<ShoppingBagRepository> jVar6, tk0.j<ProfileEnvironment> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<com.disney.wdpro.commons.monitor.l> jVar9, tk0.j<ScanAndGoConfiguration> jVar10, tk0.j<ScanAndGoCopyProvider> jVar11, tk0.j<MobileCheckoutShoppingBagEventRecorder> jVar12, tk0.j<MobileCheckoutScannerEventRecorder> jVar13, tk0.j<MobileCheckoutCheckoutEventRecorder> jVar14, tk0.j<MobileCheckoutEventRecorderResourceWrapper> jVar15, tk0.j<IsTutorialAlreadySeenUseCase> jVar16) {
        return new MyBagViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static MyBagViewModel newInstance(ScanAndGoSession scanAndGoSession, MyBagViewModelFactory myBagViewModelFactory, ScanAndGoStoresRepository scanAndGoStoresRepository, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, yn.l lVar, ShoppingBagRepository shoppingBagRepository, ProfileEnvironment profileEnvironment, ScanAndGoCrashHelper scanAndGoCrashHelper, com.disney.wdpro.commons.monitor.l lVar2, ScanAndGoConfiguration scanAndGoConfiguration, ScanAndGoCopyProvider scanAndGoCopyProvider, MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder, MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder, MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase) {
        return new MyBagViewModel(scanAndGoSession, myBagViewModelFactory, scanAndGoStoresRepository, scanAndGoAnalyticsHelper, lVar, shoppingBagRepository, profileEnvironment, scanAndGoCrashHelper, lVar2, scanAndGoConfiguration, scanAndGoCopyProvider, mobileCheckoutShoppingBagEventRecorder, mobileCheckoutScannerEventRecorder, mobileCheckoutCheckoutEventRecorder, mobileCheckoutEventRecorderResourceWrapper, isTutorialAlreadySeenUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyBagViewModel m108get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (MyBagViewModelFactory) this.viewModelFactoryProvider.get(), (ScanAndGoStoresRepository) this.storesRepositoryProvider.get(), (ScanAndGoAnalyticsHelper) this.analyticsHelperProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (ShoppingBagRepository) this.shoppingBagRepositoryProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (ScanAndGoCrashHelper) this.crashHelperProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (ScanAndGoConfiguration) this.scanAndGoConfigurationProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get(), (MobileCheckoutShoppingBagEventRecorder) this.eventRecorderProvider.get(), (MobileCheckoutScannerEventRecorder) this.scannerEventRecorderProvider.get(), (MobileCheckoutCheckoutEventRecorder) this.checkoutEventRecorderProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.eventRecorderResourceWrapperProvider.get(), (IsTutorialAlreadySeenUseCase) this.isTutorialAlreadySeenUseCaseProvider.get());
    }
}
