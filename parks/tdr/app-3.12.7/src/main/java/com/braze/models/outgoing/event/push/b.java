package com.braze.models.outgoing.event.push;

import com.braze.models.k;
import org.json.JSONException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b {
    public static String a(k event) throws JSONException {
        C4448t.f(event, "event");
        String string = ((com.braze.models.outgoing.event.b) event).f24279b.getString("cid");
        C4448t.e(string, "getString(...)");
        return string;
    }
}
