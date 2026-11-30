package com.go.disney.disneycruise.chat.di.modules;

import android.app.Application;
import androidx.work.WorkManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideWorkManagerFactory implements Factory<WorkManager> {
    public static WorkManager provideWorkManager(ChatModule instance, Application application) {
        return (WorkManager) Preconditions.checkNotNullFromProvides(instance.provideWorkManager(application));
    }
}
