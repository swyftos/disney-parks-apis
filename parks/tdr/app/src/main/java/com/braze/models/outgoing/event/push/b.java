package com.braze.models.outgoing.event.push;

import com.braze.models.k;
import kotlin.jvm.internal.t;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b {
    public static String a(k kVar) throws JSONException {
        t.f(kVar, "event");
        String string = ((com.braze.models.outgoing.event.b) kVar).f14801b.getString("cid");
        t.e(string, "getString(...)");
        return string;
    }
}
