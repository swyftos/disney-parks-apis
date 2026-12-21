package com.disney.cruise.disneycruise.onboard.authentication.di;

import android.app.Application;
import androidx.work.WorkManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclOnBoardAuthenticationModule_ProvideWorkManagerFactory implements Factory<WorkManager> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardAuthenticationModule module;

    private DclOnBoardAuthenticationModule_ProvideWorkManagerFactory(DclOnBoardAuthenticationModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public WorkManager get() {
        return provideWorkManager(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardAuthenticationModule_ProvideWorkManagerFactory create(DclOnBoardAuthenticationModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardAuthenticationModule_ProvideWorkManagerFactory(module, applicationProvider);
    }

    public static WorkManager provideWorkManager(DclOnBoardAuthenticationModule instance, Application application) {
        return (WorkManager) Preconditions.checkNotNullFromProvides(instance.provideWorkManager(application));
    }
}
