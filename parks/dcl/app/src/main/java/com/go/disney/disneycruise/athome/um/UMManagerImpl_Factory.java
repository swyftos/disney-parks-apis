package com.go.disney.disneycruise.athome.um;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class UMManagerImpl_Factory implements Factory<UMManagerImpl> {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<DclDataStorage> dclDataStorageProvider;
    private final Provider<DclUnifyMessaging> dclUnifyMessagingProvider;

    private UMManagerImpl_Factory(Provider<AuthenticationManager> authenticationManagerProvider, Provider<DclUnifyMessaging> dclUnifyMessagingProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider, Provider<StickyEventBus> busProvider) {
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.dclUnifyMessagingProvider = dclUnifyMessagingProvider;
        this.dclDataStorageProvider = dclDataStorageProvider;
        this.brazeNewRelicAnalyticsProvider = brazeNewRelicAnalyticsProvider;
        this.busProvider = busProvider;
    }

    @Override // javax.inject.Provider
    public UMManagerImpl get() {
        return newInstance(this.authenticationManagerProvider.get(), this.dclUnifyMessagingProvider.get(), this.dclDataStorageProvider.get(), this.brazeNewRelicAnalyticsProvider.get(), this.busProvider.get());
    }

    public static UMManagerImpl_Factory create(Provider<AuthenticationManager> authenticationManagerProvider, Provider<DclUnifyMessaging> dclUnifyMessagingProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider, Provider<StickyEventBus> busProvider) {
        return new UMManagerImpl_Factory(authenticationManagerProvider, dclUnifyMessagingProvider, dclDataStorageProvider, brazeNewRelicAnalyticsProvider, busProvider);
    }

    public static UMManagerImpl newInstance(AuthenticationManager authenticationManager, DclUnifyMessaging dclUnifyMessaging, DclDataStorage dclDataStorage, BrazeNewRelicAnalytics brazeNewRelicAnalytics, StickyEventBus bus) {
        return new UMManagerImpl(authenticationManager, dclUnifyMessaging, dclDataStorage, brazeNewRelicAnalytics, bus);
    }
}
