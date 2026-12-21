package com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaySelectorDatabaseSource_Factory implements Factory<DaySelectorDatabaseSource> {
    private final Provider<ContentDatabase> contentDatabaseProvider;

    private DaySelectorDatabaseSource_Factory(Provider<ContentDatabase> contentDatabaseProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DaySelectorDatabaseSource m1247get() {
        return newInstance((ContentDatabase) this.contentDatabaseProvider.get());
    }

    public static DaySelectorDatabaseSource_Factory create(Provider<ContentDatabase> contentDatabaseProvider) {
        return new DaySelectorDatabaseSource_Factory(contentDatabaseProvider);
    }

    public static DaySelectorDatabaseSource newInstance(ContentDatabase contentDatabase) {
        return new DaySelectorDatabaseSource(contentDatabase);
    }
}
