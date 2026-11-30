package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.UI.UIProperty.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e {
    public final Context a;
    public final int b;

    public e(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x0580  */
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a a(JSONObject jSONObject, boolean z) {
        String str;
        boolean z2;
        boolean z3;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        Intrinsics.checkNotNullParameter(jSONObject, "pcResponseData");
        u uVar = new u();
        JSONObject jSONObject2 = new JSONObject();
        String str2 = "sdkLevelOptOutShow";
        String str3 = "showOTLogo";
        String str4 = "consentText";
        if (jSONObject.length() > 0) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("pcUIData");
            if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL);
                Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
                uVar.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject4.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject4.optString("backgroundColorDark"));
                uVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject4.optString("toggleActiveColor"), this.b, jSONObject4.optString("toggleActiveColorDark"));
                uVar.d = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject4.optString("toggleInactiveColor"), this.b, jSONObject4.optString("toggleInactiveColorDark"));
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR) && (strOptString5 = jSONObject4.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) != null && strOptString5.length() != 0) {
                    uVar.g = "true";
                    uVar.b = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject4.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject4.optString("lineBreakColorDark"));
                }
                uVar.n = jSONObject4.optString("consentText");
                uVar.i = String.valueOf(jSONObject4.optBoolean("sdkLevelOptOutShow"));
                uVar.m = jSONObject4.optBoolean("useRTL");
                uVar.l = jSONObject4.optString("regionAriaLabel");
                JSONObject jSONObject5 = jSONObject3.getJSONObject("purposeTree").getJSONObject("styling");
                JSONObject jSONObject6 = jSONObject5.getJSONObject(ResortConfigurationModel.HEADER_TITLE_KEY);
                C c = new C();
                Intrinsics.checkNotNull(jSONObject6);
                a(jSONObject6, c);
                c.e = jSONObject6.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                uVar.H = c;
                uVar.B = d(jSONObject6);
                uVar.D = d(jSONObject6);
                C c2 = new C();
                if (!jSONObject4.has("vendorsListLabel") || (strOptString4 = jSONObject4.optString("vendorsListLabel")) == null || strOptString4.length() == 0) {
                    c2.f = 8;
                } else {
                    a(jSONObject6, c2);
                    c2.e = jSONObject4.optString("vendorsListLabel");
                }
                uVar.T.a = c2;
                if (!jSONObject4.has("sdkListManageServicesLabel") || (strOptString3 = jSONObject4.optString("sdkListManageServicesLabel")) == null || strOptString3.length() == 0) {
                    str = "useRTL";
                } else {
                    str = "useRTL";
                    if (jSONObject4.getBoolean("sdkListShow") || uVar.T.a.f == 0) {
                        C c3 = new C();
                        c3.e = jSONObject4.optString("sdkListManageServicesLabel");
                        a(jSONObject6, c3);
                        c3.d = "true";
                        uVar.K = c3;
                    }
                }
                C c4 = new C();
                c4.e = jSONObject4.optString("sdkListLabel");
                if (jSONObject4.has("sdkListShow") && jSONObject4.optBoolean("sdkListShow")) {
                    a(jSONObject6, c4);
                } else {
                    c4.f = 8;
                }
                uVar.U.a = c4;
                uVar.j = jSONObject4.optBoolean("showOTLogo");
                uVar.r = jSONObject4.optString("clearButtonAnnouncement", "Filters cleared, no items selected");
                uVar.q = jSONObject4.optString("alphabeticFilterAriaLabel", "Filter <X> through <Y>");
                uVar.s = jSONObject4.optString("copyConfirmationAriaLabel", "Data copied to clipboard");
                uVar.y = jSONObject4.optString("openNewViewAriaLabel", "");
                uVar.c0 = jSONObject4.optString("pcLinkScreenReaderAriaLabel", "");
                uVar.d0 = jSONObject4.optString("linkRoleLabel", "");
                if (jSONObject5.has("alwaysActiveLabel")) {
                    Intrinsics.checkNotNull(jSONObject5);
                    uVar.J = a(jSONObject5);
                }
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                    JSONObject jSONObject7 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                    Intrinsics.checkNotNull(jSONObject7);
                    uVar.z = c("title", jSONObject7);
                    uVar.A = c("description", jSONObject7);
                    uVar.G = c("description", jSONObject7);
                }
                if (jSONObject5.has("itemTitle")) {
                    JSONObject jSONObject8 = jSONObject5.getJSONObject("itemTitle");
                    Intrinsics.checkNotNull(jSONObject8);
                    C cD = d(jSONObject8);
                    uVar.I = cD;
                    String str5 = cD.c;
                    if (str5 != null) {
                        uVar.h = str5;
                    }
                    if (jSONObject3.has("dsIdDetails")) {
                        uVar.X = "true";
                        JSONObject jSONObject9 = jSONObject3.getJSONObject("dsIdDetails");
                        C cD2 = d(jSONObject8);
                        uVar.C = cD2;
                        cD2.e = jSONObject9.optString("dsidText");
                        uVar.E = d(jSONObject8);
                        uVar.F = d(jSONObject8);
                        uVar.B.e = jSONObject9.optString(AlertTestTags.TITLE_TEXT);
                        String strOptString6 = jSONObject9.optString("timestampTitleText");
                        if (strOptString6 == null || strOptString6.length() == 0) {
                            uVar.D.f = 8;
                            uVar.E.f = 8;
                        } else {
                            uVar.D.e = strOptString6;
                        }
                        uVar.a0 = jSONObject9.optBoolean("showDividerBar");
                        uVar.F.e = jSONObject9.optString("notYetConsentedText");
                        String strOptString7 = jSONObject9.optString("descriptionText");
                        if (strOptString7 == null || strOptString7.length() == 0) {
                            uVar.G.f = 8;
                        } else {
                            uVar.G.e = strOptString7;
                        }
                        uVar.V.b = jSONObject9.optString("copyButtonVoiceOverLabel");
                        Context context = this.a;
                        Intrinsics.checkNotNullParameter(context, "context");
                        long jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0031a.a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER"));
                        uVar.E.e = jA != 0 ? com.onetrust.otpublishers.headless.Internal.d.a(jA, true, TimeZone.getDefault()) : jSONObject9.optString("notYetConsentedText");
                    } else {
                        uVar.C.f = 8;
                        uVar.E.f = 8;
                        C c5 = uVar.F;
                        c5.f = 8;
                        C c6 = uVar.B;
                        c6.f = 8;
                        C c7 = uVar.D;
                        c6.f = 8;
                        c7.f = 8;
                        c5.f = 8;
                        uVar.G.f = 8;
                        uVar.V.c = 8;
                    }
                    C c8 = new C();
                    if (!jSONObject4.has("vendorsListLabel") || (strOptString2 = jSONObject4.optString("vendorsListLabel")) == null || strOptString2.length() == 0) {
                        c8.f = 8;
                    } else {
                        a(jSONObject8, c8);
                        c8.e = jSONObject4.optString("vendorsListLabel");
                    }
                    uVar.T.a = c8;
                    C c9 = new C();
                    c9.e = jSONObject4.optString("sdkListLabel");
                    if (jSONObject4.has("sdkListShow") && jSONObject4.optBoolean("sdkListShow")) {
                        a(jSONObject8, c9);
                    } else {
                        c9.f = 8;
                    }
                    uVar.U.a = c9;
                } else {
                    str3 = "showOTLogo";
                }
                jSONObject2 = jSONObject4;
            } else {
                str3 = "showOTLogo";
                str4 = "consentText";
                str = "useRTL";
                jSONObject2 = jSONObject2;
            }
            Intrinsics.checkNotNull(jSONObject3);
            m mVar = new m();
            if (jSONObject3.has("logo")) {
                mVar.a = "true";
                z2 = false;
                mVar.d = 0;
                JSONObject jSONObject10 = jSONObject3.getJSONObject("logo");
                mVar.b = jSONObject10.optString("url", "");
                mVar.c = jSONObject10.optString("logoVoiceOverText", "");
            } else {
                z2 = false;
                mVar.d = 8;
            }
            uVar.P = mVar;
            if (jSONObject3.has("buttons")) {
                JSONObject jSONObject11 = jSONObject3.getJSONObject("buttons");
                Intrinsics.checkNotNull(jSONObject11);
                uVar.L = a(OTUXParamsKeys.OT_UX_ACCEPT_ALL, jSONObject11);
                uVar.M = a(OTUXParamsKeys.OT_UX_REJECT_ALL, jSONObject11);
                uVar.N = a("savePreferencesButton", jSONObject11);
                uVar.O = b(jSONObject11);
                if (jSONObject11.has("backButton")) {
                    JSONObject jSONObject12 = jSONObject11.getJSONObject("backButton");
                    Intrinsics.checkNotNull(jSONObject12);
                    uVar.b0 = c(jSONObject12);
                }
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject13 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                Intrinsics.checkNotNull(jSONObject13);
                uVar.S = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject13);
            }
            if (!z) {
                boolean zOptBoolean = jSONObject2.optBoolean("buttonBorderShow");
                if (jSONObject2.has("buttonFocusColor")) {
                    String strOptString8 = jSONObject2.optString("buttonFocusColor");
                    uVar.N.i = strOptString8;
                    uVar.L.i = strOptString8;
                    uVar.M.i = strOptString8;
                    uVar.O.i.i = strOptString8;
                }
                if (jSONObject2.has("buttonFocusTextColor")) {
                    String strOptString9 = jSONObject2.optString("buttonFocusTextColor");
                    C0202c c0202c = uVar.N;
                    c0202c.j = strOptString9;
                    C0202c c0202c2 = uVar.L;
                    c0202c2.j = strOptString9;
                    C0202c c0202c3 = uVar.M;
                    c0202c3.j = strOptString9;
                    C0202c c0202c4 = uVar.O.i;
                    c0202c4.j = strOptString9;
                    if (zOptBoolean) {
                        c0202c.k = strOptString9;
                        c0202c2.k = strOptString9;
                        c0202c3.k = strOptString9;
                        c0202c4.k = strOptString9;
                        String strE = c0202c.e();
                        if (strE != null) {
                            uVar.N.d = strE;
                        }
                        String strE2 = uVar.L.e();
                        if (strE2 != null) {
                            uVar.L.d = strE2;
                        }
                        String strE3 = uVar.M.e();
                        if (strE3 != null) {
                            uVar.M.d = strE3;
                        }
                        String strE4 = uVar.O.i.e();
                        if (strE4 != null) {
                            if (strE4.length() <= 0) {
                                strE4 = null;
                            }
                            if (strE4 != null) {
                                uVar.O.i.d = strE4;
                            }
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("filter");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    uVar.w = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("filterClearText") : null;
                }
                if (jSONObject3.has("menu")) {
                    JSONObject jSONObject14 = jSONObject3.getJSONObject("menu");
                    Intrinsics.checkNotNullExpressionValue(jSONObject14, "getJSONObject(...)");
                    n nVar = new n();
                    uVar.Q = nVar;
                    nVar.a = jSONObject14.optString("color");
                    uVar.Q.b = jSONObject14.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    uVar.Q.c = jSONObject14.optString("focusColor");
                    uVar.Q.d = jSONObject14.optString("focusTextColor");
                    uVar.Q.e = jSONObject14.optString("activeColor");
                    uVar.Q.f = jSONObject14.optString("activeTextColor");
                }
                if (jSONObject2.has("iabVendorsLabel")) {
                    uVar.p = jSONObject2.optString("iabVendorsLabel");
                }
                if (jSONObject2.has("googleVendorsLabel")) {
                    uVar.o = jSONObject2.optString("googleVendorsLabel");
                }
                uVar.v = jSONObject2.optString("qrCodeAriaLabel", "QR Code Image");
                uVar.u = jSONObject2.optString("headingAriaLabel", "");
                uVar.t = jSONObject2.optString("filterAriaLabel", "Filter");
                uVar.x = jSONObject2.optString("selectedAriaLabel", "Selected");
            }
        } else {
            str2 = "sdkLevelOptOutShow";
            str3 = "showOTLogo";
            str4 = "consentText";
            str = "useRTL";
            z2 = false;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("appConfig");
        boolean zOptBoolean2 = jSONObject2.optBoolean(str);
        String strOptString10 = jSONObject2.optString(str4);
        String strOptString11 = jSONObject2.optString("legitInterestText");
        String strOptString12 = jSONObject2.optString("illustrationsTitleText");
        String strOptString13 = jSONObject2.optString("allowAllConsentText");
        boolean zOptBoolean3 = jSONObject2.optBoolean(str3);
        String strOptString14 = jSONObject2.optString("sdkListLabel");
        boolean zOptBoolean4 = jSONObject2.optBoolean(str2);
        boolean zOptBoolean5 = jSONObject2.optBoolean("buttonBorderShow");
        if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("templateType", "")) != null) {
            z3 = !StringsKt.equals(strOptString, "IAB2V2", true) ? z2 : true;
        }
        return new com.onetrust.otpublishers.headless.cmp.ui.datamodels.a(zOptBoolean2, z3, strOptString10, strOptString11, strOptString12, strOptString13, zOptBoolean4, strOptString14, zOptBoolean5, zOptBoolean3, uVar);
    }

    public final C0203d b(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "buttonData");
        Intrinsics.checkNotNullParameter(OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "keyName");
        C0203d c0203d = new C0203d();
        c0203d.d = "true";
        if (!jSONObject.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
            c0203d.f = 8;
            c0203d.i.a(8);
            c0203d.h.c = 8;
            return c0203d;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        boolean zOptBoolean = jSONObject2.optBoolean("showText");
        boolean zOptBoolean2 = jSONObject2.optBoolean("showAsLink");
        if (!zOptBoolean) {
            j jVar = new j();
            jVar.c = 0;
            c0203d.i.a(8);
            jVar.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.optString("imgcolor"), this.b, jSONObject2.optString("imgcolorDark"));
            jVar.b = jSONObject2.optString("closeBtnVoiceOverText");
            c0203d.h = jVar;
            return c0203d;
        }
        C0202c c0202c = new C0202c();
        c0202c.g = jSONObject2.optString(MessagingConstants.ContentCard.UIKeys.TEXT);
        c0202c.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.optString("textColorDark"));
        c0202c.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        if (zOptBoolean2) {
            c0203d.g = true;
            c0202c.l = 8;
            c0203d.d = "false";
        } else {
            c0202c.b = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.optString("color"), this.b, jSONObject2.optString("colorDark"));
            c0202c.f = jSONObject2.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        c0203d.i = c0202c;
        c0203d.h.c = 8;
        return c0203d;
    }

    public final j c(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "backBtnData");
        j jVar = new j();
        jVar.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject.optString("color"), this.b, jSONObject.optString("colorDark"));
        jVar.b = jSONObject.optString("backBtnVoiceOverText");
        return jVar;
    }

    public final C d(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "itemTitleData");
        C c = new C();
        String strA = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject.getString("textColorDark"));
        Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
        c.c = strA;
        c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject.getString("textAlign"));
        c.a.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        return c;
    }

    public final C c(String str, JSONObject jSONObject) throws JSONException {
        C c = new C();
        boolean zHas = jSONObject.has(str);
        c.d = String.valueOf(zHas);
        if (zHas) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            c.f = 0;
            c.e = jSONObject2.optString(MessagingConstants.ContentCard.UIKeys.TEXT);
            c.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            String strA = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.optString("textColorDark"));
            Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
            c.c = strA;
            c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject2.optString("textAlign"));
        }
        return c;
    }

    public final l b(String str, JSONObject jSONObject) {
        l lVar = new l();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            lVar.d = "true";
            lVar.c = 0;
            lVar.b = jSONObjectOptJSONObject.optString("url");
            lVar.e = jSONObjectOptJSONObject.optString("linkVoiceOverText");
            C c = new C();
            c.e = jSONObjectOptJSONObject.optString(MessagingConstants.ContentCard.UIKeys.TEXT);
            c.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObjectOptJSONObject.optString("textColorDark"));
            c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObjectOptJSONObject.optString("textAlign"));
            c.a.b = jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            lVar.a = c;
            return lVar;
        }
        lVar.c = 8;
        lVar.a.f = 8;
        return lVar;
    }

    public final C a(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("alwaysActiveLabel")) {
            return new C();
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("alwaysActiveLabel");
        C c = new C();
        c.d = "true";
        c.e = jSONObject2.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
        c.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.getString("color"), this.b, jSONObject2.getString("colorDark"));
        c.a.b = jSONObject2.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        return c;
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "pcResponseData");
        Intrinsics.checkNotNullParameter(jSONObject2, "categoryData");
        Intrinsics.checkNotNullParameter(aVar, "pcData");
        t tVar = new t();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pcUIData");
        if (jSONObjectOptJSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject3.has("backButton")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("backButton");
                Intrinsics.checkNotNull(jSONObject4);
                tVar.t = c(jSONObject4);
            }
            tVar.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
            tVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
            tVar.d = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
        }
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        if (jSONObjectOptJSONObject.has("purposeTree")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.getJSONObject("purposeTree").optJSONObject("styling");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("itemTitle");
                if (jSONObjectOptJSONObject3 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject3);
                    jSONObject6 = jSONObjectOptJSONObject3;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("itemDetailsLinks");
                if (jSONObjectOptJSONObject4 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject4);
                    jSONObject5 = jSONObjectOptJSONObject4;
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("itemDescription");
                if (jSONObjectOptJSONObject5 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject5);
                    jSONObject7 = jSONObjectOptJSONObject5;
                }
                jSONObject8 = jSONObjectOptJSONObject2.optJSONObject("itemDetailsConsentCheckboxInfo");
                if (jSONObject8 == null) {
                    jSONObject8 = new JSONObject();
                } else {
                    Intrinsics.checkNotNull(jSONObject8);
                }
            }
            C cD = d(jSONObject6);
            String strOptString = jSONObject2.optString("groupName");
            cD.e = strOptString;
            cD.a = aVar.k.z.a;
            tVar.k = cD;
            C cD2 = d(jSONObject6);
            cD2.e = strOptString;
            tVar.l = cD2;
            C cD3 = d(jSONObject7);
            String strOptString2 = jSONObject2.optString("groupDescription");
            String strOptString3 = jSONObject2.optString("descriptionLegal");
            if (strOptString3 != null && strOptString3.length() != 0) {
                strOptString2 = strOptString3;
            }
            cD3.e = strOptString2;
            tVar.m = cD3;
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("buttons");
            if (jSONObjectOptJSONObject6 != null && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject6.optJSONObject("backButton"))) {
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("backButton");
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject7, "optJSONObject(...)");
                tVar.t = c(jSONObjectOptJSONObject7);
            }
            Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
            tVar.p = a(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
            C cD4 = d(jSONObject7);
            if (jSONObjectOptJSONObject8 != null) {
                cD4.e = jSONObjectOptJSONObject8.optString("consentText");
            }
            tVar.n = cD4;
            C cD5 = d(jSONObject7);
            if (jSONObjectOptJSONObject8 != null) {
                cD5.e = jSONObjectOptJSONObject8.optString("legitInterestText");
            }
            tVar.o = cD5;
        }
        if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject9 = jSONObjectOptJSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            Intrinsics.checkNotNullExpressionValue(jSONObject9, "getJSONObject(...)");
            l lVarB = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            l lVarB2 = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            l lVarB3 = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            String strOptString4 = jSONObject5.optString("sdkListText");
            C c = lVarB.a;
            Intrinsics.checkNotNullExpressionValue(c, "getLinkTextProperty(...)");
            if (strOptString4 != null && strOptString4.length() != 0) {
                c.f = 0;
            } else {
                c.f = 8;
            }
            lVarB.a.e = strOptString4;
            String strOptString5 = jSONObject5.optString("vendorListText");
            C c2 = lVarB2.a;
            c2.e = strOptString5;
            Intrinsics.checkNotNullExpressionValue(c2, "getLinkTextProperty(...)");
            if (strOptString5 != null && strOptString5.length() != 0) {
                c2.f = 0;
            } else {
                c2.f = 8;
            }
            String strOptString6 = jSONObject5.optString(OTUXParamsKeys.OT_UX_LINK_FULL_LEGAL_TEXT);
            C c3 = lVarB3.a;
            c3.e = strOptString6;
            Intrinsics.checkNotNullExpressionValue(c3, "getLinkTextProperty(...)");
            if (strOptString6 != null && strOptString6.length() != 0) {
                c3.f = 0;
            } else {
                c3.f = 8;
            }
            tVar.q = lVarB;
            tVar.r = lVarB2;
            tVar.s = lVarB3;
        }
        if (!z) {
            tVar.j = jSONObject8.optString("activeText");
            tVar.i = jSONObject8.optString("inActiveText");
            tVar.h = jSONObject8.optString("interactionChoiceText");
            tVar.g = jSONObject8.optString("subCategoryHeaderText");
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVarA = f.a(jSONObject2);
        String strOptString7 = jSONObject5.optString("position");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        Intrinsics.checkNotNullParameter(strOptString7, "<set-?>");
        bVarA.g = strOptString7;
        String strOptString8 = jSONObject5.optString("descriptionDetails");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        Intrinsics.checkNotNullParameter(strOptString8, "<set-?>");
        bVarA.b = strOptString8;
        String strOptString9 = jSONObject5.optString("generalVendorListText", "");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        Intrinsics.checkNotNullParameter(strOptString9, "<set-?>");
        bVarA.n = strOptString9;
        aVar.l = tVar;
        aVar.n = bVarA;
        return aVar;
    }

    public final void a(JSONObject jSONObject, C c) {
        Intrinsics.checkNotNullParameter(jSONObject, "headerTitleData");
        Intrinsics.checkNotNullParameter(c, "labelProperty");
        String strA = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject.getString("textColorDark"));
        Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
        c.c = strA;
        c.d = String.valueOf(jSONObject.optBoolean("show"));
        c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject.getString("textAlign"));
        c.a.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
    }

    public final C0202c a(String str, JSONObject jSONObject) throws JSONException {
        int i;
        C0202c c0202c = new C0202c();
        boolean zHas = jSONObject.has(str);
        c0202c.l = 8;
        if (zHas) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            c0202c.l = 0;
            c0202c.h = "true";
            if (jSONObject2.has("position")) {
                c0202c.n = jSONObject2.getInt("position");
            }
            if (jSONObject2.has("positionBeforePurpose")) {
                c0202c.n = jSONObject2.getInt("positionBeforePurpose");
            }
            if (jSONObject2.has("positionAfterPurpose") && (i = jSONObject2.getInt("positionAfterPurpose")) != 0) {
                c0202c.n = i + 10;
            }
            c0202c.g = jSONObject2.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
            String strA = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.getString("color"), this.b, jSONObject2.getString("colorDark"));
            Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
            c0202c.b = strA;
            String strA2 = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.getString("textColorDark"));
            Intrinsics.checkNotNullExpressionValue(strA2, "getColorForMode(...)");
            c0202c.c = strA2;
            c0202c.f = jSONObject2.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            c0202c.a.b = jSONObject2.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return c0202c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c a() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (z2) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
        if (string2 != null && string2.length() != 0) {
            JSONObject jSONObject = new JSONObject(string2);
            z zVarA = a(jSONObject, false, null);
            if (jSONObject.has("vendorListUIData")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("vendorListUIData");
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("vendorDetailsUIData");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("appConfig");
                JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                    Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject, "<this>");
                    Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject3, "generalData");
                    Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject2, "appConfigData");
                    Intrinsics.checkNotNullParameter(zVarA, "vendorDetailsUIProperty");
                    boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("useRTL");
                    String strOptString = jSONObjectOptJSONObject.optString("consentPurposes");
                    String strOptString2 = jSONObjectOptJSONObject.optString("legitimateInterestPurposesText");
                    String strOptString3 = jSONObjectOptJSONObject.optString("features");
                    String strOptString4 = jSONObjectOptJSONObject.optString("specialFeatures");
                    String strOptString5 = jSONObjectOptJSONObject.optString("specialPurposes");
                    String strOptString6 = jSONObjectOptJSONObject.optString("lifespan");
                    String strOptString7 = jSONObjectOptJSONObject.optString("lifespanDay");
                    String strOptString8 = jSONObjectOptJSONObject.optString("lifespanDays");
                    String strOptString9 = jSONObjectOptJSONObject.optString("lifespanMonth");
                    String strOptString10 = jSONObjectOptJSONObject.optString("lifespanMonths");
                    String strOptString11 = jSONObjectOptJSONObject.optString("vendorsPolicyText");
                    String strOptString12 = jSONObjectOptJSONObject.optString("legIntClaimPolicyText");
                    String strOptString13 = jSONObjectOptJSONObject.optString("disclosureTitle");
                    String strOptString14 = jSONObjectOptJSONObject.optString("nonCookieUsageText");
                    String strOptString15 = jSONObjectOptJSONObject.optString("storageIdentifierText");
                    String strOptString16 = jSONObjectOptJSONObject.optString("storageIdentifierType");
                    return new com.onetrust.otpublishers.headless.cmp.ui.datamodels.c(zOptBoolean, StringsKt.equals(jSONObjectOptJSONObject2.optString("templateType", ""), "IAB2V2", true), strOptString11, strOptString12, strOptString, strOptString2, strOptString5, strOptString4, strOptString3, strOptString6, strOptString7, strOptString8, strOptString9, strOptString10, strOptString13, strOptString14, jSONObjectOptJSONObject.optString("storagePurposes"), jSONObjectOptJSONObject.optString("storageDomain"), strOptString15, strOptString16, jSONObjectOptJSONObject.optString("dataRetentionText"), jSONObjectOptJSONObject.optString("dataDeclarationText"), jSONObjectOptJSONObject.optString("dataStdRetentionText"), jSONObjectOptJSONObject.optString("domainsUsed"), jSONObjectOptJSONObject.optString("domainUse"), jSONObjectOptJSONObject.optString("sdkListText"), jSONObjectOptJSONObject3.optString("generalVendorsPolicyText"), jSONObjectOptJSONObject3.optBoolean("showTogglesForGeneralVendors", false), zVarA);
                }
            }
        }
        return null;
    }

    public final z a(JSONObject jSONObject, boolean z, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        String str;
        z zVar = new z();
        if (jSONObject.has("vendorListUIData") && (jSONObjectOptJSONObject = (jSONObject2 = jSONObject.getJSONObject("vendorListUIData")).optJSONObject("vendorDetailsUIData")) != null) {
            C c = c("title", jSONObjectOptJSONObject);
            if (z && aVar != null && (str = aVar.e) != null) {
                c.e = str;
            }
            zVar.e = c;
            zVar.f = c("description", jSONObjectOptJSONObject);
            zVar.g = c("description", jSONObjectOptJSONObject);
            C c2 = c("description", jSONObjectOptJSONObject);
            c2.e = jSONObjectOptJSONObject.optString("consentToggleText");
            zVar.h = c2;
            C c3 = c("description", jSONObjectOptJSONObject);
            c3.e = jSONObjectOptJSONObject.optString("legitInterestToggleText");
            zVar.i = c3;
            zVar.j = b("link", jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(OTVendorListMode.GENERAL);
            if (jSONObjectOptJSONObject2 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
                zVar.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObjectOptJSONObject2.optString("backgroundColorDark"));
                zVar.b = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject2.optString("toggleActiveColor"), this.b, jSONObjectOptJSONObject2.optString("toggleActiveColorDark"));
                zVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject2.optString("toggleInactiveColor"), this.b, jSONObjectOptJSONObject2.optString("toggleInactiveColorDark"));
                String strOptString = jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
                if (strOptString != null && strOptString.length() != 0) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObjectOptJSONObject2.optString("lineBreakColorDark"));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("buttons");
                if (jSONObjectOptJSONObject3 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject3);
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("backButton");
                    if (jSONObjectOptJSONObject4 != null) {
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject4);
                        zVar.l = c(jSONObjectOptJSONObject4);
                    }
                }
            }
        }
        return zVar;
    }

    public static x a(Context context) {
        JSONArray jSONArray;
        int i;
        String str;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        x xVar = new x();
        SharedPreferences sharedPreferencesB = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        String string = sharedPreferencesB.getString("OT_CMP_UCP_DATA", "");
        if (string != null && string.length() != 0) {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("ucPurposesData")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("ucPurposesData");
                xVar.c();
                if (jSONObject2.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(OTVendorListMode.GENERAL);
                    xVar.b(jSONObject3.optString("pageHeader"));
                    xVar.a(jSONObject3.optString("cpOptionsTitle"));
                }
                String str2 = "description";
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("title");
                    JSONObject jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("description");
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                        xVar.b().b(jSONObjectOptJSONObject.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                        xVar.b().a("true");
                    } else {
                        xVar.b().a("false");
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                        xVar.a().b(jSONObjectOptJSONObject2.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                        xVar.a().a("true");
                    } else {
                        xVar.a().a("false");
                    }
                }
                if (jSONObject2.has("purposes")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("purposes");
                    ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList = new ArrayList<>();
                    int length = jSONArray2.length();
                    int i3 = 0;
                    while (i3 < length) {
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i3);
                        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> arrayList2 = new ArrayList<>();
                        com.onetrust.otpublishers.headless.UI.DataModels.c cVar = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                        cVar.b(jSONObject5.optString("id"));
                        cVar.c(jSONObject5.optString("label"));
                        cVar.a(jSONObject5.optString(str2));
                        cVar.f(String.valueOf(jSONObject5.optInt("consentStatus")));
                        cVar.g(String.valueOf(jSONObject5.optInt("consentStatus")));
                        cVar.e(String.valueOf(jSONObject5.optInt("version")));
                        cVar.d(String.valueOf(jSONObject5.optLong("consentLifeSpan")));
                        if (jSONObject5.has("customPreferences")) {
                            JSONArray jSONArray3 = jSONObject5.getJSONArray("customPreferences");
                            int length2 = jSONArray3.length();
                            int i4 = 0;
                            while (i4 < length2) {
                                JSONObject jSONObject6 = jSONArray3.getJSONObject(i4);
                                JSONArray jSONArray4 = jSONArray2;
                                com.onetrust.otpublishers.headless.UI.DataModels.b bVar = new com.onetrust.otpublishers.headless.UI.DataModels.b();
                                int i5 = length;
                                bVar.b(jSONObject6.optString("id"));
                                bVar.c(jSONObject6.optString("name"));
                                bVar.a(jSONObject6.optString(str2));
                                bVar.d(jSONObject6.optString("displayAs"));
                                cVar.g("OPT_IN");
                                jSONObject5.optString("id");
                                if (jSONObject6.has("options")) {
                                    JSONArray jSONArray5 = jSONObject6.getJSONArray("options");
                                    ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.d> arrayList3 = new ArrayList<>();
                                    int length3 = jSONArray5.length();
                                    int i6 = 0;
                                    while (i6 < length3) {
                                        int i7 = length3;
                                        JSONObject jSONObject7 = jSONArray5.getJSONObject(i6);
                                        JSONArray jSONArray6 = jSONArray5;
                                        com.onetrust.otpublishers.headless.UI.DataModels.d dVar = new com.onetrust.otpublishers.headless.UI.DataModels.d();
                                        dVar.b(jSONObject7.optString("id"));
                                        cVar.f(String.valueOf(jSONObject7.optInt("consentStatus")));
                                        dVar.g(String.valueOf(jSONObject7.optInt("consentStatus")));
                                        dVar.d(jSONObject7.optString("label"));
                                        dVar.e(String.valueOf(jSONObject7.optInt("order")));
                                        dVar.c(String.valueOf(jSONObject7.optBoolean("isDefault")));
                                        dVar.f(jSONObject5.optString("id"));
                                        dVar.a(jSONObject6.optString("id"));
                                        arrayList3.add(dVar);
                                        i6++;
                                        length3 = i7;
                                        jSONArray5 = jSONArray6;
                                    }
                                    bVar.a(arrayList3);
                                }
                                arrayList2.add(bVar);
                                i4++;
                                jSONArray2 = jSONArray4;
                                length = i5;
                                str2 = str2;
                                i3 = i3;
                                jSONArray3 = jSONArray3;
                            }
                            jSONArray = jSONArray2;
                            i = length;
                            str = str2;
                            i2 = i3;
                            cVar.a(arrayList2);
                        } else {
                            jSONArray = jSONArray2;
                            i = length;
                            str = str2;
                            i2 = i3;
                        }
                        arrayList.add(cVar);
                        xVar.a(arrayList);
                        i3 = i2 + 1;
                        jSONArray2 = jSONArray;
                        length = i;
                        str2 = str;
                    }
                }
                OTLogger.a("OTCMP", "UCP Data : " + xVar);
            }
        }
        return xVar;
    }
}
