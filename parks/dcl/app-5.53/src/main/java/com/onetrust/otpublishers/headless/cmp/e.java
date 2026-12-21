package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class e {
    public static String a(Context context, SharedPreferences sharedPreferences, String str, String str2, String str3, String str4, OTSdkParams oTSdkParams, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(oTSdkParams, "sdkParams");
        try {
            Integer numValueOf = Integer.valueOf(com.onetrust.otpublishers.headless.cmp.consent.b.a(new com.onetrust.otpublishers.headless.Internal.Network.a(context).a(oTSdkParams, sharedPreferences)));
            String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "");
            String string2 = sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
            String strA = a(sharedPreferences.getString("OT_GENERAL_VENDORS", ""));
            JSONObject jSONObject = new JSONObject();
            if (string != null && string.length() != 0) {
                jSONObject.put("groupConsents", new JSONObject(string));
            }
            if (string2 != null && string2.length() != 0) {
                jSONObject.put("sdkConsents", new JSONObject(string2));
            }
            a(str4, jSONObject);
            jSONObject.put("shouldShowBanner", 0);
            jSONObject.put("dsId", str);
            jSONObject.put(AnalyticsAttribute.APP_ID_ATTRIBUTE, str3);
            jSONObject.put("cdn", str2);
            jSONObject.put("isAnonymous", numValueOf);
            jSONObject.put("lastConsentDate", j);
            if (!com.onetrust.otpublishers.headless.Internal.d.a(strA)) {
                jSONObject.put("generalVendorConsents", strA);
            }
            OTLogger.a("OTCMP", "migrateData: " + jSONObject);
            String string3 = JSONObjectInstrumentation.toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            String strA2 = c.a(string3);
            return strA2 == null ? "" : strA2;
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Migrating data to CMP API flow failed: " + e);
            if (h.c(context) < 5) {
                h.a(3, context);
            }
            return "";
        }
    }

    public static String a(String str) throws JSONException {
        if (str != null && str.length() != 0) {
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
        return "";
    }

    public static void a(String str, JSONObject jSONObject) throws JSONException, ParseException {
        long time;
        if (str == null || str.length() == 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("info");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("lastLaunch") : null;
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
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
