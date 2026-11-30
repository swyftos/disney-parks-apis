package com.braze.storage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final /* synthetic */ class t1 extends AdaptedFunctionReference implements Function3, SuspendFunction {
    public t1(TriggerDataStoreProvider.Companion companion) {
        super(3, companion, TriggerDataStoreProvider.Companion.class, "migrateTriggersReeligibilityToJson", "migrateTriggersReeligibilityToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;", 4);
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return TriggerDataStoreProvider.getDataStore$migrateTriggersReeligibilityToJson((TriggerDataStoreProvider.Companion) ((AdaptedFunctionReference) this).receiver, (e5.c) obj, (g5.f) obj2, (Continuation) obj3);
    }
}
