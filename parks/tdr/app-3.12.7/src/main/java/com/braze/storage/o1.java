package com.braze.storage;

import org.json.JSONException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class o1 {
    public static String a(com.braze.models.k event) throws JSONException {
        C4448t.f(event, "event");
        int i10 = com.braze.models.outgoing.event.push.c.f24286j;
        String strA = com.braze.models.outgoing.event.push.b.a(event);
        return ((com.braze.models.outgoing.event.b) event).d() + strA;
    }
}
