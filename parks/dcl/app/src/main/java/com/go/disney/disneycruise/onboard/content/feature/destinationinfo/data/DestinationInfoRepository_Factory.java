package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DestinationInfoRepository_Factory implements Factory<DestinationInfoRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;

    private DestinationInfoRepository_Factory(Provider<ContentDatabase> contentDatabaseProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public DestinationInfoRepository get() {
        return newInstance(this.contentDatabaseProvider.get());
    }

    public static DestinationInfoRepository_Factory create(Provider<ContentDatabase> contentDatabaseProvider) {
        return new DestinationInfoRepository_Factory(contentDatabaseProvider);
    }

    public static DestinationInfoRepository newInstance(ContentDatabase contentDatabase) {
        return new DestinationInfoRepository(contentDatabase);
    }
}
