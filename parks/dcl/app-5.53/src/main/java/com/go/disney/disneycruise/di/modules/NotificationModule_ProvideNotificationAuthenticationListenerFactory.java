package com.go.disney.disneycruise.di.modules;

import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NotificationModule_ProvideNotificationAuthenticationListenerFactory implements Factory<AuthenticationListener> {
    private final NotificationModule module;
    private final Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider;

    private NotificationModule_ProvideNotificationAuthenticationListenerFactory(NotificationModule notificationModule, Provider<UniversalNotificationWrapper> provider) {
        this.module = notificationModule;
        this.universalNotificationWrapperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationListener m1127get() {
        return provideNotificationAuthenticationListener(this.module, (UniversalNotificationWrapper) this.universalNotificationWrapperProvider.get());
    }

    public static NotificationModule_ProvideNotificationAuthenticationListenerFactory create(NotificationModule notificationModule, Provider<UniversalNotificationWrapper> provider) {
        return new NotificationModule_ProvideNotificationAuthenticationListenerFactory(notificationModule, provider);
    }

    public static AuthenticationListener provideNotificationAuthenticationListener(NotificationModule notificationModule, UniversalNotificationWrapper universalNotificationWrapper) {
        return (AuthenticationListener) Preconditions.checkNotNullFromProvides(notificationModule.provideNotificationAuthenticationListener(universalNotificationWrapper));
    }
}
