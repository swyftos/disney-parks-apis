package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.data.local.OnboardDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory implements Factory<OnboardDatabase> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardVirtualQueueModule module;

    private DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory(DclOnBoardVirtualQueueModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public OnboardDatabase get() {
        return provideOnboardDatabase(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory create(DclOnBoardVirtualQueueModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory(module, applicationProvider);
    }

    public static OnboardDatabase provideOnboardDatabase(DclOnBoardVirtualQueueModule instance, Application application) {
        return (OnboardDatabase) Preconditions.checkNotNullFromProvides(instance.provideOnboardDatabase(application));
    }
}
