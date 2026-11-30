package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class GuestServicesErrorViewModelFactory_Factory implements Factory<GuestServicesErrorViewModelFactory> {
    private final Provider<ChatAnalytics> chatAnalyticsProvider;

    private GuestServicesErrorViewModelFactory_Factory(Provider<ChatAnalytics> chatAnalyticsProvider) {
        this.chatAnalyticsProvider = chatAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public GuestServicesErrorViewModelFactory get() {
        return newInstance(this.chatAnalyticsProvider.get());
    }

    public static GuestServicesErrorViewModelFactory_Factory create(Provider<ChatAnalytics> chatAnalyticsProvider) {
        return new GuestServicesErrorViewModelFactory_Factory(chatAnalyticsProvider);
    }

    public static GuestServicesErrorViewModelFactory newInstance(ChatAnalytics chatAnalytics) {
        return new GuestServicesErrorViewModelFactory(chatAnalytics);
    }
}
