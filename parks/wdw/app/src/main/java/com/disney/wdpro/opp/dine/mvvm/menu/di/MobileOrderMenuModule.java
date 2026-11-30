package com.disney.wdpro.opp.dine.mvvm.menu.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCase;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuForSpecialHourRecyclerModelMapperUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuRecyclerModelMapperUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderMenuUseCases;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oq.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJy\u0010#\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J'\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\"H\u0007¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderMenuModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepositoryImpl;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;", "provideMenuRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler;", "menuHandler", "menuRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "arrivalWindowsRepository", "Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;", "menuEventRecorderWrapper", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "oppCrashHelper", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "oppDataStorageManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Loq/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;", "provideFetchMenuUseCase", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Loq/b;)Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuForSpecialHourRecyclerModelMapperUseCaseImpl;", "getMenuForSpecialHourUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerModelMapperUseCaseImpl;", "getMenuUseCase", "fetchMenuUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderMenuUseCases;", "provideMenuUseCases", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuForSpecialHourRecyclerModelMapperUseCaseImpl;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerModelMapperUseCaseImpl;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderMenuUseCases;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderMenuModule {
    public static final int $stable = 0;

    @NotNull
    public final FetchMenuUseCase provideFetchMenuUseCase(@NotNull OppSession oppSession, @NotNull MobileOrderMenuHandler menuHandler, @NotNull MobileOrderMenuRepository menuRepository, @NotNull MobileOrderArrivalWindowsRepository arrivalWindowsRepository, @NotNull MenuEventRecorderWrapper menuEventRecorderWrapper, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull OppConfiguration oppConfiguration, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull OppCrashHelper oppCrashHelper, @NotNull OppDataStorageManager oppDataStorageManager, @NotNull AuthenticationManager authenticationManager, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b dispatcherProvider) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(menuHandler, "menuHandler");
        Intrinsics.checkNotNullParameter(menuRepository, "menuRepository");
        Intrinsics.checkNotNullParameter(arrivalWindowsRepository, "arrivalWindowsRepository");
        Intrinsics.checkNotNullParameter(menuEventRecorderWrapper, "menuEventRecorderWrapper");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(oppCrashHelper, "oppCrashHelper");
        Intrinsics.checkNotNullParameter(oppDataStorageManager, "oppDataStorageManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        return new FetchMenuUseCaseImpl(menuHandler.getFacilityId(), menuHandler.getFinderItem(), oppSession, menuEventRecorderWrapper, menuRepository, arrivalWindowsRepository, oppTimeFormatter, oppConfiguration, mobileOrderCopyProvider, oppAnalyticsHelper, oppCrashHelper, oppDataStorageManager, authenticationManager, dispatcherProvider);
    }

    @NotNull
    public final MobileOrderMenuRepository provideMenuRepository(@NotNull MobileOrderMenuRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderMenuUseCases provideMenuUseCases(@NotNull MenuForSpecialHourRecyclerModelMapperUseCaseImpl getMenuForSpecialHourUseCase, @NotNull MenuRecyclerModelMapperUseCaseImpl getMenuUseCase, @NotNull FetchMenuUseCase fetchMenuUseCase) {
        Intrinsics.checkNotNullParameter(getMenuForSpecialHourUseCase, "getMenuForSpecialHourUseCase");
        Intrinsics.checkNotNullParameter(getMenuUseCase, "getMenuUseCase");
        Intrinsics.checkNotNullParameter(fetchMenuUseCase, "fetchMenuUseCase");
        return new MobileOrderMenuUseCases(getMenuForSpecialHourUseCase, getMenuUseCase, fetchMenuUseCase);
    }
}
