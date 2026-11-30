package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.um.UMManagerImpl;
import com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideUMBrazeSyncHelperFactory implements Factory<UMNotificationSyncHelper> {
    private final Provider<DclDataStorage> dclDataStorageProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<UMManagerImpl> managerProvider;
    private final DCLProfileModule module;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider;

    private DCLProfileModule_ProvideUMBrazeSyncHelperFactory(DCLProfileModule module, Provider<UMManagerImpl> managerProvider, Provider<ResourceProvider> resourceProvider, Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.module = module;
        this.managerProvider = managerProvider;
        this.resourceProvider = resourceProvider;
        this.universalNotificationWrapperProvider = universalNotificationWrapperProvider;
        this.dclDataStorageProvider = dclDataStorageProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public UMNotificationSyncHelper get() {
        return provideUMBrazeSyncHelper(this.module, this.managerProvider.get(), this.resourceProvider.get(), this.universalNotificationWrapperProvider.get(), this.dclDataStorageProvider.get(), this.dispatcherProvider.get());
    }

    public static DCLProfileModule_ProvideUMBrazeSyncHelperFactory create(DCLProfileModule module, Provider<UMManagerImpl> managerProvider, Provider<ResourceProvider> resourceProvider, Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new DCLProfileModule_ProvideUMBrazeSyncHelperFactory(module, managerProvider, resourceProvider, universalNotificationWrapperProvider, dclDataStorageProvider, dispatcherProvider);
    }

    public static UMNotificationSyncHelper provideUMBrazeSyncHelper(DCLProfileModule instance, UMManagerImpl manager, ResourceProvider resourceProvider, UniversalNotificationWrapper universalNotificationWrapper, DclDataStorage dclDataStorage, CoroutineDispatcher dispatcher) {
        return (UMNotificationSyncHelper) Preconditions.checkNotNullFromProvides(instance.provideUMBrazeSyncHelper(manager, resourceProvider, universalNotificationWrapper, dclDataStorage, dispatcher));
    }
}
