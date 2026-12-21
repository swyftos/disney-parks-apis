package com.onetrust.otpublishers.headless.Internal.Helper;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class p {
    public static String a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (!next.startsWith("ISF2V2") && !next.startsWith("ISP2V2") && !next.startsWith("IAB2V2_") && !next.startsWith("IFE2V2")) {
                jSONObject2.put(next, obj);
            }
        }
        return JSONObjectInstrumentation.toString(jSONObject2);
    }
}
