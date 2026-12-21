package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.data.globaleagle.local.GlobalEagleLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory implements Factory<GlobalEagleLocalDataSource> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalEagleLocalDataSource m1385get() {
        return provideGlobalEagleLocalDataSource(this.module, (Application) this.applicationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory create(DclOnBoardCommonsModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory(module, applicationProvider);
    }

    public static GlobalEagleLocalDataSource provideGlobalEagleLocalDataSource(DclOnBoardCommonsModule instance, Application application) {
        return (GlobalEagleLocalDataSource) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleLocalDataSource(application));
    }
}
