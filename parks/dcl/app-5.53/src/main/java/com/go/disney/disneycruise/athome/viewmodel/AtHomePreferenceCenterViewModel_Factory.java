package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManager;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterViewModel_Factory implements Factory<AtHomePreferenceCenterViewModel> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<PreferenceCenterDataManager> preferenceCenterDataManagerProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<UMManager> umManagerProvider;
    private final Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider;

    private AtHomePreferenceCenterViewModel_Factory(Provider<PreferenceCenterDataManager> preferenceCenterDataManagerProvider, Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider, Provider<UMManager> umManagerProvider, Provider<ResourceProvider> resourceProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.preferenceCenterDataManagerProvider = preferenceCenterDataManagerProvider;
        this.universalNotificationWrapperProvider = universalNotificationWrapperProvider;
        this.umManagerProvider = umManagerProvider;
        this.resourceProvider = resourceProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomePreferenceCenterViewModel m523get() {
        return newInstance((PreferenceCenterDataManager) this.preferenceCenterDataManagerProvider.get(), (UniversalNotificationWrapper) this.universalNotificationWrapperProvider.get(), (UMManager) this.umManagerProvider.get(), (ResourceProvider) this.resourceProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
    }

    public static AtHomePreferenceCenterViewModel_Factory create(Provider<PreferenceCenterDataManager> preferenceCenterDataManagerProvider, Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider, Provider<UMManager> umManagerProvider, Provider<ResourceProvider> resourceProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new AtHomePreferenceCenterViewModel_Factory(preferenceCenterDataManagerProvider, universalNotificationWrapperProvider, umManagerProvider, resourceProvider, atHomeAnalyticsProvider);
    }

    public static AtHomePreferenceCenterViewModel newInstance(PreferenceCenterDataManager preferenceCenterDataManager, UniversalNotificationWrapper universalNotificationWrapper, UMManager umManager, ResourceProvider resourceProvider, AtHomeAnalytics atHomeAnalytics) {
        return new AtHomePreferenceCenterViewModel(preferenceCenterDataManager, universalNotificationWrapper, umManager, resourceProvider, atHomeAnalytics);
    }
}
