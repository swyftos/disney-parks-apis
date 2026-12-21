package com.braze.storage;

import p144kotlin.jvm.internal.C4430a;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final /* synthetic */ class c3 extends C4430a implements Ka.q {
    public c3(SessionStorageDataStoreProvider$Companion sessionStorageDataStoreProvider$Companion) {
        super(3, sessionStorageDataStoreProvider$Companion, SessionStorageDataStoreProvider$Companion.class, "migrateSealedSessionsMapToJson", "migrateSealedSessionsMapToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;", 4);
    }

    @Override // Ka.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((SessionStorageDataStoreProvider$Companion) this.receiver).migrateSealedSessionsMapToJson((p301x0.c) obj, (p327z0.f) obj2);
    }
}
