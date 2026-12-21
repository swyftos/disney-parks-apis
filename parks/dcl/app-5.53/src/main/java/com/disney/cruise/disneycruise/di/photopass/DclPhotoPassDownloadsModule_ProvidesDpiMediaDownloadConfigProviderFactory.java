package com.disney.cruise.disneycruise.di.photopass;

import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclPhotoPassDownloadsModule_ProvidesDpiMediaDownloadConfigProviderFactory implements Factory<DpiMediaDownloadEnvironment> {
    private final DclPhotoPassDownloadsModule module;

    private DclPhotoPassDownloadsModule_ProvidesDpiMediaDownloadConfigProviderFactory(DclPhotoPassDownloadsModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DpiMediaDownloadEnvironment get() {
        return providesDpiMediaDownloadConfigProvider(this.module);
    }

    public static DclPhotoPassDownloadsModule_ProvidesDpiMediaDownloadConfigProviderFactory create(DclPhotoPassDownloadsModule module) {
        return new DclPhotoPassDownloadsModule_ProvidesDpiMediaDownloadConfigProviderFactory(module);
    }

    public static DpiMediaDownloadEnvironment providesDpiMediaDownloadConfigProvider(DclPhotoPassDownloadsModule instance) {
        return (DpiMediaDownloadEnvironment) Preconditions.checkNotNullFromProvides(instance.providesDpiMediaDownloadConfigProvider());
    }
}
