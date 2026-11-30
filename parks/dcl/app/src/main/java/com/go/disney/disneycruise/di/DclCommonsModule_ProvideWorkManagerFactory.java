package com.go.disney.disneycruise.di;

import android.app.Application;
import androidx.work.WorkManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideWorkManagerFactory implements Factory<WorkManager> {
    public static WorkManager provideWorkManager(DclCommonsModule dclCommonsModule, Application application) {
        return (WorkManager) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideWorkManager(application));
    }
}
