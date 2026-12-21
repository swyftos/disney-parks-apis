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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UMNotificationSyncHelper m440get() {
        return provideUMBrazeSyncHelper(this.module, (UMManagerImpl) this.managerProvider.get(), (ResourceProvider) this.resourceProvider.get(), (UniversalNotificationWrapper) this.universalNotificationWrapperProvider.get(), (DclDataStorage) this.dclDataStorageProvider.get(), (CoroutineDispatcher) this.dispatcherProvider.get());
    }

    public static DCLProfileModule_ProvideUMBrazeSyncHelperFactory create(DCLProfileModule module, Provider<UMManagerImpl> managerProvider, Provider<ResourceProvider> resourceProvider, Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider, Provider<DclDataStorage> dclDataStorageProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new DCLProfileModule_ProvideUMBrazeSyncHelperFactory(module, managerProvider, resourceProvider, universalNotificationWrapperProvider, dclDataStorageProvider, dispatcherProvider);
    }

    public static UMNotificationSyncHelper provideUMBrazeSyncHelper(DCLProfileModule instance, UMManagerImpl manager, ResourceProvider resourceProvider, UniversalNotificationWrapper universalNotificationWrapper, DclDataStorage dclDataStorage, CoroutineDispatcher dispatcher) {
        return (UMNotificationSyncHelper) Preconditions.checkNotNullFromProvides(instance.provideUMBrazeSyncHelper(manager, resourceProvider, universalNotificationWrapper, dclDataStorage, dispatcher));
    }
}
