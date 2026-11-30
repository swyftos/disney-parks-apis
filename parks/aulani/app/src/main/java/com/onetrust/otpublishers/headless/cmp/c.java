package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.B;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0204e;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.r;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c {
    public final Context a;
    public final int b;

    public c(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005b  */
    /* JADX WARN: Code duplicated, block: B:12:0x005f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0065  */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:17:0x0082  */
    /* JADX WARN: Code duplicated, block: B:55:0x014b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d8  */
    public final r a(boolean z) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        r rVar = new r();
        Context context = this.a;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = g.a;
        String str = "";
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z2 = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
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
                z2 = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        String string2 = sharedPreferences.getString("OT_CMP_BANNER_DATA", null);
        if (string2 == null || string2.length() <= 1) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(string2).optJSONObject("bannerUIData");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.has("buttons")) {
                JSONObject jSONObject = jSONObjectOptJSONObject.getJSONObject("buttons");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                if (jSONObject.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    rVar.i = C0204e.b(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), this.b);
                } else if (!z) {
                    rVar.i.a(8);
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    rVar.j = C0204e.b(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), this.b);
                } else if (!z) {
                    rVar.j.a(8);
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                    C0202c c0202cB = C0204e.b(jSONObject2, this.b);
                    if (jSONObject2.has("showAsLink")) {
                        c0202cB.m = String.valueOf(jSONObject2.getBoolean("showAsLink"));
                    }
                    int i = this.b;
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
                    Intrinsics.checkNotNullExpressionValue(strOptString, "getColorForMode(...)");
                    if (z) {
                        c0202cB.d = strOptString;
                    }
                    rVar.k = c0202cB;
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                        rVar.s = C0204e.b(jSONObject2, this.b);
                    } else {
                        rVar.s.l = 8;
                    }
                } else if (!z) {
                    rVar.k.a(8);
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    C0202c c0202c = rVar.s;
                    c0202c.g = jSONObject3.optString(MessagingConstants.ContentCard.UIKeys.TEXT);
                    c0202c.c = jSONObject3.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    c0202c.b = jSONObject3.optString("color");
                    c0202c.n = jSONObject3.optInt("position");
                }
                if (!z) {
                    rVar.h = new e(this.b, this.a).b(jSONObject);
                    if (!jSONObject.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                        rVar.s.l = 8;
                    }
                } else if (jSONObject.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    C0203d c0203dB = o.b(jSONObject4, this.b);
                    Intrinsics.checkNotNullExpressionValue(c0203dB, "parseCloseButton(...)");
                    c0203dB.d = "true";
                    int i2 = this.b;
                    String strOptString3 = jSONObject4.optString("imgcolor");
                    String strOptString4 = jSONObject4.optString("imgcolorDark");
                    if (i2 == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                            strOptString3 = "";
                        } else {
                            strOptString3 = strOptString4;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                        strOptString3 = "";
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "getColorForMode(...)");
                    c0203dB.e = strOptString3;
                    c0203dB.i.g = jSONObject4.optString(MessagingConstants.ContentCard.UIKeys.TEXT);
                    j jVar = c0203dB.h;
                    jVar.a = strOptString3;
                    jVar.b = jSONObject4.optString("closeBtnVoiceOverText");
                    if (Boolean.parseBoolean(c0203dB.i.m)) {
                        c0203dB.i.h = "false";
                        c0203dB.f = 8;
                    } else {
                        c0203dB.i.h = "true";
                    }
                    rVar.h = c0203dB;
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    l lVarA = o.a(jSONObject5, this.b, true);
                    Intrinsics.checkNotNullExpressionValue(lVarA, "parseLinkType(...)");
                    String strOptString5 = jSONObject5.optString("textNonIAB", "");
                    String strOptString6 = jSONObject5.optString(MessagingConstants.ContentCard.UIKeys.TEXT, "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                        strOptString5 = strOptString6;
                    }
                    lVarA.a.e = strOptString5;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                        lVarA.d = "true";
                    }
                    rVar.m = lVarA;
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
            if (jSONObjectOptJSONObject2 != null) {
                int i3 = this.b;
                String strOptString7 = jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                String strOptString8 = jSONObjectOptJSONObject2.optString("backgroundColorDark");
                if (i3 == 11) {
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString8)) {
                        str = strOptString8;
                    }
                } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString7)) {
                    str = strOptString7;
                }
                Intrinsics.checkNotNullExpressionValue(str, "getColorForMode(...)");
                rVar.a = str;
                if (jSONObjectOptJSONObject2.has("layoutHeight")) {
                    rVar.b = jSONObjectOptJSONObject2.optString("layoutHeight");
                }
                if (jSONObjectOptJSONObject2.has("bannerLinkScreenReaderAriaLabel")) {
                    rVar.w = jSONObjectOptJSONObject2.getString("bannerLinkScreenReaderAriaLabel");
                }
                if (jSONObjectOptJSONObject2.has("openNewViewAriaLabel")) {
                    rVar.x = jSONObjectOptJSONObject2.getString("openNewViewAriaLabel");
                }
                if (jSONObjectOptJSONObject2.has("bannerLandingDescription")) {
                    rVar.y = jSONObjectOptJSONObject2.getString("bannerLandingDescription");
                }
                if (jSONObjectOptJSONObject2.has("linkRoleLabel")) {
                    rVar.z = jSONObjectOptJSONObject2.getString("linkRoleLabel");
                }
                if (!z) {
                    boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("buttonBorderShow");
                    if (jSONObjectOptJSONObject2.has(MessagingConstants.Inbox.UIKeys.LAYOUT)) {
                        rVar.q = jSONObjectOptJSONObject2.optString(MessagingConstants.Inbox.UIKeys.LAYOUT);
                    }
                    if (jSONObjectOptJSONObject2.has("buttonFocusColor")) {
                        String strOptString9 = jSONObjectOptJSONObject2.optString("buttonFocusColor");
                        rVar.i.i = strOptString9;
                        rVar.j.i = strOptString9;
                        rVar.k.i = strOptString9;
                        rVar.s.i = strOptString9;
                        rVar.h.i.i = strOptString9;
                    }
                    if (jSONObjectOptJSONObject2.has("buttonFocusTextColor")) {
                        String strOptString10 = jSONObjectOptJSONObject2.optString("buttonFocusTextColor");
                        C0202c c0202c2 = rVar.i;
                        c0202c2.j = strOptString10;
                        C0202c c0202c3 = rVar.j;
                        c0202c3.j = strOptString10;
                        C0202c c0202c4 = rVar.k;
                        c0202c4.j = strOptString10;
                        C0202c c0202c5 = rVar.h.i;
                        c0202c5.j = strOptString10;
                        C0202c c0202c6 = rVar.s;
                        c0202c6.j = strOptString10;
                        if (zOptBoolean) {
                            c0202c2.k = strOptString10;
                            c0202c3.k = strOptString10;
                            c0202c4.k = strOptString10;
                            c0202c5.k = strOptString10;
                            c0202c6.k = strOptString10;
                            String strE = c0202c2.e();
                            if (strE != null) {
                                rVar.i.d = strE;
                            }
                            String strE2 = rVar.j.e();
                            if (strE2 != null) {
                                rVar.j.d = strE2;
                            }
                            String strE3 = rVar.k.e();
                            if (strE3 != null) {
                                rVar.k.d = strE3;
                            }
                            String strE4 = rVar.h.i.e();
                            if (strE4 != null && strE4.length() != 0) {
                                rVar.h.i.d = strE4;
                            }
                            C0202c c0202c7 = rVar.s;
                            String str2 = c0202c7.c;
                            if (str2 != null) {
                                c0202c7.d = str2;
                            }
                        }
                    }
                    if (jSONObjectOptJSONObject2.has("additionalDescriptionPlacement")) {
                        rVar.r = jSONObjectOptJSONObject2.getString("additionalDescriptionPlacement");
                    }
                }
            }
            if (jSONObjectOptJSONObject.has("logo")) {
                JSONObject jSONObject6 = jSONObjectOptJSONObject.getJSONObject("logo");
                Intrinsics.checkNotNull(jSONObject6);
                m mVar = new m();
                if (jSONObject6.has("url")) {
                    String string3 = jSONObject6.getString("url");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                        mVar.a = "true";
                    }
                    mVar.b = string3;
                }
                rVar.n = mVar;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObjectOptJSONObject3 != null) {
                if (jSONObjectOptJSONObject3.has("title")) {
                    rVar.c = C0204e.c(jSONObjectOptJSONObject3.getJSONObject("title"), this.b);
                }
                if (jSONObjectOptJSONObject3.has("description")) {
                    rVar.e = C0204e.c(jSONObjectOptJSONObject3.getJSONObject("description"), this.b);
                }
                if (jSONObjectOptJSONObject3.has("dpdTitle")) {
                    rVar.d = C0204e.c(jSONObjectOptJSONObject3.getJSONObject("dpdTitle"), this.b);
                }
                if (jSONObjectOptJSONObject3.has("dpdDescription")) {
                    rVar.f = C0204e.c(jSONObjectOptJSONObject3.getJSONObject("dpdDescription"), this.b);
                }
                if (jSONObjectOptJSONObject3.has("additionalDescription")) {
                    rVar.g = C0204e.c(jSONObjectOptJSONObject3.getJSONObject("additionalDescription"), this.b);
                }
            }
            if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject7 = jSONObjectOptJSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
                    Intrinsics.checkNotNull(jSONObject8);
                    int i4 = this.b;
                    Intrinsics.checkNotNullParameter(jSONObject8, "policyLinkData");
                    l lVar = new l();
                    if (jSONObject8.has("url")) {
                        lVar.b = jSONObject8.getString("url");
                    }
                    if (jSONObject8.has("show")) {
                        lVar.d = String.valueOf(jSONObject8.getBoolean("show"));
                    } else {
                        lVar.d = "true";
                    }
                    lVar.a = C0204e.a(jSONObject8, i4, true, null);
                    lVar.e = jSONObject8.optString("linkVoiceOverText");
                    rVar.l = lVar;
                    String str3 = lVar.a.b;
                    if (str3 != null) {
                        rVar.m.a.b = str3;
                    }
                }
            }
        }
        return rVar;
    }

    public final A a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(jSONObject, "pcData");
        Intrinsics.checkNotNullParameter(jSONObject2, "vendorData");
        A a = new A();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pcUIData");
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("vendorListUIData");
        Context context = this.a;
        int i = this.b;
        Intrinsics.checkNotNullParameter(context, "context");
        u uVar = new u();
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            a.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
            a.b = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject3.optString("lineBreakColorDark"));
            a.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
            a.d = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
            a.p = jSONObject3.optString("filterTitleLabel", "Filter List");
            JSONObject jSONObject4 = jSONObjectOptJSONObject.getJSONObject("purposeTree").getJSONObject("styling");
            if (!jSONObject4.has("itemTitle")) {
                strValueOf = "";
            } else {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("itemTitle");
                Intrinsics.checkNotNull(jSONObject5);
                Intrinsics.checkNotNullParameter(jSONObject5, "itemTitleData");
                C c = new C();
                String strA = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), i, jSONObject5.getString("textColorDark"));
                Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
                c.c = strA;
                c.b = n.a(jSONObject5.getString("textAlign"));
                c.a.b = jSONObject5.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
                uVar.I = c;
                strValueOf = String.valueOf(c.c);
                String strOptString = jSONObject3.optString("allowAllConsentText");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                a.s = a(uVar, strValueOf, strOptString);
                jSONObject3.optString("allowAllConsentText");
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("filter");
            if (jSONObjectOptJSONObject3 != null) {
                a.f = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject3.optString("onColor"), this.b, jSONObjectOptJSONObject3.optString("onColorDark"));
                a.g = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject3.optString("color"), this.b, jSONObjectOptJSONObject3.optString("colorDark"));
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("buttons");
                if (jSONObjectOptJSONObject4 != null) {
                    if (jSONObjectOptJSONObject4.has("savePreferencesButton")) {
                        JSONObject jSONObject6 = jSONObjectOptJSONObject4.getJSONObject("savePreferencesButton");
                        a.v = C0204e.b(jSONObject6, this.b);
                        jSONObject6.put(MessagingConstants.ContentCard.UIKeys.TEXT, jSONObjectOptJSONObject3.optString("filterApplyText"));
                        a.w = C0204e.b(jSONObject6, this.b);
                        jSONObject6.put(MessagingConstants.ContentCard.UIKeys.TEXT, jSONObjectOptJSONObject3.optString("filterCloseText"));
                        Intrinsics.checkNotNull(jSONObject6);
                        a.q = a(uVar, strValueOf, jSONObject6);
                    }
                    if (jSONObjectOptJSONObject4.has("backButton")) {
                        JSONObject jSONObject7 = jSONObjectOptJSONObject4.getJSONObject("backButton");
                        Intrinsics.checkNotNull(jSONObject7);
                        Intrinsics.checkNotNullParameter(jSONObject7, "backBtnData");
                        j jVar = new j();
                        jVar.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject7.optString("color"), i, jSONObject7.optString("colorDark"));
                        jVar.b = jSONObject7.optString("backBtnVoiceOverText");
                        a.z = jVar;
                    }
                }
            }
            a.h = strValueOf;
            a.m = strValueOf;
            a.r = a(uVar, strValueOf);
            a.t = a(uVar, strValueOf);
            a.x = strValueOf;
            v vVar = new v();
            C c2 = new C();
            String str = uVar.I.c;
            if (str != null) {
                c2.c = str;
            }
            vVar.a = c2;
            a.y = vVar;
        }
        if (jSONObjectOptJSONObject2 != null) {
            JSONObject jSONObject8 = jSONObjectOptJSONObject2.getJSONObject(OTVendorListMode.GENERAL);
            JSONObject jSONObjectOptJSONObject5 = jSONObject8.optJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR);
            if (jSONObjectOptJSONObject5 != null) {
                B bA = a(jSONObjectOptJSONObject5, this.b);
                a.u = bA;
                bA.k = jSONObjectOptJSONObject5.optString("searchNoResultsFoundText");
            }
            a.i = jSONObject8.optString("pageHeaderTitle");
            a.y.a.e = jSONObject8.optString("pageHeaderTitle");
            a.j = jSONObject8.optString("iabVendorsTitle");
            a.k = jSONObject8.optString("googleVendorsTitle");
            a.l = jSONObject8.optString("generalVendorsTitle");
            if (!z) {
                a.n = jSONObject8.optString("filterVendorListTitle", "Filter Vendor List");
                a.A.d = jSONObject8.optBoolean("showFilterIcon") ? 0 : 8;
            }
        }
        return a;
    }

    public final w a(JSONObject jSONObject) throws JSONException {
        String strValueOf;
        String string;
        Intrinsics.checkNotNullParameter(jSONObject, "pcData");
        w wVar = new w();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pcUIData");
        e eVar = new e(this.b, this.a);
        u uVar = new u();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            wVar.a = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject2.optString("backgroundColorDark"));
            wVar.b = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject2.optString("lineBreakColorDark"));
            wVar.j = jSONObject2.optString("filterSDKListTitle", "Filter SDK List");
            wVar.t.a = jSONObject2.optString("filterAriaLabel");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR);
            if (jSONObjectOptJSONObject2 != null) {
                B bA = a(jSONObjectOptJSONObject2, this.b);
                wVar.n = bA;
                bA.k = jSONObjectOptJSONObject2.optString("searchNoResultsFoundText");
            }
            wVar.u = jSONObject2.optString("filterTitleLabel", "Filter List");
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject("purposeTree");
            JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("styling") : null;
            if (jSONObject4 == null || !jSONObject4.has("itemTitle")) {
                strValueOf = "";
            } else {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("itemTitle");
                Intrinsics.checkNotNull(jSONObject5);
                C cD = eVar.d(jSONObject5);
                uVar.I = cD;
                strValueOf = String.valueOf(cD.c);
                JSONObject jSONObject6 = jSONObject4.getJSONObject(ResortConfigurationModel.HEADER_TITLE_KEY);
                C c = new C();
                if (jSONObject6 != null) {
                    eVar.a(jSONObject6, c);
                }
                if (jSONObject6 != null && (string = jSONObject6.getString(MessagingConstants.ContentCard.UIKeys.TEXT)) != null) {
                    c.e = string;
                }
                wVar.l = a(uVar, String.valueOf(c.c));
                String strOptString = jSONObject2.optString("allowAllConsentText");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                wVar.m = a(uVar, strValueOf, strOptString);
            }
            if (jSONObject4 != null && jSONObject4.has("itemDetailsLinks")) {
                JSONObject jSONObject7 = jSONObject4.getJSONObject("itemDetailsLinks");
                wVar.f = jSONObject7 != null ? jSONObject7.optString("sdkListText") : null;
            }
            if (jSONObject4 != null && jSONObject4.has("itemDetailsConsentCheckboxInfo")) {
                JSONObject jSONObject8 = jSONObject4.getJSONObject("itemDetailsConsentCheckboxInfo");
                wVar.g = jSONObject8 != null ? jSONObject8.optString("interactionChoiceText") : null;
                wVar.h = jSONObject8 != null ? jSONObject8.optString("activeText") : null;
                wVar.i = jSONObject8 != null ? jSONObject8.optString("inActiveText") : null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("filter");
            if (jSONObjectOptJSONObject3 != null) {
                wVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject3.optString("onColor"), this.b, jSONObjectOptJSONObject3.optString("onColorDark"));
                wVar.d = com.onetrust.otpublishers.headless.UI.UIProperty.g.a(jSONObjectOptJSONObject3.optString("color"), this.b, jSONObjectOptJSONObject3.optString("colorDark"));
                wVar.t.b = jSONObjectOptJSONObject3.optString("filterSelectedAriaLabel");
                wVar.t.c = jSONObjectOptJSONObject3.optString("filterUnSelectedAriaLabel");
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("buttons");
            if (jSONObjectOptJSONObject4 != null) {
                if (jSONObjectOptJSONObject4.has("savePreferencesButton")) {
                    JSONObject jSONObject9 = jSONObjectOptJSONObject4.getJSONObject("savePreferencesButton");
                    jSONObject9.put(MessagingConstants.ContentCard.UIKeys.TEXT, jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("filterApplyText") : null);
                    wVar.r = C0204e.b(jSONObject9, this.b);
                    jSONObject9.put(MessagingConstants.ContentCard.UIKeys.TEXT, jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("filterCloseText") : null);
                    Intrinsics.checkNotNull(jSONObject9);
                    wVar.p = a(uVar, strValueOf, jSONObject9);
                }
                if (jSONObjectOptJSONObject4.has("backButton") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject4.getJSONObject("backButton"))) {
                    JSONObject jSONObject10 = jSONObjectOptJSONObject4.getJSONObject("backButton");
                    Intrinsics.checkNotNullExpressionValue(jSONObject10, "getJSONObject(...)");
                    wVar.s = eVar.c(jSONObject10);
                }
            }
            wVar.e = strValueOf;
            wVar.o = strValueOf;
            wVar.q = a(uVar, strValueOf);
            wVar.k = a(uVar, strValueOf);
        }
        return wVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public static B a(JSONObject jSONObject, int i) {
        Intrinsics.checkNotNullParameter(jSONObject, "searchbarPropertyData");
        B b = new B();
        String str = "";
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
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
            Intrinsics.checkNotNullExpressionValue(strOptString, "getColorForMode(...)");
            b.b = strOptString;
            b.c = strOptString;
            b.d = strOptString;
            b.f = strOptString;
        }
        if (jSONObject.has("backgroundColorDark")) {
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString4 = jSONObject.optString("backgroundColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                str = strOptString3;
            }
            Intrinsics.checkNotNullExpressionValue(str, "getColorForMode(...)");
            b.a = str;
        }
        b.i = jSONObject.optString("searchPlaceholderText");
        return b;
    }

    public static C a(u uVar, String str, String str2) {
        C c = new C();
        c.c = str;
        i iVar = new i();
        String str3 = uVar.I.a.b;
        if (str3 != null) {
            iVar.b = str3;
        }
        c.a = iVar;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            c.d = "true";
            c.e = str2;
        }
        return c;
    }

    public static C a(u uVar, String str) {
        C c = new C();
        c.c = str;
        i iVar = new i();
        String str2 = uVar.I.a.b;
        if (str2 != null) {
            iVar.b = str2;
        }
        c.a = iVar;
        return c;
    }

    public static C a(u uVar, String str, JSONObject jSONObject) {
        C c = new C();
        c.c = str;
        i iVar = new i();
        String str2 = uVar.I.a.b;
        if (str2 != null) {
            iVar.b = str2;
        }
        c.a = iVar;
        if (jSONObject.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
            c.e = jSONObject.optString(MessagingConstants.ContentCard.UIKeys.TEXT, "");
        }
        return c;
    }
}
