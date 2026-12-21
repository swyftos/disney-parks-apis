package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data;

import com.bumptech.glide.RequestManager;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DisneyPortMapRepository_Factory implements Factory<DisneyPortMapRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final Provider<RequestManager> glideRequestManagerProvider;
    private final Provider<PortImageDownloader> portImageDownloaderProvider;

    private DisneyPortMapRepository_Factory(Provider<ContentDatabase> contentDatabaseProvider, Provider<RequestManager> glideRequestManagerProvider, Provider<PortImageDownloader> portImageDownloaderProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
        this.glideRequestManagerProvider = glideRequestManagerProvider;
        this.portImageDownloaderProvider = portImageDownloaderProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyPortMapRepository m1291get() {
        return newInstance((ContentDatabase) this.contentDatabaseProvider.get(), (RequestManager) this.glideRequestManagerProvider.get(), (PortImageDownloader) this.portImageDownloaderProvider.get());
    }

    public static DisneyPortMapRepository_Factory create(Provider<ContentDatabase> contentDatabaseProvider, Provider<RequestManager> glideRequestManagerProvider, Provider<PortImageDownloader> portImageDownloaderProvider) {
        return new DisneyPortMapRepository_Factory(contentDatabaseProvider, glideRequestManagerProvider, portImageDownloaderProvider);
    }

    public static DisneyPortMapRepository newInstance(ContentDatabase contentDatabase, RequestManager glideRequestManager, PortImageDownloader portImageDownloader) {
        return new DisneyPortMapRepository(contentDatabase, glideRequestManager, portImageDownloader);
    }
}
