package com.braze.storage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final /* synthetic */ class i extends AdaptedFunctionReference implements Function3, SuspendFunction {
    public i(ContentCardsDataStoreProvider.Companion companion) {
        super(3, companion, ContentCardsDataStoreProvider.Companion.class, "migrateContentCardsMetadataToJson", "migrateContentCardsMetadataToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;", 4);
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ContentCardsDataStoreProvider.getDataStore$migrateContentCardsMetadataToJson((ContentCardsDataStoreProvider.Companion) ((AdaptedFunctionReference) this).receiver, (i5.c) obj, (k5.f) obj2, (Continuation) obj3);
    }
}
