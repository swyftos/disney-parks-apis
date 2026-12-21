package com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Helper.f;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.cmp.ui.helper.l;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class d {
    public w a;
    public JSONObject b;

    public static ArrayList a(JSONArray jSONArray) {
        JSONArray jSONArrayB = b(jSONArray);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                JSONObject jSONObject = jSONArrayB.getJSONObject(i);
                if (jSONObject.has("CustomGroupId")) {
                    arrayList.add(jSONObject.getString("CustomGroupId"));
                }
            } catch (JSONException e) {
                f.a(e, new StringBuilder("Error on parsing Categories list to get category string list. Error msg = "), 6, "OTSDKListFilter");
            }
        }
        return arrayList;
    }

    public static JSONArray b(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                a(jSONArray, jSONArray2, i, new JSONObject());
            } catch (JSONException e) {
                f.a(e, new StringBuilder("Error on parsing Categories list. Error msg = "), 6, "OTSDKListFilter");
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, int i, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        if (h.a || !jSONObject2.has("showSDKListLink") || jSONObject2.getBoolean("showSDKListLink")) {
            l lVar = new l();
            if (jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE).equals("COOKIE") && jSONObject2.getJSONArray("firstPartyCookies").length() > 0 && (!jSONObject2.has("children") || jSONObject2.getJSONArray("children").length() <= 0)) {
                a(jSONArray2, jSONObject, lVar, jSONObject2);
            }
            boolean z = jSONObject2.has("children") && jSONObject2.getJSONArray("children").length() > 0;
            boolean z2 = jSONObject2.optString(AnalyticsAttribute.TYPE_ATTRIBUTE).equals("COOKIE") && z;
            if (jSONObject2.has("children")) {
                JSONArray jSONArray3 = jSONObject2.getJSONArray("children");
                for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i2).getString(AnalyticsAttribute.TYPE_ATTRIBUTE).equals("COOKIE") && jSONArray3.getJSONObject(i2).getJSONArray("firstPartyCookies").length() > 0) {
                        if (z) {
                            a(jSONArray2, jSONObject3, lVar, jSONArray3.getJSONObject(i2));
                        } else {
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    a(jSONArray2, new JSONObject(), lVar, jSONObject2);
                }
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject, l lVar, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter("GroupNameMobile", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupNameMobile", "cmpKeyName");
        String strOptString = jSONObject2.optString(h.a ? "groupNameMobile" : "GroupNameMobile");
        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
            Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
            strOptString = jSONObject2.optString(h.a ? "groupName" : "GroupName");
        }
        jSONObject.put("GroupName", strOptString);
        jSONObject.put("CustomGroupId", jSONObject2.getString("groupId"));
        jSONArray.put(jSONObject);
    }
}
