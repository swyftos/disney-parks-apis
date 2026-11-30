package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.couchbase.lite.internal.core.C4Replicator;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class x {
    public d0 a;
    public n b;
    public a e;
    public b f;
    public f d = new f();
    public c0 c = new c0();

    public x(Context context) {
        this.a = new d0(context);
        this.b = new n(context);
        this.e = new a(context);
        this.f = new b(context);
    }

    public x(Context context, int i) {
        this.a = new d0(context);
        this.b = new n(context, i);
    }

    /* JADX WARN: Code duplicated, block: B:95:0x026b  */
    public o a() {
        o oVar;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        b bVar = this.f;
        Context context = bVar.a;
        JSONObject jSONObject = new JSONObject();
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            jSONObject = new JSONObject(string);
        }
        JSONObject jSONObject2 = jSONObject.has(OTUXParamsKeys.OT_UI_CONFIG) ? jSONObject.getJSONObject(OTUXParamsKeys.OT_UI_CONFIG) : null;
        JSONObject jSONObject3 = (jSONObject2 == null || !jSONObject2.has(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME)) ? null : jSONObject2.getJSONObject(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME);
        if (jSONObject3 != null) {
            oVar = new o();
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                oVar.d = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME);
                if (jSONObject4.has("title")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("title");
                    Context context2 = bVar.a;
                    new JSONObject();
                    String string2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                        new JSONObject(string2);
                    }
                    b0 b0Var = new b0();
                    b0Var.a = d0.b(jSONObject5);
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        b0Var.b = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        b0Var.c = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    oVar.e = b0Var;
                }
                if (jSONObject4.has("description")) {
                    JSONObject jSONObject6 = jSONObject4.getJSONObject("description");
                    Context context3 = bVar.a;
                    new JSONObject();
                    String string3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                        new JSONObject(string3);
                    }
                    b0 b0Var2 = new b0();
                    b0Var2.a = d0.b(jSONObject6);
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        b0Var2.b = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        b0Var2.c = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    oVar.f = b0Var2;
                }
            }
            if (jSONObject3.has("buttons")) {
                JSONObject jSONObject7 = jSONObject3.getJSONObject("buttons");
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON);
                    Context context4 = bVar.a;
                    new JSONObject();
                    String string4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                        new JSONObject(string4);
                    }
                    c cVar = new c();
                    cVar.a = d0.b(jSONObject8);
                    if (jSONObject8.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                        cVar.b = jSONObject8.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                    }
                    if (jSONObject8.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        cVar.c = jSONObject8.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    if (jSONObject8.has(OTUXParamsKeys.OT_UX_BORDER_COLOR)) {
                        cVar.d = jSONObject8.getString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
                    }
                    if (jSONObject8.has(OTUXParamsKeys.OT_UX_BORDER_WIDTH)) {
                        cVar.e = jSONObject8.getString(OTUXParamsKeys.OT_UX_BORDER_WIDTH);
                    }
                    if (jSONObject8.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                        cVar.f = jSONObject8.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                    }
                    oVar.g = cVar;
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON)) {
                    JSONObject jSONObject9 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON);
                    Context context5 = bVar.a;
                    new JSONObject();
                    String string5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                        new JSONObject(string5);
                    }
                    c cVar2 = new c();
                    cVar2.a = d0.b(jSONObject9);
                    if (jSONObject9.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                        cVar2.b = jSONObject9.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                    }
                    if (jSONObject9.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        cVar2.c = jSONObject9.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    if (jSONObject9.has(OTUXParamsKeys.OT_UX_BORDER_COLOR)) {
                        cVar2.d = jSONObject9.getString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
                    }
                    if (jSONObject9.has(OTUXParamsKeys.OT_UX_BORDER_WIDTH)) {
                        cVar2.e = jSONObject9.getString(OTUXParamsKeys.OT_UX_BORDER_WIDTH);
                    }
                    if (jSONObject9.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                        cVar2.f = jSONObject9.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                    }
                    oVar.h = cVar2;
                }
            }
        } else {
            oVar = null;
        }
        a aVar = this.e;
        n nVar = new n(aVar.a);
        if (nVar.b.has("prompts")) {
            JSONObject jSONObject10 = nVar.b.getJSONObject("prompts");
            if (jSONObject10.has("ageGate")) {
                jSONObjectOptJSONObject = jSONObject10.optJSONObject("ageGate");
            } else {
                jSONObjectOptJSONObject = null;
            }
        } else {
            jSONObjectOptJSONObject = null;
        }
        o oVar2 = new o();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("prePrompt") && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("prePrompt")) != null) {
            if (jSONObjectOptJSONObject2.has("show")) {
                oVar2.a = jSONObjectOptJSONObject2.optString("show");
            }
            if (jSONObjectOptJSONObject2.has("showLogo")) {
                oVar2.b = jSONObjectOptJSONObject2.optBoolean("showLogo");
            }
            if (jSONObjectOptJSONObject2.has(OTUXParamsKeys.OT_UX_LOGO_URL)) {
                oVar2.c = jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_LOGO_URL);
            }
            if (jSONObjectOptJSONObject2.has(AlertTestTags.TITLE_TEXT)) {
                b0 b0Var3 = new b0();
                if (jSONObjectOptJSONObject2.has(AlertTestTags.TITLE_TEXT)) {
                    b0Var3.e = jSONObjectOptJSONObject2.getString(AlertTestTags.TITLE_TEXT);
                }
                oVar2.e = b0Var3;
            }
            if (jSONObjectOptJSONObject2.has("descriptionText")) {
                b0 b0Var4 = new b0();
                if (jSONObjectOptJSONObject2.has("descriptionText")) {
                    b0Var4.e = jSONObjectOptJSONObject2.getString("descriptionText");
                }
                oVar2.f = b0Var4;
            }
            if (jSONObjectOptJSONObject2.has("primaryButtonText")) {
                oVar2.g = aVar.a(jSONObjectOptJSONObject2, "primaryButtonText");
            }
            if (jSONObjectOptJSONObject2.has("secondaryButtonText")) {
                oVar2.h = aVar.a(jSONObjectOptJSONObject2, "secondaryButtonText");
            }
        }
        this.d.getClass();
        if (oVar == null) {
            return oVar2;
        }
        oVar.c = oVar2.c;
        oVar.b = oVar2.b;
        String str = oVar.d;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            oVar.d = str;
        }
        oVar.e = f.a(oVar.e, oVar2.e);
        oVar.f = f.a(oVar.f, oVar2.f);
        oVar.g = f.a(oVar.g, oVar2.g);
        oVar.h = f.a(oVar.h, oVar2.h);
        return oVar;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Code duplicated, block: B:75:0x018d  */
    public s b() {
        d0 d0Var = this.a;
        JSONObject jSONObjectA = d0Var.a();
        s sVar = null;
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_PURPOSE_DETAILS_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_PURPOSE_DETAILS_THEME);
        if (jSONObject != null) {
            sVar = new s();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                sVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                sVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                sVar.c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                sVar.d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                sVar.e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                sVar.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_GROUP_SUMMARY)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_GROUP_SUMMARY);
                if (jSONObject2.has("title")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("title");
                    sVar.g = d0Var.e(jSONObject3);
                    sVar.h = d0Var.e(jSONObject3);
                }
                if (jSONObject2.has("description")) {
                    sVar.i = d0Var.e(jSONObject2.getJSONObject("description"));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_CONSENT_TITLE)) {
                sVar.j = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE)) {
                sVar.k = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS)) {
                sVar.l = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    sVar.n = d0Var.c(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_LINK_SDK_LIST)) {
                    sVar.m = d0Var.c(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_LINK_SDK_LIST));
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_LINK_FULL_LEGAL_TEXT)) {
                    sVar.o = d0Var.c(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_LINK_FULL_LEGAL_TEXT));
                }
            }
        }
        n nVar = this.b;
        nVar.getClass();
        s sVar2 = new s();
        JSONObject jSONObjectA2 = nVar.a();
        int i = nVar.a;
        if (jSONObjectA2.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject5 = jSONObjectA2.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString = jSONObject5.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject5.optString("backgroundColorDark");
            String str = "";
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                strOptString = "";
            }
            sVar2.a = strOptString;
            String strOptString3 = jSONObject5.optString("toggleActiveColor");
            String strOptString4 = jSONObject5.optString("toggleActiveColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                    strOptString3 = "";
                } else {
                    strOptString3 = strOptString4;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                strOptString3 = "";
            }
            sVar2.c = strOptString3;
            String strOptString5 = jSONObject5.optString("toggleInactiveColor");
            String strOptString6 = jSONObject5.optString("toggleInactiveColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString6)) {
                    str = strOptString6;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString5)) {
                str = strOptString5;
            }
            sVar2.d = str;
        }
        if (jSONObjectA2.has("purposeListItem")) {
            b0 b0VarA = n.a(jSONObjectA2.getJSONObject("purposeListItem"), nVar.a, "titleTextColor", "titleTextColorDark", "titleFontSize");
            if (jSONObjectA2.has("summary")) {
                JSONObject jSONObject6 = jSONObjectA2.getJSONObject("summary");
                if (jSONObject6.has("title")) {
                    JSONObject jSONObject7 = jSONObject6.getJSONObject("title");
                    if (jSONObject7.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                        String string = jSONObject7.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                            i iVar = b0VarA.a;
                            iVar.b = string;
                            b0VarA.a = iVar;
                        }
                    }
                }
            }
            sVar2.g = b0VarA;
        }
        if (jSONObjectA2.has("purposeListItem")) {
            JSONObject jSONObject8 = jSONObjectA2.getJSONObject("purposeListItem");
            sVar2.h = n.a(jSONObject8, nVar.a, "titleTextColor", "titleTextColorDark", "titleFontSize");
            sVar2.l = n.a(jSONObject8, nVar.a);
        }
        if (jSONObjectA2.has("summary")) {
            JSONObject jSONObject9 = jSONObjectA2.getJSONObject("summary");
            if (jSONObject9.has("description")) {
                JSONObject jSONObject10 = jSONObject9.getJSONObject("description");
                b0 b0VarA2 = n.a(jSONObject10, nVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                b0 b0VarA3 = n.a(jSONObject10, nVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                b0 b0VarA4 = n.a(jSONObject10, nVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                sVar2.i = b0VarA2;
                sVar2.j = b0VarA3;
                sVar2.k = b0VarA4;
                sVar2.f = b0VarA2.c;
            }
        }
        if (jSONObjectA2.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject11 = jSONObjectA2.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject11.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                JSONObject jSONObject12 = jSONObject11.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
                k kVarA = n.a(jSONObject12, nVar.a, false);
                k kVarA2 = n.a(jSONObject12, nVar.a, false);
                k kVarA3 = n.a(jSONObject12, nVar.a, false);
                sVar2.m = kVarA;
                sVar2.n = kVarA2;
                sVar2.o = kVarA3;
            }
        }
        f fVar = this.d;
        r rVarB = this.a.b();
        fVar.getClass();
        if (sVar == null) {
            if (rVarB != null && !com.onetrust.otpublishers.headless.Internal.b.c(rVarB.b)) {
                String str2 = rVarB.b;
                k kVar = sVar2.n;
                b0 b0Var = kVar.a;
                b0Var.c = str2;
                kVar.a = b0Var;
                sVar2.n = kVar;
                k kVar2 = sVar2.m;
                b0 b0Var2 = kVar2.a;
                kVar2.a = b0Var2;
                sVar2.m = kVar2;
                k kVar3 = sVar2.o;
                b0Var2.c = str2;
                kVar3.a = b0Var2;
                sVar2.o = kVar3;
            }
            return sVar2;
        }
        String strA = f.a(sVar.a, sVar2.a);
        if (strA != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA)) {
            sVar.a = strA;
        }
        String strA2 = f.a(sVar.f, sVar2.f);
        if (strA2 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA2)) {
            sVar.f = strA2;
        }
        String strA3 = f.a(sVar.c, sVar2.c);
        if (strA3 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA3)) {
            sVar.c = strA3;
        }
        String strA4 = f.a(sVar.d, sVar2.d);
        if (strA4 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA4)) {
            sVar.d = strA4;
        }
        sVar.g = f.c(sVar.g, sVar2.g);
        sVar.h = f.c(sVar.h, sVar2.h);
        sVar.i = f.c(sVar.i, sVar2.i);
        sVar.j = f.c(sVar.j, sVar2.j);
        sVar.n = f.a(sVar.n, sVar2.n, rVarB);
        sVar.m = f.a(sVar.m, sVar2.m, rVarB);
        sVar.o = f.a(sVar.o, sVar2.o, rVarB);
        return sVar;
    }

    public y c() {
        d0 d0Var = this.a;
        JSONObject jSONObjectA = d0Var.a();
        y yVar = null;
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME);
        if (jSONObject != null) {
            yVar = new y();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                yVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                yVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                yVar.c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                yVar.d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                yVar.k = jSONObject.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
            }
            if (jSONObject.has("title")) {
                yVar.e = d0Var.e(jSONObject.getJSONObject("title"));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY);
                if (jSONObject2.has("title")) {
                    yVar.f = d0Var.e(jSONObject2.getJSONObject("title"));
                }
                if (jSONObject2.has("description")) {
                    yVar.g = d0Var.e(jSONObject2.getJSONObject("description"));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_CONSENT_TITLE)) {
                yVar.h = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE)) {
                yVar.i = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON)) {
                    yVar.j = d0Var.c(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON));
                }
            }
        }
        n nVar = this.b;
        nVar.getClass();
        g gVar = new g();
        y yVar2 = new y();
        JSONObject jSONObjectA2 = nVar.a();
        if (jSONObjectA2.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject4 = jSONObjectA2.getJSONObject(OTVendorListMode.GENERAL);
            yVar2.a = gVar.a(nVar.a, jSONObject4.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), jSONObject4.optString("backgroundColorDark"));
            String strA = gVar.a(nVar.a, jSONObject4.optString("toggleActiveColor"), jSONObject4.optString("toggleActiveColorDark"));
            String strA2 = gVar.a(nVar.a, jSONObject4.optString("toggleInactiveColor"), jSONObject4.optString("toggleInactiveColorDark"));
            yVar2.b = strA;
            yVar2.c = strA2;
        }
        if (jSONObjectA2.has("summary")) {
            JSONObject jSONObject5 = jSONObjectA2.getJSONObject("summary");
            if (jSONObject5.has("description")) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("description");
                b0 b0VarA = n.a(jSONObject6, nVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                yVar2.g = b0VarA;
                yVar2.f = b0VarA;
                yVar2.h = b0VarA;
                yVar2.i = b0VarA;
                yVar2.k = gVar.a(nVar.a, jSONObject6.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), jSONObject6.optString("textColorDark"));
            }
        }
        JSONObject jSONObjectA3 = gVar.a(jSONObjectA2, OTUXParamsKeys.OT_UX_LINKS, OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
        if (jSONObjectA3 != null) {
            yVar2.j = n.a(jSONObjectA3, nVar.a, false);
        }
        JSONObject jSONObjectA4 = gVar.a(jSONObjectA2, "summary", "title");
        b0 b0Var = new b0();
        if (jSONObjectA4 != null) {
            i iVar = new i();
            if (jSONObjectA4.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                iVar.b = jSONObjectA4.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            }
            b0Var.a = iVar;
        }
        if (jSONObjectA2.has("purposeListItem")) {
            JSONObject jSONObject7 = jSONObjectA2.getJSONObject("purposeListItem");
            b0Var.c = gVar.a(nVar.a, jSONObject7.optString("titleTextColor"), jSONObject7.optString("titleTextColorDark"));
        }
        yVar2.e = b0Var;
        f fVar = this.d;
        r rVarB = this.a.b();
        fVar.getClass();
        if (yVar == null) {
            if (rVarB != null && !com.onetrust.otpublishers.headless.Internal.b.c(rVarB.b)) {
                String str = rVarB.b;
                k kVar = yVar2.j;
                b0 b0Var2 = kVar.a;
                b0Var2.c = str;
                kVar.a = b0Var2;
                yVar2.j = kVar;
            }
            return yVar2;
        }
        String strA3 = f.a(yVar.a, yVar2.a);
        if (strA3 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA3)) {
            yVar.a = strA3;
        }
        String strA4 = f.a(yVar.k, yVar2.k);
        if (strA4 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA4)) {
            yVar.k = strA4;
        }
        String strA5 = f.a(yVar.b, yVar2.b);
        if (strA5 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA5)) {
            yVar.b = strA5;
        }
        String strA6 = f.a(yVar.c, yVar2.c);
        if (strA6 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA6)) {
            yVar.c = strA6;
        }
        yVar.e = f.c(yVar.e, yVar2.e);
        yVar.f = f.c(yVar.f, yVar2.g);
        yVar.g = f.c(yVar.g, yVar2.g);
        yVar.j = f.a(yVar.j, yVar2.j, rVarB);
        yVar.h = f.c(yVar.h, yVar2.h);
        yVar.i = f.c(yVar.i, yVar2.i);
        return yVar;
    }

    public z c(int i) {
        z zVar;
        d0 d0Var = this.a;
        JSONObject jSONObjectA = d0Var.a();
        u uVar = null;
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_VENDOR_LIST_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_VENDOR_LIST_THEME);
        if (jSONObject != null) {
            zVar = new z();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                zVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                zVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON)) {
                zVar.f = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF)) {
                zVar.g = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR)) {
                zVar.h = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                zVar.c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                zVar.d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                zVar.e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                zVar.i = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                zVar.n = d0.d(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT)) {
                zVar.j = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT));
            }
            if (jSONObject.has("title")) {
                zVar.k = d0Var.e(jSONObject.getJSONObject("title"));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT)) {
                zVar.l = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT)) {
                zVar.m = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT));
            }
            if (jSONObject.has("buttons")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("buttons");
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    zVar.q = jSONObject2.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE)) {
                    zVar.o = d0Var.a(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE));
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
                    zVar.p = d0Var.a(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON));
                }
            }
        } else {
            zVar = null;
        }
        JSONObject jSONObjectA2 = d0Var.a();
        JSONObject jSONObject3 = (jSONObjectA2 == null || !jSONObjectA2.has("pageHeader")) ? null : jSONObjectA2.getJSONObject("pageHeader");
        if (jSONObject3 != null) {
            uVar = new u();
            b0 b0Var = new b0();
            b0Var.a = d0.b(jSONObject3);
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                b0Var.c = jSONObject3.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            }
            uVar.a = b0Var;
        }
        if (uVar != null) {
            (zVar == null ? new z() : zVar).r = uVar;
        }
        z zVarB = this.b.b(i);
        this.d.getClass();
        if (zVar == null) {
            return zVarB;
        }
        if (zVarB != null) {
            String strA = f.a(zVar.q, zVarB.q);
            if (strA != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA)) {
                zVar.q = strA;
            }
            String strA2 = f.a(zVar.a, zVarB.a);
            if (strA2 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA2)) {
                zVar.a = strA2;
            }
            String strA3 = f.a(zVar.i, zVarB.i);
            if (strA3 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA3)) {
                zVar.i = strA3;
            }
            zVar.k = f.c(zVar.k, zVarB.k);
            zVar.j = f.c(zVar.j, zVarB.j);
            zVar.m = f.b(zVar.m, zVarB.m);
            String strA4 = f.a(zVar.h, zVarB.h);
            Objects.requireNonNull(strA4);
            zVar.h = strA4;
            zVar.n = f.a(zVar.n, zVarB.n);
            zVar.o = f.b(zVar.o, zVarB.o);
            zVar.p = f.b(zVar.p, zVarB.p);
            String strA5 = f.a(zVar.f, zVarB.f);
            Objects.requireNonNull(strA5);
            zVar.f = strA5;
            String strA6 = f.a(zVar.g, zVarB.g);
            Objects.requireNonNull(strA6);
            zVar.g = strA6;
            zVar.l = f.c(zVar.l, zVarB.l);
            String strA7 = f.a(zVar.c, zVarB.c);
            if (strA7 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA7)) {
                zVar.c = strA7;
            }
            String strA8 = f.a(zVar.d, zVarB.d);
            if (strA8 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA8)) {
                zVar.d = strA8;
            }
        }
        return zVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:39:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x0110  */
    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0150  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0166  */
    /* JADX WARN: Code duplicated, block: B:55:0x0174  */
    /* JADX WARN: Code duplicated, block: B:57:0x017d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0187  */
    /* JADX WARN: Code duplicated, block: B:61:0x0192 A[Catch: JSONException -> 0x0199, TryCatch #3 {JSONException -> 0x0199, blocks: (B:59:0x018c, B:61:0x0192, B:64:0x019b, B:66:0x01a1, B:67:0x01a7), top: B:94:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1 A[Catch: JSONException -> 0x0199, TryCatch #3 {JSONException -> 0x0199, blocks: (B:59:0x018c, B:61:0x0192, B:64:0x019b, B:66:0x01a1, B:67:0x01a7), top: B:94:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ec  */
    public w a(com.onetrust.otpublishers.headless.Internal.Helper.z zVar, int i) {
        JSONObject jSONObject;
        w wVar;
        JSONArray jSONArray;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList;
        int i2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        c cVar;
        c cVarA;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        String strOptString;
        String string;
        JSONObject jSONObject8;
        c0 c0Var = this.c;
        JSONObject jSONObjectA = this.b.a();
        c0Var.getClass();
        String string2 = zVar.a.a().getString("OT_UC_PURPOSES_UI_SERVER_DATA", "");
        String string3 = zVar.a.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "");
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject9 = null;
        try {
            JSONObject jSONObject10 = new JSONObject(string2);
            try {
                String strOptString2 = jSONObject10.optJSONObject(OTVendorListMode.GENERAL).optString("topicsLabel", "topics");
                try {
                    JSONObject jSONObject11 = new JSONObject(string3);
                    JSONObject jSONObject12 = jSONObject10;
                    JSONArray jSONArrayA = null;
                    int i3 = 0;
                    while (i3 < jSONObject11.length()) {
                        try {
                            jSONObject8 = jSONObject12;
                            String str = strOptString2;
                            try {
                                jSONArrayA = zVar.a(jSONArray2, str, jSONObject11, jSONArrayA, i3);
                                OTLogger.a(3, "UCPurposesDataHandler", "UCP purpose array :" + jSONArray2);
                                i3++;
                                strOptString2 = str;
                                jSONObject12 = jSONObject8;
                            } catch (JSONException e) {
                                e = e;
                                jSONObject = jSONObject8;
                                OTLogger.a(6, "UCPurposesDataHandler", "Error in constructing Purposes data :" + e.getMessage());
                                wVar = new w();
                                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                                    jSONObject7 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                                    if (jSONObject7.has("show")) {
                                        wVar.a = jSONObject7.getString("show");
                                    }
                                    strOptString = jSONObject7.optString("options", "");
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                                        strOptString = "Options";
                                    }
                                    wVar.b = strOptString;
                                    if (jSONObject7.has("pageHeader")) {
                                        if (com.onetrust.otpublishers.headless.Internal.b.c(jSONObject7.getString("pageHeader"))) {
                                            string = "Consent Purposes";
                                        } else {
                                            string = jSONObject7.getString("pageHeader");
                                        }
                                        wVar.c = string;
                                    }
                                }
                                if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
                                    jSONObject6 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
                                    if (jSONObject6.has("showOTLogo")) {
                                        wVar.d = jSONObject6.getBoolean("showOTLogo");
                                    }
                                }
                                e eVar = new e();
                                JSONObject jSONObject13 = jSONObjectA.getJSONObject("summary");
                                b0 b0VarA = eVar.a(jSONObject13, i, "title");
                                eVar.a(jSONObject, b0VarA, "title");
                                wVar.e = b0VarA;
                                b0 b0VarA2 = eVar.a(jSONObject13, i, "description");
                                eVar.a(jSONObject, b0VarA2, "description");
                                wVar.f = b0VarA2;
                                if (jSONObject.has("buttons")) {
                                    jSONObject2 = jSONObject.getJSONObject("buttons");
                                    if (jSONObjectA.has("buttons")) {
                                        jSONObject5 = jSONObjectA.getJSONObject("buttons");
                                        if (jSONObject5.has("savePreferencesButton")) {
                                            jSONObject9 = jSONObject5.getJSONObject("savePreferencesButton");
                                        }
                                    }
                                    jSONObject3 = jSONObject9;
                                    if (jSONObject2.has(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES)) {
                                        jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES);
                                        if (jSONObject3 != null) {
                                            cVarA = new e().a(jSONObject3, i);
                                        } else {
                                            cVar = new c();
                                            try {
                                                if (jSONObject4.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                                                    cVar.f = jSONObject4.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                                                }
                                                if (jSONObject4.has("text")) {
                                                    cVar.g = jSONObject4.getString("text");
                                                }
                                                cVar.a = e.a(jSONObject4);
                                            } catch (JSONException e2) {
                                                OTLogger.a(6, "OneTrust", "Error in parsing button property :" + e2.getMessage());
                                            }
                                            cVarA = cVar;
                                        }
                                        if (jSONObject4.has("text")) {
                                            cVarA.g = jSONObject4.getString("text");
                                        }
                                        wVar.g = cVarA;
                                    }
                                }
                                if (jSONObject.has("purposes")) {
                                    jSONArray = jSONObject.getJSONArray("purposes");
                                    arrayList = new ArrayList<>();
                                    for (i2 = 0; i2 < jSONArray.length(); i2++) {
                                        com.onetrust.otpublishers.headless.UI.DataModels.c cVar2 = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                                        try {
                                            JSONObject jSONObject14 = jSONArray.getJSONObject(i2);
                                            c0.c(cVar2, jSONObject14);
                                            c0.b(cVar2, jSONObject14);
                                            c0.a(cVar2, jSONObject14);
                                            arrayList.add(cVar2);
                                        } catch (JSONException e3) {
                                            OTLogger.a(6, "OneTrust", "parsePurposeData error :" + e3.getMessage());
                                        }
                                    }
                                    wVar.h = arrayList;
                                    OTLogger.a(3, "OneTrust", "MOBILE_DATA_TITLE" + wVar.h);
                                }
                                return wVar;
                            }
                        } catch (JSONException e4) {
                            e = e4;
                            jSONObject8 = jSONObject12;
                        }
                    }
                    jSONObject8 = jSONObject12;
                    jSONObject8.put("purposes", jSONArray2);
                    OTLogger.a(3, "UCPurposesDataHandler", "UCP Object :" + jSONObject8);
                    jSONObject = jSONObject8;
                } catch (JSONException e5) {
                    e = e5;
                    jSONObject8 = jSONObject10;
                }
            } catch (JSONException e6) {
                e = e6;
                jSONObject8 = jSONObject10;
            }
        } catch (JSONException e7) {
            e = e7;
            jSONObject = null;
        }
        wVar = new w();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            jSONObject7 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject7.has("show")) {
                wVar.a = jSONObject7.getString("show");
            }
            strOptString = jSONObject7.optString("options", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                strOptString = "Options";
            }
            wVar.b = strOptString;
            if (jSONObject7.has("pageHeader")) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(jSONObject7.getString("pageHeader"))) {
                    string = "Consent Purposes";
                } else {
                    string = jSONObject7.getString("pageHeader");
                }
                wVar.c = string;
            }
        }
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            jSONObject6 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject6.has("showOTLogo")) {
                wVar.d = jSONObject6.getBoolean("showOTLogo");
            }
        }
        e eVar2 = new e();
        JSONObject jSONObject15 = jSONObjectA.getJSONObject("summary");
        b0 b0VarA3 = eVar2.a(jSONObject15, i, "title");
        eVar2.a(jSONObject, b0VarA3, "title");
        wVar.e = b0VarA3;
        b0 b0VarA4 = eVar2.a(jSONObject15, i, "description");
        eVar2.a(jSONObject, b0VarA4, "description");
        wVar.f = b0VarA4;
        if (jSONObject.has("buttons")) {
            jSONObject2 = jSONObject.getJSONObject("buttons");
            if (jSONObjectA.has("buttons")) {
                jSONObject5 = jSONObjectA.getJSONObject("buttons");
                if (jSONObject5.has("savePreferencesButton")) {
                    jSONObject9 = jSONObject5.getJSONObject("savePreferencesButton");
                }
            }
            jSONObject3 = jSONObject9;
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES)) {
                jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES);
                if (jSONObject3 != null) {
                    cVarA = new e().a(jSONObject3, i);
                } else {
                    cVar = new c();
                    if (jSONObject4.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                        cVar.f = jSONObject4.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                    }
                    if (jSONObject4.has("text")) {
                        cVar.g = jSONObject4.getString("text");
                    }
                    cVar.a = e.a(jSONObject4);
                    cVarA = cVar;
                }
                if (jSONObject4.has("text")) {
                    cVarA.g = jSONObject4.getString("text");
                }
                wVar.g = cVarA;
            }
        }
        if (jSONObject.has("purposes")) {
            jSONArray = jSONObject.getJSONArray("purposes");
            arrayList = new ArrayList<>();
            while (i2 < jSONArray.length()) {
                com.onetrust.otpublishers.headless.UI.DataModels.c cVar3 = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                JSONObject jSONObject16 = jSONArray.getJSONObject(i2);
                c0.c(cVar3, jSONObject16);
                c0.b(cVar3, jSONObject16);
                c0.a(cVar3, jSONObject16);
                arrayList.add(cVar3);
            }
            wVar.h = arrayList;
            OTLogger.a(3, "OneTrust", "MOBILE_DATA_TITLE" + wVar.h);
        }
        return wVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:124:0x0263  */
    /* JADX WARN: Code duplicated, block: B:75:0x017e  */
    /* JADX WARN: Code duplicated, block: B:85:0x019f  */
    public v b(int i) {
        v vVar;
        d0 d0Var = this.a;
        JSONObject jSONObjectA = d0Var.a();
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_SDK_LIST_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_SDK_LIST_THEME);
        JSONObject jSONObjectA2 = d0Var.a();
        JSONObject jSONObject2 = (jSONObjectA2 == null || !jSONObjectA2.has(OTUXParamsKeys.OT_VENDOR_LIST_THEME)) ? null : jSONObjectA2.getJSONObject(OTUXParamsKeys.OT_VENDOR_LIST_THEME);
        if (jSONObject != null) {
            vVar = new v();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                vVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                vVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON)) {
                vVar.c = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF)) {
                vVar.d = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                vVar.i = d0.d(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR));
            }
            if (jSONObject.has("summary")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("summary");
                if (jSONObject3.has("title")) {
                    vVar.f = d0Var.e(jSONObject3.getJSONObject("title"));
                }
                if (jSONObject3.has("description")) {
                    vVar.g = d0Var.e(jSONObject3.getJSONObject("description"));
                }
            }
            if (jSONObject2 != null && jSONObject2.has(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT)) {
                vVar.h = d0Var.e(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_LIST)) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_LIST);
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_SELECTION_COLOR)) {
                    vVar.j = jSONObject4.getString(OTUXParamsKeys.OT_UX_SELECTION_COLOR);
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_NAV_ITEM)) {
                    vVar.k = d0Var.e(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_NAV_ITEM));
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_SDK_ITEM)) {
                    vVar.l = d0Var.e(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_SDK_ITEM));
                }
                if (jSONObject4.has("buttons")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("buttons");
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                        vVar.e = jSONObject5.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                    }
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
                        vVar.m = d0Var.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON));
                    }
                }
            }
        } else {
            vVar = null;
        }
        n nVar = this.b;
        nVar.getClass();
        v vVar2 = new v();
        JSONObject jSONObjectA3 = nVar.a();
        JSONObject jSONObject6 = jSONObjectA3.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST) ? jSONObjectA3.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST) : null;
        String str = "";
        if (jSONObjectA3.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject7 = jSONObjectA3.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString = jSONObject7.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject7.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                    strOptString2 = "";
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                strOptString2 = "";
            } else {
                strOptString2 = strOptString;
            }
            vVar2.a = strOptString2;
            String strOptString3 = jSONObject7.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            String strOptString4 = jSONObject7.optString("lineBreakColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                    strOptString3 = "";
                } else {
                    strOptString3 = strOptString4;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                strOptString3 = "";
            }
            vVar2.b = strOptString3;
        }
        if (jSONObjectA3.has("summary")) {
            JSONObject jSONObject8 = jSONObjectA3.getJSONObject("summary");
            if (jSONObject8.has("description")) {
                vVar2.g = n.a(jSONObject8.getJSONObject("description"), i, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
            }
        }
        if (jSONObjectA3.has("purposeListItem")) {
            JSONObject jSONObject9 = jSONObjectA3.getJSONObject("purposeListItem");
            b0 b0VarA = n.a(jSONObject9, i, "titleTextColor", "titleTextColorDark", "titleFontSize");
            vVar2.f = b0VarA;
            String strOptString5 = jSONObject9.optString("titleTextColor");
            String strOptString6 = jSONObject9.optString("titleTextColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString6)) {
                    strOptString5 = "";
                } else {
                    strOptString5 = strOptString6;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString5)) {
                strOptString5 = "";
            }
            vVar2.e = strOptString5;
            vVar2.k = b0VarA;
            vVar2.j = strOptString5;
            vVar2.l = b0VarA;
        }
        if (jSONObjectA3.has("buttons")) {
            JSONObject jSONObject10 = jSONObjectA3.getJSONObject("buttons");
            if (jSONObject10.has("savePreferencesButton")) {
                vVar2.m = new e().a(jSONObject10.getJSONObject("savePreferencesButton"), i);
            }
        }
        if (jSONObject6 != null && jSONObject6.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject11 = jSONObject6.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject11 != null && jSONObject11.has(C4Replicator.REPLICATOR_OPTION_FILTER)) {
                JSONObject jSONObject12 = jSONObject11.getJSONObject(C4Replicator.REPLICATOR_OPTION_FILTER);
                String strOptString7 = jSONObject12.optString("color");
                String strOptString8 = jSONObject12.optString("colorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString8)) {
                        strOptString7 = "";
                    } else {
                        strOptString7 = strOptString8;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString7)) {
                    strOptString7 = "";
                }
                vVar2.d = strOptString7;
                String strOptString9 = jSONObject12.optString("onColor");
                String strOptString10 = jSONObject12.optString("onColorDark");
                if (i == 11) {
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString10)) {
                        str = strOptString10;
                    }
                } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString9)) {
                    str = strOptString9;
                }
                vVar2.c = str;
            }
            if (jSONObject11 != null && jSONObject11.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                vVar2.i = n.e(jSONObject11.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR), i);
            }
            if (jSONObjectA3.has("purposeListItem")) {
                vVar2.h = n.d(jSONObjectA3.getJSONObject("purposeListItem"), i);
            }
        }
        this.d.getClass();
        if (vVar == null) {
            return vVar2;
        }
        String strA = f.a(vVar.a, vVar2.a);
        if (strA != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA)) {
            vVar.a = strA;
        }
        String strA2 = f.a(vVar.e, vVar2.e);
        if (strA2 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA2)) {
            vVar.e = strA2;
        }
        vVar.f = f.c(vVar.f, vVar2.f);
        vVar.g = f.c(vVar.g, vVar2.g);
        vVar.k = f.c(vVar.k, vVar2.k);
        vVar.m = f.b(vVar.m, vVar2.m);
        vVar.l = f.b(vVar.l, vVar2.l);
        String strA3 = f.a(vVar.j, vVar2.j);
        String strA4 = f.a(vVar.c, vVar2.c);
        Objects.requireNonNull(strA4);
        vVar.c = strA4;
        String strA5 = f.a(vVar.d, vVar2.d);
        Objects.requireNonNull(strA5);
        vVar.d = strA5;
        if (strA3 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA3)) {
            vVar.j = strA3;
        }
        vVar.i = f.a(vVar.i, vVar2.i);
        vVar.h = f.c(vVar.h, vVar2.h);
        return vVar;
    }

    public t a(int i) {
        t tVar;
        d0 d0Var = this.a;
        JSONObject jSONObjectA = d0Var.a();
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME);
        if (jSONObject != null) {
            tVar = new t();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                tVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                tVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                tVar.c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                tVar.d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                tVar.e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                tVar.g = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                l lVar = new l();
                lVar.a = String.valueOf(jSONObject.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC));
                tVar.A = lVar;
            }
            if (jSONObject.has("summary")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("summary");
                if (jSONObject2.has("title")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("title");
                    tVar.k = d0Var.e(jSONObject3);
                    tVar.s = d0Var.e(jSONObject3);
                    tVar.v = d0Var.e(jSONObject3);
                    tVar.m = d0Var.e(jSONObject3);
                }
                if (jSONObject2.has("description")) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject("description");
                    tVar.l = d0Var.e(jSONObject4);
                    tVar.r = d0Var.e(jSONObject4);
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_PURPOSE_TITLE)) {
                JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_PURPOSE_TITLE);
                tVar.t = d0Var.e(jSONObject5);
                tVar.n = d0Var.e(jSONObject5);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS)) {
                tVar.u = d0Var.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS));
            }
            if (jSONObject.has("buttons")) {
                JSONObject jSONObject6 = jSONObject.getJSONObject("buttons");
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                    String string = jSONObject6.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                    d dVar = new d();
                    dVar.e = string;
                    tVar.z = dVar;
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject7 = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    d dVar2 = tVar.z;
                    c cVarA = d0Var.a(jSONObject7);
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(cVarA.b)) {
                        cVarA.h = "true";
                        dVar2.f = cVarA;
                        tVar.z = dVar2;
                    }
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    tVar.C = jSONObject6.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    tVar.w = d0Var.a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    tVar.x = d0Var.a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE)) {
                    tVar.y = d0Var.a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject8 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    tVar.D = d0Var.c(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                }
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    tVar.E = d0Var.c(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
            }
        } else {
            tVar = null;
        }
        t tVarA = this.b.a(i);
        f fVar = this.d;
        r rVarB = this.a.b();
        fVar.getClass();
        if (tVar == null) {
            if (rVarB != null && !com.onetrust.otpublishers.headless.Internal.b.c(rVarB.b)) {
                String str = rVarB.b;
                if (tVarA == null) {
                    return null;
                }
                k kVar = tVarA.D;
                b0 b0Var = kVar.a;
                b0Var.c = str;
                kVar.a = b0Var;
                tVarA.D = kVar;
            }
            return tVarA;
        }
        if (tVarA != null) {
            String strA = f.a(tVar.a, tVarA.a);
            if (strA != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA)) {
                tVar.a = strA;
            }
            String strA2 = f.a(tVar.h, tVarA.h);
            if (strA2 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA2)) {
                tVar.h = strA2;
            }
            String strA3 = f.a(tVar.g, tVarA.g);
            if (strA3 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA3)) {
                tVar.g = strA3;
            }
            tVar.i = tVarA.i;
            tVar.k = f.c(tVar.k, tVarA.k);
            tVar.m = f.c(tVar.m, tVarA.m);
            tVar.q = f.c(tVar.q, tVarA.q);
            tVar.o = f.c(tVar.o, tVarA.o);
            tVar.p = f.c(tVar.p, tVarA.p);
            tVar.K = f.a(tVar.K, tVarA.K);
            tVar.l = f.c(tVar.l, tVarA.l);
            tVar.r = f.c(tVar.r, tVarA.r);
            tVar.s = f.c(tVar.s, tVarA.s);
            tVar.v = f.c(tVar.v, tVarA.v);
            tVar.n = f.c(tVar.n, tVarA.n);
            tVar.I = f.a(tVar.I, tVarA.I);
            tVar.J = f.a(tVar.J, tVarA.J);
            k kVarA = f.a(tVar.D, tVarA.D, rVarB);
            kVarA.d = tVarA.D.d;
            tVar.D = kVarA;
            tVar.E = f.a(tVar.E, tVarA.E);
            k kVarA2 = f.a(tVar.F, tVarA.F);
            b0 b0Var2 = tVarA.F.a;
            String str2 = b0Var2.e;
            if (str2 != null) {
                kVarA2.a.e = str2;
            }
            kVarA2.a.f = b0Var2.f;
            tVar.F = kVarA2;
            tVar.j = tVarA.j;
            tVar.w = f.b(tVar.w, tVarA.w);
            tVar.x = f.b(tVar.x, tVarA.x);
            tVar.y = f.b(tVar.y, tVarA.y);
            tVar.z = f.a(tVar.z, tVarA.z);
            b0 b0VarB = f.b(tVar.u, tVarA.u);
            if (!com.onetrust.otpublishers.headless.Internal.b.c(tVarA.u.e)) {
                b0VarB.e = tVarA.u.e;
            }
            tVar.u = b0VarB;
            tVar.t = f.b(tVar.t, tVarA.t);
            tVar.A = f.a(tVar.A, tVarA.A);
            String strA4 = f.a(tVar.c, tVarA.c);
            if (strA4 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA4)) {
                tVar.c = strA4;
            }
            String strA5 = f.a(tVar.d, tVarA.d);
            if (strA5 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA5)) {
                tVar.d = strA5;
            }
            String strA6 = f.a(tVar.b, tVarA.b);
            if (strA6 != null && !com.onetrust.otpublishers.headless.Internal.b.c(strA6)) {
                tVar.b = strA6;
            }
        }
        return tVar;
    }
}
