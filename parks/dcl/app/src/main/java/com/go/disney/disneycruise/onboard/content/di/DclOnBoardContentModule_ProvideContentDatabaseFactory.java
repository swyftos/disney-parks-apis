package com.go.disney.disneycruise.onboard.content.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardContentModule_ProvideContentDatabaseFactory implements Factory<ContentDatabase> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardContentModule module;

    private DclOnBoardContentModule_ProvideContentDatabaseFactory(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public ContentDatabase get() {
        return provideContentDatabase(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardContentModule_ProvideContentDatabaseFactory create(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardContentModule_ProvideContentDatabaseFactory(module, applicationProvider);
    }

    public static ContentDatabase provideContentDatabase(DclOnBoardContentModule instance, Application application) {
        return (ContentDatabase) Preconditions.checkNotNullFromProvides(instance.provideContentDatabase(application));
    }
}
