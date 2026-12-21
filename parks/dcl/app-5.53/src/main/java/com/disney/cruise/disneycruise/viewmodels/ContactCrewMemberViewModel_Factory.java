package com.disney.cruise.disneycruise.viewmodels;

import com.disney.cruise.disneycruise.analytics.ContactCrewMemberAnalytics;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ContactCrewMemberViewModel_Factory implements Factory<ContactCrewMemberViewModel> {
    private final Provider<ContactCrewMemberAnalytics> contactCrewMemberAnalyticsProvider;
    private final Provider<NavigationExecutor> navigationExecutorProvider;
    private final Provider<OnBoardDclRouter> onBoardDclRouterProvider;

    private ContactCrewMemberViewModel_Factory(Provider<NavigationExecutor> navigationExecutorProvider, Provider<OnBoardDclRouter> onBoardDclRouterProvider, Provider<ContactCrewMemberAnalytics> contactCrewMemberAnalyticsProvider) {
        this.navigationExecutorProvider = navigationExecutorProvider;
        this.onBoardDclRouterProvider = onBoardDclRouterProvider;
        this.contactCrewMemberAnalyticsProvider = contactCrewMemberAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ContactCrewMemberViewModel get() {
        return newInstance(this.navigationExecutorProvider.get(), this.onBoardDclRouterProvider.get(), this.contactCrewMemberAnalyticsProvider.get());
    }

    public static ContactCrewMemberViewModel_Factory create(Provider<NavigationExecutor> navigationExecutorProvider, Provider<OnBoardDclRouter> onBoardDclRouterProvider, Provider<ContactCrewMemberAnalytics> contactCrewMemberAnalyticsProvider) {
        return new ContactCrewMemberViewModel_Factory(navigationExecutorProvider, onBoardDclRouterProvider, contactCrewMemberAnalyticsProvider);
    }

    public static ContactCrewMemberViewModel newInstance(NavigationExecutor navigationExecutor, OnBoardDclRouter onBoardDclRouter, ContactCrewMemberAnalytics contactCrewMemberAnalytics) {
        return new ContactCrewMemberViewModel(navigationExecutor, onBoardDclRouter, contactCrewMemberAnalytics);
    }
}
