package com.go.disney.disneycruise.onboard.content.feature.deckplans.data;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DeckPlansRepository_Factory implements Factory<DeckPlansRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;

    private DeckPlansRepository_Factory(Provider<ContentDatabase> contentDatabaseProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public DeckPlansRepository get() {
        return newInstance(this.contentDatabaseProvider.get());
    }

    public static DeckPlansRepository_Factory create(Provider<ContentDatabase> contentDatabaseProvider) {
        return new DeckPlansRepository_Factory(contentDatabaseProvider);
    }

    public static DeckPlansRepository newInstance(ContentDatabase contentDatabase) {
        return new DeckPlansRepository(contentDatabase);
    }
}
