package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.k;
import com.onetrust.otpublishers.headless.cmp.ui.helper.l;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.x;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z;
import com.twilio.voice.EventKeys;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPUIDataParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPUIDataParser.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPUIDataParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1058:1\n1#2:1059\n*E\n"})
public final class f {
    public final Context a;
    public final int b;

    public f(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x036c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0372  */
    /* JADX WARN: Code duplicated, block: B:121:0x037f  */
    /* JADX WARN: Code duplicated, block: B:122:0x039a  */
    /* JADX WARN: Code duplicated, block: B:129:0x03da  */
    /* JADX WARN: Code duplicated, block: B:135:0x0407  */
    /* JADX WARN: Code duplicated, block: B:137:0x041e  */
    /* JADX WARN: Code duplicated, block: B:140:0x043e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0458  */
    /* JADX WARN: Code duplicated, block: B:144:0x0464  */
    /* JADX WARN: Code duplicated, block: B:147:0x046a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0470  */
    /* JADX WARN: Code duplicated, block: B:153:0x0476  */
    /* JADX WARN: Code duplicated, block: B:156:0x047d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0480  */
    /* JADX WARN: Code duplicated, block: B:160:0x0488  */
    /* JADX WARN: Code duplicated, block: B:161:0x048f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0496 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0498  */
    /* JADX WARN: Code duplicated, block: B:166:0x049f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0500  */
    /* JADX WARN: Code duplicated, block: B:177:0x0510  */
    /* JADX WARN: Code duplicated, block: B:191:0x059f  */
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.f a(JSONObject jSONObject, boolean z) throws JSONException {
        String str;
        String str2;
        boolean z2;
        String strOptString;
        m mVar;
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2;
        String strOptString3;
        C0150c c0150c;
        C0150c c0150c2;
        C0150c c0150c3;
        C0150c c0150c4;
        String str3;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject2;
        boolean z3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        u uVar = new u();
        JSONObject jSONObject3 = new JSONObject();
        String str7 = "showOTLogo";
        String str8 = "consentText";
        String str9 = "";
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            str7 = str7;
            str = "useRTL";
            str2 = "sdkLevelOptOutShow";
            str8 = "consentText";
            str9 = "";
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObject != null ? jSONObject.optJSONObject("pcUIData") : null;
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2) || jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.has(OTVendorListMode.GENERAL)) {
                str = "useRTL";
                str2 = "sdkLevelOptOutShow";
                str8 = "consentText";
            } else {
                jSONObject3 = jSONObjectOptJSONObject2.getJSONObject(OTVendorListMode.GENERAL);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                uVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
                uVar.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
                uVar.d = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR) && (strOptString8 = jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) != null && strOptString8.length() != 0) {
                    uVar.f = "true";
                    uVar.b = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject3.optString("lineBreakColorDark"));
                }
                uVar.l = jSONObject3.optString("consentText");
                uVar.h = String.valueOf(jSONObject3.optBoolean("sdkLevelOptOutShow"));
                uVar.k = jSONObject3.optBoolean("useRTL");
                uVar.j = jSONObject3.optString("regionAriaLabel");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("purposeTree");
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("styling") : null;
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("headerTitle") : null;
                C c = new C();
                a(jSONObjectOptJSONObject5, c);
                str2 = "sdkLevelOptOutShow";
                if (jSONObjectOptJSONObject5 != null && (strOptString7 = jSONObjectOptJSONObject5.optString("text")) != null) {
                    c.e = strOptString7;
                }
                uVar.F = c;
                uVar.z = d(jSONObjectOptJSONObject5);
                uVar.B = d(jSONObjectOptJSONObject5);
                C c2 = new C();
                if (!jSONObject3.has("vendorsListLabel") || (strOptString6 = jSONObject3.optString("vendorsListLabel")) == null || strOptString6.length() == 0) {
                    c2.f = 8;
                } else {
                    a(jSONObjectOptJSONObject5, c2);
                    c2.e = jSONObject3.optString("vendorsListLabel");
                }
                uVar.R.a = c2;
                if (!jSONObject3.has("sdkListManageServicesLabel") || (strOptString5 = jSONObject3.optString("sdkListManageServicesLabel")) == null || strOptString5.length() == 0) {
                    str = "useRTL";
                } else {
                    if (jSONObject3.getBoolean("sdkListShow")) {
                        str = "useRTL";
                    } else {
                        str = "useRTL";
                        if (uVar.R.a.f == 0) {
                        }
                    }
                    C c3 = new C();
                    c3.e = jSONObject3.optString("sdkListManageServicesLabel");
                    a(jSONObjectOptJSONObject5, c3);
                    c3.d = "true";
                    uVar.I = c3;
                }
                C c4 = new C();
                c4.e = jSONObject3.optString("sdkListLabel");
                if (jSONObject3.has("sdkListShow") && jSONObject3.optBoolean("sdkListShow")) {
                    a(jSONObjectOptJSONObject5, c4);
                } else {
                    c4.f = 8;
                }
                uVar.S.a = c4;
                uVar.i = jSONObject3.optBoolean(str7);
                uVar.p = jSONObject3.optString("clearButtonAnnouncement", "Filters cleared, no items selected");
                uVar.o = jSONObject3.optString("alphabeticFilterAriaLabel", "Filter <X> through <Y>");
                uVar.q = jSONObject3.optString("copyConfirmationAriaLabel", "Data copied to clipboard");
                uVar.w = jSONObject3.optString("openNewViewAriaLabel", "");
                uVar.a0 = jSONObject3.optString("pcLinkScreenReaderAriaLabel", "");
                uVar.b0 = jSONObject3.optString("linkRoleLabel", "");
                if (jSONObjectOptJSONObject4 != null) {
                    z3 = true;
                    if (jSONObjectOptJSONObject4.has("alwaysActiveLabel")) {
                        uVar.H = a(jSONObjectOptJSONObject4);
                    }
                } else {
                    z3 = true;
                }
                if (jSONObjectOptJSONObject2.has(OTUXParamsKeys.OT_UX_SUMMARY) == z3) {
                    JSONObject jSONObject4 = jSONObjectOptJSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                    Intrinsics.checkNotNull(jSONObject4);
                    uVar.x = c(OTUXParamsKeys.OT_UX_TITLE, jSONObject4);
                    uVar.y = c("description", jSONObject4);
                    uVar.E = c("description", jSONObject4);
                }
                if (jSONObjectOptJSONObject4 != null && jSONObjectOptJSONObject4.has("itemTitle")) {
                    JSONObject jSONObject5 = jSONObjectOptJSONObject4.getJSONObject("itemTitle");
                    C cD = d(jSONObject5);
                    uVar.G = cD;
                    String str10 = cD.c;
                    if (str10 != null) {
                        uVar.g = str10;
                    }
                    if (jSONObjectOptJSONObject2.has("dsIdDetails")) {
                        uVar.V = "true";
                        JSONObject jSONObject6 = jSONObjectOptJSONObject2.getJSONObject("dsIdDetails");
                        C cD2 = d(jSONObject5);
                        uVar.A = cD2;
                        cD2.e = jSONObject6.optString("dsidText");
                        uVar.C = d(jSONObject5);
                        uVar.D = d(jSONObject5);
                        uVar.z.e = jSONObject6.optString("titleText");
                        String strOptString9 = jSONObject6.optString("timestampTitleText");
                        if (strOptString9 == null || strOptString9.length() == 0) {
                            uVar.B.f = 8;
                            uVar.C.f = 8;
                        } else {
                            uVar.B.e = strOptString9;
                        }
                        uVar.Y = jSONObject6.optBoolean("showDividerBar");
                        uVar.D.e = jSONObject6.optString("notYetConsentedText");
                        String strOptString10 = jSONObject6.optString("descriptionText");
                        if (strOptString10 == null || strOptString10.length() == 0) {
                            uVar.E.f = 8;
                        } else {
                            uVar.E.e = strOptString10;
                        }
                        uVar.T.b = jSONObject6.optString("copyButtonVoiceOverLabel");
                        Context context = this.a;
                        Intrinsics.checkNotNullParameter(context, "context");
                        long jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0065a.a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER"));
                        uVar.C.e = jA != 0 ? com.onetrust.otpublishers.headless.Internal.d.a(jA, true, TimeZone.getDefault()) : jSONObject6.optString("notYetConsentedText");
                    } else {
                        uVar.A.f = 8;
                        uVar.C.f = 8;
                        C c5 = uVar.D;
                        c5.f = 8;
                        C c6 = uVar.z;
                        C c7 = uVar.B;
                        c6.f = 8;
                        c7.f = 8;
                        c5.f = 8;
                        uVar.E.f = 8;
                        uVar.T.c = 8;
                    }
                    C c8 = new C();
                    if (!jSONObject3.has("vendorsListLabel") || (strOptString4 = jSONObject3.optString("vendorsListLabel")) == null || strOptString4.length() == 0) {
                        c8.f = 8;
                    } else {
                        a(jSONObject5, c8);
                        c8.e = jSONObject3.optString("vendorsListLabel");
                    }
                    uVar.R.a = c8;
                    C c9 = new C();
                    c9.e = jSONObject3.optString("sdkListLabel");
                    if (jSONObject3.has("sdkListShow") && jSONObject3.optBoolean("sdkListShow")) {
                        a(jSONObject5, c9);
                    } else {
                        c9.f = 8;
                    }
                    uVar.S.a = c9;
                }
                if (jSONObjectOptJSONObject2 == null) {
                    mVar = new m();
                } else {
                    mVar = new m();
                    if (jSONObjectOptJSONObject2.has("logo")) {
                        mVar.a = "true";
                        mVar.d = 0;
                        JSONObject jSONObject7 = jSONObjectOptJSONObject2.getJSONObject("logo");
                        mVar.b = jSONObject7.optString(EventKeys.URL, str9);
                        mVar.c = jSONObject7.optString("logoVoiceOverText", str9);
                    } else {
                        mVar.d = 8;
                    }
                }
                uVar.N = mVar;
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                    jSONObject2 = jSONObjectOptJSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                    Intrinsics.checkNotNull(jSONObject2);
                    uVar.J = a(OTUXParamsKeys.OT_UX_ACCEPT_ALL, jSONObject2);
                    uVar.K = a(OTUXParamsKeys.OT_UX_REJECT_ALL, jSONObject2);
                    uVar.L = a("savePreferencesButton", jSONObject2);
                    uVar.M = b(jSONObject2);
                    if (jSONObject2.has("backButton")) {
                        JSONObject jSONObject8 = jSONObject2.getJSONObject("backButton");
                        Intrinsics.checkNotNull(jSONObject8);
                        uVar.Z = c(jSONObject8);
                    }
                }
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has(OTUXParamsKeys.OT_UX_LINKS)) {
                    JSONObject jSONObject9 = jSONObjectOptJSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                    Intrinsics.checkNotNull(jSONObject9);
                    uVar.Q = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
                }
                if (!z) {
                    uVar.a(jSONObject3.optString("layout"));
                    zOptBoolean = jSONObject3.optBoolean("buttonBorderShow");
                    if (jSONObject3.has("buttonFocusColor")) {
                        String strOptString11 = jSONObject3.optString("buttonFocusColor");
                        uVar.L.i = strOptString11;
                        uVar.J.i = strOptString11;
                        uVar.K.i = strOptString11;
                        uVar.M.i.i = strOptString11;
                    }
                    if (jSONObject3.has("buttonFocusTextColor")) {
                        strOptString3 = jSONObject3.optString("buttonFocusTextColor");
                        c0150c = uVar.L;
                        c0150c.j = strOptString3;
                        c0150c2 = uVar.J;
                        c0150c2.j = strOptString3;
                        c0150c3 = uVar.K;
                        c0150c3.j = strOptString3;
                        c0150c4 = uVar.M.i;
                        c0150c4.j = strOptString3;
                        if (zOptBoolean) {
                            c0150c.k = strOptString3;
                            c0150c2.k = strOptString3;
                            c0150c3.k = strOptString3;
                            c0150c4.k = strOptString3;
                            str3 = c0150c.c;
                            if (str3 != null) {
                                c0150c.d = str3;
                            }
                            str4 = c0150c2.c;
                            if (str4 != null) {
                                c0150c2.d = str4;
                            }
                            str5 = c0150c3.c;
                            if (str5 != null) {
                                c0150c3.d = str5;
                            }
                            str6 = c0150c4.c;
                            if (str6 != null) {
                                if (str6.length() <= 0) {
                                    str6 = null;
                                }
                                if (str6 != null) {
                                    uVar.M.i.d = str6;
                                }
                            }
                        }
                    }
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("filter");
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                        if (jSONObjectOptJSONObject != null) {
                            strOptString2 = jSONObjectOptJSONObject.optString("filterClearText");
                        } else {
                            strOptString2 = null;
                        }
                        uVar.u = strOptString2;
                    }
                    if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("menu")) {
                        JSONObject jSONObject10 = jSONObjectOptJSONObject2.getJSONObject("menu");
                        Intrinsics.checkNotNullExpressionValue(jSONObject10, "getJSONObject(...)");
                        n nVar = new n();
                        uVar.O = nVar;
                        nVar.a = jSONObject10.optString("color");
                        uVar.O.b = jSONObject10.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                        uVar.O.c = jSONObject10.optString("focusColor");
                        uVar.O.d = jSONObject10.optString("focusTextColor");
                        uVar.O.e = jSONObject10.optString("activeColor");
                        uVar.O.f = jSONObject10.optString("activeTextColor");
                    }
                    if (jSONObject3.has("iabVendorsLabel")) {
                        uVar.n = jSONObject3.optString("iabVendorsLabel");
                    }
                    if (jSONObject3.has("googleVendorsLabel")) {
                        uVar.m = jSONObject3.optString("googleVendorsLabel");
                    }
                    uVar.t = jSONObject3.optString("qrCodeAriaLabel", "QR Code Image");
                    uVar.s = jSONObject3.optString("headingAriaLabel", str9);
                    uVar.r = jSONObject3.optString("filterAriaLabel", "Filter");
                    uVar.v = jSONObject3.optString("selectedAriaLabel", "Selected");
                }
            }
            str9 = "";
            if (jSONObjectOptJSONObject2 == null) {
                mVar = new m();
            } else {
                mVar = new m();
                if (jSONObjectOptJSONObject2.has("logo")) {
                    mVar.a = "true";
                    mVar.d = 0;
                    JSONObject jSONObject11 = jSONObjectOptJSONObject2.getJSONObject("logo");
                    mVar.b = jSONObject11.optString(EventKeys.URL, str9);
                    mVar.c = jSONObject11.optString("logoVoiceOverText", str9);
                } else {
                    mVar.d = 8;
                }
            }
            uVar.N = mVar;
            if (jSONObjectOptJSONObject2 != null) {
                jSONObject2 = jSONObjectOptJSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                Intrinsics.checkNotNull(jSONObject2);
                uVar.J = a(OTUXParamsKeys.OT_UX_ACCEPT_ALL, jSONObject2);
                uVar.K = a(OTUXParamsKeys.OT_UX_REJECT_ALL, jSONObject2);
                uVar.L = a("savePreferencesButton", jSONObject2);
                uVar.M = b(jSONObject2);
                if (jSONObject2.has("backButton")) {
                    JSONObject jSONObject12 = jSONObject2.getJSONObject("backButton");
                    Intrinsics.checkNotNull(jSONObject12);
                    uVar.Z = c(jSONObject12);
                }
            }
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObject13 = jSONObjectOptJSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                Intrinsics.checkNotNull(jSONObject13);
                uVar.Q = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject13);
            }
            if (!z) {
                uVar.a(jSONObject3.optString("layout"));
                zOptBoolean = jSONObject3.optBoolean("buttonBorderShow");
                if (jSONObject3.has("buttonFocusColor")) {
                    String strOptString12 = jSONObject3.optString("buttonFocusColor");
                    uVar.L.i = strOptString12;
                    uVar.J.i = strOptString12;
                    uVar.K.i = strOptString12;
                    uVar.M.i.i = strOptString12;
                }
                if (jSONObject3.has("buttonFocusTextColor")) {
                    strOptString3 = jSONObject3.optString("buttonFocusTextColor");
                    c0150c = uVar.L;
                    c0150c.j = strOptString3;
                    c0150c2 = uVar.J;
                    c0150c2.j = strOptString3;
                    c0150c3 = uVar.K;
                    c0150c3.j = strOptString3;
                    c0150c4 = uVar.M.i;
                    c0150c4.j = strOptString3;
                    if (zOptBoolean) {
                        c0150c.k = strOptString3;
                        c0150c2.k = strOptString3;
                        c0150c3.k = strOptString3;
                        c0150c4.k = strOptString3;
                        str3 = c0150c.c;
                        if (str3 != null) {
                            c0150c.d = str3;
                        }
                        str4 = c0150c2.c;
                        if (str4 != null) {
                            c0150c2.d = str4;
                        }
                        str5 = c0150c3.c;
                        if (str5 != null) {
                            c0150c3.d = str5;
                        }
                        str6 = c0150c4.c;
                        if (str6 != null) {
                            if (str6.length() <= 0) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                uVar.M.i.d = str6;
                            }
                        }
                    }
                }
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("filter");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    if (jSONObjectOptJSONObject != null) {
                        strOptString2 = jSONObjectOptJSONObject.optString("filterClearText");
                    } else {
                        strOptString2 = null;
                    }
                    uVar.u = strOptString2;
                }
                if (jSONObjectOptJSONObject2 != null) {
                    JSONObject jSONObject14 = jSONObjectOptJSONObject2.getJSONObject("menu");
                    Intrinsics.checkNotNullExpressionValue(jSONObject14, "getJSONObject(...)");
                    n nVar2 = new n();
                    uVar.O = nVar2;
                    nVar2.a = jSONObject14.optString("color");
                    uVar.O.b = jSONObject14.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    uVar.O.c = jSONObject14.optString("focusColor");
                    uVar.O.d = jSONObject14.optString("focusTextColor");
                    uVar.O.e = jSONObject14.optString("activeColor");
                    uVar.O.f = jSONObject14.optString("activeTextColor");
                }
                if (jSONObject3.has("iabVendorsLabel")) {
                    uVar.n = jSONObject3.optString("iabVendorsLabel");
                }
                if (jSONObject3.has("googleVendorsLabel")) {
                    uVar.m = jSONObject3.optString("googleVendorsLabel");
                }
                uVar.t = jSONObject3.optString("qrCodeAriaLabel", "QR Code Image");
                uVar.s = jSONObject3.optString("headingAriaLabel", str9);
                uVar.r = jSONObject3.optString("filterAriaLabel", "Filter");
                uVar.v = jSONObject3.optString("selectedAriaLabel", "Selected");
            }
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject != null ? jSONObject.optJSONObject("appConfig") : null;
        boolean zOptBoolean2 = jSONObject3.optBoolean(str);
        String strOptString13 = jSONObject3.optString(str8);
        String strOptString14 = jSONObject3.optString("legitInterestText");
        String strOptString15 = jSONObject3.optString("illustrationsTitleText");
        String strOptString16 = jSONObject3.optString("allowAllConsentText");
        boolean zOptBoolean3 = jSONObject3.optBoolean(str7);
        String strOptString17 = jSONObject3.optString("sdkListLabel");
        boolean zOptBoolean4 = jSONObject3.optBoolean(str2);
        boolean zOptBoolean5 = jSONObject3.optBoolean("buttonBorderShow");
        if (jSONObjectOptJSONObject6 != null && (strOptString = jSONObjectOptJSONObject6.optString("templateType", str9)) != null) {
            z2 = StringsKt.equals(strOptString, "IAB2V2", true);
        }
        return new com.onetrust.otpublishers.headless.cmp.ui.datamodels.f(zOptBoolean2, z2, strOptString13, strOptString14, strOptString15, strOptString16, zOptBoolean4, strOptString17, zOptBoolean5, zOptBoolean3, uVar);
    }

    public final C0151d b(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "buttonData");
        Intrinsics.checkNotNullParameter(OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "keyName");
        C0151d c0151d = new C0151d();
        c0151d.d = "true";
        if (!jSONObject.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
            c0151d.f = 8;
            c0151d.i.l = 8;
            c0151d.h.c = 8;
            return c0151d;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        boolean zOptBoolean = jSONObject2.optBoolean("showText");
        boolean zOptBoolean2 = jSONObject2.optBoolean("showAsLink");
        if (!zOptBoolean) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j();
            jVar.c = 0;
            c0151d.i.l = 8;
            jVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString("imgcolor"), this.b, jSONObject2.optString("imgcolorDark"));
            jVar.b = jSONObject2.optString("closeBtnVoiceOverText");
            c0151d.h = jVar;
            return c0151d;
        }
        C0150c c0150c = new C0150c();
        c0150c.g = jSONObject2.optString("text");
        c0150c.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.optString("textColorDark"));
        c0150c.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        if (zOptBoolean2) {
            c0151d.g = true;
            c0150c.l = 8;
            c0151d.d = "false";
        } else {
            c0150c.b = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString("color"), this.b, jSONObject2.optString("colorDark"));
            c0150c.f = jSONObject2.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        c0151d.i = c0150c;
        c0151d.h.c = 8;
        return c0151d;
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j c(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "backBtnData");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j();
        jVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject.optString("color"), this.b, jSONObject.optString("colorDark"));
        jVar.b = jSONObject.optString("backBtnVoiceOverText");
        return jVar;
    }

    public final C d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new C();
        }
        C c = new C();
        String strA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject.optString("textColorDark"));
        Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
        c.c = strA;
        c.b = l.a(jSONObject.optString("textAlign"));
        c.a.b = jSONObject.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        return c;
    }

    public final C c(String str, JSONObject jSONObject) throws JSONException {
        C c = new C();
        boolean zHas = jSONObject.has(str);
        c.d = String.valueOf(zHas);
        if (zHas) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            c.f = 0;
            c.e = jSONObject2.optString("text");
            c.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            String strA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.optString("textColorDark"));
            Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
            c.c = strA;
            c.b = l.a(jSONObject2.optString("textAlign"));
        }
        return c;
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l b(String str, JSONObject jSONObject) {
        String strOptString;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            lVar.c = "true";
            lVar.b = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(EventKeys.URL) : null;
            lVar.d = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("linkVoiceOverText") : null;
            C c = new C();
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("text")) != null) {
                c.e = strOptString;
            }
            c.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObjectOptJSONObject.optString("textColorDark"));
            c.b = l.a(jSONObjectOptJSONObject.optString("textAlign"));
            String strOptString2 = jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            if (strOptString2 != null) {
                c.a.b = strOptString2;
            }
            lVar.a = c;
            return lVar;
        }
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
        c.e = jSONObject2.optString("text");
        c.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString("color"), this.b, jSONObject2.optString("colorDark"));
        c.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        return c;
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.f a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar, boolean z) {
        u uVar;
        C c;
        t tVar = new t();
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("pcUIData") : null;
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject3.has("backButton")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("backButton");
                Intrinsics.checkNotNull(jSONObject4);
                tVar.t = c(jSONObject4);
            }
            tVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
            tVar.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
            tVar.d = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
        }
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("purposeTree")) {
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
            String strOptString = jSONObject2 != null ? jSONObject2.optString("groupName") : null;
            cD.e = strOptString == null ? "" : strOptString;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = (fVar == null || (uVar = fVar.k) == null || (c = uVar.x) == null) ? null : c.a;
            if (iVar == null) {
                iVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i();
            }
            cD.a = iVar;
            tVar.k = cD;
            C cD2 = d(jSONObject6);
            if (strOptString == null) {
                strOptString = "";
            }
            cD2.e = strOptString;
            tVar.l = cD2;
            C cD3 = d(jSONObject7);
            String strOptString2 = jSONObject2 != null ? jSONObject2.optString("groupDescription") : null;
            String strOptString3 = jSONObject2 != null ? jSONObject2.optString("descriptionLegal") : null;
            if (strOptString3 != null && strOptString3.length() != 0) {
                strOptString2 = strOptString3;
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            cD3.e = strOptString2;
            tVar.m = cD3;
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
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
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject9 = jSONObjectOptJSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            Intrinsics.checkNotNullExpressionValue(jSONObject9, "getJSONObject(...)");
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarB = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarB2 = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarB3 = b(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            String strOptString4 = jSONObject5.optString("sdkListText");
            C c2 = lVarB.a;
            Intrinsics.checkNotNullExpressionValue(c2, "getLinkTextProperty(...)");
            if (strOptString4 != null && strOptString4.length() != 0) {
                c2.f = 0;
            } else {
                c2.f = 8;
            }
            lVarB.a.e = strOptString4;
            String strOptString5 = jSONObject5.optString("vendorListText");
            C c3 = lVarB2.a;
            c3.e = strOptString5;
            Intrinsics.checkNotNullExpressionValue(c3, "getLinkTextProperty(...)");
            if (strOptString5 != null && strOptString5.length() != 0) {
                c3.f = 0;
            } else {
                c3.f = 8;
            }
            String strOptString6 = jSONObject5.optString(OTUXParamsKeys.OT_UX_LINK_FULL_LEGAL_TEXT);
            C c4 = lVarB3.a;
            c4.e = strOptString6;
            Intrinsics.checkNotNullExpressionValue(c4, "getLinkTextProperty(...)");
            if (strOptString6 != null && strOptString6.length() != 0) {
                c4.f = 0;
            } else {
                c4.f = 8;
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVarA = jSONObject2 != null ? g.a(jSONObject2) : null;
        if (gVarA != null) {
            String strOptString7 = jSONObject5.optString("position");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            Intrinsics.checkNotNullParameter(strOptString7, "<set-?>");
            gVarA.g = strOptString7;
        }
        if (gVarA != null) {
            String strOptString8 = jSONObject5.optString("descriptionDetails");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
            Intrinsics.checkNotNullParameter(strOptString8, "<set-?>");
            gVarA.b = strOptString8;
        }
        if (gVarA != null) {
            String strOptString9 = jSONObject5.optString("generalVendorListText", "");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            Intrinsics.checkNotNullParameter(strOptString9, "<set-?>");
            gVarA.n = strOptString9;
        }
        if (fVar != null) {
            fVar.l = tVar;
        }
        if (fVar == null) {
            return fVar;
        }
        fVar.n = gVarA;
        return fVar;
    }

    public final void a(JSONObject jSONObject, C c) {
        Intrinsics.checkNotNullParameter(c, "labelProperty");
        if (jSONObject == null) {
            return;
        }
        String strA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject.optString("textColorDark"));
        Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
        c.c = strA;
        c.d = String.valueOf(jSONObject.optBoolean("show"));
        c.b = l.a(jSONObject.optString("textAlign"));
        c.a.b = jSONObject.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
    }

    public final C0150c a(String str, JSONObject jSONObject) throws JSONException {
        int i;
        C0150c c0150c = new C0150c();
        boolean zHas = jSONObject.has(str);
        c0150c.l = 8;
        if (zHas) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            c0150c.l = 0;
            c0150c.h = "true";
            if (jSONObject2.has("position")) {
                c0150c.n = jSONObject2.getInt("position");
            }
            if (jSONObject2.has("positionBeforePurpose")) {
                c0150c.n = jSONObject2.getInt("positionBeforePurpose");
            }
            if (jSONObject2.has("positionAfterPurpose") && (i = jSONObject2.getInt("positionAfterPurpose")) != 0) {
                c0150c.n = i + 10;
            }
            c0150c.g = jSONObject2.optString("text");
            String strA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString("color"), this.b, jSONObject2.optString("colorDark"));
            Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
            c0150c.b = strA;
            String strA2 = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.optString("textColorDark"));
            Intrinsics.checkNotNullExpressionValue(strA2, "getColorForMode(...)");
            c0150c.c = strA2;
            c0150c.f = jSONObject2.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            c0150c.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return c0150c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    public final k a() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (z2) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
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
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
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
                    return new k(zOptBoolean, StringsKt.equals(jSONObjectOptJSONObject2.optString("templateType", ""), "IAB2V2", true), strOptString11, strOptString12, strOptString, strOptString2, strOptString5, strOptString4, strOptString3, strOptString6, strOptString7, strOptString8, strOptString9, strOptString10, strOptString13, strOptString14, jSONObjectOptJSONObject.optString("storagePurposes"), jSONObjectOptJSONObject.optString("storageDomain"), strOptString15, strOptString16, jSONObjectOptJSONObject.optString("dataRetentionText"), jSONObjectOptJSONObject.optString("dataDeclarationText"), jSONObjectOptJSONObject.optString("dataStdRetentionText"), jSONObjectOptJSONObject.optString("domainsUsed"), jSONObjectOptJSONObject.optString("domainUse"), jSONObjectOptJSONObject.optString("sdkListText"), jSONObjectOptJSONObject3.optString("generalVendorsPolicyText"), jSONObjectOptJSONObject3.optBoolean("showTogglesForGeneralVendors", false), zVarA);
                }
            }
        }
        return null;
    }

    public final z a(JSONObject jSONObject, boolean z, com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        String str;
        z zVar = new z();
        if (jSONObject.has("vendorListUIData") && (jSONObjectOptJSONObject = (jSONObject2 = jSONObject.getJSONObject("vendorListUIData")).optJSONObject("vendorDetailsUIData")) != null) {
            C c = c(OTUXParamsKeys.OT_UX_TITLE, jSONObjectOptJSONObject);
            if (z && fVar != null && (str = fVar.e) != null) {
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
                zVar.a = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObjectOptJSONObject2.optString("backgroundColorDark"));
                zVar.b = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject2.optString("toggleActiveColor"), this.b, jSONObjectOptJSONObject2.optString("toggleActiveColorDark"));
                zVar.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject2.optString("toggleInactiveColor"), this.b, jSONObjectOptJSONObject2.optString("toggleInactiveColorDark"));
                String strOptString = jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
                if (strOptString != null && strOptString.length() != 0) {
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.g.a(jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObjectOptJSONObject2.optString("lineBreakColorDark"));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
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

    public static x a(Context context) throws JSONException {
        JSONArray jSONArray;
        int i;
        String str;
        int i2;
        String strOptString;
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
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    JSONObject jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("description");
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("text")) != null) {
                            xVar.b().b(strOptString);
                        }
                        xVar.b().a("true");
                    } else {
                        xVar.b().a("false");
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                        xVar.a().b(jSONObjectOptJSONObject2.optString("text"));
                        xVar.a().a("true");
                    } else {
                        xVar.a().a("false");
                    }
                }
                if (jSONObject2.has("purposes")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("purposes");
                    ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> arrayList = new ArrayList<>();
                    int length = jSONArray2.length();
                    int i3 = 0;
                    while (i3 < length) {
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i3);
                        ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.b> arrayList2 = new ArrayList<>();
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = new com.onetrust.otpublishers.headless.cmp.ui.datamodels.c();
                        cVar.b(jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE));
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
                                com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = new com.onetrust.otpublishers.headless.cmp.ui.datamodels.b();
                                int i5 = length;
                                bVar.b(jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                                bVar.c(jSONObject6.optString("name"));
                                bVar.a(jSONObject6.optString(str2));
                                bVar.d(jSONObject6.optString("displayAs"));
                                cVar.g("OPT_IN");
                                jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                                if (jSONObject6.has("options")) {
                                    JSONArray jSONArray5 = jSONObject6.getJSONArray("options");
                                    ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.d> arrayList3 = new ArrayList<>();
                                    int length3 = jSONArray5.length();
                                    int i6 = 0;
                                    while (i6 < length3) {
                                        int i7 = length3;
                                        JSONObject jSONObject7 = jSONArray5.getJSONObject(i6);
                                        JSONArray jSONArray6 = jSONArray5;
                                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.d dVar = new com.onetrust.otpublishers.headless.cmp.ui.datamodels.d();
                                        dVar.b(jSONObject7.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                                        cVar.f(String.valueOf(jSONObject7.optInt("consentStatus")));
                                        dVar.g(String.valueOf(jSONObject7.optInt("consentStatus")));
                                        dVar.d(jSONObject7.optString("label"));
                                        dVar.e(String.valueOf(jSONObject7.optInt("order")));
                                        dVar.c(String.valueOf(jSONObject7.optBoolean("isDefault")));
                                        dVar.f(jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                                        dVar.a(jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE));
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
