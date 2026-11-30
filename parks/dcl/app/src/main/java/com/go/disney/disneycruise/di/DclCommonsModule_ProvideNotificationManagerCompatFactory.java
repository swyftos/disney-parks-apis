package com.go.disney.disneycruise.di;

import android.app.Application;
import androidx.core.app.NotificationManagerCompat;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideNotificationManagerCompatFactory implements Factory<NotificationManagerCompat> {
    public static NotificationManagerCompat provideNotificationManagerCompat(DclCommonsModule dclCommonsModule, Application application) {
        return (NotificationManagerCompat) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideNotificationManagerCompat(application));
    }
}
