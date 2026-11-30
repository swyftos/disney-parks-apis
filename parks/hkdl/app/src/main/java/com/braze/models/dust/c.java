package com.braze.models.dust;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.braze.models.dust.c;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public static final /* synthetic */ c a = new c();

    public static final String b(JSONObject jSONObject) {
        return "Failed to parse json. Returning unknown.\n" + jSONObject;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final e a(final JSONObject jSONObject) throws JSONException, NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        String string = jSONObject.getString("type");
        d dVar = d.UNKNOWN;
        if (Intrinsics.areEqual(string, "ccr")) {
            return new a();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: jf.a
            public final Object invoke() {
                return c.b(jSONObject);
            }
        }, 7, (Object) null);
        return new b();
    }
}
