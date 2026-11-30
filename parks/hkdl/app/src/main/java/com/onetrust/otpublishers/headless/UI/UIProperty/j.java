package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class j {
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    public static c a(JSONObject jSONObject, int i, String str) throws JSONException {
        c cVar = new c();
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            String strOptString = jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString2 = jSONObject2.optString("textColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                strOptString = "";
            }
            cVar.c = strOptString;
            cVar.a = d(jSONObject2);
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    public static c b(JSONObject jSONObject, int i, boolean z, Context context) throws JSONException {
        c cVar = new c();
        if (jSONObject.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT) && z) {
            if (context == null) {
                cVar.e = jSONObject.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            } else {
                cVar.e = com.onetrust.otpublishers.headless.UI.extensions.l.b(context, jSONObject.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
            }
        }
        if (jSONObject.has("textAlign")) {
            cVar.b = com.onetrust.otpublishers.headless.UI.Helper.m.g(jSONObject.getString("textAlign"));
        }
        if (jSONObject.has("show")) {
            String string = jSONObject.getString("show");
            cVar.d = string;
            cVar.f = string.equalsIgnoreCase("true") ? 0 : 8;
        }
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString2 = jSONObject.optString("textColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = "";
        }
        cVar.c = strOptString;
        cVar.a = d(jSONObject);
        return cVar;
    }

    public static h c(JSONObject jSONObject, int i) {
        int i2;
        h hVar = new h();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                hVar.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            if (jSONObject.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                hVar.g = jSONObject.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }
            if (jSONObject.has("show")) {
                hVar.h = jSONObject.getString("show");
            }
            if (jSONObject.has("position")) {
                hVar.n = jSONObject.getInt("position");
            }
            if (jSONObject.has("positionBeforePurpose")) {
                hVar.n = jSONObject.getInt("positionBeforePurpose");
            }
            if (jSONObject.has("positionAfterPurpose") && (i2 = jSONObject.getInt("positionAfterPurpose")) != 0) {
                hVar.n = i2 + 10;
            }
            String strOptString = jSONObject.optString("color");
            String strOptString2 = jSONObject.optString("colorDark");
            String str = "";
            if (i != 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    strOptString = "";
                }
                strOptString2 = strOptString;
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString2 = "";
            }
            hVar.b = strOptString2;
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString4 = jSONObject.optString("textColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                str = strOptString3;
            }
            hVar.c = str;
            hVar.a = d(jSONObject);
            return hVar;
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return hVar;
        }
    }

    public static n d(JSONObject jSONObject) {
        n nVar = new n();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            nVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return nVar;
    }

    public static h e(JSONObject jSONObject, int i) {
        int i2;
        h hVar = new h();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                hVar.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            String str = "";
            if (jSONObject.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                String strOptString = jSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
                hVar.g = strOptString;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    hVar.h = "true";
                }
            }
            if (jSONObject.has("position")) {
                hVar.n = jSONObject.getInt("position");
            }
            if (jSONObject.has("positionBeforePurpose")) {
                hVar.n = jSONObject.getInt("positionBeforePurpose");
            }
            if (jSONObject.has("positionAfterPurpose") && (i2 = jSONObject.getInt("positionAfterPurpose")) != 0) {
                hVar.n = i2 + 10;
            }
            String strOptString2 = jSONObject.optString("color");
            String strOptString3 = jSONObject.optString("colorDark");
            if (i != 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    strOptString2 = "";
                }
                strOptString3 = strOptString2;
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                strOptString3 = "";
            }
            hVar.b = strOptString3;
            String strOptString4 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString5 = jSONObject.optString("textColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                    str = strOptString5;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                str = strOptString4;
            }
            hVar.c = str;
            hVar.a = d(jSONObject);
            return hVar;
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return hVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    public static c f(JSONObject jSONObject, int i) {
        c cVar = new c();
        if (jSONObject.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
            String strOptString = jSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            cVar.e = strOptString;
            String str = com.onetrust.otpublishers.headless.Internal.d.v(strOptString) ? "false" : "true";
            cVar.d = str;
            cVar.f = str.equalsIgnoreCase("true") ? 0 : 8;
        }
        if (jSONObject.has("textAlign")) {
            cVar.b = com.onetrust.otpublishers.headless.UI.Helper.m.g(jSONObject.getString("textAlign"));
        }
        String strOptString2 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString3 = jSONObject.optString("textColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                strOptString2 = "";
            } else {
                strOptString2 = strOptString3;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
            strOptString2 = "";
        }
        cVar.c = strOptString2;
        cVar.a = d(jSONObject);
        return cVar;
    }
}
