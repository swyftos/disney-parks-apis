package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data;

import com.bumptech.glide.RequestManager;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DisneyPortMapRepository_Factory implements Factory<DisneyPortMapRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final Provider<RequestManager> glideRequestManagerProvider;
    private final Provider<PortImageDownloader> portImageDownloaderProvider;

    private DisneyPortMapRepository_Factory(Provider<ContentDatabase> contentDatabaseProvider, Provider<RequestManager> glideRequestManagerProvider, Provider<PortImageDownloader> portImageDownloaderProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
        this.glideRequestManagerProvider = glideRequestManagerProvider;
        this.portImageDownloaderProvider = portImageDownloaderProvider;
    }

    @Override // javax.inject.Provider
    public DisneyPortMapRepository get() {
        return newInstance(this.contentDatabaseProvider.get(), this.glideRequestManagerProvider.get(), this.portImageDownloaderProvider.get());
    }

    public static DisneyPortMapRepository_Factory create(Provider<ContentDatabase> contentDatabaseProvider, Provider<RequestManager> glideRequestManagerProvider, Provider<PortImageDownloader> portImageDownloaderProvider) {
        return new DisneyPortMapRepository_Factory(contentDatabaseProvider, glideRequestManagerProvider, portImageDownloaderProvider);
    }

    public static DisneyPortMapRepository newInstance(ContentDatabase contentDatabase, RequestManager glideRequestManager, PortImageDownloader portImageDownloader) {
        return new DisneyPortMapRepository(contentDatabase, glideRequestManager, portImageDownloader);
    }
}
