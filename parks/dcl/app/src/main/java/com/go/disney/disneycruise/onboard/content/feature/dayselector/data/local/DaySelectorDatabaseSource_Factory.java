package com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DaySelectorDatabaseSource_Factory implements Factory<DaySelectorDatabaseSource> {
    private final Provider<ContentDatabase> contentDatabaseProvider;

    private DaySelectorDatabaseSource_Factory(Provider<ContentDatabase> contentDatabaseProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public DaySelectorDatabaseSource get() {
        return newInstance(this.contentDatabaseProvider.get());
    }

    public static DaySelectorDatabaseSource_Factory create(Provider<ContentDatabase> contentDatabaseProvider) {
        return new DaySelectorDatabaseSource_Factory(contentDatabaseProvider);
    }

    public static DaySelectorDatabaseSource newInstance(ContentDatabase contentDatabase) {
        return new DaySelectorDatabaseSource(contentDatabase);
    }
}
