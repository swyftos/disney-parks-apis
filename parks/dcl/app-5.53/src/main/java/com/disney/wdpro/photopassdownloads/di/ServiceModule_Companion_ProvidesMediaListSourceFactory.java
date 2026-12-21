package com.disney.wdpro.photopassdownloads.di;

import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.interfaces.CastAwayIdProvider;
import com.disney.wdpro.photopassdownloads.interfaces.MediaListSource;
import com.disney.wdpro.photopassdownloads.network.DpiMediaService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Optional;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class ServiceModule_Companion_ProvidesMediaListSourceFactory implements Factory<MediaListSource> {
    private final Provider<CastAwayIdProvider> castAwayIdProvider;
    private final Provider<DpiMediaDownloadEnvironment> dpiMediaDownloadEnvironmentProvider;
    private final Provider<DpiMediaService> dpiMediaServiceProvider;
    private final Provider<Optional<MediaListSource>> mediaListSourceProvider;

    public ServiceModule_Companion_ProvidesMediaListSourceFactory(Provider<Optional<MediaListSource>> mediaListSourceProvider, Provider<DpiMediaService> dpiMediaServiceProvider, Provider<DpiMediaDownloadEnvironment> dpiMediaDownloadEnvironmentProvider, Provider<CastAwayIdProvider> castAwayIdProvider) {
        this.mediaListSourceProvider = mediaListSourceProvider;
        this.dpiMediaServiceProvider = dpiMediaServiceProvider;
        this.dpiMediaDownloadEnvironmentProvider = dpiMediaDownloadEnvironmentProvider;
        this.castAwayIdProvider = castAwayIdProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MediaListSource m9957get() {
        return providesMediaListSource((Optional) this.mediaListSourceProvider.get(), (DpiMediaService) this.dpiMediaServiceProvider.get(), (DpiMediaDownloadEnvironment) this.dpiMediaDownloadEnvironmentProvider.get(), (CastAwayIdProvider) this.castAwayIdProvider.get());
    }

    public static ServiceModule_Companion_ProvidesMediaListSourceFactory create(Provider<Optional<MediaListSource>> mediaListSourceProvider, Provider<DpiMediaService> dpiMediaServiceProvider, Provider<DpiMediaDownloadEnvironment> dpiMediaDownloadEnvironmentProvider, Provider<CastAwayIdProvider> castAwayIdProvider) {
        return new ServiceModule_Companion_ProvidesMediaListSourceFactory(mediaListSourceProvider, dpiMediaServiceProvider, dpiMediaDownloadEnvironmentProvider, castAwayIdProvider);
    }

    public static MediaListSource providesMediaListSource(Optional<MediaListSource> mediaListSource, DpiMediaService dpiMediaService, DpiMediaDownloadEnvironment dpiMediaDownloadEnvironment, CastAwayIdProvider castAwayIdProvider) {
        return (MediaListSource) Preconditions.checkNotNullFromProvides(ServiceModule.INSTANCE.providesMediaListSource(mediaListSource, dpiMediaService, dpiMediaDownloadEnvironment, castAwayIdProvider));
    }
}
