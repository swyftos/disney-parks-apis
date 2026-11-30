package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.y;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
    public t l;
    public s m;
    public OTPublishersHeadlessSDK n;
    public Context o;
    public JSONObject a = new JSONObject();
    public boolean i = false;

    public static void a(l lVar, String str, JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(lVar.a.c)) {
            C c = lVar.a;
            String strOptString = jSONObject.optString("PcLinksTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                strOptString = c.c;
            }
            c.c = strOptString;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(lVar.a.e)) {
            lVar.a.e = str;
        }
    }

    public static boolean b(JSONObject jSONObject) throws JSONException {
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

    public final void c(HashMap map) throws JSONException {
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

    public final Bundle b(HashMap map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.c && this.a.getBoolean("IsIabPurpose")) {
                map.put(this.d, this.b);
            }
            c(map);
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error in parsing vendorlist link on setCategoriesForVendorList: "), 6, "PC Detail");
            return bundle;
        }
    }

    public final Bundle a(HashMap map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.a.getBoolean("IsIabPurpose") && !com.onetrust.otpublishers.headless.Internal.a.a(this.a.getJSONArray("GeneralVendorsIds"))) {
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
            C0159i.a(e, new StringBuilder("General vendor: error while setting filtered groups "), 6, "PC Detail");
            return bundle;
        }
    }

    public static void a(JSONObject jSONObject, TextView textView, TextView textView2, String str, y yVar, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar) {
        if (!jSONObject.getBoolean("IsIabPurpose") && gVar.c.b() && a(jSONObject)) {
            if ("top".equalsIgnoreCase(str)) {
                textView2.setVisibility(0);
                textView2.setText(yVar.b);
            } else {
                textView.setVisibility(0);
                textView.setText(yVar.b);
            }
        }
    }

    public static boolean a(JSONObject jSONObject) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("generalVendorsIds", "cmpKeyName");
        String str = com.onetrust.otpublishers.headless.cmp.g.a ? "generalVendorsIds" : "GeneralVendorsIds";
        Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("children", "cmpKeyName");
        String str2 = com.onetrust.otpublishers.headless.cmp.g.a ? "children" : "SubGroups";
        Intrinsics.checkNotNullParameter("IsIabPurpose", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("isIabPurpose", "cmpKeyName");
        String str3 = com.onetrust.otpublishers.headless.cmp.g.a ? "isIabPurpose" : "IsIabPurpose";
        boolean zA = com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray(str));
        if (!jSONObject.has(str2) && !zA) {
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
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray(str))) {
                    z = true;
                }
            }
        }
        return !zA || z;
    }

    public static void a(C c, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter("GroupNameMobile", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupNameMobile", "cmpKeyName");
        String strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupNameMobile" : "GroupNameMobile");
        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
            strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupName" : "GroupName");
        }
        c.e = strOptString;
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
            c.c = jSONObject2.optString("PcTextColor");
        }
    }
}
