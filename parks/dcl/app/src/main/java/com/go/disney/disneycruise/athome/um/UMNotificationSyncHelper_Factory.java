package com.go.disney.disneycruise.athome.um;

import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class UMNotificationSyncHelper_Factory implements Factory<UMNotificationSyncHelper> {
    private final Provider<DclDataStorage> dclDataStorageProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<UMManager> umManagerProvider;
    private final Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider;

    private UMNotificationSyncHelper_Factory(Provider<UMManager> umManagerProvider, Provider<ResourceProvider> resourceProvider, Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.umManagerProvider = umManagerProvider;
        this.resourceProvider = resourceProvider;
        this.universalNotificationWrapperProvider = universalNotificationWrapperProvider;
        this.dclDataStorageProvider = dclDataStorageProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public UMNotificationSyncHelper get() {
        return newInstance(this.umManagerProvider.get(), this.resourceProvider.get(), this.universalNotificationWrapperProvider.get(), this.dclDataStorageProvider.get(), this.dispatcherProvider.get());
    }

    public static UMNotificationSyncHelper_Factory create(Provider<UMManager> umManagerProvider, Provider<ResourceProvider> resourceProvider, Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new UMNotificationSyncHelper_Factory(umManagerProvider, resourceProvider, universalNotificationWrapperProvider, dclDataStorageProvider, dispatcherProvider);
    }

    public static UMNotificationSyncHelper newInstance(UMManager umManager, ResourceProvider resourceProvider, UniversalNotificationWrapper universalNotificationWrapper, DclDataStorage dclDataStorage, CoroutineDispatcher dispatcher) {
        return new UMNotificationSyncHelper(umManager, resourceProvider, universalNotificationWrapper, dclDataStorage, dispatcher);
    }
}
