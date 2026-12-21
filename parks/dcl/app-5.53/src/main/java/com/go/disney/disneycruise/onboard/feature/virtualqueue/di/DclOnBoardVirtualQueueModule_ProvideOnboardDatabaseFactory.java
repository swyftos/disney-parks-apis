package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.data.local.OnboardDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory implements Factory<OnboardDatabase> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardVirtualQueueModule module;

    private DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory(DclOnBoardVirtualQueueModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardDatabase m1490get() {
        return provideOnboardDatabase(this.module, (Application) this.applicationProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory create(DclOnBoardVirtualQueueModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory(module, applicationProvider);
    }

    public static OnboardDatabase provideOnboardDatabase(DclOnBoardVirtualQueueModule instance, Application application) {
        return (OnboardDatabase) Preconditions.checkNotNullFromProvides(instance.provideOnboardDatabase(application));
    }
}
