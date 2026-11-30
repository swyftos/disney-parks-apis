package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DebarkationInfoRepository_Factory implements Factory<DebarkationInfoRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;

    private DebarkationInfoRepository_Factory(Provider<ContentDatabase> contentDatabaseProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public DebarkationInfoRepository get() {
        return newInstance(this.contentDatabaseProvider.get());
    }

    public static DebarkationInfoRepository_Factory create(Provider<ContentDatabase> contentDatabaseProvider) {
        return new DebarkationInfoRepository_Factory(contentDatabaseProvider);
    }

    public static DebarkationInfoRepository newInstance(ContentDatabase contentDatabase) {
        return new DebarkationInfoRepository(contentDatabase);
    }
}
