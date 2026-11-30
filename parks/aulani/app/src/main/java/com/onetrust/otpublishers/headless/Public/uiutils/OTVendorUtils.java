package com.onetrust.otpublishers.headless.Public.uiutils;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0157g;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Helper.E;
import com.onetrust.otpublishers.headless.Internal.Helper.Q;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.a;
import com.onetrust.otpublishers.headless.Internal.Preferences.c;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.cmp.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
    public z generalVendorStatus;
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
            this.generalVendorStatus = new z(jSONObject3);
        }
    }

    public static boolean checkEachVendorEnabledStatus(String str, JSONObject jSONObject, JSONArray jSONArray, int i) {
        try {
            String str2 = CONSENT_TYPE;
            if (g.a) {
                str2 = OTVendorListMode.GENERAL.equalsIgnoreCase(str) ? "toggleStatus" : "consentStatus";
            }
            String string = jSONArray.getString(i);
            if (!EndpointInfo.UNPERSONALIZED_ENDPOINT_ID.equalsIgnoreCase(jSONObject.getJSONObject(string).getString(str2))) {
                return false;
            }
            OTLogger.a("VendorArray", 4, "consent status 0 for vendorID = " + string);
            return true;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Vendor list data error "), 6, "OneTrust");
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0052  */
    /* JADX WARN: Code duplicated, block: B:12:0x0056  */
    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    public static JSONObject getVendorObject(Context context, String str, JSONObject jSONObject) {
        e eVar;
        boolean z;
        a aVar;
        h hVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", "");
        String string3 = sharedPreferences.getString("OT_CMP_DATA_DECLARATION_CATEGORIES", "");
        if (!d.d(string3)) {
            JSONObject jSONObject2 = new JSONObject(string3);
            if (jSONObject.has("dataDeclaration") && jSONObject.getJSONArray("dataDeclaration").length() > 0) {
                Q.a(jSONObject, jSONObject2);
            }
        }
        if (d.d(string2)) {
            OTLogger.a("VendorArray", 5, "Empty Vendor List to fetch Details");
            return null;
        }
        try {
            a(str, string2, jSONObject, jSONObject.optInt(LEGITIMATE_CONSENT_TYPE) > -1);
            return jSONObject;
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Could not fetch Vendor details for ID ").append(str).append(" : "), 6, "VendorArray");
            return null;
        }
    }

    public final void a(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        JSONObject vendorsListObject = getVendorsListObject(str);
        if (vendorsListObject.has(str4)) {
            JSONObject jSONObject = vendorsListObject.getJSONObject(str4);
            if (!CONSENT_TYPE.equalsIgnoreCase(str2) || !OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                if (z) {
                    jSONObject.putOpt(str3, AdobeNotificationTrackingHelper.ACTION_OPENED);
                } else {
                    jSONObject.putOpt(str3, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                }
                vendorsListObject.put(str4, jSONObject);
            } else if (jSONObject.has(str3) && jSONObject.getInt(str3) != 2) {
                if (z) {
                    jSONObject.putOpt(str3, g.a(1, AdobeNotificationTrackingHelper.ACTION_OPENED));
                } else {
                    jSONObject.putOpt(str3, g.a(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID));
                }
                vendorsListObject.put(str4, jSONObject);
            }
        } else {
            OTLogger.a("VendorArray", 5, "update state called for non rendered vendorId.");
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                z zVar = this.generalVendorStatus;
                new JSONObject();
                zVar.b = zVar.a;
            }
            this.generalVendorStatus.a(str4, z);
            return;
        }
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
                jSONObject3.putOpt(str3, g.a(1, AdobeNotificationTrackingHelper.ACTION_OPENED));
            } else {
                jSONObject3.putOpt(str3, g.a(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID));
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
                jSONObject5.putOpt(str3, AdobeNotificationTrackingHelper.ACTION_OPENED);
            } else {
                jSONObject5.putOpt(str3, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            }
            jSONObject4.put(str4, jSONObject5);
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
            return getVendorObject(context, str2, new JSONObject(!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)));
        } catch (JSONException e) {
            C0164n.a("getVendorDetail failed ", e, 6, "VendorArray");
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
        z zVar = this.generalVendorStatus;
        JSONObject jSONObject3 = zVar.b;
        return jSONObject3 == null ? zVar.a : jSONObject3;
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
                String strB = E.b(entry.getKey());
                String value = entry.getValue();
                List<Class<?>> list = d.a;
                value.getClass();
                value.hashCode();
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
                        C0160j.a(e, new StringBuilder("Vendors purpose list data error "), 6, "VendorArray");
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
            C0157g.a(jSONObject, sharedPreferences.edit(), "OT_CMP_ACTIVE_VL");
        }
        if (jSONObject2 != null) {
            C0157g.a(jSONObject2, sharedPreferences.edit(), "OT_CMP_ACTIVE_GOOGLE_VL");
        }
        z zVar = this.generalVendorStatus;
        OTLogger.a("GeneralVendors", 4, "CMP General Vendors saved as " + zVar.a);
        C0157g.a(zVar.a, sharedPreferences.edit(), "OT_CMP_ACTIVE_GENERAL_VL");
    }

    public void saveVendorConsentStatus(SharedPreferences sharedPreferences, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            C0157g.a(jSONObject, sharedPreferences.edit(), "OT_IAB_ACTIVE_VENDORLIST");
        }
        if (jSONObject2 != null) {
            C0157g.a(jSONObject2, sharedPreferences.edit(), "OT_GOOGLE_ACTIVE_VENDOR_LIST");
        }
        z zVar = this.generalVendorStatus;
        OTLogger.a("GeneralVendors", 4, "General Vendors saved as " + zVar.a);
        C0157g.a(zVar.a, sharedPreferences.edit(), "OT_GENERAL_VENDORS");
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
                C0159i.a(e, new StringBuilder("error in reading string from JSONObject, error = "), 6, "VendorArray");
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
                C0159i.a(e, new StringBuilder("error in reading string from JSONObject, error = "), 6, "VendorArray");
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
                C0159i.a(e, new StringBuilder("error in reading string from JSONObject, error = "), 6, "VendorArray");
            }
        }
    }

    public void updateAllVendorsConsentLocal(String str, boolean z, boolean z2) {
        boolean zEqualsIgnoreCase = OTVendorListMode.GOOGLE.equalsIgnoreCase(str);
        String str2 = CONSENT_TYPE;
        if (zEqualsIgnoreCase) {
            JSONObject jSONObjectA = a(str);
            Intrinsics.checkNotNullParameter(CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
            updateAllGoogleVendorState(z, g.a ? "consentStatus" : CONSENT_TYPE, this.d, jSONObjectA);
            return;
        }
        if (!OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            JSONObject jSONObjectA2 = a(str);
            Intrinsics.checkNotNullParameter(CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("toggleStatus", "cmpKeyName");
            if (g.a) {
                str2 = "toggleStatus";
            }
            updateAllGeneralVendorState(z, str2, this.generalVendorStatus.a, jSONObjectA2);
            return;
        }
        JSONObject jSONObjectA3 = a(str);
        Intrinsics.checkNotNullParameter(CONSENT_TYPE, "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
        String str3 = g.a ? "consentStatus" : CONSENT_TYPE;
        JSONObject jSONObject = this.b;
        Intrinsics.checkNotNullParameter(LEGITIMATE_CONSENT_TYPE, "nonCMPKeyName");
        Intrinsics.checkNotNullParameter(LEGITIMATE_CONSENT_TYPE, "cmpKeyName");
        updateAllVendorState(z, str3, jSONObject, jSONObjectA3, z2, LEGITIMATE_CONSENT_TYPE);
    }

    public void updateGeneralVendorsConsent(boolean z, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(str) <= -1 || jSONObject.getInt(str) == 2) {
            return;
        }
        if (z) {
            jSONObject.putOpt(str, g.a(1, AdobeNotificationTrackingHelper.ACTION_OPENED));
        } else {
            jSONObject.putOpt(str, g.a(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID));
        }
    }

    public void updateGoogleVendorsConsent(boolean z, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(str) > -1) {
            if (z) {
                jSONObject.putOpt(str, g.a(1, AdobeNotificationTrackingHelper.ACTION_OPENED));
            } else {
                jSONObject.putOpt(str, g.a(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID));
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

    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    public void updateVendorConsentStatus(String str, String str2, boolean z) {
        String str3;
        try {
            String str4 = "consentStatus";
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                Intrinsics.checkNotNullParameter(CONSENT_TYPE, "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                if (g.a) {
                    str3 = str4;
                } else {
                    str3 = CONSENT_TYPE;
                }
            } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
                Intrinsics.checkNotNullParameter(CONSENT_TYPE, "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                if (g.a) {
                    str3 = str4;
                } else {
                    str3 = CONSENT_TYPE;
                }
            } else {
                if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                    str4 = "toggleStatus";
                    Intrinsics.checkNotNullParameter(CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("toggleStatus", "cmpKeyName");
                    if (g.a) {
                        str3 = str4;
                    }
                }
                str3 = CONSENT_TYPE;
            }
            if (!a(str, str3, str2, false)) {
                OTLogger.a("VendorArray", 6, "Not updated consent for Vendor (" + str2 + "), Consent not configured for this vendor Id.");
            } else {
                OTLogger.a("VendorArray", 4, "Vendor (" + str2 + ") consent updated to " + z + ".");
                a(str, CONSENT_TYPE, str3, str2, z);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("JSON exception on category status map put call. Error msg = "), 6, "VendorArray");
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
            Intrinsics.checkNotNullParameter(LEGITIMATE_CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter(LEGITIMATE_CONSENT_TYPE, "cmpKeyName");
            a(str, LEGITIMATE_CONSENT_TYPE, LEGITIMATE_CONSENT_TYPE, str2, z);
            OTLogger.a("VendorArray", 4, "Vendor (" + str2 + ")  legit interest updated to " + z + ".");
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("JSON exception on category status map put call. Error msg = "), 6, "VendorArray");
        }
    }

    public void updateVendorObjectLocalState(String str) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                z zVar = this.generalVendorStatus;
                new JSONObject();
                zVar.b = zVar.a;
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
                jSONObject.putOpt(str, AdobeNotificationTrackingHelper.ACTION_OPENED);
            } else {
                jSONObject.putOpt(str, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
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
            C0160j.a(e, new StringBuilder("unable to get vendor status "), 6, "VendorArray");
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

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str, String str2) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject3 = jSONObject.getJSONObject(next);
            int i = 0;
            if (((String) Objects.requireNonNull(str2)).equals("purposes")) {
                JSONArray jSONArray = jSONObject3.getJSONArray("purposes");
                if (jSONObject3.getJSONArray(str2).length() > 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (jSONArray.getString(i2).equals(str)) {
                            jSONObject2.put(next, jSONObject3);
                        }
                    }
                }
                if (jSONObject3.getJSONArray("legIntPurposes").length() > 0 && jSONObject3.getInt(LEGITIMATE_CONSENT_TYPE) >= 0) {
                    while (i < jSONObject3.getJSONArray("legIntPurposes").length()) {
                        if (jSONObject3.getJSONArray("legIntPurposes").getString(i).equals(str)) {
                            jSONObject2.put(next, jSONObject3);
                        }
                        i++;
                    }
                }
            } else {
                JSONArray jSONArray2 = jSONObject3.getJSONArray(str2);
                if (jSONObject3.getJSONArray(str2).length() > 0) {
                    while (i < jSONArray2.length()) {
                        if (jSONArray2.getString(i).equals(str)) {
                            jSONObject2.put(next, jSONObject3);
                        }
                        i++;
                    }
                }
            }
        }
    }

    public static void a(String str, String str2, JSONObject jSONObject, boolean z) throws JSONException {
        JSONObject jSONObject2 = new JSONObject(str2);
        if (jSONObject.getJSONArray("purposes").length() > 0) {
            Q.a("purposes", jSONObject2, jSONObject);
        }
        if (jSONObject.getJSONArray("legIntPurposes").length() > 0 && z) {
            Q.a("legIntPurposes", jSONObject2, jSONObject);
        } else if (!z) {
            jSONObject.put("legIntPurposes", new JSONArray());
        }
        if (jSONObject.getJSONArray("specialFeatures").length() > 0) {
            Q.a("specialFeatures", jSONObject2, jSONObject);
        }
        if (jSONObject.getJSONArray("specialPurposes").length() > 0) {
            Q.a("specialPurposes", jSONObject2, jSONObject);
        }
        if (jSONObject.getJSONArray("features").length() > 0) {
            Q.a("features", jSONObject2, jSONObject);
        }
        if (jSONObject.getJSONArray("flexiblePurposes").length() > 0) {
            Q.a("flexiblePurposes", jSONObject2, jSONObject);
        }
        OTLogger.a("VendorArray", 4, "Vendor details for ID " + str + " : " + jSONObject);
    }
}
