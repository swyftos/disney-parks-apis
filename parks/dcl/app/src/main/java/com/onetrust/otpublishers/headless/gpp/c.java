package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public com.onetrust.otpublishers.headless.Internal.Preferences.d a;
    public Context b;
    public b c;

    public c(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        this.c = new b(context);
    }

    public static String a(String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return str2;
        }
        return str2 + "~" + str;
    }

    public static String a(String str, ArrayList<Integer> arrayList, int i, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return str2;
        }
        arrayList.add(Integer.valueOf(i));
        return str;
    }

    public static void a(String str, int i, boolean z, StringBuilder sb) {
        if (str.equals(String.valueOf(i)) && z) {
            if (com.onetrust.otpublishers.headless.Internal.b.c(sb.toString())) {
                sb.append(str);
            } else {
                sb.append("_");
                sb.append(str);
            }
        }
    }

    public JSONObject b() {
        String string = this.a.a().getString("OT_GPP_DATA_BACKUP", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "GPPStringHandler", "getGppBackUpData: " + e);
            }
        }
        return new JSONObject();
    }

    public boolean c() {
        return this.a.a().getBoolean("OT_GPP_IS_ENABLED", false);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    public void a() {
        String string;
        String string2;
        try {
            if (!c()) {
                OTLogger.a(5, "OneTrust", "Gpp disabled for this region, not computing Gpp string.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Gpp template applied: ");
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.b, "OTT_DEFAULT_USER");
            com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = this.a;
            String string3 = dVar.a().getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                string3 = "";
            }
            if (dVar.a().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string3 = "USNATIONAL";
            }
            sb.append(string3);
            OTLogger.a(3, "GPPStringHandler", sb.toString());
            ArrayList<Integer> arrayList = new ArrayList<>();
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.b);
            String string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                string4 = "";
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                string = "";
            } else {
                arrayList.add(2);
                SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(this.b);
                string = defaultSharedPreferences2.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    string = defaultSharedPreferences2.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    string = "";
                }
            }
            Context context = this.b;
            SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            String string5 = defaultSharedPreferences3.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                string5 = defaultSharedPreferences3.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                string5 = "";
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(string5) || string5.equals("1---")) {
                string2 = "";
            } else {
                arrayList.add(6);
                Context context2 = this.b;
                SharedPreferences defaultSharedPreferences4 = PreferenceManager.getDefaultSharedPreferences(context2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER");
                string2 = defaultSharedPreferences4.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    string2 = defaultSharedPreferences4.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    string2 = "";
                }
            }
            String strA = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_US_NAT_STRING, ""), arrayList, 7, "");
            String strA2 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, ""), arrayList, 8, "");
            String strA3 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USVA_STRING, ""), arrayList, 9, "");
            String strA4 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCO_STRING, ""), arrayList, 10, "");
            String strA5 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCT_STRING, ""), arrayList, 12, "");
            String strA6 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USUT_STRING, ""), arrayList, 11, "");
            if (arrayList.isEmpty()) {
                OTLogger.a(6, "OneTrust", "createGppString: Cannot create gpp string as no sections found");
                return;
            }
            e eVar = new e(arrayList);
            try {
                String strA7 = a.a(e.a(eVar.a, eVar.b));
                if (com.onetrust.otpublishers.headless.Internal.b.c(strA7)) {
                    return;
                }
                String strA8 = a(strA5, a(strA6, a(strA4, a(strA3, a(strA2, a(strA, a(string2, a(string, strA7))))))));
                StringBuilder sb2 = new StringBuilder("");
                for (int i = 0; i < arrayList.size(); i++) {
                    String string6 = arrayList.get(i).toString();
                    if (!sb2.toString().equals("")) {
                        sb2.append("_");
                    }
                    sb2.append(string6);
                }
                this.c.a(strA8, sb2.toString(), a(arrayList));
                SharedPreferences defaultSharedPreferences5 = PreferenceManager.getDefaultSharedPreferences(this.b);
                if (arrayList.contains(2) && com.onetrust.otpublishers.headless.Internal.b.c(defaultSharedPreferences5.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, ""))) {
                    defaultSharedPreferences5.edit().putString(OTGppKeys.IAB_GPP_TCFEU2_STRING, defaultSharedPreferences5.getString(OTIABTCFKeys.IABTCF_TCSTRING, "")).apply();
                }
            } catch (Exception e) {
                e = e;
                OTLogger.a(6, "OneTrust", "createGppString failed: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v41 */
    public final String a(ArrayList<Integer> arrayList) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        boolean z2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar4;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar5;
        boolean z6;
        boolean z7;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar6;
        boolean z8;
        StringBuilder sb = new StringBuilder("");
        String string = this.a.a().getString("OT_TEMPLATE_TYPE", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            string = "";
        }
        ?? r7 = 0;
        boolean z9 = this.a.a().getBoolean("OT_COMPUTE_CCPA_REGION", false);
        int i = 0;
        while (i < arrayList.size()) {
            String string2 = arrayList.get(i).toString();
            if (string2.equals(String.valueOf(2)) && com.onetrust.otpublishers.headless.Internal.Helper.d.a(string)) {
                sb.append(string2);
            }
            a(string2, 6, z9, sb);
            Context context = this.b;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r7);
            SharedPreferences sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", r7).a();
            Boolean bool = Boolean.FALSE;
            String str = string;
            com.onetrust.otpublishers.headless.Internal.Preferences.f fVar7 = null;
            if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                fVar = null;
                z = false;
            }
            String string3 = (z ? fVar : sharedPreferences).getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                string3 = "";
            }
            if (z) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string3 = "USNATIONAL";
            }
            a(string2, 7, "USNATIONAL".equalsIgnoreCase(string3), sb);
            Context context2 = this.b;
            int i2 = i;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                fVar2 = null;
                z2 = false;
            }
            String string4 = (z2 ? fVar2 : sharedPreferences2).getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                string4 = "";
            }
            if (z2) {
                sharedPreferences2 = fVar2;
            }
            if (sharedPreferences2.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string4 = "USNATIONAL";
            }
            if ("CPRA".equalsIgnoreCase(string4)) {
                z3 = true;
            } else {
                Context context3 = this.b;
                SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z8 = true;
                } else {
                    fVar6 = null;
                    z8 = false;
                }
                String string5 = (z8 ? fVar6 : sharedPreferences3).getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                    string5 = "";
                }
                if (z8) {
                    sharedPreferences3 = fVar6;
                }
                if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string5 = "USNATIONAL";
                }
                if ("CCPA".equalsIgnoreCase(string5)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            a(string2, 8, z3, sb);
            Context context4 = this.b;
            SharedPreferences sharedPreferences4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context4, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                z4 = true;
            } else {
                fVar3 = null;
                z4 = false;
            }
            String string6 = (z4 ? fVar3 : sharedPreferences4).getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                string6 = "";
            }
            if (z4) {
                sharedPreferences4 = fVar3;
            }
            if (sharedPreferences4.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string6 = "USNATIONAL";
            }
            a(string2, 9, "CDPA".equalsIgnoreCase(string6), sb);
            Context context5 = this.b;
            SharedPreferences sharedPreferences5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context5, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context5, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                z5 = true;
            } else {
                fVar4 = null;
                z5 = false;
            }
            String string7 = (z5 ? fVar4 : sharedPreferences5).getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string7)) {
                string7 = "";
            }
            if (z5) {
                sharedPreferences5 = fVar4;
            }
            if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string7 = "USNATIONAL";
            }
            a(string2, 10, "COLORADO".equalsIgnoreCase(string7), sb);
            Context context6 = this.b;
            SharedPreferences sharedPreferences6 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context6, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context6, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                z6 = true;
            } else {
                fVar5 = null;
                z6 = false;
            }
            String string8 = (z6 ? fVar5 : sharedPreferences6).getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string8)) {
                string8 = "";
            }
            if (z6) {
                sharedPreferences6 = fVar5;
            }
            if (sharedPreferences6.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string8 = "USNATIONAL";
            }
            a(string2, 11, "UCPA".equalsIgnoreCase(string8), sb);
            Context context7 = this.b;
            SharedPreferences sharedPreferences7 = context7.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context7, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context7, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                z7 = true;
            } else {
                z7 = false;
            }
            String string9 = (z7 ? fVar7 : sharedPreferences7).getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string9)) {
                string9 = "";
            }
            if (z7) {
                sharedPreferences7 = fVar7;
            }
            a(string2, 12, "CTDPA".equalsIgnoreCase(sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false) ? "USNATIONAL" : string9), sb);
            r7 = 0;
            z9 = z9;
            i = i2 + 1;
            string = str;
        }
        return sb.toString();
    }
}
