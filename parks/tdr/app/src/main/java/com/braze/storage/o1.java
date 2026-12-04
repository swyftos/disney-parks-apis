package com.braze.storage;

import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class o1 {
    public static String a(com.braze.models.k kVar) throws JSONException {
        kotlin.jvm.internal.t.f(kVar, "event");
        int i5 = com.braze.models.outgoing.event.push.c.f14808j;
        String strA = com.braze.models.outgoing.event.push.b.a(kVar);
        return ((com.braze.models.outgoing.event.b) kVar).d() + strA;
    }
}
