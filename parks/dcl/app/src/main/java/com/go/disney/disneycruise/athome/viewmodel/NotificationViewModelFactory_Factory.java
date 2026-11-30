package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NotificationViewModelFactory_Factory implements Factory<NotificationViewModelFactory> {
    private final Provider<NotificationsPermissionStatusLiveData> notificationsPermissionStatusLiveDataProvider;

    private NotificationViewModelFactory_Factory(Provider<NotificationsPermissionStatusLiveData> notificationsPermissionStatusLiveDataProvider) {
        this.notificationsPermissionStatusLiveDataProvider = notificationsPermissionStatusLiveDataProvider;
    }

    @Override // javax.inject.Provider
    public NotificationViewModelFactory get() {
        return newInstance(this.notificationsPermissionStatusLiveDataProvider.get());
    }

    public static NotificationViewModelFactory_Factory create(Provider<NotificationsPermissionStatusLiveData> notificationsPermissionStatusLiveDataProvider) {
        return new NotificationViewModelFactory_Factory(notificationsPermissionStatusLiveDataProvider);
    }

    public static NotificationViewModelFactory newInstance(NotificationsPermissionStatusLiveData notificationsPermissionStatusLiveData) {
        return new NotificationViewModelFactory(notificationsPermissionStatusLiveData);
    }
}
