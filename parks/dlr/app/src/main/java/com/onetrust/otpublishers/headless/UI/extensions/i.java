package com.onetrust.otpublishers.headless.UI.extensions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class i {
    @NotNull
    public static final String a(@Nullable JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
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

    @Nullable
    public static final String c(@NotNull String str, @NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
