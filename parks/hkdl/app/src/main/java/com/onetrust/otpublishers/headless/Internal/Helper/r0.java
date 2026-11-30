package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class r0 {
    public final Context a;
    public JSONObject b = new JSONObject();
    public JSONObject c = new JSONObject();
    public final SharedPreferences d;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g e;
    public String f;
    public final l g;
    public final com.onetrust.otpublishers.headless.cmp.consent.a h;

    /* JADX WARN: Code duplicated, block: B:11:0x0062  */
    /* JADX WARN: Code duplicated, block: B:13:0x0066  */
    /* JADX WARN: Code duplicated, block: B:14:0x006c  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:18:0x008a  */
    public r0(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        this.a = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        this.d = sharedPreferences;
        this.e = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        this.g = new l(context);
        this.h = new com.onetrust.otpublishers.headless.cmp.consent.a(context);
    }

    public static void c(f fVar, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        for (int i = 0; i < jSONObject2.length(); i++) {
            String string = jSONObject2.names().getString(i);
            if (fVar.y(string)) {
                jSONObject.getJSONObject(fVar.u(string)).put(f.r(string), jSONObject2.getInt(string));
            }
        }
        OTLogger.a("CustomGroupDetails", 3, "IAB purposes updated : " + jSONObject);
    }

    public static boolean i(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if ((str.startsWith("IAB") || str.startsWith("ISF")) && !jSONObject.has(f.r(str))) {
            return str.startsWith("ISF") && jSONObject2.has(f.r(str));
        }
        return true;
    }

    public final String a(String str) {
        JSONObject jSONObject = new JSONObject(this.e.a.b().getString("DOMAIN_PARENT_ID_MAP", ""));
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public final void b() {
        new com.onetrust.otpublishers.headless.gpp.templates.e(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.b(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.g(this.a).b();
        new com.onetrust.otpublishers.headless.gpp.templates.c(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.d(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.f(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.d(this.a).d();
    }

    public final void d(String str, JSONObject jSONObject, boolean z) {
        if (z) {
            w.a("updated IAB user choices", 4, str, "CustomGroupDetails");
            h0.a(this.d, "OTT_IAB_CONSENTABLE_PURPOSES", str);
            if (jSONObject != null) {
                z.a(jSONObject, this.d.edit(), "OT_IAB_ACTIVE_VENDORLIST");
            }
            OTLogger.a("CustomGroupDetails", 4, "is IAB enabled : " + com.onetrust.otpublishers.headless.Internal.d.C(this.a));
            if (com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                Context context = this.a;
                new f(context).i(context, false);
            }
        } else {
            w.a("updated IAB user choices ", 4, str, "CustomGroupDetails");
            this.d.edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", str).apply();
            this.c = new JSONObject();
            Context context2 = this.a;
            new f(context2).i(context2, false);
        }
        Context context3 = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = this.e;
        if (gVar.C()) {
            JSONObject jSONObjectC = gVar.c();
            JSONObject jSONObject2 = null;
            try {
                String string = gVar.a.b().getString("OT_GOOGLE_VENDOR_DATA", null);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject2 = new JSONObject(string);
                }
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("error while getting culture data json on getGoogleVendorsData, err: "), 6, "OneTrust");
            }
            try {
                if (jSONObjectC == null) {
                    OTLogger.a("GoogleVendorHelper", 5, "Google additional string not generated: Google vendor data is null");
                    return;
                }
                String string2 = "1";
                if (jSONObject2 != null && jSONObject2.has("vendorListVersion")) {
                    string2 = jSONObject2.getString("vendorListVersion");
                }
                String string3 = "" + string2 + "~";
                JSONArray jSONArrayNames = jSONObjectC.names();
                if (jSONArrayNames != null) {
                    string3 = e.b(jSONObjectC, string3, jSONArrayNames).toString();
                }
                PreferenceManager.getDefaultSharedPreferences(context3).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, string3).apply();
                OTLogger.a("GoogleVendorHelper", 4, "Google consent string, IABTCF_AddtlConsent = " + string3);
            } catch (JSONException e2) {
                b0.a(e2, new StringBuilder("Error on parsing google vendor status.Error message = "), 6, "GoogleVendorHelper");
            }
        }
    }

    public final void e(String str, boolean z) {
        JSONArray jSONArrayH = new l(this.a).h(str);
        OTLogger.a("CustomGroupDetails", 4, "SDK Ids of  : " + str + " is " + jSONArrayH);
        for (int i = 0; i < jSONArrayH.length(); i++) {
            try {
                this.g.i(jSONArrayH.get(i).toString(), z);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error in setting group sdk status "), 6, "OneTrust");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0061  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    public final void f(String str, boolean z, OTVendorUtils oTVendorUtils, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences;
        Context context = this.a;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
            z2 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (a0.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else {
            sharedPreferences = z2 ? hVar : sharedPreferences2;
        }
        if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences2 = aVar;
            } else if (z2) {
                sharedPreferences2 = hVar;
            }
            if (sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f)) {
                    try {
                        this.f = l();
                    } catch (JSONException unused) {
                        OTLogger.a("CustomGroupDetails", 6, "Error on creating valid consent able parent child map.");
                    }
                }
                oTVendorUtils.updateVendorConsentStatusBasedOnCategoryStatus(OTVendorListMode.GENERAL, str, this.f, z, oTPublishersHeadlessSDK);
                return;
            }
        }
        OTLogger.a("GeneralVendors", 5, "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x02df  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:126:0x0300 A[PHI: r2 r14 r24 r27
  0x0300: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v27 java.lang.String) binds: [B:129:0x0314, B:124:0x02fd] A[DONT_GENERATE, DONT_INLINE]
  0x0300: PHI (r14v6 java.lang.String) = (r14v4 java.lang.String), (r14v13 java.lang.String) binds: [B:129:0x0314, B:124:0x02fd] A[DONT_GENERATE, DONT_INLINE]
  0x0300: PHI (r24v5 java.lang.String) = (r24v3 java.lang.String), (r24v8 java.lang.String) binds: [B:129:0x0314, B:124:0x02fd] A[DONT_GENERATE, DONT_INLINE]
  0x0300: PHI (r27v4 java.lang.String) = (r27v2 java.lang.String), (r27v6 java.lang.String) binds: [B:129:0x0314, B:124:0x02fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:144:0x0389  */
    /* JADX WARN: Code duplicated, block: B:146:0x038d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0394  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:152:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:170:0x0411  */
    /* JADX WARN: Code duplicated, block: B:172:0x0417  */
    /* JADX WARN: Code duplicated, block: B:173:0x041e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0430  */
    /* JADX WARN: Code duplicated, block: B:178:0x043e  */
    /* JADX WARN: Code duplicated, block: B:226:0x0546  */
    /* JADX WARN: Code duplicated, block: B:227:0x054c  */
    /* JADX WARN: Code duplicated, block: B:230:0x055d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0575  */
    /* JADX WARN: Code duplicated, block: B:253:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:78:0x020c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0210  */
    /* JADX WARN: Code duplicated, block: B:81:0x0217  */
    /* JADX WARN: Code duplicated, block: B:84:0x0229  */
    /* JADX WARN: Code duplicated, block: B:85:0x0237  */
    public final void g(boolean z, boolean z2) {
        boolean zA;
        String str;
        String str2;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        int i3;
        SharedPreferences sharedPreferences;
        String string;
        long j;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z3;
        SharedPreferences hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        String str4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        boolean z4;
        boolean z5;
        boolean zN;
        JSONObject jSONObject;
        String string2 = this.d.getString("OTT_CONSENT_STATUS", "");
        String string3 = this.d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        com.onetrust.otpublishers.headless.Internal.Models.d dVar2 = new com.onetrust.otpublishers.headless.Internal.Models.d(this.a);
        JSONObject jSONObjectS = com.onetrust.otpublishers.headless.Internal.d.s(string2);
        try {
            zA = dVar2.a(this.e.r());
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while getting old consent "), 6, "CustomGroupDetails");
            zA = false;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.C(this.a) && !z2) {
            f fVar = new f(this.a);
            String string4 = this.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject = new JSONObject(string4);
                try {
                    if (this.b.length() > 0) {
                        c(fVar, jSONObject, this.b);
                    } else {
                        OTLogger.a("CustomGroupDetails", 3, "No IAB groups are updated");
                    }
                    if (this.c.length() > 0) {
                        int i4 = 0;
                        while (i4 < this.c.length()) {
                            String string5 = this.c.names().getString(i4);
                            if (fVar.y(string5)) {
                                jSONObject.getJSONObject("purposeLegitimateInterests").put(f.r(string5), this.c.getInt(string5));
                            }
                            i4++;
                            fVar = fVar;
                        }
                    }
                    OTLogger.a("CustomGroupDetails", 3, "Saved Purpose Legitimate Interests Changes: " + this.c);
                } catch (JSONException e2) {
                    e = e2;
                    jSONObject2 = jSONObject;
                    b0.a(e, new StringBuilder("Error while updating IAB group consent object "), 6, "CustomGroupDetails");
                    jSONObject = jSONObject2;
                }
            } catch (JSONException e3) {
                e = e3;
            }
            d(JSONObjectInstrumentation.toString(jSONObject), null, false);
        }
        if (!z2 && !com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
            this.g.j(string3);
        }
        String str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        boolean z6 = zA;
        String str6 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
        if (this.b.length() > 0) {
            JSONObject jSONObject3 = this.b;
            StringBuilder sb = new StringBuilder("saved consent changes = ");
            JSONObject jSONObject4 = this.b;
            sb.append(jSONObject4 == null ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4));
            sb.append(". resetting keys.");
            OTLogger.a("CustomGroupDetails", 3, sb.toString());
            this.b = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            try {
                zN = n(string2, jSONObject3, jSONObject5);
                try {
                    b();
                } catch (JSONException e4) {
                    e = e4;
                    z5 = zN;
                    d0.a(e, new StringBuilder("Error while updating consents, e: "), 6, "CustomGroupDetails");
                    zN = z5;
                }
            } catch (JSONException e5) {
                e = e5;
                z5 = false;
            }
            new p0(this.a).a(jSONObject3, z);
            try {
                if (z6) {
                    new l0(this.a).e(jSONObject3);
                } else {
                    if (zN) {
                        new l0(this.a).e(jSONObject5);
                    }
                    str = "0";
                    str6 = str6;
                    str2 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                    str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                }
            } catch (Exception e6) {
                c0.a(e6, new StringBuilder("Error while getting domaindata, err : "), 6, "CustomGroupDetails");
            }
            str = "0";
            str6 = str6;
            str2 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
            str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        } else {
            String str7 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
            if (jSONObjectS != null) {
                b();
                new p0(this.a).a(jSONObjectS, z);
                try {
                    if (z6) {
                        str = "0";
                        str6 = str6;
                        str2 = str7;
                        str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                    } else {
                        Context context = this.a;
                        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        boolean z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z7) {
                            if (a0.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string6);
                                i = 0;
                                hVar = null;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar = null;
                                } else {
                                    i2 = i;
                                    str7 = str7;
                                    aVar = null;
                                    hVar = null;
                                }
                            }
                            i2 = 1;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                                i2 = 1;
                            } else {
                                i2 = i;
                                str7 = str7;
                                aVar = null;
                                hVar = null;
                            }
                        }
                        SharedPreferences sharedPreferences3 = context.getSharedPreferences(str7, i);
                        boolean z8 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z8) {
                            if (a0.a(Boolean.FALSE, (z8 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                str2 = str7;
                                str6 = str6;
                                str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                StringBuilder sbA = u.a("activeprofileId = ", string7, 3, "OTCMP", str6);
                                com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                String strP2 = dVar3.p(string7);
                                if (strP2 == null) {
                                    strP2 = dVar3.o();
                                }
                                y.a(sbA, strP2, context, 0, sharedPreferences3);
                            } else {
                                i3 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a && i2 != 0) {
                                sharedPreferences = aVar;
                            } else if (i2 != 0) {
                                sharedPreferences = hVar;
                            } else {
                                sharedPreferences = sharedPreferences2;
                            }
                            str = "0";
                            string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", str);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                j = 0;
                            } else {
                                j = Long.parseLong(string);
                            }
                            if (0 == j) {
                            }
                            OTLogger.a("CustomGroupDetails", 5, "save consent status called without modifying anything");
                        } else {
                            hVar = hVar;
                            i3 = i;
                        }
                        str2 = str7;
                        if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            String strP3 = dVar4.p(string8);
                            if (strP3 == null) {
                                strP3 = dVar4.o();
                            }
                            y.a(sb2, strP3, context, 0, sharedPreferences3);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (i2 != 0) {
                                sharedPreferences = hVar;
                            } else {
                                sharedPreferences = sharedPreferences2;
                            }
                        } else if (i2 != 0) {
                            sharedPreferences = hVar;
                        } else {
                            sharedPreferences = sharedPreferences2;
                        }
                        str = "0";
                        string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", str);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string);
                        }
                        if (0 == j) {
                        }
                        OTLogger.a("CustomGroupDetails", 5, "save consent status called without modifying anything");
                    }
                    new l0(this.a).d(new JSONObject(string3));
                } catch (JSONException unused) {
                    OTLogger.a("CustomGroupDetails", 6, "Error while broadcasting SDK without any modification");
                }
                new l0(this.a).e(jSONObjectS);
                OTLogger.a("CustomGroupDetails", 5, "save consent status called without modifying anything");
            } else {
                str = "0";
                str6 = str6;
                str2 = str7;
                str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                OTLogger.a("CustomGroupDetails", 6, "Empty consent object ");
            }
        }
        Context context2 = this.a;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            SharedPreferences sharedPreferences4 = context2.getSharedPreferences(str2, 0);
            boolean z9 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (!z9) {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    z4 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            } else if (a0.a(Boolean.FALSE, (z9 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string9);
                z4 = true;
                hVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    z4 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z4) {
                str = str;
                str3 = str5;
                hVar2 = aVar2;
            } else {
                str = str;
                if (!z4) {
                    hVar2 = sharedPreferences4;
                }
                str3 = str5;
            }
        } else {
            str3 = str5;
            SharedPreferences sharedPreferences5 = context2.getSharedPreferences(str3, 0);
            boolean z10 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (!z10) {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            } else if (a0.a(Boolean.FALSE, (z10 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string10 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string10);
                z3 = true;
                hVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                hVar2 = aVar2;
            } else if (!z3) {
                hVar2 = sharedPreferences5;
            }
        }
        hVar2.edit().putInt("OTT_USER_CONSENT_STATUS", 1).apply();
        if (!this.e.a.b().getBoolean("isServiceSpecific", true)) {
            this.d.edit().putBoolean("isServiceSpecific", true).apply();
        }
        String string11 = this.d.getString("OT_UI_VALID_GROUP_IDS", "{}");
        try {
            JSONObject jSONObject6 = new JSONObject(this.d.getString("OT_ALL_CONSENTED_GROUPS", "{}"));
            JSONObject jSONObject7 = new JSONObject(string11);
            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject6)) {
                jSONObject6 = jSONObject7;
            } else if (jSONObject6.length() > 0 && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject7)) {
                JSONArray jSONArrayNames = jSONObject7.names();
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                    for (int i5 = 0; i5 < jSONArrayNames.length(); i5++) {
                        String string12 = jSONArrayNames.getString(i5);
                        if (!jSONObject6.has(string12)) {
                            jSONObject6.put(string12, -1);
                        }
                    }
                }
            }
            this.d.edit().putString("OT_ALL_CONSENTED_GROUPS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
        } catch (JSONException e7) {
            g0.a("updateHasGroupConfigChangedFlag:", e7, 6, "CustomGroupDetails");
        }
        q();
        this.e.w(String.valueOf(System.currentTimeMillis()));
        String strX = this.e.x();
        Context context3 = this.a;
        int i6 = 0;
        SharedPreferences sharedPreferences6 = context3.getSharedPreferences(str3, 0);
        boolean z11 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (!z11) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i6);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i6);
            }
            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string13 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                strP = dVar.p(string13);
                if (strP == null) {
                    strP = dVar.o();
                }
                y.a(sb3, strP, context3, 0, sharedPreferences6);
            }
        } else if (a0.a(Boolean.FALSE, (z11 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string14 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sbA2 = u.a("activeprofileId = ", string14, 3, "OTCMP", str6);
            com.onetrust.otpublishers.headless.Internal.profile.d dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
            String strP4 = dVar5.p(string14);
            if (strP4 == null) {
                strP4 = dVar5.o();
            }
            y.a(sbA2, strP4, context3, 0, sharedPreferences6);
        } else {
            i6 = 0;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i6);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i6);
            }
            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string15 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                strP = dVar.p(string15);
                if (strP == null) {
                    strP = dVar.o();
                }
                y.a(sb4, strP, context3, 0, sharedPreferences6);
            }
        }
        if (strX == null || com.onetrust.otpublishers.headless.Internal.d.v(strX)) {
            str4 = str;
        } else {
            try {
                JSONObject jSONObject8 = new JSONObject(strX);
                if (jSONObject8.has("LastReconsentDate")) {
                    String string16 = jSONObject8.isNull("LastReconsentDate") ? "" : jSONObject8.get("LastReconsentDate").toString();
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string16) && jSONObject8.isNull("LastReconsentDate")) {
                        str4 = str;
                    } else {
                        str4 = string16;
                    }
                } else {
                    str4 = str;
                }
            } catch (JSONException e8) {
                b0.a(e8, new StringBuilder("Error on get re-consent date, msg = "), 4, "ShowBanner");
            }
        }
        h0.a(dVar2.b, "OTT_LAST_RE_CONSENT_DATE", str4);
        try {
            a aVar3 = new a(this.a);
            OTGeolocationModel oTGeolocationModelA = aVar3.a(2);
            if (oTGeolocationModelA == null) {
                OTLogger.a("CustomGroupDetails", 3, "Consented location update failed, data downloaded location is empty.");
            } else {
                aVar3.c(oTGeolocationModelA.country, 3, oTGeolocationModelA.state);
                OTLogger.a("GLDataHandler", 4, "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
            }
        } catch (Exception e9) {
            c0.a(e9, new StringBuilder("Error on saving consented location. Error msg = "), 6, "CustomGroupDetails");
        }
        if (com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
            return;
        }
        s();
    }

    public final void h(boolean z, boolean z2, JSONObject jSONObject, boolean z3) throws JSONException {
        if (jSONObject.length() > 0) {
            JSONArray jSONArrayNames = jSONObject.getJSONObject("purposes").names();
            JSONArray jSONArrayNames2 = jSONObject.getJSONObject("special_feature_opt_ins").names();
            JSONArray jSONArrayNames3 = jSONObject.getJSONObject("stacks").names();
            JSONArray jSONArrayNames4 = jSONObject.getJSONObject("purposeLegitimateInterests").names();
            String strB = new f(this.a).b();
            JSONObject jSONObject2 = com.onetrust.otpublishers.headless.Internal.d.v(strB) ? new JSONObject() : new JSONObject(strB);
            if (!z2 && com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                if (jSONArrayNames != null && jSONArrayNames.length() > 0) {
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        jSONObject.getJSONObject("purposes").put(jSONArrayNames.getString(i), z ? 1 : 0);
                    }
                }
                if (jSONArrayNames2 != null && jSONArrayNames2.length() > 0) {
                    for (int i2 = 0; i2 < jSONArrayNames2.length(); i2++) {
                        jSONObject.getJSONObject("special_feature_opt_ins").put(jSONArrayNames2.getString(i2), z ? 1 : 0);
                    }
                }
                if (jSONArrayNames3 != null && jSONArrayNames3.length() > 0) {
                    for (int i3 = 0; i3 < jSONArrayNames3.length(); i3++) {
                        jSONObject.getJSONObject("stacks").put(jSONArrayNames3.getString(i3), z ? 1 : 0);
                    }
                }
                OTLogger.a("RejectAllFlow", 3, "Is interaction type reject all = " + (!z) + " , reject all type isRejectObjectToLI = " + z3);
                for (int i4 = 0; i4 < jSONObject2.length(); i4++) {
                    JSONArray jSONArrayNames5 = jSONObject2.names();
                    if (jSONArrayNames5 != null) {
                        if (jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).getInt(OTVendorUtils.CONSENT_TYPE) >= 0) {
                            jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).put(OTVendorUtils.CONSENT_TYPE, z ? 1 : 0);
                        }
                        if (jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) >= 0 && (z || z3)) {
                            jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, z ? 1 : 0);
                        }
                    }
                }
                if ((z || z3) && jSONArrayNames4 != null && jSONArrayNames4.length() > 0) {
                    for (int i5 = 0; i5 < jSONArrayNames4.length(); i5++) {
                        if (!"1".equals(jSONArrayNames4.getString(i5))) {
                            jSONObject.getJSONObject("purposeLegitimateInterests").put(jSONArrayNames4.getString(i5), z ? 1 : 0);
                        }
                    }
                }
            }
            d(JSONObjectInstrumentation.toString(jSONObject), jSONObject2, true);
        }
        if (com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
            return;
        }
        s();
    }

    public final boolean j(boolean z, boolean z2, JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("purposes")) {
            jSONObject2 = jSONObject.getJSONObject("purposes");
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has("special_feature_opt_ins")) {
            jSONObject3 = jSONObject.getJSONObject("special_feature_opt_ins");
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            OTLogger.a("CustomGroupDetails", 6, "No categories found to update");
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= jSONArray.length()) {
                return true;
            }
            String string = jSONArray.getString(i);
            if (i(string, jSONObject2, jSONObject3)) {
                if (z2) {
                    r(string, this.e.b(string) == 1);
                } else {
                    r(string, z);
                }
            }
            i++;
        }
    }

    public final int k(String str) {
        try {
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                return this.b.has(str) ? this.b.getInt(str) : this.e.b(str);
            }
            com.onetrust.otpublishers.headless.cmp.consent.a aVar = this.h;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str, "groupId");
            if (aVar.b.has(str)) {
                return aVar.b.optBoolean(str) ? 1 : 0;
            }
            if (aVar.d.has(str)) {
                return aVar.d.getInt(str);
            }
            return -1;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    public final String l() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z = false;
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            String string = this.e.a.b().getString("OTT_PARENT_CHILD_GROUPS", "");
            String string2 = this.d.getString("OTT_CONSENT_STATUS", "");
            String string3 = this.e.a.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                JSONObject jSONObject3 = new JSONObject(string3);
                if (jSONObject3.has("purposes")) {
                    jSONObject = jSONObject3.getJSONObject("purposes");
                }
                if (jSONObject3.has("special_feature_opt_ins")) {
                    jSONObject2 = jSONObject3.getJSONObject("special_feature_opt_ins");
                }
            }
            JSONObject jSONObject4 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject4 = new JSONObject(string);
            }
            JSONObject jSONObject5 = new JSONObject();
            Iterator<String> itKeys = jSONObject4.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject4.getJSONArray(next);
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string4 = jSONArray.getString(i);
                    this.e.getClass();
                    if (com.onetrust.otpublishers.headless.Internal.Preferences.g.h(string4, string2) && i(string4, jSONObject, jSONObject2)) {
                        jSONArray2.put(string4);
                    }
                }
                jSONObject5.put(next, jSONArray2);
            }
            return JSONObjectInstrumentation.toString(jSONObject5);
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    hVar = hVar2;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                hVar = hVar3;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string6 = sharedPreferences.getString("OT_CMP_PARENT_SUBGROUP_MAP_WITH_TOGGLES", "{}");
        return (string6 == null || string6.length() == 0) ? "[]" : string6;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:52:0x0158 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0161 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0165 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x016b A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0171 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0175 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:63:0x017b A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00d9, B:28:0x00dd, B:30:0x00e9, B:32:0x00fd, B:29:0x00e3, B:21:0x0099), top: B:71:0x003c }] */
    public final void m(boolean z, boolean z2) {
        int i;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        Iterator<String> itKeys;
        boolean z3;
        String next;
        String string = this.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        this.d.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string2 = this.d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!this.d.contains("OT_GROUP_ID_OBJECT")) {
            j.c(this.e.z(), this.d);
        }
        String string3 = this.d.getString("OT_GROUP_ID_OBJECT", "");
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                jSONObject2 = new JSONObject(string3);
            }
            JSONObject jSONObject3 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject3 = new JSONObject(string);
            }
            boolean zJ = j(z, z2, jSONObject2.names(), jSONObject3);
            if (this.e.C() && !z2) {
                e.e(this.d, this.e, z);
            }
            s0.d(z, z2, this.e);
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z4) {
                i = 1;
                if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                    i2 = 1;
                    hVar = null;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a && i2 != 0) {
                    sharedPreferences = aVar;
                } else if (i2 != 0) {
                    sharedPreferences = hVar;
                }
                h(z, z2, jSONObject3, !"LIActiveIfLegalBasis".equalsIgnoreCase(sharedPreferences.getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI")));
                if (zJ && !com.onetrust.otpublishers.headless.Internal.d.v(string2) && string2 != null) {
                    jSONObject = new JSONObject(string2);
                    itKeys = jSONObject.keys();
                    z3 = false;
                    while (itKeys.hasNext()) {
                        next = itKeys.next();
                        if (jSONObject.getInt(next) == i) {
                            z3 = true;
                        } else if (jSONObject.getInt(next) == 0) {
                            z3 = false;
                        }
                        if (z2) {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                this.h.h(next, z3);
                            } else {
                                this.g.i(next, z3);
                            }
                        } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            this.h.h(next, z);
                        } else {
                            this.g.i(next, z);
                        }
                        i = 1;
                    }
                    this.g.j(string2);
                }
                g(z2, true);
            }
            i = 1;
            if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                i2 = i;
            } else {
                i2 = 0;
                hVar = null;
            }
            aVar = null;
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (i2 != 0) {
                    sharedPreferences = hVar;
                }
            } else if (i2 != 0) {
                sharedPreferences = hVar;
            }
            h(z, z2, jSONObject3, !"LIActiveIfLegalBasis".equalsIgnoreCase(sharedPreferences.getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI")));
            if (zJ) {
                jSONObject = new JSONObject(string2);
                itKeys = jSONObject.keys();
                z3 = false;
                while (itKeys.hasNext()) {
                    next = itKeys.next();
                    if (jSONObject.getInt(next) == i) {
                        z3 = true;
                    } else if (jSONObject.getInt(next) == 0) {
                        z3 = false;
                    }
                    if (z2) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            this.h.h(next, z3);
                        } else {
                            this.g.i(next, z3);
                        }
                    } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        this.h.h(next, z);
                    } else {
                        this.g.i(next, z);
                    }
                    i = 1;
                }
                this.g.j(string2);
            }
            g(z2, true);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while fetching all categories"), 6, "CustomGroupDetails");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0023 A[SYNTHETIC] */
    public final boolean n(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        m0 m0Var = new m0(this.a);
        String strD = m0Var.d();
        JSONObject jSONObject3 = com.onetrust.otpublishers.headless.Internal.d.v(str) ? new JSONObject() : new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        boolean z = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int i = jSONObject.getInt(next);
            if (jSONObject3.has(next)) {
                int i2 = jSONObject3.getInt(next);
                if (this.d.getBoolean("FIRST_TIME_CONSENT_LOG", true) || i2 != i) {
                    jSONObject3.put(next, i);
                    jSONObject2.put(next, i);
                }
                if (!next.equals(strD)) {
                    m0Var.c(i == 1, false);
                }
            } else {
                jSONObject3.put(next, i);
                jSONObject2.put(next, i);
            }
            z = true;
            if (!next.equals(strD)) {
                m0Var.c(i == 1, false);
            }
        }
        OTLogger.a("CustomGroupDetails", 4, "consent values saved as  " + jSONObject3);
        this.d.edit().putBoolean("FIRST_TIME_CONSENT_LOG", false).apply();
        z.a(jSONObject3, this.d.edit(), "OTT_CONSENT_STATUS");
        return z;
    }

    public final boolean o(String str, boolean z) {
        try {
            if (this.e.l(str)) {
                OTLogger.a("CustomGroupDetails", 4, "Consent not updated for Always Active group : " + str);
                return false;
            }
            this.b.put(str, z ? 1 : 0);
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                this.h.d(str, z);
            }
            OTLogger.a("CustomGroupDetails", 3, "Consent updated for group : " + str + " with value : " + z);
            return true;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error in updating consent status. err = "), 6, "CustomGroupDetails");
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b0 A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d5 A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x0130 A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0134 A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013b A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0156 A[Catch: JSONException -> 0x0077, TryCatch #1 {JSONException -> 0x0077, blocks: (B:24:0x0071, B:28:0x007f, B:30:0x0093, B:40:0x00e8, B:43:0x00f7, B:45:0x0102, B:47:0x0116, B:55:0x015f, B:61:0x016b, B:68:0x019d, B:67:0x0197, B:66:0x017f, B:44:0x00fd, B:48:0x0130, B:50:0x0134, B:52:0x0142, B:54:0x0156, B:51:0x013b, B:27:0x007a, B:32:0x00b0, B:34:0x00b4, B:36:0x00c1, B:38:0x00d5, B:35:0x00bb, B:63:0x0177), top: B:73:0x006d, inners: #2 }] */
    public final int p(String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        try {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                com.onetrust.otpublishers.headless.cmp.consent.a aVar2 = this.h;
                aVar2.getClass();
                Intrinsics.checkNotNullParameter(str, "groupId");
                if (aVar2.c.has(str)) {
                    return aVar2.c.optBoolean(str) ? 1 : 0;
                }
                if (aVar2.e.has(str)) {
                    return aVar2.e.getInt(str);
                }
                return -1;
            }
            if (this.c.has(str)) {
                return this.c.getInt(str);
            }
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, "OTT_DEFAULT_USER");
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            try {
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z = true;
                        } else {
                            aVar = null;
                            z = false;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        z = false;
                        hVar = null;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string3 = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                    jSONObject = new JSONObject();
                } else {
                    try {
                        jSONObject = new JSONObject(string3);
                    } catch (JSONException e) {
                        OTLogger.a("OneTrust", 6, "error while returning culture domain data, err: " + e.getMessage());
                        jSONObject = new JSONObject();
                    }
                }
                return new f(this.a).a(f.r(str), "purposeLegitimateInterests", "active", eVar3, false, jSONObject);
            } catch (JSONException e2) {
                e = e2;
                b0.a(e, new StringBuilder("Error while getting updated value of Purpose Legit Interest "), 6, "CustomGroupDetails");
                return -1;
            }
        } catch (JSONException e3) {
            e = e3;
        }
    }

    public final void q() {
        if (this.d.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
            this.d.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
        }
    }

    public final boolean r(String str, boolean z) {
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            this.h.d(str, z);
            return true;
        }
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        if (com.onetrust.otpublishers.headless.Internal.Preferences.g.h(str, eVar.b().getString("OTT_CONSENT_STATUS", ""))) {
            boolean zO = o(str, z);
            if (zO) {
                e(str, z);
            }
            return zO;
        }
        OTLogger.a("CustomGroupDetails", 4, "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    public final void s() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(0, sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_GDPRAPPLIES : OTIABTCFKeys.IABTCF_GDPRAPPLIES);
        OTLogger.a("CustomGroupDetails", 4, "Setting gdprApplies value to 0.");
    }
}
