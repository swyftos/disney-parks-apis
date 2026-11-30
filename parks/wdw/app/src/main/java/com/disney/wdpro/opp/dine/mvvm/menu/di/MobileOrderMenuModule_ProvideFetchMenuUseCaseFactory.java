package com.disney.wdpro.opp.dine.mvvm.menu.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCase;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import jm0.e;
import jm0.i;
import jm0.j;
import oq.b;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderMenuModule_ProvideFetchMenuUseCaseFactory implements e<FetchMenuUseCase> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<b> dispatcherProvider;
    private final j<MenuEventRecorderWrapper> menuEventRecorderWrapperProvider;
    private final j<MobileOrderMenuHandler> menuHandlerProvider;
    private final j<MobileOrderMenuRepository> menuRepositoryProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final MobileOrderMenuModule module;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private MobileOrderMenuModule_ProvideFetchMenuUseCaseFactory(MobileOrderMenuModule mobileOrderMenuModule, j<OppSession> jVar, j<MobileOrderMenuHandler> jVar2, j<MobileOrderMenuRepository> jVar3, j<MobileOrderArrivalWindowsRepository> jVar4, j<MenuEventRecorderWrapper> jVar5, j<OppTimeFormatter> jVar6, j<OppConfiguration> jVar7, j<MobileOrderCopyProvider> jVar8, j<OppAnalyticsHelper> jVar9, j<OppCrashHelper> jVar10, j<OppDataStorageManager> jVar11, j<AuthenticationManager> jVar12, j<b> jVar13) {
        this.module = mobileOrderMenuModule;
        this.oppSessionProvider = jVar;
        this.menuHandlerProvider = jVar2;
        this.menuRepositoryProvider = jVar3;
        this.arrivalWindowsRepositoryProvider = jVar4;
        this.menuEventRecorderWrapperProvider = jVar5;
        this.oppTimeFormatterProvider = jVar6;
        this.oppConfigurationProvider = jVar7;
        this.mobileOrderCopyProvider = jVar8;
        this.oppAnalyticsHelperProvider = jVar9;
        this.oppCrashHelperProvider = jVar10;
        this.oppDataStorageManagerProvider = jVar11;
        this.authenticationManagerProvider = jVar12;
        this.dispatcherProvider = jVar13;
    }

    public static MobileOrderMenuModule_ProvideFetchMenuUseCaseFactory create(MobileOrderMenuModule mobileOrderMenuModule, j<OppSession> jVar, j<MobileOrderMenuHandler> jVar2, j<MobileOrderMenuRepository> jVar3, j<MobileOrderArrivalWindowsRepository> jVar4, j<MenuEventRecorderWrapper> jVar5, j<OppTimeFormatter> jVar6, j<OppConfiguration> jVar7, j<MobileOrderCopyProvider> jVar8, j<OppAnalyticsHelper> jVar9, j<OppCrashHelper> jVar10, j<OppDataStorageManager> jVar11, j<AuthenticationManager> jVar12, j<b> jVar13) {
        return new MobileOrderMenuModule_ProvideFetchMenuUseCaseFactory(mobileOrderMenuModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static FetchMenuUseCase provideFetchMenuUseCase(MobileOrderMenuModule mobileOrderMenuModule, OppSession oppSession, MobileOrderMenuHandler mobileOrderMenuHandler, MobileOrderMenuRepository mobileOrderMenuRepository, MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, MenuEventRecorderWrapper menuEventRecorderWrapper, OppTimeFormatter oppTimeFormatter, OppConfiguration oppConfiguration, MobileOrderCopyProvider mobileOrderCopyProvider, OppAnalyticsHelper oppAnalyticsHelper, OppCrashHelper oppCrashHelper, OppDataStorageManager oppDataStorageManager, AuthenticationManager authenticationManager, b bVar) {
        return (FetchMenuUseCase) i.e(mobileOrderMenuModule.provideFetchMenuUseCase(oppSession, mobileOrderMenuHandler, mobileOrderMenuRepository, mobileOrderArrivalWindowsRepository, menuEventRecorderWrapper, oppTimeFormatter, oppConfiguration, mobileOrderCopyProvider, oppAnalyticsHelper, oppCrashHelper, oppDataStorageManager, authenticationManager, bVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchMenuUseCase m212get() {
        return provideFetchMenuUseCase(this.module, (OppSession) this.oppSessionProvider.get(), (MobileOrderMenuHandler) this.menuHandlerProvider.get(), (MobileOrderMenuRepository) this.menuRepositoryProvider.get(), (MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get(), (MenuEventRecorderWrapper) this.menuEventRecorderWrapperProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (b) this.dispatcherProvider.get());
    }
}
