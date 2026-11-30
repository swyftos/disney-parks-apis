package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Base64;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Instrumented
public final class m {
    public static m a;
    public static ArrayList<String> b;
    public static boolean c;

    public static int a(JSONArray jSONArray) {
        int i = 0;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                if (jSONArray.getInt(i2) > i) {
                    i = jSONArray.getInt(i2);
                }
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("error while getting max int : "), 6, "TCF2Encoder");
            }
        }
        return i;
    }

    public static synchronized m b(boolean z) {
        try {
            if (a == null) {
                c = z;
                a = new m();
                ArrayList<String> arrayList = new ArrayList<>(Arrays.asList("IABTCF_CmpSdkID.int", "IABTCF_CmpSdkVersion.int", "IABTCF_PolicyVersion.int", "IABTCF_gdprApplies.int", "IABTCF_PublisherCC.string", "IABTCF_PurposeOneTreatment.int", "IABTCF_TCString.string", "IABTCF_VendorConsents.string", "IABTCF_VendorLegitimateInterests.string", "IABTCF_PurposeConsents.string", "IABTCF_PurposeLegitimateInterests.string", "IABTCF_SpecialFeaturesOptIns.string", "IABTCF_PublisherConsent.string", "IABTCF_PublisherLegitimateInterests.string", "IABTCF_PublisherCustomPurposesConsents.string", "IABTCF_PublisherCustomPurposesLegitimateInterests.string", "IABTCF_PublisherRestrictions1.string", "IABTCF_PublisherRestrictions2.string", "IABTCF_PublisherRestrictions3.string", "IABTCF_PublisherRestrictions4.string", "IABTCF_PublisherRestrictions5.string", "IABTCF_PublisherRestrictions6.string", "IABTCF_PublisherRestrictions7.string", "IABTCF_PublisherRestrictions8.string", "IABTCF_PublisherRestrictions9.string", "IABTCF_PublisherRestrictions10.string", "IABTCF_PublisherRestrictions11.string", "IABTCF_DisclosedVendors.string"));
                b = arrayList;
                if (c) {
                    arrayList.add("IABTCF_UseNonStandardTexts.int");
                } else {
                    arrayList.add("IABTCF_UseNonStandardStacks.int");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006c A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0011, B:8:0x002b, B:12:0x003a, B:14:0x004e, B:23:0x00a1, B:29:0x00b1, B:33:0x00dd, B:36:0x00e4, B:11:0x0035, B:15:0x006c, B:17:0x0070, B:19:0x007c, B:21:0x0090, B:18:0x0076), top: B:43:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0070 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0011, B:8:0x002b, B:12:0x003a, B:14:0x004e, B:23:0x00a1, B:29:0x00b1, B:33:0x00dd, B:36:0x00e4, B:11:0x0035, B:15:0x006c, B:17:0x0070, B:19:0x007c, B:21:0x0090, B:18:0x0076), top: B:43:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0076 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0011, B:8:0x002b, B:12:0x003a, B:14:0x004e, B:23:0x00a1, B:29:0x00b1, B:33:0x00dd, B:36:0x00e4, B:11:0x0035, B:15:0x006c, B:17:0x0070, B:19:0x007c, B:21:0x0090, B:18:0x0076), top: B:43:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0090 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0011, B:8:0x002b, B:12:0x003a, B:14:0x004e, B:23:0x00a1, B:29:0x00b1, B:33:0x00dd, B:36:0x00e4, B:11:0x0035, B:15:0x006c, B:17:0x0070, B:19:0x007c, B:21:0x0090, B:18:0x0076), top: B:43:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x009f  */
    public static String c(Context context, JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = null;
        hVar = null;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        try {
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
                boolean z2 = true;
                if (z) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            aVar = null;
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        } else {
                            aVar = null;
                            z2 = false;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar = null;
                        z2 = false;
                    }
                }
                new com.onetrust.otpublishers.headless.gpp.c(context);
                if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = hVar;
                }
                boolean z3 = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false);
                boolean zContains = defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_TCSTRING);
                String str = f(jSONObject, editorEdit, z3, zContains) + "." + m(jSONObject, editorEdit, z3, zContains);
                editorEdit.putString(z3 ? OTGppKeys.IAB_GPP_TCFEU2_STRING : OTIABTCFKeys.IABTCF_TCSTRING, str);
                if (z3 && zContains) {
                    editorEdit.putString(OTIABTCFKeys.IABTCF_TCSTRING, str);
                }
                editorEdit.apply();
                return str;
            } catch (Throwable th) {
                th = th;
                editor = editorEdit;
                if (editor != null) {
                    editor.apply();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String d(String str) {
        int length = str.length() % 8;
        if (length > 0) {
            StringBuilder sb = new StringBuilder(str);
            for (int i = 8 - length; i > 0; i--) {
                sb.append('0');
            }
            str = sb.toString();
        }
        int length2 = str.length() / 8;
        byte[] bArr = new byte[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            int i3 = i2 * 8;
            bArr[i2] = Integer.valueOf(Integer.parseInt(str.substring(i3, i3 + 8), 2)).byteValue();
        }
        return new String(Base64.encode(bArr, 2)).replace("+", "-").replace("/", "_").replace("=", "");
    }

    public static String e(JSONArray jSONArray, Integer num) {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < num.intValue()) {
            i++;
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    str = "0";
                    break;
                }
                try {
                    if (jSONArray.getInt(i2) == i) {
                        str = "1";
                        break;
                    }
                    i2++;
                } catch (JSONException e) {
                    b0.a(e, new StringBuilder("error while getting Array Integer : "), 6, "TCF2Encoder");
                }
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0489 A[Catch: JSONException -> 0x0465, LOOP:23: B:101:0x0487->B:102:0x0489, LOOP_END, TryCatch #1 {JSONException -> 0x0465, blocks: (B:89:0x042a, B:93:0x0434, B:95:0x043a, B:97:0x045d, B:100:0x0468, B:102:0x0489, B:103:0x0491, B:105:0x04b6, B:106:0x04be, B:107:0x04ca, B:109:0x04d0, B:111:0x04e1, B:112:0x04ed, B:114:0x050e, B:115:0x0516), top: B:164:0x042a }] */
    /* JADX WARN: Code duplicated, block: B:105:0x04b6 A[Catch: JSONException -> 0x0465, LOOP:24: B:104:0x04b4->B:105:0x04b6, LOOP_END, TryCatch #1 {JSONException -> 0x0465, blocks: (B:89:0x042a, B:93:0x0434, B:95:0x043a, B:97:0x045d, B:100:0x0468, B:102:0x0489, B:103:0x0491, B:105:0x04b6, B:106:0x04be, B:107:0x04ca, B:109:0x04d0, B:111:0x04e1, B:112:0x04ed, B:114:0x050e, B:115:0x0516), top: B:164:0x042a }] */
    /* JADX WARN: Code duplicated, block: B:109:0x04d0 A[Catch: JSONException -> 0x0465, TryCatch #1 {JSONException -> 0x0465, blocks: (B:89:0x042a, B:93:0x0434, B:95:0x043a, B:97:0x045d, B:100:0x0468, B:102:0x0489, B:103:0x0491, B:105:0x04b6, B:106:0x04be, B:107:0x04ca, B:109:0x04d0, B:111:0x04e1, B:112:0x04ed, B:114:0x050e, B:115:0x0516), top: B:164:0x042a }] */
    /* JADX WARN: Code duplicated, block: B:111:0x04e1 A[Catch: JSONException -> 0x0465, LOOP:26: B:110:0x04df->B:111:0x04e1, LOOP_END, TryCatch #1 {JSONException -> 0x0465, blocks: (B:89:0x042a, B:93:0x0434, B:95:0x043a, B:97:0x045d, B:100:0x0468, B:102:0x0489, B:103:0x0491, B:105:0x04b6, B:106:0x04be, B:107:0x04ca, B:109:0x04d0, B:111:0x04e1, B:112:0x04ed, B:114:0x050e, B:115:0x0516), top: B:164:0x042a }] */
    /* JADX WARN: Code duplicated, block: B:114:0x050e A[Catch: JSONException -> 0x0465, LOOP:27: B:113:0x050c->B:114:0x050e, LOOP_END, TryCatch #1 {JSONException -> 0x0465, blocks: (B:89:0x042a, B:93:0x0434, B:95:0x043a, B:97:0x045d, B:100:0x0468, B:102:0x0489, B:103:0x0491, B:105:0x04b6, B:106:0x04be, B:107:0x04ca, B:109:0x04d0, B:111:0x04e1, B:112:0x04ed, B:114:0x050e, B:115:0x0516), top: B:164:0x042a }] */
    /* JADX WARN: Code duplicated, block: B:122:0x054f A[Catch: Exception -> 0x0568, JSONException -> 0x056b, TryCatch #6 {JSONException -> 0x056b, Exception -> 0x0568, blocks: (B:120:0x0544, B:122:0x054f, B:124:0x0560, B:129:0x056e, B:130:0x0576, B:132:0x057c, B:134:0x0592, B:136:0x059a, B:138:0x05a0, B:143:0x05b2, B:146:0x05cc), top: B:170:0x0544 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0560 A[Catch: Exception -> 0x0568, JSONException -> 0x056b, LOOP:19: B:123:0x055e->B:124:0x0560, LOOP_END, TryCatch #6 {JSONException -> 0x056b, Exception -> 0x0568, blocks: (B:120:0x0544, B:122:0x054f, B:124:0x0560, B:129:0x056e, B:130:0x0576, B:132:0x057c, B:134:0x0592, B:136:0x059a, B:138:0x05a0, B:143:0x05b2, B:146:0x05cc), top: B:170:0x0544 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x057c A[Catch: Exception -> 0x0568, JSONException -> 0x056b, TryCatch #6 {JSONException -> 0x056b, Exception -> 0x0568, blocks: (B:120:0x0544, B:122:0x054f, B:124:0x0560, B:129:0x056e, B:130:0x0576, B:132:0x057c, B:134:0x0592, B:136:0x059a, B:138:0x05a0, B:143:0x05b2, B:146:0x05cc), top: B:170:0x0544 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0592 A[Catch: Exception -> 0x0568, JSONException -> 0x056b, TryCatch #6 {JSONException -> 0x056b, Exception -> 0x0568, blocks: (B:120:0x0544, B:122:0x054f, B:124:0x0560, B:129:0x056e, B:130:0x0576, B:132:0x057c, B:134:0x0592, B:136:0x059a, B:138:0x05a0, B:143:0x05b2, B:146:0x05cc), top: B:170:0x0544 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x059a A[Catch: Exception -> 0x0568, JSONException -> 0x056b, TryCatch #6 {JSONException -> 0x056b, Exception -> 0x0568, blocks: (B:120:0x0544, B:122:0x054f, B:124:0x0560, B:129:0x056e, B:130:0x0576, B:132:0x057c, B:134:0x0592, B:136:0x059a, B:138:0x05a0, B:143:0x05b2, B:146:0x05cc), top: B:170:0x0544 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x059e  */
    /* JADX WARN: Code duplicated, block: B:141:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:142:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:145:0x05ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0600  */
    /* JADX WARN: Code duplicated, block: B:153:0x062c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0638  */
    /* JADX WARN: Code duplicated, block: B:156:0x0687  */
    /* JADX WARN: Code duplicated, block: B:158:0x0696 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x042a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x05e0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0412 A[LOOP:17: B:85:0x0410->B:86:0x0412, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0430  */
    /* JADX WARN: Code duplicated, block: B:92:0x0432  */
    /* JADX WARN: Code duplicated, block: B:95:0x043a A[Catch: JSONException -> 0x0465, TryCatch #1 {JSONException -> 0x0465, blocks: (B:89:0x042a, B:93:0x0434, B:95:0x043a, B:97:0x045d, B:100:0x0468, B:102:0x0489, B:103:0x0491, B:105:0x04b6, B:106:0x04be, B:107:0x04ca, B:109:0x04d0, B:111:0x04e1, B:112:0x04ed, B:114:0x050e, B:115:0x0516), top: B:164:0x042a }] */
    /* JADX WARN: Code duplicated, block: B:97:0x045d A[Catch: JSONException -> 0x0465, LOOP:22: B:96:0x045b->B:97:0x045d, LOOP_END, TryCatch #1 {JSONException -> 0x0465, blocks: (B:89:0x042a, B:93:0x0434, B:95:0x043a, B:97:0x045d, B:100:0x0468, B:102:0x0489, B:103:0x0491, B:105:0x04b6, B:106:0x04be, B:107:0x04ca, B:109:0x04d0, B:111:0x04e1, B:112:0x04ed, B:114:0x050e, B:115:0x0516), top: B:164:0x042a }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static String f(JSONObject jSONObject, SharedPreferences.Editor editor, boolean z, boolean z2) throws JSONException {
        String str;
        String str2;
        String str3;
        StringBuilder sb;
        int length;
        int i;
        StringBuilder sb2;
        int length2;
        StringBuilder sb3;
        int length3;
        JSONArray jSONArray;
        StringBuilder sb4;
        int length4;
        int i2;
        StringBuilder sb5;
        int length5;
        StringBuilder sb6;
        int length6;
        int i3;
        JSONObject jSONObject2;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int length7;
        int i4;
        ArrayList arrayList;
        int i5;
        JSONObject jSONObject3;
        int i6;
        String str9;
        String string;
        int i7;
        JSONObject jSONObject4;
        String str10 = "purposeID";
        JSONArray jSONArray2 = new JSONArray();
        String binaryString = Integer.toBinaryString(jSONObject.getInt("Version"));
        StringBuilder sb7 = new StringBuilder();
        for (int length8 = 6 - binaryString.length(); length8 > 0; length8--) {
            sb7.append('0');
        }
        sb7.append(binaryString);
        jSONArray2.put(sb7.toString());
        String binaryString2 = Long.toBinaryString(((Date) jSONObject.get("Created")).getTime() / 100);
        StringBuilder sb8 = new StringBuilder();
        for (int length9 = 36 - binaryString2.length(); length9 > 0; length9--) {
            sb8.append('0');
        }
        sb8.append(binaryString2);
        jSONArray2.put(sb8.toString());
        String binaryString3 = Long.toBinaryString(((Date) jSONObject.get("LastUpdated")).getTime() / 100);
        StringBuilder sb9 = new StringBuilder();
        for (int length10 = 36 - binaryString3.length(); length10 > 0; length10--) {
            sb9.append('0');
        }
        sb9.append(binaryString3);
        jSONArray2.put(sb9.toString());
        String binaryString4 = Integer.toBinaryString(jSONObject.getInt("CmpId"));
        StringBuilder sb10 = new StringBuilder();
        for (int length11 = 12 - binaryString4.length(); length11 > 0; length11--) {
            sb10.append('0');
        }
        sb10.append(binaryString4);
        jSONArray2.put(sb10.toString());
        String binaryString5 = Integer.toBinaryString(jSONObject.getInt("CmpVersion"));
        StringBuilder sb11 = new StringBuilder();
        for (int length12 = 12 - binaryString5.length(); length12 > 0; length12--) {
            sb11.append('0');
        }
        sb11.append(binaryString5);
        jSONArray2.put(sb11.toString());
        String binaryString6 = Integer.toBinaryString(jSONObject.getInt("ConsentScreen"));
        StringBuilder sb12 = new StringBuilder();
        for (int length13 = 6 - binaryString6.length(); length13 > 0; length13--) {
            sb12.append('0');
        }
        sb12.append(binaryString6);
        jSONArray2.put(sb12.toString());
        jSONArray2.put(l(jSONObject.getString("ConsentLanguage")));
        String binaryString7 = Integer.toBinaryString(jSONObject.getInt("VendorListVersion"));
        StringBuilder sb13 = new StringBuilder();
        for (int length14 = 12 - binaryString7.length(); length14 > 0; length14--) {
            sb13.append('0');
        }
        sb13.append(binaryString7);
        jSONArray2.put(sb13.toString());
        String str11 = "TcfPolicyVersion";
        String binaryString8 = Integer.toBinaryString(jSONObject.getInt("TcfPolicyVersion"));
        StringBuilder sb14 = new StringBuilder();
        for (int length15 = 6 - binaryString8.length(); length15 > 0; length15--) {
            sb14.append('0');
        }
        sb14.append(binaryString8);
        jSONArray2.put(sb14.toString());
        String binaryString9 = Integer.toBinaryString(jSONObject.getInt("IsServiceSpecific"));
        StringBuilder sb15 = new StringBuilder();
        for (int length16 = 1 - binaryString9.length(); length16 > 0; length16--) {
            sb15.append('0');
        }
        sb15.append(binaryString9);
        jSONArray2.put(sb15.toString());
        String str12 = "UseNonStandardStacks";
        String binaryString10 = Integer.toBinaryString(jSONObject.getInt("UseNonStandardStacks"));
        StringBuilder sb16 = new StringBuilder();
        for (int length17 = 1 - binaryString10.length(); length17 > 0; length17--) {
            sb16.append('0');
        }
        sb16.append(binaryString10);
        jSONArray2.put(sb16.toString());
        String strE = e(jSONObject.getJSONArray("SpecialFeatureOptins"), 12);
        jSONArray2.put(strE);
        String strE2 = e(jSONObject.getJSONArray("PurposesConsent"), 24);
        jSONArray2.put(strE2);
        String strE3 = e(jSONObject.getJSONArray("PurposesLITransparency"), 24);
        jSONArray2.put(strE3);
        String str13 = "PurposeOneTreatment";
        String binaryString11 = Integer.toBinaryString(jSONObject.getInt("PurposeOneTreatment"));
        StringBuilder sb17 = new StringBuilder();
        int length18 = 1 - binaryString11.length();
        while (length18 > 0) {
            sb17.append('0');
            length18--;
            str13 = str13;
        }
        String str14 = str13;
        sb17.append(binaryString11);
        jSONArray2.put(sb17.toString());
        jSONArray2.put(l(jSONObject.getString("PublisherCC")));
        int iA = a(jSONObject.getJSONArray("VendorConsents"));
        Integer numValueOf = Integer.valueOf(iA);
        String binaryString12 = Integer.toBinaryString(iA);
        StringBuilder sb18 = new StringBuilder();
        int length19 = 16 - binaryString12.length();
        while (length19 > 0) {
            sb18.append('0');
            length19--;
            strE2 = strE2;
        }
        String str15 = strE2;
        sb18.append(binaryString12);
        jSONArray2.put(sb18.toString());
        int i8 = 0;
        String binaryString13 = Integer.toBinaryString(0);
        StringBuilder sb19 = new StringBuilder();
        int length20 = 1 - binaryString13.length();
        while (length20 > 0) {
            sb19.append('0');
            length20--;
            i8 = i8;
        }
        int i9 = i8;
        sb19.append(binaryString13);
        jSONArray2.put(sb19.toString());
        String strE4 = e(jSONObject.getJSONArray("VendorConsents"), numValueOf);
        jSONArray2.put(strE4);
        int iA2 = a(jSONObject.getJSONArray("VendorLegitimateInterest"));
        Integer numValueOf2 = Integer.valueOf(iA2);
        String binaryString14 = Integer.toBinaryString(iA2);
        StringBuilder sb20 = new StringBuilder();
        int length21 = 16 - binaryString14.length();
        while (length21 > 0) {
            sb20.append('0');
            length21--;
            strE4 = strE4;
        }
        String str16 = strE4;
        sb20.append(binaryString14);
        jSONArray2.put(sb20.toString());
        String binaryString15 = Integer.toBinaryString(i9);
        StringBuilder sb21 = new StringBuilder();
        for (int length22 = 1 - binaryString15.length(); length22 > 0; length22--) {
            sb21.append('0');
        }
        sb21.append(binaryString15);
        jSONArray2.put(sb21.toString());
        String strE5 = e(jSONObject.getJSONArray("VendorLegitimateInterest"), numValueOf2);
        jSONArray2.put(strE5);
        JSONObject jSONObject5 = jSONObject.getJSONObject("PublisherRestrictions");
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        try {
            int length23 = jSONObject5.length();
            str3 = strE;
            int i10 = i9;
            while (i10 < length23) {
                int i11 = length23;
                try {
                    String string2 = jSONObject5.names().getString(i10);
                    int i12 = i10;
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("purposeID", string2);
                    str2 = str12;
                    str = str11;
                    try {
                        jSONObject6.put("0", new JSONArray());
                        jSONObject6.put("1", new JSONArray());
                        jSONObject6.put("2", new JSONArray());
                        JSONObject jSONObject7 = (JSONObject) jSONObject5.get(string2);
                        int i13 = i9;
                        while (i13 < jSONObject7.length()) {
                            String string3 = jSONObject7.names().getString(i13);
                            jSONObject6.getJSONArray(jSONObject7.getString(string3)).put(Integer.valueOf(string3));
                            i13++;
                            jSONObject5 = jSONObject5;
                        }
                        jSONArray4.put(jSONObject6);
                        i10 = i12 + 1;
                        length23 = i11;
                        str12 = str2;
                        str11 = str;
                        jSONObject5 = jSONObject5;
                    } catch (JSONException e) {
                        e = e;
                        b0.a(e, new StringBuilder("error while organizePublisherRestrictions : "), 6, "TCF2Encoder");
                        String binaryString16 = Integer.toBinaryString(jSONArray3.length());
                        sb = new StringBuilder();
                        for (length = 12 - binaryString16.length(); length > 0; length--) {
                            sb.append('0');
                        }
                        sb.append(binaryString16);
                        jSONArray2.put(sb.toString());
                        if (jSONArray3.length() > 0) {
                            try {
                                if (jSONArray3.length() != 0) {
                                    for (i = i9; i < jSONArray3.length(); i++) {
                                        JSONObject jSONObject8 = jSONArray3.getJSONObject(i);
                                        String binaryString17 = Integer.toBinaryString(Integer.valueOf(jSONObject8.getString(str10)).intValue());
                                        sb2 = new StringBuilder();
                                        for (length2 = 6 - binaryString17.length(); length2 > 0; length2--) {
                                            sb2.append('0');
                                        }
                                        sb2.append(binaryString17);
                                        jSONArray2.put(sb2.toString());
                                        String binaryString18 = Integer.toBinaryString(jSONObject8.getInt("restrictionType"));
                                        sb3 = new StringBuilder();
                                        for (length3 = 2 - binaryString18.length(); length3 > 0; length3--) {
                                            sb3.append('0');
                                        }
                                        sb3.append(binaryString18);
                                        jSONArray2.put(sb3.toString());
                                        jSONArray = jSONObject8.getJSONArray("vendors");
                                        String binaryString19 = Integer.toBinaryString(jSONArray.length());
                                        sb4 = new StringBuilder();
                                        for (length4 = 12 - binaryString19.length(); length4 > 0; length4--) {
                                            sb4.append('0');
                                        }
                                        sb4.append(binaryString19);
                                        jSONArray2.put(sb4.toString());
                                        i2 = i9;
                                        while (i2 < jSONArray.length()) {
                                            String binaryString20 = Integer.toBinaryString(i9);
                                            sb5 = new StringBuilder();
                                            length5 = 1 - binaryString20.length();
                                            while (length5 > 0) {
                                                sb5.append('0');
                                                length5--;
                                                str10 = str10;
                                            }
                                            String str17 = str10;
                                            sb5.append(binaryString20);
                                            jSONArray2.put(sb5.toString());
                                            String binaryString21 = Integer.toBinaryString(jSONArray.getInt(i2));
                                            sb6 = new StringBuilder();
                                            for (length6 = 16 - binaryString21.length(); length6 > 0; length6--) {
                                                sb6.append('0');
                                            }
                                            sb6.append(binaryString21);
                                            jSONArray2.put(sb6.toString());
                                            i2++;
                                            str10 = str17;
                                        }
                                    }
                                }
                            } catch (JSONException e2) {
                                b0.a(e2, new StringBuilder("error while encodePublisherRestrictionsWithData : "), 6, "TCF2Encoder");
                            }
                        }
                        i3 = jSONObject.getInt("maxVendorIDFromVendorList");
                        jSONObject2 = jSONObject.getJSONObject("PublisherRestrictions");
                        j(editor);
                        length7 = jSONObject2.length();
                        i4 = i9;
                        while (i4 < length7) {
                            String string4 = jSONObject2.names().getString(i4);
                            arrayList = new ArrayList();
                            for (i5 = i9; i5 < i3; i5++) {
                                arrayList.add("_");
                            }
                            jSONObject3 = (JSONObject) jSONObject2.get(string4);
                            i6 = i9;
                            while (i6 < jSONObject3.length()) {
                                String string5 = jSONObject3.names().getString(i6);
                                int i14 = i3;
                                string = jSONObject3.getString(string5);
                                i7 = Integer.parseInt(string5) - 1;
                                if (i7 >= 0) {
                                    jSONObject4 = jSONObject2;
                                    if (i7 < arrayList.size()) {
                                        arrayList.set(i7, string);
                                    }
                                } else {
                                    jSONObject4 = jSONObject2;
                                }
                                i6++;
                                i3 = i14;
                                jSONObject2 = jSONObject4;
                            }
                            int i15 = i3;
                            JSONObject jSONObject9 = jSONObject2;
                            if (z) {
                                str9 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                            } else {
                                str9 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                            }
                            String strJoin = TextUtils.join("", arrayList);
                            editor.putString(str9 + string4, strJoin);
                            if (!z) {
                            }
                            i4++;
                            i3 = i15;
                            jSONObject2 = jSONObject9;
                        }
                        if (z) {
                            editor.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
                            editor.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
                            editor.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
                            editor.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt(str));
                            if (c) {
                                editor.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS, jSONObject.getInt(str2));
                            } else {
                                editor.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS, jSONObject.getInt(str2));
                            }
                            str8 = str3;
                            editor.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str8);
                            str6 = str15;
                            editor.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str6);
                            editor.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str6);
                            str4 = strE3;
                            editor.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str4);
                            editor.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str4);
                            editor.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt(str14));
                            editor.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
                            str7 = str16;
                            editor.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str7);
                            str5 = strE5;
                            editor.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str5);
                        } else {
                            str4 = strE3;
                            str5 = strE5;
                            str6 = str15;
                            str7 = str16;
                            str8 = str3;
                            k(jSONObject, editor, str8, str6, str4, str7, str5);
                        }
                        if (z) {
                            k(jSONObject, editor, str8, str6, str4, str7, str5);
                        }
                        return d(JSONArrayInstrumentation.toString(jSONArray2).replace(MyPlansAnalytics.COMMA_SEPARATOR, "").replace("\"", "").replace(EADetailsManagerImpl.OPENING_TOKEN, "").replace(EADetailsManagerImpl.CLOSING_TOKEN, ""));
                    }
                } catch (JSONException e3) {
                    e = e3;
                    str = str11;
                    str2 = str12;
                    b0.a(e, new StringBuilder("error while organizePublisherRestrictions : "), 6, "TCF2Encoder");
                    String binaryString110 = Integer.toBinaryString(jSONArray3.length());
                    sb = new StringBuilder();
                    while (length > 0) {
                        sb.append('0');
                    }
                    sb.append(binaryString110);
                    jSONArray2.put(sb.toString());
                    if (jSONArray3.length() > 0) {
                        if (jSONArray3.length() != 0) {
                            while (i < jSONArray3.length()) {
                                JSONObject jSONObject10 = jSONArray3.getJSONObject(i);
                                String binaryString111 = Integer.toBinaryString(Integer.valueOf(jSONObject10.getString(str10)).intValue());
                                sb2 = new StringBuilder();
                                while (length2 > 0) {
                                    sb2.append('0');
                                }
                                sb2.append(binaryString111);
                                jSONArray2.put(sb2.toString());
                                String binaryString112 = Integer.toBinaryString(jSONObject10.getInt("restrictionType"));
                                sb3 = new StringBuilder();
                                while (length3 > 0) {
                                    sb3.append('0');
                                }
                                sb3.append(binaryString112);
                                jSONArray2.put(sb3.toString());
                                jSONArray = jSONObject10.getJSONArray("vendors");
                                String binaryString113 = Integer.toBinaryString(jSONArray.length());
                                sb4 = new StringBuilder();
                                while (length4 > 0) {
                                    sb4.append('0');
                                }
                                sb4.append(binaryString113);
                                jSONArray2.put(sb4.toString());
                                i2 = i9;
                                while (i2 < jSONArray.length()) {
                                    String binaryString22 = Integer.toBinaryString(i9);
                                    sb5 = new StringBuilder();
                                    length5 = 1 - binaryString22.length();
                                    while (length5 > 0) {
                                        sb5.append('0');
                                        length5--;
                                        str10 = str10;
                                    }
                                    String str18 = str10;
                                    sb5.append(binaryString22);
                                    jSONArray2.put(sb5.toString());
                                    String binaryString23 = Integer.toBinaryString(jSONArray.getInt(i2));
                                    sb6 = new StringBuilder();
                                    while (length6 > 0) {
                                        sb6.append('0');
                                    }
                                    sb6.append(binaryString23);
                                    jSONArray2.put(sb6.toString());
                                    i2++;
                                    str10 = str18;
                                }
                            }
                        }
                    }
                    i3 = jSONObject.getInt("maxVendorIDFromVendorList");
                    jSONObject2 = jSONObject.getJSONObject("PublisherRestrictions");
                    j(editor);
                    length7 = jSONObject2.length();
                    i4 = i9;
                    while (i4 < length7) {
                        String string6 = jSONObject2.names().getString(i4);
                        arrayList = new ArrayList();
                        while (i5 < i3) {
                            arrayList.add("_");
                        }
                        jSONObject3 = (JSONObject) jSONObject2.get(string6);
                        i6 = i9;
                        while (i6 < jSONObject3.length()) {
                            String string7 = jSONObject3.names().getString(i6);
                            int i16 = i3;
                            string = jSONObject3.getString(string7);
                            i7 = Integer.parseInt(string7) - 1;
                            if (i7 >= 0) {
                                jSONObject4 = jSONObject2;
                                if (i7 < arrayList.size()) {
                                    arrayList.set(i7, string);
                                }
                            } else {
                                jSONObject4 = jSONObject2;
                            }
                            i6++;
                            i3 = i16;
                            jSONObject2 = jSONObject4;
                        }
                        int i17 = i3;
                        JSONObject jSONObject11 = jSONObject2;
                        if (z) {
                            str9 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                        } else {
                            str9 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                        }
                        String strJoin2 = TextUtils.join("", arrayList);
                        editor.putString(str9 + string6, strJoin2);
                        if (!z) {
                        }
                        i4++;
                        i3 = i17;
                        jSONObject2 = jSONObject11;
                    }
                    if (z) {
                        editor.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
                        editor.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
                        editor.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
                        editor.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt(str));
                        if (c) {
                            editor.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS, jSONObject.getInt(str2));
                        } else {
                            editor.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS, jSONObject.getInt(str2));
                        }
                        str8 = str3;
                        editor.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str8);
                        str6 = str15;
                        editor.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str6);
                        editor.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str6);
                        str4 = strE3;
                        editor.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str4);
                        editor.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str4);
                        editor.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt(str14));
                        editor.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
                        str7 = str16;
                        editor.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str7);
                        str5 = strE5;
                        editor.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str5);
                    } else {
                        str4 = strE3;
                        str5 = strE5;
                        str6 = str15;
                        str7 = str16;
                        str8 = str3;
                        k(jSONObject, editor, str8, str6, str4, str7, str5);
                    }
                    if (z) {
                        k(jSONObject, editor, str8, str6, str4, str7, str5);
                    }
                    return d(JSONArrayInstrumentation.toString(jSONArray2).replace(MyPlansAnalytics.COMMA_SEPARATOR, "").replace("\"", "").replace(EADetailsManagerImpl.OPENING_TOKEN, "").replace(EADetailsManagerImpl.CLOSING_TOKEN, ""));
                }
            }
            str = str11;
            str2 = str12;
            int i18 = i9;
            while (i18 < jSONArray4.length()) {
                JSONObject jSONObject12 = jSONArray4.getJSONObject(i18);
                String string8 = jSONObject12.getString("purposeID");
                int i19 = i9;
                while (i19 < 3) {
                    JSONArray jSONArray5 = jSONObject12.getJSONArray(String.valueOf(i19));
                    if (jSONArray5.length() > 0) {
                        JSONObject jSONObject13 = new JSONObject();
                        jSONObject13.put("purposeID", string8);
                        jSONObject13.put("restrictionType", i19);
                        jSONObject13.put("vendors", jSONArray5);
                        jSONArray3.put(jSONObject13);
                    }
                    i19++;
                    i18 = i18;
                    jSONObject12 = jSONObject12;
                }
                i18++;
            }
        } catch (JSONException e4) {
            e = e4;
            str = "TcfPolicyVersion";
            str2 = "UseNonStandardStacks";
            str3 = strE;
        }
        String binaryString114 = Integer.toBinaryString(jSONArray3.length());
        sb = new StringBuilder();
        while (length > 0) {
            sb.append('0');
        }
        sb.append(binaryString114);
        jSONArray2.put(sb.toString());
        if (jSONArray3.length() > 0) {
            if (jSONArray3.length() != 0) {
                while (i < jSONArray3.length()) {
                    JSONObject jSONObject14 = jSONArray3.getJSONObject(i);
                    String binaryString115 = Integer.toBinaryString(Integer.valueOf(jSONObject14.getString(str10)).intValue());
                    sb2 = new StringBuilder();
                    while (length2 > 0) {
                        sb2.append('0');
                    }
                    sb2.append(binaryString115);
                    jSONArray2.put(sb2.toString());
                    String binaryString116 = Integer.toBinaryString(jSONObject14.getInt("restrictionType"));
                    sb3 = new StringBuilder();
                    while (length3 > 0) {
                        sb3.append('0');
                    }
                    sb3.append(binaryString116);
                    jSONArray2.put(sb3.toString());
                    jSONArray = jSONObject14.getJSONArray("vendors");
                    String binaryString117 = Integer.toBinaryString(jSONArray.length());
                    sb4 = new StringBuilder();
                    while (length4 > 0) {
                        sb4.append('0');
                    }
                    sb4.append(binaryString117);
                    jSONArray2.put(sb4.toString());
                    i2 = i9;
                    while (i2 < jSONArray.length()) {
                        String binaryString24 = Integer.toBinaryString(i9);
                        sb5 = new StringBuilder();
                        length5 = 1 - binaryString24.length();
                        while (length5 > 0) {
                            sb5.append('0');
                            length5--;
                            str10 = str10;
                        }
                        String str19 = str10;
                        sb5.append(binaryString24);
                        jSONArray2.put(sb5.toString());
                        String binaryString25 = Integer.toBinaryString(jSONArray.getInt(i2));
                        sb6 = new StringBuilder();
                        while (length6 > 0) {
                            sb6.append('0');
                        }
                        sb6.append(binaryString25);
                        jSONArray2.put(sb6.toString());
                        i2++;
                        str10 = str19;
                    }
                }
            }
        }
        i3 = jSONObject.getInt("maxVendorIDFromVendorList");
        jSONObject2 = jSONObject.getJSONObject("PublisherRestrictions");
        try {
            j(editor);
            length7 = jSONObject2.length();
            i4 = i9;
            while (i4 < length7) {
                String string9 = jSONObject2.names().getString(i4);
                arrayList = new ArrayList();
                while (i5 < i3) {
                    arrayList.add("_");
                }
                jSONObject3 = (JSONObject) jSONObject2.get(string9);
                i6 = i9;
                while (i6 < jSONObject3.length()) {
                    String string10 = jSONObject3.names().getString(i6);
                    int i110 = i3;
                    string = jSONObject3.getString(string10);
                    i7 = Integer.parseInt(string10) - 1;
                    if (i7 >= 0) {
                        jSONObject4 = jSONObject2;
                        if (i7 < arrayList.size()) {
                            arrayList.set(i7, string);
                        }
                    } else {
                        jSONObject4 = jSONObject2;
                    }
                    i6++;
                    i3 = i110;
                    jSONObject2 = jSONObject4;
                }
                int i111 = i3;
                JSONObject jSONObject15 = jSONObject2;
                if (z) {
                    str9 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                } else {
                    str9 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                }
                String strJoin3 = TextUtils.join("", arrayList);
                editor.putString(str9 + string9, strJoin3);
                if (!z && z2) {
                    editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + string9, strJoin3);
                }
                i4++;
                i3 = i111;
                jSONObject2 = jSONObject15;
            }
        } catch (JSONException e5) {
            b0.a(e5, new StringBuilder("error while write_IABTCF_PublisherRestrictions_toDisk : "), 6, "TCF2Encoder");
        } catch (Exception e6) {
            OTLogger.a("error while write_IABTCF_PublisherRestrictions_toDisk ex: ", 4, e6.toString());
        }
        if (z) {
            editor.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
            editor.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
            editor.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
            editor.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt(str));
            if (c) {
                editor.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS, jSONObject.getInt(str2));
            } else {
                editor.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS, jSONObject.getInt(str2));
            }
            str8 = str3;
            editor.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str8);
            str6 = str15;
            editor.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str6);
            editor.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str6);
            str4 = strE3;
            editor.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str4);
            editor.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str4);
            editor.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt(str14));
            editor.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
            str7 = str16;
            editor.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str7);
            str5 = strE5;
            editor.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str5);
        } else {
            str4 = strE3;
            str5 = strE5;
            str6 = str15;
            str7 = str16;
            str8 = str3;
            k(jSONObject, editor, str8, str6, str4, str7, str5);
        }
        if (z && z2) {
            k(jSONObject, editor, str8, str6, str4, str7, str5);
        }
        return d(JSONArrayInstrumentation.toString(jSONArray2).replace(MyPlansAnalytics.COMMA_SEPARATOR, "").replace("\"", "").replace(EADetailsManagerImpl.OPENING_TOKEN, "").replace(EADetailsManagerImpl.CLOSING_TOKEN, ""));
    }

    public static JSONObject g(Context context, SharedPreferences sharedPreferences) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new com.onetrust.otpublishers.headless.gpp.c(context).b;
        if (!map.keySet().isEmpty()) {
            for (String str : map.keySet()) {
                if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && (str.startsWith("IABGPP_TCFEU2_") || str.equals(OTGppKeys.IAB_GPP_TCFEU2_STRING))) {
                    Integer num = (Integer) map.get(str);
                    if (Objects.equals(num, 10)) {
                        jSONObject.put(str, sharedPreferences.getInt(str, -1));
                    } else if (Objects.equals(num, 30)) {
                        jSONObject.put(str, sharedPreferences.getString(str, ""));
                    }
                }
            }
        }
        return jSONObject;
    }

    public static void h(Context context) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        String strReplace = "";
        for (String str : b) {
            if (str.endsWith(".int")) {
                strReplace = str.replace(".int", "");
            } else if (str.endsWith(".string")) {
                strReplace = str.replace(".string", "");
            }
            editorEdit.remove(strReplace);
        }
        editorEdit.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS);
        editorEdit.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b9 A[Catch: JSONException -> 0x010e, TryCatch #0 {JSONException -> 0x010e, blocks: (B:3:0x0006, B:4:0x000c, B:7:0x0014, B:10:0x0024, B:11:0x0037, B:13:0x003d, B:17:0x0050, B:16:0x004c, B:18:0x005a, B:22:0x007b, B:24:0x0086, B:26:0x009a, B:36:0x00ea, B:42:0x00f5, B:44:0x00fd, B:46:0x0106, B:45:0x0102, B:23:0x0081, B:28:0x00b9, B:30:0x00bd, B:32:0x00c8, B:34:0x00dc, B:31:0x00c3), top: B:51:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd A[Catch: JSONException -> 0x010e, TryCatch #0 {JSONException -> 0x010e, blocks: (B:3:0x0006, B:4:0x000c, B:7:0x0014, B:10:0x0024, B:11:0x0037, B:13:0x003d, B:17:0x0050, B:16:0x004c, B:18:0x005a, B:22:0x007b, B:24:0x0086, B:26:0x009a, B:36:0x00ea, B:42:0x00f5, B:44:0x00fd, B:46:0x0106, B:45:0x0102, B:23:0x0081, B:28:0x00b9, B:30:0x00bd, B:32:0x00c8, B:34:0x00dc, B:31:0x00c3), top: B:51:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3 A[Catch: JSONException -> 0x010e, TryCatch #0 {JSONException -> 0x010e, blocks: (B:3:0x0006, B:4:0x000c, B:7:0x0014, B:10:0x0024, B:11:0x0037, B:13:0x003d, B:17:0x0050, B:16:0x004c, B:18:0x005a, B:22:0x007b, B:24:0x0086, B:26:0x009a, B:36:0x00ea, B:42:0x00f5, B:44:0x00fd, B:46:0x0106, B:45:0x0102, B:23:0x0081, B:28:0x00b9, B:30:0x00bd, B:32:0x00c8, B:34:0x00dc, B:31:0x00c3), top: B:51:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00dc A[Catch: JSONException -> 0x010e, TryCatch #0 {JSONException -> 0x010e, blocks: (B:3:0x0006, B:4:0x000c, B:7:0x0014, B:10:0x0024, B:11:0x0037, B:13:0x003d, B:17:0x0050, B:16:0x004c, B:18:0x005a, B:22:0x007b, B:24:0x0086, B:26:0x009a, B:36:0x00ea, B:42:0x00f5, B:44:0x00fd, B:46:0x0106, B:45:0x0102, B:23:0x0081, B:28:0x00b9, B:30:0x00bd, B:32:0x00c8, B:34:0x00dc, B:31:0x00c3), top: B:51:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    public static void i(Context context, JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Preferences.b bVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        try {
            for (String str : b) {
                if (str.endsWith(".int")) {
                    String strReplace = str.replace(".int", "");
                    jSONObject.put(strReplace.replace("IABTCF_", "IABGPP_TCFEU2_"), bVar.a.getInt(strReplace, -1));
                } else if (str.endsWith(".string")) {
                    String strReplace2 = str.replace(".string", "");
                    jSONObject.put(OTIABTCFKeys.IABTCF_TCSTRING.equals(strReplace2) ? OTGppKeys.IAB_GPP_TCFEU2_STRING : strReplace2.replace("IABTCF_", "IABGPP_TCFEU2_"), bVar.a.getString(strReplace2, ""));
                }
            }
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
            sharedPreferences.edit().putString("OT_GPP_DATA_BACKUP", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("copyDataFromTCFKeys failed : "), 6, "TCF2Encoder");
        }
    }

    public static void j(SharedPreferences.Editor editor) {
        editor.remove("IABTCF_PublisherRestrictions1");
        editor.remove("IABTCF_PublisherRestrictions2");
        editor.remove("IABTCF_PublisherRestrictions3");
        editor.remove("IABTCF_PublisherRestrictions4");
        editor.remove("IABTCF_PublisherRestrictions5");
        editor.remove("IABTCF_PublisherRestrictions6");
        editor.remove("IABTCF_PublisherRestrictions7");
        editor.remove("IABTCF_PublisherRestrictions8");
        editor.remove("IABTCF_PublisherRestrictions9");
        editor.remove("IABTCF_PublisherRestrictions10");
        editor.remove("IABTCF_PublisherRestrictions11");
        editor.apply();
    }

    public static void k(JSONObject jSONObject, SharedPreferences.Editor editor, String str, String str2, String str3, String str4, String str5) {
        editor.putInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKID, jSONObject.getInt("CmpId"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
        editor.putInt(OTIABTCFKeys.IABTCF_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
        if (c) {
            editor.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, jSONObject.getInt("UseNonStandardStacks"));
        } else {
            editor.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, jSONObject.getInt("UseNonStandardStacks"));
        }
        editor.putString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, str);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, str3);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, str3);
        editor.putInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, jSONObject.getString("PublisherCC"));
        editor.putString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, str4);
        editor.putString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, str5);
    }

    public static String l(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"));
        for (int i = 0; i < upperCase.length(); i++) {
            String binaryString = Integer.toBinaryString(arrayList.indexOf(String.valueOf(upperCase.charAt(i))));
            StringBuilder sb2 = new StringBuilder();
            for (int length = 6 - binaryString.length(); length > 0; length--) {
                sb2.append('0');
            }
            sb2.append(binaryString);
            sb.append(sb2.toString());
        }
        return sb.toString();
    }

    public static String m(JSONObject jSONObject, SharedPreferences.Editor editor, boolean z, boolean z2) throws JSONException {
        String str;
        String str2;
        JSONArray jSONArray = new JSONArray();
        String binaryString = Integer.toBinaryString(3);
        StringBuilder sb = new StringBuilder();
        for (int length = 3 - binaryString.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(binaryString);
        jSONArray.put(sb.toString());
        jSONArray.put(e(jSONObject.getJSONArray("PurposesConsent"), 24));
        jSONArray.put(e(jSONObject.getJSONArray("PurposesLITransparency"), 24));
        int i = jSONObject.getInt("NumCustomPurposes");
        String binaryString2 = Integer.toBinaryString(i);
        StringBuilder sb2 = new StringBuilder();
        for (int length2 = 6 - binaryString2.length(); length2 > 0; length2--) {
            sb2.append('0');
        }
        sb2.append(binaryString2);
        jSONArray.put(sb2.toString());
        if (z) {
            str2 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
            str = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
        } else {
            str = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
            str2 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
        }
        if (i > 0) {
            jSONArray.put(e(jSONObject.getJSONArray("CustomPurposesConsent"), Integer.valueOf(i)));
            editor.putString(str2, jSONArray.getString(jSONArray.length() - 1));
            if (z && z2) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, jSONArray.getString(jSONArray.length() - 1));
            }
            jSONArray.put(e(jSONObject.getJSONArray("CustomPurposesLITransparency"), Integer.valueOf(i)));
            editor.putString(str, jSONArray.getString(jSONArray.length() - 1));
            if (z && z2) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, jSONArray.getString(jSONArray.length() - 1));
            }
        } else {
            editor.putString(str2, "");
            editor.putString(str, "");
            if (z && z2) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, "");
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, "");
            }
        }
        return d(JSONArrayInstrumentation.toString(jSONArray).replace(MyPlansAnalytics.COMMA_SEPARATOR, "").replace("\"", "").replace(EADetailsManagerImpl.OPENING_TOKEN, "").replace(EADetailsManagerImpl.CLOSING_TOKEN, ""));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0061  */
    /* JADX WARN: Code duplicated, block: B:12:0x0065  */
    /* JADX WARN: Code duplicated, block: B:13:0x006b  */
    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    public static JSONObject n(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        JSONObject jSONObject = new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (!z) {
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
        } else if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        try {
            if (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
                return g(context, defaultSharedPreferences);
            }
            for (String str : b) {
                if (str.endsWith(".int")) {
                    String strReplace = str.replace(".int", "");
                    jSONObject.put(strReplace, defaultSharedPreferences.getInt(strReplace, -1));
                } else if (str.endsWith(".string")) {
                    String strReplace2 = str.replace(".string", "");
                    jSONObject.put(strReplace2, defaultSharedPreferences.getString(strReplace2, ""));
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while getting all string : "), 6, "TCF2Encoder");
            return jSONObject;
        }
    }

    public static void o(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = new com.onetrust.otpublishers.headless.Internal.Preferences.b(context);
        bVar.a(bVar.a.getInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, -1), OTGppKeys.IAB_GPP_GDPRAPPLIES);
        bVar.a(bVar.a.getInt(OTIABTCFKeys.IABTCF_CMPSDKID, -1), OTGppKeys.IAB_GPP_CMPSDKID);
        bVar.a(bVar.a.getInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, -1), OTGppKeys.IAB_GPP_CMPSDKVERSION);
        bVar.a(bVar.a.getInt(OTIABTCFKeys.IABTCF_POLICYVERSION, -1), OTGppKeys.IAB_GPP_POLICYVERSION);
        if (c) {
            bVar.a(bVar.a.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, -1), OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS);
        } else {
            bVar.a(bVar.a.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, -1), OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS);
        }
        bVar.d(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, bVar.a.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, ""));
        bVar.d(OTGppKeys.IAB_GPP_TCFEU2_STRING, bVar.a.getString(OTIABTCFKeys.IABTCF_TCSTRING, ""));
        bVar.d(OTGppKeys.IAB_GPP_PURPOSECONSENTS, bVar.a.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, ""));
        bVar.d(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, bVar.a.getString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, ""));
        bVar.d(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, bVar.a.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, ""));
        bVar.d(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, bVar.a.getString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, ""));
        bVar.a(bVar.a.getInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, -1), OTGppKeys.IAB_GPP_PURPOSEONETREATMENT);
        bVar.d(OTGppKeys.IAB_GPP_PUBLISHERCC, bVar.a.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, ""));
        bVar.d(OTGppKeys.IAB_GPP_VENDORCONSENTS, bVar.a.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, ""));
        bVar.d(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, bVar.a.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, ""));
        for (int i = 1; i <= 10; i++) {
            String str = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + i;
            if (bVar.a.contains(str)) {
                bVar.d(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS + i, bVar.a.getString(str, ""));
            }
        }
    }
}
