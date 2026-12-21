package com.onetrust.otpublishers.headless.cmp.ui.extensions;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class h {
    public static boolean a(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.getBoolean(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final String b(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String a(JSONObject jSONObject, String str, String str2) {
        String string;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "defaultValue");
        if (jSONObject != null) {
            try {
                string = jSONObject.getString(str);
            } catch (Exception unused) {
                string = str2;
            }
        } else {
            string = null;
        }
        return string == null ? str2 : string;
    }
}
