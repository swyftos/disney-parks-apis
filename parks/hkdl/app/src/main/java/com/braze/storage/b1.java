package com.braze.storage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final /* synthetic */ class b1 extends AdaptedFunctionReference implements Function3, SuspendFunction {
    public b1(a1 a1Var) {
        super(3, a1Var, a1.class, "migrateIndividualReeligibilityMapToJson", "migrateIndividualReeligibilityMapToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;", 4);
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return GeofenceDataStoreProvider.getDataStore$migrateIndividualReeligibilityMapToJson((a1) ((AdaptedFunctionReference) this).receiver, (e5.c) obj, (g5.f) obj2, (Continuation) obj3);
    }
}
