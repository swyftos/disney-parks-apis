package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.s0;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class f {
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public String h;
    public String j;
    public String k;
    public y l;
    public x m;
    public OTPublishersHeadlessSDK n;
    public Context o;
    public JSONObject a = new JSONObject();
    public boolean i = false;

    public static void b(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter("GroupNameMobile", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupNameMobile", "cmpKeyName");
        String strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupNameMobile" : "GroupNameMobile");
        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
            strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupName" : "GroupName");
        }
        cVar.e = strOptString;
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
            cVar.c = jSONObject2.optString("PcTextColor");
        }
    }

    public static void c(q qVar, String str, JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(qVar.a.c)) {
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = qVar.a;
            String strOptString = jSONObject.optString("PcLinksTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                strOptString = cVar.c;
            }
            cVar.c = strOptString;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(qVar.a.e)) {
            qVar.a.e = str;
        }
    }

    public static void d(JSONObject jSONObject, TextView textView, TextView textView2, String str, s0 s0Var, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar) {
        if (!jSONObject.getBoolean("IsIabPurpose") && gVar.c.h() && e(jSONObject)) {
            if (ComposeSessionReplayConstants.CSS.TOP.equalsIgnoreCase(str)) {
                textView2.setVisibility(0);
                textView2.setText(s0Var.b);
            } else {
                textView.setVisibility(0);
                textView.setText(s0Var.b);
            }
        }
    }

    public static boolean e(JSONObject jSONObject) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("generalVendorsIds", "cmpKeyName");
        String str = com.onetrust.otpublishers.headless.cmp.h.a ? "generalVendorsIds" : "GeneralVendorsIds";
        Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("children", "cmpKeyName");
        String str2 = com.onetrust.otpublishers.headless.cmp.h.a ? "children" : "SubGroups";
        Intrinsics.checkNotNullParameter("IsIabPurpose", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("isIabPurpose", "cmpKeyName");
        String str3 = com.onetrust.otpublishers.headless.cmp.h.a ? "isIabPurpose" : "IsIabPurpose";
        boolean zC = com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray(str));
        if (!jSONObject.has(str2) && !zC) {
            return true;
        }
        if (!jSONObject.has(str2) || jSONObject.getBoolean(str3)) {
            z = false;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray(str2);
            z = false;
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.getBoolean(str3)) {
                    return false;
                }
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONObject2.optJSONArray(str))) {
                    z = true;
                }
            }
        }
        return !zC || z;
    }

    public static boolean g(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("ShowSDKListLink") && !jSONObject.getBoolean("ShowSDKListLink")) {
            return false;
        }
        if (!jSONObject.getBoolean("IsIabPurpose") && jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            return true;
        }
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (!jSONArray.getJSONObject(i).getBoolean("IsIabPurpose")) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Bundle a(HashMap map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.a.getBoolean("IsIabPurpose") && !com.onetrust.otpublishers.headless.Internal.a.c(this.a.getJSONArray("GeneralVendorsIds"))) {
                map.put(this.d, this.b);
            }
            if (this.a.has("SubGroups")) {
                JSONArray jSONArray = this.a.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (!jSONObject.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("General vendor: error while setting filtered groups "), 6, "PC Detail");
            return bundle;
        }
    }

    public final Bundle f(HashMap map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.c && this.a.getBoolean("IsIabPurpose")) {
                map.put(this.d, this.b);
            }
            h(map);
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error in parsing vendorlist link on setCategoriesForVendorList: "), 6, "PC Detail");
            return bundle;
        }
    }

    public final void h(HashMap map) throws JSONException {
        if (this.a.has("SubGroups")) {
            JSONArray jSONArray = this.a.getJSONArray("SubGroups");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.getBoolean("IsIabPurpose")) {
                    map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                }
            }
        }
    }
}
