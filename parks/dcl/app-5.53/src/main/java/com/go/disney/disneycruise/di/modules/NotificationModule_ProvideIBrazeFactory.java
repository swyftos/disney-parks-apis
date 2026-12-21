package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.braze.IBraze;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NotificationModule_ProvideIBrazeFactory implements Factory<IBraze> {
    private final Provider<Context> contextProvider;
    private final NotificationModule module;

    private NotificationModule_ProvideIBrazeFactory(NotificationModule notificationModule, Provider<Context> provider) {
        this.module = notificationModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IBraze m1126get() {
        return provideIBraze(this.module, (Context) this.contextProvider.get());
    }

    public static NotificationModule_ProvideIBrazeFactory create(NotificationModule notificationModule, Provider<Context> provider) {
        return new NotificationModule_ProvideIBrazeFactory(notificationModule, provider);
    }

    public static IBraze provideIBraze(NotificationModule notificationModule, Context context) {
        return (IBraze) Preconditions.checkNotNullFromProvides(notificationModule.provideIBraze(context));
    }
}
