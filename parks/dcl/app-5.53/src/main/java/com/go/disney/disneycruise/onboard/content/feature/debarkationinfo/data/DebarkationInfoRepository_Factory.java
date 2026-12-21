package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DebarkationInfoRepository_Factory implements Factory<DebarkationInfoRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;

    private DebarkationInfoRepository_Factory(Provider<ContentDatabase> contentDatabaseProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DebarkationInfoRepository m1258get() {
        return newInstance((ContentDatabase) this.contentDatabaseProvider.get());
    }

    public static DebarkationInfoRepository_Factory create(Provider<ContentDatabase> contentDatabaseProvider) {
        return new DebarkationInfoRepository_Factory(contentDatabaseProvider);
    }

    public static DebarkationInfoRepository newInstance(ContentDatabase contentDatabase) {
        return new DebarkationInfoRepository(contentDatabase);
    }
}
