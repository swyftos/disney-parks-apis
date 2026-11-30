package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0153c;
import com.onetrust.otpublishers.headless.Internal.Helper.C0156f;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0165o;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class o {
    public final int a;
    public final JSONObject b;
    public final Context c;

    public o(Context context) {
        JSONObject jSONObject;
        this.c = context;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        try {
            String string = eVar.b().getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.d.d(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        this.b = jSONObject;
        this.a = 22;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    public static C c(JSONObject jSONObject, int i) {
        C c = new C();
        if (jSONObject.has("titleTextAlign")) {
            c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject.getString("titleTextAlign"));
        }
        if (jSONObject.has(AlertTestTags.TITLE_TEXT)) {
            c.e = jSONObject.getString(AlertTestTags.TITLE_TEXT);
        }
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = "";
        }
        c.c = strOptString;
        c.a = a("titleFontSize", jSONObject);
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public static C d(JSONObject jSONObject, int i) {
        C c = new C();
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = "";
        }
        c.c = strOptString;
        if (jSONObject.has("titleShow")) {
            c.d = jSONObject.getString("titleShow");
        }
        c.a = a("titleFontSize", jSONObject);
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    public static B e(JSONObject jSONObject, int i) {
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
            b.a = str;
        }
        return b;
    }

    public final JSONObject a() {
        return this.b.has("preferenceCenterData") ? this.b.getJSONObject("preferenceCenterData") : new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x015b  */
    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
    public final r b() {
        JSONObject jSONObject = this.b.has("bannerData") ? this.b.getJSONObject("bannerData") : null;
        if (jSONObject == null) {
            return null;
        }
        r rVar = new r();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject2.has("layoutHeight")) {
                rVar.b = jSONObject2.getString("layoutHeight");
            }
            rVar.p = jSONObject2.optString("regionAriaLabel", "");
            int i = this.a;
            String strOptString = jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject2.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                strOptString = "";
            }
            rVar.a = strOptString;
        }
        if (jSONObject.has("logo")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("logo");
            m mVar = new m();
            if (jSONObject3.has("show")) {
                mVar.a = jSONObject3.getString("show");
            }
            if (jSONObject3.has("url")) {
                mVar.b = jSONObject3.getString("url");
            }
            rVar.n = mVar;
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject4 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject4.has("title")) {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("title");
                rVar.c = C0204e.a(jSONObject5, this.a, true, null);
                int i2 = this.a;
                C c = new C();
                if (jSONObject5.has("textAlign")) {
                    c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject5.getString("textAlign"));
                }
                String strOptString3 = jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString4 = jSONObject5.optString("textColorDark");
                if (i2 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                        strOptString3 = "";
                    } else {
                        strOptString3 = strOptString4;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                    strOptString3 = "";
                }
                c.c = strOptString3;
                c.a = C0204e.a(jSONObject5);
                if (jSONObject4.has("dpdTitle")) {
                    c.e = com.onetrust.otpublishers.headless.UI.extensions.k.b(this.c, jSONObject4.getJSONObject("dpdTitle").optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                }
                rVar.d = c;
            }
            if (jSONObject4.has("description")) {
                JSONObject jSONObject6 = jSONObject4.getJSONObject("description");
                rVar.e = C0204e.a(jSONObject6, this.a, true, this.c);
                int i3 = this.a;
                C c2 = new C();
                if (jSONObject6.has("textAlign")) {
                    c2.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject6.getString("textAlign"));
                }
                String strOptString5 = jSONObject6.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString6 = jSONObject6.optString("textColorDark");
                if (i3 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString6)) {
                        strOptString5 = "";
                    } else {
                        strOptString5 = strOptString6;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                    strOptString5 = "";
                }
                c2.c = strOptString5;
                c2.a = C0204e.a(jSONObject6);
                if (jSONObject4.has("dpdDescription")) {
                    c2.e = com.onetrust.otpublishers.headless.UI.extensions.k.b(this.c, jSONObject4.getJSONObject("dpdDescription").optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                }
                rVar.f = c2;
            }
            if (jSONObject4.has("additionalDescription")) {
                rVar.g = C0204e.a(jSONObject4.getJSONObject("additionalDescription"), this.a, true, this.c);
            }
        }
        if (jSONObject.has("buttons")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("buttons");
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                rVar.i = C0204e.a(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), this.a);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                rVar.j = C0204e.a(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), this.a);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                C0202c c0202cA = C0204e.a(jSONObject8, this.a);
                if (jSONObject8.has("showAsLink")) {
                    c0202cA.m = String.valueOf(jSONObject8.getBoolean("showAsLink"));
                }
                int i4 = this.a;
                String strOptString7 = jSONObject8.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString8 = jSONObject8.optString("textColorDark");
                if (i4 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString8)) {
                        strOptString7 = "";
                    } else {
                        strOptString7 = strOptString8;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString7)) {
                    strOptString7 = "";
                }
                c0202cA.d = strOptString7;
                rVar.k = c0202cA;
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                rVar.h = b(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON), this.a);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                JSONObject jSONObject9 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                l lVarA = a(jSONObject9, this.a, true);
                String strOptString9 = jSONObject9.optString("textNonIAB", "");
                String strOptString10 = jSONObject9.optString(MessagingConstants.ContentCard.UIKeys.TEXT, "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString9)) {
                    strOptString9 = strOptString10;
                }
                lVarA.a.e = strOptString9;
                rVar.m = lVarA;
            }
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject10 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject10.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                l lVarA2 = a(jSONObject10.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK), this.a, true);
                rVar.l = lVarA2;
                rVar.m.a.b = lVarA2.a.b;
            }
        }
        JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(OTVendorListMode.GENERAL);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            rVar.t = jSONObjectOptJSONObject.optString("qrCodeAriaLabel", "Scan the QR code below for <X>");
            rVar.u = jSONObjectOptJSONObject.optString("headingAriaLabel", "Heading");
            jSONObjectOptJSONObject.optString("selectedAriaLabel", "Selected");
            rVar.v = jSONObjectOptJSONObject.optString("filterAriaLabel", "Filter");
        }
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0420 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0422  */
    /* JADX WARN: Code duplicated, block: B:122:0x042a  */
    /* JADX WARN: Code duplicated, block: B:125:0x043d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0456  */
    /* JADX WARN: Code duplicated, block: B:130:0x045f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0461  */
    /* JADX WARN: Code duplicated, block: B:134:0x046c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0472  */
    /* JADX WARN: Code duplicated, block: B:138:0x0483  */
    /* JADX WARN: Code duplicated, block: B:141:0x049a  */
    /* JADX WARN: Code duplicated, block: B:145:0x04a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x04ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:149:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:152:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:153:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:156:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:158:0x04da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:160:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:163:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0513  */
    /* JADX WARN: Code duplicated, block: B:166:0x0517  */
    /* JADX WARN: Code duplicated, block: B:167:0x051e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0530  */
    /* JADX WARN: Code duplicated, block: B:172:0x053f  */
    /* JADX WARN: Code duplicated, block: B:175:0x054d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x054f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0557  */
    /* JADX WARN: Code duplicated, block: B:180:0x056a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0581  */
    /* JADX WARN: Code duplicated, block: B:185:0x058a  */
    /* JADX WARN: Code duplicated, block: B:186:0x058c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0594  */
    /* JADX WARN: Code duplicated, block: B:190:0x059a  */
    /* JADX WARN: Code duplicated, block: B:193:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:196:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:200:0x05ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x05d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:204:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:207:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:208:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:210:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:233:0x06a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:235:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:238:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:241:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:243:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:244:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:247:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:248:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:251:0x0707  */
    /* JADX WARN: Code duplicated, block: B:254:0x071e  */
    /* JADX WARN: Code duplicated, block: B:258:0x072a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x072f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x0731  */
    /* JADX WARN: Code duplicated, block: B:262:0x0734  */
    /* JADX WARN: Code duplicated, block: B:265:0x073e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0745  */
    /* JADX WARN: Code duplicated, block: B:270:0x0750 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:271:0x0752  */
    /* JADX WARN: Code duplicated, block: B:272:0x0758  */
    /* JADX WARN: Code duplicated, block: B:275:0x0769  */
    /* JADX WARN: Code duplicated, block: B:276:0x0786  */
    /* JADX WARN: Code duplicated, block: B:278:0x078a  */
    /* JADX WARN: Code duplicated, block: B:279:0x0791  */
    /* JADX WARN: Code duplicated, block: B:282:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:283:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:287:0x07bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:288:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:289:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:292:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:295:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:297:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:298:0x07f5 A[PHI: r10
  0x07f5: PHI (r10v18 int) = (r10v17 int), (r10v21 int) binds: [B:286:0x07bb, B:297:0x07f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:300:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:301:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:304:0x0810  */
    /* JADX WARN: Code duplicated, block: B:307:0x0827  */
    /* JADX WARN: Code duplicated, block: B:311:0x0833 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:313:0x0837 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x0839  */
    /* JADX WARN: Code duplicated, block: B:318:0x0846  */
    /* JADX WARN: Code duplicated, block: B:320:0x084b  */
    /* JADX WARN: Code duplicated, block: B:322:0x0853  */
    /* JADX WARN: Code duplicated, block: B:323:0x085a  */
    /* JADX WARN: Code duplicated, block: B:326:0x0871  */
    /* JADX WARN: Code duplicated, block: B:329:0x0889 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x088b  */
    /* JADX WARN: Code duplicated, block: B:331:0x0891  */
    /* JADX WARN: Code duplicated, block: B:334:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:335:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:337:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:338:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:341:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:342:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:346:0x08f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:348:0x0901  */
    /* JADX WARN: Code duplicated, block: B:351:0x0914  */
    /* JADX WARN: Code duplicated, block: B:354:0x0929  */
    /* JADX WARN: Code duplicated, block: B:356:0x0938  */
    /* JADX WARN: Code duplicated, block: B:357:0x093a  */
    /* JADX WARN: Code duplicated, block: B:360:0x0941  */
    /* JADX WARN: Code duplicated, block: B:361:0x0947  */
    /* JADX WARN: Code duplicated, block: B:364:0x0958  */
    /* JADX WARN: Code duplicated, block: B:367:0x096d  */
    /* JADX WARN: Code duplicated, block: B:371:0x097f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:373:0x0983 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:374:0x0985  */
    /* JADX WARN: Code duplicated, block: B:375:0x0988  */
    /* JADX WARN: Code duplicated, block: B:378:0x0993 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:380:0x0997 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:381:0x0999  */
    /* JADX WARN: Code duplicated, block: B:382:0x099c  */
    /* JADX WARN: Code duplicated, block: B:386:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:392:? A[RETURN, SYNTHETIC] */
    public final u a(int i) {
        JSONObject jSONObject;
        String str;
        String str2;
        String str3;
        u uVar;
        String str4;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences;
        boolean z;
        SharedPreferences sharedPreferences2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        SharedPreferences sharedPreferences3;
        String string;
        Context context;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String string2;
        Context context2;
        SharedPreferences sharedPreferences4;
        boolean z2;
        int i4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        int i5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences5;
        boolean z3;
        int i6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        SharedPreferences sharedPreferences6;
        SharedPreferences sharedPreferences7;
        String str5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strD3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        Context context3;
        SharedPreferences sharedPreferences8;
        boolean z4;
        int i7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        int i8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences9;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strD4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar5;
        String strD5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar12;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar6;
        String strD6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar13;
        int i9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar14;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        int i10;
        SharedPreferences sharedPreferences10;
        boolean z6;
        int i11;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar15;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar7;
        String strD7;
        SharedPreferences sharedPreferences11;
        String string3;
        long j;
        String strA;
        Context context4;
        SharedPreferences sharedPreferences12;
        boolean z7;
        int i12;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar16;
        int i13;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar5;
        SharedPreferences sharedPreferences13;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar17;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar8;
        String strD8;
        SharedPreferences sharedPreferences14;
        String string4;
        long j2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar18;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar9;
        String strD9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar19;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar20;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar10;
        String strD10;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar21;
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null) {
            return null;
        }
        u uVar2 = new u();
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject3 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            uVar2.a = g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), i, jSONObject3.optString("backgroundColorDark"));
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                uVar2.f = jSONObject3.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC);
            }
            if (jSONObject3.has("showOTLogo")) {
                uVar2.j = jSONObject3.getBoolean("showOTLogo");
            }
            uVar2.l = jSONObject3.optString("regionAriaLabel", "");
            if (jSONObject3.has("sdkLevelOptOutShow")) {
                if (jSONObject3.getBoolean("sdkLevelOptOutShow")) {
                    uVar2.i = "true";
                } else {
                    uVar2.i = "false";
                }
            }
            if (jSONObject3.has("sdkListManageServicesLabel")) {
                uVar2.K.e = jSONObject3.getString("sdkListManageServicesLabel");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(uVar2.K.e)) {
                uVar2.K.e = "";
            }
            if (jSONObject3.has("sdkListLabel")) {
                uVar2.U.a.e = jSONObject3.getString("sdkListLabel");
            } else {
                uVar2.U.a.e = "SDKs List";
            }
            uVar2.k = false;
            if (jSONObject3.has("sdkListShow")) {
                uVar2.k = jSONObject3.getBoolean("sdkListShow");
            }
            uVar2.b = g.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), i, jSONObject3.optString("lineBreakColorDark"));
            uVar2.c = g.a(jSONObject3.optString("toggleActiveColor"), i, jSONObject3.optString("toggleActiveColorDark"));
            uVar2.d = g.a(jSONObject3.optString("toggleInactiveColor"), i, jSONObject3.optString("toggleInactiveColorDark"));
            uVar2.r = jSONObject3.optString("clearButtonAnnouncement", "Filters cleared, no items selected");
            uVar2.q = jSONObject3.optString("alphabeticFilterAriaLabel", "Filter <X> through <Y>");
            uVar2.s = jSONObject3.optString("copyConfirmationAriaLabel", "Data Copied to Clipboard");
        }
        if (jSONObjectA.has("logo")) {
            JSONObject jSONObject4 = jSONObjectA.getJSONObject("logo");
            m mVar = new m();
            if (jSONObject4.has("show")) {
                mVar.a = jSONObject4.getString("show");
            }
            if (jSONObject4.has("url")) {
                mVar.b = jSONObject4.getString("url");
            }
            uVar2.P = mVar;
        }
        String str6 = "description";
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject5 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject5.has("title")) {
                uVar2.z = C0204e.a(jSONObject5.getJSONObject("title"), i, true, this.c);
            }
            if (jSONObject5.has("description")) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("description");
                uVar2.A = C0204e.a(jSONObject6, i, true, this.c);
                l lVar = new l();
                lVar.a = C0204e.a(jSONObject6, i, false, this.c);
                uVar2.T = lVar;
            }
        }
        if (jSONObjectA.has("buttons")) {
            JSONObject jSONObject7 = jSONObjectA.getJSONObject("buttons");
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                uVar2.L = C0204e.a(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), i);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                uVar2.M = C0204e.a(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), i);
            }
            if (jSONObject7.has("savePreferencesButton")) {
                uVar2.N = C0204e.a(jSONObject7.getJSONObject("savePreferencesButton"), i);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                uVar2.O = b(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON), i);
            }
        }
        if (jSONObjectA.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject8 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                uVar2.S = a(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK), i, true);
            }
        }
        if (jSONObjectA.has("purposeListItem")) {
            JSONObject jSONObject9 = jSONObjectA.getJSONObject("purposeListItem");
            uVar2.J = a(jSONObject9, i);
            C cD = d(jSONObject9, i);
            uVar2.I = cD;
            String str7 = cD.c;
            if (str7 != null) {
                uVar2.h = str7;
            }
        }
        if (jSONObjectA.has("purposeList")) {
            JSONObject jSONObject10 = jSONObjectA.getJSONObject("purposeList");
            uVar2.H = c(jSONObject10, i);
            String str8 = uVar2.K.e;
            C c = c(jSONObject10, i);
            uVar2.K = c;
            c.d = String.valueOf(true);
            uVar2.K.e = (String) Objects.requireNonNull(str8);
            l lVar2 = uVar2.U;
            String str9 = lVar2.a.e;
            C c2 = c(jSONObject10, i);
            lVar2.a = c2;
            c2.e = (String) Objects.requireNonNull(str9);
            l lVar3 = uVar2.T;
            String str10 = lVar3.a.e;
            C c3 = c(jSONObject10, i);
            lVar3.a = c3;
            c3.e = str10;
            if (uVar2.k) {
                lVar2.d = String.valueOf(true);
                C c4 = lVar2.a;
                c4.f = 0;
                c4.d = String.valueOf(true);
            } else {
                lVar2.d = String.valueOf(false);
                C c5 = lVar2.a;
                c5.f = 8;
                c5.d = String.valueOf(false);
            }
        }
        if (jSONObjectA.has("dsIdDetails")) {
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("dsIdDetails");
            if (jSONObjectOptJSONObject.has("show") && jSONObjectOptJSONObject.optBoolean("show")) {
                uVar2.X = Boolean.toString(jSONObjectOptJSONObject.optBoolean("show"));
                uVar2.B = a(i, AlertTestTags.TITLE_TEXT, jSONObjectA.getJSONObject("purposeList"), jSONObjectOptJSONObject);
                if (jSONObjectOptJSONObject.has("showDescription") && jSONObjectOptJSONObject.optBoolean("showDescription")) {
                    uVar2.Y = Boolean.toString(jSONObjectOptJSONObject.optBoolean("showDescription"));
                    uVar2.G = a(i, "descriptionText", jSONObjectA.getJSONObject("purposeListItem"), jSONObjectOptJSONObject);
                }
                String str11 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                if (!jSONObjectOptJSONObject.has("showTimestamp") || !jSONObjectOptJSONObject.optBoolean("showTimestamp")) {
                    jSONObject = jSONObjectA;
                    str = OTUXParamsKeys.OT_UX_SUMMARY;
                    str2 = "activeprofileId = ";
                    str6 = "description";
                    str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                    str11 = str11;
                    uVar = uVar2;
                    str4 = "OTCMP";
                } else {
                    uVar2.Z = Boolean.toString(jSONObjectOptJSONObject.optBoolean("showTimestamp"));
                    uVar2.Z = jSONObjectOptJSONObject.optString("showTimestamp");
                    if (jSONObjectOptJSONObject.has("notYetConsentedText")) {
                        uVar2.F = a(i, "notYetConsentedText", jSONObjectA.getJSONObject("purposeList"), jSONObjectOptJSONObject);
                    }
                    if (jSONObjectOptJSONObject.has("timestampTitleText")) {
                        uVar2.D = a(i, "timestampTitleText", jSONObjectA.getJSONObject("purposeList"), jSONObjectOptJSONObject);
                    }
                    JSONObject jSONObject11 = jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY).getJSONObject("description");
                    Context context5 = this.c;
                    SharedPreferences sharedPreferences15 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z9) {
                        if (z9) {
                            eVar21 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar21 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar21.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string5 = sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", "");
                            jSONObject = jSONObjectA;
                            str2 = "activeprofileId = ";
                            uVar2 = uVar2;
                            str4 = "OTCMP";
                            str = OTUXParamsKeys.OT_UX_SUMMARY;
                            OTLogger.a(str4, 3, str2 + string5);
                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences15, string5);
                            hVar4 = null;
                            i9 = 0;
                            i10 = 1;
                        } else {
                            str4 = "OTCMP";
                        }
                        sharedPreferences10 = context5.getSharedPreferences(str11, i9);
                        z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z6) {
                            if (z6) {
                                eVar20 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i9);
                            } else {
                                eVar20 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i9);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar20.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string6 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                                jSONObject2 = jSONObject11;
                                StringBuilder sbA = C0152b.a(str2, string6, 3, str4, str3);
                                dVar10 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                                strD10 = dVar10.d(string6);
                                if (strD10 == null) {
                                    strD10 = dVar10.d();
                                }
                                C0156f.a(sbA, strD10, context5, 0, sharedPreferences10);
                            } else {
                                i11 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a && i10 != 0) {
                                sharedPreferences11 = aVar4;
                            } else if (i10 != 0) {
                                sharedPreferences11 = hVar4;
                            } else {
                                sharedPreferences11 = sharedPreferences15;
                            }
                            string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                j = 0;
                            } else {
                                j = Long.parseLong(string3);
                            }
                            if (j != 0) {
                                context4 = this.c;
                                sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (!z7) {
                                    if (z7) {
                                        eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar19.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string7 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a(str4, 3, str2 + string7);
                                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string7);
                                        hVar5 = null;
                                        i12 = 0;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            i12 = 0;
                                            eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            i12 = 0;
                                            eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar5 = null;
                                        } else {
                                            sharedPreferences12 = sharedPreferences12;
                                            i13 = i12;
                                            aVar5 = null;
                                            hVar5 = null;
                                        }
                                    }
                                    i13 = 1;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        i12 = 0;
                                        eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i12 = 0;
                                        eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar5 = null;
                                        i13 = 1;
                                    } else {
                                        sharedPreferences12 = sharedPreferences12;
                                        i13 = i12;
                                        aVar5 = null;
                                        hVar5 = null;
                                    }
                                }
                                sharedPreferences13 = context4.getSharedPreferences(str11, i12);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                    } else {
                                        eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string8 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                        hVar6 = hVar5;
                                        StringBuilder sbA2 = C0152b.a(str2, string8, 3, str4, str3);
                                        dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                        strD9 = dVar9.d(string8);
                                        if (strD9 == null) {
                                            strD9 = dVar9.d();
                                        }
                                        C0156f.a(sbA2, strD9, context4, 0, sharedPreferences13);
                                    } else {
                                        i12 = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a && i13 != 0) {
                                        sharedPreferences14 = aVar5;
                                    } else if (i13 != 0) {
                                        sharedPreferences14 = hVar6;
                                    } else {
                                        sharedPreferences14 = sharedPreferences12;
                                    }
                                    string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                        j2 = 0;
                                    } else {
                                        j2 = Long.parseLong(string4);
                                    }
                                    strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                                } else {
                                    aVar5 = aVar5;
                                }
                                hVar6 = hVar5;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                } else {
                                    eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string9 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                    strD8 = dVar8.d(string9);
                                    if (strD8 == null) {
                                        strD8 = dVar8.d();
                                    }
                                    C0156f.a(sb, strD8, context4, 0, sharedPreferences13);
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (i13 != 0) {
                                        sharedPreferences14 = hVar6;
                                    } else {
                                        sharedPreferences14 = sharedPreferences12;
                                    }
                                } else if (i13 != 0) {
                                    sharedPreferences14 = hVar6;
                                } else {
                                    sharedPreferences14 = sharedPreferences12;
                                }
                                string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                    j2 = 0;
                                } else {
                                    j2 = Long.parseLong(string4);
                                }
                                strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                            } else {
                                strA = "";
                            }
                            uVar = uVar2;
                            uVar.E = a(jSONObject2, i, strA);
                        } else {
                            hVar4 = hVar4;
                            i11 = i9;
                        }
                        str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                        jSONObject2 = jSONObject11;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i11);
                        } else {
                            eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i11);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string10 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar7 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                            strD7 = dVar7.d(string10);
                            if (strD7 == null) {
                                strD7 = dVar7.d();
                            }
                            C0156f.a(sb2, strD7, context5, 0, sharedPreferences10);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i10 != 0) {
                                sharedPreferences11 = hVar4;
                            } else {
                                sharedPreferences11 = sharedPreferences15;
                            }
                        } else if (i10 != 0) {
                            sharedPreferences11 = hVar4;
                        } else {
                            sharedPreferences11 = sharedPreferences15;
                        }
                        string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string3);
                        }
                        if (j != 0) {
                            context4 = this.c;
                            sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (!z7) {
                                if (z7) {
                                    eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar19.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string11);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string11);
                                    hVar5 = null;
                                    i12 = 0;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        i12 = 0;
                                        eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i12 = 0;
                                        eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar5 = null;
                                    } else {
                                        sharedPreferences12 = sharedPreferences12;
                                        i13 = i12;
                                        aVar5 = null;
                                        hVar5 = null;
                                    }
                                }
                                i13 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i12 = 0;
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i12 = 0;
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar5 = null;
                                    i13 = 1;
                                } else {
                                    sharedPreferences12 = sharedPreferences12;
                                    i13 = i12;
                                    aVar5 = null;
                                    hVar5 = null;
                                }
                            }
                            sharedPreferences13 = context4.getSharedPreferences(str11, i12);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                } else {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string12 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                    hVar6 = hVar5;
                                    StringBuilder sbA3 = C0152b.a(str2, string12, 3, str4, str3);
                                    dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                    strD9 = dVar9.d(string12);
                                    if (strD9 == null) {
                                        strD9 = dVar9.d();
                                    }
                                    C0156f.a(sbA3, strD9, context4, 0, sharedPreferences13);
                                } else {
                                    i12 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (i13 != 0) {
                                        sharedPreferences14 = hVar6;
                                    } else {
                                        sharedPreferences14 = sharedPreferences12;
                                    }
                                } else if (i13 != 0) {
                                    sharedPreferences14 = hVar6;
                                } else {
                                    sharedPreferences14 = sharedPreferences12;
                                }
                                string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                    j2 = 0;
                                } else {
                                    j2 = Long.parseLong(string4);
                                }
                                strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                            } else {
                                aVar5 = aVar5;
                            }
                            hVar6 = hVar5;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                            } else {
                                eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string13 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                strD8 = dVar8.d(string13);
                                if (strD8 == null) {
                                    strD8 = dVar8.d();
                                }
                                C0156f.a(sb3, strD8, context4, 0, sharedPreferences13);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i13 != 0) {
                                    sharedPreferences14 = hVar6;
                                } else {
                                    sharedPreferences14 = sharedPreferences12;
                                }
                            } else if (i13 != 0) {
                                sharedPreferences14 = hVar6;
                            } else {
                                sharedPreferences14 = sharedPreferences12;
                            }
                            string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                j2 = 0;
                            } else {
                                j2 = Long.parseLong(string4);
                            }
                            strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                        } else {
                            strA = "";
                        }
                        uVar = uVar2;
                        uVar.E = a(jSONObject2, i, strA);
                    } else {
                        str4 = "OTCMP";
                        str6 = "description";
                    }
                    jSONObject = jSONObjectA;
                    str2 = "activeprofileId = ";
                    str = OTUXParamsKeys.OT_UX_SUMMARY;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        i9 = 0;
                        eVar14 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i9 = 0;
                        eVar14 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar14.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences15, sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", ""));
                        i10 = 1;
                        aVar4 = null;
                    } else {
                        hVar4 = null;
                        aVar4 = null;
                        i10 = i9;
                    }
                    sharedPreferences10 = context5.getSharedPreferences(str11, i9);
                    z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z6) {
                        if (z6) {
                            eVar20 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i9);
                        } else {
                            eVar20 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i9);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar20.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string14 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                            jSONObject2 = jSONObject11;
                            StringBuilder sbA4 = C0152b.a(str2, string14, 3, str4, str3);
                            dVar10 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                            strD10 = dVar10.d(string14);
                            if (strD10 == null) {
                                strD10 = dVar10.d();
                            }
                            C0156f.a(sbA4, strD10, context5, 0, sharedPreferences10);
                        } else {
                            i11 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i10 != 0) {
                                sharedPreferences11 = hVar4;
                            } else {
                                sharedPreferences11 = sharedPreferences15;
                            }
                        } else if (i10 != 0) {
                            sharedPreferences11 = hVar4;
                        } else {
                            sharedPreferences11 = sharedPreferences15;
                        }
                        string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string3);
                        }
                        if (j != 0) {
                            context4 = this.c;
                            sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (!z7) {
                                if (z7) {
                                    eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar19.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string15 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string15);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string15);
                                    hVar5 = null;
                                    i12 = 0;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        i12 = 0;
                                        eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i12 = 0;
                                        eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar5 = null;
                                    } else {
                                        sharedPreferences12 = sharedPreferences12;
                                        i13 = i12;
                                        aVar5 = null;
                                        hVar5 = null;
                                    }
                                }
                                i13 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i12 = 0;
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i12 = 0;
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar5 = null;
                                    i13 = 1;
                                } else {
                                    sharedPreferences12 = sharedPreferences12;
                                    i13 = i12;
                                    aVar5 = null;
                                    hVar5 = null;
                                }
                            }
                            sharedPreferences13 = context4.getSharedPreferences(str11, i12);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                } else {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string16 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                    hVar6 = hVar5;
                                    StringBuilder sbA5 = C0152b.a(str2, string16, 3, str4, str3);
                                    dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                    strD9 = dVar9.d(string16);
                                    if (strD9 == null) {
                                        strD9 = dVar9.d();
                                    }
                                    C0156f.a(sbA5, strD9, context4, 0, sharedPreferences13);
                                } else {
                                    i12 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (i13 != 0) {
                                        sharedPreferences14 = hVar6;
                                    } else {
                                        sharedPreferences14 = sharedPreferences12;
                                    }
                                } else if (i13 != 0) {
                                    sharedPreferences14 = hVar6;
                                } else {
                                    sharedPreferences14 = sharedPreferences12;
                                }
                                string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                    j2 = 0;
                                } else {
                                    j2 = Long.parseLong(string4);
                                }
                                strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                            } else {
                                aVar5 = aVar5;
                            }
                            hVar6 = hVar5;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                            } else {
                                eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string17 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                strD8 = dVar8.d(string17);
                                if (strD8 == null) {
                                    strD8 = dVar8.d();
                                }
                                C0156f.a(sb4, strD8, context4, 0, sharedPreferences13);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i13 != 0) {
                                    sharedPreferences14 = hVar6;
                                } else {
                                    sharedPreferences14 = sharedPreferences12;
                                }
                            } else if (i13 != 0) {
                                sharedPreferences14 = hVar6;
                            } else {
                                sharedPreferences14 = sharedPreferences12;
                            }
                            string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                j2 = 0;
                            } else {
                                j2 = Long.parseLong(string4);
                            }
                            strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                        } else {
                            strA = "";
                        }
                        uVar = uVar2;
                        uVar.E = a(jSONObject2, i, strA);
                    } else {
                        hVar4 = hVar4;
                        i11 = i9;
                    }
                    str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                    jSONObject2 = jSONObject11;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i11);
                    } else {
                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i11);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string18 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar7 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                        strD7 = dVar7.d(string18);
                        if (strD7 == null) {
                            strD7 = dVar7.d();
                        }
                        C0156f.a(sb5, strD7, context5, 0, sharedPreferences10);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (i10 != 0) {
                            sharedPreferences11 = hVar4;
                        } else {
                            sharedPreferences11 = sharedPreferences15;
                        }
                    } else if (i10 != 0) {
                        sharedPreferences11 = hVar4;
                    } else {
                        sharedPreferences11 = sharedPreferences15;
                    }
                    string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string3);
                    }
                    if (j != 0) {
                        context4 = this.c;
                        sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z7) {
                            if (z7) {
                                eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar19.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string19 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string19);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string19);
                                hVar5 = null;
                                i12 = 0;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i12 = 0;
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i12 = 0;
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar5 = null;
                                } else {
                                    sharedPreferences12 = sharedPreferences12;
                                    i13 = i12;
                                    aVar5 = null;
                                    hVar5 = null;
                                }
                            }
                            i13 = 1;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i12 = 0;
                                eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i12 = 0;
                                eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar5 = null;
                                i13 = 1;
                            } else {
                                sharedPreferences12 = sharedPreferences12;
                                i13 = i12;
                                aVar5 = null;
                                hVar5 = null;
                            }
                        }
                        sharedPreferences13 = context4.getSharedPreferences(str11, i12);
                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z8) {
                            if (z8) {
                                eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                            } else {
                                eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string110 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                hVar6 = hVar5;
                                StringBuilder sbA6 = C0152b.a(str2, string110, 3, str4, str3);
                                dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                strD9 = dVar9.d(string110);
                                if (strD9 == null) {
                                    strD9 = dVar9.d();
                                }
                                C0156f.a(sbA6, strD9, context4, 0, sharedPreferences13);
                            } else {
                                i12 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i13 != 0) {
                                    sharedPreferences14 = hVar6;
                                } else {
                                    sharedPreferences14 = sharedPreferences12;
                                }
                            } else if (i13 != 0) {
                                sharedPreferences14 = hVar6;
                            } else {
                                sharedPreferences14 = sharedPreferences12;
                            }
                            string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                j2 = 0;
                            } else {
                                j2 = Long.parseLong(string4);
                            }
                            strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                        } else {
                            aVar5 = aVar5;
                        }
                        hVar6 = hVar5;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                        } else {
                            eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string111 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                            strD8 = dVar8.d(string111);
                            if (strD8 == null) {
                                strD8 = dVar8.d();
                            }
                            C0156f.a(sb6, strD8, context4, 0, sharedPreferences13);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i13 != 0) {
                                sharedPreferences14 = hVar6;
                            } else {
                                sharedPreferences14 = sharedPreferences12;
                            }
                        } else if (i13 != 0) {
                            sharedPreferences14 = hVar6;
                        } else {
                            sharedPreferences14 = sharedPreferences12;
                        }
                        string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                            j2 = 0;
                        } else {
                            j2 = Long.parseLong(string4);
                        }
                        strA = com.onetrust.otpublishers.headless.Internal.d.a(j2, true, TimeZone.getDefault());
                    } else {
                        strA = "";
                    }
                    uVar = uVar2;
                    uVar.E = a(jSONObject2, i, strA);
                }
                JSONObject jSONObject12 = jSONObject.getJSONObject(str).getJSONObject(str6);
                Context context6 = this.c;
                u uVar3 = uVar;
                SharedPreferences sharedPreferences16 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z10 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z10) {
                    if (z10) {
                        eVar13 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar13 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string20 = sharedPreferences16.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a(str4, 3, str2 + string20);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context6, sharedPreferences16, string20);
                        hVar = null;
                        i2 = 0;
                        i3 = 1;
                    }
                    sharedPreferences = context6.getSharedPreferences(str11, i2);
                    z = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z) {
                        if (z) {
                            eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                        } else {
                            eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string21 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            sharedPreferences2 = sharedPreferences16;
                            StringBuilder sbA7 = C0152b.a(str2, string21, 3, str4, str3);
                            dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                            strD6 = dVar6.d(string21);
                            if (strD6 == null) {
                                strD6 = dVar6.d();
                            }
                            C0156f.a(sbA7, strD6, context6, 0, sharedPreferences);
                        } else {
                            i2 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a && i3 != 0) {
                            sharedPreferences3 = aVar;
                        } else if (i3 != 0) {
                            sharedPreferences3 = hVar;
                        } else {
                            sharedPreferences3 = sharedPreferences2;
                        }
                        string = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                        if (string == null) {
                            string = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                            context3 = this.c;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (!z4) {
                                if (z4) {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string22 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string22);
                                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string22);
                                    i7 = 0;
                                    i8 = 1;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        i7 = 0;
                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i7 = 0;
                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar3 = null;
                                        i8 = 1;
                                    } else {
                                        i8 = i7;
                                        aVar3 = null;
                                    }
                                }
                                hVar3 = null;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                    i8 = 1;
                                } else {
                                    i8 = i7;
                                    aVar3 = null;
                                    hVar3 = null;
                                }
                            }
                            sharedPreferences9 = context3.getSharedPreferences(str11, i7);
                            z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (!z5) {
                                if (z5) {
                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string23 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sbA8 = C0152b.a(str2, string23, 3, str4, str3);
                                    dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strD5 = dVar5.d(string23);
                                    if (strD5 == null) {
                                        strD5 = dVar5.d();
                                    }
                                    C0156f.a(sbA8, strD5, context3, 0, sharedPreferences9);
                                } else {
                                    i7 = 0;
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                    } else {
                                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string24 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                        strD4 = dVar4.d(string24);
                                        if (strD4 == null) {
                                            strD4 = dVar4.d();
                                        }
                                        C0156f.a(sb7, strD4, context3, 0, sharedPreferences9);
                                    }
                                }
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string25 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strD4 = dVar4.d(string25);
                                    if (strD4 == null) {
                                        strD4 = dVar4.d();
                                    }
                                    C0156f.a(sb8, strD4, context3, 0, sharedPreferences9);
                                }
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a && i8 != 0) {
                                sharedPreferences8 = aVar3;
                            } else if (i8 != 0) {
                                sharedPreferences8 = hVar3;
                            }
                            String string26 = sharedPreferences8.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            str5 = string26 != null ? string26 : "";
                        } else {
                            context = this.c;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                string2 = UUID.randomUUID().toString();
                                C0153c.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                            }
                            context2 = this.c;
                            sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (!z2) {
                                if (z2) {
                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string27 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string27);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string27);
                                    i4 = 0;
                                    i5 = 1;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        i4 = 0;
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i4 = 0;
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        i5 = 1;
                                    } else {
                                        i5 = i4;
                                        aVar2 = null;
                                    }
                                }
                                hVar2 = null;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    i5 = 1;
                                } else {
                                    i5 = i4;
                                    aVar2 = null;
                                    hVar2 = null;
                                }
                            }
                            sharedPreferences5 = context2.getSharedPreferences(str11, i4);
                            z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z3) {
                                if (z3) {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                                } else {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string28 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sbA9 = C0152b.a(str2, string28, 3, str4, str3);
                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                    strD3 = dVar3.d(string28);
                                    if (strD3 == null) {
                                        strD3 = dVar3.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA9, strD3, context2, 0));
                                } else {
                                    i6 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a && i5 != 0) {
                                    sharedPreferences6 = aVar2;
                                } else if (i5 != 0) {
                                    sharedPreferences6 = hVar2;
                                } else {
                                    sharedPreferences6 = sharedPreferences4;
                                }
                                C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a && i5 != 0) {
                                    sharedPreferences7 = aVar2;
                                } else if (i5 != 0) {
                                    sharedPreferences7 = hVar2;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                                sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                                str5 = string2;
                            } else {
                                sharedPreferences4 = sharedPreferences4;
                                i6 = i4;
                            }
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string29 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb9 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strD2 = dVar2.d(string29);
                                if (strD2 == null) {
                                    strD2 = dVar2.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb9, strD2, context2, 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i5 != 0) {
                                    sharedPreferences6 = hVar2;
                                } else {
                                    sharedPreferences6 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                            C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i5 != 0) {
                                    sharedPreferences7 = hVar2;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                            sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                            str5 = string2;
                        }
                        uVar3.C = a(jSONObject12, i, str5);
                        if (jSONObjectOptJSONObject.has("showDividerBar")) {
                            return uVar3;
                        }
                        uVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                        return uVar3;
                    }
                    hVar = hVar;
                    sharedPreferences2 = sharedPreferences16;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string30 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                        strD = dVar.d(string30);
                        if (strD == null) {
                            strD = dVar.d();
                        }
                        C0156f.a(sb10, strD, context6, 0, sharedPreferences);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (i3 != 0) {
                            sharedPreferences3 = hVar;
                        } else {
                            sharedPreferences3 = sharedPreferences2;
                        }
                    } else if (i3 != 0) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences2;
                    }
                    string = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string == null) {
                        string = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        context3 = this.c;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z4) {
                            if (z4) {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string210 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string210);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string210);
                                i7 = 0;
                                i8 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                    i8 = 1;
                                } else {
                                    i8 = i7;
                                    aVar3 = null;
                                }
                            }
                            hVar3 = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i8 = 1;
                            } else {
                                i8 = i7;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        }
                        sharedPreferences9 = context3.getSharedPreferences(str11, i7);
                        z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z5) {
                            if (z5) {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string211 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA10 = C0152b.a(str2, string211, 3, str4, str3);
                                dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strD5 = dVar5.d(string211);
                                if (strD5 == null) {
                                    strD5 = dVar5.d();
                                }
                                C0156f.a(sbA10, strD5, context3, 0, sharedPreferences9);
                            } else {
                                i7 = 0;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string212 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb11 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strD4 = dVar4.d(string212);
                                    if (strD4 == null) {
                                        strD4 = dVar4.d();
                                    }
                                    C0156f.a(sb11, strD4, context3, 0, sharedPreferences9);
                                }
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string213 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb12 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strD4 = dVar4.d(string213);
                                if (strD4 == null) {
                                    strD4 = dVar4.d();
                                }
                                C0156f.a(sb12, strD4, context3, 0, sharedPreferences9);
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i8 != 0) {
                                sharedPreferences8 = hVar3;
                            }
                        } else if (i8 != 0) {
                            sharedPreferences8 = hVar3;
                        }
                        String string214 = sharedPreferences8.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                        if (string214 != null) {
                        }
                    } else {
                        context = this.c;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            string2 = UUID.randomUUID().toString();
                            C0153c.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                        }
                        context2 = this.c;
                        sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z2) {
                            if (z2) {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string215 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string215);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string215);
                                i4 = 0;
                                i5 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    i5 = 1;
                                } else {
                                    i5 = i4;
                                    aVar2 = null;
                                }
                            }
                            hVar2 = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar2 = null;
                                hVar2 = null;
                            }
                        }
                        sharedPreferences5 = context2.getSharedPreferences(str11, i4);
                        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z3) {
                            if (z3) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string216 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA11 = C0152b.a(str2, string216, 3, str4, str3);
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strD3 = dVar3.d(string216);
                                if (strD3 == null) {
                                    strD3 = dVar3.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA11, strD3, context2, 0));
                            } else {
                                i6 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i5 != 0) {
                                    sharedPreferences6 = hVar2;
                                } else {
                                    sharedPreferences6 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                            C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i5 != 0) {
                                    sharedPreferences7 = hVar2;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                            sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                            str5 = string2;
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                            i6 = i4;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string217 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb13 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strD2 = dVar2.d(string217);
                            if (strD2 == null) {
                                strD2 = dVar2.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb13, strD2, context2, 0));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i5 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences6 = hVar2;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                        C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar2;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                        str5 = string2;
                    }
                    uVar3.C = a(jSONObject12, i, str5);
                    if (jSONObjectOptJSONObject.has("showDividerBar")) {
                        return uVar3;
                    }
                    uVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                    return uVar3;
                }
                jSONObject12 = jSONObject12;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    i2 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i2 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context6, sharedPreferences16, sharedPreferences16.getString("OT_ACTIVE_PROFILE_ID", ""));
                    i3 = 1;
                } else {
                    i3 = i2;
                    hVar = null;
                }
                aVar = null;
                sharedPreferences = context6.getSharedPreferences(str11, i2);
                z = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z) {
                    if (z) {
                        eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string218 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        sharedPreferences2 = sharedPreferences16;
                        StringBuilder sbA12 = C0152b.a(str2, string218, 3, str4, str3);
                        dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                        strD6 = dVar6.d(string218);
                        if (strD6 == null) {
                            strD6 = dVar6.d();
                        }
                        C0156f.a(sbA12, strD6, context6, 0, sharedPreferences);
                    } else {
                        i2 = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (i3 != 0) {
                            sharedPreferences3 = hVar;
                        } else {
                            sharedPreferences3 = sharedPreferences2;
                        }
                    } else if (i3 != 0) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences2;
                    }
                    string = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string == null) {
                        string = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        context3 = this.c;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z4) {
                            if (z4) {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string219 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string219);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string219);
                                i7 = 0;
                                i8 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                    i8 = 1;
                                } else {
                                    i8 = i7;
                                    aVar3 = null;
                                }
                            }
                            hVar3 = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i8 = 1;
                            } else {
                                i8 = i7;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        }
                        sharedPreferences9 = context3.getSharedPreferences(str11, i7);
                        z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z5) {
                            if (z5) {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2110 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA13 = C0152b.a(str2, string2110, 3, str4, str3);
                                dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strD5 = dVar5.d(string2110);
                                if (strD5 == null) {
                                    strD5 = dVar5.d();
                                }
                                C0156f.a(sbA13, strD5, context3, 0, sharedPreferences9);
                            } else {
                                i7 = 0;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string2111 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb14 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strD4 = dVar4.d(string2111);
                                    if (strD4 == null) {
                                        strD4 = dVar4.d();
                                    }
                                    C0156f.a(sb14, strD4, context3, 0, sharedPreferences9);
                                }
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2112 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb15 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strD4 = dVar4.d(string2112);
                                if (strD4 == null) {
                                    strD4 = dVar4.d();
                                }
                                C0156f.a(sb15, strD4, context3, 0, sharedPreferences9);
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i8 != 0) {
                                sharedPreferences8 = hVar3;
                            }
                        } else if (i8 != 0) {
                            sharedPreferences8 = hVar3;
                        }
                        String string2113 = sharedPreferences8.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                        if (string2113 != null) {
                        }
                    } else {
                        context = this.c;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            string2 = UUID.randomUUID().toString();
                            C0153c.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                        }
                        context2 = this.c;
                        sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z2) {
                            if (z2) {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2114 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string2114);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string2114);
                                i4 = 0;
                                i5 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    i5 = 1;
                                } else {
                                    i5 = i4;
                                    aVar2 = null;
                                }
                            }
                            hVar2 = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar2 = null;
                                hVar2 = null;
                            }
                        }
                        sharedPreferences5 = context2.getSharedPreferences(str11, i4);
                        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z3) {
                            if (z3) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2115 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA14 = C0152b.a(str2, string2115, 3, str4, str3);
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strD3 = dVar3.d(string2115);
                                if (strD3 == null) {
                                    strD3 = dVar3.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA14, strD3, context2, 0));
                            } else {
                                i6 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i5 != 0) {
                                    sharedPreferences6 = hVar2;
                                } else {
                                    sharedPreferences6 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                            C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i5 != 0) {
                                    sharedPreferences7 = hVar2;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                            sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                            str5 = string2;
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                            i6 = i4;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string2116 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb16 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strD2 = dVar2.d(string2116);
                            if (strD2 == null) {
                                strD2 = dVar2.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb16, strD2, context2, 0));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i5 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences6 = hVar2;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                        C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar2;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                        str5 = string2;
                    }
                    uVar3.C = a(jSONObject12, i, str5);
                    if (jSONObjectOptJSONObject.has("showDividerBar")) {
                        return uVar3;
                    }
                    uVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                    return uVar3;
                }
                hVar = hVar;
                sharedPreferences2 = sharedPreferences16;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string31 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb17 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                    strD = dVar.d(string31);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    C0156f.a(sb17, strD, context6, 0, sharedPreferences);
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (i3 != 0) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences2;
                    }
                } else if (i3 != 0) {
                    sharedPreferences3 = hVar;
                } else {
                    sharedPreferences3 = sharedPreferences2;
                }
                string = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string == null) {
                    string = "";
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    context3 = this.c;
                    sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (!z4) {
                        if (z4) {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string2117 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str4, 3, str2 + string2117);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string2117);
                            i7 = 0;
                            i8 = 1;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i8 = 1;
                            } else {
                                i8 = i7;
                                aVar3 = null;
                            }
                        }
                        hVar3 = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            i7 = 0;
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i7 = 0;
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            i8 = 1;
                        } else {
                            i8 = i7;
                            aVar3 = null;
                            hVar3 = null;
                        }
                    }
                    sharedPreferences9 = context3.getSharedPreferences(str11, i7);
                    z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (!z5) {
                        if (z5) {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                        } else {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string2118 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA15 = C0152b.a(str2, string2118, 3, str4, str3);
                            dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                            strD5 = dVar5.d(string2118);
                            if (strD5 == null) {
                                strD5 = dVar5.d();
                            }
                            C0156f.a(sbA15, strD5, context3, 0, sharedPreferences9);
                        } else {
                            i7 = 0;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2119 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb18 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strD4 = dVar4.d(string2119);
                                if (strD4 == null) {
                                    strD4 = dVar4.d();
                                }
                                C0156f.a(sb18, strD4, context3, 0, sharedPreferences9);
                            }
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                        } else {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string21110 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb19 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                            strD4 = dVar4.d(string21110);
                            if (strD4 == null) {
                                strD4 = dVar4.d();
                            }
                            C0156f.a(sb19, strD4, context3, 0, sharedPreferences9);
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (i8 != 0) {
                            sharedPreferences8 = hVar3;
                        }
                    } else if (i8 != 0) {
                        sharedPreferences8 = hVar3;
                    }
                    String string21111 = sharedPreferences8.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string21111 != null) {
                    }
                } else {
                    context = this.c;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        string2 = UUID.randomUUID().toString();
                        C0153c.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                    }
                    context2 = this.c;
                    sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (!z2) {
                        if (z2) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string21112 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str4, 3, str2 + string21112);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string21112);
                            i4 = 0;
                            i5 = 1;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar2 = null;
                            }
                        }
                        hVar2 = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            i4 = 0;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i4 = 0;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            i5 = 1;
                        } else {
                            i5 = i4;
                            aVar2 = null;
                            hVar2 = null;
                        }
                    }
                    sharedPreferences5 = context2.getSharedPreferences(str11, i4);
                    z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z3) {
                        if (z3) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string21113 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA16 = C0152b.a(str2, string21113, 3, str4, str3);
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strD3 = dVar3.d(string21113);
                            if (strD3 == null) {
                                strD3 = dVar3.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA16, strD3, context2, 0));
                        } else {
                            i6 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i5 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences6 = hVar2;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                        C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar2;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                        str5 = string2;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                        i6 = i4;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string21114 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb110 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strD2 = dVar2.d(string21114);
                        if (strD2 == null) {
                            strD2 = dVar2.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb110, strD2, context2, 0));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (i5 != 0) {
                            sharedPreferences6 = hVar2;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                    } else if (i5 != 0) {
                        sharedPreferences6 = hVar2;
                    } else {
                        sharedPreferences6 = sharedPreferences4;
                    }
                    C0165o.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (i5 != 0) {
                            sharedPreferences7 = hVar2;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                    } else if (i5 != 0) {
                        sharedPreferences7 = hVar2;
                    } else {
                        sharedPreferences7 = sharedPreferences4;
                    }
                    sharedPreferences7.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                    str5 = string2;
                }
                uVar3.C = a(jSONObject12, i, str5);
                if (jSONObjectOptJSONObject.has("showDividerBar")) {
                    return uVar3;
                }
                uVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                return uVar3;
            }
        }
        return uVar2;
    }

    public o(int i, Context context) {
        JSONObject jSONObject;
        this.c = context;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        try {
            String string = eVar.b().getString("OT_MOBILE_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        this.b = jSONObject;
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    public static C0203d b(JSONObject jSONObject, int i) {
        C0203d c0203d = new C0203d();
        if (jSONObject.has("show")) {
            c0203d.d = jSONObject.getString("show");
        }
        if (jSONObject.has("showText")) {
            c0203d.c = jSONObject.getString("showText");
        }
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString2 = jSONObject.optString("textColorDark");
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
        c0203d.a = strOptString;
        c0203d.e = strOptString;
        C0202c c0202c = new C0202c();
        String strOptString3 = jSONObject.optString("color");
        String strOptString4 = jSONObject.optString("colorDark");
        if (i == 11) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                str = strOptString4;
            }
        } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
            str = strOptString3;
        }
        c0202c.b = str;
        c0202c.a = a(OTUXParamsKeys.OT_UX_FONT_SIZE, jSONObject);
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
            c0202c.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        if (jSONObject.has("showAsLink")) {
            c0202c.h = String.valueOf(!jSONObject.getBoolean("showAsLink"));
            c0202c.m = String.valueOf(jSONObject.getBoolean("showAsLink"));
        }
        if (jSONObject.has(MessagingConstants.ContentCard.UIKeys.TEXT)) {
            c0202c.g = jSONObject.getString(MessagingConstants.ContentCard.UIKeys.TEXT);
        }
        c0203d.i = c0202c;
        return c0203d;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:123:0x021e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0247  */
    /* JADX WARN: Code duplicated, block: B:147:0x0288  */
    /* JADX WARN: Code duplicated, block: B:161:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:170:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137  */
    /* JADX WARN: Code duplicated, block: B:84:0x015e  */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa  */
    public final A b(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        A a = new A();
        JSONObject jSONObjectA = a();
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject2.has("pageHeaderTitle")) {
                a.i = jSONObject2.getString("pageHeaderTitle");
            }
            if (jSONObject2.has("allowAllConsentText")) {
                jSONObject2.getString("allowAllConsentText");
            }
            if (jSONObject2.has("filter")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("filter");
                if (jSONObject3.has("onColor")) {
                    String strOptString = jSONObject3.optString("onColor");
                    String strOptString2 = jSONObject2.optString("onColorDark");
                    if (i == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                            strOptString = "";
                        } else {
                            strOptString = strOptString2;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                        strOptString = "";
                    }
                    a.f = strOptString;
                }
                if (jSONObject3.has("color")) {
                    String strOptString3 = jSONObject3.optString("color");
                    String strOptString4 = jSONObject2.optString("colorDark");
                    if (i == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                            strOptString3 = "";
                        } else {
                            strOptString3 = strOptString4;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                        strOptString3 = "";
                    }
                    a.g = strOptString3;
                }
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                a.u = e(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR), i);
            }
            a.n = jSONObject2.optString("filterVendorListTitle", "Filter Vendor List");
            a.o = jSONObject2.optString("filterSDKListTitle", "Filter SDK List");
        }
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject4 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject4.has("toggleActiveColor")) {
                String strOptString5 = jSONObject4.optString("toggleActiveColor");
                String strOptString6 = jSONObject4.optString("toggleActiveColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString6)) {
                        str6 = "";
                    } else {
                        str6 = strOptString6;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                    str6 = "";
                } else {
                    str6 = strOptString5;
                }
                a.c = str6;
            }
            if (jSONObject4.has("toggleInactiveColor")) {
                String strOptString7 = jSONObject4.optString("toggleInactiveColor");
                String strOptString8 = jSONObject4.optString("toggleInactiveColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString8)) {
                        str5 = "";
                    } else {
                        str5 = strOptString8;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString7)) {
                    str5 = "";
                } else {
                    str5 = strOptString7;
                }
                a.d = str5;
            }
            String strOptString9 = jSONObject4.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString10 = jSONObject4.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString10)) {
                    str3 = "";
                } else {
                    str3 = strOptString10;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString9)) {
                str3 = "";
            } else {
                str3 = strOptString9;
            }
            a.a = str3;
            if (jSONObjectA.has("purposeListItem")) {
                JSONObject jSONObject5 = jSONObjectA.getJSONObject("purposeListItem");
                a.r = d(jSONObject5, i);
                a.s = d(jSONObject5, i);
                v vVar = new v();
                str = "";
                JSONObject jSONObject6 = jSONObjectA.getJSONObject("purposeListItem");
                C c = new C();
                String strOptString11 = jSONObject6.optString("titleTextColor");
                String strOptString12 = jSONObject6.optString("titleTextColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString12)) {
                        str4 = str;
                    } else {
                        str4 = strOptString12;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString11)) {
                    str4 = str;
                } else {
                    str4 = strOptString11;
                }
                c.c = str4;
                vVar.a = c;
                a.y = vVar;
                String strOptString13 = jSONObject5.optString("titleTextColor");
                String strOptString14 = jSONObject5.optString("titleTextColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString14)) {
                        strOptString13 = str;
                    } else {
                        strOptString13 = strOptString14;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString13)) {
                    strOptString13 = str;
                }
                a.x = strOptString13;
            } else {
                str = "";
            }
        } else {
            str = "";
        }
        if (jSONObjectA.has("buttons")) {
            JSONObject jSONObject7 = jSONObjectA.getJSONObject("buttons");
            if (jSONObject7.has("savePreferencesButton") && jSONObject7.has("savePreferencesButton")) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject("savePreferencesButton");
                a.v = C0204e.a(jSONObject8, i);
                a.w = C0204e.a(jSONObject8, i);
                String strOptString15 = jSONObject8.optString("color");
                String strOptString16 = jSONObject8.optString("colorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString16)) {
                        strOptString15 = str;
                    } else {
                        strOptString15 = strOptString16;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString15)) {
                    strOptString15 = str;
                }
                a.h = strOptString15;
            }
        }
        if (jSONObjectA.has("purposeListItem")) {
            JSONObject jSONObject9 = jSONObjectA.getJSONObject("purposeListItem");
            String strOptString17 = jSONObject9.optString("titleTextColor");
            String strOptString18 = jSONObject9.optString("titleTextColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString18)) {
                    strOptString17 = str;
                } else {
                    strOptString17 = strOptString18;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString17)) {
                strOptString17 = str;
            }
            a.h = strOptString17;
            a.r = d(jSONObject9, i);
            a.t = d(jSONObject9, i);
            a.q = d(jSONObject9, i);
            a.m = strOptString17;
        }
        if (jSONObjectA.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject10 = jSONObjectA.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString19 = jSONObject10.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            String strOptString20 = jSONObject10.optString("lineBreakColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString20)) {
                    strOptString19 = str;
                } else {
                    strOptString19 = strOptString20;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString19)) {
                strOptString19 = str;
            }
            a.b = strOptString19;
        }
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject11 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject11.has("filter")) {
                JSONObject jSONObject12 = jSONObject11.getJSONObject("filter");
                String strOptString21 = jSONObject12.optString("color");
                String strOptString22 = jSONObject12.optString("colorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString22)) {
                        strOptString21 = str;
                    } else {
                        strOptString21 = strOptString22;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString21)) {
                    strOptString21 = str;
                }
                a.g = strOptString21;
                String strOptString23 = jSONObject12.optString("onColor");
                String strOptString24 = jSONObject12.optString("onColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString24)) {
                        str2 = str;
                    } else {
                        str2 = strOptString24;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString23)) {
                    str2 = str;
                } else {
                    str2 = strOptString23;
                }
                a.f = str2;
            }
        }
        return a;
    }

    public static l a(JSONObject jSONObject, int i, boolean z) {
        l lVar = new l();
        if (jSONObject.has("url")) {
            lVar.b = jSONObject.getString("url");
        }
        if (jSONObject.has("show")) {
            lVar.d = String.valueOf(jSONObject.getBoolean("show"));
        }
        lVar.a = C0204e.a(jSONObject, i, z, null);
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    public static C a(JSONObject jSONObject, int i) {
        C c = new C();
        String strOptString = jSONObject.optString("alwaysActiveLabelColor");
        String strOptString2 = jSONObject.optString("alwaysActiveLabelColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = "";
        }
        c.c = strOptString;
        if (jSONObject.has("alwaysActiveLabelText")) {
            c.e = jSONObject.getString("alwaysActiveLabelText");
        }
        c.a = a("alwaysActiveLabelFontSize", jSONObject);
        return c;
    }

    public static i a(String str, JSONObject jSONObject) {
        i iVar = new i();
        if (jSONObject.has(str)) {
            iVar.b = jSONObject.getString(str);
        }
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    public static C a(int i, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        C c = new C();
        if (jSONObject.has("titleTextAlign")) {
            c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject.getString("titleTextAlign"));
        }
        if (jSONObject2.has(str)) {
            c.e = jSONObject2.getString(str);
        }
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = "";
        }
        c.c = strOptString;
        c.a = a("titleFontSize", jSONObject);
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    public static C a(JSONObject jSONObject, int i, String str) {
        C c = new C();
        if (jSONObject.has("titleTextAlign")) {
            c.b = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject.getString("titleTextAlign"));
        }
        c.e = str;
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
        c.c = strOptString;
        c.a = a("titleFontSize", jSONObject);
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public static C a(JSONObject jSONObject, int i, String str, String str2, String str3) {
        C c = new C();
        String strOptString = jSONObject.optString(str);
        String strOptString2 = jSONObject.optString(str2);
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = "";
        }
        c.c = strOptString;
        c.a = a(str3, jSONObject);
        return c;
    }
}
