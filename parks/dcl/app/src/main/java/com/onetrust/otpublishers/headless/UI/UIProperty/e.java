package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    public c a(JSONObject jSONObject, int i) {
        c cVar = new c();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                cVar.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            if (jSONObject.has("text")) {
                cVar.g = jSONObject.getString("text");
            }
            if (jSONObject.has("show")) {
                cVar.h = jSONObject.getString("show");
            }
            String strOptString = jSONObject.optString("color");
            String strOptString2 = jSONObject.optString("colorDark");
            String str = "";
            if (i == 11) {
                strOptString = com.onetrust.otpublishers.headless.Internal.b.c(strOptString2) ? "" : strOptString2;
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
            }
            cVar.b = strOptString;
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString4 = jSONObject.optString("textColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                str = strOptString3;
            }
            cVar.c = str;
            cVar.a = a(jSONObject);
            return cVar;
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "Error in parsing button property :" + e.getMessage());
            return cVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    public b0 a(JSONObject jSONObject, int i, String str) {
        b0 b0Var = new b0();
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            String strOptString = jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString2 = jSONObject2.optString("textColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                strOptString = "";
            }
            b0Var.c = strOptString;
            b0Var.a = a(jSONObject2);
        }
        return b0Var;
    }

    public static i a(JSONObject jSONObject) {
        i iVar = new i();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            iVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    public b0 a(JSONObject jSONObject, int i, boolean z, Context context) {
        b0 b0Var = new b0();
        if (jSONObject.has("text") && z) {
            if (context == null) {
                b0Var.e = jSONObject.getString("text");
            } else {
                String string = jSONObject.getString("text");
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
                if (eVar.u() && !com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    string = string.replace("[VENDOR_NUMBER]", "<b>" + com.onetrust.otpublishers.headless.UI.Helper.f.a(eVar.q(), "activeIabVendorsCount") + "</b> ");
                }
                b0Var.e = string;
            }
        }
        if (jSONObject.has("textAlign")) {
            b0Var.b = com.onetrust.otpublishers.headless.UI.Helper.f.a(jSONObject.getString("textAlign"));
        }
        if (jSONObject.has("show")) {
            b0Var.d = jSONObject.getString("show");
        }
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString2 = jSONObject.optString("textColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
            strOptString = "";
        }
        b0Var.c = strOptString;
        b0Var.a = a(jSONObject);
        return b0Var;
    }

    public void a(JSONObject jSONObject, b0 b0Var, String str) {
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("text")) {
                b0Var.e = jSONObject2.getString("text");
            }
            if (jSONObject2.has("show")) {
                b0Var.d = jSONObject2.getString("show");
            }
        }
    }
}
