package com.go.disney.disneycruise.di;

import android.app.Application;
import androidx.core.app.NotificationManagerCompat;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideNotificationManagerCompatFactory implements Factory<NotificationManagerCompat> {
    public static NotificationManagerCompat provideNotificationManagerCompat(DclCommonsModule dclCommonsModule, Application application) {
        return (NotificationManagerCompat) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideNotificationManagerCompat(application));
    }
}
