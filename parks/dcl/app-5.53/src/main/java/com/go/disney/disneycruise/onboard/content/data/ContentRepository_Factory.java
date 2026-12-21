package com.go.disney.disneycruise.onboard.content.data;

import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.remote.ContentApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ContentRepository_Factory implements Factory<ContentRepository> {
    private final Provider<ContentApiClient> contentApiClientProvider;
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final Provider<NetworkPreferences> networkPreferencesProvider;

    private ContentRepository_Factory(Provider<ContentApiClient> contentApiClientProvider, Provider<ContentDatabase> contentDatabaseProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        this.contentApiClientProvider = contentApiClientProvider;
        this.contentDatabaseProvider = contentDatabaseProvider;
        this.networkPreferencesProvider = networkPreferencesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContentRepository m1200get() {
        return newInstance((ContentApiClient) this.contentApiClientProvider.get(), (ContentDatabase) this.contentDatabaseProvider.get(), (NetworkPreferences) this.networkPreferencesProvider.get());
    }

    public static ContentRepository_Factory create(Provider<ContentApiClient> contentApiClientProvider, Provider<ContentDatabase> contentDatabaseProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        return new ContentRepository_Factory(contentApiClientProvider, contentDatabaseProvider, networkPreferencesProvider);
    }

    public static ContentRepository newInstance(ContentApiClient contentApiClient, ContentDatabase contentDatabase, NetworkPreferences networkPreferences) {
        return new ContentRepository(contentApiClient, contentDatabase, networkPreferences);
    }
}
