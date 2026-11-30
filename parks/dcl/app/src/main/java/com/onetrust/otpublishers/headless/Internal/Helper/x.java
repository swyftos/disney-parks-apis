package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Base64;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class x {
    public static x a;
    public static ArrayList<String> b;
    public static boolean c;

    public static synchronized x a(boolean z) {
        try {
            if (a == null) {
                c = z;
                a = new x();
                ArrayList<String> arrayList = new ArrayList<>(Arrays.asList("IABTCF_CmpSdkID.int", "IABTCF_CmpSdkVersion.int", "IABTCF_PolicyVersion.int", "IABTCF_gdprApplies.int", "IABTCF_PublisherCC.string", "IABTCF_PurposeOneTreatment.int", "IABTCF_TCString.string", "IABTCF_VendorConsents.string", "IABTCF_VendorLegitimateInterests.string", "IABTCF_PurposeConsents.string", "IABTCF_PurposeLegitimateInterests.string", "IABTCF_SpecialFeaturesOptIns.string", "IABTCF_PublisherConsent.string", "IABTCF_PublisherLegitimateInterests.string", "IABTCF_PublisherCustomPurposesConsents.string", "IABTCF_PublisherCustomPurposesLegitimateInterests.string", "IABTCF_PublisherRestrictions1.string", "IABTCF_PublisherRestrictions2.string", "IABTCF_PublisherRestrictions3.string", "IABTCF_PublisherRestrictions4.string", "IABTCF_PublisherRestrictions5.string", "IABTCF_PublisherRestrictions6.string", "IABTCF_PublisherRestrictions7.string", "IABTCF_PublisherRestrictions8.string", "IABTCF_PublisherRestrictions9.string", "IABTCF_PublisherRestrictions10.string"));
                b = arrayList;
                arrayList.add(c ? "IABTCF_UseNonStandardTexts.int" : "IABTCF_UseNonStandardStacks.int");
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static String a(Integer num, Integer num2) {
        String binaryString = Integer.toBinaryString(num.intValue());
        StringBuilder sb = new StringBuilder();
        for (int iIntValue = num2.intValue() - binaryString.length(); iIntValue > 0; iIntValue--) {
            sb.append('0');
        }
        sb.append(binaryString);
        return sb.toString();
    }

    public static String a(String str) {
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

    public static void a(SharedPreferences.Editor editor) {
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
        editor.apply();
    }

    public static void a(JSONObject jSONObject, SharedPreferences.Editor editor, String str, String str2, String str3, String str4, String str5) {
        int i;
        String str6;
        editor.putInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKID, jSONObject.getInt("CmpId"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
        editor.putInt(OTIABTCFKeys.IABTCF_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
        if (c) {
            i = jSONObject.getInt("UseNonStandardStacks");
            str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
        } else {
            i = jSONObject.getInt("UseNonStandardStacks");
            str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
        }
        editor.putInt(str6, i);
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

    public static boolean a(JSONArray jSONArray, Integer num) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                if (jSONArray.getInt(i) == num.intValue()) {
                    return true;
                }
            } catch (JSONException e) {
                OTLogger.a(6, "TCF2Encoder", "error while getting Array Integer : " + e.getMessage());
            }
        }
        return false;
    }

    public static String b(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(Arrays.asList("A", "B", "C", "D", "E", CoreConstants.Wrapper.Type.FLUTTER, "G", "H", "I", "J", "K", BaseTLSIdentity.CERT_ATTRIBUTE_LOCALITY, "M", CoreConstants.Wrapper.Type.NONE, BaseTLSIdentity.CERT_ATTRIBUTE_ORGANIZATION, "P", "Q", CoreConstants.Wrapper.Type.REACT_NATIVE, "S", "T", CoreConstants.Wrapper.Type.UNITY, "V", "W", CoreConstants.Wrapper.Type.XAMARIN, "Y", "Z"));
        for (int i = 0; i < upperCase.length(); i++) {
            sb.append(a(Integer.valueOf(arrayList.indexOf(String.valueOf(upperCase.charAt(i)))), (Integer) 6));
        }
        return sb.toString();
    }

    public static String b(JSONArray jSONArray, Integer num) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < num.intValue()) {
            i++;
            sb.append(a(jSONArray, Integer.valueOf(i)) ? "1" : "0");
        }
        return sb.toString();
    }

    public static String b(JSONObject jSONObject, SharedPreferences.Editor editor, boolean z, boolean z2) {
        String str;
        String str2;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(a((Integer) 3, (Integer) 3));
        jSONArray.put(b(jSONObject.getJSONArray("PurposesConsent"), 24));
        jSONArray.put(b(jSONObject.getJSONArray("PurposesLITransparency"), 24));
        int i = jSONObject.getInt("NumCustomPurposes");
        jSONArray.put(a(Integer.valueOf(i), (Integer) 6));
        if (z) {
            str2 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
            str = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
        } else {
            str = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
            str2 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
        }
        if (i > 0) {
            jSONArray.put(b(jSONObject.getJSONArray("CustomPurposesConsent"), Integer.valueOf(i)));
            editor.putString(str2, jSONArray.getString(jSONArray.length() - 1));
            if (z && z2) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, jSONArray.getString(jSONArray.length() - 1));
            }
            jSONArray.put(b(jSONObject.getJSONArray("CustomPurposesLITransparency"), Integer.valueOf(i)));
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
        return a(JSONArrayInstrumentation.toString(jSONArray).replace(AnalyticsConstants.ANALYTICS_DELIMITER, "").replace("\"", "").replace("[", "").replace("]", ""));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025 A[PHI: r3
  0x0025: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v1 java.lang.String) binds: [B:6:0x0023, B:9:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    public void a(Context context) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        String strReplace = "";
        for (String str : b) {
            String str2 = ".int";
            if (str.endsWith(".int")) {
                strReplace = str.replace(str2, "");
            } else {
                str2 = ".string";
                if (str.endsWith(".string")) {
                    strReplace = str.replace(str2, "");
                }
            }
            editorEdit.remove(strReplace);
        }
        editorEdit.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS);
        editorEdit.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS);
        editorEdit.apply();
    }

    public JSONObject b(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        JSONObject jSONObject = new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
            z = false;
        }
        new com.onetrust.otpublishers.headless.gpp.b(context);
        if (z) {
            sharedPreferences = fVar;
        }
        try {
            if (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
                return a(context, defaultSharedPreferences);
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
            OTLogger.a(6, "TCF2Encoder", "error while getting all string : " + e.getMessage());
            return jSONObject;
        }
    }

    public String a(JSONObject jSONObject, Context context) {
        boolean z;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = null;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar = null;
        try {
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                }
                new com.onetrust.otpublishers.headless.gpp.b(context);
                if (z) {
                    sharedPreferences = fVar;
                }
                boolean z2 = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false);
                boolean zContains = defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_TCSTRING);
                String str = a(jSONObject, editorEdit, z2, zContains) + "." + b(jSONObject, editorEdit, z2, zContains);
                editorEdit.putString(z2 ? OTGppKeys.IAB_GPP_TCFEU2_STRING : OTIABTCFKeys.IABTCF_TCSTRING, str);
                if (z2 && zContains) {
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

    /* JADX WARN: Code duplicated, block: B:100:0x0413  */
    /* JADX WARN: Code duplicated, block: B:102:0x0445  */
    /* JADX WARN: Code duplicated, block: B:104:0x044f  */
    /* JADX WARN: Code duplicated, block: B:106:0x049a  */
    /* JADX WARN: Code duplicated, block: B:108:0x04aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x02a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x03da A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x039a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x02b0 A[Catch: JSONException -> 0x030f, TryCatch #8 {JSONException -> 0x030f, blocks: (B:40:0x02a0, B:44:0x02aa, B:46:0x02b0, B:47:0x02ec, B:49:0x02f2), top: B:118:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x02f2 A[Catch: JSONException -> 0x030f, TRY_LEAVE, TryCatch #8 {JSONException -> 0x030f, blocks: (B:40:0x02a0, B:44:0x02aa, B:46:0x02b0, B:47:0x02ec, B:49:0x02f2), top: B:118:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0348 A[Catch: Exception -> 0x0361, JSONException -> 0x0368, TryCatch #8 {JSONException -> 0x0368, Exception -> 0x0361, blocks: (B:56:0x033d, B:58:0x0348, B:60:0x0359, B:65:0x036f, B:66:0x0377, B:68:0x037d, B:70:0x0391, B:72:0x0397, B:78:0x03a5), top: B:124:0x033d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0359 A[Catch: Exception -> 0x0361, JSONException -> 0x0368, LOOP:3: B:59:0x0357->B:60:0x0359, LOOP_END, TryCatch #8 {JSONException -> 0x0368, Exception -> 0x0361, blocks: (B:56:0x033d, B:58:0x0348, B:60:0x0359, B:65:0x036f, B:66:0x0377, B:68:0x037d, B:70:0x0391, B:72:0x0397, B:78:0x03a5), top: B:124:0x033d }] */
    /* JADX WARN: Code duplicated, block: B:68:0x037d A[Catch: Exception -> 0x0361, JSONException -> 0x0368, TryCatch #8 {JSONException -> 0x0368, Exception -> 0x0361, blocks: (B:56:0x033d, B:58:0x0348, B:60:0x0359, B:65:0x036f, B:66:0x0377, B:68:0x037d, B:70:0x0391, B:72:0x0397, B:78:0x03a5), top: B:124:0x033d }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0391 A[Catch: Exception -> 0x0361, JSONException -> 0x0368, TryCatch #8 {JSONException -> 0x0368, Exception -> 0x0361, blocks: (B:56:0x033d, B:58:0x0348, B:60:0x0359, B:65:0x036f, B:66:0x0377, B:68:0x037d, B:70:0x0391, B:72:0x0397, B:78:0x03a5), top: B:124:0x033d }] */
    /* JADX WARN: Code duplicated, block: B:76:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:84:0x03c1 A[ADDED_TO_REGION] */
    public static String a(JSONObject jSONObject, SharedPreferences.Editor editor, boolean z, boolean z2) {
        String str;
        Integer num;
        int i;
        JSONArray jSONArray;
        int i2;
        int i3;
        JSONObject jSONObject2;
        SharedPreferences.Editor editor2;
        CharSequence charSequence;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i4;
        String str7;
        int length;
        int i5;
        ArrayList arrayList;
        int i6;
        JSONObject jSONObject3;
        int i7;
        String str8;
        int i8;
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt(ArmoredOutputStream.VERSION_HDR)), (Integer) 6));
        jSONArray2.put(a((Date) jSONObject.get("Created"), (Integer) 36));
        jSONArray2.put(a((Date) jSONObject.get("LastUpdated"), (Integer) 36));
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("CmpId")), (Integer) 12));
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("CmpVersion")), (Integer) 12));
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("ConsentScreen")), (Integer) 6));
        jSONArray2.put(b(jSONObject.getString("ConsentLanguage")));
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("VendorListVersion")), (Integer) 12));
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("TcfPolicyVersion")), (Integer) 6));
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("IsServiceSpecific")), (Integer) 1));
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("UseNonStandardStacks")), (Integer) 1));
        String strB = b(jSONObject.getJSONArray("SpecialFeatureOptins"), 12);
        jSONArray2.put(strB);
        String strB2 = b(jSONObject.getJSONArray("PurposesConsent"), 24);
        jSONArray2.put(strB2);
        String strB3 = b(jSONObject.getJSONArray("PurposesLITransparency"), 24);
        jSONArray2.put(strB3);
        jSONArray2.put(a(Integer.valueOf(jSONObject.getInt("PurposeOneTreatment")), (Integer) 1));
        jSONArray2.put(b(jSONObject.getString("PublisherCC")));
        Integer numValueOf = Integer.valueOf(a(jSONObject.getJSONArray("VendorConsents")));
        Integer num2 = 16;
        jSONArray2.put(a(numValueOf, num2));
        jSONArray2.put(a((Integer) 0, (Integer) 1));
        String strB4 = b(jSONObject.getJSONArray("VendorConsents"), numValueOf);
        jSONArray2.put(strB4);
        Integer numValueOf2 = Integer.valueOf(a(jSONObject.getJSONArray("VendorLegitimateInterest")));
        jSONArray2.put(a(numValueOf2, num2));
        jSONArray2.put(a((Integer) 0, (Integer) 1));
        String strB5 = b(jSONObject.getJSONArray("VendorLegitimateInterest"), numValueOf2);
        jSONArray2.put(strB5);
        JSONObject jSONObject4 = jSONObject.getJSONObject("PublisherRestrictions");
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        CharSequence charSequence2 = "";
        try {
            int length2 = jSONObject4.length();
            str = "PublisherRestrictions";
            int i9 = 0;
            while (i9 < length2) {
                int i10 = length2;
                try {
                    String string = jSONObject4.names().getString(i9);
                    int i11 = i9;
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("purposeID", string);
                    num = num2;
                    try {
                        jSONObject5.put("0", new JSONArray());
                        jSONObject5.put("1", new JSONArray());
                        jSONObject5.put("2", new JSONArray());
                        JSONObject jSONObject6 = (JSONObject) jSONObject4.get(string);
                        int i12 = 0;
                        while (i12 < jSONObject6.length()) {
                            String string2 = jSONObject6.names().getString(i12);
                            jSONObject5.getJSONArray(jSONObject6.getString(string2)).put(Integer.valueOf(string2));
                            i12++;
                            jSONObject4 = jSONObject4;
                        }
                        jSONArray4.put(jSONObject5);
                        i9 = i11 + 1;
                        length2 = i10;
                        num2 = num;
                        jSONObject4 = jSONObject4;
                    } catch (JSONException e) {
                        e = e;
                        OTLogger.a(6, "TCF2Encoder", "error while organizePublisherRestrictions : " + e.getMessage());
                        jSONArray2.put(a(Integer.valueOf(jSONArray3.length()), (Integer) 12));
                        if (jSONArray3.length() > 0) {
                            try {
                                if (jSONArray3.length() != 0) {
                                    for (i = 0; i < jSONArray3.length(); i++) {
                                        JSONObject jSONObject7 = jSONArray3.getJSONObject(i);
                                        jSONArray2.put(a(Integer.valueOf(jSONObject7.getString("purposeID")), (Integer) 6));
                                        jSONArray2.put(a(Integer.valueOf(jSONObject7.getInt("restrictionType")), (Integer) 2));
                                        jSONArray = jSONObject7.getJSONArray("vendors");
                                        jSONArray2.put(a(Integer.valueOf(jSONArray.length()), (Integer) 12));
                                        i2 = 0;
                                        while (i2 < jSONArray.length()) {
                                            jSONArray2.put(a((Integer) 0, (Integer) 1));
                                            Integer num3 = num;
                                            jSONArray2.put(a(Integer.valueOf(jSONArray.getInt(i2)), num3));
                                            i2++;
                                            num = num3;
                                        }
                                    }
                                }
                            } catch (JSONException e2) {
                                OTLogger.a(6, "TCF2Encoder", "error while encodePublisherRestrictionsWithData : " + e2.getMessage());
                            }
                        }
                        i3 = jSONObject.getInt("maxVendorIDFromVendorList");
                        jSONObject2 = jSONObject.getJSONObject(str);
                        a(editor);
                        length = jSONObject2.length();
                        i5 = 0;
                        while (i5 < length) {
                            String string3 = jSONObject2.names().getString(i5);
                            arrayList = new ArrayList();
                            for (i6 = 0; i6 < i3; i6++) {
                                arrayList.add("_");
                            }
                            jSONObject3 = (JSONObject) jSONObject2.get(string3);
                            for (i7 = 0; i7 < jSONObject3.length(); i7++) {
                                String string4 = jSONObject3.names().getString(i7);
                                String string5 = jSONObject3.getString(string4);
                                i8 = Integer.parseInt(string4) - 1;
                                if (i8 < 0) {
                                }
                            }
                            if (z) {
                                str8 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                            } else {
                                str8 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                            }
                            String str9 = str8 + string3;
                            charSequence = charSequence2;
                            try {
                                String strJoin = TextUtils.join(charSequence, arrayList);
                                editor2 = editor;
                                try {
                                    editor2.putString(str9, strJoin);
                                    if (!z) {
                                    }
                                    i5++;
                                    charSequence2 = charSequence;
                                } catch (JSONException e3) {
                                    e = e3;
                                    OTLogger.a(6, "TCF2Encoder", "error while write_IABTCF_PublisherRestrictions_toDisk : " + e.getMessage());
                                    if (z) {
                                        editor2.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
                                        editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
                                        editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
                                        editor2.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
                                        if (c) {
                                            i4 = jSONObject.getInt("UseNonStandardStacks");
                                            str7 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                                        } else {
                                            i4 = jSONObject.getInt("UseNonStandardStacks");
                                            str7 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                                        }
                                        editor2.putInt(str7, i4);
                                        str2 = strB;
                                        editor2.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str2);
                                        str4 = strB2;
                                        editor2.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str4);
                                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str4);
                                        str3 = strB3;
                                        editor2.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str3);
                                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str3);
                                        editor2.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
                                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
                                        str5 = strB4;
                                        editor2.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str5);
                                        str6 = strB5;
                                        editor2.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str6);
                                    } else {
                                        str2 = strB;
                                        str3 = strB3;
                                        str4 = strB2;
                                        str5 = strB4;
                                        a(jSONObject, editor2, str2, str4, str3, str5, str6);
                                    }
                                    if (z) {
                                        a(jSONObject, editor, str2, str4, str3, str5, str6);
                                    }
                                    str6 = strB5;
                                    return a(JSONArrayInstrumentation.toString(jSONArray2).replace(AnalyticsConstants.ANALYTICS_DELIMITER, charSequence).replace("\"", charSequence).replace("[", charSequence).replace("]", charSequence));
                                } catch (Exception e4) {
                                    e = e4;
                                    OTLogger.a(4, "error while write_IABTCF_PublisherRestrictions_toDisk ex: ", e.toString());
                                    if (z) {
                                        editor2.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
                                        editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
                                        editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
                                        editor2.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
                                        if (c) {
                                            i4 = jSONObject.getInt("UseNonStandardStacks");
                                            str7 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                                        } else {
                                            i4 = jSONObject.getInt("UseNonStandardStacks");
                                            str7 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                                        }
                                        editor2.putInt(str7, i4);
                                        str2 = strB;
                                        editor2.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str2);
                                        str4 = strB2;
                                        editor2.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str4);
                                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str4);
                                        str3 = strB3;
                                        editor2.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str3);
                                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str3);
                                        editor2.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
                                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
                                        str5 = strB4;
                                        editor2.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str5);
                                        str6 = strB5;
                                        editor2.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str6);
                                    } else {
                                        str2 = strB;
                                        str3 = strB3;
                                        str4 = strB2;
                                        str5 = strB4;
                                        a(jSONObject, editor2, str2, str4, str3, str5, str6);
                                    }
                                    if (z) {
                                        a(jSONObject, editor, str2, str4, str3, str5, str6);
                                    }
                                    str6 = strB5;
                                    return a(JSONArrayInstrumentation.toString(jSONArray2).replace(AnalyticsConstants.ANALYTICS_DELIMITER, charSequence).replace("\"", charSequence).replace("[", charSequence).replace("]", charSequence));
                                }
                            } catch (JSONException e5) {
                                e = e5;
                                editor2 = editor;
                            } catch (Exception e6) {
                                e = e6;
                                editor2 = editor;
                            }
                        }
                        editor2 = editor;
                        charSequence = charSequence2;
                        if (z) {
                            editor2.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
                            editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
                            editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
                            editor2.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
                            if (c) {
                                i4 = jSONObject.getInt("UseNonStandardStacks");
                                str7 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                            } else {
                                i4 = jSONObject.getInt("UseNonStandardStacks");
                                str7 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                            }
                            editor2.putInt(str7, i4);
                            str2 = strB;
                            editor2.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str2);
                            str4 = strB2;
                            editor2.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str4);
                            editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str4);
                            str3 = strB3;
                            editor2.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str3);
                            editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str3);
                            editor2.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
                            editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
                            str5 = strB4;
                            editor2.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str5);
                            str6 = strB5;
                            editor2.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str6);
                        } else {
                            str2 = strB;
                            str3 = strB3;
                            str4 = strB2;
                            str5 = strB4;
                            a(jSONObject, editor2, str2, str4, str3, str5, str6);
                        }
                        if (z) {
                            a(jSONObject, editor, str2, str4, str3, str5, str6);
                        }
                        str6 = strB5;
                        return a(JSONArrayInstrumentation.toString(jSONArray2).replace(AnalyticsConstants.ANALYTICS_DELIMITER, charSequence).replace("\"", charSequence).replace("[", charSequence).replace("]", charSequence));
                    }
                } catch (JSONException e7) {
                    e = e7;
                    num = num2;
                    OTLogger.a(6, "TCF2Encoder", "error while organizePublisherRestrictions : " + e.getMessage());
                    jSONArray2.put(a(Integer.valueOf(jSONArray3.length()), (Integer) 12));
                    if (jSONArray3.length() > 0) {
                        if (jSONArray3.length() != 0) {
                            while (i < jSONArray3.length()) {
                                JSONObject jSONObject8 = jSONArray3.getJSONObject(i);
                                jSONArray2.put(a(Integer.valueOf(jSONObject8.getString("purposeID")), (Integer) 6));
                                jSONArray2.put(a(Integer.valueOf(jSONObject8.getInt("restrictionType")), (Integer) 2));
                                jSONArray = jSONObject8.getJSONArray("vendors");
                                jSONArray2.put(a(Integer.valueOf(jSONArray.length()), (Integer) 12));
                                i2 = 0;
                                while (i2 < jSONArray.length()) {
                                    jSONArray2.put(a((Integer) 0, (Integer) 1));
                                    Integer num4 = num;
                                    jSONArray2.put(a(Integer.valueOf(jSONArray.getInt(i2)), num4));
                                    i2++;
                                    num = num4;
                                }
                            }
                        }
                    }
                    i3 = jSONObject.getInt("maxVendorIDFromVendorList");
                    jSONObject2 = jSONObject.getJSONObject(str);
                    a(editor);
                    length = jSONObject2.length();
                    i5 = 0;
                    while (i5 < length) {
                        String string6 = jSONObject2.names().getString(i5);
                        arrayList = new ArrayList();
                        while (i6 < i3) {
                            arrayList.add("_");
                        }
                        jSONObject3 = (JSONObject) jSONObject2.get(string6);
                        while (i7 < jSONObject3.length()) {
                            String string7 = jSONObject3.names().getString(i7);
                            String string8 = jSONObject3.getString(string7);
                            i8 = Integer.parseInt(string7) - 1;
                            if (i8 < 0) {
                            }
                        }
                        if (z) {
                            str8 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                        } else {
                            str8 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                        }
                        String str10 = str8 + string6;
                        charSequence = charSequence2;
                        String strJoin2 = TextUtils.join(charSequence, arrayList);
                        editor2 = editor;
                        editor2.putString(str10, strJoin2);
                        if (!z) {
                        }
                        i5++;
                        charSequence2 = charSequence;
                    }
                    editor2 = editor;
                    charSequence = charSequence2;
                    if (z) {
                        editor2.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
                        editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
                        editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
                        editor2.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
                        if (c) {
                            i4 = jSONObject.getInt("UseNonStandardStacks");
                            str7 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                        } else {
                            i4 = jSONObject.getInt("UseNonStandardStacks");
                            str7 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                        }
                        editor2.putInt(str7, i4);
                        str2 = strB;
                        editor2.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str2);
                        str4 = strB2;
                        editor2.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str4);
                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str4);
                        str3 = strB3;
                        editor2.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str3);
                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str3);
                        editor2.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
                        editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
                        str5 = strB4;
                        editor2.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str5);
                        str6 = strB5;
                        editor2.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str6);
                    } else {
                        str2 = strB;
                        str3 = strB3;
                        str4 = strB2;
                        str5 = strB4;
                        a(jSONObject, editor2, str2, str4, str3, str5, str6);
                    }
                    if (z) {
                        a(jSONObject, editor, str2, str4, str3, str5, str6);
                    }
                    str6 = strB5;
                    return a(JSONArrayInstrumentation.toString(jSONArray2).replace(AnalyticsConstants.ANALYTICS_DELIMITER, charSequence).replace("\"", charSequence).replace("[", charSequence).replace("]", charSequence));
                }
            }
            num = num2;
            int i13 = 0;
            while (i13 < jSONArray4.length()) {
                JSONObject jSONObject9 = jSONArray4.getJSONObject(i13);
                String string9 = jSONObject9.getString("purposeID");
                int i14 = 0;
                while (i14 < 3) {
                    JSONArray jSONArray5 = jSONObject9.getJSONArray(String.valueOf(i14));
                    if (jSONArray5.length() > 0) {
                        JSONObject jSONObject10 = new JSONObject();
                        jSONObject10.put("purposeID", string9);
                        jSONObject10.put("restrictionType", i14);
                        jSONObject10.put("vendors", jSONArray5);
                        jSONArray3.put(jSONObject10);
                    }
                    i14++;
                    i13 = i13;
                }
                i13++;
            }
        } catch (JSONException e8) {
            e = e8;
            str = "PublisherRestrictions";
        }
        jSONArray2.put(a(Integer.valueOf(jSONArray3.length()), (Integer) 12));
        if (jSONArray3.length() > 0) {
            if (jSONArray3.length() != 0) {
                while (i < jSONArray3.length()) {
                    JSONObject jSONObject11 = jSONArray3.getJSONObject(i);
                    jSONArray2.put(a(Integer.valueOf(jSONObject11.getString("purposeID")), (Integer) 6));
                    jSONArray2.put(a(Integer.valueOf(jSONObject11.getInt("restrictionType")), (Integer) 2));
                    jSONArray = jSONObject11.getJSONArray("vendors");
                    jSONArray2.put(a(Integer.valueOf(jSONArray.length()), (Integer) 12));
                    i2 = 0;
                    while (i2 < jSONArray.length()) {
                        jSONArray2.put(a((Integer) 0, (Integer) 1));
                        Integer num5 = num;
                        jSONArray2.put(a(Integer.valueOf(jSONArray.getInt(i2)), num5));
                        i2++;
                        num = num5;
                    }
                }
            }
        }
        i3 = jSONObject.getInt("maxVendorIDFromVendorList");
        jSONObject2 = jSONObject.getJSONObject(str);
        try {
            a(editor);
            length = jSONObject2.length();
            i5 = 0;
            while (i5 < length) {
                String string10 = jSONObject2.names().getString(i5);
                arrayList = new ArrayList();
                while (i6 < i3) {
                    arrayList.add("_");
                }
                jSONObject3 = (JSONObject) jSONObject2.get(string10);
                while (i7 < jSONObject3.length()) {
                    String string11 = jSONObject3.names().getString(i7);
                    String string12 = jSONObject3.getString(string11);
                    i8 = Integer.parseInt(string11) - 1;
                    if (i8 < 0 && i8 < arrayList.size()) {
                        arrayList.set(i8, string12);
                    }
                }
                if (z) {
                    str8 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                } else {
                    str8 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                }
                String str11 = str8 + string10;
                charSequence = charSequence2;
                String strJoin3 = TextUtils.join(charSequence, arrayList);
                editor2 = editor;
                editor2.putString(str11, strJoin3);
                if (!z && z2) {
                    editor2.putString(OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + string10, strJoin3);
                }
                i5++;
                charSequence2 = charSequence;
            }
            editor2 = editor;
            charSequence = charSequence2;
        } catch (JSONException e9) {
            e = e9;
            editor2 = editor;
            charSequence = charSequence2;
        } catch (Exception e10) {
            e = e10;
            editor2 = editor;
            charSequence = charSequence2;
        }
        if (z) {
            editor2.putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
            editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKID, jSONObject.getInt("CmpId"));
            editor2.putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
            editor2.putInt(OTGppKeys.IAB_GPP_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
            if (c) {
                i4 = jSONObject.getInt("UseNonStandardStacks");
                str7 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
            } else {
                i4 = jSONObject.getInt("UseNonStandardStacks");
                str7 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
            }
            editor2.putInt(str7, i4);
            str2 = strB;
            editor2.putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, str2);
            str4 = strB2;
            editor2.putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, str4);
            editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, str4);
            str3 = strB3;
            editor2.putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, str3);
            editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, str3);
            editor2.putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
            editor2.putString(OTGppKeys.IAB_GPP_PUBLISHERCC, jSONObject.getString("PublisherCC"));
            str5 = strB4;
            editor2.putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, str5);
            str6 = strB5;
            editor2.putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, str6);
        } else {
            str2 = strB;
            str3 = strB3;
            str4 = strB2;
            str5 = strB4;
            a(jSONObject, editor2, str2, str4, str3, str5, str6);
        }
        if (z && z2) {
            a(jSONObject, editor, str2, str4, str3, str5, str6);
        }
        str6 = strB5;
        return a(JSONArrayInstrumentation.toString(jSONArray2).replace(AnalyticsConstants.ANALYTICS_DELIMITER, charSequence).replace("\"", charSequence).replace("[", charSequence).replace("]", charSequence));
    }

    public static String a(Date date, Integer num) {
        String binaryString = Long.toBinaryString(date.getTime() / 100);
        StringBuilder sb = new StringBuilder();
        for (int iIntValue = num.intValue() - binaryString.length(); iIntValue > 0; iIntValue--) {
            sb.append('0');
        }
        sb.append(binaryString);
        return sb.toString();
    }

    public static int a(JSONArray jSONArray) {
        int i = 0;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                if (jSONArray.getInt(i2) > i) {
                    i = jSONArray.getInt(i2);
                }
            } catch (JSONException e) {
                OTLogger.a(6, "TCF2Encoder", "error while getting max int : " + e.getMessage());
            }
        }
        return i;
    }

    public static JSONObject a(Context context, SharedPreferences sharedPreferences) {
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = new com.onetrust.otpublishers.headless.gpp.b(context).b;
        if (!map.keySet().isEmpty()) {
            for (String str : map.keySet()) {
                if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                    Integer num = map.get(str);
                    if (Objects.equals(num, com.onetrust.otpublishers.headless.gpp.b.d)) {
                        jSONObject.put(str, sharedPreferences.getInt(str, -1));
                    } else if (Objects.equals(num, com.onetrust.otpublishers.headless.gpp.b.e)) {
                        jSONObject.put(str, sharedPreferences.getString(str, ""));
                    }
                }
            }
        }
        return jSONObject;
    }
}
