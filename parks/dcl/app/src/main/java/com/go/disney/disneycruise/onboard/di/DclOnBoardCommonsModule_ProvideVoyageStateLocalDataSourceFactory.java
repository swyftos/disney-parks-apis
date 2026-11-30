package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVoyageStateLocalDataSourceFactory implements Factory<VoyageStateLocalDataSource> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideVoyageStateLocalDataSourceFactory(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public VoyageStateLocalDataSource get() {
        return provideVoyageStateLocalDataSource(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVoyageStateLocalDataSourceFactory create(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardCommonsModule_ProvideVoyageStateLocalDataSourceFactory(module, applicationProvider);
    }

    public static VoyageStateLocalDataSource provideVoyageStateLocalDataSource(DclOnBoardCommonsModule instance, Application application) {
        return (VoyageStateLocalDataSource) Preconditions.checkNotNullFromProvides(instance.provideVoyageStateLocalDataSource(application));
    }
}
