package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.a0;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import com.onetrust.otpublishers.headless.UI.UIProperty.r;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPDataHandler.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPDataHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1022:1\n1#2:1023\n*E\n"})
public final class c {
    public final Context a;
    public final int b;

    public c(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    public static com.onetrust.otpublishers.headless.UI.UIProperty.b b(JSONObject jSONObject, int i) {
        Intrinsics.checkNotNullParameter(jSONObject, "searchbarPropertyData");
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVar = new com.onetrust.otpublishers.headless.UI.UIProperty.b();
        String str = "";
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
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
            Intrinsics.checkNotNullExpressionValue(strOptString, "getColorForMode(...)");
            bVar.b = strOptString;
            bVar.c = strOptString;
            bVar.d = strOptString;
            bVar.f = strOptString;
        }
        if (jSONObject.has("backgroundColorDark")) {
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString4 = jSONObject.optString("backgroundColorDark");
            if (i == 11) {
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                str = strOptString3;
            }
            Intrinsics.checkNotNullExpressionValue(str, "getColorForMode(...)");
            bVar.a = str;
        }
        bVar.i = jSONObject.optString("searchPlaceholderText");
        return bVar;
    }

    public static com.onetrust.otpublishers.headless.UI.UIProperty.c c(z zVar, String str) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        cVar.c = str;
        n nVar = new n();
        String str2 = zVar.I.a.b;
        if (str2 != null) {
            nVar.b = str2;
        }
        cVar.a = nVar;
        return cVar;
    }

    public static com.onetrust.otpublishers.headless.UI.UIProperty.c d(z zVar, String str, String str2) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        cVar.c = str;
        n nVar = new n();
        String str3 = zVar.I.a.b;
        if (str3 != null) {
            nVar.b = str3;
        }
        cVar.a = nVar;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            cVar.d = "true";
            cVar.e = str2;
        }
        return cVar;
    }

    public static com.onetrust.otpublishers.headless.UI.UIProperty.c e(z zVar, String str, JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        cVar.c = str;
        n nVar = new n();
        String str2 = zVar.I.a.b;
        if (str2 != null) {
            nVar.b = str2;
        }
        cVar.a = nVar;
        if (jSONObject.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
            cVar.e = jSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
        }
        return cVar;
    }

    public final com.onetrust.otpublishers.headless.UI.UIProperty.a a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(jSONObject, "pcData");
        Intrinsics.checkNotNullParameter(jSONObject2, "vendorData");
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = new com.onetrust.otpublishers.headless.UI.UIProperty.a();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pcUIData");
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("vendorListUIData");
        Context context = this.a;
        int i = this.b;
        Intrinsics.checkNotNullParameter(context, "context");
        z zVar = new z();
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            aVar.a = l.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
            aVar.b = l.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject3.optString("lineBreakColorDark"));
            aVar.c = l.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
            aVar.d = l.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
            aVar.p = jSONObject3.optString("filterTitleLabel", "Filter List");
            JSONObject jSONObject4 = jSONObjectOptJSONObject.getJSONObject("purposeTree").getJSONObject("styling");
            if (jSONObject4.has("itemTitle")) {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("itemTitle");
                Intrinsics.checkNotNull(jSONObject5);
                Intrinsics.checkNotNullParameter(jSONObject5, "itemTitleData");
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                String strA = l.a(jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), i, jSONObject5.getString("textColorDark"));
                Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
                cVar.c = strA;
                cVar.b = m.g(jSONObject5.getString("textAlign"));
                cVar.a.b = jSONObject5.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
                zVar.I = cVar;
                strValueOf = String.valueOf(cVar.c);
                String strOptString = jSONObject3.optString("allowAllConsentText");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                aVar.s = d(zVar, strValueOf, strOptString);
                jSONObject3.optString("allowAllConsentText");
            } else {
                strValueOf = "";
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("filter");
            if (jSONObjectOptJSONObject3 != null) {
                aVar.f = l.a(jSONObjectOptJSONObject3.optString("onColor"), this.b, jSONObjectOptJSONObject3.optString("onColorDark"));
                aVar.g = l.a(jSONObjectOptJSONObject3.optString("color"), this.b, jSONObjectOptJSONObject3.optString("colorDark"));
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObjectOptJSONObject4 != null) {
                    if (jSONObjectOptJSONObject4.has("savePreferencesButton")) {
                        JSONObject jSONObject6 = jSONObjectOptJSONObject4.getJSONObject("savePreferencesButton");
                        aVar.v = j.e(jSONObject6, this.b);
                        jSONObject6.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, jSONObjectOptJSONObject3.optString("filterApplyText"));
                        aVar.w = j.e(jSONObject6, this.b);
                        jSONObject6.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, jSONObjectOptJSONObject3.optString("filterCloseText"));
                        Intrinsics.checkNotNull(jSONObject6);
                        aVar.q = e(zVar, strValueOf, jSONObject6);
                    }
                    if (jSONObjectOptJSONObject4.has("backButton")) {
                        JSONObject jSONObject7 = jSONObjectOptJSONObject4.getJSONObject("backButton");
                        Intrinsics.checkNotNull(jSONObject7);
                        Intrinsics.checkNotNullParameter(jSONObject7, "backBtnData");
                        o oVar = new o();
                        oVar.a = l.a(jSONObject7.optString("color"), i, jSONObject7.optString("colorDark"));
                        oVar.b = jSONObject7.optString("backBtnVoiceOverText");
                        aVar.z = oVar;
                    }
                }
            }
            aVar.h = strValueOf;
            aVar.m = strValueOf;
            aVar.r = c(zVar, strValueOf);
            aVar.t = c(zVar, strValueOf);
            aVar.x = strValueOf;
            a0 a0Var = new a0();
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
            String str = zVar.I.c;
            if (str != null) {
                cVar2.c = str;
            }
            a0Var.a = cVar2;
            aVar.y = a0Var;
        }
        if (jSONObjectOptJSONObject2 != null) {
            JSONObject jSONObject8 = jSONObjectOptJSONObject2.getJSONObject(OTVendorListMode.GENERAL);
            JSONObject jSONObjectOptJSONObject5 = jSONObject8.optJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR);
            if (jSONObjectOptJSONObject5 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.b bVarB = b(jSONObjectOptJSONObject5, this.b);
                aVar.u = bVarB;
                bVarB.k = jSONObjectOptJSONObject5.optString("searchNoResultsFoundText");
            }
            aVar.i = jSONObject8.optString("pageHeaderTitle");
            aVar.y.a.e = jSONObject8.optString("pageHeaderTitle");
            aVar.j = jSONObject8.optString("iabVendorsTitle");
            aVar.k = jSONObject8.optString("googleVendorsTitle");
            aVar.l = jSONObject8.optString("generalVendorsTitle");
            if (!z) {
                aVar.n = jSONObject8.optString("filterVendorListTitle");
                aVar.A.d = jSONObject8.optBoolean("showFilterIcon") ? 0 : 8;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    /* JADX WARN: Code duplicated, block: B:12:0x005e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x013b  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c5  */
    public final w f(boolean z) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        w wVar = new w();
        Context context = this.a;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = h.a;
        String str = "";
        if (z3) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z2 = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z2) {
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
            if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject = jSONObjectOptJSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                if (jSONObject.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    wVar.i = j.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), this.b);
                } else if (!z) {
                    wVar.i.b(8);
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    wVar.j = j.e(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), this.b);
                } else if (!z) {
                    wVar.j.b(8);
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                    com.onetrust.otpublishers.headless.UI.UIProperty.h hVarE = j.e(jSONObject2, this.b);
                    if (jSONObject2.has("showAsLink")) {
                        hVarE.m = String.valueOf(jSONObject2.getBoolean("showAsLink"));
                    }
                    int i = this.b;
                    String strOptString = jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    String strOptString2 = jSONObject2.optString("textColorDark");
                    if (i == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                            strOptString2 = "";
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                        strOptString2 = "";
                    } else {
                        strOptString2 = strOptString;
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "getColorForMode(...)");
                    if (z) {
                        hVarE.d = strOptString2;
                    }
                    wVar.k = hVarE;
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                        wVar.s = j.e(jSONObject2, this.b);
                    } else {
                        wVar.s.l = 8;
                    }
                } else if (!z) {
                    wVar.k.b(8);
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = wVar.s;
                    hVar2.g = jSONObject3.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                    hVar2.c = jSONObject3.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    hVar2.b = jSONObject3.optString("color");
                    hVar2.n = jSONObject3.optInt("position");
                }
                if (!z) {
                    wVar.h = new e(this.b, this.a).i(jSONObject);
                    if (!jSONObject.has("OTServerKeys.Keys.MOBILE_DATA_VENDOR_LIST")) {
                        wVar.s.l = 8;
                    }
                } else if (jSONObject.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    com.onetrust.otpublishers.headless.UI.UIProperty.i iVarJ = t.j(jSONObject4, this.b);
                    Intrinsics.checkNotNullExpressionValue(iVarJ, "parseCloseButton(...)");
                    iVarJ.d = "true";
                    int i2 = this.b;
                    String strOptString3 = jSONObject4.optString("imgcolor");
                    String strOptString4 = jSONObject4.optString("imgcolorDark");
                    if (i2 == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                            strOptString3 = "";
                        } else {
                            strOptString3 = strOptString4;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                        strOptString3 = "";
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "getColorForMode(...)");
                    iVarJ.e = strOptString3;
                    iVarJ.i.g = jSONObject4.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                    o oVar = iVarJ.h;
                    oVar.a = strOptString3;
                    oVar.b = jSONObject4.optString("closeBtnVoiceOverText");
                    if (Boolean.parseBoolean(iVarJ.i.m)) {
                        iVarJ.i.h = "false";
                        iVarJ.f = 8;
                    } else {
                        iVarJ.i.h = "true";
                    }
                    wVar.h = iVarJ;
                }
                if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    q qVarF = t.f(jSONObject5, this.b, true);
                    Intrinsics.checkNotNullExpressionValue(qVarF, "parseLinkType(...)");
                    String strOptString5 = jSONObject5.optString("textNonIAB", "");
                    String strOptString6 = jSONObject5.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                        strOptString5 = strOptString6;
                    }
                    qVarF.a.e = strOptString5;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                        qVarF.d = "true";
                    }
                    wVar.m = qVarF;
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
            if (jSONObjectOptJSONObject2 != null) {
                int i3 = this.b;
                String strOptString7 = jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                String strOptString8 = jSONObjectOptJSONObject2.optString("backgroundColorDark");
                if (i3 == 11) {
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString8)) {
                        str = strOptString8;
                    }
                } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString7)) {
                    str = strOptString7;
                }
                Intrinsics.checkNotNullExpressionValue(str, "getColorForMode(...)");
                wVar.a = str;
                if (jSONObjectOptJSONObject2.has("layoutHeight")) {
                    wVar.b = jSONObjectOptJSONObject2.optString("layoutHeight");
                }
                if (jSONObjectOptJSONObject2.has("bannerLinkScreenReaderAriaLabel")) {
                    wVar.w = jSONObjectOptJSONObject2.getString("bannerLinkScreenReaderAriaLabel");
                }
                if (jSONObjectOptJSONObject2.has("openNewViewAriaLabel")) {
                    wVar.x = jSONObjectOptJSONObject2.getString("openNewViewAriaLabel");
                }
                if (jSONObjectOptJSONObject2.has("bannerLandingDescription")) {
                    wVar.y = jSONObjectOptJSONObject2.getString("bannerLandingDescription");
                }
                if (jSONObjectOptJSONObject2.has("linkRoleLabel")) {
                    wVar.z = jSONObjectOptJSONObject2.getString("linkRoleLabel");
                }
                if (!z) {
                    boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("buttonBorderShow");
                    if (jSONObjectOptJSONObject2.has("layout")) {
                        wVar.q = jSONObjectOptJSONObject2.optString("layout");
                    }
                    if (jSONObjectOptJSONObject2.has("buttonFocusColor")) {
                        String strOptString9 = jSONObjectOptJSONObject2.optString("buttonFocusColor");
                        wVar.i.i = strOptString9;
                        wVar.j.i = strOptString9;
                        wVar.k.i = strOptString9;
                        wVar.s.i = strOptString9;
                        wVar.h.i.i = strOptString9;
                    }
                    if (jSONObjectOptJSONObject2.has("buttonFocusTextColor")) {
                        String strOptString10 = jSONObjectOptJSONObject2.optString("buttonFocusTextColor");
                        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = wVar.i;
                        hVar3.j = strOptString10;
                        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4 = wVar.j;
                        hVar4.j = strOptString10;
                        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar5 = wVar.k;
                        hVar5.j = strOptString10;
                        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar6 = wVar.h.i;
                        hVar6.j = strOptString10;
                        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar7 = wVar.s;
                        hVar7.j = strOptString10;
                        if (zOptBoolean) {
                            hVar3.k = strOptString10;
                            hVar4.k = strOptString10;
                            hVar5.k = strOptString10;
                            hVar6.k = strOptString10;
                            hVar7.k = strOptString10;
                            String strF = hVar3.f();
                            if (strF != null) {
                                wVar.i.d = strF;
                            }
                            String strF2 = wVar.j.f();
                            if (strF2 != null) {
                                wVar.j.d = strF2;
                            }
                            String strF3 = wVar.k.f();
                            if (strF3 != null) {
                                wVar.k.d = strF3;
                            }
                            String strF4 = wVar.h.i.f();
                            if (strF4 != null && strF4.length() != 0) {
                                wVar.h.i.d = strF4;
                            }
                            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar8 = wVar.s;
                            String str2 = hVar8.c;
                            if (str2 != null) {
                                hVar8.d = str2;
                            }
                        }
                    }
                    if (jSONObjectOptJSONObject2.has("additionalDescriptionPlacement")) {
                        wVar.r = jSONObjectOptJSONObject2.getString("additionalDescriptionPlacement");
                    }
                }
            }
            if (jSONObjectOptJSONObject.has("logo")) {
                JSONObject jSONObject6 = jSONObjectOptJSONObject.getJSONObject("logo");
                Intrinsics.checkNotNull(jSONObject6);
                r rVar = new r();
                if (jSONObject6.has("url")) {
                    String string3 = jSONObject6.getString("url");
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        rVar.a = "true";
                    }
                    rVar.b = string3;
                }
                wVar.n = rVar;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObjectOptJSONObject3 != null) {
                if (jSONObjectOptJSONObject3.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    wVar.c = j.f(jSONObjectOptJSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_TITLE), this.b);
                }
                if (jSONObjectOptJSONObject3.has("description")) {
                    wVar.e = j.f(jSONObjectOptJSONObject3.getJSONObject("description"), this.b);
                }
                if (jSONObjectOptJSONObject3.has("dpdTitle")) {
                    wVar.d = j.f(jSONObjectOptJSONObject3.getJSONObject("dpdTitle"), this.b);
                }
                if (jSONObjectOptJSONObject3.has("dpdDescription")) {
                    wVar.f = j.f(jSONObjectOptJSONObject3.getJSONObject("dpdDescription"), this.b);
                }
                if (jSONObjectOptJSONObject3.has("additionalDescription")) {
                    wVar.g = j.f(jSONObjectOptJSONObject3.getJSONObject("additionalDescription"), this.b);
                }
            }
            if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject7 = jSONObjectOptJSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
                    Intrinsics.checkNotNull(jSONObject8);
                    int i4 = this.b;
                    Intrinsics.checkNotNullParameter(jSONObject8, "policyLinkData");
                    q qVar = new q();
                    if (jSONObject8.has("url")) {
                        qVar.b = jSONObject8.getString("url");
                    }
                    if (jSONObject8.has("show")) {
                        qVar.d = String.valueOf(jSONObject8.getBoolean("show"));
                    } else {
                        qVar.d = "true";
                    }
                    qVar.a = j.b(jSONObject8, i4, true, null);
                    qVar.e = jSONObject8.optString("linkVoiceOverText");
                    wVar.l = qVar;
                    String str3 = qVar.a.b;
                    if (str3 != null) {
                        wVar.m.a.b = str3;
                    }
                }
            }
        }
        return wVar;
    }

    public final b0 g(JSONObject jSONObject) throws JSONException {
        String strValueOf;
        String string;
        Intrinsics.checkNotNullParameter(jSONObject, "pcData");
        b0 b0Var = new b0();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pcUIData");
        e eVar = new e(this.b, this.a);
        z zVar = new z();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            b0Var.a = l.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject2.optString("backgroundColorDark"));
            b0Var.b = l.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject2.optString("lineBreakColorDark"));
            b0Var.j = jSONObject2.optString("filterSDKListTitle");
            b0Var.t.a = jSONObject2.optString("filterAriaLabel");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR);
            if (jSONObjectOptJSONObject2 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.b bVarB = b(jSONObjectOptJSONObject2, this.b);
                b0Var.n = bVarB;
                bVarB.k = jSONObjectOptJSONObject2.optString("searchNoResultsFoundText");
            }
            b0Var.u = jSONObject2.optString("filterTitleLabel", "Filter List");
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject("purposeTree");
            JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("styling") : null;
            if (jSONObject4 == null || !jSONObject4.has("itemTitle")) {
                strValueOf = "";
            } else {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("itemTitle");
                Intrinsics.checkNotNull(jSONObject5);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM = eVar.m(jSONObject5);
                zVar.I = cVarM;
                strValueOf = String.valueOf(cVarM.c);
                JSONObject jSONObject6 = jSONObject4.getJSONObject("headerTitle");
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                if (jSONObject6 != null) {
                    eVar.h(jSONObject6, cVar);
                }
                if (jSONObject6 != null && (string = jSONObject6.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) != null) {
                    cVar.e = string;
                }
                b0Var.l = c(zVar, String.valueOf(cVar.c));
                String strOptString = jSONObject2.optString("allowAllConsentText");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                b0Var.m = d(zVar, strValueOf, strOptString);
            }
            if (jSONObject4 != null && jSONObject4.has("itemDetailsLinks")) {
                JSONObject jSONObject7 = jSONObject4.getJSONObject("itemDetailsLinks");
                b0Var.f = jSONObject7 != null ? jSONObject7.optString("sdkListText") : null;
            }
            if (jSONObject4 != null && jSONObject4.has("itemDetailsConsentCheckboxInfo")) {
                JSONObject jSONObject8 = jSONObject4.getJSONObject("itemDetailsConsentCheckboxInfo");
                b0Var.g = jSONObject8 != null ? jSONObject8.optString("interactionChoiceText") : null;
                b0Var.h = jSONObject8 != null ? jSONObject8.optString("activeText") : null;
                b0Var.i = jSONObject8 != null ? jSONObject8.optString("inActiveText") : null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("filter");
            if (jSONObjectOptJSONObject3 != null) {
                b0Var.c = l.a(jSONObjectOptJSONObject3.optString("onColor"), this.b, jSONObjectOptJSONObject3.optString("onColorDark"));
                b0Var.d = l.a(jSONObjectOptJSONObject3.optString("color"), this.b, jSONObjectOptJSONObject3.optString("colorDark"));
                b0Var.t.b = jSONObjectOptJSONObject3.optString("filterSelectedAriaLabel");
                b0Var.t.c = jSONObjectOptJSONObject3.optString("filterUnSelectedAriaLabel");
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObjectOptJSONObject4 != null) {
                if (jSONObjectOptJSONObject4.has("savePreferencesButton")) {
                    JSONObject jSONObject9 = jSONObjectOptJSONObject4.getJSONObject("savePreferencesButton");
                    jSONObject9.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("filterApplyText") : null);
                    b0Var.r = j.e(jSONObject9, this.b);
                    jSONObject9.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("filterCloseText") : null);
                    Intrinsics.checkNotNull(jSONObject9);
                    b0Var.p = e(zVar, strValueOf, jSONObject9);
                }
                if (jSONObjectOptJSONObject4.has("backButton") && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject4.getJSONObject("backButton"))) {
                    JSONObject jSONObject10 = jSONObjectOptJSONObject4.getJSONObject("backButton");
                    Intrinsics.checkNotNullExpressionValue(jSONObject10, "getJSONObject(...)");
                    b0Var.s = eVar.l(jSONObject10);
                }
            }
            b0Var.e = strValueOf;
            b0Var.o = strValueOf;
            b0Var.q = c(zVar, strValueOf);
            b0Var.k = c(zVar, strValueOf);
        }
        return b0Var;
    }
}
