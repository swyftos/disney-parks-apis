package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.v;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w;
import com.twilio.voice.EventKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPDataHandler.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPDataHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1028:1\n1#2:1029\n*E\n"})
public final class d {
    public final Context a;
    public final int b;

    public d(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    /* JADX WARN: Code duplicated, block: B:114:0x029c  */
    /* JADX WARN: Code duplicated, block: B:12:0x005e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0146  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:92:0x021e  */
    public final r a(boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        JSONObject jSONObject;
        String str;
        String str2;
        r rVar = new r();
        Context context = this.a;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = h.a;
        String str3 = "";
        if (z3) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z2 = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        String string2 = sharedPreferences.getString("OT_CMP_BANNER_DATA", null);
        if (string2 == null || string2.length() <= 1) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(string2).optJSONObject("bannerUIData");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    rVar.i = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.a(this.b, jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                } else if (!z) {
                    rVar.i.l = 8;
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    rVar.j = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.a(this.b, jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                } else if (!z) {
                    rVar.j.l = 8;
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                    C0150c c0150cA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.a(this.b, jSONObject3);
                    if (jSONObject3.has("showAsLink")) {
                        c0150cA.m = String.valueOf(jSONObject3.getBoolean("showAsLink"));
                    }
                    int i = this.b;
                    String strOptString = jSONObject3.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    jSONObject = jSONObjectOptJSONObject;
                    String strOptString2 = jSONObject3.optString("textColorDark");
                    if (i == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                            strOptString2 = "";
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                        strOptString2 = "";
                    } else {
                        strOptString2 = strOptString;
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "getColorForMode(...)");
                    if (z) {
                        c0150cA.d = strOptString2;
                    }
                    rVar.k = c0150cA;
                    if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                        rVar.s = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.a(this.b, jSONObject3);
                    } else {
                        rVar.s.l = 8;
                    }
                } else {
                    jSONObject = jSONObjectOptJSONObject;
                    if (!z) {
                        rVar.k.l = 8;
                    }
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    C0150c c0150c = rVar.s;
                    c0150c.g = jSONObject4.optString("text");
                    c0150c.c = jSONObject4.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    c0150c.b = jSONObject4.optString("color");
                    c0150c.n = jSONObject4.optInt("position");
                }
                if (!z) {
                    rVar.h = new f(this.b, this.a).b(jSONObject2);
                    if (!jSONObject2.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                        rVar.s.l = 8;
                    }
                } else if (jSONObject2.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject5 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    int i2 = this.b;
                    C0151d c0151d = new C0151d();
                    if (jSONObject5.has("show")) {
                        c0151d.d = jSONObject5.getString("show");
                    }
                    if (jSONObject5.has("showText")) {
                        c0151d.c = jSONObject5.getString("showText");
                    }
                    String strOptString3 = jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    String strOptString4 = jSONObject5.optString("textColorDark");
                    if (i2 == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString4)) {
                            str = "";
                        } else {
                            str = strOptString4;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                        str = "";
                    } else {
                        str = strOptString3;
                    }
                    c0151d.a = str;
                    c0151d.e = str;
                    C0150c c0150c2 = new C0150c();
                    String strOptString5 = jSONObject5.optString("color");
                    String strOptString6 = jSONObject5.optString("colorDark");
                    if (i2 == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString6)) {
                            str2 = "";
                        } else {
                            str2 = strOptString6;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString5)) {
                        str2 = "";
                    } else {
                        str2 = strOptString5;
                    }
                    c0150c2.b = str2;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i();
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                        iVar.b = jSONObject5.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
                    }
                    c0150c2.a = iVar;
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                        c0150c2.f = jSONObject5.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
                    }
                    if (jSONObject5.has("showAsLink")) {
                        c0150c2.h = String.valueOf(!jSONObject5.getBoolean("showAsLink"));
                        c0150c2.m = String.valueOf(jSONObject5.getBoolean("showAsLink"));
                    }
                    if (jSONObject5.has("text")) {
                        c0150c2.g = jSONObject5.getString("text");
                    }
                    c0151d.i = c0150c2;
                    Intrinsics.checkNotNullExpressionValue(c0151d, "parseCloseButton(...)");
                    c0151d.d = "true";
                    int i3 = this.b;
                    String strOptString7 = jSONObject5.optString("imgcolor");
                    String strOptString8 = jSONObject5.optString("imgcolorDark");
                    if (i3 == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString8)) {
                            strOptString7 = "";
                        } else {
                            strOptString7 = strOptString8;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString7)) {
                        strOptString7 = "";
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "getColorForMode(...)");
                    c0151d.e = strOptString7;
                    c0151d.i.g = jSONObject5.optString("text");
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar = c0151d.h;
                    jVar.a = strOptString7;
                    jVar.b = jSONObject5.optString("closeBtnVoiceOverText");
                    if (Boolean.parseBoolean(c0151d.i.m)) {
                        c0151d.i.h = "false";
                        c0151d.f = 8;
                    } else {
                        c0151d.i.h = "true";
                    }
                    rVar.h = c0151d;
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    JSONObject jSONObject6 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    int i4 = this.b;
                    l lVar = new l();
                    if (jSONObject6.has(EventKeys.URL)) {
                        lVar.b = jSONObject6.getString(EventKeys.URL);
                    }
                    if (jSONObject6.has("show")) {
                        lVar.c = String.valueOf(jSONObject6.getBoolean("show"));
                    }
                    lVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.c(i4, jSONObject6);
                    Intrinsics.checkNotNullExpressionValue(lVar, "parseLinkType(...)");
                    String strOptString9 = jSONObject6.optString("textNonIAB", "");
                    String strOptString10 = jSONObject6.optString("text", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString9)) {
                        strOptString9 = strOptString10;
                    }
                    lVar.a.e = strOptString9;
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString9)) {
                        lVar.c = "true";
                    }
                    rVar.m = lVar;
                }
            } else {
                jSONObject = jSONObjectOptJSONObject;
            }
            JSONObject jSONObject7 = jSONObject;
            JSONObject jSONObjectOptJSONObject2 = jSONObject7.optJSONObject(OTVendorListMode.GENERAL);
            if (jSONObjectOptJSONObject2 != null) {
                int i5 = this.b;
                String strOptString11 = jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                String strOptString12 = jSONObjectOptJSONObject2.optString("backgroundColorDark");
                if (i5 == 11) {
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString12)) {
                        str3 = strOptString12;
                    }
                } else if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString11)) {
                    str3 = strOptString11;
                }
                Intrinsics.checkNotNullExpressionValue(str3, "getColorForMode(...)");
                rVar.a = str3;
                if (jSONObjectOptJSONObject2.has("layoutHeight")) {
                    rVar.b = jSONObjectOptJSONObject2.optString("layoutHeight");
                }
                if (jSONObjectOptJSONObject2.has("bannerLinkScreenReaderAriaLabel")) {
                    rVar.v = jSONObjectOptJSONObject2.getString("bannerLinkScreenReaderAriaLabel");
                }
                if (jSONObjectOptJSONObject2.has("openNewViewAriaLabel")) {
                    rVar.w = jSONObjectOptJSONObject2.getString("openNewViewAriaLabel");
                }
                if (jSONObjectOptJSONObject2.has("bannerLandingDescription")) {
                    rVar.x = jSONObjectOptJSONObject2.getString("bannerLandingDescription");
                }
                if (jSONObjectOptJSONObject2.has("linkRoleLabel")) {
                    rVar.y = jSONObjectOptJSONObject2.getString("linkRoleLabel");
                }
                if (!z) {
                    boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("buttonBorderShow");
                    if (jSONObjectOptJSONObject2.has("layout")) {
                        rVar.q = jSONObjectOptJSONObject2.optString("layout");
                    }
                    if (jSONObjectOptJSONObject2.has("buttonFocusColor")) {
                        String strOptString13 = jSONObjectOptJSONObject2.optString("buttonFocusColor");
                        rVar.i.i = strOptString13;
                        rVar.j.i = strOptString13;
                        rVar.k.i = strOptString13;
                        rVar.s.i = strOptString13;
                        rVar.h.i.i = strOptString13;
                    }
                    if (jSONObjectOptJSONObject2.has("buttonFocusTextColor")) {
                        String strOptString14 = jSONObjectOptJSONObject2.optString("buttonFocusTextColor");
                        C0150c c0150c3 = rVar.i;
                        c0150c3.j = strOptString14;
                        C0150c c0150c4 = rVar.j;
                        c0150c4.j = strOptString14;
                        C0150c c0150c5 = rVar.k;
                        c0150c5.j = strOptString14;
                        C0150c c0150c6 = rVar.h.i;
                        c0150c6.j = strOptString14;
                        C0150c c0150c7 = rVar.s;
                        c0150c7.j = strOptString14;
                        if (zOptBoolean) {
                            c0150c3.k = strOptString14;
                            c0150c4.k = strOptString14;
                            c0150c5.k = strOptString14;
                            c0150c6.k = strOptString14;
                            c0150c7.k = strOptString14;
                            String str4 = c0150c3.c;
                            if (str4 != null) {
                                c0150c3.d = str4;
                            }
                            String str5 = c0150c4.c;
                            if (str5 != null) {
                                c0150c4.d = str5;
                            }
                            String str6 = c0150c5.c;
                            if (str6 != null) {
                                c0150c5.d = str6;
                            }
                            String str7 = c0150c6.c;
                            if (str7 != null && str7.length() != 0) {
                                rVar.h.i.d = str7;
                            }
                            C0150c c0150c8 = rVar.s;
                            String str8 = c0150c8.c;
                            if (str8 != null) {
                                c0150c8.d = str8;
                            }
                        }
                    }
                    if (jSONObjectOptJSONObject2.has("additionalDescriptionPlacement")) {
                        rVar.r = jSONObjectOptJSONObject2.getString("additionalDescriptionPlacement");
                    }
                }
            }
            if (jSONObject7.has("logo")) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject("logo");
                Intrinsics.checkNotNull(jSONObject8);
                m mVar = new m();
                if (jSONObject8.has(EventKeys.URL)) {
                    String string3 = jSONObject8.getString(EventKeys.URL);
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string3)) {
                        mVar.a = "true";
                    }
                    mVar.b = string3;
                }
                rVar.n = mVar;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject7.optJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObjectOptJSONObject3 != null) {
                if (jSONObjectOptJSONObject3.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    rVar.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.b(this.b, jSONObjectOptJSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
                }
                if (jSONObjectOptJSONObject3.has("description")) {
                    rVar.e = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.b(this.b, jSONObjectOptJSONObject3.getJSONObject("description"));
                }
                if (jSONObjectOptJSONObject3.has("dpdTitle")) {
                    rVar.d = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.b(this.b, jSONObjectOptJSONObject3.getJSONObject("dpdTitle"));
                }
                if (jSONObjectOptJSONObject3.has("dpdDescription")) {
                    rVar.f = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.b(this.b, jSONObjectOptJSONObject3.getJSONObject("dpdDescription"));
                }
                if (jSONObjectOptJSONObject3.has("additionalDescription")) {
                    rVar.g = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.b(this.b, jSONObjectOptJSONObject3.getJSONObject("additionalDescription"));
                }
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject9 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject9.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    JSONObject jSONObject10 = jSONObject9.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
                    Intrinsics.checkNotNull(jSONObject10);
                    int i6 = this.b;
                    Intrinsics.checkNotNullParameter(jSONObject10, "policyLinkData");
                    l lVar2 = new l();
                    if (jSONObject10.has(EventKeys.URL)) {
                        lVar2.b = jSONObject10.getString(EventKeys.URL);
                    }
                    if (jSONObject10.has("show")) {
                        lVar2.c = String.valueOf(jSONObject10.getBoolean("show"));
                    } else {
                        lVar2.c = "true";
                    }
                    lVar2.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.c(i6, jSONObject10);
                    lVar2.d = jSONObject10.optString("linkVoiceOverText");
                    rVar.l = lVar2;
                    String str9 = lVar2.a.b;
                    if (str9 != null) {
                        rVar.m.a.b = str9;
                    }
                }
            }
        }
        return rVar;
    }

    public final A a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        String strValueOf;
        C c;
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
            a.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
            a.b = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject3.optString("lineBreakColorDark"));
            a.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
            a.d = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
            a.o = jSONObject3.optString("filterTitleLabel", "Filter List");
            JSONObject jSONObject4 = jSONObjectOptJSONObject.getJSONObject("purposeTree").getJSONObject("styling");
            if (!jSONObject4.has("itemTitle")) {
                strValueOf = "";
            } else {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("itemTitle");
                if (jSONObject5 == null) {
                    c = new C();
                } else {
                    C c2 = new C();
                    String strA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), i, jSONObject5.optString("textColorDark"));
                    Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
                    c2.c = strA;
                    c2.b = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(jSONObject5.optString("textAlign"));
                    c2.a.b = jSONObject5.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
                    c = c2;
                }
                uVar.G = c;
                strValueOf = String.valueOf(c.c);
                String strOptString = jSONObject3.optString("allowAllConsentText");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                a.t = a(uVar, strValueOf, strOptString);
                jSONObject3.optString("allowAllConsentText");
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("filter");
            if (jSONObjectOptJSONObject3 != null) {
                a.f = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject3.optString("onColor"), this.b, jSONObjectOptJSONObject3.optString("onColorDark"));
                a.g = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject3.optString("color"), this.b, jSONObjectOptJSONObject3.optString("colorDark"));
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObjectOptJSONObject4 != null) {
                    if (jSONObjectOptJSONObject4.has("savePreferencesButton")) {
                        JSONObject jSONObject6 = jSONObjectOptJSONObject4.getJSONObject("savePreferencesButton");
                        a.w = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.a(this.b, jSONObject6);
                        jSONObject6.put("text", jSONObjectOptJSONObject3.optString("filterApplyText", "Apply"));
                        a.x = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.a(this.b, jSONObject6);
                        jSONObject6.put("text", jSONObjectOptJSONObject3.optString("filterCloseText"));
                        Intrinsics.checkNotNull(jSONObject6);
                        a.r = a(uVar, strValueOf, jSONObject6);
                    }
                    if (jSONObjectOptJSONObject4.has("backButton")) {
                        JSONObject jSONObject7 = jSONObjectOptJSONObject4.getJSONObject("backButton");
                        Intrinsics.checkNotNull(jSONObject7);
                        Intrinsics.checkNotNullParameter(jSONObject7, "backBtnData");
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j();
                        jVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject7.optString("color"), i, jSONObject7.optString("colorDark"));
                        jVar.b = jSONObject7.optString("backBtnVoiceOverText");
                        a.A = jVar;
                    }
                }
            }
            a.h = strValueOf;
            a.m = strValueOf;
            a.s = a(uVar, strValueOf);
            a.u = a(uVar, strValueOf);
            a.y = strValueOf;
            v vVar = new v();
            C c3 = new C();
            String str = uVar.G.c;
            if (str != null) {
                c3.c = str;
            }
            vVar.a = c3;
            a.z = vVar;
            a.p = jSONObject3.optString("vendorsTypeHeader", "Vendor's Type");
            a.q = jSONObject3.optString("purposesHeader", "Purposes");
        }
        if (jSONObjectOptJSONObject2 != null) {
            JSONObject jSONObject8 = jSONObjectOptJSONObject2.getJSONObject(OTVendorListMode.GENERAL);
            JSONObject jSONObjectOptJSONObject5 = jSONObject8.optJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR);
            if (jSONObjectOptJSONObject5 != null) {
                B bA = a(this.b, jSONObjectOptJSONObject5);
                a.v = bA;
                bA.k = jSONObjectOptJSONObject5.optString("searchNoResultsFoundText");
            }
            a.i = jSONObject8.optString("pageHeaderTitle");
            a.z.a.e = jSONObject8.optString("pageHeaderTitle");
            a.j = jSONObject8.optString("iabVendorsTitle");
            a.k = jSONObject8.optString("googleVendorsTitle");
            a.l = jSONObject8.optString("generalVendorsTitle");
            if (!z) {
                a.n = jSONObject8.optString("filterVendorListTitle", "Filter Vendor List");
                a.B.d = jSONObject8.optBoolean("showFilterIcon") ? 0 : 8;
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
        f fVar = new f(this.b, this.a);
        u uVar = new u();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            wVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject2.optString("backgroundColorDark"));
            wVar.b = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject2.optString("lineBreakColorDark"));
            wVar.j = jSONObject2.optString("filterSDKListTitle", "Filter SDK List");
            wVar.v = jSONObject2.optString("purposesHeader", "Purposes");
            wVar.t.a = jSONObject2.optString("filterAriaLabel");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR);
            if (jSONObjectOptJSONObject2 != null) {
                B bA = a(this.b, jSONObjectOptJSONObject2);
                wVar.n = bA;
                bA.k = jSONObjectOptJSONObject2.optString("searchNoResultsFoundText");
            }
            wVar.u = jSONObject2.optString("filterTitleLabel", "Filter List");
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject("purposeTree");
            JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("styling") : null;
            if (jSONObject4 == null || !jSONObject4.has("itemTitle")) {
                strValueOf = "";
            } else {
                C cD = fVar.d(jSONObject4.getJSONObject("itemTitle"));
                uVar.G = cD;
                strValueOf = String.valueOf(cD.c);
                JSONObject jSONObject5 = jSONObject4.getJSONObject("headerTitle");
                C c = new C();
                if (jSONObject5 != null) {
                    fVar.a(jSONObject5, c);
                }
                if (jSONObject5 != null && (string = jSONObject5.getString("text")) != null) {
                    c.e = string;
                }
                wVar.l = a(uVar, String.valueOf(c.c));
                String strOptString = jSONObject2.optString("allowAllConsentText");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                wVar.m = a(uVar, strValueOf, strOptString);
            }
            if (jSONObject4 != null && jSONObject4.has("itemDetailsLinks")) {
                JSONObject jSONObject6 = jSONObject4.getJSONObject("itemDetailsLinks");
                wVar.f = jSONObject6 != null ? jSONObject6.optString("sdkListText") : null;
            }
            if (jSONObject4 != null && jSONObject4.has("itemDetailsConsentCheckboxInfo")) {
                JSONObject jSONObject7 = jSONObject4.getJSONObject("itemDetailsConsentCheckboxInfo");
                wVar.g = jSONObject7 != null ? jSONObject7.optString("interactionChoiceText") : null;
                wVar.h = jSONObject7 != null ? jSONObject7.optString("activeText") : null;
                wVar.i = jSONObject7 != null ? jSONObject7.optString("inActiveText") : null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("filter");
            if (jSONObjectOptJSONObject3 != null) {
                wVar.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject3.optString("onColor"), this.b, jSONObjectOptJSONObject3.optString("onColorDark"));
                wVar.d = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject3.optString("color"), this.b, jSONObjectOptJSONObject3.optString("colorDark"));
                wVar.t.b = jSONObjectOptJSONObject3.optString("filterSelectedAriaLabel");
                wVar.t.c = jSONObjectOptJSONObject3.optString("filterUnSelectedAriaLabel");
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObjectOptJSONObject4 != null) {
                if (jSONObjectOptJSONObject4.has("savePreferencesButton")) {
                    JSONObject jSONObject8 = jSONObjectOptJSONObject4.getJSONObject("savePreferencesButton");
                    jSONObject8.put("text", jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("filterApplyText") : null);
                    wVar.r = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.e.a(this.b, jSONObject8);
                    jSONObject8.put("text", jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("filterCloseText") : null);
                    Intrinsics.checkNotNull(jSONObject8);
                    wVar.p = a(uVar, strValueOf, jSONObject8);
                }
                if (jSONObjectOptJSONObject4.has("backButton") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject4.getJSONObject("backButton"))) {
                    JSONObject jSONObject9 = jSONObjectOptJSONObject4.getJSONObject("backButton");
                    Intrinsics.checkNotNullExpressionValue(jSONObject9, "getJSONObject(...)");
                    wVar.s = fVar.c(jSONObject9);
                }
            }
            wVar.e = strValueOf;
            wVar.o = strValueOf;
            wVar.q = a(uVar, strValueOf);
            wVar.k = a(uVar, strValueOf);
        }
        return wVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    public static B a(int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "searchbarPropertyData");
        B b = new B();
        String str = "";
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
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
                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i();
        String str3 = uVar.G.a.b;
        if (str3 != null) {
            iVar.b = str3;
        }
        c.a = iVar;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
            c.d = "true";
            c.e = str2;
        }
        return c;
    }

    public static C a(u uVar, String str) {
        C c = new C();
        c.c = str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i();
        String str2 = uVar.G.a.b;
        if (str2 != null) {
            iVar.b = str2;
        }
        c.a = iVar;
        return c;
    }

    public static C a(u uVar, String str, JSONObject jSONObject) {
        C c = new C();
        c.c = str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i();
        String str2 = uVar.G.a.b;
        if (str2 != null) {
            iVar.b = str2;
        }
        c.a = iVar;
        if (jSONObject.has("text")) {
            c.e = jSONObject.optString("text", "");
        }
        return c;
    }
}
