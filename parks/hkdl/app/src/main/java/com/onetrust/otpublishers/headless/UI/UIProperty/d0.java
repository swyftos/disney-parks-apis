package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class d0 {
    public final e a;
    public final t b;
    public final d c;
    public final k d;
    public final f e;
    public final g f;
    public final Context g;

    public d0(Context context) {
        this.g = context;
        this.a = new e(context);
        this.b = new t(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new k();
        this.c = new d();
        this.e = new f(context);
        this.f = new g(context);
    }

    public final a a(int i, JSONObject jSONObject, JSONObject jSONObject2) {
        a aVarL = this.a.l();
        a aVarA = new com.onetrust.otpublishers.headless.cmp.c(i, this.g).a(jSONObject, jSONObject2, true);
        this.d.getClass();
        return k.a(aVarL, aVarA);
    }

    public final u b() throws JSONException {
        u uVar;
        JSONObject jSONObjectOptJSONObject;
        g gVar = this.f;
        Context context = gVar.a;
        JSONObject jSONObject = new JSONObject();
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            jSONObject = new JSONObject(string);
        }
        JSONObject jSONObjectOptJSONObject2 = null;
        JSONObject jSONObject2 = jSONObject.has(OTUXParamsKeys.OT_UI_CONFIG) ? jSONObject.getJSONObject(OTUXParamsKeys.OT_UI_CONFIG) : null;
        JSONObject jSONObject3 = (jSONObject2 == null || !jSONObject2.has(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME)) ? null : jSONObject2.getJSONObject(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME);
        if (jSONObject3 != null) {
            uVar = new u();
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                uVar.d = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME);
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    Context context2 = gVar.a;
                    new JSONObject();
                    String string2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        new JSONObject(string2);
                    }
                    c cVar = new c();
                    cVar.a = e.c(jSONObject5);
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        cVar.b = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        cVar.c = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    uVar.e = cVar;
                }
                if (jSONObject4.has("description")) {
                    JSONObject jSONObject6 = jSONObject4.getJSONObject("description");
                    Context context3 = gVar.a;
                    new JSONObject();
                    String string3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        new JSONObject(string3);
                    }
                    c cVar2 = new c();
                    cVar2.a = e.c(jSONObject6);
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        cVar2.b = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        cVar2.c = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    uVar.f = cVar2;
                }
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject7 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON);
                    Context context4 = gVar.a;
                    new JSONObject();
                    String string4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                        new JSONObject(string4);
                    }
                    uVar.g = e.a(jSONObject8);
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON)) {
                    JSONObject jSONObject9 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON);
                    Context context5 = gVar.a;
                    new JSONObject();
                    String string5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                        new JSONObject(string5);
                    }
                    uVar.h = e.a(jSONObject9);
                }
            }
        } else {
            uVar = null;
        }
        Context context6 = this.e.a;
        t tVar = new t(context6);
        JSONObject jSONObjectW = new com.onetrust.otpublishers.headless.cmp.a(context6).w();
        if (jSONObjectW != null && jSONObjectW.has("ageGate")) {
            JSONObject jSONObject10 = jSONObjectW.getJSONObject("ageGate");
            jSONObject10.put("show", true);
            jSONObjectOptJSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONObject10.optString(OTUXParamsKeys.OT_UX_LOGO_URL))) {
                jSONObject10.put("showLogo", true);
            }
            jSONObjectOptJSONObject2.put("prePrompt", jSONObject10);
        } else if (tVar.b.has("prompts")) {
            JSONObject jSONObject11 = tVar.b.getJSONObject("prompts");
            if (jSONObject11.has("ageGate")) {
                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("ageGate");
            }
        }
        u uVar2 = new u();
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("prePrompt") && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("prePrompt")) != null) {
            if (jSONObjectOptJSONObject.has("show")) {
                uVar2.a = jSONObjectOptJSONObject.optString("show");
            }
            if (jSONObjectOptJSONObject.has("showLogo")) {
                uVar2.b = jSONObjectOptJSONObject.optBoolean("showLogo");
            }
            if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LOGO_URL)) {
                uVar2.c = jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_LOGO_URL);
            }
            if (jSONObjectOptJSONObject.has("titleText")) {
                c cVar3 = new c();
                if (jSONObjectOptJSONObject.has("titleText")) {
                    cVar3.e = jSONObjectOptJSONObject.getString("titleText");
                }
                uVar2.e = cVar3;
            }
            if (jSONObjectOptJSONObject.has("descriptionText")) {
                c cVar4 = new c();
                if (jSONObjectOptJSONObject.has("descriptionText")) {
                    cVar4.e = jSONObjectOptJSONObject.getString("descriptionText");
                }
                uVar2.f = cVar4;
            }
            if (jSONObjectOptJSONObject.has("primaryButtonText")) {
                uVar2.g = f.a("primaryButtonText", jSONObjectOptJSONObject);
            }
            if (jSONObjectOptJSONObject.has("secondaryButtonText")) {
                uVar2.h = f.a("secondaryButtonText", jSONObjectOptJSONObject);
            }
        }
        this.d.getClass();
        if (uVar == null) {
            return uVar2;
        }
        uVar.c = uVar2.c;
        uVar.b = uVar2.b;
        String str = uVar.d;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            uVar.d = str;
        }
        uVar.e = k.c(uVar.e, uVar2.e);
        uVar.f = k.c(uVar.f, uVar2.f);
        uVar.g = k.d(uVar.g, uVar2.g);
        uVar.h = k.d(uVar.h, uVar2.h);
        return uVar;
    }

    public final b0 c(int i) throws JSONException {
        b0 b0VarJ = this.a.j();
        t tVar = this.b;
        tVar.getClass();
        b0 b0Var = new b0();
        JSONObject jSONObjectH = tVar.h();
        JSONObject jSONObject = jSONObjectH.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST) ? jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST) : null;
        if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
            b0Var.a = l.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), i, jSONObject2.optString("backgroundColorDark"));
            b0Var.b = l.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), i, jSONObject2.optString("lineBreakColorDark"));
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject3 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject3.has("description")) {
                b0Var.l = t.c(jSONObject3.getJSONObject("description"), i, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
            }
        }
        if (jSONObjectH.has("purposeListItem")) {
            JSONObject jSONObject4 = jSONObjectH.getJSONObject("purposeListItem");
            c cVarC = t.c(jSONObject4, i, "titleTextColor", "titleTextColorDark", "titleFontSize");
            b0Var.k = cVarC;
            String strA = l.a(jSONObject4.optString("titleTextColor"), i, jSONObject4.optString("titleTextColorDark"));
            b0Var.e = strA;
            b0Var.p = cVarC;
            b0Var.o = strA;
            b0Var.q = cVarC;
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            JSONObject jSONObject5 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObject5.has("savePreferencesButton")) {
                b0Var.r = j.c(jSONObject5.getJSONObject("savePreferencesButton"), i);
            }
        }
        if (jSONObject != null && jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject6 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject6 != null && jSONObject6.has("filter")) {
                JSONObject jSONObject7 = jSONObject6.getJSONObject("filter");
                b0Var.d = l.a(jSONObject7.optString("color"), i, jSONObject7.optString("colorDark"));
                b0Var.c = l.a(jSONObject7.optString("onColor"), i, jSONObject7.optString("onColorDark"));
            }
            if (jSONObject6 != null && jSONObject6.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                b0Var.n = t.n(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR), i);
            }
            if (jSONObjectH.has("purposeListItem")) {
                b0Var.m = t.m(jSONObjectH.getJSONObject("purposeListItem"), i);
            }
        }
        this.d.getClass();
        return k.m(b0VarJ, b0Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00be  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:45:0x010b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0125  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x014f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0159  */
    /* JADX WARN: Code duplicated, block: B:61:0x0165  */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x0181  */
    /* JADX WARN: Code duplicated, block: B:68:0x018d  */
    /* JADX WARN: Code duplicated, block: B:71:0x019b  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b1 A[Catch: JSONException -> 0x01b8, TryCatch #2 {JSONException -> 0x01b8, blocks: (B:75:0x01ab, B:77:0x01b1, B:80:0x01ba, B:82:0x01c0, B:83:0x01c6), top: B:108:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0 A[Catch: JSONException -> 0x01b8, TryCatch #2 {JSONException -> 0x01b8, blocks: (B:75:0x01ab, B:77:0x01b1, B:80:0x01ba, B:82:0x01c0, B:83:0x01c6), top: B:108:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01df  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fd  */
    public final c0 d(com.onetrust.otpublishers.headless.Internal.Helper.p pVar, int i) {
        JSONObject jSONObject;
        c0 c0Var;
        c cVarA;
        c cVarA2;
        JSONArray jSONArray;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList;
        int i2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        h hVar;
        h hVarC;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        String strOptString;
        String string;
        JSONObject jSONObject10;
        d dVar = this.c;
        JSONObject jSONObjectH = this.b.h();
        dVar.getClass();
        String string2 = pVar.a.b().getString("OT_UC_PURPOSES_UI_SERVER_DATA", "");
        String string3 = pVar.a.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "");
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject11 = null;
        try {
            JSONObject jSONObject12 = new JSONObject(string2);
            try {
                String strOptString2 = jSONObject12.optJSONObject(OTVendorListMode.GENERAL).optString("topicsLabel", "topics");
                try {
                    JSONObject jSONObject13 = new JSONObject(string3);
                    JSONObject jSONObject14 = jSONObject12;
                    JSONArray jSONArrayD = null;
                    int i3 = 0;
                    while (i3 < jSONObject13.length()) {
                        try {
                            jSONObject10 = jSONObject14;
                            String str = strOptString2;
                            try {
                                jSONArrayD = pVar.d(jSONArray2, str, jSONObject13, jSONArrayD, i3);
                                OTLogger.a("UCPurposesDataHandler", 3, "UCP purpose array :" + jSONArray2);
                                i3++;
                                strOptString2 = str;
                                jSONObject14 = jSONObject10;
                            } catch (JSONException e) {
                                e = e;
                                jSONObject = jSONObject10;
                                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in constructing Purposes data :"), 6, "UCPurposesDataHandler");
                                c0Var = new c0();
                                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                                    jSONObject9 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                                    if (jSONObject9.has("show")) {
                                        c0Var.a = jSONObject9.getString("show");
                                    }
                                    strOptString = jSONObject9.optString("options", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                                        strOptString = "Options";
                                    }
                                    c0Var.b = strOptString;
                                    if (jSONObject9.has("pageHeader")) {
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObject9.getString("pageHeader"))) {
                                            string = "Consent Purposes";
                                        } else {
                                            string = jSONObject9.getString("pageHeader");
                                        }
                                        c0Var.c = string;
                                    }
                                }
                                if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
                                    jSONObject8 = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
                                    if (jSONObject8.has("showOTLogo")) {
                                        c0Var.d = jSONObject8.getBoolean("showOTLogo");
                                    }
                                }
                                JSONObject jSONObject15 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                                cVarA = j.a(jSONObject15, i, OTUXParamsKeys.OT_UX_TITLE);
                                if (jSONObject.has(OTUXParamsKeys.OT_UX_TITLE)) {
                                    jSONObject7 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                                    if (jSONObject7.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                                        cVarA.e = jSONObject7.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                                    }
                                    if (jSONObject7.has("show")) {
                                        cVarA.d = jSONObject7.getString("show");
                                    }
                                }
                                c0Var.e = cVarA;
                                cVarA2 = j.a(jSONObject15, i, "description");
                                if (jSONObject.has("description")) {
                                    jSONObject6 = jSONObject.getJSONObject("description");
                                    if (jSONObject6.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                                        cVarA2.e = jSONObject6.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                                    }
                                    if (jSONObject6.has("show")) {
                                        cVarA2.d = jSONObject6.getString("show");
                                    }
                                }
                                c0Var.f = cVarA2;
                                if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                                    jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                                    if (jSONObjectH.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                                        jSONObject5 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                                        if (jSONObject5.has("savePreferencesButton")) {
                                            jSONObject11 = jSONObject5.getJSONObject("savePreferencesButton");
                                        }
                                    }
                                    jSONObject3 = jSONObject11;
                                    if (jSONObject2.has(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES)) {
                                        jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES);
                                        if (jSONObject3 != null) {
                                            hVarC = j.c(jSONObject3, i);
                                        } else {
                                            hVar = new h();
                                            try {
                                                if (jSONObject4.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                                                    hVar.f = jSONObject4.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                                                }
                                                if (jSONObject4.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                                                    hVar.g = jSONObject4.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                                                }
                                                hVar.a = j.d(jSONObject4);
                                            } catch (JSONException e2) {
                                                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
                                            }
                                            hVarC = hVar;
                                        }
                                        if (jSONObject4.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                                            hVarC.g = jSONObject4.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                                        }
                                        c0Var.g = hVarC;
                                    }
                                }
                                if (jSONObject.has("purposes")) {
                                    jSONArray = jSONObject.getJSONArray("purposes");
                                    arrayList = new ArrayList<>();
                                    for (i2 = 0; i2 < jSONArray.length(); i2++) {
                                        com.onetrust.otpublishers.headless.UI.DataModels.c cVar = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                                        try {
                                            JSONObject jSONObject16 = jSONArray.getJSONObject(i2);
                                            d.c(cVar, jSONObject16);
                                            d.b(cVar, jSONObject16);
                                            d.a(cVar, jSONObject16);
                                            arrayList.add(cVar);
                                        } catch (JSONException e3) {
                                            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e3, new StringBuilder("parsePurposeData error :"), 6, "OneTrust");
                                        }
                                    }
                                    c0Var.h = arrayList;
                                    OTLogger.a("OneTrust", 3, "MOBILE_DATA_TITLE" + c0Var.h);
                                }
                                return c0Var;
                            }
                        } catch (JSONException e4) {
                            e = e4;
                            jSONObject10 = jSONObject14;
                        }
                    }
                    jSONObject10 = jSONObject14;
                    jSONObject10.put("purposes", jSONArray2);
                    OTLogger.a("UCPurposesDataHandler", 3, "UCP Object :" + jSONObject10);
                    jSONObject = jSONObject10;
                } catch (JSONException e5) {
                    e = e5;
                    jSONObject10 = jSONObject12;
                }
            } catch (JSONException e6) {
                e = e6;
                jSONObject10 = jSONObject12;
            }
        } catch (JSONException e7) {
            e = e7;
            jSONObject = null;
        }
        c0Var = new c0();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            jSONObject9 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject9.has("show")) {
                c0Var.a = jSONObject9.getString("show");
            }
            strOptString = jSONObject9.optString("options", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                strOptString = "Options";
            }
            c0Var.b = strOptString;
            if (jSONObject9.has("pageHeader")) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObject9.getString("pageHeader"))) {
                    string = "Consent Purposes";
                } else {
                    string = jSONObject9.getString("pageHeader");
                }
                c0Var.c = string;
            }
        }
        if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
            jSONObject8 = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject8.has("showOTLogo")) {
                c0Var.d = jSONObject8.getBoolean("showOTLogo");
            }
        }
        JSONObject jSONObject17 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
        cVarA = j.a(jSONObject17, i, OTUXParamsKeys.OT_UX_TITLE);
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TITLE)) {
            jSONObject7 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
            if (jSONObject7.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                cVarA.e = jSONObject7.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }
            if (jSONObject7.has("show")) {
                cVarA.d = jSONObject7.getString("show");
            }
        }
        c0Var.e = cVarA;
        cVarA2 = j.a(jSONObject17, i, "description");
        if (jSONObject.has("description")) {
            jSONObject6 = jSONObject.getJSONObject("description");
            if (jSONObject6.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                cVarA2.e = jSONObject6.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }
            if (jSONObject6.has("show")) {
                cVarA2.d = jSONObject6.getString("show");
            }
        }
        c0Var.f = cVarA2;
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObjectH.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                jSONObject5 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject5.has("savePreferencesButton")) {
                    jSONObject11 = jSONObject5.getJSONObject("savePreferencesButton");
                }
            }
            jSONObject3 = jSONObject11;
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES)) {
                jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES);
                if (jSONObject3 != null) {
                    hVarC = j.c(jSONObject3, i);
                } else {
                    hVar = new h();
                    if (jSONObject4.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                        hVar.f = jSONObject4.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                    }
                    if (jSONObject4.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                        hVar.g = jSONObject4.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                    }
                    hVar.a = j.d(jSONObject4);
                    hVarC = hVar;
                }
                if (jSONObject4.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                    hVarC.g = jSONObject4.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                }
                c0Var.g = hVarC;
            }
        }
        if (jSONObject.has("purposes")) {
            jSONArray = jSONObject.getJSONArray("purposes");
            arrayList = new ArrayList<>();
            while (i2 < jSONArray.length()) {
                com.onetrust.otpublishers.headless.UI.DataModels.c cVar2 = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                JSONObject jSONObject18 = jSONArray.getJSONObject(i2);
                d.c(cVar2, jSONObject18);
                d.b(cVar2, jSONObject18);
                d.a(cVar2, jSONObject18);
                arrayList.add(cVar2);
            }
            c0Var.h = arrayList;
            OTLogger.a("OneTrust", 3, "MOBILE_DATA_TITLE" + c0Var.h);
        }
        return c0Var;
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a e(int i, Context context, JSONObject jSONObject) {
        z zVarH = this.a.h();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarF = new com.onetrust.otpublishers.headless.cmp.e(i, context).f(jSONObject, true);
        z zVar = aVarF.k;
        k kVar = this.d;
        x xVarD = this.a.d();
        kVar.getClass();
        z zVarL = k.l(zVarH, zVar, xVarD);
        Intrinsics.checkNotNullParameter(zVarL, "<set-?>");
        aVarF.k = zVarL;
        return aVarF;
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c f(int i, Context context) {
        e0 e0VarK = this.a.k();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarG = new com.onetrust.otpublishers.headless.cmp.e(i, context).g();
        if (cVarG != null) {
            e0 e0Var = cVarG.C;
            k kVar = this.d;
            x xVarD = this.a.d();
            kVar.getClass();
            cVarG.C = k.n(e0VarK, e0Var, xVarD);
        }
        return cVarG;
    }

    public final x g() {
        return this.a.d();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:8:0x003a  */
    public final y h() throws JSONException {
        y yVarF = this.a.f();
        t tVar = this.b;
        tVar.getClass();
        y yVar = new y();
        JSONObject jSONObjectH = tVar.h();
        int i = tVar.a;
        if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject.optString("backgroundColorDark");
            String str = "";
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                strOptString = "";
            }
            yVar.a = strOptString;
            String strOptString3 = jSONObject.optString("toggleActiveColor");
            String strOptString4 = jSONObject.optString("toggleActiveColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                    strOptString3 = "";
                } else {
                    strOptString3 = strOptString4;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                strOptString3 = "";
            }
            yVar.c = strOptString3;
            String strOptString5 = jSONObject.optString("toggleInactiveColor");
            String strOptString6 = jSONObject.optString("toggleInactiveColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString6)) {
                    str = strOptString6;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                str = strOptString5;
            }
            yVar.d = str;
        }
        if (jSONObjectH.has("purposeListItem")) {
            c cVarC = t.c(jSONObjectH.getJSONObject("purposeListItem"), tVar.a, "titleTextColor", "titleTextColorDark", "titleFontSize");
            if (jSONObjectH.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                JSONObject jSONObject2 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    if (jSONObject3.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                        String string = jSONObject3.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            n nVar = cVarC.a;
                            nVar.b = string;
                            cVarC.a = nVar;
                        }
                    }
                }
            }
            yVar.k = cVarC;
        }
        if (jSONObjectH.has("purposeListItem")) {
            JSONObject jSONObject4 = jSONObjectH.getJSONObject("purposeListItem");
            yVar.l = t.c(jSONObject4, tVar.a, "titleTextColor", "titleTextColorDark", "titleFontSize");
            yVar.p = t.a(jSONObject4, tVar.a);
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject5 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject5.has("description")) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("description");
                c cVarC2 = t.c(jSONObject6, tVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                c cVarC3 = t.c(jSONObject6, tVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                c cVarC4 = t.c(jSONObject6, tVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                yVar.m = cVarC2;
                yVar.n = cVarC3;
                yVar.o = cVarC4;
                yVar.f = cVarC2.c;
            }
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject7 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
                q qVarF = t.f(jSONObject8, tVar.a, false);
                q qVarF2 = t.f(jSONObject8, tVar.a, false);
                q qVarF3 = t.f(jSONObject8, tVar.a, false);
                yVar.q = qVarF;
                yVar.r = qVarF2;
                yVar.s = qVarF3;
            }
        }
        k kVar = this.d;
        x xVarD = this.a.d();
        kVar.getClass();
        return k.k(yVarF, yVar, xVarD);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00b2  */
    public final e0 i() throws JSONException {
        JSONObject jSONObject;
        e0 e0VarK = this.a.k();
        t tVar = this.b;
        tVar.getClass();
        e0 e0Var = new e0();
        JSONObject jSONObjectH = tVar.h();
        if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
            e0Var.a = l.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), tVar.a, jSONObject2.optString("backgroundColorDark"));
            String strA = l.a(jSONObject2.optString("toggleActiveColor"), tVar.a, jSONObject2.optString("toggleActiveColorDark"));
            String strA2 = l.a(jSONObject2.optString("toggleInactiveColor"), tVar.a, jSONObject2.optString("toggleInactiveColorDark"));
            e0Var.b = strA;
            e0Var.c = strA2;
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject3 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject3.has("description")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("description");
                c cVarC = t.c(jSONObject4, tVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                e0Var.g = cVarC;
                e0Var.f = cVarC;
                e0Var.h = cVarC;
                e0Var.i = cVarC;
                e0Var.k = l.a(jSONObject4.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), tVar.a, jSONObject4.optString("textColorDark"));
            }
        }
        JSONObject jSONObject5 = null;
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject6 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject6.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                jSONObject = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
            } else {
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            e0Var.j = t.f(jSONObject, tVar.a, false);
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject7 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_TITLE)) {
                jSONObject5 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
            }
        }
        c cVar = new c();
        if (jSONObject5 != null) {
            cVar.a = t.e(OTUXParamsKeys.OT_UX_FONT_SIZE, jSONObject5);
        }
        if (jSONObjectH.has("purposeListItem")) {
            JSONObject jSONObject8 = jSONObjectH.getJSONObject("purposeListItem");
            cVar.c = l.a(jSONObject8.optString("titleTextColor"), tVar.a, jSONObject8.optString("titleTextColorDark"));
        }
        e0Var.e = cVar;
        k kVar = this.d;
        x xVarD = this.a.d();
        kVar.getClass();
        return k.n(e0VarK, e0Var, xVarD);
    }

    public d0(int i, Context context) {
        this.a = new e(context);
        this.b = new t(i, context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new k();
        this.c = new d();
    }
}
