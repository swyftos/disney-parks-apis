package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SeatingAreaViewModel_Factory implements e<SeatingAreaViewModel> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<ConfirmSessionProvider> confirmSessionProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<SeatingAreaNavigator> navigatorProvider;
    private final j<OrderCreatorOrchestrator> orderCreatorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<SeatingAreaWrapper> seatingAreaWrapperProvider;
    private final j<p> syncFacilityManagerProvider;

    private SeatingAreaViewModel_Factory(j<StickyEventBus> jVar, j<SeatingAreaNavigator> jVar2, j<ConfirmSessionProvider> jVar3, j<OrderCreatorOrchestrator> jVar4, j<DineAnalyticsHelper> jVar5, j<SeatingAreaWrapper> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8, j<AuthenticationManager> jVar9, j<p> jVar10, j<BookingErrorMessageHandler> jVar11) {
        this.busProvider = jVar;
        this.navigatorProvider = jVar2;
        this.confirmSessionProvider = jVar3;
        this.orderCreatorProvider = jVar4;
        this.dineAnalyticsHelperProvider = jVar5;
        this.seatingAreaWrapperProvider = jVar6;
        this.remoteConfigurationProvider = jVar7;
        this.appVersionUtilsProvider = jVar8;
        this.authenticationManagerProvider = jVar9;
        this.syncFacilityManagerProvider = jVar10;
        this.bookingErrorMessageHandlerProvider = jVar11;
    }

    public static SeatingAreaViewModel_Factory create(j<StickyEventBus> jVar, j<SeatingAreaNavigator> jVar2, j<ConfirmSessionProvider> jVar3, j<OrderCreatorOrchestrator> jVar4, j<DineAnalyticsHelper> jVar5, j<SeatingAreaWrapper> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8, j<AuthenticationManager> jVar9, j<p> jVar10, j<BookingErrorMessageHandler> jVar11) {
        return new SeatingAreaViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static SeatingAreaViewModel newInstance(StickyEventBus stickyEventBus, SeatingAreaNavigator seatingAreaNavigator, ConfirmSessionProvider confirmSessionProvider, OrderCreatorOrchestrator orderCreatorOrchestrator, DineAnalyticsHelper dineAnalyticsHelper, SeatingAreaWrapper seatingAreaWrapper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, AuthenticationManager authenticationManager, p pVar, BookingErrorMessageHandler bookingErrorMessageHandler) {
        return new SeatingAreaViewModel(stickyEventBus, seatingAreaNavigator, confirmSessionProvider, orderCreatorOrchestrator, dineAnalyticsHelper, seatingAreaWrapper, remoteConfiguration, aVar, authenticationManager, pVar, bookingErrorMessageHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaViewModel m220get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (SeatingAreaNavigator) this.navigatorProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (SeatingAreaWrapper) this.seatingAreaWrapperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (p) this.syncFacilityManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
    }
}
