package com.braze.storage;

import p144kotlin.jvm.internal.C4430a;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final /* synthetic */ class g2 extends C4430a implements Ka.q {
    public g2(PushDeliveryDataStoreProvider$Companion pushDeliveryDataStoreProvider$Companion) {
        super(3, pushDeliveryDataStoreProvider$Companion, PushDeliveryDataStoreProvider$Companion.class, "migratePushDeliveryEventsToJson", "migratePushDeliveryEventsToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;", 4);
    }

    @Override // Ka.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((PushDeliveryDataStoreProvider$Companion) this.receiver).migratePushDeliveryEventsToJson((p301x0.c) obj, (p327z0.f) obj2);
    }
}
