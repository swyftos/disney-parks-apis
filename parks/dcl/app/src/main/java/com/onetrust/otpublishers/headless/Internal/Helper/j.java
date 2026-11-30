package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class j {
    public Context a;
    public JSONObject b = new JSONObject();
    public JSONObject c = new JSONObject();
    public SharedPreferences d;
    public com.onetrust.otpublishers.headless.Internal.Preferences.e e;
    public String f;
    public w g;

    public j(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        this.a = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.d = z ? fVar : sharedPreferences;
        this.e = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
        this.g = new w(context);
    }

    public final boolean a(boolean z, boolean z2, boolean z3, JSONArray jSONArray, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("purposes")) {
            jSONObject2 = jSONObject.getJSONObject("purposes");
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has("special_feature_opt_ins")) {
            jSONObject3 = jSONObject.getJSONObject("special_feature_opt_ins");
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            OTLogger.a(6, "CustomGroupDetails", "No categories found to update");
            return z3;
        }
        int i = 0;
        while (true) {
            boolean z4 = true;
            if (i >= jSONArray.length()) {
                return true;
            }
            String string = jSONArray.getString(i);
            if (a(jSONObject2, jSONObject3, string)) {
                if (!z2) {
                    z4 = z;
                } else if (this.e.a(string) != 1) {
                    z4 = false;
                }
                b(string, z4);
            }
            i++;
        }
    }

    public int b(String str) {
        try {
            return this.b.has(str) ? this.b.getInt(str) : this.e.a(str);
        } catch (JSONException e) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e.getMessage());
            return -1;
        }
    }

    public void b() {
        if (this.d.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
            this.d.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
        }
    }

    public int c(String str) {
        try {
            if (this.c.has(str)) {
                return this.c.getInt(str);
            }
            return new q(this.a).a(q.b(str), "purposeLegitimateInterests", "active", new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER"), false);
        } catch (JSONException e) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Legit Interest " + e.getMessage());
            return -1;
        }
    }

    public void b(boolean z, boolean z2) {
        String string = this.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        this.d.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string2 = this.d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!this.d.contains("OT_GROUP_ID_OBJECT")) {
            u.a(this.e.m(), this.d);
        }
        String string3 = this.d.getString("OT_GROUP_ID_OBJECT", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                jSONObject = new JSONObject(string3);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                jSONObject2 = new JSONObject(string);
            }
            JSONObject jSONObject3 = jSONObject2;
            boolean zA = a(z, z2, false, jSONObject.names(), jSONObject3);
            boolean z3 = !"LIActiveIfLegalBasis".equalsIgnoreCase(new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").a().getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI"));
            a(z, z2, z3);
            k.a(z, z2, this.e);
            a(z, z2, jSONObject3, z3);
            a(z, z2, zA, string2);
            a(z2, true);
        } catch (JSONException e) {
            OTLogger.a(6, "CustomGroupDetails", "error while fetching all categories" + e.getMessage());
        }
    }

    public String a(String str) {
        JSONObject jSONObject = new JSONObject(this.e.a.a().getString("DOMAIN_PARENT_ID_MAP", ""));
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public final String a() {
        String string = this.e.a.a().getString("OTT_PARENT_CHILD_GROUPS", "");
        String string2 = this.d.getString("OTT_CONSENT_STATUS", "");
        String string3 = this.e.a.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
            JSONObject jSONObject3 = new JSONObject(string3);
            if (jSONObject3.has("purposes")) {
                jSONObject = jSONObject3.getJSONObject("purposes");
            }
            if (jSONObject3.has("special_feature_opt_ins")) {
                jSONObject2 = jSONObject3.getJSONObject("special_feature_opt_ins");
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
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
                if (this.e.a(string4, string2) && a(jSONObject, jSONObject2, string4)) {
                    jSONArray2.put(string4);
                }
            }
            jSONObject5.put(next, jSONArray2);
        }
        return JSONObjectInstrumentation.toString(jSONObject5);
    }

    public boolean b(String str, boolean z) {
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        String str2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        JSONObject jSONObject = null;
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z2 = true;
        } else {
            z2 = false;
            fVar = null;
        }
        if (z2) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "");
        if (string != null && !com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                JSONObject jSONObject2 = new JSONObject(string.toLowerCase(locale));
                try {
                    if (jSONObject2.has(lowerCase)) {
                        return a(str, z);
                    }
                } catch (JSONException unused) {
                    jSONObject = jSONObject2;
                    str2 = "error in json parsing for customGroup Value = " + jSONObject;
                    OTLogger.a(4, "OTSPUtils", str2);
                }
            } catch (JSONException unused2) {
            }
            OTLogger.a(4, "CustomGroupDetails", "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
            return false;
        }
        str2 = "customGroup Value not set.";
        OTLogger.a(4, "OTSPUtils", str2);
        OTLogger.a(4, "CustomGroupDetails", "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
        return false;
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        if (!this.e.s() || z2) {
            return;
        }
        if (z || z3) {
            SharedPreferences sharedPreferences = this.d;
            JSONObject jSONObjectA = this.e.a();
            if (jSONObjectA != null) {
                try {
                    p.a(new JSONObject(), jSONObjectA, z ? "1" : "0");
                    sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", JSONObjectInstrumentation.toString(jSONObjectA)).apply();
                } catch (JSONException e) {
                    OTLogger.a(6, "GoogleVendorHelper", "Error in updating google vendor status. Error message : " + e.getMessage());
                }
            }
        }
    }

    public boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if ((str.startsWith("IAB") || str.startsWith("ISF")) && !jSONObject.has(q.b(str))) {
            return str.startsWith("ISF") && jSONObject2.has(q.b(str));
        }
        return true;
    }

    public final void a(boolean z, boolean z2, JSONObject jSONObject, boolean z3) {
        String str;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar3;
        String str2;
        if (jSONObject.length() > 0) {
            JSONArray jSONArrayNames = jSONObject.getJSONObject("purposes").names();
            JSONArray jSONArrayNames2 = jSONObject.getJSONObject("special_feature_opt_ins").names();
            JSONArray jSONArrayNames3 = jSONObject.getJSONObject("stacks").names();
            String str3 = "purposeLegitimateInterests";
            JSONArray jSONArrayNames4 = jSONObject.getJSONObject("purposeLegitimateInterests").names();
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            Boolean bool = Boolean.FALSE;
            if (u.a(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z5 = true;
            } else {
                z5 = false;
                fVar2 = null;
            }
            if (z5) {
                sharedPreferences = fVar2;
            }
            String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
            OTLogger.a(3, "IABHelper", com.onetrust.otpublishers.headless.Internal.b.c(string) ? "Vendor List is empty" : "Saved IAB Active Vendor List : " + string);
            JSONObject jSONObject2 = com.onetrust.otpublishers.headless.Internal.b.c(string) ? new JSONObject() : new JSONObject(string);
            if (z2) {
                str = "OTT_DEFAULT_USER";
            } else {
                Context context2 = this.a;
                SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                str = "OTT_DEFAULT_USER";
                if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z6 = true;
                } else {
                    z6 = false;
                    fVar3 = null;
                }
                if (z6) {
                    sharedPreferences3 = fVar3;
                }
                if (sharedPreferences3.getBoolean("IS_IAB2_TEMPLATE", false)) {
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
                    OTLogger.a(3, "RejectAllFlow", "Is interaction type reject all = " + (!z) + " , reject all type isRejectObjectToLI = " + z3);
                    if (z || z3) {
                        if (jSONArrayNames4 != null && jSONArrayNames4.length() > 0) {
                            int i4 = 0;
                            while (i4 < jSONArrayNames4.length()) {
                                JSONArray jSONArray = jSONArrayNames4;
                                if ("1".equals(jSONArray.getString(i4))) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                    jSONObject.getJSONObject(str2).put(jSONArray.getString(i4), z ? 1 : 0);
                                }
                                i4++;
                                jSONArrayNames4 = jSONArray;
                                str3 = str2;
                            }
                        }
                        for (int i5 = 0; i5 < jSONObject2.length(); i5++) {
                            JSONArray jSONArrayNames5 = jSONObject2.names();
                            if (jSONArrayNames5 != null) {
                                if (jSONObject2.getJSONObject(jSONArrayNames5.get(i5).toString()).getInt(OTVendorUtils.CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(jSONArrayNames5.get(i5).toString()).put(OTVendorUtils.CONSENT_TYPE, z ? 1 : 0);
                                }
                                if (jSONObject2.getJSONObject(jSONArrayNames5.get(i5).toString()).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(jSONArrayNames5.get(i5).toString()).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, z ? 1 : 0);
                                }
                            }
                        }
                    }
                }
            }
            z4 = true;
            a(JSONObjectInstrumentation.toString(jSONObject), jSONObject2, true);
        } else {
            str = "OTT_DEFAULT_USER";
            z4 = true;
        }
        Context context3 = this.a;
        StringBuilder sb = new StringBuilder();
        sb.append("com.onetrust.otpublishers.headless.preference");
        String str4 = str;
        sb.append(str4);
        SharedPreferences sharedPreferences4 = context3.getSharedPreferences(sb.toString(), 0);
        if (u.a(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str4, 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            z4 = false;
            fVar = null;
        }
        if (z4) {
            sharedPreferences4 = fVar;
        }
        if (sharedPreferences4.getBoolean("IS_IAB2_TEMPLATE", false)) {
            return;
        }
        a(false);
    }

    public final boolean a(com.onetrust.otpublishers.headless.Internal.Models.d dVar) {
        try {
            return dVar.a(this.e.e());
        } catch (JSONException e) {
            OTLogger.a(6, "CustomGroupDetails", "error while getting old consent " + e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x031f  */
    /* JADX WARN: Code duplicated, block: B:108:0x035e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0369  */
    /* JADX WARN: Code duplicated, block: B:111:0x036d  */
    /* JADX WARN: Code duplicated, block: B:114:0x038c  */
    /* JADX WARN: Code duplicated, block: B:118:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:119:0x03be A[Catch: JSONException -> 0x03ea, TryCatch #7 {JSONException -> 0x03ea, blocks: (B:116:0x03ac, B:134:0x03ef, B:119:0x03be, B:121:0x03c4, B:123:0x03ca, B:126:0x03d5, B:128:0x03db, B:130:0x03e5, B:133:0x03ec), top: B:194:0x03ac }] */
    /* JADX WARN: Code duplicated, block: B:121:0x03c4 A[Catch: JSONException -> 0x03ea, TryCatch #7 {JSONException -> 0x03ea, blocks: (B:116:0x03ac, B:134:0x03ef, B:119:0x03be, B:121:0x03c4, B:123:0x03ca, B:126:0x03d5, B:128:0x03db, B:130:0x03e5, B:133:0x03ec), top: B:194:0x03ac }] */
    /* JADX WARN: Code duplicated, block: B:125:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:128:0x03db A[Catch: JSONException -> 0x03ea, TryCatch #7 {JSONException -> 0x03ea, blocks: (B:116:0x03ac, B:134:0x03ef, B:119:0x03be, B:121:0x03c4, B:123:0x03ca, B:126:0x03d5, B:128:0x03db, B:130:0x03e5, B:133:0x03ec), top: B:194:0x03ac }] */
    /* JADX WARN: Code duplicated, block: B:130:0x03e5 A[Catch: JSONException -> 0x03ea, TryCatch #7 {JSONException -> 0x03ea, blocks: (B:116:0x03ac, B:134:0x03ef, B:119:0x03be, B:121:0x03c4, B:123:0x03ca, B:126:0x03d5, B:128:0x03db, B:130:0x03e5, B:133:0x03ec), top: B:194:0x03ac }] */
    /* JADX WARN: Code duplicated, block: B:139:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:146:0x04eb A[Catch: JSONException -> 0x04fa, TryCatch #6 {JSONException -> 0x04fa, blocks: (B:144:0x04de, B:146:0x04eb, B:148:0x04f1, B:152:0x04fd, B:154:0x0503), top: B:192:0x04de }] */
    /* JADX WARN: Code duplicated, block: B:148:0x04f1 A[Catch: JSONException -> 0x04fa, TryCatch #6 {JSONException -> 0x04fa, blocks: (B:144:0x04de, B:146:0x04eb, B:148:0x04f1, B:152:0x04fd, B:154:0x0503), top: B:192:0x04de }] */
    /* JADX WARN: Code duplicated, block: B:151:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:154:0x0503 A[Catch: JSONException -> 0x04fa, TRY_LEAVE, TryCatch #6 {JSONException -> 0x04fa, blocks: (B:144:0x04de, B:146:0x04eb, B:148:0x04f1, B:152:0x04fd, B:154:0x0503), top: B:192:0x04de }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0509  */
    /* JADX WARN: Code duplicated, block: B:162:0x053a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0543 A[Catch: Exception -> 0x0541, TRY_LEAVE, TryCatch #10 {Exception -> 0x0541, blocks: (B:160:0x052c, B:163:0x053d, B:166:0x0543, B:168:0x054d), top: B:201:0x052c }] */
    /* JADX WARN: Code duplicated, block: B:173:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:174:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:176:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:179:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:190:0x029c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0166  */
    /* JADX WARN: Code duplicated, block: B:52:0x017b  */
    /* JADX WARN: Code duplicated, block: B:54:0x018b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0190  */
    /* JADX WARN: Code duplicated, block: B:63:0x01dc A[Catch: Exception -> 0x01e4, TRY_ENTER, TryCatch #8 {Exception -> 0x01e4, blocks: (B:63:0x01dc, B:68:0x01f0, B:67:0x01e8), top: B:196:0x01da }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01e8 A[Catch: Exception -> 0x01e4, TryCatch #8 {Exception -> 0x01e4, blocks: (B:63:0x01dc, B:68:0x01f0, B:67:0x01e8), top: B:196:0x01da }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0210 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0212  */
    /* JADX WARN: Code duplicated, block: B:74:0x021e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0257  */
    /* JADX WARN: Code duplicated, block: B:77:0x0262  */
    /* JADX WARN: Code duplicated, block: B:79:0x0266  */
    /* JADX WARN: Code duplicated, block: B:82:0x0275  */
    /* JADX WARN: Code duplicated, block: B:83:0x0278  */
    /* JADX WARN: Code duplicated, block: B:87:0x0281  */
    /* JADX WARN: Code duplicated, block: B:88:0x0284  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a6 A[Catch: JSONException -> 0x02ea, TryCatch #5 {JSONException -> 0x02ea, blocks: (B:92:0x029c, B:93:0x02a0, B:95:0x02a6, B:98:0x02b4), top: B:190:0x029c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02b3  */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x04ac, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x021e, please report this as an issue */
    public void a(boolean z, boolean z2) {
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        String str;
        String str2;
        Context context;
        JSONObject jSONObject;
        Iterator<String> itKeys;
        int i;
        Context context2;
        SharedPreferences sharedPreferences;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        String string;
        long j;
        Context context3;
        SharedPreferences sharedPreferences2;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar3;
        String strH;
        Context context4;
        SharedPreferences sharedPreferences3;
        Context context5;
        SharedPreferences sharedPreferences4;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar4;
        m mVar;
        OTGeolocationModel oTGeolocationModelA;
        JSONObject jSONObject2;
        String str3;
        String string2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONArray jSONArrayNames;
        int i2;
        String string3;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        String string4;
        JSONObject jSONObject7;
        boolean zA;
        e eVar;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        String string5 = this.d.getString("OTT_CONSENT_STATUS", "");
        String string6 = this.d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        com.onetrust.otpublishers.headless.Internal.Models.d dVar = new com.onetrust.otpublishers.headless.Internal.Models.d(this.a);
        JSONObject jSONObjectB = com.onetrust.otpublishers.headless.Internal.b.b(string5);
        boolean zA2 = a(dVar);
        Context context6 = this.a;
        SharedPreferences sharedPreferences5 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context6, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            z3 = true;
        } else {
            z3 = false;
            fVar = null;
        }
        if (z3) {
            sharedPreferences5 = fVar;
        }
        if (!sharedPreferences5.getBoolean("IS_IAB2_TEMPLATE", false) || z2) {
            str = "LastReconsentDate";
        } else {
            q qVar = new q(this.a);
            String string7 = this.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject10 = new JSONObject();
            try {
                JSONObject jSONObject11 = new JSONObject(string7);
                try {
                    if (this.b.length() > 0) {
                        a(qVar, jSONObject11, this.b);
                        str = "LastReconsentDate";
                    } else {
                        str = "LastReconsentDate";
                        try {
                            OTLogger.a(3, "CustomGroupDetails", "No IAB groups are updated");
                        } catch (JSONException e) {
                            e = e;
                            jSONObject9 = jSONObject11;
                            jSONObject8 = jSONObject9;
                            OTLogger.a(6, "CustomGroupDetails", "Error while updating IAB group consent object " + e.getMessage());
                            a(JSONObjectInstrumentation.toString(jSONObject8), (JSONObject) null, false);
                            if (!z2) {
                                this.g.c(string6);
                            }
                            str2 = "0";
                            if (this.b.length() > 0) {
                                jSONObject5 = this.b;
                                StringBuilder sb = new StringBuilder();
                                sb.append("saved consent changes = ");
                                jSONObject6 = this.b;
                                if (jSONObject6 == null) {
                                    string4 = jSONObject6.toString();
                                } else {
                                    string4 = JSONObjectInstrumentation.toString(jSONObject6);
                                }
                                sb.append(string4);
                                sb.append(". resetting keys.");
                                OTLogger.a(3, "CustomGroupDetails", sb.toString());
                                this.b = new JSONObject();
                                jSONObject7 = new JSONObject();
                                try {
                                    zA = a(string5, jSONObject5, jSONObject7);
                                } catch (JSONException e2) {
                                    OTLogger.a(6, "CustomGroupDetails", "Error while updating consents, e: " + e2.toString());
                                    zA = false;
                                }
                                new h(this.a).a(jSONObject5, z);
                                try {
                                    if (zA2) {
                                        eVar = new e(this.a);
                                    } else if (zA) {
                                        eVar = new e(this.a);
                                        jSONObject5 = jSONObject7;
                                    }
                                    eVar.a(jSONObject5);
                                } catch (Exception e3) {
                                    OTLogger.a(6, "CustomGroupDetails", "Error while getting domaindata, err : " + e3.getMessage());
                                }
                            } else if (jSONObjectB != null) {
                                new h(this.a).a(jSONObjectB, z);
                                if (!zA2) {
                                    context2 = this.a;
                                    sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                    if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                        fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                        fVar2 = null;
                                    }
                                    if (z4) {
                                        sharedPreferences = fVar2;
                                    }
                                    string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(string);
                                    }
                                    if (0 == j) {
                                        new e(this.a).a(jSONObjectB);
                                        try {
                                            context = this.a;
                                            jSONObject = new JSONObject(string6);
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                                try {
                                                    itKeys = jSONObject.keys();
                                                    while (itKeys.hasNext()) {
                                                        String next = itKeys.next();
                                                        i = jSONObject.getInt(next);
                                                        if (2 == i) {
                                                            i = 1;
                                                        }
                                                        OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i);
                                                        Intent intent = new Intent(next);
                                                        intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                                                        intent.setPackage(context.getApplicationContext().getPackageName());
                                                        context.sendBroadcast(intent);
                                                    }
                                                } catch (JSONException e4) {
                                                    OTLogger.a(6, "OTConsentChanges", "error in broadcasting SDK status. err = " + e4.getMessage() + " changedConsents = " + JSONObjectInstrumentation.toString(jSONObject));
                                                }
                                            }
                                        } catch (JSONException unused) {
                                            OTLogger.a(6, "CustomGroupDetails", "Error while broadcasting SDK without any modification");
                                        }
                                    }
                                } else {
                                    new e(this.a).a(jSONObjectB);
                                    context = this.a;
                                    jSONObject = new JSONObject(string6);
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                        itKeys = jSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next2 = itKeys.next();
                                            i = jSONObject.getInt(next2);
                                            if (2 == i) {
                                                i = 1;
                                            }
                                            OTLogger.a(4, "OTConsentChanges", "Sending " + next2 + " broadcast, value = " + i);
                                            Intent intent2 = new Intent(next2);
                                            intent2.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                                            intent2.setPackage(context.getApplicationContext().getPackageName());
                                            context.sendBroadcast(intent2);
                                        }
                                    }
                                }
                                OTLogger.a(5, "CustomGroupDetails", "save consent status called without modifying anything");
                            } else {
                                OTLogger.a(6, "CustomGroupDetails", "Empty consent object ");
                            }
                            context3 = this.a;
                            sharedPreferences2 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            if (u.a(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z5 = true;
                            } else {
                                z5 = false;
                                fVar3 = null;
                            }
                            if (z5) {
                                sharedPreferences2 = fVar3;
                            }
                            sharedPreferences2.edit().putInt("OTT_USER_CONSENT_STATUS", 1).apply();
                            if (!this.e.a.a().getBoolean("isServiceSpecific", true)) {
                                this.d.edit().putBoolean("isServiceSpecific", true).apply();
                            }
                            String string8 = this.d.getString("OT_UI_VALID_GROUP_IDS", "{}");
                            jSONObject3 = new JSONObject(this.d.getString("OT_ALL_CONSENTED_GROUPS", "{}"));
                            jSONObject4 = new JSONObject(string8);
                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
                                jSONObject3 = jSONObject4;
                            } else if (jSONObject3.length() > 0) {
                                jSONArrayNames = jSONObject4.names();
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                                    for (i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                                        string3 = jSONArrayNames.getString(i2);
                                        if (!jSONObject3.has(string3)) {
                                            jSONObject3.put(string3, -1);
                                        }
                                    }
                                }
                            }
                            this.d.edit().putString("OT_ALL_CONSENTED_GROUPS", JSONObjectInstrumentation.toString(jSONObject3)).apply();
                            b();
                            this.e.f(String.valueOf(System.currentTimeMillis()));
                            new com.onetrust.otpublishers.headless.gpp.g.d(this.a).a();
                            new com.onetrust.otpublishers.headless.gpp.g.a(this.a).a();
                            new com.onetrust.otpublishers.headless.gpp.g.f(this.a).a();
                            new com.onetrust.otpublishers.headless.gpp.g.b(this.a).a();
                            new com.onetrust.otpublishers.headless.gpp.g.c(this.a).a();
                            new com.onetrust.otpublishers.headless.gpp.g.e(this.a).a();
                            new com.onetrust.otpublishers.headless.gpp.c(this.a).a();
                            strH = this.e.h();
                            context4 = this.a;
                            sharedPreferences3 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            if (u.a(context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                SharedPreferences sharedPreferences6 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context4).c(sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "")), 0);
                                sharedPreferences3.edit();
                                sharedPreferences6.edit();
                            }
                            if (strH != null) {
                                try {
                                    jSONObject2 = new JSONObject(strH);
                                    str3 = str;
                                    if (jSONObject2.has(str3)) {
                                        if (jSONObject2.isNull(str3)) {
                                            string2 = "";
                                        } else {
                                            string2 = jSONObject2.get(str3).toString();
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                                            str2 = string2;
                                        } else {
                                            str2 = string2;
                                        }
                                    }
                                } catch (JSONException e5) {
                                    OTLogger.a(4, "ShowBanner", "Error on get re-consent date, msg = " + e5.getMessage());
                                }
                            }
                            dVar.a(str2);
                            mVar = new m(this.a);
                            oTGeolocationModelA = mVar.a(2);
                            if (oTGeolocationModelA != null) {
                                mVar.a(3, oTGeolocationModelA.country, oTGeolocationModelA.state);
                                OTLogger.a(4, "GLDataHandler", "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
                            } else {
                                OTLogger.a(3, "CustomGroupDetails", "Consented location update failed, data downloaded location is empty.");
                            }
                            context5 = this.a;
                            sharedPreferences4 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            if (u.a(context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                fVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context5, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z6 = true;
                            } else {
                                z6 = false;
                                fVar4 = null;
                            }
                            if (z6) {
                                sharedPreferences4 = fVar4;
                            }
                            if (sharedPreferences4.getBoolean("IS_IAB2_TEMPLATE", false)) {
                            }
                            a(false);
                        }
                    }
                    if (this.c.length() > 0) {
                        int i3 = 0;
                        while (i3 < this.c.length()) {
                            String string9 = this.c.names().getString(i3);
                            if (qVar.e(string9)) {
                                jSONObject9 = jSONObject11;
                                try {
                                    jSONObject11.getJSONObject("purposeLegitimateInterests").put(q.b(string9), this.c.getInt(string9));
                                } catch (JSONException e6) {
                                    e = e6;
                                    jSONObject8 = jSONObject9;
                                    OTLogger.a(6, "CustomGroupDetails", "Error while updating IAB group consent object " + e.getMessage());
                                    a(JSONObjectInstrumentation.toString(jSONObject8), (JSONObject) null, false);
                                    if (!z2) {
                                        this.g.c(string6);
                                    }
                                    str2 = "0";
                                    if (this.b.length() > 0) {
                                        jSONObject5 = this.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("saved consent changes = ");
                                        jSONObject6 = this.b;
                                        if (jSONObject6 == null) {
                                            string4 = jSONObject6.toString();
                                        } else {
                                            string4 = JSONObjectInstrumentation.toString(jSONObject6);
                                        }
                                        sb2.append(string4);
                                        sb2.append(". resetting keys.");
                                        OTLogger.a(3, "CustomGroupDetails", sb2.toString());
                                        this.b = new JSONObject();
                                        jSONObject7 = new JSONObject();
                                        zA = a(string5, jSONObject5, jSONObject7);
                                        new h(this.a).a(jSONObject5, z);
                                        if (zA2) {
                                            eVar = new e(this.a);
                                        } else if (zA) {
                                            eVar = new e(this.a);
                                            jSONObject5 = jSONObject7;
                                        }
                                        eVar.a(jSONObject5);
                                    } else if (jSONObjectB != null) {
                                        new h(this.a).a(jSONObjectB, z);
                                        if (!zA2) {
                                            context2 = this.a;
                                            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                            if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                                fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                                fVar2 = null;
                                            }
                                            if (z4) {
                                                sharedPreferences = fVar2;
                                            }
                                            string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                                                j = 0;
                                            } else {
                                                j = Long.parseLong(string);
                                            }
                                            if (0 == j) {
                                                new e(this.a).a(jSONObjectB);
                                                context = this.a;
                                                jSONObject = new JSONObject(string6);
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                                    itKeys = jSONObject.keys();
                                                    while (itKeys.hasNext()) {
                                                        String next3 = itKeys.next();
                                                        i = jSONObject.getInt(next3);
                                                        if (2 == i) {
                                                            i = 1;
                                                        }
                                                        OTLogger.a(4, "OTConsentChanges", "Sending " + next3 + " broadcast, value = " + i);
                                                        Intent intent3 = new Intent(next3);
                                                        intent3.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                                                        intent3.setPackage(context.getApplicationContext().getPackageName());
                                                        context.sendBroadcast(intent3);
                                                    }
                                                }
                                            }
                                        } else {
                                            new e(this.a).a(jSONObjectB);
                                            context = this.a;
                                            jSONObject = new JSONObject(string6);
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                                itKeys = jSONObject.keys();
                                                while (itKeys.hasNext()) {
                                                    String next4 = itKeys.next();
                                                    i = jSONObject.getInt(next4);
                                                    if (2 == i) {
                                                        i = 1;
                                                    }
                                                    OTLogger.a(4, "OTConsentChanges", "Sending " + next4 + " broadcast, value = " + i);
                                                    Intent intent4 = new Intent(next4);
                                                    intent4.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                                                    intent4.setPackage(context.getApplicationContext().getPackageName());
                                                    context.sendBroadcast(intent4);
                                                }
                                            }
                                        }
                                        OTLogger.a(5, "CustomGroupDetails", "save consent status called without modifying anything");
                                    } else {
                                        OTLogger.a(6, "CustomGroupDetails", "Empty consent object ");
                                    }
                                    context3 = this.a;
                                    sharedPreferences2 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                    if (u.a(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                        fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                        fVar3 = null;
                                    }
                                    if (z5) {
                                        sharedPreferences2 = fVar3;
                                    }
                                    sharedPreferences2.edit().putInt("OTT_USER_CONSENT_STATUS", 1).apply();
                                    if (!this.e.a.a().getBoolean("isServiceSpecific", true)) {
                                        this.d.edit().putBoolean("isServiceSpecific", true).apply();
                                    }
                                    String string10 = this.d.getString("OT_UI_VALID_GROUP_IDS", "{}");
                                    jSONObject3 = new JSONObject(this.d.getString("OT_ALL_CONSENTED_GROUPS", "{}"));
                                    jSONObject4 = new JSONObject(string10);
                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
                                        jSONObject3 = jSONObject4;
                                    } else if (jSONObject3.length() > 0) {
                                        jSONArrayNames = jSONObject4.names();
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                                            while (i2 < jSONArrayNames.length()) {
                                                string3 = jSONArrayNames.getString(i2);
                                                if (!jSONObject3.has(string3)) {
                                                    jSONObject3.put(string3, -1);
                                                }
                                            }
                                        }
                                    }
                                    this.d.edit().putString("OT_ALL_CONSENTED_GROUPS", JSONObjectInstrumentation.toString(jSONObject3)).apply();
                                    b();
                                    this.e.f(String.valueOf(System.currentTimeMillis()));
                                    new com.onetrust.otpublishers.headless.gpp.g.d(this.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.a(this.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.f(this.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.b(this.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.c(this.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.e(this.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.c(this.a).a();
                                    strH = this.e.h();
                                    context4 = this.a;
                                    sharedPreferences3 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                    if (u.a(context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                        SharedPreferences sharedPreferences7 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context4).c(sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "")), 0);
                                        sharedPreferences3.edit();
                                        sharedPreferences7.edit();
                                    }
                                    if (strH != null) {
                                        jSONObject2 = new JSONObject(strH);
                                        str3 = str;
                                        if (jSONObject2.has(str3)) {
                                            if (jSONObject2.isNull(str3)) {
                                                string2 = jSONObject2.get(str3).toString();
                                            } else {
                                                string2 = "";
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                                                str2 = string2;
                                            } else {
                                                str2 = string2;
                                            }
                                        }
                                    }
                                    dVar.a(str2);
                                    mVar = new m(this.a);
                                    oTGeolocationModelA = mVar.a(2);
                                    if (oTGeolocationModelA != null) {
                                        mVar.a(3, oTGeolocationModelA.country, oTGeolocationModelA.state);
                                        OTLogger.a(4, "GLDataHandler", "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
                                    } else {
                                        OTLogger.a(3, "CustomGroupDetails", "Consented location update failed, data downloaded location is empty.");
                                    }
                                    context5 = this.a;
                                    sharedPreferences4 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                    if (u.a(context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                        fVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context5, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                        fVar4 = null;
                                    }
                                    if (z6) {
                                        sharedPreferences4 = fVar4;
                                    }
                                    if (sharedPreferences4.getBoolean("IS_IAB2_TEMPLATE", false)) {
                                        a(false);
                                    }
                                }
                            } else {
                                jSONObject9 = jSONObject11;
                            }
                            i3++;
                            qVar = qVar;
                            jSONObject11 = jSONObject9;
                        }
                    }
                    jSONObject9 = jSONObject11;
                    OTLogger.a(3, "CustomGroupDetails", "Saved Purpose Legitimate Interests Changes: " + this.c);
                    jSONObject8 = jSONObject9;
                } catch (JSONException e7) {
                    e = e7;
                    str = "LastReconsentDate";
                }
            } catch (JSONException e8) {
                e = e8;
                str = "LastReconsentDate";
                jSONObject8 = jSONObject10;
            }
            a(JSONObjectInstrumentation.toString(jSONObject8), (JSONObject) null, false);
        }
        if (!z2 && !com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
            this.g.c(string6);
        }
        str2 = "0";
        if (this.b.length() > 0) {
            jSONObject5 = this.b;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("saved consent changes = ");
            jSONObject6 = this.b;
            if (jSONObject6 == null) {
                string4 = jSONObject6.toString();
            } else {
                string4 = JSONObjectInstrumentation.toString(jSONObject6);
            }
            sb3.append(string4);
            sb3.append(". resetting keys.");
            OTLogger.a(3, "CustomGroupDetails", sb3.toString());
            this.b = new JSONObject();
            jSONObject7 = new JSONObject();
            zA = a(string5, jSONObject5, jSONObject7);
            new h(this.a).a(jSONObject5, z);
            if (zA2) {
                eVar = new e(this.a);
            } else if (zA) {
                eVar = new e(this.a);
                jSONObject5 = jSONObject7;
            }
            eVar.a(jSONObject5);
        } else if (jSONObjectB != null) {
            new h(this.a).a(jSONObjectB, z);
            if (!zA2) {
                context2 = this.a;
                sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    z4 = false;
                    fVar2 = null;
                }
                if (z4) {
                    sharedPreferences = fVar2;
                }
                string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    j = 0;
                } else {
                    j = Long.parseLong(string);
                }
                if (0 == j) {
                    new e(this.a).a(jSONObjectB);
                    context = this.a;
                    jSONObject = new JSONObject(string6);
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                        itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next5 = itKeys.next();
                            i = jSONObject.getInt(next5);
                            if (2 == i) {
                                i = 1;
                            }
                            OTLogger.a(4, "OTConsentChanges", "Sending " + next5 + " broadcast, value = " + i);
                            Intent intent5 = new Intent(next5);
                            intent5.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                            intent5.setPackage(context.getApplicationContext().getPackageName());
                            context.sendBroadcast(intent5);
                        }
                    }
                }
            } else {
                new e(this.a).a(jSONObjectB);
                context = this.a;
                jSONObject = new JSONObject(string6);
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                    itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next6 = itKeys.next();
                        i = jSONObject.getInt(next6);
                        if (2 == i) {
                            i = 1;
                        }
                        OTLogger.a(4, "OTConsentChanges", "Sending " + next6 + " broadcast, value = " + i);
                        Intent intent6 = new Intent(next6);
                        intent6.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                        intent6.setPackage(context.getApplicationContext().getPackageName());
                        context.sendBroadcast(intent6);
                    }
                }
            }
            OTLogger.a(5, "CustomGroupDetails", "save consent status called without modifying anything");
        } else {
            OTLogger.a(6, "CustomGroupDetails", "Empty consent object ");
        }
        context3 = this.a;
        sharedPreferences2 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            z5 = true;
        } else {
            z5 = false;
            fVar3 = null;
        }
        if (z5) {
            sharedPreferences2 = fVar3;
        }
        sharedPreferences2.edit().putInt("OTT_USER_CONSENT_STATUS", 1).apply();
        if (!this.e.a.a().getBoolean("isServiceSpecific", true)) {
            this.d.edit().putBoolean("isServiceSpecific", true).apply();
        }
        String string11 = this.d.getString("OT_UI_VALID_GROUP_IDS", "{}");
        try {
            jSONObject3 = new JSONObject(this.d.getString("OT_ALL_CONSENTED_GROUPS", "{}"));
            jSONObject4 = new JSONObject(string11);
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
                jSONObject3 = jSONObject4;
            } else if (jSONObject3.length() > 0 && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject4)) {
                jSONArrayNames = jSONObject4.names();
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                    while (i2 < jSONArrayNames.length()) {
                        string3 = jSONArrayNames.getString(i2);
                        if (!jSONObject3.has(string3)) {
                            jSONObject3.put(string3, -1);
                        }
                    }
                }
            }
            this.d.edit().putString("OT_ALL_CONSENTED_GROUPS", JSONObjectInstrumentation.toString(jSONObject3)).apply();
        } catch (JSONException e9) {
            OTLogger.a(6, "CustomGroupDetails", "updateHasGroupConfigChangedFlag:" + e9);
        }
        b();
        this.e.f(String.valueOf(System.currentTimeMillis()));
        new com.onetrust.otpublishers.headless.gpp.g.d(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.a(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.f(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.b(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.c(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.e(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.c(this.a).a();
        strH = this.e.h();
        context4 = this.a;
        sharedPreferences3 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            SharedPreferences sharedPreferences8 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context4).c(sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "")), 0);
            sharedPreferences3.edit();
            sharedPreferences8.edit();
        }
        if (strH != null && !com.onetrust.otpublishers.headless.Internal.b.c(strH)) {
            jSONObject2 = new JSONObject(strH);
            str3 = str;
            if (jSONObject2.has(str3)) {
                if (jSONObject2.isNull(str3)) {
                    string2 = jSONObject2.get(str3).toString();
                } else {
                    string2 = "";
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(string2) || !jSONObject2.isNull(str3)) {
                    str2 = string2;
                }
            }
        }
        dVar.a(str2);
        try {
            mVar = new m(this.a);
            oTGeolocationModelA = mVar.a(2);
            if (oTGeolocationModelA != null) {
                mVar.a(3, oTGeolocationModelA.country, oTGeolocationModelA.state);
                OTLogger.a(4, "GLDataHandler", "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
            } else {
                OTLogger.a(3, "CustomGroupDetails", "Consented location update failed, data downloaded location is empty.");
            }
        } catch (Exception e10) {
            OTLogger.a(6, "CustomGroupDetails", "Error on saving consented location. Error msg = " + e10.getMessage());
        }
        context5 = this.a;
        sharedPreferences4 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context5, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            z6 = true;
        } else {
            z6 = false;
            fVar4 = null;
        }
        if (z6) {
            sharedPreferences4 = fVar4;
        }
        if (sharedPreferences4.getBoolean("IS_IAB2_TEMPLATE", false)) {
            a(false);
        }
    }

    public final void a(String str, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        if (z) {
            OTLogger.a(4, "CustomGroupDetails", "updated IAB user choices" + str);
            this.d.edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", str).apply();
            if (jSONObject != null) {
                this.d.edit().putString("OT_IAB_ACTIVE_VENDORLIST", JSONObjectInstrumentation.toString(jSONObject)).apply();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("is IAB enabled : ");
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a();
            Boolean bool = Boolean.FALSE;
            if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                z2 = false;
                fVar = null;
            }
            if (z2) {
                sharedPreferences = fVar;
            }
            sb.append(sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false));
            OTLogger.a(4, "CustomGroupDetails", sb.toString());
            Context context2 = this.a;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z3 = true;
            } else {
                z3 = false;
                fVar2 = null;
            }
            if (z3) {
                sharedPreferences2 = fVar2;
            }
            if (sharedPreferences2.getBoolean("IS_IAB2_TEMPLATE", false)) {
                Context context3 = this.a;
                new q(context3).a(context3);
            }
        } else {
            OTLogger.a(4, "CustomGroupDetails", "updated IAB user choices " + str);
            this.d.edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", str).apply();
            this.c = new JSONObject();
            Context context4 = this.a;
            new q(context4).a(context4);
        }
        Context context5 = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = this.e;
        if (eVar.s()) {
            JSONObject jSONObjectA = eVar.a();
            try {
                jSONObject2 = null;
                try {
                    String string = eVar.a.a().getString("OT_GOOGLE_VENDOR_DATA", null);
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                        jSONObject2 = new JSONObject(string);
                    }
                } catch (JSONException e) {
                    e = e;
                    OTLogger.a(6, "OneTrust", "error while getting culture data json on getGoogleVendorsData, err: " + e.getMessage());
                }
            } catch (JSONException e2) {
                e = e2;
                jSONObject2 = null;
            }
            try {
                if (jSONObjectA == null) {
                    OTLogger.a(5, "GoogleVendorHelper", "Google additional string not generated: Google vendor data is null");
                    return;
                }
                String string2 = "" + ((jSONObject2 == null || !jSONObject2.has("vendorListVersion")) ? "1" : jSONObject2.getString("vendorListVersion")) + "~";
                JSONArray jSONArrayNames = jSONObjectA.names();
                if (jSONArrayNames != null) {
                    StringBuilder sb2 = new StringBuilder(string2);
                    boolean z4 = true;
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        String string3 = jSONArrayNames.getString(i);
                        if ("1".equalsIgnoreCase(jSONObjectA.getJSONObject(string3).getString(OTVendorUtils.CONSENT_TYPE))) {
                            if (!z4) {
                                sb2.append(".");
                            }
                            sb2.append(string3);
                            z4 = false;
                        }
                    }
                    string2 = sb2.toString();
                }
                PreferenceManager.getDefaultSharedPreferences(context5).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, string2).apply();
                OTLogger.a(4, "GoogleVendorHelper", "Google consent string, IABTCF_AddtlConsent = " + string2);
            } catch (JSONException e3) {
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendor status.Error message = " + e3.getMessage());
            }
        }
    }

    public void a(q qVar, JSONObject jSONObject, JSONObject jSONObject2) {
        for (int i = 0; i < jSONObject2.length(); i++) {
            String string = jSONObject2.names().getString(i);
            if (qVar.e(string)) {
                jSONObject.getJSONObject(qVar.c(string)).put(q.b(string), jSONObject2.getInt(string));
            }
        }
        OTLogger.a(3, "CustomGroupDetails", "IAB purposes updated : " + jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    public final boolean a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        f fVar = new f(this.a);
        String strA = fVar.a();
        JSONObject jSONObject3 = com.onetrust.otpublishers.headless.Internal.b.c(str) ? new JSONObject() : new JSONObject(str);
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
                    z = true;
                }
            } else {
                jSONObject3.put(next, i);
                jSONObject2.put(next, i);
                z = true;
            }
            if (next.equals(strA)) {
                fVar.a(i == 1, false);
            }
        }
        OTLogger.a(4, "CustomGroupDetails", "consent values saved as  " + jSONObject3);
        this.d.edit().putBoolean("FIRST_TIME_CONSENT_LOG", false).apply();
        this.d.edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject3)).apply();
        return z;
    }

    public final boolean a(String str, boolean z) {
        try {
            if (!this.e.b(str)) {
                this.b.put(str, z ? 1 : 0);
                OTLogger.a(3, "CustomGroupDetails", "Consent updated for group : " + str + " with value : " + z);
                return true;
            }
            OTLogger.a(4, "CustomGroupDetails", "Consent not updated for Always Active group : " + str);
            return false;
        } catch (JSONException e) {
            OTLogger.a(6, "CustomGroupDetails", "error in updating consent status. err = " + e.getMessage());
            return false;
        }
    }

    public final void a(boolean z) {
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.gpp.b(context);
        PreferenceManager.getDefaultSharedPreferences(this.a).edit().putInt(dVar.a().getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_GDPRAPPLIES : OTIABTCFKeys.IABTCF_GDPRAPPLIES, z ? 1 : 0).apply();
        OTLogger.a(4, "CustomGroupDetails", "Setting gdprApplies value to 0.");
    }

    public void a(String str, String str2, boolean z, OTVendorUtils oTVendorUtils, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z2 = true;
        } else {
            fVar = null;
            z2 = false;
        }
        if ((z2 ? fVar : sharedPreferences).getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
            if (z2) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.f)) {
                    try {
                        this.f = a();
                    } catch (JSONException unused) {
                        OTLogger.a(6, "CustomGroupDetails", "Error on creating valid consent able parent child map.");
                    }
                }
                oTVendorUtils.updateVendorConsentStatusBasedOnCategoryStatus(str, str2, this.f, z, oTPublishersHeadlessSDK);
                return;
            }
        }
        OTLogger.a(5, "GeneralVendors", "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
    }

    public final void a(boolean z, boolean z2, boolean z3, String str) {
        if (!z3 || com.onetrust.otpublishers.headless.Internal.b.c(str) || str == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        boolean z4 = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.getInt(next) == 1) {
                z4 = true;
            } else if (jSONObject.getInt(next) == 0) {
                z4 = false;
            }
            if (z2) {
                this.g.c(next, z4);
            } else {
                this.g.c(next, z);
            }
        }
        this.g.c(str);
    }
}
