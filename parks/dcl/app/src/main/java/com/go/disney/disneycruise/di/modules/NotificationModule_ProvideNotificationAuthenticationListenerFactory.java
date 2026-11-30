package com.go.disney.disneycruise.di.modules;

import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NotificationModule_ProvideNotificationAuthenticationListenerFactory implements Factory<AuthenticationListener> {
    private final NotificationModule module;
    private final Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider;

    private NotificationModule_ProvideNotificationAuthenticationListenerFactory(NotificationModule notificationModule, Provider<UniversalNotificationWrapper> provider) {
        this.module = notificationModule;
        this.universalNotificationWrapperProvider = provider;
    }

    @Override // javax.inject.Provider
    public AuthenticationListener get() {
        return provideNotificationAuthenticationListener(this.module, this.universalNotificationWrapperProvider.get());
    }

    public static NotificationModule_ProvideNotificationAuthenticationListenerFactory create(NotificationModule notificationModule, Provider<UniversalNotificationWrapper> provider) {
        return new NotificationModule_ProvideNotificationAuthenticationListenerFactory(notificationModule, provider);
    }

    public static AuthenticationListener provideNotificationAuthenticationListener(NotificationModule notificationModule, UniversalNotificationWrapper universalNotificationWrapper) {
        return (AuthenticationListener) Preconditions.checkNotNullFromProvides(notificationModule.provideNotificationAuthenticationListener(universalNotificationWrapper));
    }
}
