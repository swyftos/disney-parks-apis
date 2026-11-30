package com.disney.wdpro.dine.mvvm.specialrequests;

import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsViewModel_Factory implements e<SpecialRequestsViewModel> {
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<BookingConfirmNavigator> navigatorProvider;
    private final j<SpecialRequestStoreHelper> specialRequestStoreHelperProvider;
    private final j<SpecialRequestsResourceWrapper> specialRequestsResourceWrapperProvider;

    private SpecialRequestsViewModel_Factory(j<DineConfiguration> jVar, j<BookingConfirmNavigator> jVar2, j<SpecialRequestStoreHelper> jVar3, j<DineAnalyticsHelper> jVar4, j<SpecialRequestsResourceWrapper> jVar5) {
        this.dineConfigurationProvider = jVar;
        this.navigatorProvider = jVar2;
        this.specialRequestStoreHelperProvider = jVar3;
        this.dineAnalyticsHelperProvider = jVar4;
        this.specialRequestsResourceWrapperProvider = jVar5;
    }

    public static SpecialRequestsViewModel_Factory create(j<DineConfiguration> jVar, j<BookingConfirmNavigator> jVar2, j<SpecialRequestStoreHelper> jVar3, j<DineAnalyticsHelper> jVar4, j<SpecialRequestsResourceWrapper> jVar5) {
        return new SpecialRequestsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static SpecialRequestsViewModel newInstance(DineConfiguration dineConfiguration, BookingConfirmNavigator bookingConfirmNavigator, SpecialRequestStoreHelper specialRequestStoreHelper, DineAnalyticsHelper dineAnalyticsHelper, SpecialRequestsResourceWrapper specialRequestsResourceWrapper) {
        return new SpecialRequestsViewModel(dineConfiguration, bookingConfirmNavigator, specialRequestStoreHelper, dineAnalyticsHelper, specialRequestsResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestsViewModel m441get() {
        return newInstance((DineConfiguration) this.dineConfigurationProvider.get(), (BookingConfirmNavigator) this.navigatorProvider.get(), (SpecialRequestStoreHelper) this.specialRequestStoreHelperProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (SpecialRequestsResourceWrapper) this.specialRequestsResourceWrapperProvider.get());
    }
}
