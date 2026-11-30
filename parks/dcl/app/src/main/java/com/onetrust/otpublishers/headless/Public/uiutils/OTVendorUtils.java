package com.onetrust.otpublishers.headless.Public.uiutils;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.l;
import com.onetrust.otpublishers.headless.Internal.Helper.q;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.b;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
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
    public l generalVendorStatus;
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
            this.generalVendorStatus = new l(jSONObject3);
        }
    }

    public static void a(JSONObject jSONObject, String str, String str2, String str3, JSONObject jSONObject2, JSONArray jSONArray) {
        if (jSONObject2.getJSONArray(str2).length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).equals(str)) {
                    jSONObject.put(str3, jSONObject2);
                }
            }
        }
    }

    public static JSONObject getVendorsListObject(JSONObject jSONObject, String str) {
        return jSONObject.has(str) ? jSONObject.getJSONObject(str) : new JSONObject();
    }

    public final JSONObject a(String str) {
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return this.g;
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            return this.h;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return this.i;
        }
        return null;
    }

    public final boolean a(String str, String str2, boolean z) {
        try {
            JSONObject vendorListWithUserSelection = getVendorListWithUserSelection(str);
            if (vendorListWithUserSelection.has(str2) && z) {
                if (vendorListWithUserSelection.getJSONObject(str2).getInt(LEGITIMATE_CONSENT_TYPE) > -1) {
                    return true;
                }
            } else if (vendorListWithUserSelection.has(str2) && !z && vendorListWithUserSelection.getJSONObject(str2).getInt(CONSENT_TYPE) > -1) {
                return true;
            }
            return false;
        } catch (Exception e) {
            OTLogger.a(6, "VendorArray", "unable to get vendor status " + e.getMessage());
            return false;
        }
    }

    public final JSONObject b(String str) {
        JSONObject jSONObjectA = a(str);
        if (jSONObjectA == null) {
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
        return jSONObjectA;
    }

    public void clearValues(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.b = jSONObject;
        this.c = null;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        this.d = jSONObject2;
        this.e = null;
        if (this.f == null) {
            this.f = new JSONObject();
            this.generalVendorStatus.a = new JSONObject();
        } else {
            this.f = jSONObject3;
            this.generalVendorStatus.a = jSONObject3;
        }
        this.generalVendorStatus.a(null);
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
        l lVar = this.generalVendorStatus;
        JSONObject jSONObject3 = lVar.b;
        return jSONObject3 == null ? lVar.a : jSONObject3;
    }

    public JSONObject getVendorListWithUserSelectionWithoutFallback(String str) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return this.e;
        }
        return OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.c : this.generalVendorStatus.b;
    }

    public JSONObject getVendorsByPurpose(Map<String, String> map, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strB = q.b(entry.getKey());
                String value = entry.getValue();
                value.getClass();
                switch (value) {
                    case "IAB2V2_FEATURE":
                    case "IAB2_FEATURE":
                        str = "features";
                        break;
                    case "IAB2_PURPOSE":
                    case "IAB2V2_PURPOSE":
                        str = "purposes";
                        break;
                    case "IAB2V2_SPL_FEATURE":
                    case "IAB2_SPL_FEATURE":
                        str = "specialFeatures";
                        break;
                    case "IAB2V2_STACK":
                    case "IAB2_STACK":
                        str = "stacks";
                        break;
                    case "IAB2V2_SPL_PURPOSE":
                    case "IAB2_SPL_PURPOSE":
                        str = "specialPurposes";
                        break;
                    default:
                        str = null;
                        break;
                }
                if (str != null) {
                    try {
                        a(jSONObject, jSONObject2, strB, str);
                    } catch (Exception e) {
                        OTLogger.a(6, "VendorArray", "Vendors purpose list data error " + e.getMessage());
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

    public boolean isAllVendorEnabled(JSONObject jSONObject) {
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return false;
        }
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            try {
                String string = jSONArrayNames.getString(i);
                if ("0".equalsIgnoreCase(jSONObject.getJSONObject(string).getString(CONSENT_TYPE))) {
                    OTLogger.a(4, "VendorArray", "consent status 0 for vendorID = " + string);
                    return false;
                }
                continue;
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "Vendor list data error " + e.getMessage());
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

    public void saveVendorConsentStatus(SharedPreferences sharedPreferences, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            sharedPreferences.edit().putString("OT_IAB_ACTIVE_VENDORLIST", JSONObjectInstrumentation.toString(jSONObject)).apply();
        }
        if (jSONObject2 != null) {
            sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        }
        l lVar = this.generalVendorStatus;
        lVar.getClass();
        OTLogger.a(4, "GeneralVendors", "General Vendors saved as " + lVar.a);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        JSONObject jSONObject3 = lVar.a;
        editorEdit.putString("OT_GENERAL_VENDORS", jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)).apply();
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
                OTLogger.a(6, "VendorArray", "error in reading string from JSONObject, error = " + e.getMessage());
            }
        }
    }

    public void updateAllVendorState(boolean z, String str, JSONObject jSONObject, JSONObject jSONObject2) {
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
                    jSONObject.put(string, jSONObject3);
                }
            } catch (JSONException e) {
                OTLogger.a(6, "VendorArray", "error in reading string from JSONObject, error = " + e.getMessage());
            }
        }
    }

    public void updateAllVendorsConsentLocal(String str, boolean z) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            updateAllVendorState(z, CONSENT_TYPE, this.d, b(str));
            return;
        }
        boolean zEqualsIgnoreCase = OTVendorListMode.IAB.equalsIgnoreCase(str);
        JSONObject jSONObjectB = b(str);
        if (zEqualsIgnoreCase) {
            updateAllVendorState(z, CONSENT_TYPE, this.b, jSONObjectB);
        } else {
            updateAllGeneralVendorState(z, CONSENT_TYPE, this.generalVendorStatus.a, jSONObjectB);
        }
    }

    public void updateGeneralVendorsConsent(boolean z, String str, JSONObject jSONObject) {
        if (jSONObject.getInt(str) <= -1 || jSONObject.getInt(str) == 2) {
            return;
        }
        jSONObject.putOpt(str, z ? "1" : "0");
    }

    public void updateSelectAllButtonStatus(String str) {
        JSONObject jSONObjectA = a(str);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (jSONObjectA == null) {
                jSONObjectA = this.f;
            }
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (jSONObjectA == null) {
                jSONObjectA = this.d;
            }
        } else if (jSONObjectA == null) {
            jSONObjectA = this.b;
        }
        ItemListener itemListener = this.a;
        if (itemListener != null) {
            itemListener.onItemClick(str, isAllVendorEnabled(jSONObjectA));
        }
    }

    public void updateVendorConsentStatus(String str, String str2, boolean z) {
        try {
            if (!a(str, str2, false)) {
                OTLogger.a(6, "VendorArray", "Not updated consent for Vendor (" + str2 + "), Consent not configured for this vendor Id.");
                return;
            }
            OTLogger.a(4, "VendorArray", "Vendor (" + str2 + ") consent updated to " + z + ".");
            a(str, CONSENT_TYPE, str2, z);
        } catch (JSONException e) {
            OTLogger.a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e.getMessage());
        }
    }

    public void updateVendorConsentStatusBasedOnCategoryStatus(String str, String str2, String str3, boolean z, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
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
            JSONArray jSONArrayNames = b.a(map, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GENERAL)).names();
            if (jSONArrayNames != null) {
                for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                    oTPublishersHeadlessSDK.updateVendorConsent(str, jSONArrayNames.getString(i2), z);
                }
            }
        }
    }

    public void updateVendorLegitInterest(String str, String str2, boolean z) {
        try {
            if (!a(str, str2, true)) {
                OTLogger.a(6, "VendorArray", "Not updated LI for Vendor (" + str2 + "), LI not configured for this vendor Id.");
                return;
            }
            a(str, LEGITIMATE_CONSENT_TYPE, str2, z);
            OTLogger.a(4, "VendorArray", "Vendor (" + str2 + ")  legit interest updated to " + z + ".");
        } catch (JSONException e) {
            OTLogger.a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e.getMessage());
        }
    }

    public void updateVendorObjectLocalState(String str) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                l lVar = this.generalVendorStatus;
                new JSONObject();
                lVar.b = lVar.a;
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

    public void updateVendorsConsent(boolean z, String str, JSONObject jSONObject) {
        if (jSONObject.getInt(str) > -1) {
            jSONObject.putOpt(str, z ? "1" : "0");
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str, String str2) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject3 = jSONObject.getJSONObject(next);
            Objects.requireNonNull(str2);
            if (str2.equals("purposes")) {
                JSONObject jSONObject4 = jSONObject2;
                String str3 = str;
                String str4 = str2;
                a(jSONObject4, str3, str4, next, jSONObject3, jSONObject3.getJSONArray("purposes"));
                if (jSONObject3.getJSONArray("legIntPurposes").length() > 0 && jSONObject3.getInt(LEGITIMATE_CONSENT_TYPE) >= 0) {
                    for (int i = 0; i < jSONObject3.getJSONArray("legIntPurposes").length(); i++) {
                        if (jSONObject3.getJSONArray("legIntPurposes").getString(i).equals(str3)) {
                            jSONObject4.put(next, jSONObject3);
                        }
                    }
                }
                jSONObject2 = jSONObject4;
                str = str3;
                str2 = str4;
            } else {
                String str5 = str2;
                a(jSONObject2, str, str5, next, jSONObject3, jSONObject3.getJSONArray(str5));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    public final void a(String str, String str2, String str3, boolean z) {
        String str4;
        JSONObject vendorsListObject = getVendorsListObject(str);
        if (vendorsListObject.has(str3)) {
            JSONObject jSONObject = vendorsListObject.getJSONObject(str3);
            if (!CONSENT_TYPE.equalsIgnoreCase(str2) || !OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                if (z) {
                    str4 = "1";
                } else {
                    str4 = "0";
                }
                jSONObject.putOpt(str2, str4);
                vendorsListObject.put(str3, jSONObject);
            } else if (jSONObject.has(str2) && jSONObject.getInt(str2) != 2) {
                if (z) {
                    str4 = "1";
                } else {
                    str4 = "0";
                }
                jSONObject.putOpt(str2, str4);
                vendorsListObject.put(str3, jSONObject);
            }
        } else {
            OTLogger.a(5, "VendorArray", "update state called for non rendered vendorId.");
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                l lVar = this.generalVendorStatus;
                new JSONObject();
                lVar.b = lVar.a;
            }
            this.generalVendorStatus.a(str3, z);
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                this.e = this.d;
            }
            a(this.e, str2, str3, z);
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                this.c = this.b;
            }
            a(this.c, str2, str3, z);
        }
    }

    public static void a(JSONObject jSONObject, String str, String str2, boolean z) {
        if (!jSONObject.has(str2)) {
            OTLogger.a(5, "VendorArray", "update state called for non rendered vendorId.");
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        jSONObject2.putOpt(str, z ? "1" : "0");
        jSONObject.put(str2, jSONObject2);
    }
}
