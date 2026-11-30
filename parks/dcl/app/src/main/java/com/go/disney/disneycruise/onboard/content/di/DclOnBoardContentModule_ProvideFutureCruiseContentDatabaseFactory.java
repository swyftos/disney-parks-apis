package com.go.disney.disneycruise.onboard.content.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardContentModule_ProvideFutureCruiseContentDatabaseFactory implements Factory<FutureCruiseContentDatabase> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardContentModule module;

    private DclOnBoardContentModule_ProvideFutureCruiseContentDatabaseFactory(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseContentDatabase get() {
        return provideFutureCruiseContentDatabase(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardContentModule_ProvideFutureCruiseContentDatabaseFactory create(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardContentModule_ProvideFutureCruiseContentDatabaseFactory(module, applicationProvider);
    }

    public static FutureCruiseContentDatabase provideFutureCruiseContentDatabase(DclOnBoardContentModule instance, Application application) {
        return (FutureCruiseContentDatabase) Preconditions.checkNotNullFromProvides(instance.provideFutureCruiseContentDatabase(application));
    }
}
