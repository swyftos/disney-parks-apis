package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class m {
    public static m a;
    public static ArrayList<String> b;
    public static boolean c;

    public static synchronized m a(boolean z) {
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

    public static JSONObject a(Context context, SharedPreferences sharedPreferences) {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new com.onetrust.otpublishers.headless.gpp.a(context).b;
        if (!map.keySet().isEmpty()) {
            for (String str : map.keySet()) {
                if (!com.onetrust.otpublishers.headless.Internal.d.a(str) && (str.startsWith("IABGPP_TCFEU2_") || str.equals(OTGppKeys.IAB_GPP_TCFEU2_STRING))) {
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

    public static void a(Context context) {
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
}
