package com.go.disney.disneycruise.onboard.content.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardContentModule_ProvidePortImageDownloaderFactory implements Factory<PortImageDownloader> {
    private final Provider<Application> applicationProvider;
    private final DclOnBoardContentModule module;

    private DclOnBoardContentModule_ProvidePortImageDownloaderFactory(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PortImageDownloader m1232get() {
        return providePortImageDownloader(this.module, (Application) this.applicationProvider.get());
    }

    public static DclOnBoardContentModule_ProvidePortImageDownloaderFactory create(DclOnBoardContentModule module, Provider<Application> applicationProvider) {
        return new DclOnBoardContentModule_ProvidePortImageDownloaderFactory(module, applicationProvider);
    }

    public static PortImageDownloader providePortImageDownloader(DclOnBoardContentModule instance, Application application) {
        return (PortImageDownloader) Preconditions.checkNotNullFromProvides(instance.providePortImageDownloader(application));
    }
}
