package com.onetrust.otpublishers.headless.UI.extensions;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class i {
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

    public static boolean b(String str, JSONObject jSONObject) {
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

    public static final String c(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
