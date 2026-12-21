package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class GuestServicesErrorViewModelFactory_Factory implements Factory<GuestServicesErrorViewModelFactory> {
    private final Provider<ChatAnalytics> chatAnalyticsProvider;

    private GuestServicesErrorViewModelFactory_Factory(Provider<ChatAnalytics> chatAnalyticsProvider) {
        this.chatAnalyticsProvider = chatAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestServicesErrorViewModelFactory m838get() {
        return newInstance((ChatAnalytics) this.chatAnalyticsProvider.get());
    }

    public static GuestServicesErrorViewModelFactory_Factory create(Provider<ChatAnalytics> chatAnalyticsProvider) {
        return new GuestServicesErrorViewModelFactory_Factory(chatAnalyticsProvider);
    }

    public static GuestServicesErrorViewModelFactory newInstance(ChatAnalytics chatAnalytics) {
        return new GuestServicesErrorViewModelFactory(chatAnalytics);
    }
}
