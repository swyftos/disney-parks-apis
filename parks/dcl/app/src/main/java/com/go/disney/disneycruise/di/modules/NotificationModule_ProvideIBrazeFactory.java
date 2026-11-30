package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.braze.IBraze;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NotificationModule_ProvideIBrazeFactory implements Factory<IBraze> {
    private final Provider<Context> contextProvider;
    private final NotificationModule module;

    private NotificationModule_ProvideIBrazeFactory(NotificationModule notificationModule, Provider<Context> provider) {
        this.module = notificationModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public IBraze get() {
        return provideIBraze(this.module, this.contextProvider.get());
    }

    public static NotificationModule_ProvideIBrazeFactory create(NotificationModule notificationModule, Provider<Context> provider) {
        return new NotificationModule_ProvideIBrazeFactory(notificationModule, provider);
    }

    public static IBraze provideIBraze(NotificationModule notificationModule, Context context) {
        return (IBraze) Preconditions.checkNotNullFromProvides(notificationModule.provideIBraze(context));
    }
}
