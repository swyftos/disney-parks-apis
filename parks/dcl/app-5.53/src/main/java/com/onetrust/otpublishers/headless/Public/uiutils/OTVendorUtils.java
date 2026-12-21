package com.onetrust.otpublishers.headless.Public.uiutils;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Helper.f;
import com.onetrust.otpublishers.headless.Internal.Helper.h;
import com.onetrust.otpublishers.headless.Internal.Helper.o;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.a;
import com.onetrust.otpublishers.headless.Internal.Preferences.c;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class OTVendorUtils {
    public static final String CONSENT_TYPE = "consent";
    public static final String LEGITIMATE_CONSENT_TYPE = "legIntStatus";
    public ItemListener a;
    public JSONObject b;
    public JSONObject c;
    public JSONObject d;
    public JSONObject e;
    public JSONObject f;
    public JSONObject g;
    public h generalVendorStatus;
    public JSONObject h;
    public JSONObject i;

    public interface ItemListener {
        void onItemClick(String str, boolean z);
    }

    public OTVendorUtils(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.b = new JSONObject();
        this.d = new JSONObject();
        if (jSONObject != null) {
            this.b = jSONObject;
        }
        if (jSONObject2 != null) {
            this.d = jSONObject2;
        }
        if (jSONObject3 != null) {
            this.f = jSONObject3;
            this.generalVendorStatus = new h(jSONObject3);
        }
    }

    public static boolean checkEachVendorEnabledStatus(String str, JSONObject jSONObject, JSONArray jSONArray, int i) {
        try {
            String str2 = CONSENT_TYPE;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                str2 = OTVendorListMode.GENERAL.equalsIgnoreCase(str) ? "toggleStatus" : "consentStatus";
            }
            String string = jSONArray.getString(i);
            if (!"0".equalsIgnoreCase(jSONObject.getJSONObject(string).getString(str2))) {
                return false;
            }
            OTLogger.a("VendorArray", 4, "consent status 0 for vendorID = " + string);
            return true;
        } catch (JSONException e) {
            f.a(e, new StringBuilder("Vendor list data error "), 6, "OneTrust");
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    public static JSONObject getVendorObject(Context context, String str, JSONObject jSONObject) throws JSONException {
        e eVar;
        boolean z;
        a aVar;
        g gVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (!z2) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        } else if (d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
            aVar = new a(context, sharedPreferences, string);
            z = true;
            gVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String string2 = sharedPreferences.getString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", "");
        String string3 = sharedPreferences.getString("OT_CMP_DATA_DECLARATION_CATEGORIES", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string3)) {
            JSONObject jSONObject2 = new JSONObject(string3);
            if (jSONObject.has("dataDeclaration") && jSONObject.getJSONArray("dataDeclaration").length() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < jSONObject.getJSONArray("dataDeclaration").length(); i++) {
                    JSONObject jSONObject3 = new JSONObject();
                    int i2 = jSONObject.getJSONArray("dataDeclaration").getInt(i);
                    jSONObject3.put(DistributedTracing.NR_ID_ATTRIBUTE, String.valueOf(i2));
                    jSONObject3.put("name", jSONObject2.getJSONObject(String.valueOf(i2)).optString("name"));
                    jSONArray.put(jSONObject3);
                }
                jSONObject.put("dataDeclaration", jSONArray);
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
            OTLogger.a("VendorArray", 5, "Empty Vendor List to fetch Details");
            return null;
        }
        try {
            a(str, string2, jSONObject, jSONObject.optInt(LEGITIMATE_CONSENT_TYPE) > -1);
            return jSONObject;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Could not fetch Vendor details for ID ");
            sb.append(str);
            sb.append(" : ");
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, sb, 6, "VendorArray");
            return null;
        }
    }

    public final void a(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        JSONObject vendorsListObject = getVendorsListObject(str);
        boolean zHas = vendorsListObject.has(str4);
        String str5 = CONSENT_TYPE;
        if (zHas) {
            JSONObject jSONObject = vendorsListObject.getJSONObject(str4);
            if (!CONSENT_TYPE.equalsIgnoreCase(str2) || !OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                if (z) {
                    jSONObject.putOpt(str3, 1);
                } else {
                    jSONObject.putOpt(str3, 0);
                }
                vendorsListObject.put(str4, jSONObject);
            } else if (jSONObject.has(str3) && jSONObject.getInt(str3) != 2) {
                if (z) {
                    jSONObject.putOpt(str3, 1);
                } else {
                    jSONObject.putOpt(str3, 0);
                }
                vendorsListObject.put(str4, jSONObject);
            }
        } else {
            OTLogger.a("VendorArray", 5, "update state called for non rendered vendorId.");
        }
        if (!OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
                if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                    this.e = this.d;
                }
                JSONObject jSONObject2 = this.e;
                if (!jSONObject2.has(str4)) {
                    OTLogger.a("VendorArray", 5, "update state called for non rendered vendorId.");
                    return;
                }
                JSONObject jSONObject3 = jSONObject2.getJSONObject(str4);
                if (z) {
                    jSONObject3.putOpt(str3, 1);
                } else {
                    jSONObject3.putOpt(str3, 0);
                }
                jSONObject2.put(str4, jSONObject3);
                return;
            }
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                    this.c = this.b;
                }
                JSONObject jSONObject4 = this.c;
                if (!jSONObject4.has(str4)) {
                    OTLogger.a("VendorArray", 5, "update state called for non rendered vendorId.");
                    return;
                }
                JSONObject jSONObject5 = jSONObject4.getJSONObject(str4);
                if (z) {
                    jSONObject5.putOpt(str3, 1);
                } else {
                    jSONObject5.putOpt(str3, 0);
                }
                jSONObject4.put(str4, jSONObject5);
                return;
            }
            return;
        }
        if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
            h hVar = this.generalVendorStatus;
            new JSONObject();
            hVar.b = hVar.a;
        }
        h hVar2 = this.generalVendorStatus;
        if (!hVar2.a.has(str4)) {
            OTLogger.a("GeneralVendors", 6, "Given Vendor ID " + str4 + " does not match with any existing vendors. Please check and pass the correct Vendor ID");
            return;
        }
        try {
            JSONObject jSONObject6 = hVar2.a.getJSONObject(str4);
            Intrinsics.checkNotNullParameter(CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("toggleStatus", "cmpKeyName");
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                str5 = "toggleStatus";
            }
            int iOptInt = jSONObject6.optInt(str5, -1);
            if (-1 == iOptInt || 2 == iOptInt) {
                return;
            }
            jSONObject6.put("toggleStatus", z ? 1 : 0);
            OTLogger.a("GeneralVendors", 4, "Consent updated for Vendor: " + str4 + " as " + z);
        } catch (JSONException e) {
            OTLogger.a("GeneralVendors", 6, "error while updating Vendor status:" + e);
        }
    }

    public void clearValues(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject == null) {
            this.b = new JSONObject();
        } else {
            this.b = jSONObject;
        }
        this.c = null;
        if (jSONObject2 == null) {
            this.d = new JSONObject();
        } else {
            this.d = jSONObject2;
        }
        this.e = null;
        if (this.f == null) {
            this.f = new JSONObject();
            this.generalVendorStatus.a = new JSONObject();
        } else {
            this.f = jSONObject3;
            this.generalVendorStatus.a = jSONObject3;
        }
        this.generalVendorStatus.b = null;
    }

    public JSONObject getCMPVendorDetails(Context context, String str, String str2, JSONObject jSONObject) {
        if (!Objects.equals(str, OTVendorListMode.IAB) || jSONObject == null) {
            return null;
        }
        try {
            return getVendorObject(context, str2, new JSONObject(JSONObjectInstrumentation.toString(jSONObject)));
        } catch (JSONException e) {
            OTLogger.a("VendorArray", 6, "getVendorDetail failed " + e);
            return jSONObject;
        }
    }

    public JSONObject getCmpChangedVendors() {
        return new JSONObject();
    }

    public JSONObject getVendorListWithUserSelection(String str) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            JSONObject jSONObject = this.e;
            return jSONObject == null ? this.d : jSONObject;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            JSONObject jSONObject2 = this.c;
            return jSONObject2 == null ? this.b : jSONObject2;
        }
        h hVar = this.generalVendorStatus;
        JSONObject jSONObject3 = hVar.b;
        return jSONObject3 == null ? hVar.a : jSONObject3;
    }

    public JSONObject getVendorListWithUserSelectionWithoutFallback(String str) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return this.e;
        }
        return OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.c : this.generalVendorStatus.b;
    }

    public JSONObject getVendorsByPurpose(Map<String, String> map, JSONObject jSONObject) {
        String str;
        String str2;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null && !map.isEmpty()) {
            HashMap map2 = new HashMap();
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    try {
                        str = key.contains("_") ? key.split("_")[1] : "";
                    } catch (Exception e) {
                        com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("error while getting the iab group id "), 6, "IABHelper");
                    }
                    String value = next.getValue();
                    List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
                    value.getClass();
                    switch (value) {
                        case "IAB2V2_FEATURE":
                        case "IAB2_FEATURE":
                            str2 = "features";
                            break;
                        case "IAB2_PURPOSE":
                        case "IAB2V2_PURPOSE":
                            str2 = "purposes";
                            break;
                        case "IAB2V2_SPL_FEATURE":
                        case "IAB2_SPL_FEATURE":
                            str2 = "specialFeatures";
                            break;
                        case "IAB2V2_STACK":
                        case "IAB2_STACK":
                            str2 = "stacks";
                            break;
                        case "IAB2V2_SPL_PURPOSE":
                        case "IAB2_SPL_PURPOSE":
                            str2 = "specialPurposes";
                            break;
                        default:
                            str2 = null;
                            break;
                    }
                    if (str2 != null) {
                        Set hashSet = (Set) map2.get(str2);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map2.put(str2, hashSet);
                        }
                        hashSet.add(str);
                    }
                } else {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next2 = itKeys.next();
                        try {
                            JSONObject jSONObject3 = jSONObject.getJSONObject(next2);
                            if (a(map2, jSONObject3)) {
                                jSONObject2.put(next2, jSONObject3);
                            }
                        } catch (JSONException e2) {
                            StringBuilder sb = new StringBuilder("Error filtering vendor ");
                            sb.append(next2);
                            sb.append(": ");
                            f.a(e2, sb, 6, "VendorArray");
                        }
                    }
                }
            }
        }
        return jSONObject2;
    }

    public JSONObject getVendorsListObject(String str) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return this.d;
        }
        return OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.b : this.f;
    }

    public boolean isAllVendorEnabled(String str, JSONObject jSONObject) {
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return false;
        }
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            if (checkEachVendorEnabledStatus(str, jSONObject, jSONArrayNames, i)) {
                return false;
            }
        }
        return true;
    }

    public void refreshList(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) && (jSONObject2 = this.e) != null) {
            this.d = jSONObject2;
        } else if (!OTVendorListMode.IAB.equalsIgnoreCase(str) || (jSONObject = this.c) == null) {
            this.f = this.generalVendorStatus.b;
        } else {
            this.b = jSONObject;
        }
    }

    public void saveCMPVendorConsentStatus(SharedPreferences sharedPreferences, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            sharedPreferences.edit().putString("OT_CMP_ACTIVE_VL", JSONObjectInstrumentation.toString(jSONObject)).apply();
        }
        if (jSONObject2 != null) {
            sharedPreferences.edit().putString("OT_CMP_ACTIVE_GOOGLE_VL", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        }
        h hVar = this.generalVendorStatus;
        OTLogger.a("GeneralVendors", 4, "CMP General Vendors saved as " + hVar.a);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        JSONObject jSONObject3 = hVar.a;
        editorEdit.putString("OT_CMP_ACTIVE_GENERAL_VL", jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)).apply();
    }

    public void setFilteredList(String str, JSONObject jSONObject, boolean z) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            this.h = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.g = jSONObject;
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            this.i = jSONObject;
        }
        if (z) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void setSelectAllButtonListener(ItemListener itemListener) {
        this.a = itemListener;
    }

    public void setVendorsListObject(String str, JSONObject jSONObject, boolean z) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            this.d = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.b = jSONObject;
        } else {
            this.f = jSONObject;
        }
        if (z) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void updateAllGeneralVendorState(boolean z, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayNames;
        if (jSONObject2 == null || (jSONArrayNames = jSONObject2.names()) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            try {
                String string = jSONArrayNames.getString(i);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    updateGeneralVendorsConsent(z, str, jSONObject3);
                    jSONObject.put(string, jSONObject3);
                }
            } catch (JSONException e) {
                f.a(e, new StringBuilder("error in reading string from JSONObject, error = "), 6, "VendorArray");
            }
        }
    }

    public void updateAllGoogleVendorState(boolean z, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayNames;
        if (jSONObject2 == null || (jSONArrayNames = jSONObject2.names()) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            try {
                String string = jSONArrayNames.getString(i);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    updateGoogleVendorsConsent(z, str, jSONObject3);
                    jSONObject.put(string, jSONObject3);
                }
            } catch (JSONException e) {
                f.a(e, new StringBuilder("error in reading string from JSONObject, error = "), 6, "VendorArray");
            }
        }
    }

    public void updateAllVendorState(boolean z, String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z2, String str2) {
        JSONArray jSONArrayNames;
        if (jSONObject2 == null || (jSONArrayNames = jSONObject2.names()) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            try {
                String string = jSONArrayNames.getString(i);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    updateVendorsConsent(z, str, jSONObject3);
                    if (z2) {
                        updateVendorsConsent(z, str2, jSONObject3);
                    }
                    jSONObject.put(string, jSONObject3);
                }
            } catch (JSONException e) {
                f.a(e, new StringBuilder("error in reading string from JSONObject, error = "), 6, "VendorArray");
            }
        }
    }

    public void updateAllVendorsConsentLocal(String str, boolean z, boolean z2) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            updateAllGoogleVendorState(z, "consentStatus", this.d, a(str));
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            updateAllVendorState(z, "consentStatus", this.b, a(str), z2, LEGITIMATE_CONSENT_TYPE);
        } else {
            updateAllGeneralVendorState(z, "toggleStatus", this.generalVendorStatus.a, a(str));
        }
    }

    public void updateGeneralVendorsConsent(boolean z, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(str) <= -1 || jSONObject.getInt(str) == 2) {
            return;
        }
        if (z) {
            jSONObject.putOpt(str, 1);
        } else {
            jSONObject.putOpt(str, 0);
        }
    }

    public void updateGoogleVendorsConsent(boolean z, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(str) > -1) {
            if (z) {
                jSONObject.putOpt(str, 1);
            } else {
                jSONObject.putOpt(str, 0);
            }
        }
    }

    public void updateSelectAllButtonStatus(String str) {
        JSONObject jSONObject;
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            jSONObject = this.g;
        } else if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            jSONObject = this.h;
        } else {
            jSONObject = OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? this.i : null;
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (jSONObject == null) {
                jSONObject = this.f;
            }
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (jSONObject == null) {
                jSONObject = this.d;
            }
        } else if (jSONObject == null) {
            jSONObject = this.b;
        }
        ItemListener itemListener = this.a;
        if (itemListener != null) {
            itemListener.onItemClick(str, isAllVendorEnabled(str, jSONObject));
        }
    }

    public void updateVendorConsentStatus(String str, String str2, boolean z) {
        try {
            String str3 = "consentStatus";
            if (!OTVendorListMode.IAB.equalsIgnoreCase(str) && !OTVendorListMode.GOOGLE.equalsIgnoreCase(str) && OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                str3 = "toggleStatus";
            }
            String str4 = str3;
            if (!a(str, str4, str2, false)) {
                OTLogger.a("VendorArray", 6, "Not updated consent for Vendor (" + str2 + "), Consent not configured for this vendor Id.");
                return;
            }
            OTLogger.a("VendorArray", 4, "Vendor (" + str2 + ") consent updated to " + z + ".");
            a(str, CONSENT_TYPE, str4, str2, z);
        } catch (JSONException e) {
            f.a(e, new StringBuilder("JSON exception on category status map put call. Error msg = "), 6, "VendorArray");
        }
    }

    public void updateVendorConsentStatusBasedOnCategoryStatus(String str, String str2, String str3, boolean z, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            HashMap map = new HashMap();
            map.put(str2, "COOKIE");
            JSONObject jSONObject = new JSONObject(str3);
            if (jSONObject.has(str2)) {
                JSONArray jSONArray = jSONObject.getJSONArray(str2);
                for (int i = 0; i < jSONArray.length(); i++) {
                    map.put(jSONArray.get(i).toString(), "COOKIE");
                }
            }
            JSONArray jSONArrayNames = c.a((Map<String, String>) map, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GENERAL)).names();
            if (jSONArrayNames != null) {
                for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                    oTPublishersHeadlessSDK.updateVendorConsent(str, jSONArrayNames.getString(i2), z);
                }
            }
        }
    }

    public void updateVendorLegitInterest(String str, String str2, boolean z) {
        try {
            if (!a(str, LEGITIMATE_CONSENT_TYPE, str2, true)) {
                OTLogger.a("VendorArray", 6, "Not updated LI for Vendor (" + str2 + "), LI not configured for this vendor Id.");
                return;
            }
            a(str, LEGITIMATE_CONSENT_TYPE, LEGITIMATE_CONSENT_TYPE, str2, z);
            OTLogger.a("VendorArray", 4, "Vendor (" + str2 + ")  legit interest updated to " + z + ".");
        } catch (JSONException e) {
            f.a(e, new StringBuilder("JSON exception on category status map put call. Error msg = "), 6, "VendorArray");
        }
    }

    public void updateVendorObjectLocalState(String str) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                h hVar = this.generalVendorStatus;
                new JSONObject();
                hVar.b = hVar.a;
                return;
            }
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                this.e = this.d;
            }
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str) && getVendorListWithUserSelectionWithoutFallback(str) == null) {
            this.c = this.b;
        }
    }

    public void updateVendorsConsent(boolean z, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(str) > -1) {
            if (z) {
                jSONObject.putOpt(str, 1);
            } else {
                jSONObject.putOpt(str, 0);
            }
        }
    }

    public static JSONObject getVendorsListObject(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return jSONObject.getJSONObject(str);
        }
        return new JSONObject();
    }

    public final boolean a(String str, String str2, String str3, boolean z) {
        try {
            JSONObject vendorListWithUserSelection = getVendorListWithUserSelection(str);
            if (vendorListWithUserSelection.has(str3) && z) {
                JSONObject jSONObject = vendorListWithUserSelection.getJSONObject(str3);
                Intrinsics.checkNotNullParameter(LEGITIMATE_CONSENT_TYPE, "nonCMPKeyName");
                Intrinsics.checkNotNullParameter(LEGITIMATE_CONSENT_TYPE, "cmpKeyName");
                if (jSONObject.getInt(LEGITIMATE_CONSENT_TYPE) > -1) {
                    return true;
                }
            } else if (vendorListWithUserSelection.has(str3) && !z && vendorListWithUserSelection.getJSONObject(str3).getInt(str2) > -1) {
                return true;
            }
            return false;
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("unable to get vendor status "), 6, "VendorArray");
            return false;
        }
    }

    public final JSONObject a(String str) {
        JSONObject jSONObject;
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            jSONObject = this.g;
        } else if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            jSONObject = this.h;
        } else {
            jSONObject = OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? this.i : null;
        }
        if (jSONObject == null) {
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
                return this.d;
            }
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                return this.b;
            }
            if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                return this.f;
            }
        }
        return jSONObject;
    }

    public static boolean a(HashMap map, JSONObject jSONObject) {
        boolean zA;
        Iterator it = map.entrySet().iterator();
        do {
            zA = false;
            if (!it.hasNext()) {
                return false;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Set set = (Set) entry.getValue();
            if (!"purposes".equals(str)) {
                zA = a(jSONObject, str, set);
            } else if (a(jSONObject, "purposes", set) || (jSONObject.optInt(LEGITIMATE_CONSENT_TYPE, -1) >= 0 && a(jSONObject, "legIntPurposes", set))) {
                zA = true;
            }
        } while (!zA);
        return true;
    }

    public static boolean a(JSONObject jSONObject, String str, Set<String> set) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (set.contains(jSONArrayOptJSONArray.getString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(String str, String str2, JSONObject jSONObject, boolean z) throws JSONException {
        JSONObject jSONObject2 = new JSONObject(str2);
        if (jSONObject.getJSONArray("purposes").length() > 0) {
            o.a(jSONObject2, jSONObject, "purposes");
        }
        if (jSONObject.getJSONArray("legIntPurposes").length() > 0 && z) {
            o.a(jSONObject2, jSONObject, "legIntPurposes");
        } else if (!z) {
            jSONObject.put("legIntPurposes", new JSONArray());
        }
        if (jSONObject.getJSONArray("specialFeatures").length() > 0) {
            o.a(jSONObject2, jSONObject, "specialFeatures");
        }
        if (jSONObject.getJSONArray("specialPurposes").length() > 0) {
            o.a(jSONObject2, jSONObject, "specialPurposes");
        }
        if (jSONObject.getJSONArray("features").length() > 0) {
            o.a(jSONObject2, jSONObject, "features");
        }
        if (jSONObject.getJSONArray("flexiblePurposes").length() > 0) {
            o.a(jSONObject2, jSONObject, "flexiblePurposes");
        }
        OTLogger.a("VendorArray", 4, "Vendor details for ID " + str + " : " + jSONObject);
    }
}
