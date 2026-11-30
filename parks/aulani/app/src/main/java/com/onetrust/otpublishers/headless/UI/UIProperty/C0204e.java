package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0204e {
    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    public static C a(JSONObject jSONObject, int i, String str) throws JSONException {
        C c = new C();
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            String strOptString = jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString2 = jSONObject2.optString("textColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                strOptString = "";
            }
            c.c = strOptString;
            c.a = a(jSONObject2);
        }
        return c;
    }

    public static C0202c b(JSONObject jSONObject, int i) {
        int i2;
        C0202c c0202c = new C0202c();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                c0202c.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            String str = "";
            if (jSONObject.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                String strOptString = jSONObject.optString(MessagingConstants.ContentCard.UIKeys.TEXT, "");
                c0202c.g = strOptString;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    c0202c.h = "true";
                }
            }
            if (jSONObject.has("position")) {
                c0202c.n = jSONObject.getInt("position");
            }
            if (jSONObject.has("positionBeforePurpose")) {
                c0202c.n = jSONObject.getInt("positionBeforePurpose");
            }
            if (jSONObject.has("positionAfterPurpose") && (i2 = jSONObject.getInt("positionAfterPurpose")) != 0) {
                c0202c.n = i2 + 10;
            }
            String strOptString2 = jSONObject.optString("color");
            String strOptString3 = jSONObject.optString("colorDark");
            if (i != 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    strOptString2 = "";
                }
                strOptString3 = strOptString2;
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                strOptString3 = "";
            }
            c0202c.b = strOptString3;
            String strOptString4 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString5 = jSONObject.optString("textColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                    str = strOptString5;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                str = strOptString4;
            }
            c0202c.c = str;
            c0202c.a = a(jSONObject);
            return c0202c;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return c0202c;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    public static C c(JSONObject jSONObject, int i) {
        C c = new C();
        if (jSONObject.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
            String strOptString = jSONObject.optString(MessagingConstants.ContentCard.UIKeys.TEXT);
            c.e = strOptString;
            String str = com.onetrust.otpublishers.headless.Internal.d.d(strOptString) ? "false" : "true";
            c.d = str;
            c.f = str.equalsIgnoreCase("true") ? 0 : 8;
        }
        if (jSONObject.has("textAlign")) {
            c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject.getString("textAlign"));
        }
        String strOptString2 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString3 = jSONObject.optString("textColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                strOptString2 = "";
            } else {
                strOptString2 = strOptString3;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
            strOptString2 = "";
        }
        c.c = strOptString2;
        c.a = a(jSONObject);
        return c;
    }

    public static i a(JSONObject jSONObject) {
        i iVar = new i();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            iVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    public static C a(JSONObject jSONObject, int i, boolean z, Context context) throws JSONException {
        C c = new C();
        if (jSONObject.has(MessagingConstants.ContentCard.UIKeys.TEXT) && z) {
            if (context == null) {
                c.e = jSONObject.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
            } else {
                c.e = com.onetrust.otpublishers.headless.UI.extensions.k.b(context, jSONObject.getString(MessagingConstants.ContentCard.UIKeys.TEXT));
            }
        }
        if (jSONObject.has("textAlign")) {
            c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject.getString("textAlign"));
        }
        if (jSONObject.has("show")) {
            String string = jSONObject.getString("show");
            c.d = string;
            c.f = string.equalsIgnoreCase("true") ? 0 : 8;
        }
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString2 = jSONObject.optString("textColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = "";
        }
        c.c = strOptString;
        c.a = a(jSONObject);
        return c;
    }

    public static C0202c a(JSONObject jSONObject, int i) {
        int i2;
        C0202c c0202c = new C0202c();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                c0202c.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            if (jSONObject.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                c0202c.g = jSONObject.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
            }
            if (jSONObject.has("show")) {
                c0202c.h = jSONObject.getString("show");
            }
            if (jSONObject.has("position")) {
                c0202c.n = jSONObject.getInt("position");
            }
            if (jSONObject.has("positionBeforePurpose")) {
                c0202c.n = jSONObject.getInt("positionBeforePurpose");
            }
            if (jSONObject.has("positionAfterPurpose") && (i2 = jSONObject.getInt("positionAfterPurpose")) != 0) {
                c0202c.n = i2 + 10;
            }
            String strOptString = jSONObject.optString("color");
            String strOptString2 = jSONObject.optString("colorDark");
            String str = "";
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    strOptString2 = "";
                }
            } else {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    strOptString = "";
                }
                strOptString2 = strOptString;
            }
            c0202c.b = strOptString2;
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString4 = jSONObject.optString("textColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                str = strOptString3;
            }
            c0202c.c = str;
            c0202c.a = a(jSONObject);
            return c0202c;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return c0202c;
        }
    }
}
