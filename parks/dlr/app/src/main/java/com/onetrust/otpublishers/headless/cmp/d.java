package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Instrumented
public final class d {
    @NotNull
    public static String a(@NotNull Context context, @NotNull SharedPreferences sharedPreferences, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull OTSdkParams oTSdkParams, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(oTSdkParams, "sdkParams");
        try {
            Integer numValueOf = Integer.valueOf(com.onetrust.otpublishers.headless.cmp.consent.b.b(new com.onetrust.otpublishers.headless.Internal.Network.h(context).q(oTSdkParams, sharedPreferences)));
            String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "");
            String string2 = sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
            String strB = b(sharedPreferences.getString("OT_GENERAL_VENDORS", ""));
            JSONObject jSONObject = new JSONObject();
            if (string != null && string.length() != 0) {
                jSONObject.put("groupConsents", new JSONObject(string));
            }
            if (string2 != null && string2.length() != 0) {
                jSONObject.put("sdkConsents", new JSONObject(string2));
            }
            c(str4, jSONObject);
            jSONObject.put("shouldShowBanner", 0);
            jSONObject.put("dsId", str);
            jSONObject.put("appId", str3);
            jSONObject.put("cdn", str2);
            jSONObject.put("isAnonymous", numValueOf);
            jSONObject.put("lastConsentDate", j);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                jSONObject.put("generalVendorConsents", strB);
            }
            OTLogger.c("OTCMP", "migrateData: " + jSONObject);
            String string3 = JSONObjectInstrumentation.toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return b.a(string3);
        } catch (Exception e) {
            OTLogger.g("OTCMP", "Migrating data to CMP API flow failed: " + e);
            if (h.p(context) < 5) {
                h.h(3, context);
            }
            return "";
        }
    }

    public static String b(String str) throws JSONException {
        if (str == null || str.length() == 0) {
            return "";
        }
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(OTVendorUtils.CONSENT_TYPE) : null;
            if (strOptString == null) {
                strOptString = "0";
            }
            Integer intOrNull = StringsKt.toIntOrNull(strOptString);
            jSONObject2.put(next, intOrNull != null ? intOrNull.intValue() : 0);
        }
        String string = JSONObjectInstrumentation.toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void c(String str, JSONObject jSONObject) throws JSONException, ParseException {
        long time;
        if (str == null || str.length() == 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("info");
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("lastLaunch") : null;
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("date") : null;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH);
        if (strOptString != null) {
            Date date = simpleDateFormat.parse(strOptString);
            Intrinsics.checkNotNull(date, "null cannot be cast to non-null type java.util.Date");
            time = date.getTime();
        } else {
            time = new Date().getTime();
        }
        jSONObject.put("lastLaunchDate", time);
    }
}
