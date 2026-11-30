package com.braze.storage;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class u0 {
    public static String a(com.braze.models.k kVar) throws JSONException {
        Intrinsics.checkNotNullParameter(kVar, "event");
        int i = com.braze.models.outgoing.event.push.c.j;
        String strA = com.braze.models.outgoing.event.push.b.a(kVar);
        return ((com.braze.models.outgoing.event.b) kVar).c() + strA;
    }
}
