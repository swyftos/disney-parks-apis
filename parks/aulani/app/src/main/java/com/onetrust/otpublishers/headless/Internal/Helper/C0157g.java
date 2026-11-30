package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final /* synthetic */ class C0157g {
    public static void a(JSONObject jSONObject, SharedPreferences.Editor editor, String str) {
        editor.putString(str, !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
    }
}
