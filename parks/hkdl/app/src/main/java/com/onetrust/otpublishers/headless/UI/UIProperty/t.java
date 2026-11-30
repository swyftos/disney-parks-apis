package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.h0;
import com.onetrust.otpublishers.headless.Internal.Helper.n0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class t {
    public final int a;
    public final JSONObject b;
    public final Context c;

    public t(Context context) {
        JSONObject jSONObject;
        this.c = context;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        try {
            String string = eVar.b().getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.d.v(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        this.b = jSONObject;
        this.a = 22;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    public static c a(JSONObject jSONObject, int i) {
        c cVar = new c();
        String strOptString = jSONObject.optString("alwaysActiveLabelColor");
        String strOptString2 = jSONObject.optString("alwaysActiveLabelColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = "";
        }
        cVar.c = strOptString;
        if (jSONObject.has("alwaysActiveLabelText")) {
            cVar.e = jSONObject.getString("alwaysActiveLabelText");
        }
        cVar.a = e("alwaysActiveLabelFontSize", jSONObject);
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    public static c b(JSONObject jSONObject, int i, String str) {
        c cVar = new c();
        if (jSONObject.has("titleTextAlign")) {
            cVar.b = com.onetrust.otpublishers.headless.UI.Helper.m.g(jSONObject.getString("titleTextAlign"));
        }
        cVar.e = str;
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
        cVar.c = strOptString;
        cVar.a = e("titleFontSize", jSONObject);
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public static c c(JSONObject jSONObject, int i, String str, String str2, String str3) {
        c cVar = new c();
        String strOptString = jSONObject.optString(str);
        String strOptString2 = jSONObject.optString(str2);
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = "";
        }
        cVar.c = strOptString;
        cVar.a = e(str3, jSONObject);
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    public static c d(JSONObject jSONObject, JSONObject jSONObject2, int i, String str) {
        c cVar = new c();
        if (jSONObject.has("titleTextAlign")) {
            cVar.b = com.onetrust.otpublishers.headless.UI.Helper.m.g(jSONObject.getString("titleTextAlign"));
        }
        if (jSONObject2.has(str)) {
            cVar.e = jSONObject2.getString(str);
        }
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = "";
        }
        cVar.c = strOptString;
        cVar.a = e("titleFontSize", jSONObject);
        return cVar;
    }

    public static n e(String str, JSONObject jSONObject) {
        n nVar = new n();
        if (jSONObject.has(str)) {
            nVar.b = jSONObject.getString(str);
        }
        return nVar;
    }

    public static q f(JSONObject jSONObject, int i, boolean z) {
        q qVar = new q();
        if (jSONObject.has("url")) {
            qVar.b = jSONObject.getString("url");
        }
        if (jSONObject.has("show")) {
            qVar.d = String.valueOf(jSONObject.getBoolean("show"));
        }
        qVar.a = j.b(jSONObject, i, z, null);
        return qVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    public static i j(JSONObject jSONObject, int i) {
        i iVar = new i();
        if (jSONObject.has("show")) {
            iVar.d = jSONObject.getString("show");
        }
        if (jSONObject.has("showText")) {
            iVar.c = jSONObject.getString("showText");
        }
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        String strOptString2 = jSONObject.optString("textColorDark");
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
        iVar.a = strOptString;
        iVar.e = strOptString;
        h hVar = new h();
        String strOptString3 = jSONObject.optString("color");
        String strOptString4 = jSONObject.optString("colorDark");
        if (i == 11) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                str = strOptString4;
            }
        } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
            str = strOptString3;
        }
        hVar.b = str;
        hVar.a = e(OTUXParamsKeys.OT_UX_FONT_SIZE, jSONObject);
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
            hVar.f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        if (jSONObject.has("showAsLink")) {
            hVar.h = String.valueOf(!jSONObject.getBoolean("showAsLink"));
            hVar.m = String.valueOf(jSONObject.getBoolean("showAsLink"));
        }
        if (jSONObject.has(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
            hVar.g = jSONObject.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        }
        iVar.i = hVar;
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    public static c l(JSONObject jSONObject, int i) {
        c cVar = new c();
        if (jSONObject.has("titleTextAlign")) {
            cVar.b = com.onetrust.otpublishers.headless.UI.Helper.m.g(jSONObject.getString("titleTextAlign"));
        }
        if (jSONObject.has("titleText")) {
            cVar.e = jSONObject.getString("titleText");
        }
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = "";
        }
        cVar.c = strOptString;
        cVar.a = e("titleFontSize", jSONObject);
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    public static c m(JSONObject jSONObject, int i) {
        c cVar = new c();
        String strOptString = jSONObject.optString("titleTextColor");
        String strOptString2 = jSONObject.optString("titleTextColorDark");
        if (i == 11) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString = "";
            } else {
                strOptString = strOptString2;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = "";
        }
        cVar.c = strOptString;
        if (jSONObject.has("titleShow")) {
            cVar.d = jSONObject.getString("titleShow");
        }
        cVar.a = e("titleFontSize", jSONObject);
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    public static b n(JSONObject jSONObject, int i) {
        b bVar = new b();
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
            bVar.a = str;
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x040e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0410  */
    /* JADX WARN: Code duplicated, block: B:123:0x0418  */
    /* JADX WARN: Code duplicated, block: B:126:0x042b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0445  */
    /* JADX WARN: Code duplicated, block: B:131:0x044e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0454  */
    /* JADX WARN: Code duplicated, block: B:136:0x045c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0462  */
    /* JADX WARN: Code duplicated, block: B:140:0x0473  */
    /* JADX WARN: Code duplicated, block: B:143:0x048b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0497 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x049c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x049e  */
    /* JADX WARN: Code duplicated, block: B:151:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:154:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:155:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:158:0x04be  */
    /* JADX WARN: Code duplicated, block: B:160:0x04cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:162:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:165:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:167:0x0505  */
    /* JADX WARN: Code duplicated, block: B:169:0x0509  */
    /* JADX WARN: Code duplicated, block: B:170:0x0510  */
    /* JADX WARN: Code duplicated, block: B:173:0x0522  */
    /* JADX WARN: Code duplicated, block: B:174:0x052f  */
    /* JADX WARN: Code duplicated, block: B:177:0x053d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x053f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0547  */
    /* JADX WARN: Code duplicated, block: B:182:0x055a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0572  */
    /* JADX WARN: Code duplicated, block: B:187:0x057b  */
    /* JADX WARN: Code duplicated, block: B:189:0x057f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0586  */
    /* JADX WARN: Code duplicated, block: B:193:0x058c  */
    /* JADX WARN: Code duplicated, block: B:196:0x059d  */
    /* JADX WARN: Code duplicated, block: B:199:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:203:0x05c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x05c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:207:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:210:0x05db  */
    /* JADX WARN: Code duplicated, block: B:211:0x05de  */
    /* JADX WARN: Code duplicated, block: B:214:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:238:0x069e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:240:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:243:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:246:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:248:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:250:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:253:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:254:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:257:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:260:0x0716  */
    /* JADX WARN: Code duplicated, block: B:264:0x0722 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0727 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x0729  */
    /* JADX WARN: Code duplicated, block: B:268:0x072c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0736  */
    /* JADX WARN: Code duplicated, block: B:274:0x073d  */
    /* JADX WARN: Code duplicated, block: B:276:0x0748 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:277:0x074a  */
    /* JADX WARN: Code duplicated, block: B:278:0x0750  */
    /* JADX WARN: Code duplicated, block: B:281:0x0761  */
    /* JADX WARN: Code duplicated, block: B:283:0x077f  */
    /* JADX WARN: Code duplicated, block: B:285:0x0783  */
    /* JADX WARN: Code duplicated, block: B:286:0x078a  */
    /* JADX WARN: Code duplicated, block: B:289:0x079c  */
    /* JADX WARN: Code duplicated, block: B:290:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:293:0x07b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:295:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:298:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:301:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:303:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:304:0x07ee A[PHI: r10
  0x07ee: PHI (r10v18 int) = (r10v17 int), (r10v21 int) binds: [B:292:0x07b3, B:303:0x07ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:306:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:307:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:310:0x0809  */
    /* JADX WARN: Code duplicated, block: B:313:0x0821  */
    /* JADX WARN: Code duplicated, block: B:317:0x082d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:319:0x0831 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0833  */
    /* JADX WARN: Code duplicated, block: B:324:0x0843  */
    /* JADX WARN: Code duplicated, block: B:325:0x0845  */
    /* JADX WARN: Code duplicated, block: B:327:0x084d  */
    /* JADX WARN: Code duplicated, block: B:328:0x0854  */
    /* JADX WARN: Code duplicated, block: B:331:0x086b  */
    /* JADX WARN: Code duplicated, block: B:334:0x0883 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:335:0x0885  */
    /* JADX WARN: Code duplicated, block: B:336:0x088b  */
    /* JADX WARN: Code duplicated, block: B:339:0x089c  */
    /* JADX WARN: Code duplicated, block: B:341:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:343:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:344:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:347:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:348:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:351:0x08f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:352:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:353:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:356:0x090e  */
    /* JADX WARN: Code duplicated, block: B:359:0x0924  */
    /* JADX WARN: Code duplicated, block: B:361:0x0933  */
    /* JADX WARN: Code duplicated, block: B:362:0x0935  */
    /* JADX WARN: Code duplicated, block: B:365:0x093c  */
    /* JADX WARN: Code duplicated, block: B:366:0x0942  */
    /* JADX WARN: Code duplicated, block: B:369:0x0953  */
    /* JADX WARN: Code duplicated, block: B:372:0x0969  */
    /* JADX WARN: Code duplicated, block: B:376:0x097b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:378:0x097f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x0981  */
    /* JADX WARN: Code duplicated, block: B:380:0x0984  */
    /* JADX WARN: Code duplicated, block: B:383:0x098f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:385:0x0993 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:386:0x0995  */
    /* JADX WARN: Code duplicated, block: B:387:0x0998  */
    /* JADX WARN: Code duplicated, block: B:391:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:397:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:165:0x04e4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:281:0x0761, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:339:0x089c, please report this as an issue */
    public final z g(int i) {
        JSONObject jSONObject;
        String str;
        String str2;
        String str3;
        z zVar;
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
        String strP;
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
        String strP2;
        SharedPreferences sharedPreferences6;
        SharedPreferences sharedPreferences7;
        String str5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strP3;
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
        String strP4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar5;
        String strP5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar12;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar6;
        String strP6;
        int i9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar13;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        int i10;
        SharedPreferences sharedPreferences10;
        boolean z6;
        int i11;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar14;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar7;
        String strP7;
        SharedPreferences sharedPreferences11;
        String string3;
        long j;
        String strC;
        Context context4;
        SharedPreferences sharedPreferences12;
        boolean z7;
        int i12;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar15;
        int i13;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar5;
        SharedPreferences sharedPreferences13;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar16;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar8;
        String strP8;
        SharedPreferences sharedPreferences14;
        String string4;
        long j2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar17;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar9;
        String strP9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar18;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar19;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar10;
        String strP10;
        JSONObject jSONObjectH = h();
        if (jSONObjectH == null) {
            return null;
        }
        z zVar2 = new z();
        if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject3 = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
            zVar2.a = l.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), i, jSONObject3.optString("backgroundColorDark"));
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                zVar2.f = jSONObject3.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC);
            }
            if (jSONObject3.has("showOTLogo")) {
                zVar2.j = jSONObject3.getBoolean("showOTLogo");
            }
            zVar2.l = jSONObject3.optString("regionAriaLabel", "");
            if (jSONObject3.has("sdkLevelOptOutShow")) {
                if (jSONObject3.getBoolean("sdkLevelOptOutShow")) {
                    zVar2.i = "true";
                } else {
                    zVar2.i = "false";
                }
            }
            if (jSONObject3.has("sdkListManageServicesLabel")) {
                zVar2.K.e = jSONObject3.getString("sdkListManageServicesLabel");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(zVar2.K.e)) {
                zVar2.K.e = "";
            }
            if (jSONObject3.has("sdkListLabel")) {
                zVar2.U.a.e = jSONObject3.getString("sdkListLabel");
            } else {
                zVar2.U.a.e = "SDKs List";
            }
            zVar2.k = false;
            if (jSONObject3.has("sdkListShow")) {
                zVar2.k = jSONObject3.getBoolean("sdkListShow");
            }
            zVar2.b = l.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), i, jSONObject3.optString("lineBreakColorDark"));
            zVar2.c = l.a(jSONObject3.optString("toggleActiveColor"), i, jSONObject3.optString("toggleActiveColorDark"));
            zVar2.d = l.a(jSONObject3.optString("toggleInactiveColor"), i, jSONObject3.optString("toggleInactiveColorDark"));
            zVar2.r = jSONObject3.optString("clearButtonAnnouncement", "Filters cleared, no items selected");
            zVar2.q = jSONObject3.optString("alphabeticFilterAriaLabel", "Filter <X> through <Y>");
            zVar2.s = jSONObject3.optString("copyConfirmationAriaLabel", "Data Copied to Clipboard");
        }
        if (jSONObjectH.has("logo")) {
            JSONObject jSONObject4 = jSONObjectH.getJSONObject("logo");
            r rVar = new r();
            if (jSONObject4.has("show")) {
                rVar.a = jSONObject4.getString("show");
            }
            if (jSONObject4.has("url")) {
                rVar.b = jSONObject4.getString("url");
            }
            zVar2.P = rVar;
        }
        String str6 = "description";
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject5 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject5.has(OTUXParamsKeys.OT_UX_TITLE)) {
                zVar2.z = j.b(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_TITLE), i, true, this.c);
            }
            if (jSONObject5.has("description")) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("description");
                zVar2.A = j.b(jSONObject6, i, true, this.c);
                q qVar = new q();
                qVar.a = j.b(jSONObject6, i, false, this.c);
                zVar2.T = qVar;
            }
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            JSONObject jSONObject7 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                zVar2.L = j.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), i);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                zVar2.M = j.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), i);
            }
            if (jSONObject7.has("savePreferencesButton")) {
                zVar2.N = j.c(jSONObject7.getJSONObject("savePreferencesButton"), i);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                zVar2.O = j(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON), i);
            }
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject8 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                zVar2.S = f(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK), i, true);
            }
        }
        if (jSONObjectH.has("purposeListItem")) {
            JSONObject jSONObject9 = jSONObjectH.getJSONObject("purposeListItem");
            zVar2.J = a(jSONObject9, i);
            c cVarM = m(jSONObject9, i);
            zVar2.I = cVarM;
            String str7 = cVarM.c;
            if (str7 != null) {
                zVar2.h = str7;
            }
        }
        if (jSONObjectH.has("purposeList")) {
            JSONObject jSONObject10 = jSONObjectH.getJSONObject("purposeList");
            zVar2.H = l(jSONObject10, i);
            String str8 = zVar2.K.e;
            c cVarL = l(jSONObject10, i);
            zVar2.K = cVarL;
            cVarL.d = String.valueOf(true);
            c cVar = zVar2.K;
            Objects.requireNonNull(str8);
            cVar.e = str8;
            q qVar2 = zVar2.U;
            String str9 = qVar2.a.e;
            c cVarL2 = l(jSONObject10, i);
            qVar2.a = cVarL2;
            Objects.requireNonNull(str9);
            cVarL2.e = str9;
            q qVar3 = zVar2.T;
            String str10 = qVar3.a.e;
            c cVarL3 = l(jSONObject10, i);
            qVar3.a = cVarL3;
            cVarL3.e = str10;
            if (zVar2.k) {
                qVar2.d = String.valueOf(true);
                c cVar2 = qVar2.a;
                cVar2.f = 0;
                cVar2.d = String.valueOf(true);
            } else {
                qVar2.d = String.valueOf(false);
                c cVar3 = qVar2.a;
                cVar3.f = 8;
                cVar3.d = String.valueOf(false);
            }
        }
        if (jSONObjectH.has("dsIdDetails")) {
            JSONObject jSONObjectOptJSONObject = jSONObjectH.optJSONObject("dsIdDetails");
            if (jSONObjectOptJSONObject.has("show") && jSONObjectOptJSONObject.optBoolean("show")) {
                zVar2.X = Boolean.toString(jSONObjectOptJSONObject.optBoolean("show"));
                zVar2.B = d(jSONObjectH.getJSONObject("purposeList"), jSONObjectOptJSONObject, i, "titleText");
                if (jSONObjectOptJSONObject.has("showDescription") && jSONObjectOptJSONObject.optBoolean("showDescription")) {
                    zVar2.Y = Boolean.toString(jSONObjectOptJSONObject.optBoolean("showDescription"));
                    zVar2.G = d(jSONObjectH.getJSONObject("purposeListItem"), jSONObjectOptJSONObject, i, "descriptionText");
                }
                String str11 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                if (jSONObjectOptJSONObject.has("showTimestamp") && jSONObjectOptJSONObject.optBoolean("showTimestamp")) {
                    zVar2.Z = Boolean.toString(jSONObjectOptJSONObject.optBoolean("showTimestamp"));
                    zVar2.Z = jSONObjectOptJSONObject.optString("showTimestamp");
                    if (jSONObjectOptJSONObject.has("notYetConsentedText")) {
                        zVar2.F = d(jSONObjectH.getJSONObject("purposeList"), jSONObjectOptJSONObject, i, "notYetConsentedText");
                    }
                    if (jSONObjectOptJSONObject.has("timestampTitleText")) {
                        zVar2.D = d(jSONObjectH.getJSONObject("purposeList"), jSONObjectOptJSONObject, i, "timestampTitleText");
                    }
                    JSONObject jSONObject11 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY).getJSONObject("description");
                    Context context5 = this.c;
                    SharedPreferences sharedPreferences15 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z9 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z9) {
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z9 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string5 = sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", "");
                            jSONObject = jSONObjectH;
                            str2 = "activeprofileId = ";
                            zVar2 = zVar2;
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
                        z6 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z6) {
                            if (z6) {
                                eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i9);
                            } else {
                                eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i9);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar19.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string6 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                                jSONObject2 = jSONObject11;
                                StringBuilder sbA = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string6, 3, str4, str3);
                                dVar10 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                                strP10 = dVar10.p(string6);
                                if (strP10 == null) {
                                    strP10 = dVar10.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA, strP10, context5, 0, sharedPreferences10);
                            } else {
                                i11 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a && i10 != 0) {
                                sharedPreferences11 = aVar4;
                            } else if (i10 != 0) {
                                sharedPreferences11 = hVar4;
                            } else {
                                sharedPreferences11 = sharedPreferences15;
                            }
                            string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", "0");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                j = 0;
                            } else {
                                j = Long.parseLong(string3);
                            }
                            if (j != 0) {
                                context4 = this.c;
                                sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z7) {
                                    if (z7) {
                                        eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string7 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a(str4, 3, str2 + string7);
                                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string7);
                                        hVar5 = null;
                                        i12 = 0;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            i12 = 0;
                                            eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            i12 = 0;
                                            eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        i12 = 0;
                                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i12 = 0;
                                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                                z8 = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z8) {
                                    if (z8) {
                                        eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                    } else {
                                        eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string8 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                        hVar6 = hVar5;
                                        StringBuilder sbA2 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string8, 3, str4, str3);
                                        dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                        strP9 = dVar9.p(string8);
                                        if (strP9 == null) {
                                            strP9 = dVar9.o();
                                        }
                                        com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA2, strP9, context4, 0, sharedPreferences13);
                                    } else {
                                        i12 = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a && i13 != 0) {
                                        sharedPreferences14 = aVar5;
                                    } else if (i13 != 0) {
                                        sharedPreferences14 = hVar6;
                                    } else {
                                        sharedPreferences14 = sharedPreferences12;
                                    }
                                    string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                        j2 = 0;
                                    } else {
                                        j2 = Long.parseLong(string4);
                                    }
                                    strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                                } else {
                                    aVar5 = aVar5;
                                }
                                hVar6 = hVar5;
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                } else {
                                    eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string9 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                    strP8 = dVar8.p(string9);
                                    if (strP8 == null) {
                                        strP8 = dVar8.o();
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb, strP8, context4, 0, sharedPreferences13);
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                                string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                    j2 = 0;
                                } else {
                                    j2 = Long.parseLong(string4);
                                }
                                strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                            } else {
                                strC = "";
                            }
                            zVar = zVar2;
                            zVar.E = b(jSONObject2, i, strC);
                        } else {
                            hVar4 = hVar4;
                            i11 = i9;
                        }
                        str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                        jSONObject2 = jSONObject11;
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar14 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i11);
                        } else {
                            eVar14 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i11);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar14.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string10 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar7 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                            strP7 = dVar7.p(string10);
                            if (strP7 == null) {
                                strP7 = dVar7.o();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb2, strP7, context5, 0, sharedPreferences10);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", "0");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string3);
                        }
                        if (j != 0) {
                            context4 = this.c;
                            sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z7) {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i12 = 0;
                                    eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i12 = 0;
                                    eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar5 = null;
                                    i13 = 1;
                                } else {
                                    sharedPreferences12 = sharedPreferences12;
                                    i13 = i12;
                                    aVar5 = null;
                                    hVar5 = null;
                                }
                            } else {
                                if (z7) {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string11);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string11);
                                    hVar5 = null;
                                    i12 = 0;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        i12 = 0;
                                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i12 = 0;
                                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                            }
                            sharedPreferences13 = context4.getSharedPreferences(str11, i12);
                            z8 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z8) {
                                if (z8) {
                                    eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                } else {
                                    eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string12 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                    hVar6 = hVar5;
                                    StringBuilder sbA3 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string12, 3, str4, str3);
                                    dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                    strP9 = dVar9.p(string12);
                                    if (strP9 == null) {
                                        strP9 = dVar9.o();
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA3, strP9, context4, 0, sharedPreferences13);
                                } else {
                                    i12 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                                string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                    j2 = 0;
                                } else {
                                    j2 = Long.parseLong(string4);
                                }
                                strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                            } else {
                                aVar5 = aVar5;
                            }
                            hVar6 = hVar5;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                            } else {
                                eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string13 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                strP8 = dVar8.p(string13);
                                if (strP8 == null) {
                                    strP8 = dVar8.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb3, strP8, context4, 0, sharedPreferences13);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                j2 = 0;
                            } else {
                                j2 = Long.parseLong(string4);
                            }
                            strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                        } else {
                            strC = "";
                        }
                        zVar = zVar2;
                        zVar.E = b(jSONObject2, i, strC);
                    } else {
                        str4 = "OTCMP";
                        str6 = "description";
                    }
                    jSONObject = jSONObjectH;
                    str2 = "activeprofileId = ";
                    str = OTUXParamsKeys.OT_UX_SUMMARY;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        i9 = 0;
                        eVar13 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i9 = 0;
                        eVar13 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences15, sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", ""));
                        i10 = 1;
                        aVar4 = null;
                    } else {
                        hVar4 = null;
                        aVar4 = null;
                        i10 = i9;
                    }
                    sharedPreferences10 = context5.getSharedPreferences(str11, i9);
                    z6 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z6) {
                        if (z6) {
                            eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i9);
                        } else {
                            eVar19 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i9);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar19.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string14 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                            jSONObject2 = jSONObject11;
                            StringBuilder sbA4 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string14, 3, str4, str3);
                            dVar10 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                            strP10 = dVar10.p(string14);
                            if (strP10 == null) {
                                strP10 = dVar10.o();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA4, strP10, context5, 0, sharedPreferences10);
                        } else {
                            i11 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", "0");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string3);
                        }
                        if (j != 0) {
                            context4 = this.c;
                            sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z7) {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i12 = 0;
                                    eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i12 = 0;
                                    eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar5 = null;
                                    i13 = 1;
                                } else {
                                    sharedPreferences12 = sharedPreferences12;
                                    i13 = i12;
                                    aVar5 = null;
                                    hVar5 = null;
                                }
                            } else {
                                if (z7) {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string15 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string15);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string15);
                                    hVar5 = null;
                                    i12 = 0;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        i12 = 0;
                                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i12 = 0;
                                        eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                            }
                            sharedPreferences13 = context4.getSharedPreferences(str11, i12);
                            z8 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z8) {
                                if (z8) {
                                    eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                                } else {
                                    eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string16 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                    hVar6 = hVar5;
                                    StringBuilder sbA5 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string16, 3, str4, str3);
                                    dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                    strP9 = dVar9.p(string16);
                                    if (strP9 == null) {
                                        strP9 = dVar9.o();
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA5, strP9, context4, 0, sharedPreferences13);
                                } else {
                                    i12 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                                string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                    j2 = 0;
                                } else {
                                    j2 = Long.parseLong(string4);
                                }
                                strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                            } else {
                                aVar5 = aVar5;
                            }
                            hVar6 = hVar5;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                            } else {
                                eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string17 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                strP8 = dVar8.p(string17);
                                if (strP8 == null) {
                                    strP8 = dVar8.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb4, strP8, context4, 0, sharedPreferences13);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                j2 = 0;
                            } else {
                                j2 = Long.parseLong(string4);
                            }
                            strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                        } else {
                            strC = "";
                        }
                        zVar = zVar2;
                        zVar.E = b(jSONObject2, i, strC);
                    } else {
                        hVar4 = hVar4;
                        i11 = i9;
                    }
                    str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                    jSONObject2 = jSONObject11;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar14 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", i11);
                    } else {
                        eVar14 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", i11);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar14.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string18 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar7 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                        strP7 = dVar7.p(string18);
                        if (strP7 == null) {
                            strP7 = dVar7.o();
                        }
                        com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb5, strP7, context5, 0, sharedPreferences10);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    string3 = sharedPreferences11.getString("OTT_LAST_GIVEN_CONSENT", "0");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string3);
                    }
                    if (j != 0) {
                        context4 = this.c;
                        sharedPreferences12 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z7) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i12 = 0;
                                eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i12 = 0;
                                eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar5 = null;
                                i13 = 1;
                            } else {
                                sharedPreferences12 = sharedPreferences12;
                                i13 = i12;
                                aVar5 = null;
                                hVar5 = null;
                            }
                        } else {
                            if (z7) {
                                eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar18 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar18.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string19 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string19);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences12, string19);
                                hVar5 = null;
                                i12 = 0;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i12 = 0;
                                    eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i12 = 0;
                                    eVar15 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                        }
                        sharedPreferences13 = context4.getSharedPreferences(str11, i12);
                        z8 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z8) {
                            if (z8) {
                                eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                            } else {
                                eVar17 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar17.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string110 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                                hVar6 = hVar5;
                                StringBuilder sbA6 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string110, 3, str4, str3);
                                dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                                strP9 = dVar9.p(string110);
                                if (strP9 == null) {
                                    strP9 = dVar9.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA6, strP9, context4, 0, sharedPreferences13);
                            } else {
                                i12 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                j2 = 0;
                            } else {
                                j2 = Long.parseLong(string4);
                            }
                            strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                        } else {
                            aVar5 = aVar5;
                        }
                        hVar6 = hVar5;
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i12);
                        } else {
                            eVar16 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i12);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar16.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string111 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                            strP8 = dVar8.p(string111);
                            if (strP8 == null) {
                                strP8 = dVar8.o();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb6, strP8, context4, 0, sharedPreferences13);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        string4 = sharedPreferences14.getString("OTT_LAST_GIVEN_CONSENT", "0");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                            j2 = 0;
                        } else {
                            j2 = Long.parseLong(string4);
                        }
                        strC = com.onetrust.otpublishers.headless.Internal.d.c(j2, true, TimeZone.getDefault());
                    } else {
                        strC = "";
                    }
                    zVar = zVar2;
                    zVar.E = b(jSONObject2, i, strC);
                } else {
                    jSONObject = jSONObjectH;
                    str = OTUXParamsKeys.OT_UX_SUMMARY;
                    str2 = "activeprofileId = ";
                    str6 = "description";
                    str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
                    str11 = str11;
                    zVar = zVar2;
                    str4 = "OTCMP";
                }
                JSONObject jSONObject12 = jSONObject.getJSONObject(str).getJSONObject(str6);
                Context context6 = this.c;
                z zVar3 = zVar;
                SharedPreferences sharedPreferences16 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z10 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z10) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z10 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string20 = sharedPreferences16.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a(str4, 3, str2 + string20);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context6, sharedPreferences16, string20);
                        hVar = null;
                        i2 = 0;
                        i3 = 1;
                    }
                    sharedPreferences = context6.getSharedPreferences(str11, i2);
                    z = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z) {
                        if (z) {
                            eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                        } else {
                            eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string21 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            sharedPreferences2 = sharedPreferences16;
                            StringBuilder sbA7 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string21, 3, str4, str3);
                            dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                            strP6 = dVar6.p(string21);
                            if (strP6 == null) {
                                strP6 = dVar6.o();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA7, strP6, context6, 0, sharedPreferences);
                        } else {
                            i2 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a && i3 != 0) {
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
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            context = this.c;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                string2 = UUID.randomUUID().toString();
                                com.onetrust.otpublishers.headless.Internal.Helper.v.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                            }
                            context2 = this.c;
                            sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z2) {
                                if (z2) {
                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string22 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string22);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string22);
                                    i4 = 0;
                                    i5 = 1;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        i4 = 0;
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i4 = 0;
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                            z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z3) {
                                if (z3) {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                                } else {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string23 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sbA8 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string23, 3, str4, str3);
                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                    strP3 = dVar3.p(string23);
                                    if (strP3 == null) {
                                        strP3 = dVar3.o();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA8, strP3, context2, 0));
                                } else {
                                    i6 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a && i5 != 0) {
                                    sharedPreferences6 = aVar2;
                                } else if (i5 != 0) {
                                    sharedPreferences6 = hVar2;
                                } else {
                                    sharedPreferences6 = sharedPreferences4;
                                }
                                h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                                if (!com.onetrust.otpublishers.headless.cmp.h.a && i5 != 0) {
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
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string24 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP2 = dVar2.p(string24);
                                if (strP2 == null) {
                                    strP2 = dVar2.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb7, strP2, context2, 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            context3 = this.c;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z4) {
                                if (z4) {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string25 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a(str4, 3, str2 + string25);
                                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string25);
                                    i7 = 0;
                                    i8 = 1;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        i7 = 0;
                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i7 = 0;
                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                            z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z5) {
                                if (z5) {
                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string26 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sbA9 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string26, 3, str4, str3);
                                    dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strP5 = dVar5.p(string26);
                                    if (strP5 == null) {
                                        strP5 = dVar5.o();
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA9, strP5, context3, 0, sharedPreferences9);
                                } else {
                                    i7 = 0;
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                    } else {
                                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string27 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                        strP4 = dVar4.p(string27);
                                        if (strP4 == null) {
                                            strP4 = dVar4.o();
                                        }
                                        com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb8, strP4, context3, 0, sharedPreferences9);
                                    }
                                }
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string28 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb9 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strP4 = dVar4.p(string28);
                                    if (strP4 == null) {
                                        strP4 = dVar4.o();
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb9, strP4, context3, 0, sharedPreferences9);
                                }
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a && i8 != 0) {
                                sharedPreferences8 = aVar3;
                            } else if (i8 != 0) {
                                sharedPreferences8 = hVar3;
                            }
                            String string29 = sharedPreferences8.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            str5 = string29 != null ? string29 : "";
                        }
                        zVar3.C = b(jSONObject12, i, str5);
                        if (jSONObjectOptJSONObject.has("showDividerBar")) {
                            return zVar3;
                        }
                        zVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                        return zVar3;
                    }
                    hVar = hVar;
                    sharedPreferences2 = sharedPreferences16;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string30 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                        strP = dVar.p(string30);
                        if (strP == null) {
                            strP = dVar.o();
                        }
                        com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb10, strP, context6, 0, sharedPreferences);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        context3 = this.c;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z4) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i8 = 1;
                            } else {
                                i8 = i7;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        } else {
                            if (z4) {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string210 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string210);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string210);
                                i7 = 0;
                                i8 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                    i8 = 1;
                                } else {
                                    i8 = i7;
                                    aVar3 = null;
                                }
                            }
                            hVar3 = null;
                        }
                        sharedPreferences9 = context3.getSharedPreferences(str11, i7);
                        z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z5) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string211 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb11 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strP4 = dVar4.p(string211);
                                if (strP4 == null) {
                                    strP4 = dVar4.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb11, strP4, context3, 0, sharedPreferences9);
                            }
                        } else {
                            if (z5) {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string212 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA10 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string212, 3, str4, str3);
                                dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strP5 = dVar5.p(string212);
                                if (strP5 == null) {
                                    strP5 = dVar5.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA10, strP5, context3, 0, sharedPreferences9);
                            } else {
                                i7 = 0;
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string213 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb12 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strP4 = dVar4.p(string213);
                                    if (strP4 == null) {
                                        strP4 = dVar4.o();
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb12, strP4, context3, 0, sharedPreferences9);
                                }
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            string2 = UUID.randomUUID().toString();
                            com.onetrust.otpublishers.headless.Internal.Helper.v.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                        }
                        context2 = this.c;
                        sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z2) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar2 = null;
                                hVar2 = null;
                            }
                        } else {
                            if (z2) {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string215 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string215);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string215);
                                i4 = 0;
                                i5 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    i5 = 1;
                                } else {
                                    i5 = i4;
                                    aVar2 = null;
                                }
                            }
                            hVar2 = null;
                        }
                        sharedPreferences5 = context2.getSharedPreferences(str11, i4);
                        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z3) {
                            if (z3) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string216 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA11 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string216, 3, str4, str3);
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP3 = dVar3.p(string216);
                                if (strP3 == null) {
                                    strP3 = dVar3.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA11, strP3, context2, 0));
                            } else {
                                i6 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string217 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb13 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP2 = dVar2.p(string217);
                            if (strP2 == null) {
                                strP2 = dVar2.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb13, strP2, context2, 0));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    zVar3.C = b(jSONObject12, i, str5);
                    if (jSONObjectOptJSONObject.has("showDividerBar")) {
                        return zVar3;
                    }
                    zVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                    return zVar3;
                }
                jSONObject12 = jSONObject12;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    i2 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i2 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context6, sharedPreferences16, sharedPreferences16.getString("OT_ACTIVE_PROFILE_ID", ""));
                    i3 = 1;
                } else {
                    i3 = i2;
                    hVar = null;
                }
                aVar = null;
                sharedPreferences = context6.getSharedPreferences(str11, i2);
                z = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z) {
                    if (z) {
                        eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar12 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string218 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        sharedPreferences2 = sharedPreferences16;
                        StringBuilder sbA12 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string218, 3, str4, str3);
                        dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                        strP6 = dVar6.p(string218);
                        if (strP6 == null) {
                            strP6 = dVar6.o();
                        }
                        com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA12, strP6, context6, 0, sharedPreferences);
                    } else {
                        i2 = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        context3 = this.c;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z4) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i8 = 1;
                            } else {
                                i8 = i7;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        } else {
                            if (z4) {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string219 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string219);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string219);
                                i7 = 0;
                                i8 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i7 = 0;
                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                    i8 = 1;
                                } else {
                                    i8 = i7;
                                    aVar3 = null;
                                }
                            }
                            hVar3 = null;
                        }
                        sharedPreferences9 = context3.getSharedPreferences(str11, i7);
                        z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z5) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2110 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb14 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strP4 = dVar4.p(string2110);
                                if (strP4 == null) {
                                    strP4 = dVar4.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb14, strP4, context3, 0, sharedPreferences9);
                            }
                        } else {
                            if (z5) {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2111 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA13 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string2111, 3, str4, str3);
                                dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strP5 = dVar5.p(string2111);
                                if (strP5 == null) {
                                    strP5 = dVar5.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA13, strP5, context3, 0, sharedPreferences9);
                            } else {
                                i7 = 0;
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                                } else {
                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string2112 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb15 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                    strP4 = dVar4.p(string2112);
                                    if (strP4 == null) {
                                        strP4 = dVar4.o();
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb15, strP4, context3, 0, sharedPreferences9);
                                }
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            string2 = UUID.randomUUID().toString();
                            com.onetrust.otpublishers.headless.Internal.Helper.v.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                        }
                        context2 = this.c;
                        sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z2) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar2 = null;
                                hVar2 = null;
                            }
                        } else {
                            if (z2) {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2114 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str4, 3, str2 + string2114);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string2114);
                                i4 = 0;
                                i5 = 1;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    i5 = 1;
                                } else {
                                    i5 = i4;
                                    aVar2 = null;
                                }
                            }
                            hVar2 = null;
                        }
                        sharedPreferences5 = context2.getSharedPreferences(str11, i4);
                        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z3) {
                            if (z3) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string2115 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA14 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string2115, 3, str4, str3);
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP3 = dVar3.p(string2115);
                                if (strP3 == null) {
                                    strP3 = dVar3.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA14, strP3, context2, 0));
                            } else {
                                i6 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string2116 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb16 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP2 = dVar2.p(string2116);
                            if (strP2 == null) {
                                strP2 = dVar2.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb16, strP2, context2, 0));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    zVar3.C = b(jSONObject12, i, str5);
                    if (jSONObjectOptJSONObject.has("showDividerBar")) {
                        return zVar3;
                    }
                    zVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                    return zVar3;
                }
                hVar = hVar;
                sharedPreferences2 = sharedPreferences16;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", i2);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string31 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb17 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context6);
                    strP = dVar.p(string31);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb17, strP, context6, 0, sharedPreferences);
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    context3 = this.c;
                    sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z4) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            i7 = 0;
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i7 = 0;
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            i8 = 1;
                        } else {
                            i8 = i7;
                            aVar3 = null;
                            hVar3 = null;
                        }
                    } else {
                        if (z4) {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string2117 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str4, 3, str2 + string2117);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string2117);
                            i7 = 0;
                            i8 = 1;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i7 = 0;
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i8 = 1;
                            } else {
                                i8 = i7;
                                aVar3 = null;
                            }
                        }
                        hVar3 = null;
                    }
                    sharedPreferences9 = context3.getSharedPreferences(str11, i7);
                    z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z5) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                        } else {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string2118 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb18 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                            strP4 = dVar4.p(string2118);
                            if (strP4 == null) {
                                strP4 = dVar4.o();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb18, strP4, context3, 0, sharedPreferences9);
                        }
                    } else {
                        if (z5) {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                        } else {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string2119 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA15 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string2119, 3, str4, str3);
                            dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                            strP5 = dVar5.p(string2119);
                            if (strP5 == null) {
                                strP5 = dVar5.o();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(sbA15, strP5, context3, 0, sharedPreferences9);
                        } else {
                            i7 = 0;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i7);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i7);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string21110 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb19 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                strP4 = dVar4.p(string21110);
                                if (strP4 == null) {
                                    strP4 = dVar4.o();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(sb19, strP4, context3, 0, sharedPreferences9);
                            }
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    string2 = eVar3.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        string2 = UUID.randomUUID().toString();
                        com.onetrust.otpublishers.headless.Internal.Helper.v.a(eVar3, "OT_GENERIC_PROFILE_IDENTIFIER", string2);
                    }
                    context2 = this.c;
                    sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z2) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            i4 = 0;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i4 = 0;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            i5 = 1;
                        } else {
                            i5 = i4;
                            aVar2 = null;
                            hVar2 = null;
                        }
                    } else {
                        if (z2) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string21112 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str4, 3, str2 + string21112);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string21112);
                            i4 = 0;
                            i5 = 1;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar2 = null;
                            }
                        }
                        hVar2 = null;
                    }
                    sharedPreferences5 = context2.getSharedPreferences(str11, i4);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        if (z3) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i4);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i4);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string21113 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA16 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str2, string21113, 3, str4, str3);
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP3 = dVar3.p(string21113);
                            if (strP3 == null) {
                                strP3 = dVar3.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA16, strP3, context2, 0));
                        } else {
                            i6 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i6);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i6);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string21114 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb110 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP2 = dVar2.p(string21114);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb110, strP2, context2, 0));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    h0.a(sharedPreferences6, "OTT_DATA_SUBJECT_IDENTIFIER", string2);
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                zVar3.C = b(jSONObject12, i, str5);
                if (jSONObjectOptJSONObject.has("showDividerBar")) {
                    return zVar3;
                }
                zVar3.a0 = jSONObjectOptJSONObject.getBoolean("showDividerBar");
                return zVar3;
            }
        }
        return zVar2;
    }

    public final JSONObject h() {
        return this.b.has("preferenceCenterData") ? this.b.getJSONObject("preferenceCenterData") : new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:119:0x0211  */
    /* JADX WARN: Code duplicated, block: B:131:0x023b  */
    /* JADX WARN: Code duplicated, block: B:143:0x027d  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:166:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0128  */
    /* JADX WARN: Code duplicated, block: B:80:0x0150  */
    /* JADX WARN: Code duplicated, block: B:92:0x019b  */
    public final a i(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        a aVar = new a();
        JSONObject jSONObjectH = h();
        JSONObject jSONObject = (jSONObjectH == null || !jSONObjectH.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) ? null : jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject2.has("pageHeaderTitle")) {
                aVar.i = jSONObject2.getString("pageHeaderTitle");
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
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                            strOptString = "";
                        } else {
                            strOptString = strOptString2;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                        strOptString = "";
                    }
                    aVar.f = strOptString;
                }
                if (jSONObject3.has("color")) {
                    String strOptString3 = jSONObject3.optString("color");
                    String strOptString4 = jSONObject2.optString("colorDark");
                    if (i == 11) {
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                            strOptString3 = "";
                        } else {
                            strOptString3 = strOptString4;
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                        strOptString3 = "";
                    }
                    aVar.g = strOptString3;
                }
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                aVar.u = n(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR), i);
            }
            aVar.n = jSONObject2.optString("filterVendorListTitle", "Filter Vendor List");
            aVar.o = jSONObject2.optString("filterSDKListTitle", "Filter SDK List");
        }
        if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject4 = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject4.has("toggleActiveColor")) {
                String strOptString5 = jSONObject4.optString("toggleActiveColor");
                String strOptString6 = jSONObject4.optString("toggleActiveColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString6)) {
                        str6 = "";
                    } else {
                        str6 = strOptString6;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                    str6 = "";
                } else {
                    str6 = strOptString5;
                }
                aVar.c = str6;
            }
            if (jSONObject4.has("toggleInactiveColor")) {
                String strOptString7 = jSONObject4.optString("toggleInactiveColor");
                String strOptString8 = jSONObject4.optString("toggleInactiveColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString8)) {
                        str5 = "";
                    } else {
                        str5 = strOptString8;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString7)) {
                    str5 = "";
                } else {
                    str5 = strOptString7;
                }
                aVar.d = str5;
            }
            String strOptString9 = jSONObject4.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString10 = jSONObject4.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString10)) {
                    str3 = "";
                } else {
                    str3 = strOptString10;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString9)) {
                str3 = "";
            } else {
                str3 = strOptString9;
            }
            aVar.a = str3;
            if (jSONObjectH.has("purposeListItem")) {
                JSONObject jSONObject5 = jSONObjectH.getJSONObject("purposeListItem");
                aVar.r = m(jSONObject5, i);
                aVar.s = m(jSONObject5, i);
                a0 a0Var = new a0();
                str = "";
                JSONObject jSONObject6 = jSONObjectH.getJSONObject("purposeListItem");
                c cVar = new c();
                String strOptString11 = jSONObject6.optString("titleTextColor");
                String strOptString12 = jSONObject6.optString("titleTextColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString12)) {
                        str4 = str;
                    } else {
                        str4 = strOptString12;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString11)) {
                    str4 = str;
                } else {
                    str4 = strOptString11;
                }
                cVar.c = str4;
                a0Var.a = cVar;
                aVar.y = a0Var;
                String strOptString13 = jSONObject5.optString("titleTextColor");
                String strOptString14 = jSONObject5.optString("titleTextColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString14)) {
                        strOptString13 = str;
                    } else {
                        strOptString13 = strOptString14;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString13)) {
                    strOptString13 = str;
                }
                aVar.x = strOptString13;
            } else {
                str = "";
            }
        } else {
            str = "";
        }
        if (jSONObjectH.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            JSONObject jSONObject7 = jSONObjectH.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObject7.has("savePreferencesButton") && jSONObject7.has("savePreferencesButton")) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject("savePreferencesButton");
                aVar.v = j.c(jSONObject8, i);
                aVar.w = j.c(jSONObject8, i);
                String strOptString15 = jSONObject8.optString("color");
                String strOptString16 = jSONObject8.optString("colorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString16)) {
                        strOptString15 = str;
                    } else {
                        strOptString15 = strOptString16;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString15)) {
                    strOptString15 = str;
                }
                aVar.h = strOptString15;
            }
        }
        if (jSONObjectH.has("purposeListItem")) {
            JSONObject jSONObject9 = jSONObjectH.getJSONObject("purposeListItem");
            String strOptString17 = jSONObject9.optString("titleTextColor");
            String strOptString18 = jSONObject9.optString("titleTextColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString18)) {
                    strOptString17 = str;
                } else {
                    strOptString17 = strOptString18;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString17)) {
                strOptString17 = str;
            }
            aVar.h = strOptString17;
            aVar.r = m(jSONObject9, i);
            aVar.t = m(jSONObject9, i);
            aVar.q = m(jSONObject9, i);
            aVar.m = strOptString17;
        }
        if (jSONObjectH.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject10 = jSONObjectH.getJSONObject(OTVendorListMode.GENERAL);
            String strOptString19 = jSONObject10.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            String strOptString20 = jSONObject10.optString("lineBreakColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString20)) {
                    strOptString19 = str;
                } else {
                    strOptString19 = strOptString20;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString19)) {
                strOptString19 = str;
            }
            aVar.b = strOptString19;
        }
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject11 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject11.has("filter")) {
                JSONObject jSONObject12 = jSONObject11.getJSONObject("filter");
                String strOptString21 = jSONObject12.optString("color");
                String strOptString22 = jSONObject12.optString("colorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString22)) {
                        strOptString21 = str;
                    } else {
                        strOptString21 = strOptString22;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString21)) {
                    strOptString21 = str;
                }
                aVar.g = strOptString21;
                String strOptString23 = jSONObject12.optString("onColor");
                String strOptString24 = jSONObject12.optString("onColorDark");
                if (i == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString24)) {
                        str2 = str;
                    } else {
                        str2 = strOptString24;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString23)) {
                    str2 = str;
                } else {
                    str2 = strOptString23;
                }
                aVar.f = str2;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0150  */
    /* JADX WARN: Code duplicated, block: B:90:0x0203  */
    public final w k() {
        JSONObject jSONObject = this.b.has("bannerData") ? this.b.getJSONObject("bannerData") : null;
        if (jSONObject == null) {
            return null;
        }
        w wVar = new w();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject2.has("layoutHeight")) {
                wVar.b = jSONObject2.getString("layoutHeight");
            }
            wVar.p = jSONObject2.optString("regionAriaLabel", "");
            int i = this.a;
            String strOptString = jSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString2 = jSONObject2.optString("backgroundColorDark");
            if (i == 11) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    strOptString = "";
                } else {
                    strOptString = strOptString2;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                strOptString = "";
            }
            wVar.a = strOptString;
        }
        if (jSONObject.has("logo")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("logo");
            r rVar = new r();
            if (jSONObject3.has("show")) {
                rVar.a = jSONObject3.getString("show");
            }
            if (jSONObject3.has("url")) {
                rVar.b = jSONObject3.getString("url");
            }
            wVar.n = rVar;
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject4 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject4.has(OTUXParamsKeys.OT_UX_TITLE)) {
                JSONObject jSONObject5 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                wVar.c = j.b(jSONObject5, this.a, true, null);
                int i2 = this.a;
                c cVar = new c();
                if (jSONObject5.has("textAlign")) {
                    cVar.b = com.onetrust.otpublishers.headless.UI.Helper.m.g(jSONObject5.getString("textAlign"));
                }
                String strOptString3 = jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString4 = jSONObject5.optString("textColorDark");
                if (i2 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                        strOptString3 = "";
                    } else {
                        strOptString3 = strOptString4;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                    strOptString3 = "";
                }
                cVar.c = strOptString3;
                cVar.a = j.d(jSONObject5);
                if (jSONObject4.has("dpdTitle")) {
                    cVar.e = com.onetrust.otpublishers.headless.UI.extensions.l.b(this.c, jSONObject4.getJSONObject("dpdTitle").optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                }
                wVar.d = cVar;
            }
            if (jSONObject4.has("description")) {
                JSONObject jSONObject6 = jSONObject4.getJSONObject("description");
                wVar.e = j.b(jSONObject6, this.a, true, this.c);
                int i3 = this.a;
                c cVar2 = new c();
                if (jSONObject6.has("textAlign")) {
                    cVar2.b = com.onetrust.otpublishers.headless.UI.Helper.m.g(jSONObject6.getString("textAlign"));
                }
                String strOptString5 = jSONObject6.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString6 = jSONObject6.optString("textColorDark");
                if (i3 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString6)) {
                        strOptString5 = "";
                    } else {
                        strOptString5 = strOptString6;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                    strOptString5 = "";
                }
                cVar2.c = strOptString5;
                cVar2.a = j.d(jSONObject6);
                if (jSONObject4.has("dpdDescription")) {
                    cVar2.e = com.onetrust.otpublishers.headless.UI.extensions.l.b(this.c, jSONObject4.getJSONObject("dpdDescription").optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                }
                wVar.f = cVar2;
            }
            if (jSONObject4.has("additionalDescription")) {
                wVar.g = j.b(jSONObject4.getJSONObject("additionalDescription"), this.a, true, this.c);
            }
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            JSONObject jSONObject7 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                wVar.i = j.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL), this.a);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                wVar.j = j.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL), this.a);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                h hVarC = j.c(jSONObject8, this.a);
                if (jSONObject8.has("showAsLink")) {
                    hVarC.m = String.valueOf(jSONObject8.getBoolean("showAsLink"));
                }
                int i4 = this.a;
                String strOptString7 = jSONObject8.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                String strOptString8 = jSONObject8.optString("textColorDark");
                if (i4 == 11) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString8)) {
                        strOptString7 = "";
                    } else {
                        strOptString7 = strOptString8;
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString7)) {
                    strOptString7 = "";
                }
                hVarC.d = strOptString7;
                wVar.k = hVarC;
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                wVar.h = j(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON), this.a);
            }
            if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                JSONObject jSONObject9 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                q qVarF = f(jSONObject9, this.a, true);
                String strOptString9 = jSONObject9.optString("textNonIAB", "");
                String strOptString10 = jSONObject9.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString9)) {
                    strOptString9 = strOptString10;
                }
                qVarF.a.e = strOptString9;
                wVar.m = qVarF;
            }
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject10 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            if (jSONObject10.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                q qVarF2 = f(jSONObject10.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK), this.a, true);
                wVar.l = qVarF2;
                wVar.m.a.b = qVarF2.a.b;
            }
        }
        JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(OTVendorListMode.GENERAL);
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
            wVar.t = jSONObjectOptJSONObject.optString("qrCodeAriaLabel", "Scan the QR code below for <X>");
            wVar.u = jSONObjectOptJSONObject.optString("headingAriaLabel", "Heading");
            jSONObjectOptJSONObject.optString("selectedAriaLabel", "Selected");
            wVar.v = jSONObjectOptJSONObject.optString("filterAriaLabel", "Filter");
        }
        return wVar;
    }

    public t(int i, Context context) {
        JSONObject jSONObject;
        this.c = context;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        try {
            String string = eVar.b().getString("OT_MOBILE_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        this.b = jSONObject;
        this.a = i;
    }
}
