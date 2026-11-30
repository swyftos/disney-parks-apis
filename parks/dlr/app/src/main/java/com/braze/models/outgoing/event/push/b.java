package com.braze.models.outgoing.event.push;

import com.braze.models.k;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class b {
    public static String a(k kVar) throws JSONException {
        Intrinsics.checkNotNullParameter(kVar, "event");
        String string = ((com.braze.models.outgoing.event.b) kVar).b.getString("cid");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
