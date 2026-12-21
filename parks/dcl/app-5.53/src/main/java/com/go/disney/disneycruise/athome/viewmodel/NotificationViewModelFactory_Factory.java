package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NotificationViewModelFactory_Factory implements Factory<NotificationViewModelFactory> {
    private final Provider<NotificationsPermissionStatusLiveData> notificationsPermissionStatusLiveDataProvider;

    private NotificationViewModelFactory_Factory(Provider<NotificationsPermissionStatusLiveData> notificationsPermissionStatusLiveDataProvider) {
        this.notificationsPermissionStatusLiveDataProvider = notificationsPermissionStatusLiveDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationViewModelFactory m535get() {
        return newInstance((NotificationsPermissionStatusLiveData) this.notificationsPermissionStatusLiveDataProvider.get());
    }

    public static NotificationViewModelFactory_Factory create(Provider<NotificationsPermissionStatusLiveData> notificationsPermissionStatusLiveDataProvider) {
        return new NotificationViewModelFactory_Factory(notificationsPermissionStatusLiveDataProvider);
    }

    public static NotificationViewModelFactory newInstance(NotificationsPermissionStatusLiveData notificationsPermissionStatusLiveData) {
        return new NotificationViewModelFactory(notificationsPermissionStatusLiveData);
    }
}
