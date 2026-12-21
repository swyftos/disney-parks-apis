package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class e {
    public static C0150c a(int i, JSONObject jSONObject) {
        int i2;
        C0150c c0150c = new C0150c();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                c0150c.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            String str = "";
            if (jSONObject.has("text")) {
                String strOptString = jSONObject.optString("text", "");
                c0150c.g = strOptString;
                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                    c0150c.h = "true";
                }
            }
            if (jSONObject.has("position")) {
                c0150c.n = jSONObject.getInt("position");
            }
            if (jSONObject.has("positionBeforePurpose")) {
                c0150c.n = jSONObject.getInt("positionBeforePurpose");
            }
            if (jSONObject.has("positionAfterPurpose") && (i2 = jSONObject.getInt("positionAfterPurpose")) != 0) {
                c0150c.n = i2 + 10;
            }
            String strOptString2 = jSONObject.optString("color");
            String strOptString3 = jSONObject.optString("colorDark");
            if (i != 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                    strOptString2 = "";
                }
                strOptString3 = strOptString2;
            } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                strOptString3 = "";
            }
            c0150c.b = strOptString3;
            String strOptString4 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString5 = jSONObject.optString("textColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString5)) {
                    str = strOptString5;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString4)) {
                str = strOptString4;
            }
            c0150c.c = str;
            i iVar = new i();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                iVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            }
            c0150c.a = iVar;
            return c0150c;
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return c0150c;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    public static C b(int i, JSONObject jSONObject) {
        C c = new C();
        if (jSONObject.has("text")) {
            String strOptString = jSONObject.optString("text");
            c.e = strOptString;
            String str = com.onetrust.otpublishers.headless.Internal.d.a(strOptString) ? "false" : "true";
            c.d = str;
            c.f = str.equalsIgnoreCase("true") ? 0 : 8;
        }
        if (jSONObject.has("textAlign")) {
            c.b = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(jSONObject.getString("textAlign"));
        }
        String strOptString2 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString3 = jSONObject.optString("textColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                strOptString2 = "";
            } else {
                strOptString2 = strOptString3;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
            strOptString2 = "";
        }
        c.c = strOptString2;
        i iVar = new i();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            iVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        c.a = iVar;
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    public static C c(int i, JSONObject jSONObject) throws JSONException {
        C c = new C();
        if (jSONObject.has("text")) {
            c.e = jSONObject.getString("text");
        }
        if (jSONObject.has("textAlign")) {
            c.b = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(jSONObject.getString("textAlign"));
        }
        if (jSONObject.has("show")) {
            String string = jSONObject.getString("show");
            c.d = string;
            c.f = string.equalsIgnoreCase("true") ? 0 : 8;
        }
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString2 = jSONObject.optString("textColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
            strOptString = "";
        }
        c.c = strOptString;
        i iVar = new i();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            iVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        c.a = iVar;
        return c;
    }
}
