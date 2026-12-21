package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DestinationInfoRepository_Factory implements Factory<DestinationInfoRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;

    private DestinationInfoRepository_Factory(Provider<ContentDatabase> contentDatabaseProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DestinationInfoRepository m1284get() {
        return newInstance((ContentDatabase) this.contentDatabaseProvider.get());
    }

    public static DestinationInfoRepository_Factory create(Provider<ContentDatabase> contentDatabaseProvider) {
        return new DestinationInfoRepository_Factory(contentDatabaseProvider);
    }

    public static DestinationInfoRepository newInstance(ContentDatabase contentDatabase) {
        return new DestinationInfoRepository(contentDatabase);
    }
}
