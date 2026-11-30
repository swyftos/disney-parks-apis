package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.couchbase.lite.internal.core.C4Replicator;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class n {
    public final int a;
    public JSONObject b;
    public Context c;

    public n(Context context) {
        JSONObject jSONObject;
        this.c = context;
        try {
            String string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e.getMessage());
        }
        this.b = jSONObject;
        this.a = 22;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public static b0 a(JSONObject jSONObject, int i, String str, String str2, String str3) {
        b0 b0Var = new b0();
        String strOptString = jSONObject.optString(str);
        String strOptString2 = jSONObject.optString(str2);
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
        i iVar = new i();
        if (jSONObject.has(str3)) {
            iVar.b = jSONObject.getString(str3);
        }
        b0Var.a = iVar;
        return b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    public static b0 c(JSONObject jSONObject, int i) {
        b0 b0Var = new b0();
        if (jSONObject.has("titleTextAlign")) {
            b0Var.b = com.onetrust.otpublishers.headless.UI.Helper.f.a(jSONObject.getString("titleTextAlign"));
        }
        if (jSONObject.has(AlertTestTags.TITLE_TEXT)) {
            b0Var.e = jSONObject.getString(AlertTestTags.TITLE_TEXT);
        }
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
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
        i iVar = new i();
        if (jSONObject.has("titleFontSize")) {
            iVar.b = jSONObject.getString("titleFontSize");
        }
        b0Var.a = iVar;
        return b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public static b0 d(JSONObject jSONObject, int i) {
        b0 b0Var = new b0();
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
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
        if (jSONObject.has("titleShow")) {
            b0Var.d = jSONObject.getString("titleShow");
        }
        i iVar = new i();
        if (jSONObject.has("titleFontSize")) {
            iVar.b = jSONObject.getString("titleFontSize");
        }
        b0Var.a = iVar;
        return b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    public static a0 e(JSONObject jSONObject, int i) {
        a0 a0Var = new a0();
        String str = "";
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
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
            a0Var.b = strOptString;
            a0Var.c = strOptString;
            a0Var.d = strOptString;
            a0Var.f = strOptString;
        }
        if (jSONObject.has("backgroundColorDark")) {
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString4 = jSONObject.optString("backgroundColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                str = strOptString3;
            }
            a0Var.a = str;
        }
        return a0Var;
    }

    public JSONObject a() {
        return this.b.has("preferenceCenterData") ? this.b.getJSONObject("preferenceCenterData") : new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f6  */
    public q b() {
        JSONObject jSONObject = this.b.has("bannerData") ? this.b.getJSONObject("bannerData") : null;
        if (jSONObject == null) {
            return null;
        }
        q qVar = new q();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject2.has("layoutHeight")) {
                qVar.b = jSONObject2.getString("layoutHeight");
            }
            int i = this.a;
            String strOptString = jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject2.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                strOptString = "";
            }
            qVar.a = strOptString;
        }
        if (jSONObject.has("logo")) {
            qVar.n = a(jSONObject.getJSONObject("logo"));
        }
        if (jSONObject.has("summary")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("summary");
            if (jSONObject3.has("title")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("title");
                qVar.c = new e().a(jSONObject4, this.a, true, null);
                int i2 = this.a;
                b0 b0Var = new b0();
                if (jSONObject4.has("textAlign")) {
                    b0Var.b = com.onetrust.otpublishers.headless.UI.Helper.f.a(jSONObject4.getString("textAlign"));
                }
                String strOptString3 = jSONObject4.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString4 = jSONObject4.optString("textColorDark");
                if (i2 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                        strOptString3 = "";
                    } else {
                        strOptString3 = strOptString4;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                    strOptString3 = "";
                }
                b0Var.c = strOptString3;
                b0Var.a = e.a(jSONObject4);
                if (jSONObject3.has("dpdTitle")) {
                    b0Var.e = jSONObject3.getJSONObject("dpdTitle").optString("text");
                }
                qVar.d = b0Var;
            }
            if (jSONObject3.has("description")) {
                JSONObject jSONObject5 = jSONObject3.getJSONObject("description");
                qVar.e = new e().a(jSONObject5, this.a, true, this.c);
                int i3 = this.a;
                b0 b0Var2 = new b0();
                if (jSONObject5.has("textAlign")) {
                    b0Var2.b = com.onetrust.otpublishers.headless.UI.Helper.f.a(jSONObject5.getString("textAlign"));
                }
                String strOptString5 = jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString6 = jSONObject5.optString("textColorDark");
                if (i3 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString6)) {
                        strOptString5 = "";
                    } else {
                        strOptString5 = strOptString6;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString5)) {
                    strOptString5 = "";
                }
                b0Var2.c = strOptString5;
                b0Var2.a = e.a(jSONObject5);
                if (jSONObject3.has("dpdDescription")) {
                    b0Var2.e = jSONObject3.getJSONObject("dpdDescription").optString("text");
                }
                qVar.f = b0Var2;
            }
            if (jSONObject3.has("additionalDescription")) {
                qVar.g = new e().a(jSONObject3.getJSONObject("additionalDescription"), this.a, true, null);
            }
        }
        if (jSONObject.has("buttons")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("buttons");
            if (jSONObject6.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                qVar.i = new e().a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), this.a);
            }
            if (jSONObject6.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                qVar.j = new e().a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), this.a);
            }
            if (jSONObject6.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                JSONObject jSONObject7 = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                c cVarA = new e().a(jSONObject7, this.a);
                if (jSONObject7.has("showAsLink")) {
                    String.valueOf(jSONObject7.getBoolean("showAsLink"));
                }
                int i4 = this.a;
                String strOptString7 = jSONObject7.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString8 = jSONObject7.optString("textColorDark");
                if (i4 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString8)) {
                        strOptString7 = "";
                    } else {
                        strOptString7 = strOptString8;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString7)) {
                    strOptString7 = "";
                }
                cVarA.d = strOptString7;
                qVar.k = cVarA;
            }
            if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                qVar.h = b(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON), this.a);
            }
            if (jSONObject6.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                JSONObject jSONObject8 = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                k kVarA = a(jSONObject8, this.a, true);
                String strOptString9 = jSONObject8.optString("textNonIAB", "");
                String strOptString10 = jSONObject8.optString("text", "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString9)) {
                    strOptString9 = strOptString10;
                }
                kVarA.a.e = strOptString9;
                qVar.m = kVarA;
            }
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject9 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject9.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                k kVarA2 = a(jSONObject9.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK), this.a, true);
                qVar.l = kVarA2;
                qVar.m.a.b = kVarA2.a.b;
            }
        }
        return qVar;
    }

    public n(Context context, int i) {
        JSONObject jSONObject;
        this.c = context;
        try {
            String string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e.getMessage());
        }
        this.b = jSONObject;
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    public static b0 a(JSONObject jSONObject, int i) {
        b0 b0Var = new b0();
        String strOptString = jSONObject.optString("alwaysActiveLabelColor");
        String strOptString2 = jSONObject.optString("alwaysActiveLabelColorDark");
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
        if (jSONObject.has("alwaysActiveLabelText")) {
            b0Var.e = jSONObject.getString("alwaysActiveLabelText");
        }
        i iVar = new i();
        if (jSONObject.has("alwaysActiveLabelFontSize")) {
            iVar.b = jSONObject.getString("alwaysActiveLabelFontSize");
        }
        b0Var.a = iVar;
        return b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public static b0 a(JSONObject jSONObject, JSONObject jSONObject2, int i, String str) {
        b0 b0Var = new b0();
        if (jSONObject.has("titleTextAlign")) {
            b0Var.b = com.onetrust.otpublishers.headless.UI.Helper.f.a(jSONObject.getString("titleTextAlign"));
        }
        if (jSONObject2.has(str)) {
            b0Var.e = jSONObject2.getString(str);
        }
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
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
        i iVar = new i();
        if (jSONObject.has("titleFontSize")) {
            iVar.b = jSONObject.getString("titleFontSize");
        }
        b0Var.a = iVar;
        return b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    public static b0 a(JSONObject jSONObject, int i, String str) {
        b0 b0Var = new b0();
        if (jSONObject.has("titleTextAlign")) {
            b0Var.b = com.onetrust.otpublishers.headless.UI.Helper.f.a(jSONObject.getString("titleTextAlign"));
        }
        b0Var.e = str;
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
        i iVar = new i();
        if (jSONObject.has("titleFontSize")) {
            iVar.b = jSONObject.getString("titleFontSize");
        }
        b0Var.a = iVar;
        return b0Var;
    }

    public static k a(JSONObject jSONObject, int i, boolean z) {
        k kVar = new k();
        if (jSONObject.has("url")) {
            kVar.b = jSONObject.getString("url");
        }
        if (jSONObject.has("show")) {
            kVar.d = String.valueOf(jSONObject.getBoolean("show"));
        }
        kVar.a = new e().a(jSONObject, i, z, null);
        return kVar;
    }

    public static l a(JSONObject jSONObject) {
        l lVar = new l();
        if (jSONObject.has("show")) {
            lVar.a = jSONObject.getString("show");
        }
        if (jSONObject.has("url")) {
            lVar.b = jSONObject.getString("url");
        }
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:67:0x0123  */
    public t a(int i) {
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar3;
        boolean z2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar4;
        String str;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar5;
        b0 b0Var;
        String strValueOf;
        b0 b0Var2;
        String string;
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null) {
            return null;
        }
        t tVar = new t();
        String str2 = "";
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                strOptString = "";
            }
            tVar.a = strOptString;
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                tVar.f = jSONObject.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC);
            }
            if (jSONObject.has("showOTLogo")) {
                tVar.i = jSONObject.getBoolean("showOTLogo");
            }
            if (jSONObject.has("sdkLevelOptOutShow")) {
                tVar.h = jSONObject.getBoolean("sdkLevelOptOutShow") ? "true" : "false";
            }
            if (jSONObject.has("sdkListManageServicesLabel")) {
                tVar.v.e = jSONObject.getString("sdkListManageServicesLabel");
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(tVar.v.e)) {
                tVar.v.e = "";
            }
            if (jSONObject.has("sdkListLabel")) {
                b0Var2 = tVar.F.a;
                string = jSONObject.getString("sdkListLabel");
            } else {
                b0Var2 = tVar.F.a;
                string = "SDKs List";
            }
            b0Var2.e = string;
            tVar.j = false;
            if (jSONObject.has("sdkListShow")) {
                tVar.j = jSONObject.getBoolean("sdkListShow");
            }
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            String strOptString4 = jSONObject.optString("lineBreakColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                    strOptString3 = "";
                } else {
                    strOptString3 = strOptString4;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                strOptString3 = "";
            }
            tVar.b = strOptString3;
            String strOptString5 = jSONObject.optString("toggleActiveColor");
            String strOptString6 = jSONObject.optString("toggleActiveColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString6)) {
                    strOptString5 = "";
                } else {
                    strOptString5 = strOptString6;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString5)) {
                strOptString5 = "";
            }
            tVar.c = strOptString5;
            String strOptString7 = jSONObject.optString("toggleInactiveColor");
            String strOptString8 = jSONObject.optString("toggleInactiveColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString8)) {
                    strOptString7 = "";
                } else {
                    strOptString7 = strOptString8;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString7)) {
                strOptString7 = "";
            }
            tVar.d = strOptString7;
        }
        if (jSONObjectA.has("logo")) {
            tVar.A = a(jSONObjectA.getJSONObject("logo"));
        }
        if (jSONObjectA.has("summary")) {
            JSONObject jSONObject2 = jSONObjectA.getJSONObject("summary");
            if (jSONObject2.has("title")) {
                tVar.k = new e().a(jSONObject2.getJSONObject("title"), i, true, null);
            }
            if (jSONObject2.has("description")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("description");
                tVar.l = new e().a(jSONObject3, i, true, null);
                k kVar = new k();
                kVar.a = new e().a(jSONObject3, i, false, null);
                tVar.E = kVar;
            }
        }
        if (jSONObjectA.has("buttons")) {
            JSONObject jSONObject4 = jSONObjectA.getJSONObject("buttons");
            if (jSONObject4.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                tVar.w = new e().a(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), i);
            }
            if (jSONObject4.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                tVar.x = new e().a(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), i);
            }
            if (jSONObject4.has("savePreferencesButton")) {
                tVar.y = new e().a(jSONObject4.getJSONObject("savePreferencesButton"), i);
            }
            if (jSONObject4.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                tVar.z = b(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON), i);
            }
        }
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject5 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject5.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                tVar.D = a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK), i, true);
            }
        }
        if (jSONObjectA.has("purposeListItem")) {
            JSONObject jSONObject6 = jSONObjectA.getJSONObject("purposeListItem");
            tVar.u = a(jSONObject6, i);
            b0 b0VarD = d(jSONObject6, i);
            tVar.t = b0VarD;
            String str3 = b0VarD.c;
            if (str3 != null) {
                tVar.g = str3;
            }
        }
        if (jSONObjectA.has("purposeList")) {
            JSONObject jSONObject7 = jSONObjectA.getJSONObject("purposeList");
            tVar.s = c(jSONObject7, i);
            String str4 = tVar.v.e;
            b0 b0VarC = c(jSONObject7, i);
            tVar.v = b0VarC;
            b0VarC.d = String.valueOf(true);
            b0 b0Var3 = tVar.v;
            Objects.requireNonNull(str4);
            b0Var3.e = str4;
            k kVar2 = tVar.F;
            String str5 = kVar2.a.e;
            b0 b0VarC2 = c(jSONObject7, i);
            kVar2.a = b0VarC2;
            Objects.requireNonNull(str5);
            b0VarC2.e = str5;
            k kVar3 = tVar.E;
            String str6 = kVar3.a.e;
            b0 b0VarC3 = c(jSONObject7, i);
            kVar3.a = b0VarC3;
            b0VarC3.e = str6;
            if (tVar.j) {
                kVar2.d = String.valueOf(true);
                b0Var = kVar2.a;
                b0Var.f = 0;
                strValueOf = String.valueOf(true);
            } else {
                kVar2.d = String.valueOf(false);
                b0Var = kVar2.a;
                b0Var.f = 8;
                strValueOf = String.valueOf(false);
            }
            b0Var.d = strValueOf;
        }
        if (jSONObjectA.has("dsIdDetails")) {
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("dsIdDetails");
            if (jSONObjectOptJSONObject.has("show") && jSONObjectOptJSONObject.optBoolean("show")) {
                tVar.I = Boolean.toString(jSONObjectOptJSONObject.optBoolean("show"));
                tVar.m = a(jSONObjectA.getJSONObject("purposeList"), jSONObjectOptJSONObject, i, AlertTestTags.TITLE_TEXT);
                if (jSONObjectOptJSONObject.has("showDescription") && jSONObjectOptJSONObject.optBoolean("showDescription")) {
                    tVar.J = Boolean.toString(jSONObjectOptJSONObject.optBoolean("showDescription"));
                    tVar.r = a(jSONObjectA.getJSONObject("purposeListItem"), jSONObjectOptJSONObject, i, "descriptionText");
                }
                if (jSONObjectOptJSONObject.has("showTimestamp") && jSONObjectOptJSONObject.optBoolean("showTimestamp")) {
                    tVar.K = Boolean.toString(jSONObjectOptJSONObject.optBoolean("showTimestamp"));
                    tVar.K = jSONObjectOptJSONObject.optString("showTimestamp");
                    if (jSONObjectOptJSONObject.has("notYetConsentedText")) {
                        tVar.q = a(jSONObjectA.getJSONObject("purposeList"), jSONObjectOptJSONObject, i, "notYetConsentedText");
                    }
                    if (jSONObjectOptJSONObject.has("timestampTitleText")) {
                        tVar.o = a(jSONObjectA.getJSONObject("purposeList"), jSONObjectOptJSONObject, i, "timestampTitleText");
                    }
                    JSONObject jSONObject8 = jSONObjectA.getJSONObject("summary").getJSONObject("description");
                    Context context = this.c;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    Boolean bool = Boolean.FALSE;
                    if (com.onetrust.otpublishers.headless.Internal.Helper.u.a(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        fVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                    } else {
                        z3 = false;
                        fVar4 = null;
                    }
                    if (z3) {
                        sharedPreferences = fVar4;
                    }
                    String string2 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                    if ((com.onetrust.otpublishers.headless.Internal.b.c(string2) ? 0L : Long.parseLong(string2)) != 0) {
                        Context context2 = this.c;
                        SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        if (com.onetrust.otpublishers.headless.Internal.Helper.u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                            fVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                        } else {
                            z4 = false;
                            fVar5 = null;
                        }
                        if (z4) {
                            sharedPreferences3 = fVar5;
                        }
                        String string3 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                        long j = com.onetrust.otpublishers.headless.Internal.b.c(string3) ? 0L : Long.parseLong(string3);
                        TimeZone timeZone = TimeZone.getDefault();
                        SimpleDateFormat simpleDateFormatH = com.onetrust.otpublishers.headless.Internal.b.h("yyyy-MM-dd HH:mm:ss");
                        simpleDateFormatH.setTimeZone(timeZone);
                        Date date = new Date();
                        date.setTime(j);
                        str = simpleDateFormatH.format(date);
                    } else {
                        str = "";
                    }
                    tVar.p = a(jSONObject8, i, str);
                }
                JSONObject jSONObject9 = jSONObjectA.getJSONObject("summary").getJSONObject("description");
                Context context3 = this.c;
                SharedPreferences sharedPreferences4 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                SharedPreferences sharedPreferences5 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                Boolean bool2 = Boolean.FALSE;
                if (com.onetrust.otpublishers.headless.Internal.Helper.u.a(sharedPreferences5.getString("OT_ENABLE_MULTI_PROFILE", bool2.toString()), false)) {
                    fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    fVar = null;
                }
                if (z) {
                    sharedPreferences4 = fVar;
                }
                String string4 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string4 == null) {
                    string4 = "";
                }
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                    Context context4 = this.c;
                    SharedPreferences sharedPreferences6 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (com.onetrust.otpublishers.headless.Internal.Helper.u.a(context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool2.toString()), false)) {
                        fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context4, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                    } else {
                        fVar3 = null;
                        z2 = false;
                    }
                    if (z2) {
                        sharedPreferences6 = fVar3;
                    }
                    String string5 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string5 != null) {
                        str2 = string5;
                    }
                } else {
                    SharedPreferences sharedPreferences7 = this.c.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    String string6 = sharedPreferences7.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                        string6 = UUID.randomUUID().toString();
                        sharedPreferences7.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string6).apply();
                    }
                    Context context5 = this.c;
                    boolean z5 = false;
                    SharedPreferences sharedPreferences8 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (com.onetrust.otpublishers.headless.Internal.Helper.u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context5, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool2.toString()), false)) {
                        fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context5, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z5 = true;
                    } else {
                        fVar2 = null;
                    }
                    (z5 ? fVar2 : sharedPreferences8).edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", string6).apply();
                    if (z5) {
                        sharedPreferences8 = fVar2;
                    }
                    sharedPreferences8.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                    str2 = string6;
                }
                tVar.n = a(jSONObject9, i, str2);
                if (jSONObjectOptJSONObject.has("showDividerBar")) {
                    tVar.L = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                }
            }
        }
        return tVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    public static d b(JSONObject jSONObject, int i) {
        d dVar = new d();
        if (jSONObject.has("show")) {
            dVar.d = jSONObject.getString("show");
        }
        if (jSONObject.has("showText")) {
            dVar.c = jSONObject.getString("showText");
        }
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString2 = jSONObject.optString("textColorDark");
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
        dVar.a = strOptString;
        dVar.e = strOptString;
        c cVar = new c();
        String strOptString3 = jSONObject.optString("color");
        String strOptString4 = jSONObject.optString("colorDark");
        if (i == 11) {
            if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                str = strOptString4;
            }
        } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
            str = strOptString3;
        }
        cVar.b = str;
        i iVar = new i();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            iVar.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        cVar.a = iVar;
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
            cVar.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        if (jSONObject.has("showAsLink")) {
            cVar.h = String.valueOf(!jSONObject.getBoolean("showAsLink"));
        }
        if (jSONObject.has("text")) {
            cVar.g = jSONObject.getString("text");
        }
        dVar.f = cVar;
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:122:0x020d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0236  */
    /* JADX WARN: Code duplicated, block: B:146:0x0277  */
    /* JADX WARN: Code duplicated, block: B:160:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:169:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0144  */
    /* JADX WARN: Code duplicated, block: B:94:0x018c  */
    public z b(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        z zVar = new z();
        JSONObject jSONObjectA = a();
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject2.has("pageHeaderTitle")) {
                jSONObject2.getString("pageHeaderTitle");
            }
            if (jSONObject2.has("allowAllConsentText")) {
                jSONObject2.getString("allowAllConsentText");
            }
            if (jSONObject2.has(C4Replicator.REPLICATOR_OPTION_FILTER)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(C4Replicator.REPLICATOR_OPTION_FILTER);
                if (jSONObject3.has("onColor")) {
                    String strOptString = jSONObject3.optString("onColor");
                    String strOptString2 = jSONObject2.optString("onColorDark");
                    if (i == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                            strOptString = "";
                        } else {
                            strOptString = strOptString2;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                        strOptString = "";
                    }
                    zVar.f = strOptString;
                }
                if (jSONObject3.has("color")) {
                    String strOptString3 = jSONObject3.optString("color");
                    String strOptString4 = jSONObject2.optString("colorDark");
                    if (i == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                            strOptString3 = "";
                        } else {
                            strOptString3 = strOptString4;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                        strOptString3 = "";
                    }
                    zVar.g = strOptString3;
                }
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                zVar.n = e(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR), i);
            }
        }
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject4 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject4.has("toggleActiveColor")) {
                String strOptString5 = jSONObject4.optString("toggleActiveColor");
                str = "";
                String strOptString6 = jSONObject4.optString("toggleActiveColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString6)) {
                        strOptString5 = str;
                    } else {
                        strOptString5 = strOptString6;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString5)) {
                    strOptString5 = str;
                }
                zVar.c = strOptString5;
            } else {
                str = "";
            }
            if (jSONObject4.has("toggleInactiveColor")) {
                String strOptString7 = jSONObject4.optString("toggleInactiveColor");
                String strOptString8 = jSONObject4.optString("toggleInactiveColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString8)) {
                        str4 = str;
                    } else {
                        str4 = strOptString8;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString7)) {
                    str4 = str;
                } else {
                    str4 = strOptString7;
                }
                zVar.d = str4;
            }
            String strOptString9 = jSONObject4.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString10 = jSONObject4.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString10)) {
                    strOptString9 = str;
                } else {
                    strOptString9 = strOptString10;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString9)) {
                strOptString9 = str;
            }
            zVar.a = strOptString9;
            if (jSONObjectA.has("purposeListItem")) {
                JSONObject jSONObject5 = jSONObjectA.getJSONObject("purposeListItem");
                zVar.k = d(jSONObject5, i);
                zVar.l = d(jSONObject5, i);
                u uVar = new u();
                JSONObject jSONObject6 = jSONObjectA.getJSONObject("purposeListItem");
                b0 b0Var = new b0();
                String strOptString11 = jSONObject6.optString("titleTextColor");
                String strOptString12 = jSONObject6.optString("titleTextColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString12)) {
                        str3 = str;
                    } else {
                        str3 = strOptString12;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString11)) {
                    str3 = str;
                } else {
                    str3 = strOptString11;
                }
                b0Var.c = str3;
                uVar.a = b0Var;
                zVar.r = uVar;
                String strOptString13 = jSONObject5.optString("titleTextColor");
                String strOptString14 = jSONObject5.optString("titleTextColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString14)) {
                        strOptString13 = str;
                    } else {
                        strOptString13 = strOptString14;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString13)) {
                    strOptString13 = str;
                }
                zVar.q = strOptString13;
            }
        } else {
            str = "";
        }
        if (jSONObjectA.has("buttons")) {
            JSONObject jSONObject7 = jSONObjectA.getJSONObject("buttons");
            if (jSONObject7.has("savePreferencesButton") && jSONObject7.has("savePreferencesButton")) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject("savePreferencesButton");
                zVar.o = new e().a(jSONObject8, i);
                zVar.p = new e().a(jSONObject8, i);
                String strOptString15 = jSONObject8.optString("color");
                String strOptString16 = jSONObject8.optString("colorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString16)) {
                        strOptString15 = str;
                    } else {
                        strOptString15 = strOptString16;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString15)) {
                    strOptString15 = str;
                }
                zVar.h = strOptString15;
            }
        }
        if (jSONObjectA.has("purposeListItem")) {
            JSONObject jSONObject9 = jSONObjectA.getJSONObject("purposeListItem");
            String strOptString17 = jSONObject9.optString("titleTextColor");
            String strOptString18 = jSONObject9.optString("titleTextColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString18)) {
                    strOptString17 = str;
                } else {
                    strOptString17 = strOptString18;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString17)) {
                strOptString17 = str;
            }
            zVar.h = strOptString17;
            zVar.k = d(jSONObject9, i);
            zVar.m = d(jSONObject9, i);
            zVar.j = d(jSONObject9, i);
            zVar.i = strOptString17;
        }
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject10 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString19 = jSONObject10.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            String strOptString20 = jSONObject10.optString("lineBreakColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString20)) {
                    strOptString19 = str;
                } else {
                    strOptString19 = strOptString20;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString19)) {
                strOptString19 = str;
            }
            zVar.b = strOptString19;
        }
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject11 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject11.has(C4Replicator.REPLICATOR_OPTION_FILTER)) {
                JSONObject jSONObject12 = jSONObject11.getJSONObject(C4Replicator.REPLICATOR_OPTION_FILTER);
                String strOptString21 = jSONObject12.optString("color");
                String strOptString22 = jSONObject12.optString("colorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString22)) {
                        strOptString21 = str;
                    } else {
                        strOptString21 = strOptString22;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString21)) {
                    strOptString21 = str;
                }
                zVar.g = strOptString21;
                String strOptString23 = jSONObject12.optString("onColor");
                String strOptString24 = jSONObject12.optString("onColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString24)) {
                        str2 = str;
                    } else {
                        str2 = strOptString24;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString23)) {
                    str2 = str;
                } else {
                    str2 = strOptString23;
                }
                zVar.f = str2;
            }
        }
        return zVar;
    }
}
