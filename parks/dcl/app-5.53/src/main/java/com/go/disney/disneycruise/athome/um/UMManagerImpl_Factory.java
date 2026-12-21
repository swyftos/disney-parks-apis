package com.go.disney.disneycruise.athome.um;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UMManagerImpl m477get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (DclUnifyMessaging) this.dclUnifyMessagingProvider.get(), (DclDataStorage) this.dclDataStorageProvider.get(), (BrazeNewRelicAnalytics) this.brazeNewRelicAnalyticsProvider.get(), (StickyEventBus) this.busProvider.get());
    }

    public static UMManagerImpl_Factory create(Provider<AuthenticationManager> authenticationManagerProvider, Provider<DclUnifyMessaging> dclUnifyMessagingProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider, Provider<StickyEventBus> busProvider) {
        return new UMManagerImpl_Factory(authenticationManagerProvider, dclUnifyMessagingProvider, dclDataStorageProvider, brazeNewRelicAnalyticsProvider, busProvider);
    }

    public static UMManagerImpl newInstance(AuthenticationManager authenticationManager, DclUnifyMessaging dclUnifyMessaging, DclDataStorage dclDataStorage, BrazeNewRelicAnalytics brazeNewRelicAnalytics, StickyEventBus bus) {
        return new UMManagerImpl(authenticationManager, dclUnifyMessaging, dclDataStorage, brazeNewRelicAnalytics, bus);
    }
}
