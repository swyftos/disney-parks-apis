package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.data.globaleagle.local.GlobalEagleLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory implements Factory<GlobalEagleLocalDataSource> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public GlobalEagleLocalDataSource get() {
        return provideGlobalEagleLocalDataSource(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory create(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory(module, applicationProvider);
    }

    public static GlobalEagleLocalDataSource provideGlobalEagleLocalDataSource(DclOnBoardCommonsModule instance, Application application) {
        return (GlobalEagleLocalDataSource) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleLocalDataSource(application));
    }
}
