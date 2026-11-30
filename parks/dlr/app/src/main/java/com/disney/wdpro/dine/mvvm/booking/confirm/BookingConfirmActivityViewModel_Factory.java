package com.disney.wdpro.dine.mvvm.booking.confirm;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityViewModel_Factory implements e<BookingConfirmActivityViewModel> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<BookingConfirmNavigator> navigatorProvider;
    private final j<PaymentDpayWidgetHandler> paymentDpayWidgetHandlerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private BookingConfirmActivityViewModel_Factory(j<StickyEventBus> jVar, j<BookingConfirmNavigator> jVar2, j<DineDateTimeResourceWrapper> jVar3, j<DineAnalyticsHelper> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6, j<PaymentDpayWidgetHandler> jVar7) {
        this.busProvider = jVar;
        this.navigatorProvider = jVar2;
        this.dateTimeResourceWrapperProvider = jVar3;
        this.dineAnalyticsHelperProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
        this.paymentDpayWidgetHandlerProvider = jVar7;
    }

    public static BookingConfirmActivityViewModel_Factory create(j<StickyEventBus> jVar, j<BookingConfirmNavigator> jVar2, j<DineDateTimeResourceWrapper> jVar3, j<DineAnalyticsHelper> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6, j<PaymentDpayWidgetHandler> jVar7) {
        return new BookingConfirmActivityViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static BookingConfirmActivityViewModel newInstance(StickyEventBus stickyEventBus, BookingConfirmNavigator bookingConfirmNavigator, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, DineAnalyticsHelper dineAnalyticsHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, PaymentDpayWidgetHandler paymentDpayWidgetHandler) {
        return new BookingConfirmActivityViewModel(stickyEventBus, bookingConfirmNavigator, dineDateTimeResourceWrapper, dineAnalyticsHelper, remoteConfiguration, aVar, paymentDpayWidgetHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmActivityViewModel m100get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (BookingConfirmNavigator) this.navigatorProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (PaymentDpayWidgetHandler) this.paymentDpayWidgetHandlerProvider.get());
    }
}
