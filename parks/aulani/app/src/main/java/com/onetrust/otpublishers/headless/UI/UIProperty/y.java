package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class y {
    public final E a;
    public final o b;
    public final D c;
    public final f d;
    public final C0200a e;
    public final C0201b f;
    public final Context g;

    public y(Context context) {
        this.g = context;
        this.a = new E(context);
        this.b = new o(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new f();
        this.c = new D();
        this.e = new C0200a(context);
        this.f = new C0201b(context);
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a a(int i, Context context, JSONObject jSONObject) {
        u uVarD = this.a.d();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = new com.onetrust.otpublishers.headless.cmp.e(i, context).a(jSONObject, true);
        u uVar = aVarA.k;
        f fVar = this.d;
        s sVarB = this.a.b();
        fVar.getClass();
        u uVarA = f.a(uVarD, uVar, sVarB);
        Intrinsics.checkNotNullParameter(uVarA, "<set-?>");
        aVarA.k = uVarA;
        return aVarA;
    }

    public final s b() {
        return this.a.b();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    public final t c() throws JSONException {
        t tVarC = this.a.c();
        o oVar = this.b;
        oVar.getClass();
        t tVar = new t();
        JSONObject jSONObjectA = oVar.a();
        int i = oVar.a;
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject.optString("backgroundColorDark");
            String str = "";
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                strOptString = "";
            }
            tVar.a = strOptString;
            String strOptString3 = jSONObject.optString("toggleActiveColor");
            String strOptString4 = jSONObject.optString("toggleActiveColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                    strOptString3 = "";
                } else {
                    strOptString3 = strOptString4;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                strOptString3 = "";
            }
            tVar.c = strOptString3;
            String strOptString5 = jSONObject.optString("toggleInactiveColor");
            String strOptString6 = jSONObject.optString("toggleInactiveColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString6)) {
                    str = strOptString6;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                str = strOptString5;
            }
            tVar.d = str;
        }
        if (jSONObjectA.has("purposeListItem")) {
            C cA = o.a(jSONObjectA.getJSONObject("purposeListItem"), oVar.a, "titleTextColor", "titleTextColorDark", "titleFontSize");
            if (jSONObjectA.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                JSONObject jSONObject2 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObject2.has("title")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("title");
                    if (jSONObject3.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                        String string = jSONObject3.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                            i iVar = cA.a;
                            iVar.b = string;
                            cA.a = iVar;
                        }
                    }
                }
            }
            tVar.k = cA;
        }
        if (jSONObjectA.has("purposeListItem")) {
            JSONObject jSONObject4 = jSONObjectA.getJSONObject("purposeListItem");
            tVar.l = o.a(jSONObject4, oVar.a, "titleTextColor", "titleTextColorDark", "titleFontSize");
            tVar.p = o.a(jSONObject4, oVar.a);
        }
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject5 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject5.has("description")) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("description");
                C cA2 = o.a(jSONObject6, oVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                C cA3 = o.a(jSONObject6, oVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                C cA4 = o.a(jSONObject6, oVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                tVar.m = cA2;
                tVar.n = cA3;
                tVar.o = cA4;
                tVar.f = cA2.c;
            }
        }
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject7 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
                l lVarA = o.a(jSONObject8, oVar.a, false);
                l lVarA2 = o.a(jSONObject8, oVar.a, false);
                l lVarA3 = o.a(jSONObject8, oVar.a, false);
                tVar.q = lVarA;
                tVar.r = lVarA2;
                tVar.s = lVarA3;
            }
        }
        f fVar = this.d;
        s sVarB = this.a.b();
        fVar.getClass();
        return f.a(tVarC, tVar, sVarB);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00b6  */
    public final z d() throws JSONException {
        JSONObject jSONObject;
        z zVarF = this.a.f();
        o oVar = this.b;
        oVar.getClass();
        z zVar = new z();
        JSONObject jSONObjectA = oVar.a();
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            zVar.a = g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), oVar.a, jSONObject2.optString("backgroundColorDark"));
            String strA = g.a(jSONObject2.optString("toggleActiveColor"), oVar.a, jSONObject2.optString("toggleActiveColorDark"));
            String strA2 = g.a(jSONObject2.optString("toggleInactiveColor"), oVar.a, jSONObject2.optString("toggleInactiveColorDark"));
            zVar.b = strA;
            zVar.c = strA2;
        }
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject3 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject3.has("description")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("description");
                C cA = o.a(jSONObject4, oVar.a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                zVar.g = cA;
                zVar.f = cA;
                zVar.h = cA;
                zVar.i = cA;
                zVar.k = g.a(jSONObject4.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), oVar.a, jSONObject4.optString("textColorDark"));
            }
        }
        JSONObject jSONObject5 = null;
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject6 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject6.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                jSONObject = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
            } else {
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            zVar.j = o.a(jSONObject, oVar.a, false);
        }
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject7 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject7.has("title")) {
                jSONObject5 = jSONObject7.getJSONObject("title");
            }
        }
        C c = new C();
        if (jSONObject5 != null) {
            c.a = o.a(OTUXParamsKeys.OT_UX_FONT_SIZE, jSONObject5);
        }
        if (jSONObjectA.has("purposeListItem")) {
            JSONObject jSONObject8 = jSONObjectA.getJSONObject("purposeListItem");
            c.c = g.a(jSONObject8.optString("titleTextColor"), oVar.a, jSONObject8.optString("titleTextColorDark"));
        }
        zVar.e = c;
        f fVar = this.d;
        s sVarB = this.a.b();
        fVar.getClass();
        return f.a(zVarF, zVar, sVarB);
    }

    public y(int i, Context context) {
        this.a = new E(context);
        this.b = new o(i, context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new f();
        this.c = new D();
    }

    public final A a(int i, JSONObject jSONObject, JSONObject jSONObject2) {
        A aG = this.a.g();
        A a = new com.onetrust.otpublishers.headless.cmp.c(i, this.g).a(jSONObject, jSONObject2, true);
        this.d.getClass();
        return f.a(aG, a);
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c a(int i, Context context) {
        z zVarF = this.a.f();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarA = new com.onetrust.otpublishers.headless.cmp.e(i, context).a();
        if (cVarA != null) {
            z zVar = cVarA.C;
            f fVar = this.d;
            s sVarB = this.a.b();
            fVar.getClass();
            cVarA.C = f.a(zVarF, zVar, sVarB);
        }
        return cVarA;
    }

    public final w a(int i) throws JSONException {
        w wVarE = this.a.e();
        o oVar = this.b;
        oVar.getClass();
        w wVar = new w();
        JSONObject jSONObjectA = oVar.a();
        JSONObject jSONObject = jSONObjectA.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST) ? jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST) : null;
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            wVar.a = g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), i, jSONObject2.optString("backgroundColorDark"));
            wVar.b = g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), i, jSONObject2.optString("lineBreakColorDark"));
        }
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject3 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject3.has("description")) {
                wVar.l = o.a(jSONObject3.getJSONObject("description"), i, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
            }
        }
        if (jSONObjectA.has("purposeListItem")) {
            JSONObject jSONObject4 = jSONObjectA.getJSONObject("purposeListItem");
            C cA = o.a(jSONObject4, i, "titleTextColor", "titleTextColorDark", "titleFontSize");
            wVar.k = cA;
            String strA = g.a(jSONObject4.optString("titleTextColor"), i, jSONObject4.optString("titleTextColorDark"));
            wVar.e = strA;
            wVar.p = cA;
            wVar.o = strA;
            wVar.q = cA;
        }
        if (jSONObjectA.has("buttons")) {
            JSONObject jSONObject5 = jSONObjectA.getJSONObject("buttons");
            if (jSONObject5.has("savePreferencesButton")) {
                wVar.r = C0204e.a(jSONObject5.getJSONObject("savePreferencesButton"), i);
            }
        }
        if (jSONObject != null && jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject6 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject6 != null && jSONObject6.has("filter")) {
                JSONObject jSONObject7 = jSONObject6.getJSONObject("filter");
                wVar.d = g.a(jSONObject7.optString("color"), i, jSONObject7.optString("colorDark"));
                wVar.c = g.a(jSONObject7.optString("onColor"), i, jSONObject7.optString("onColorDark"));
            }
            if (jSONObject6 != null && jSONObject6.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                wVar.n = o.e(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR), i);
            }
            if (jSONObjectA.has("purposeListItem")) {
                wVar.m = o.d(jSONObjectA.getJSONObject("purposeListItem"), i);
            }
        }
        this.d.getClass();
        return f.a(wVarE, wVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:45:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0136  */
    /* JADX WARN: Code duplicated, block: B:53:0x0142  */
    /* JADX WARN: Code duplicated, block: B:56:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:61:0x016c  */
    /* JADX WARN: Code duplicated, block: B:64:0x017e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0188  */
    /* JADX WARN: Code duplicated, block: B:68:0x0194  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b8 A[Catch: JSONException -> 0x01d1, TryCatch #0 {JSONException -> 0x01d1, blocks: (B:75:0x01b2, B:77:0x01b8, B:78:0x01be, B:80:0x01c4, B:81:0x01ca), top: B:103:0x01b2 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c4 A[Catch: JSONException -> 0x01d1, TryCatch #0 {JSONException -> 0x01d1, blocks: (B:75:0x01b2, B:77:0x01b8, B:78:0x01be, B:80:0x01c4, B:81:0x01ca), top: B:103:0x01b2 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x0202  */
    public final x a(O o, int i) {
        JSONObject jSONObject;
        x xVar;
        C cA;
        C cA2;
        JSONArray jSONArray;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList;
        int i2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        C0202c c0202c;
        C0202c c0202cA;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        String strOptString;
        String string;
        JSONObject jSONObject10;
        D d = this.c;
        JSONObject jSONObjectA = this.b.a();
        d.getClass();
        String string2 = o.a.b().getString("OT_UC_PURPOSES_UI_SERVER_DATA", "");
        String string3 = o.a.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "");
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject11 = null;
        try {
            JSONObject jSONObject12 = new JSONObject(string2);
            try {
                String strOptString2 = jSONObject12.optJSONObject(OTVendorListMode.GENERAL).optString("topicsLabel", "topics");
                try {
                    JSONObject jSONObject13 = new JSONObject(string3);
                    JSONObject jSONObject14 = jSONObject12;
                    JSONArray jSONArrayA = null;
                    int i3 = 0;
                    while (i3 < jSONObject13.length()) {
                        try {
                            jSONObject10 = jSONObject14;
                            String str = strOptString2;
                            try {
                                jSONArrayA = o.a(jSONArray2, str, jSONObject13, jSONArrayA, i3);
                                OTLogger.a("UCPurposesDataHandler", 3, "UCP purpose array :" + jSONArray2);
                                i3++;
                                strOptString2 = str;
                                jSONObject14 = jSONObject10;
                            } catch (JSONException e) {
                                e = e;
                                jSONObject = jSONObject10;
                                C0159i.a(e, new StringBuilder("Error in constructing Purposes data :"), 6, "UCPurposesDataHandler");
                                xVar = new x();
                                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                                    jSONObject9 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                                    if (jSONObject9.has("show")) {
                                        xVar.a = jSONObject9.getString("show");
                                    }
                                    strOptString = jSONObject9.optString("options", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                                        strOptString = "Options";
                                    }
                                    xVar.b = strOptString;
                                    if (jSONObject9.has("pageHeader")) {
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObject9.getString("pageHeader"))) {
                                            string = "Consent Purposes";
                                        } else {
                                            string = jSONObject9.getString("pageHeader");
                                        }
                                        xVar.c = string;
                                    }
                                }
                                if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
                                    jSONObject8 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
                                    if (jSONObject8.has("showOTLogo")) {
                                        xVar.d = jSONObject8.getBoolean("showOTLogo");
                                    }
                                }
                                JSONObject jSONObject15 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                                cA = C0204e.a(jSONObject15, i, "title");
                                if (jSONObject.has("title")) {
                                    jSONObject7 = jSONObject.getJSONObject("title");
                                    if (jSONObject7.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                                        cA.e = jSONObject7.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                                    }
                                    if (jSONObject7.has("show")) {
                                        cA.d = jSONObject7.getString("show");
                                    }
                                }
                                xVar.e = cA;
                                cA2 = C0204e.a(jSONObject15, i, "description");
                                if (jSONObject.has("description")) {
                                    jSONObject6 = jSONObject.getJSONObject("description");
                                    if (jSONObject6.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                                        cA2.e = jSONObject6.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                                    }
                                    if (jSONObject6.has("show")) {
                                        cA2.d = jSONObject6.getString("show");
                                    }
                                }
                                xVar.f = cA2;
                                if (jSONObject.has("buttons")) {
                                    jSONObject2 = jSONObject.getJSONObject("buttons");
                                    if (jSONObjectA.has("buttons")) {
                                        jSONObject5 = jSONObjectA.getJSONObject("buttons");
                                        if (jSONObject5.has("savePreferencesButton")) {
                                            jSONObject11 = jSONObject5.getJSONObject("savePreferencesButton");
                                        }
                                    }
                                    jSONObject3 = jSONObject11;
                                    if (jSONObject2.has(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES)) {
                                        jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES);
                                        if (jSONObject3 != null) {
                                            c0202cA = C0204e.a(jSONObject3, i);
                                        } else {
                                            c0202c = new C0202c();
                                            try {
                                                if (jSONObject4.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                                                    c0202c.f = jSONObject4.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                                                }
                                                if (jSONObject4.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                                                    c0202c.g = jSONObject4.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                                                }
                                                c0202c.a = C0204e.a(jSONObject4);
                                            } catch (JSONException e2) {
                                                C0159i.a(e2, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
                                            }
                                            c0202cA = c0202c;
                                        }
                                        if (jSONObject4.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                                            c0202cA.g = jSONObject4.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                                        }
                                        xVar.g = c0202cA;
                                    }
                                }
                                if (jSONObject.has("purposes")) {
                                    jSONArray = jSONObject.getJSONArray("purposes");
                                    arrayList = new ArrayList<>();
                                    for (i2 = 0; i2 < jSONArray.length(); i2++) {
                                        com.onetrust.otpublishers.headless.UI.DataModels.c cVar = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                                        try {
                                            JSONObject jSONObject16 = jSONArray.getJSONObject(i2);
                                            D.c(cVar, jSONObject16);
                                            D.b(cVar, jSONObject16);
                                            D.a(cVar, jSONObject16);
                                            arrayList.add(cVar);
                                        } catch (JSONException e3) {
                                            C0159i.a(e3, new StringBuilder("parsePurposeData error :"), 6, "OneTrust");
                                        }
                                    }
                                    xVar.h = arrayList;
                                    OTLogger.a("OneTrust", 3, "MOBILE_DATA_TITLE" + xVar.h);
                                }
                                return xVar;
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
        xVar = new x();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            jSONObject9 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject9.has("show")) {
                xVar.a = jSONObject9.getString("show");
            }
            strOptString = jSONObject9.optString("options", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                strOptString = "Options";
            }
            xVar.b = strOptString;
            if (jSONObject9.has("pageHeader")) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObject9.getString("pageHeader"))) {
                    string = "Consent Purposes";
                } else {
                    string = jSONObject9.getString("pageHeader");
                }
                xVar.c = string;
            }
        }
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            jSONObject8 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject8.has("showOTLogo")) {
                xVar.d = jSONObject8.getBoolean("showOTLogo");
            }
        }
        JSONObject jSONObject17 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
        cA = C0204e.a(jSONObject17, i, "title");
        if (jSONObject.has("title")) {
            jSONObject7 = jSONObject.getJSONObject("title");
            if (jSONObject7.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                cA.e = jSONObject7.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
            }
            if (jSONObject7.has("show")) {
                cA.d = jSONObject7.getString("show");
            }
        }
        xVar.e = cA;
        cA2 = C0204e.a(jSONObject17, i, "description");
        if (jSONObject.has("description")) {
            jSONObject6 = jSONObject.getJSONObject("description");
            if (jSONObject6.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                cA2.e = jSONObject6.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
            }
            if (jSONObject6.has("show")) {
                cA2.d = jSONObject6.getString("show");
            }
        }
        xVar.f = cA2;
        if (jSONObject.has("buttons")) {
            jSONObject2 = jSONObject.getJSONObject("buttons");
            if (jSONObjectA.has("buttons")) {
                jSONObject5 = jSONObjectA.getJSONObject("buttons");
                if (jSONObject5.has("savePreferencesButton")) {
                    jSONObject11 = jSONObject5.getJSONObject("savePreferencesButton");
                }
            }
            jSONObject3 = jSONObject11;
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES)) {
                jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SAVE_CONSENT_PREFERENCES);
                if (jSONObject3 != null) {
                    c0202cA = C0204e.a(jSONObject3, i);
                } else {
                    c0202c = new C0202c();
                    if (jSONObject4.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                        c0202c.f = jSONObject4.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                    }
                    if (jSONObject4.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                        c0202c.g = jSONObject4.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                    }
                    c0202c.a = C0204e.a(jSONObject4);
                    c0202cA = c0202c;
                }
                if (jSONObject4.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                    c0202cA.g = jSONObject4.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                }
                xVar.g = c0202cA;
            }
        }
        if (jSONObject.has("purposes")) {
            jSONArray = jSONObject.getJSONArray("purposes");
            arrayList = new ArrayList<>();
            while (i2 < jSONArray.length()) {
                com.onetrust.otpublishers.headless.UI.DataModels.c cVar2 = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                JSONObject jSONObject18 = jSONArray.getJSONObject(i2);
                D.c(cVar2, jSONObject18);
                D.b(cVar2, jSONObject18);
                D.a(cVar2, jSONObject18);
                arrayList.add(cVar2);
            }
            xVar.h = arrayList;
            OTLogger.a("OneTrust", 3, "MOBILE_DATA_TITLE" + xVar.h);
        }
        return xVar;
    }

    public final p a() throws JSONException {
        p pVar;
        JSONObject jSONObjectOptJSONObject;
        C0201b c0201b = this.f;
        Context context = c0201b.a;
        JSONObject jSONObject = new JSONObject();
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            jSONObject = new JSONObject(string);
        }
        JSONObject jSONObjectOptJSONObject2 = null;
        JSONObject jSONObject2 = jSONObject.has(OTUXParamsKeys.OT_UI_CONFIG) ? jSONObject.getJSONObject(OTUXParamsKeys.OT_UI_CONFIG) : null;
        JSONObject jSONObject3 = (jSONObject2 == null || !jSONObject2.has(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME)) ? null : jSONObject2.getJSONObject(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME);
        if (jSONObject3 != null) {
            pVar = new p();
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                pVar.d = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME);
                if (jSONObject4.has("title")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("title");
                    Context context2 = c0201b.a;
                    new JSONObject();
                    String string2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        new JSONObject(string2);
                    }
                    C c = new C();
                    c.a = E.b(jSONObject5);
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        c.b = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        c.c = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    pVar.e = c;
                }
                if (jSONObject4.has("description")) {
                    JSONObject jSONObject6 = jSONObject4.getJSONObject("description");
                    Context context3 = c0201b.a;
                    new JSONObject();
                    String string3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                        new JSONObject(string3);
                    }
                    C c2 = new C();
                    c2.a = E.b(jSONObject6);
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        c2.b = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        c2.c = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    pVar.f = c2;
                }
            }
            if (jSONObject3.has("buttons")) {
                JSONObject jSONObject7 = jSONObject3.getJSONObject("buttons");
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON);
                    Context context4 = c0201b.a;
                    new JSONObject();
                    String string4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                        new JSONObject(string4);
                    }
                    pVar.g = E.a(jSONObject8);
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON)) {
                    JSONObject jSONObject9 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON);
                    Context context5 = c0201b.a;
                    new JSONObject();
                    String string5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                        new JSONObject(string5);
                    }
                    pVar.h = E.a(jSONObject9);
                }
            }
        } else {
            pVar = null;
        }
        Context context6 = this.e.a;
        o oVar = new o(context6);
        JSONObject jSONObjectE = new com.onetrust.otpublishers.headless.cmp.a(context6).e();
        if (jSONObjectE != null && jSONObjectE.has("ageGate")) {
            JSONObject jSONObject10 = jSONObjectE.getJSONObject("ageGate");
            jSONObject10.put("show", true);
            jSONObjectOptJSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObject10.optString(OTUXParamsKeys.OT_UX_LOGO_URL))) {
                jSONObject10.put("showLogo", true);
            }
            jSONObjectOptJSONObject2.put("prePrompt", jSONObject10);
        } else if (oVar.b.has("prompts")) {
            JSONObject jSONObject11 = oVar.b.getJSONObject("prompts");
            if (jSONObject11.has("ageGate")) {
                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("ageGate");
            }
        }
        p pVar2 = new p();
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("prePrompt") && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("prePrompt")) != null) {
            if (jSONObjectOptJSONObject.has("show")) {
                pVar2.a = jSONObjectOptJSONObject.optString("show");
            }
            if (jSONObjectOptJSONObject.has("showLogo")) {
                pVar2.b = jSONObjectOptJSONObject.optBoolean("showLogo");
            }
            if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LOGO_URL)) {
                pVar2.c = jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_LOGO_URL);
            }
            if (jSONObjectOptJSONObject.has(AlertTestTags.TITLE_TEXT)) {
                C c3 = new C();
                if (jSONObjectOptJSONObject.has(AlertTestTags.TITLE_TEXT)) {
                    c3.e = jSONObjectOptJSONObject.getString(AlertTestTags.TITLE_TEXT);
                }
                pVar2.e = c3;
            }
            if (jSONObjectOptJSONObject.has("descriptionText")) {
                C c4 = new C();
                if (jSONObjectOptJSONObject.has("descriptionText")) {
                    c4.e = jSONObjectOptJSONObject.getString("descriptionText");
                }
                pVar2.f = c4;
            }
            if (jSONObjectOptJSONObject.has("primaryButtonText")) {
                pVar2.g = C0200a.a("primaryButtonText", jSONObjectOptJSONObject);
            }
            if (jSONObjectOptJSONObject.has("secondaryButtonText")) {
                pVar2.h = C0200a.a("secondaryButtonText", jSONObjectOptJSONObject);
            }
        }
        this.d.getClass();
        if (pVar == null) {
            return pVar2;
        }
        pVar.c = pVar2.c;
        pVar.b = pVar2.b;
        String str = pVar.d;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            pVar.d = str;
        }
        pVar.e = f.a(pVar.e, pVar2.e);
        pVar.f = f.a(pVar.f, pVar2.f);
        pVar.g = f.a(pVar.g, pVar2.g);
        pVar.h = f.a(pVar.h, pVar2.h);
        return pVar;
    }
}
