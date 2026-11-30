package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.id.android.tracker.OneIDTrackerEvent;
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

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d {
    public static String a(Context context, SharedPreferences sharedPreferences, String str, String str2, String str3, String str4, OTSdkParams oTSdkParams, long j) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(oTSdkParams, "sdkParams");
        try {
            Integer numValueOf = Integer.valueOf(com.onetrust.otpublishers.headless.cmp.consent.b.a(new com.onetrust.otpublishers.headless.Internal.Network.c(context).a(oTSdkParams, sharedPreferences)));
            String string2 = sharedPreferences.getString("OTT_CONSENT_STATUS", "");
            String string3 = sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
            String strA = a(sharedPreferences.getString("OT_GENERAL_VENDORS", ""));
            JSONObject jSONObject = new JSONObject();
            if (string2 != null && string2.length() != 0) {
                jSONObject.put("groupConsents", new JSONObject(string2));
            }
            if (string3 != null && string3.length() != 0) {
                jSONObject.put("sdkConsents", new JSONObject(string3));
            }
            a(str4, jSONObject);
            jSONObject.put("shouldShowBanner", 0);
            jSONObject.put("dsId", str);
            jSONObject.put("appId", str3);
            jSONObject.put("cdn", str2);
            jSONObject.put("isAnonymous", numValueOf);
            jSONObject.put("lastConsentDate", j);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                jSONObject.put("generalVendorConsents", strA);
            }
            OTLogger.a("OTCMP", "migrateData: " + jSONObject);
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return b.a(string);
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Migrating data to CMP API flow failed: " + e);
            if (g.c(context) < 5) {
                g.a(3, context);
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
                    strOptString = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
                }
                Integer intOrNull = StringsKt.toIntOrNull(strOptString);
                jSONObject2.put(next, intOrNull != null ? intOrNull.intValue() : 0);
            }
            String string = !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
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
        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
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
