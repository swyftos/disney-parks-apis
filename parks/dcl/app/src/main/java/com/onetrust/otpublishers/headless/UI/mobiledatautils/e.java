package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    public v a;
    public JSONObject b;

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, int i, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        if (!jSONObject2.has("ShowSDKListLink") || jSONObject2.getBoolean("ShowSDKListLink")) {
            if ((jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) || !jSONObject2.optBoolean("ShowSubgroup", false)) {
                String strOptString = jSONObject2.optString("GroupNameMobile");
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                    strOptString = jSONObject2.optString("GroupName");
                }
                jSONObject.put("GroupName", strOptString);
                jSONObject.put("CustomGroupId", jSONObject2.getString("CustomGroupId"));
                jSONArray2.put(jSONObject);
            }
            if (jSONObject2.has("SubGroups") && jSONObject2.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray3 = jSONObject2.getJSONArray("SubGroups");
                for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i2).getString("Type").equals("COOKIE") && jSONArray3.getJSONObject(i2).getJSONArray("FirstPartyCookies").length() > 0) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
                        String strOptString2 = jSONObject4.optString("GroupNameMobile");
                        if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                            strOptString2 = jSONObject4.optString("GroupName");
                        }
                        jSONObject3.put("GroupName", strOptString2);
                        jSONObject3.put("CustomGroupId", jSONArray3.getJSONObject(i2).getString("CustomGroupId"));
                        jSONArray2.put(jSONObject3);
                    }
                }
            }
        }
    }

    public v a() {
        return this.a;
    }

    public JSONArray b(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                a(jSONArray, jSONArray2, i, new JSONObject());
            } catch (JSONException e) {
                OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e.getMessage());
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    public List<String> a(JSONArray jSONArray) {
        JSONArray jSONArrayB = b(jSONArray);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                JSONObject jSONObject = jSONArrayB.getJSONObject(i);
                if (jSONObject.has("CustomGroupId")) {
                    arrayList.add(jSONObject.getString("CustomGroupId"));
                }
            } catch (JSONException e) {
                OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list to get category string list. Error msg = " + e.getMessage());
            }
        }
        return arrayList;
    }

    public void a(Context context, int i, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        try {
            this.b = oTPublishersHeadlessSDK.getPreferenceCenterData();
            v vVarB = new x(context).b(i);
            this.a = vVarB;
            String str = vVarB.a;
            String strOptString = this.b.optString("PcBackgroundColor");
            String str2 = "#FFFFFF";
            if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                    str = i == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str = strOptString;
                }
            }
            vVarB.a = str;
            v vVar = this.a;
            String str3 = vVar.j;
            String strOptString2 = this.b.optString("PcButtonColor");
            if (com.onetrust.otpublishers.headless.Internal.b.c(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                    str3 = i == 11 ? "#80BE5A" : "#6CC04A";
                } else {
                    str3 = strOptString2;
                }
            }
            vVar.j = str3;
            b0 b0Var = this.a.l;
            String str4 = b0Var.c;
            String strOptString3 = this.b.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str4)) {
                str2 = str4;
            } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                str2 = strOptString3;
            } else if (i != 11) {
                str2 = "#696969";
            }
            b0Var.c = str2;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.a.m;
            cVar.g = this.b.optString("PCenterApplyFiltersText");
            if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.b())) {
                cVar.c = this.b.optString("PcButtonTextColor");
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.b)) {
                cVar.b = this.b.optString("PcButtonColor");
            }
            b0 b0Var2 = this.a.k;
            if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.e)) {
                b0Var2.e = this.b.optString("PCenterCancelFiltersText");
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.c)) {
                b0Var2.c = this.b.optString("PcTextColor");
            }
            b0 b0Var3 = this.a.l;
            if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var3.c)) {
                b0Var3.c = this.b.optString("PcTextColor");
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OTSDKListFilter", "failed to initialize SDK list filter data, e: " + e);
        }
    }
}
