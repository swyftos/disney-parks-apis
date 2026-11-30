package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.httpclient.authentication.f;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaViewModel_Factory implements e<SeatingAreaViewModel> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<f> authenticationManagerProvider;
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<ConfirmSessionProvider> confirmSessionProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<SeatingAreaNavigator> navigatorProvider;
    private final j<OrderCreatorOrchestrator> orderCreatorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<SeatingAreaWrapper> seatingAreaWrapperProvider;
    private final j<n> syncFacilityManagerProvider;

    private SeatingAreaViewModel_Factory(j<StickyEventBus> jVar, j<SeatingAreaNavigator> jVar2, j<ConfirmSessionProvider> jVar3, j<OrderCreatorOrchestrator> jVar4, j<DineAnalyticsHelper> jVar5, j<SeatingAreaWrapper> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8, j<f> jVar9, j<n> jVar10, j<BookingErrorMessageHandler> jVar11) {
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

    public static SeatingAreaViewModel_Factory create(j<StickyEventBus> jVar, j<SeatingAreaNavigator> jVar2, j<ConfirmSessionProvider> jVar3, j<OrderCreatorOrchestrator> jVar4, j<DineAnalyticsHelper> jVar5, j<SeatingAreaWrapper> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8, j<f> jVar9, j<n> jVar10, j<BookingErrorMessageHandler> jVar11) {
        return new SeatingAreaViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static SeatingAreaViewModel newInstance(StickyEventBus stickyEventBus, SeatingAreaNavigator seatingAreaNavigator, ConfirmSessionProvider confirmSessionProvider, OrderCreatorOrchestrator orderCreatorOrchestrator, DineAnalyticsHelper dineAnalyticsHelper, SeatingAreaWrapper seatingAreaWrapper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, f fVar, n nVar, BookingErrorMessageHandler bookingErrorMessageHandler) {
        return new SeatingAreaViewModel(stickyEventBus, seatingAreaNavigator, confirmSessionProvider, orderCreatorOrchestrator, dineAnalyticsHelper, seatingAreaWrapper, remoteConfiguration, aVar, fVar, nVar, bookingErrorMessageHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaViewModel m177get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (SeatingAreaNavigator) this.navigatorProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (SeatingAreaWrapper) this.seatingAreaWrapperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (f) this.authenticationManagerProvider.get(), (n) this.syncFacilityManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
    }
}
