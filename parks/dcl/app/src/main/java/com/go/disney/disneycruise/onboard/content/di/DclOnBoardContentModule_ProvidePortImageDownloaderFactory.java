package com.go.disney.disneycruise.onboard.content.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardContentModule_ProvidePortImageDownloaderFactory implements Factory<PortImageDownloader> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardContentModule module;

    private DclOnBoardContentModule_ProvidePortImageDownloaderFactory(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public PortImageDownloader get() {
        return providePortImageDownloader(this.module, this.applicationProvider.get());
    }

    public static DclOnBoardContentModule_ProvidePortImageDownloaderFactory create(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardContentModule_ProvidePortImageDownloaderFactory(module, applicationProvider);
    }

    public static PortImageDownloader providePortImageDownloader(DclOnBoardContentModule instance, Application application) {
        return (PortImageDownloader) Preconditions.checkNotNullFromProvides(instance.providePortImageDownloader(application));
    }
}
