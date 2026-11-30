package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.jivesoftware.smackx.csi.packet.ClientStateIndication;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class b {
    public Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.d b;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e c;
    public final com.onetrust.otpublishers.headless.Internal.Models.d d;
    public JSONArray f;
    public JSONArray g;
    public boolean h;
    public d i = new d();
    public boolean e = false;

    public b(Context context) {
        this.a = context;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
        this.d = new com.onetrust.otpublishers.headless.Internal.Models.d(context);
    }

    public static int a(String str) {
        if ("OPT_OUT".equalsIgnoreCase(str) || "PENDING".equalsIgnoreCase(str) || "EXPIRED".equalsIgnoreCase(str) || "WITHDRAWN".equalsIgnoreCase(str)) {
            return 0;
        }
        return "ACTIVE".equalsIgnoreCase(str) ? 1 : -1;
    }

    public static void a(String str, JSONObject jSONObject) {
        boolean zEquals = str.equals("purposeLegitimateInterests");
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONObject2.length(); i++) {
                jSONObject2.put(jSONArrayNames.getString(i), zEquals ? 1 : 0);
            }
            jSONObject.put(str, jSONObject2);
        }
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, int i, JSONObject jSONObject2, JSONArray jSONArray3) {
        String strOptString;
        if (com.onetrust.otpublishers.headless.Internal.b.c(jSONArray2.getJSONObject(i).optString("PurposeId"))) {
            strOptString = "OT_PURPOSE_ID_" + i;
        } else {
            jSONObject2.put("Id", jSONArray2.getJSONObject(i).optString("PurposeId"));
            jSONObject2.put("TransactionType", oTPublishersHeadlessSDK.getConsentStatusForGroupId(jSONArray2.getJSONObject(i).optString("CustomGroupId"), jSONArray2.getJSONObject(i).getString("Status")) == 0 ? "NOTGIVEN" : "CONFIRMED");
            jSONArray.put(jSONObject2);
            strOptString = jSONArray2.getJSONObject(i).optString("PurposeId");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("Id", jSONArray2.getJSONObject(i).optString("PurposeId"));
            jSONObject3.put("TransactionType", jSONArray2.getJSONObject(i).getString("Status").equals(ClientStateIndication.Inactive.ELEMENT) ? "NOTGIVEN" : "CONFIRMED");
            jSONArray3.put(jSONObject3);
        }
        jSONObject.put(strOptString, jSONArray2.getJSONObject(i).optString("CustomGroupId", ""));
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2.has("IsIabEnabled") && jSONObject2.has("IabType")) {
            jSONObject.put("IsIabEnabled", jSONObject2.getBoolean("IsIabEnabled"));
            jSONObject.put("IabType", jSONObject2.getString("IabType"));
            if (!jSONObject2.getBoolean("IsIabEnabled") || "".equals(jSONObject2.getString("IabType"))) {
                return;
            }
            b(jSONObject, jSONObject2, "BannerDPDTitle");
            if (!jSONObject2.has("BannerDPDDescription") || jSONObject2.isNull("BannerDPDDescription")) {
                return;
            }
            jSONObject.put("BannerDPDDescription", jSONObject2.get("BannerDPDDescription").toString());
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str) {
        jSONObject.put(str.toLowerCase(Locale.ENGLISH), -1);
        if (jSONObject3.getString("Status").contains("always")) {
            jSONObject2.put(str, jSONObject3.getString("Status"));
        }
    }

    public static boolean a(SharedPreferences sharedPreferences, JSONObject jSONObject, boolean z, String str) {
        if (jSONObject.has(str) || z) {
            return z;
        }
        sharedPreferences.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", true).apply();
        return true;
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) {
        b(jSONObject, jSONObject2, "PcTextColor");
        b(jSONObject, jSONObject2, "PcButtonColor");
        b(jSONObject, jSONObject2, "PcButtonColor");
        b(jSONObject, jSONObject2, "PcButtonTextColor");
        b(jSONObject, jSONObject2, "PcBackgroundColor");
        b(jSONObject, jSONObject2, "PcMenuColor");
        b(jSONObject, jSONObject2, "PcMenuHighLightColor");
        b(jSONObject, jSONObject2, "PcLinksTextColor");
        b(jSONObject, jSONObject2, "OptanonLogo");
        a(jSONObject, jSONObject2, "ShowCookieList");
        a(jSONObject, jSONObject2, "PCShowCookieHost");
        a(jSONObject, jSONObject2, "PCShowCookieDuration");
        a(jSONObject, jSONObject2, "PCShowCookieType");
        a(jSONObject, jSONObject2, "PCShowCookieCategory");
        b(jSONObject, jSONObject2, "BConsentText");
        b(jSONObject, jSONObject2, "BLegitInterestText");
        if (jSONObject2.has("PCShowCookieDescription") && !jSONObject2.isNull("PCShowCookieDescription")) {
            jSONObject.put("PCShowCookieDescription", jSONObject2.get("PCShowCookieDescription").toString());
        }
        b(jSONObject, jSONObject2, "AllowHostOptOut");
        b(jSONObject, jSONObject2, "IabLegalTextUrl");
        jSONObject.put("BConsentPurposesText", jSONObject2.optString("BConsentPurposesText", ""));
        jSONObject.put("BLegitimateInterestPurposesText", jSONObject2.optString("BLegitimateInterestPurposesText", ""));
        jSONObject.put("BSpecialFeaturesText", jSONObject2.optString("BSpecialFeaturesText", ""));
        jSONObject.put("BSpecialPurposesText", jSONObject2.optString("BSpecialPurposesText", ""));
        jSONObject.put("BFeaturesText", jSONObject2.optString("BFeaturesText", ""));
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getString(str));
            } catch (JSONException e) {
                OTLogger.a(6, "OTData", "Error in appending pc data key. key = " + str + "Error message : " + e.getMessage());
            }
        }
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) {
        b(jSONObject, jSONObject2, "MainText");
        b(jSONObject, jSONObject2, "MainInfoText");
        b(jSONObject, jSONObject2, "AboutText");
        b(jSONObject, jSONObject2, "AboutLink");
        b(jSONObject, jSONObject2, "AlwaysActiveText");
        b(jSONObject, jSONObject2, "VendorLevelOptOut");
        b(jSONObject, jSONObject2, "PreferenceCenterPosition");
        b(jSONObject, jSONObject2, "PreferenceCenterConfirmText");
        b(jSONObject, jSONObject2, "VendorListText");
        b(jSONObject, jSONObject2, "PCGrpDescLinkPosition");
        b(jSONObject, jSONObject2, "ThirdPartyCookieListText");
        b(jSONObject, jSONObject2, "PreferenceCenterManagePreferencesText");
        a(jSONObject, jSONObject2, "ShowPreferenceCenterCloseButton");
        b(jSONObject, jSONObject2, "CloseText");
        b(jSONObject, jSONObject2, "AddLinksToCookiepedia");
        b(jSONObject, jSONObject2, "CookieListEnabled");
        b(jSONObject, jSONObject2, "Center");
        b(jSONObject, jSONObject2, "Panel");
        b(jSONObject, jSONObject2, "Popup");
        b(jSONObject, jSONObject2, "List");
        b(jSONObject, jSONObject2, "Tab");
        b(jSONObject, jSONObject2, "PCFirstPartyCookieListText");
        b(jSONObject, jSONObject2, "PCViewCookiesText");
        b(jSONObject, jSONObject2, "PCenterBackText");
        b(jSONObject, jSONObject2, "PCenterVendorsListText");
        b(jSONObject, jSONObject2, "PCIABVendorsText");
        b(jSONObject, jSONObject2, "PCenterViewPrivacyPolicyText");
        b(jSONObject, jSONObject2, "PCenterClearFiltersText");
        b(jSONObject, jSONObject2, "PCenterApplyFiltersText");
        b(jSONObject, jSONObject2, "PCenterAllowAllConsentText");
        b(jSONObject, jSONObject2, "PCenterRejectAllButtonText");
        a(jSONObject, jSONObject2, "PCenterShowRejectAllButton");
        b(jSONObject, jSONObject2, "ConfirmText");
        b(jSONObject, jSONObject2, "PCenterCookiesListText");
        b(jSONObject, jSONObject2, "PCenterCancelFiltersText");
        a(jSONObject, jSONObject2, "PCenterEnableAccordion");
        a(jSONObject, jSONObject2, "IsIabEnabled");
        b(jSONObject, jSONObject2, "PCGrpDescType");
        b(jSONObject, jSONObject2, "PCVendorFullLegalText");
        b(jSONObject, jSONObject2, "IabType");
        b(jSONObject, jSONObject2, "PCenterVendorListDescText");
        b(jSONObject, jSONObject2, "PCPrivacyLinkActionAriaLabel");
        b(jSONObject, jSONObject2, "PCLogoScreenReader");
        b(jSONObject, jSONObject2, "PCDSIDCopyAriaLabel");
        b(jSONObject, jSONObject2, "CloseText");
        b(jSONObject, jSONObject2, "PCenterVendorListSearch");
        b(jSONObject, jSONObject2, "PCenterCookieListSearch");
        b(jSONObject, jSONObject2, "PCenterVendorListFilterAria");
        b(jSONObject, jSONObject2, "PCenterCookieListFilterAria");
        b(jSONObject, jSONObject2, "PCVendorListFilterUnselectedAriaLabel");
        b(jSONObject, jSONObject2, "PCVendorListFilterSelectedAriaLabel");
        b(jSONObject, jSONObject2, "PCIllusText");
        jSONObject.put("PCenterViewPrivacyPolicyText", jSONObject2.optString("PCenterViewPrivacyPolicyText", ""));
        jSONObject.put("PCenterVendorListLifespan", jSONObject2.optString("PCenterVendorListLifespan", ""));
        jSONObject.put("PCenterVendorListDisclosure", jSONObject2.optString("PCenterVendorListDisclosure", ""));
        jSONObject.put("PCenterVendorListNonCookieUsage", jSONObject2.optString("PCenterVendorListNonCookieUsage", ""));
        jSONObject.put("PCenterVendorListLifespanDay", jSONObject2.optString("PCenterVendorListLifespanDay", ""));
        jSONObject.put("PCenterVendorListLifespanDays", jSONObject2.optString("PCenterVendorListLifespanDays", ""));
        jSONObject.put("PCenterVendorListLifespanMonth", jSONObject2.optString("PCenterVendorListLifespanMonth", ""));
        jSONObject.put("PCenterVendorListLifespanMonths", jSONObject2.optString("PCenterVendorListLifespanMonths", ""));
        jSONObject.put("PCenterVendorListStorageIdentifier", jSONObject2.optString("PCenterVendorListStorageIdentifier", ""));
        jSONObject.put("PCenterVendorListStorageType", jSONObject2.optString("PCenterVendorListStorageType", ""));
        jSONObject.put("PCenterVendorListStorageDomain", jSONObject2.optString("PCenterVendorListStorageDomain", ""));
        jSONObject.put("PCenterVendorListStoragePurposes", jSONObject2.optString("PCenterVendorListStoragePurposes", ""));
        jSONObject.put("UseGoogleVendors", jSONObject2.optBoolean("UseGoogleVendors", false));
        jSONObject.put("PCVLSDomainsUsed", jSONObject2.optString("PCVLSDomainsUsed", ""));
        jSONObject.put("PCVLSUse", jSONObject2.optString("PCVLSUse", ""));
        jSONObject.put("PCVListDataDeclarationText", jSONObject2.optString("PCVListDataDeclarationText", ""));
        jSONObject.put("PCVListDataRetentionText", jSONObject2.optString("PCVListDataRetentionText", ""));
        jSONObject.put("PCVListStdRetentionText", jSONObject2.optString("PCVListStdRetentionText", ""));
        jSONObject.put("PCIABVendorLegIntClaimText", jSONObject2.optString("PCIABVendorLegIntClaimText", ""));
        jSONObject.put("SDKLanguageCode", q.d(jSONObject2));
        jSONObject.put("PCVendorsCountText", jSONObject2.optString("PCVendorsCountText", ""));
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject3, boolean z, JSONObject jSONObject4) {
        if (jSONObject3.has("CustomGroupId")) {
            String string = jSONObject3.getString("CustomGroupId");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                return;
            }
            a(jSONObject, jSONObject4, jSONObject3, string);
            if (jSONObject3.has("SubGroups")) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray("SubGroups");
                for (int i = 0; i < jSONArray3.length(); i++) {
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i);
                    if (jSONObject5.has("CustomGroupId")) {
                        a(jSONObject, jSONObject4, jSONObject5, jSONObject5.getString("CustomGroupId"));
                    }
                }
            }
            if (z && jSONObject3.optString("Parent").isEmpty() && jSONObject3.getJSONArray("FirstPartyCookies").length() == 0 && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject3.optString("PurposeId"))) {
                JSONObject jSONObject6 = new JSONObject();
                String strOptString = jSONObject3.optString("PurposeId");
                String str = jSONObject3.optString("Status").contains("always") ? "NO_CHOICE" : new OTPublishersHeadlessSDK(this.a).getConsentStatusForGroupId(jSONObject3.optString("CustomGroupId"), jSONObject3.optString("Status")) == 0 ? "NOTGIVEN" : "CONFIRMED";
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                    return;
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject7 = jSONArray.getJSONObject(i2);
                    if (jSONObject7.has("Id") && strOptString.equalsIgnoreCase(jSONObject7.getString("Id"))) {
                        return;
                    }
                }
                if (d.a(jSONObject3, this.h)) {
                    jSONObject6.put("Id", strOptString);
                    jSONObject6.put("TransactionType", str);
                    if (!jSONObject3.optString("Status").contains("always")) {
                        jSONObject2.put(jSONObject3.optString("PurposeId"), string);
                    }
                    jSONArray.put(jSONObject6);
                    jSONArray2.put(jSONObject6);
                }
            }
        }
    }

    public void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONArray jSONArray) {
        jSONObject.getJSONObject("consentPayload").put("purposes", jSONArray);
        jSONObject2.getJSONObject("consentPayload").put("purposes", jSONArray);
        this.b.a().edit().putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject)).apply();
        this.b.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        this.b.a().edit().putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)).apply();
    }

    public boolean a(JSONObject jSONObject) {
        if (!jSONObject.has("profile")) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("profile");
        if (!jSONObject2.has("sync")) {
            return false;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("sync");
        if (jSONObject3.has("shouldShowBannerAsConsentExpired")) {
            return jSONObject3.getBoolean("shouldShowBannerAsConsentExpired");
        }
        return false;
    }

    public boolean a(boolean z, boolean z2, boolean z3) {
        SharedPreferences.Editor editorPutBoolean;
        if (z3) {
            if (z && !z2) {
                a();
                z = false;
            }
            this.b.a().edit().putBoolean("IS_IAB2_V2_TEMPLATE", true).apply();
            editorPutBoolean = this.b.a().edit().putBoolean("IS_IAB2_V0_TEMPLATE", false);
        } else {
            if (z && z2) {
                a();
                z = false;
            }
            this.b.a().edit().putBoolean("IS_IAB2_V0_TEMPLATE", true).apply();
            editorPutBoolean = this.b.a().edit().putBoolean("IS_IAB2_V2_TEMPLATE", false);
        }
        editorPutBoolean.apply();
        return z;
    }

    public final void b(JSONArray jSONArray, boolean z, JSONObject jSONObject) {
        for (int i = 0; i < jSONArray.length(); i++) {
            a(jSONArray, jSONObject, i);
        }
        if (z) {
            return;
        }
        this.b.a().edit().putString("OTT_CONSENT_STATUS", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
        String string = this.b.a().getString("OT_IAB_DEFAULT_AVL", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return;
        }
        this.b.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", string).apply();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public void c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3 = null;
        try {
            if (jSONObject.has("prompts")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("prompts");
                if (jSONObject4.has("googleAd")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("googleAd");
                    if (jSONObject5.has(OTVendorListMode.GENERAL)) {
                        jSONObject2 = jSONObject5.getJSONObject(OTVendorListMode.GENERAL);
                    } else {
                        jSONObject2 = null;
                    }
                } else {
                    jSONObject2 = null;
                }
                if (jSONObject2 != null) {
                    jSONObject3 = jSONObject2;
                }
            }
        } catch (JSONException e) {
            OTLogger.a(4, "AppDataParser", "Error in  parse GoogleAddGeneralData , message = " + e.getMessage());
        }
        if (jSONObject3 != null) {
            try {
                if (jSONObject3.has("enableConsent") && jSONObject3.getBoolean("enableConsent") && com.onetrust.otpublishers.headless.Internal.b.f(this.a)) {
                    new n().b(this.a, jSONObject3);
                }
            } catch (JSONException e2) {
                OTLogger.a(6, "GoogleAdInfo", "Error on checking google add consent logging state. Error = " + e2.getMessage());
            }
        }
    }

    public void d(JSONObject jSONObject) {
        String str;
        JSONArray jSONArray;
        JSONObject jSONObject2;
        z zVar;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        JSONObject jSONObject3;
        b bVar = this;
        String str2 = "UCPurposesDataHandler";
        String strOptString = "";
        String string = bVar.b.a().getString("OT_UC_PURPOSES_UI_SERVER_DATA", "");
        JSONObject jSONObject4 = new JSONObject(bVar.b.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        JSONObject jSONObject5 = new JSONObject(bVar.b.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
        JSONObject jSONObject6 = new JSONObject(bVar.b.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
        JSONObject jSONObject7 = new JSONObject(string);
        if (jSONObject7.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject8 = jSONObject7.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject8.has("show")) {
                strOptString = jSONObject8.optString("show");
            }
        }
        if (!u.a(strOptString, false)) {
            OTLogger.a(3, "OTData", "UCP is not enabled from Admin UI for this app id!");
            return;
        }
        JSONArray jSONArray4 = new JSONArray();
        if (jSONObject.has("profile")) {
            JSONObject jSONObject9 = jSONObject.getJSONObject("profile");
            if (jSONObject9.has("sync")) {
                JSONObject jSONObject10 = jSONObject9.getJSONObject("sync");
                if (jSONObject10.has("ucpreferences")) {
                    jSONArray4 = jSONObject10.getJSONArray("ucpreferences");
                }
            }
        }
        int i = 0;
        while (i < jSONArray4.length()) {
            JSONObject jSONObject11 = jSONArray4.getJSONObject(i);
            String string2 = jSONObject11.getString("id");
            String string3 = jSONObject11.getString("status");
            JSONArray jSONArray5 = jSONObject11.getJSONArray("topics");
            JSONObject jSONObject12 = jSONObject11.getJSONObject("customPreferences");
            if (jSONObject4.has(string2)) {
                z zVar2 = new z(bVar.a);
                try {
                    jSONObject2 = jSONObject12;
                    try {
                        zVar = zVar2;
                        jSONArray = jSONArray5;
                        try {
                            u.a(string3.equals("ACTIVE"), zVar2.d.optJSONObject(string2), "ACTIVE", "OPT_OUT", zVar2.d, string2);
                            string2 = string2;
                            try {
                                OTLogger.a(3, str2, "Updated purpose object : " + zVar.d.optJSONObject(string2));
                                u.a(zVar.a, zVar.d, zVar.f, zVar.e);
                                zVar.b(zVar.d);
                            } catch (JSONException e) {
                                e = e;
                                OTLogger.a(6, str2, "Error in updating consent for purposes :" + e.getMessage());
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            string2 = string2;
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        zVar = zVar2;
                        jSONArray = jSONArray5;
                    }
                } catch (JSONException e4) {
                    e = e4;
                    jSONArray = jSONArray5;
                    jSONObject2 = jSONObject12;
                    zVar = zVar2;
                }
                JSONArray jSONArrayC = zVar.c(string2);
                for (int i2 = 0; i2 < jSONArrayC.length(); i2++) {
                    JSONObject jSONObject13 = jSONArrayC.getJSONObject(i2);
                    zVar.b(jSONObject13.optString("purposeTopicId"), jSONObject13.optString("id"), false);
                }
                if (jSONArray.length() > 0) {
                    int i3 = 0;
                    while (i3 < jSONArray.length()) {
                        String strOptString2 = jSONArray.optString(i3);
                        String str3 = strOptString2 + string2;
                        JSONArray jSONArrayC2 = zVar.c(string2);
                        String str4 = str2;
                        for (int i4 = 0; i4 < jSONArrayC2.length(); i4++) {
                            if (jSONArrayC2.getJSONObject(i4).getString("purposeTopicId").equals(str3) && jSONObject5.has(str3)) {
                                zVar.b(str3, strOptString2, true);
                            }
                        }
                        i3++;
                        str2 = str4;
                    }
                }
                str = str2;
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayB = zVar.b(next);
                        for (int i5 = 0; i5 < jSONArrayB.length(); i5++) {
                            JSONObject jSONObject14 = jSONArrayB.getJSONObject(i5);
                            zVar.a(jSONObject14.optString("customPreferenceId"), jSONObject14.optString("purposeOptionsId"), false);
                        }
                        JSONArray jSONArrayA = zVar.a(string2);
                        int i6 = 0;
                        while (i6 < jSONArrayA.length()) {
                            if (jSONArrayA.getJSONObject(i6).getString("id").equals(next) && string2.equals(jSONArrayA.getJSONObject(i6).getString("purposeId"))) {
                                JSONObject jSONObject15 = jSONObject2;
                                JSONArray jSONArray6 = new JSONArray(jSONObject15.getString(next));
                                if (jSONArray6.length() > 0) {
                                    int i7 = 0;
                                    while (i7 < jSONArray6.length()) {
                                        String strOptString3 = jSONArray6.optString(i7);
                                        JSONArray jSONArray7 = jSONArrayA;
                                        JSONArray jSONArrayB2 = zVar.b(next);
                                        JSONObject jSONObject16 = jSONObject15;
                                        JSONArray jSONArray8 = jSONArray4;
                                        int i8 = 0;
                                        while (i8 < jSONArrayB2.length()) {
                                            String str5 = strOptString3 + string2 + next;
                                            String str6 = strOptString3;
                                            if (jSONArrayB2.getJSONObject(i8).getString("purposeOptionsId").equals(str5) && jSONObject6.has(str5)) {
                                                zVar.a(next, str5, true);
                                            }
                                            i8++;
                                            strOptString3 = str6;
                                        }
                                        i7++;
                                        jSONArrayA = jSONArray7;
                                        jSONObject15 = jSONObject16;
                                        jSONArray4 = jSONArray8;
                                    }
                                }
                                jSONArray2 = jSONArrayA;
                                jSONObject3 = jSONObject15;
                                jSONArray3 = jSONArray4;
                            } else {
                                jSONArray2 = jSONArrayA;
                                jSONArray3 = jSONArray4;
                                jSONObject3 = jSONObject2;
                            }
                            i6++;
                            itKeys = itKeys;
                            jSONArrayA = jSONArray2;
                            jSONObject2 = jSONObject3;
                            jSONArray4 = jSONArray3;
                        }
                    }
                }
            } else {
                str = str2;
            }
            i++;
            bVar = this;
            str2 = str;
            jSONArray4 = jSONArray4;
        }
    }

    public final void b(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z;
        JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
        if (jSONObject2.has("MobileData")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("MobileData");
            if (!this.i.b(this.b) || jSONObject3.optJSONObject("ccpaData").optBoolean("computeCCPA")) {
                return;
            }
            Context context = this.a;
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a();
            Boolean bool = Boolean.FALSE;
            if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                fVar = null;
                z = false;
            }
            new com.onetrust.otpublishers.headless.gpp.b(context);
            if (z) {
                sharedPreferences2 = fVar;
            }
            if (!sharedPreferences2.getBoolean("OT_GPP_IS_ENABLED", false)) {
                defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
                return;
            }
            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
            if (defaultSharedPreferences2.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
                defaultSharedPreferences2.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
            }
        }
    }

    public void a(JSONArray jSONArray, JSONArray jSONArray2, String str) {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONArray jSONArray3 = jSONArray.getJSONObject(i).getJSONArray("FirstPartyCookies");
            String strOptString = jSONArray.getJSONObject(i).optString("CustomGroupId", "");
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (strOptString.equals(str)) {
                a(jSONArray2, jSONArray3);
                if (!jSONObject.has("SubGroups") || jSONObject.optBoolean("ShowSubgroup")) {
                    return;
                }
                for (int i2 = 0; i2 < jSONObject.getJSONArray("SubGroups").length(); i2++) {
                    a(jSONArray2, jSONObject.getJSONArray("SubGroups").getJSONObject(i2).getJSONArray("FirstPartyCookies"));
                }
                return;
            }
            if (jSONObject.has("SubGroups") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.getJSONArray("SubGroups"))) {
                for (int i3 = 0; i3 < jSONObject.getJSONArray("SubGroups").length(); i3++) {
                    JSONObject jSONObject2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i3);
                    if (str.equalsIgnoreCase(jSONObject2.optString("CustomGroupId", ""))) {
                        a(jSONArray2, jSONObject2.getJSONArray("FirstPartyCookies"));
                    }
                }
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2) {
        for (int i = 0; i < jSONArray2.length(); i++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Name", jSONArray2.getJSONObject(i).getString("Name"));
            jSONObject.put("SdkId", jSONArray2.getJSONObject(i).getString("SdkId"));
            jSONObject.put("Description", jSONArray2.getJSONObject(i).getString("Description"));
            jSONArray.put(jSONObject);
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getBoolean(str));
            } catch (JSONException e) {
                OTLogger.a(6, "OTData", "Error in appending pc boolean data. key = " + str + "Error message : " + e.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #2 {Exception -> 0x0032, blocks: (B:8:0x001c, B:10:0x002c, B:17:0x0052, B:19:0x0058, B:16:0x004d, B:15:0x0035), top: B:35:0x001c, outer: #1, inners: #0 }] */
    public boolean a(String str, boolean z) {
        JSONObject jSONObject;
        String string = "";
        if (z) {
            try {
                if (a(new JSONObject(str))) {
                    try {
                        String string2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                            try {
                                jSONObject = new JSONObject(string2);
                            } catch (JSONException e) {
                                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                                jSONObject = new JSONObject();
                            }
                            if (jSONObject.length() > 0) {
                                string = JSONObjectInstrumentation.toString(jSONObject);
                            }
                        } else {
                            jSONObject = new JSONObject();
                            if (jSONObject.length() > 0) {
                                string = JSONObjectInstrumentation.toString(jSONObject);
                            }
                        }
                    } catch (Exception e2) {
                        OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                        return false;
                    }
                    new b(this.a).a(new JSONObject(string).getJSONArray("Groups"), false, new JSONObject());
                    return true;
                }
            } catch (JSONException e3) {
                OTLogger.a(6, "OTData", "Error on cleanUpIabIfPurposeIfConsentExpired, error: " + e3.getMessage());
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:49:0x0103, B:52:0x010f, B:54:0x0120, B:58:0x012f, B:60:0x0140, B:61:0x0145, B:62:0x0189, B:64:0x018f), top: B:69:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0120 A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:49:0x0103, B:52:0x010f, B:54:0x0120, B:58:0x012f, B:60:0x0140, B:61:0x0145, B:62:0x0189, B:64:0x018f), top: B:69:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0140 A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:49:0x0103, B:52:0x010f, B:54:0x0120, B:58:0x012f, B:60:0x0140, B:61:0x0145, B:62:0x0189, B:64:0x018f), top: B:69:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x018f A[Catch: Exception -> 0x012d, TRY_LEAVE, TryCatch #0 {Exception -> 0x012d, blocks: (B:49:0x0103, B:52:0x010f, B:54:0x0120, B:58:0x012f, B:60:0x0140, B:61:0x0145, B:62:0x0189, B:64:0x018f), top: B:69:0x0103 }] */
    public final void b(String str, boolean z) {
        JSONObject jSONObject;
        SharedPreferences sharedPreferencesA;
        JSONArray jSONArrayNames;
        String string;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String string2;
        boolean zA;
        int i;
        b bVar = this;
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject9 = new JSONObject();
        try {
            JSONArray jSONArray3 = new JSONObject(str).getJSONArray("Groups");
            String string3 = bVar.b.a().getString("OTT_CONSENT_LOG_DATA", "");
            String string4 = bVar.b.a().getString("OT_CL_DEFAULT_PAYLOAD", "");
            try {
                String string5 = bVar.b.a().getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "");
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                    jSONObject6 = new JSONObject(string3);
                }
                JSONObject jSONObject10 = jSONObject6;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                    jSONObject7 = new JSONObject(string4);
                }
                JSONObject jSONObject11 = jSONObject7;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                    jSONObject8 = new JSONObject(string5);
                }
                if (jSONObject10.has("consentPayload")) {
                    jSONArray = jSONObject10.getJSONObject("consentPayload").getJSONArray("purposes");
                }
                JSONArray jSONArray4 = jSONArray;
                JSONArray jSONArray5 = jSONObject11.has("consentPayload") ? jSONObject11.getJSONObject("consentPayload").getJSONArray("purposes") : jSONArray2;
                int i2 = 0;
                while (i2 < jSONArray3.length()) {
                    JSONObject jSONObject12 = jSONObject5;
                    JSONObject jSONObject13 = jSONObject8;
                    try {
                        bVar = this;
                        try {
                            bVar.a(jSONObject12, jSONObject13, jSONArray4, jSONArray5, jSONArray3.getJSONObject(i2), z, jSONObject9);
                            i2++;
                            jSONObject8 = jSONObject13;
                            jSONObject5 = jSONObject12;
                        } catch (JSONException e) {
                            e = e;
                            jSONObject = jSONObject12;
                            OTLogger.a(6, "OTData", "Error in saveValidUIGroups , message = " + e.getMessage());
                            if (!bVar.c.u()) {
                                sharedPreferencesA = bVar.b.a();
                                try {
                                    jSONArrayNames = jSONObject.names();
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                                        string = sharedPreferencesA.getString("OT_GROUP_ID_OBJECT", "{}");
                                        jSONObject2 = new JSONObject();
                                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                                            jSONObject2 = new JSONObject(string.toLowerCase(Locale.ROOT));
                                        }
                                        jSONObject3 = jSONObject2;
                                        jSONObject4 = new JSONObject();
                                        string2 = sharedPreferencesA.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                                            jSONObject4 = new JSONObject(string2);
                                        }
                                        OTLogger.a(3, "OTData", "setGroupConfigChangedFlag groups type:" + jSONObject3);
                                        OTLogger.a(3, "OTData", "setGroupConfigChangedFlag consent groups:" + jSONObject4);
                                        OTLogger.a(3, "OTData", "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                                        zA = sharedPreferencesA.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                                        for (i = 0; i < jSONArrayNames.length(); i++) {
                                            zA = bVar.a(sharedPreferencesA, jSONObject4, zA, jSONObject3, jSONArrayNames.getString(i));
                                        }
                                    }
                                } catch (Exception e2) {
                                    OTLogger.a(6, "OTData", "setGroupConfigChangedFlag template:" + e2);
                                }
                            }
                            bVar.b.a().edit().putString("OT_UI_VALID_GROUP_IDS", JSONObjectInstrumentation.toString(jSONObject)).apply();
                            bVar.b.a().edit().putString("OTT_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject9)).apply();
                            OTLogger.a(3, "OTData", "Always Active categories = " + jSONObject9);
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        bVar = this;
                    }
                }
                bVar = this;
                jSONObject = jSONObject5;
                JSONObject jSONObject14 = jSONObject8;
                if (z) {
                    try {
                        bVar.a(jSONObject10, jSONObject11, jSONObject14, jSONArray4);
                    } catch (JSONException e4) {
                        e = e4;
                        OTLogger.a(6, "OTData", "Error in saveValidUIGroups , message = " + e.getMessage());
                    }
                }
            } catch (JSONException e5) {
                e = e5;
                bVar = this;
                jSONObject = jSONObject5;
                OTLogger.a(6, "OTData", "Error in saveValidUIGroups , message = " + e.getMessage());
                if (!bVar.c.u()) {
                    sharedPreferencesA = bVar.b.a();
                    jSONArrayNames = jSONObject.names();
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                        string = sharedPreferencesA.getString("OT_GROUP_ID_OBJECT", "{}");
                        jSONObject2 = new JSONObject();
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                            jSONObject2 = new JSONObject(string.toLowerCase(Locale.ROOT));
                        }
                        jSONObject3 = jSONObject2;
                        jSONObject4 = new JSONObject();
                        string2 = sharedPreferencesA.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                            jSONObject4 = new JSONObject(string2);
                        }
                        OTLogger.a(3, "OTData", "setGroupConfigChangedFlag groups type:" + jSONObject3);
                        OTLogger.a(3, "OTData", "setGroupConfigChangedFlag consent groups:" + jSONObject4);
                        OTLogger.a(3, "OTData", "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                        zA = sharedPreferencesA.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                        while (i < jSONArrayNames.length()) {
                            zA = bVar.a(sharedPreferencesA, jSONObject4, zA, jSONObject3, jSONArrayNames.getString(i));
                        }
                    }
                }
                bVar.b.a().edit().putString("OT_UI_VALID_GROUP_IDS", JSONObjectInstrumentation.toString(jSONObject)).apply();
                bVar.b.a().edit().putString("OTT_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject9)).apply();
                OTLogger.a(3, "OTData", "Always Active categories = " + jSONObject9);
            }
        } catch (JSONException e6) {
            e = e6;
        }
        if (!bVar.c.u()) {
            sharedPreferencesA = bVar.b.a();
            jSONArrayNames = jSONObject.names();
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                string = sharedPreferencesA.getString("OT_GROUP_ID_OBJECT", "{}");
                jSONObject2 = new JSONObject();
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    jSONObject2 = new JSONObject(string.toLowerCase(Locale.ROOT));
                }
                jSONObject3 = jSONObject2;
                jSONObject4 = new JSONObject();
                string2 = sharedPreferencesA.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    jSONObject4 = new JSONObject(string2);
                }
                OTLogger.a(3, "OTData", "setGroupConfigChangedFlag groups type:" + jSONObject3);
                OTLogger.a(3, "OTData", "setGroupConfigChangedFlag consent groups:" + jSONObject4);
                OTLogger.a(3, "OTData", "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                zA = sharedPreferencesA.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                while (i < jSONArrayNames.length()) {
                    zA = bVar.a(sharedPreferencesA, jSONObject4, zA, jSONObject3, jSONArrayNames.getString(i));
                }
            }
        }
        bVar.b.a().edit().putString("OT_UI_VALID_GROUP_IDS", JSONObjectInstrumentation.toString(jSONObject)).apply();
        bVar.b.a().edit().putString("OTT_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject9)).apply();
        OTLogger.a(3, "OTData", "Always Active categories = " + jSONObject9);
    }

    public void a(JSONArray jSONArray, boolean z, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(this.b.a().getString("OTT_CONSENT_STATUS", "{}"));
            if (!z) {
                a();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() > 0) {
                b(jSONArray, z, jSONObject);
            }
        } catch (Exception e) {
            OTLogger.a(6, "OTData", "error while clearing IAB values on re-consent, err : " + e.getMessage());
        }
        p pVar = new p(this.a);
        OTLogger.a(3, "GoogleVendorHelper", "Resetting user consent on Google vendor list.");
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(pVar.a, "OTT_DEFAULT_USER");
        String string = dVar.a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null);
        JSONObject jSONObject3 = new JSONObject();
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return;
        }
        try {
            jSONObject3 = new JSONObject(string);
        } catch (JSONException e2) {
            OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on clearUserConsent, error = " + e2.getMessage());
        }
        pVar.a(pVar.a, dVar, new JSONObject(), jSONObject3);
    }

    public void a() {
        String string = this.b.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("purposes")) {
                a("purposes", jSONObject);
            }
            if (jSONObject.has("purposeLegitimateInterests")) {
                a("purposeLegitimateInterests", jSONObject);
            }
            if (jSONObject.has("special_feature_opt_ins")) {
                a("special_feature_opt_ins", jSONObject);
            }
            this.b.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", JSONObjectInstrumentation.toString(jSONObject)).apply();
            OTLogger.a(3, "OTData", "iab related values cleared on auto re-consent");
        } catch (JSONException e) {
            OTLogger.a(6, "OTData", "Error when setting IAB default values on auto reconsent," + e.toString());
        }
    }

    public final void b() {
        String string = this.b.a().getString("OTT_CONSENT_STATUS", "");
        String string2 = this.b.a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string3 = this.b.a().getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                jSONObject = new JSONObject(string);
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                JSONArray jSONArrayNames = new JSONObject(string2).names();
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        jSONObject.put(jSONArrayNames.getString(i), 1);
                    }
                }
            }
            new e(this.a).a(jSONObject);
            if (com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                return;
            }
            Context context = this.a;
            JSONObject jSONObject2 = new JSONObject(string3);
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
                return;
            }
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int i2 = jSONObject2.getInt(next);
                    if (2 == i2) {
                        i2 = 1;
                    }
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i2);
                    Intent intent = new Intent(next);
                    intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i2);
                    intent.setPackage(context.getApplicationContext().getPackageName());
                    context.sendBroadcast(intent);
                }
            } catch (JSONException e) {
                OTLogger.a(6, "OTConsentChanges", "error in broadcasting SDK status. err = " + e.getMessage() + " changedConsents = " + JSONObjectInstrumentation.toString(jSONObject2));
            }
        } catch (JSONException e2) {
            OTLogger.a(6, "OTData", "error while broadcasting default consent values : " + e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0570  */
    /* JADX WARN: Code duplicated, block: B:167:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:177:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:194:0x077a  */
    /* JADX WARN: Code duplicated, block: B:196:0x078c  */
    /* JADX WARN: Code duplicated, block: B:198:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:199:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:202:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:203:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:207:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:218:0x081b  */
    /* JADX WARN: Code duplicated, block: B:220:0x0848  */
    /* JADX WARN: Code duplicated, block: B:221:0x084c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0856  */
    /* JADX WARN: Code duplicated, block: B:227:0x085d  */
    /* JADX WARN: Code duplicated, block: B:232:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:235:0x091c  */
    /* JADX WARN: Code duplicated, block: B:237:0x092e  */
    /* JADX WARN: Code duplicated, block: B:240:0x095b A[LOOP:5: B:238:0x0955->B:240:0x095b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x0980  */
    /* JADX WARN: Code duplicated, block: B:244:0x0986  */
    /* JADX WARN: Code duplicated, block: B:248:0x0992  */
    /* JADX WARN: Code duplicated, block: B:250:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:252:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:254:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:256:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:257:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:258:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:259:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:262:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:275:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:277:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:289:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:291:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:292:0x0ae9  */
    /* JADX WARN: Code duplicated, block: B:295:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:297:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:299:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:306:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:309:0x0b9b  */
    /* JADX WARN: Code duplicated, block: B:312:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:314:0x0bbb  */
    /* JADX WARN: Code duplicated, block: B:315:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:318:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:319:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:323:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:325:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:327:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:329:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0c1e  */
    /* JADX WARN: Code duplicated, block: B:335:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:337:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:340:0x0c40  */
    /* JADX WARN: Code duplicated, block: B:343:0x0c47 A[LOOP:9: B:341:0x0c41->B:343:0x0c47, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:351:0x0c80 A[Catch: Exception -> 0x0c8b, TRY_LEAVE, TryCatch #2 {Exception -> 0x0c8b, blocks: (B:349:0x0c77, B:351:0x0c80), top: B:398:0x0c77 }] */
    /* JADX WARN: Code duplicated, block: B:356:0x0cbd  */
    /* JADX WARN: Code duplicated, block: B:359:0x0ccf  */
    /* JADX WARN: Code duplicated, block: B:360:0x0ced  */
    /* JADX WARN: Code duplicated, block: B:363:0x0d14 A[Catch: Exception -> 0x0d58, TryCatch #4 {Exception -> 0x0d58, blocks: (B:361:0x0d03, B:363:0x0d14, B:365:0x0d49, B:371:0x0d64, B:373:0x0d9e, B:377:0x0dae, B:378:0x0dbb), top: B:402:0x0d03 }] */
    /* JADX WARN: Code duplicated, block: B:365:0x0d49 A[Catch: Exception -> 0x0d58, TryCatch #4 {Exception -> 0x0d58, blocks: (B:361:0x0d03, B:363:0x0d14, B:365:0x0d49, B:371:0x0d64, B:373:0x0d9e, B:377:0x0dae, B:378:0x0dbb), top: B:402:0x0d03 }] */
    /* JADX WARN: Code duplicated, block: B:368:0x0d5b  */
    /* JADX WARN: Code duplicated, block: B:370:0x0d63  */
    /* JADX WARN: Code duplicated, block: B:373:0x0d9e A[Catch: Exception -> 0x0d58, TryCatch #4 {Exception -> 0x0d58, blocks: (B:361:0x0d03, B:363:0x0d14, B:365:0x0d49, B:371:0x0d64, B:373:0x0d9e, B:377:0x0dae, B:378:0x0dbb), top: B:402:0x0d03 }] */
    /* JADX WARN: Code duplicated, block: B:374:0x0da9  */
    /* JADX WARN: Code duplicated, block: B:376:0x0dad  */
    /* JADX WARN: Code duplicated, block: B:438:0x0a5c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x0c0f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:443:0x0c0f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x0c0f A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:299:0x0b14, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:306:0x0b65, please report this as an issue */
    public final boolean a(JSONObject jSONObject, boolean z) {
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        w wVar;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        Context context;
        String str25;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferencesA;
        Boolean bool;
        String str26;
        String str27;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        Context context2;
        SharedPreferences sharedPreferences2;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        boolean z5;
        JSONArray jSONArray3;
        String string;
        Iterator<String> itKeys;
        JSONArray jSONArray4;
        JSONObject jSONObject2;
        int i;
        JSONObject jSONObjectE;
        String string2;
        JSONObject jSONObject3;
        JSONArray jSONArray5;
        boolean zA;
        int i2;
        JSONObject jSONObject4;
        JSONArray jSONArrayNames;
        int i3;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        String string3;
        String string4;
        Locale locale;
        String string5;
        String string6;
        long j;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        String string7;
        com.onetrust.otpublishers.headless.Internal.b bVar;
        JSONObject jSONObject10;
        String str28;
        String str29;
        String str30;
        String str31;
        int i4;
        String str32;
        JSONArray jSONArray6;
        String string8;
        JSONObject jSONObject11;
        String string9;
        JSONObject jSONObject12;
        int i5;
        ArrayList arrayList;
        int i6;
        String str33;
        String str34;
        String str35;
        String str36;
        String strOptString;
        String str37;
        int iA;
        String str38;
        JSONObject jSONObject13;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar3;
        JSONArray jSONArray7;
        JSONArray jSONArray8;
        String str39;
        String str40;
        String str41;
        q qVar;
        String str42;
        boolean z7;
        JSONObject jSONObject14;
        int i7;
        String str43 = "culture";
        String str44 = "DomainData";
        if (!jSONObject.getJSONObject("culture").has("DomainData")) {
            return false;
        }
        boolean zA2 = this.b.a().getBoolean("IS_IAB2_TEMPLATE", false);
        boolean z8 = this.b.a().getBoolean("IS_IAB2_V2_TEMPLATE", false);
        String strOptString2 = jSONObject.getJSONObject("culture").getJSONObject("DomainData").optString("IabType");
        if (d.a(strOptString2)) {
            boolean zD = com.onetrust.otpublishers.headless.Internal.b.d(strOptString2);
            z2 = z && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(zD)).getString("globalVendorListUrl"));
            this.b.a().edit().putBoolean("IS_IAB2_TEMPLATE", true).apply();
            zA2 = a(zA2, z8, zD);
        } else {
            this.b.a().edit().putBoolean("IS_IAB2_TEMPLATE", false).apply();
            this.b.a().edit().putBoolean("IS_IAB2_V2_TEMPLATE", false).apply();
            this.b.a().edit().putBoolean("IS_IAB2_V0_TEMPLATE", false).apply();
            z2 = false;
        }
        boolean z9 = zA2;
        JSONObject jSONObjectE2 = this.c.e();
        boolean z10 = (!jSONObjectE2.has("LegIntSettings") || jSONObjectE2.isNull("LegIntSettings")) ? false : jSONObjectE2.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
        JSONArray jSONArray9 = new JSONArray();
        JSONArray jSONArray10 = new JSONArray();
        String str45 = "Groups";
        boolean zHas = jSONObject.getJSONObject("culture").getJSONObject("DomainData").has("Groups");
        String str46 = "OTT_PARENT_GROUPS";
        boolean z11 = z10;
        boolean z12 = z2;
        String str47 = ClientStateIndication.Inactive.ELEMENT;
        String str48 = "always";
        String str49 = "OTT_INTERNAL_PURPOSE_GROUP_MAP";
        String str50 = "IsIabPurpose";
        String str51 = "FirstPartyCookies";
        String str52 = "HasConsentOptOut";
        String str53 = "Status";
        String str54 = "ShowInPopup";
        String str55 = "CustomGroupId";
        try {
            if (zHas) {
                JSONArray jSONArray11 = jSONArray9;
                JSONArray jSONArray12 = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
                if (jSONArray12.length() > 0) {
                    String str56 = "OT_ACTIVE_PROFILE_ID";
                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = this.c;
                    eVar.getClass();
                    str45 = "Groups";
                    HashMap map = new HashMap();
                    str44 = "DomainData";
                    int i8 = 0;
                    while (i8 < jSONArray12.length()) {
                        try {
                            JSONObject jSONObject15 = (JSONObject) jSONArray12.get(i8);
                            if (jSONObject15.has("CustomGroupId")) {
                                i7 = i8;
                                try {
                                    map.put(jSONObject15.getString("CustomGroupId"), jSONObject15.has("Parent") ? jSONObject15.getString("Parent") : "");
                                } catch (JSONException e) {
                                    e = e;
                                    OTLogger.a(6, "OTSPUtils", "JSON exception = " + e.toString());
                                }
                            } else {
                                i7 = i8;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            i7 = i8;
                        }
                        i8 = i7 + 1;
                    }
                    HashMap map2 = new HashMap();
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        String str57 = (String) it.next();
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(str57)) {
                            Iterator it2 = it;
                            String str58 = (String) map.get(str57);
                            if (str58 != null && !com.onetrust.otpublishers.headless.Internal.b.c(str58)) {
                                String str59 = str43;
                                if (map2.get(str58) == null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(str57);
                                    map2.put(str58, arrayList2);
                                    it = it2;
                                    str43 = str59;
                                } else {
                                    List list = (List) map2.get(str58);
                                    Objects.requireNonNull(list);
                                    list.add(str57);
                                }
                            }
                            it = it2;
                        }
                    }
                    str43 = str43;
                    JSONObject jSONObject16 = new JSONObject((Map<?, ?>) map2);
                    JSONObject jSONObject17 = new JSONObject((Map<?, ?>) map);
                    eVar.a.a().edit().putString("DOMAIN_PARENT_ID_MAP", JSONObjectInstrumentation.toString(jSONObject17)).apply();
                    eVar.a.a().edit().putString("OTT_PARENT_GROUPS", JSONObjectInstrumentation.toString(jSONObject16)).apply();
                    eVar.a.a().edit().putString("OTT_PARENT_CHILD_GROUPS", JSONObjectInstrumentation.toString(jSONObject16)).apply();
                    OTLogger.a(4, "OTSPUtils", "parent groups : " + JSONObjectInstrumentation.toString(jSONObject16));
                    OTLogger.a(4, "OTSPUtils", "parent map = " + JSONObjectInstrumentation.toString(jSONObject17));
                    String string10 = this.b.a().getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", null);
                    OTLogger.a(3, "ContentValues", "saved Purpose - Group map:" + string10);
                    if (com.onetrust.otpublishers.headless.Internal.b.c(string10)) {
                        jSONObject13 = new JSONObject();
                    } else {
                        jSONObject13 = new JSONObject(string10);
                        this.e = true;
                    }
                    JSONObject jSONObject18 = jSONObject13;
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(this.a);
                    JSONObject jSONObject19 = new JSONObject();
                    JSONObject jSONObject20 = new JSONObject();
                    JSONObject jSONObject21 = new JSONObject();
                    JSONObject jSONObject22 = new JSONObject();
                    JSONObject jSONObject23 = new JSONObject();
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = oTPublishersHeadlessSDK;
                    JSONObject jSONObject24 = new JSONObject();
                    String str60 = "OTT_PARENT_GROUPS";
                    this.f = new JSONArray();
                    this.g = new JSONArray();
                    JSONObject jSONObject25 = jSONObject18;
                    int i9 = 0;
                    while (true) {
                        String str61 = str49;
                        JSONObject jSONObject26 = jSONObject22;
                        JSONObject jSONObject27 = jSONObject21;
                        if (i9 < jSONArray12.length()) {
                            JSONArray jSONArray13 = jSONArray11;
                            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = oTPublishersHeadlessSDK2;
                            JSONObject jSONObject28 = new JSONObject();
                            JSONObject jSONObject29 = jSONArray12.getJSONObject(i9);
                            JSONObject jSONObject30 = jSONObject20;
                            if (jSONObject29.getBoolean("IsIabPurpose")) {
                                jSONArray7 = jSONArray12;
                            } else {
                                jSONArray8 = jSONArray12;
                                if (jSONObject29.getString(str53).contains(str48) || jSONObject29.getJSONArray("FirstPartyCookies").length() <= 0) {
                                    jSONArray7 = jSONArray8;
                                } else {
                                    jSONArray13 = jSONArray13;
                                    str56 = str56;
                                    str60 = str60;
                                    i9 = i9;
                                    a(jSONArray13, jSONArray8, jSONObject25, oTPublishersHeadlessSDK3, i9, jSONObject28, jSONArray10);
                                }
                                str41 = str52;
                                str40 = str54;
                                if (jSONObject29.getString(str53).contains(str48)) {
                                    jSONObject14 = jSONObject27;
                                    if (jSONObject29.getJSONArray("FirstPartyCookies").length() <= 0 && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject29.optString("PurposeId"))) {
                                        jSONObject28.put("Id", jSONObject29.optString("PurposeId"));
                                        jSONObject28.put("TransactionType", "NO_CHOICE");
                                        jSONArray13.put(jSONObject28);
                                        JSONObject jSONObject31 = new JSONObject();
                                        jSONObject31.put("Id", jSONObject29.optString("PurposeId"));
                                        jSONObject31.put("TransactionType", "NO_CHOICE");
                                        jSONArray10.put(jSONObject31);
                                    }
                                    if (!jSONObject29.getBoolean("IsIabPurpose") && jSONObject29.getBoolean(str40) && d.a(jSONObject29, this.h) && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject29.optString("PurposeId"))) {
                                        jSONObject28.put("Id", jSONObject29.optString("PurposeId"));
                                        jSONObject28.put("TransactionType", "NO_CHOICE");
                                        jSONArray13.put(jSONObject28);
                                        JSONObject jSONObject32 = new JSONObject();
                                        jSONObject32.put("Id", jSONObject29.optString("PurposeId"));
                                        jSONObject32.put("TransactionType", "NO_CHOICE");
                                        jSONArray10.put(jSONObject32);
                                    }
                                } else {
                                    str48 = str48;
                                    str53 = str53;
                                    jSONObject14 = jSONObject27;
                                }
                                i9++;
                                str55 = str55;
                                jSONObject24 = jSONObject24;
                                str48 = str48;
                                str53 = str53;
                                jSONObject21 = jSONObject14;
                                jSONObject20 = jSONObject30;
                                str60 = str60;
                                str56 = str56;
                                str52 = str41;
                                jSONArray10 = jSONArray10;
                                str54 = str40;
                                oTPublishersHeadlessSDK2 = oTPublishersHeadlessSDK3;
                                str49 = str61;
                                jSONObject22 = jSONObject26;
                                jSONArray11 = jSONArray13;
                                jSONArray12 = jSONArray8;
                            }
                            if (jSONObject29.getBoolean("IsIabPurpose")) {
                                if (d.a(jSONObject29, this.h)) {
                                    String strOptString3 = jSONObject29.optString("Type");
                                    strOptString3.getClass();
                                    byte b = -1;
                                    switch (strOptString3.hashCode()) {
                                        case -1707240697:
                                            jSONArray8 = jSONArray7;
                                            if (strOptString3.equals("IAB2_PURPOSE")) {
                                                b = 0;
                                            }
                                            break;
                                        case -1398924213:
                                            jSONArray8 = jSONArray7;
                                            if (strOptString3.equals("IAB2V2_SPL_FEATURE")) {
                                                b = 1;
                                            }
                                            break;
                                        case -1204056157:
                                            jSONArray8 = jSONArray7;
                                            if (strOptString3.equals("IAB2V2_PURPOSE")) {
                                                b = 2;
                                            }
                                            break;
                                        case -780650931:
                                            jSONArray8 = jSONArray7;
                                            if (strOptString3.equals("IAB2V2_STACK")) {
                                                b = 3;
                                            }
                                            break;
                                        case -311964241:
                                            jSONArray8 = jSONArray7;
                                            if (strOptString3.equals("IAB2_SPL_FEATURE")) {
                                                b = 4;
                                            }
                                            break;
                                        case 304857777:
                                            jSONArray8 = jSONArray7;
                                            if (strOptString3.equals("IAB2_STACK")) {
                                                b = 5;
                                            }
                                            break;
                                        default:
                                            jSONArray8 = jSONArray7;
                                            break;
                                    }
                                    switch (b) {
                                        case 0:
                                        case 2:
                                            str39 = "purposes";
                                            break;
                                        case 1:
                                        case 4:
                                            str39 = "special_feature_opt_ins";
                                            break;
                                        case 3:
                                        case 5:
                                            str39 = "stacks";
                                            break;
                                        default:
                                            str39 = null;
                                            break;
                                    }
                                    JSONObject jSONObject33 = jSONObject25;
                                    q qVar2 = new q(this.a);
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(str39) || !jSONObject29.has(str55)) {
                                        jSONArray8 = jSONArray8;
                                        jSONObject25 = jSONObject33;
                                    } else {
                                        String strB = q.b(jSONObject29.getString(str55));
                                        if (str39.equals("purposes")) {
                                            str40 = str54;
                                            if (jSONObject29.getBoolean(str40)) {
                                                String str62 = str39;
                                                String str63 = str52;
                                                if (jSONObject29.optBoolean(str63, false)) {
                                                    qVar = qVar2;
                                                    str42 = strB;
                                                    jSONObject19.put(str42, qVar.a(strB, str62, jSONObject29.getString(str53), this.b, true));
                                                } else {
                                                    qVar = qVar2;
                                                    str42 = strB;
                                                }
                                                jSONObject24.put(jSONObject29.getString(str55), str62);
                                                if (str42.equals("1")) {
                                                    z7 = false;
                                                    this.b.a().edit().putInt("OT_IAB_PURPOSEONETREATMENT", 0).apply();
                                                } else {
                                                    z7 = false;
                                                }
                                                if (jSONObject29.optBoolean("HasLegIntOptOut", z7) && z11) {
                                                    jSONObject23.put(str42, qVar.a(str42, "purposeLegitimateInterests", jSONObject29.optBoolean("HasLegIntOptOut", z7) ? "active" : str47, this.b, true));
                                                }
                                                JSONArray jSONArray14 = jSONArray8;
                                                a(jSONArray13, jSONArray14, jSONObject33, oTPublishersHeadlessSDK3, i9, jSONObject28, jSONArray10);
                                                jSONArray8 = jSONArray14;
                                                jSONObject25 = jSONObject33;
                                                JSONArray jSONArray15 = this.g;
                                                if (!jSONObject29.optBoolean(str63, false) && jSONObject29.has("PurposeId")) {
                                                    jSONArray15.put(jSONObject29.getString("PurposeId"));
                                                }
                                                str41 = str63;
                                                jSONArray13 = jSONArray13;
                                            } else {
                                                jSONObject25 = jSONObject33;
                                            }
                                        } else {
                                            jSONObject25 = jSONObject33;
                                            str40 = str54;
                                        }
                                        str41 = str52;
                                        if (str39.equals("special_feature_opt_ins") && jSONObject29.getBoolean(str40)) {
                                            String str64 = str39;
                                            jSONObject30.put(strB, qVar2.a(strB, str64, jSONObject29.getString(str53), this.b, true));
                                            jSONObject24.put(jSONObject29.getString(str55), str64);
                                            jSONArray13 = jSONArray13;
                                            a(jSONArray13, jSONArray8, jSONObject25, oTPublishersHeadlessSDK3, i9, jSONObject28, jSONArray10);
                                            jSONArray10 = jSONArray10;
                                        } else {
                                            String str65 = str39;
                                            jSONArray13 = jSONArray13;
                                            jSONArray10 = jSONArray10;
                                            jSONObject24 = jSONObject24;
                                            jSONObject28 = jSONObject28;
                                            if (str65.equals("stacks")) {
                                                jSONObject27 = jSONObject27;
                                                jSONObject27.put(strB, qVar2.a(strB, str65, jSONObject29.getString(str53), this.b, true));
                                            } else {
                                                jSONObject27 = jSONObject27;
                                            }
                                        }
                                    }
                                } else {
                                    this.f.put(jSONObject29.optString("PurposeId"));
                                    jSONArray8 = jSONArray7;
                                    jSONObject25 = jSONObject25;
                                }
                                str41 = str52;
                                str40 = str54;
                                jSONArray13 = jSONArray13;
                            } else {
                                jSONArray8 = jSONArray7;
                                jSONObject25 = jSONObject25;
                                str41 = str52;
                                str40 = str54;
                            }
                            if (jSONObject29.getString(str53).contains(str48)) {
                                jSONObject14 = jSONObject27;
                                if (jSONObject29.getJSONArray("FirstPartyCookies").length() <= 0) {
                                }
                                if (!jSONObject29.getBoolean("IsIabPurpose")) {
                                }
                            } else {
                                str48 = str48;
                                str53 = str53;
                                jSONObject14 = jSONObject27;
                            }
                            i9++;
                            str55 = str55;
                            jSONObject24 = jSONObject24;
                            str48 = str48;
                            str53 = str53;
                            jSONObject21 = jSONObject14;
                            jSONObject20 = jSONObject30;
                            str60 = str60;
                            str56 = str56;
                            str52 = str41;
                            jSONArray10 = jSONArray10;
                            str54 = str40;
                            oTPublishersHeadlessSDK2 = oTPublishersHeadlessSDK3;
                            str49 = str61;
                            jSONObject22 = jSONObject26;
                            jSONArray11 = jSONArray13;
                            jSONArray12 = jSONArray8;
                        } else {
                            JSONArray jSONArray16 = jSONArray10;
                            JSONObject jSONObject34 = jSONObject24;
                            str55 = str55;
                            jSONArray9 = jSONArray11;
                            String str66 = str56;
                            str4 = str52;
                            str46 = str60;
                            str7 = str48;
                            str9 = str54;
                            str10 = str53;
                            jSONObject26.put("purposes", jSONObject19);
                            jSONObject26.put("purposeLegitimateInterests", jSONObject23);
                            jSONObject26.put("special_feature_opt_ins", jSONObject20);
                            jSONObject26.put("stacks", jSONObject27);
                            Context context3 = this.a;
                            StringBuilder sb = new StringBuilder();
                            str2 = "com.onetrust.otpublishers.headless.preference";
                            sb.append(str2);
                            str3 = "OTT_DEFAULT_USER";
                            sb.append(str3);
                            SharedPreferences sharedPreferences3 = context3.getSharedPreferences(sb.toString(), 0);
                            str11 = "OT_ENABLE_MULTI_PROFILE";
                            if (u.a(context3.getSharedPreferences(str2 + str3, 0).getString(str11, Boolean.FALSE.toString()), false)) {
                                str5 = "";
                                str8 = str66;
                                fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences3, sharedPreferences3.getString(str8, str5));
                                z6 = true;
                            } else {
                                str5 = "";
                                str8 = str66;
                                z6 = false;
                                fVar3 = null;
                            }
                            if (z6) {
                                sharedPreferences3 = fVar3;
                            }
                            str = "IS_IAB2_TEMPLATE";
                            if (sharedPreferences3.getBoolean(str, false)) {
                                this.b.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", JSONObjectInstrumentation.toString(jSONObject26)).apply();
                            }
                            str6 = str61;
                            this.b.a().edit().putString(str6, JSONObjectInstrumentation.toString(jSONObject25)).apply();
                            OTLogger.a(3, "ContentValues", "new Purpose - Group map : " + this.b.a().getString(str6, null));
                            this.b.a().edit().putString("OT_IAB_PURPOSE_TYPES", JSONObjectInstrumentation.toString(jSONObject34)).apply();
                            this.b.a().edit().putString("OT_CL_DEFAULT_TRANSACTION_VALUES", JSONArrayInstrumentation.toString(jSONArray16)).apply();
                        }
                    }
                } else {
                    jSONArray9 = jSONArray11;
                }
                wVar = new w(this.a);
                jSONArray = new JSONArray();
                jSONArray2 = jSONArray9;
                str12 = str43;
                str13 = str8;
                str14 = str44;
                str15 = str11;
                str16 = str45;
                if (jSONObject.getJSONObject(str12).getJSONObject(str14).has(str16)) {
                    jSONArray6 = jSONObject.getJSONObject(str12).getJSONObject(str14).getJSONArray(str16);
                    if (jSONArray6.length() > 0) {
                        string8 = wVar.a.getString("OTT_INTERNAL_SDK_GROUP_MAP", null);
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string8)) {
                            jSONObject11 = new JSONObject();
                        } else {
                            jSONObject11 = new JSONObject(string8);
                        }
                        string9 = wVar.a.getString("OT_INTERNAL_SDK_STATUS_MAP", str5);
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string9)) {
                            jSONObject12 = new JSONObject();
                        } else {
                            jSONObject12 = new JSONObject(string9);
                        }
                        i5 = 0;
                        while (i5 < jSONArray6.length()) {
                            arrayList = new ArrayList();
                            String str67 = str6;
                            String str68 = str9;
                            if ((jSONArray6.getJSONObject(i5).has("ShowSDKListLink") || jSONArray6.getJSONObject(i5).getBoolean("ShowSDKListLink")) && jSONArray6.getJSONObject(i5).getJSONArray(str51).length() > 0) {
                                i6 = 0;
                                while (i6 < jSONArray6.getJSONObject(i5).getJSONArray(str51).length()) {
                                    int i10 = i6;
                                    strOptString = jSONArray6.getJSONObject(i5).getJSONArray(str51).getJSONObject(i6).optString("SdkId");
                                    arrayList.add(strOptString);
                                    String str69 = str51;
                                    str37 = str10;
                                    String str70 = str50;
                                    if (jSONArray6.getJSONObject(i5).optString(str37).contains(str7)) {
                                        str38 = str47;
                                        iA = 2;
                                    } else {
                                        iA = wVar.a(strOptString, true);
                                        if (-1 != iA || 2 == iA) {
                                            str38 = str47;
                                            iA = !jSONArray6.getJSONObject(i5).optString(str37).equals(str38) ? 1 : 0;
                                        } else {
                                            str38 = str47;
                                        }
                                    }
                                    jSONObject12.put(strOptString, iA);
                                    jSONObject11.put(jSONArray6.getJSONObject(i5).optString(str55), arrayList);
                                    str47 = str38;
                                    i6 = i10 + 1;
                                    str50 = str70;
                                    str10 = str37;
                                    str51 = str69;
                                }
                                str33 = str51;
                                str34 = str47;
                                str35 = str10;
                                str36 = str50;
                                OTLogger.a(4, "SdkListHelper", "Saving SDK Status map = " + jSONObject12);
                                wVar.a.edit().putString("OT_INTERNAL_SDK_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObject12)).apply();
                                jSONArray.put(jSONObject11);
                            } else {
                                str33 = str51;
                                str34 = str47;
                                str35 = str10;
                                str36 = str50;
                            }
                            i5++;
                            str55 = str55;
                            str47 = str34;
                            str9 = str68;
                            str50 = str36;
                            str6 = str67;
                            str10 = str35;
                            str51 = str33;
                        }
                        str17 = str6;
                        str18 = str51;
                        str19 = str9;
                        str20 = str55;
                        str21 = str47;
                        str22 = str10;
                        str23 = str50;
                        wVar.a.edit().putString("OTT_INTERNAL_SDK_GROUP_MAP", JSONObjectInstrumentation.toString(jSONObject11)).apply();
                    } else {
                        str17 = str6;
                        str18 = "FirstPartyCookies";
                        str19 = str9;
                        str20 = str55;
                        str21 = str47;
                        str22 = str10;
                        str23 = "IsIabPurpose";
                    }
                } else {
                    str17 = str6;
                    str18 = "FirstPartyCookies";
                    str19 = str9;
                    str20 = str55;
                    str21 = str47;
                    str22 = str10;
                    str23 = "IsIabPurpose";
                }
                if (jSONObject.getJSONObject(str12).getJSONObject(str14).has(str16)) {
                    jSONArray3 = jSONObject.getJSONObject(str12).getJSONObject(str14).getJSONArray(str16);
                    if (jSONArray3.length() > 0) {
                        string = this.b.a().getString("OTT_CONSENT_STATUS", null);
                        itKeys = new JSONObject(this.b.a().getString(str46, null)).keys();
                        jSONArray4 = new JSONArray();
                        while (itKeys.hasNext()) {
                            jSONArray4.put(itKeys.next());
                        }
                        this.b.a().edit().putString("OTT_CONSENTABLE_PARENT_GROUPS", JSONArrayInstrumentation.toString(jSONArray4)).apply();
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                            jSONObject2 = new JSONObject();
                        } else {
                            jSONObject2 = new JSONObject(string);
                        }
                        i = 0;
                        while (i < jSONArray3.length()) {
                            jSONObject10 = jSONArray3.getJSONObject(i);
                            if (jSONObject2.has(jSONObject10.optString(str20))) {
                                str28 = str18;
                                str29 = str16;
                                str30 = str23;
                            } else {
                                str30 = str23;
                                if (jSONObject10.getBoolean(str30)) {
                                    str28 = str18;
                                    str29 = str16;
                                } else {
                                    str29 = str16;
                                    str32 = str7;
                                    if (jSONObject10.getString(str22).contains(str32)) {
                                        str28 = str18;
                                        str7 = str32;
                                    } else {
                                        str28 = str18;
                                        str7 = str32;
                                        if (jSONObject10.getJSONArray(str28).length() > 0) {
                                            str23 = str30;
                                            str31 = str4;
                                        }
                                        jSONObject2.put(jSONObject10.optString(str20), !jSONObject10.getString(str22).equals(str21) ? 1 : 0);
                                        i4 = 0;
                                        while (i4 < jSONArray4.length()) {
                                            String str71 = str31;
                                            if (!jSONArray4.getString(i4).equals(jSONArray3.getJSONObject(i).optString(str20)) && !jSONObject2.has(jSONArray3.getJSONObject(i).optString(str20))) {
                                                jSONObject2.put(jSONArray4.getString(i4), !jSONArray3.getJSONObject(i).getString(str22).equals(str21) ? 1 : 0);
                                            }
                                            i4++;
                                            str31 = str71;
                                        }
                                        str4 = str31;
                                        i++;
                                        str18 = str28;
                                        str16 = str29;
                                    }
                                }
                            }
                            if (d.a(jSONObject10, this.h) || jSONObject2.has(jSONObject10.optString(str20)) || !jSONObject10.optBoolean(str30, false)) {
                                str23 = str30;
                                str31 = str4;
                            } else {
                                str23 = str30;
                                str31 = str4;
                                if (jSONObject10.optBoolean(str19, false) && jSONObject10.optBoolean(str31, false)) {
                                    jSONObject2.put(jSONObject10.optString(str20), !jSONObject10.getString(str22).equals(str21) ? 1 : 0);
                                }
                            }
                            i4 = 0;
                            while (i4 < jSONArray4.length()) {
                                String str72 = str31;
                                if (!jSONArray4.getString(i4).equals(jSONArray3.getJSONObject(i).optString(str20))) {
                                }
                                i4++;
                                str31 = str72;
                            }
                            str4 = str31;
                            i++;
                            str18 = str28;
                            str16 = str29;
                        }
                        str24 = str16;
                        jSONObjectE = this.c.e();
                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).a(jSONObjectE) && this.i.a(jSONObjectE)) {
                            a(jSONArray3, true, jSONObject2);
                        }
                        OTLogger.a(3, "OTData", "valid groups : " + jSONObject2);
                        this.c.a.a().edit().putBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", a(jSONObject)).apply();
                        if (com.onetrust.otpublishers.headless.Internal.b.a(this.c.a.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false)) {
                            string2 = this.b.a().getString(str17, null);
                            if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                                jSONObject3 = new JSONObject();
                            } else {
                                jSONObject3 = new JSONObject(string2);
                            }
                            jSONArray5 = new JSONArray();
                            if (jSONObject.has("profile")) {
                                jSONObject8 = jSONObject.getJSONObject("profile");
                                if (jSONObject8.has("sync")) {
                                    jSONObject9 = jSONObject8.getJSONObject("sync");
                                    if (jSONObject9.has("allPurposesUpdatedAfterSync")) {
                                        string7 = jSONObject9.getString("allPurposesUpdatedAfterSync");
                                        OTLogger.a(4, "OTData", "Storing allPurposesUpdatedAfterSync = " + string7);
                                        this.b.a().edit().putString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", string7).apply();
                                        bVar = new com.onetrust.otpublishers.headless.Internal.b();
                                        if (u.a(string7, false) && bVar.a(this.a) < 1) {
                                            bVar.a(this.a, 2);
                                        }
                                    }
                                    if (jSONObject9.has("eTag")) {
                                        String string11 = jSONObject9.getString("eTag");
                                        OTLogger.a(4, "OTData", "Storing ETag = " + string11);
                                        this.b.a().edit().putString("OT_ProfileSyncETag", string11).apply();
                                    }
                                    if (jSONObject9.has("preferences")) {
                                        jSONArray5 = jSONObject9.getJSONArray("preferences");
                                    }
                                }
                            }
                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray5)) {
                                zA = false;
                            } else {
                                string6 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(string6);
                                }
                                if (j == 0) {
                                    zA = true;
                                } else {
                                    zA = false;
                                }
                            }
                            for (i2 = 0; i2 < jSONArray5.length(); i2++) {
                                jSONObject7 = jSONArray5.getJSONObject(i2);
                                string3 = jSONObject7.getString("id");
                                string4 = jSONObject7.getString("status");
                                if (com.onetrust.otpublishers.headless.Internal.b.a(jSONObject7.getString("updatedAfterSync"), false)) {
                                    locale = Locale.ENGLISH;
                                    if (jSONObject3.has(string3.toUpperCase(locale))) {
                                        string5 = jSONObject3.getString(string3.toUpperCase(locale));
                                        if (jSONObject2.has(string5)) {
                                            zA = a(jSONObject2, string3, string4, string5, zA);
                                        }
                                    }
                                }
                            }
                            jSONObject4 = new JSONObject();
                            if (jSONObject.has("profile")) {
                                jSONObject5 = jSONObject.getJSONObject("profile");
                                if (jSONObject5.has("sync")) {
                                    jSONObject6 = jSONObject5.getJSONObject("sync");
                                    if (jSONObject6.has("parentToggleState")) {
                                        jSONObject4 = jSONObject6.getJSONObject("parentToggleState");
                                    }
                                }
                            }
                            jSONArrayNames = jSONObject4.names();
                            if (jSONArrayNames != null) {
                                for (i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                                    String string12 = jSONArrayNames.getString(i3);
                                    zA = a(jSONObject2, string12, jSONObject4.getString(string12), zA);
                                }
                            }
                            a(zA);
                            try {
                                d(jSONObject);
                            } catch (Exception e3) {
                                OTLogger.a(6, "OTData", "UCP profile sync, error message = " + e3.getMessage());
                            }
                        }
                        try {
                            if (this.c.k() < 3) {
                                new s(this.a).a(jSONObject2);
                            }
                        } catch (Exception e4) {
                            OTLogger.a(6, "OTData", "Migration Handler exception, error message = " + e4.getMessage());
                        }
                        this.b.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                    } else {
                        str24 = str16;
                    }
                } else {
                    str24 = str16;
                }
                if (!jSONObject.getJSONObject(str12).getJSONObject(str14).optBoolean("IsConsentLoggingEnabled")) {
                    OTLogger.a(5, "OTData", "Consent Logging not enabled");
                    this.c.a.a().edit().putBoolean("OT_CONSENT_LOG_ENABLED", false).apply();
                } else {
                    this.c.a.a().edit().putBoolean("OT_CONSENT_LOG_ENABLED", true).apply();
                    try {
                        if (z9 != this.b.a().getBoolean(str, false)) {
                            context = this.a;
                            StringBuilder sb2 = new StringBuilder();
                            String str73 = str2;
                            sb2.append(str73);
                            str25 = str3;
                            sb2.append(str25);
                            sharedPreferences = context.getSharedPreferences(sb2.toString(), 0);
                            sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, str25, false).a();
                            bool = Boolean.FALSE;
                            if (u.a(sharedPreferencesA.getString(str15, bool.toString()), false)) {
                                str26 = str13;
                                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString(str26, str27));
                                z3 = true;
                            } else {
                                str26 = str13;
                                z3 = false;
                                fVar = null;
                            }
                            if (z3) {
                                str27 = str5;
                                str27 = str5;
                                sharedPreferences = fVar;
                            }
                            str27 = str5;
                            str27 = str5;
                            sharedPreferences.edit().putString("consentPayload", str27).apply();
                            context2 = this.a;
                            sharedPreferences2 = context2.getSharedPreferences(str73 + str25, 0);
                            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, str25, false).a().getString(str15, bool.toString()), false)) {
                                fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences2, sharedPreferences2.getString(str26, str27));
                                z4 = true;
                            } else {
                                z4 = false;
                                fVar2 = null;
                            }
                            if (z4) {
                                sharedPreferences2 = fVar2;
                            }
                            sharedPreferences2.edit().putString("OT_CL_DEFAULT_PAYLOAD", str27).apply();
                        }
                        new c(this.b).a(jSONObject, jSONArray2, this.a);
                    } catch (Exception e5) {
                        OTLogger.a(6, "OTData", "could not parse consent logging data. Error message = " + e5.getMessage());
                    }
                }
                z5 = this.h;
                if (jSONObject.getJSONObject(str12).has(str14) && jSONObject.getJSONObject(str12).getJSONObject(str14).has(str24)) {
                    c.a(jSONObject, z5);
                }
                this.b.a().edit().putString("OTT_FORMATTED_DATA_TO_RETURN", JSONObjectInstrumentation.toString(jSONObject)).apply();
                return z12;
            }
            if (jSONObject.getJSONObject(str12).has(str14)) {
                c.a(jSONObject, z5);
            }
        } catch (JSONException e6) {
            OTLogger.a(6, "AppDataParser", "error while formatting groups with err = " + e6.getMessage());
        }
        str = "IS_IAB2_TEMPLATE";
        str2 = "com.onetrust.otpublishers.headless.preference";
        str3 = "OTT_DEFAULT_USER";
        str4 = str52;
        str5 = "";
        str6 = "OTT_INTERNAL_PURPOSE_GROUP_MAP";
        str7 = "always";
        str8 = "OT_ACTIVE_PROFILE_ID";
        str9 = str54;
        str10 = "Status";
        str11 = "OT_ENABLE_MULTI_PROFILE";
        wVar = new w(this.a);
        jSONArray = new JSONArray();
        jSONArray2 = jSONArray9;
        str12 = str43;
        str13 = str8;
        str14 = str44;
        str15 = str11;
        str16 = str45;
        if (jSONObject.getJSONObject(str12).getJSONObject(str14).has(str16)) {
            jSONArray6 = jSONObject.getJSONObject(str12).getJSONObject(str14).getJSONArray(str16);
            if (jSONArray6.length() > 0) {
                string8 = wVar.a.getString("OTT_INTERNAL_SDK_GROUP_MAP", null);
                if (com.onetrust.otpublishers.headless.Internal.b.c(string8)) {
                    jSONObject11 = new JSONObject(string8);
                } else {
                    jSONObject11 = new JSONObject();
                }
                string9 = wVar.a.getString("OT_INTERNAL_SDK_STATUS_MAP", str5);
                if (com.onetrust.otpublishers.headless.Internal.b.c(string9)) {
                    jSONObject12 = new JSONObject(string9);
                } else {
                    jSONObject12 = new JSONObject();
                }
                i5 = 0;
                while (i5 < jSONArray6.length()) {
                    arrayList = new ArrayList();
                    String str610 = str6;
                    String str611 = str9;
                    if (jSONArray6.getJSONObject(i5).has("ShowSDKListLink")) {
                        i6 = 0;
                        while (i6 < jSONArray6.getJSONObject(i5).getJSONArray(str51).length()) {
                            int i11 = i6;
                            strOptString = jSONArray6.getJSONObject(i5).getJSONArray(str51).getJSONObject(i6).optString("SdkId");
                            arrayList.add(strOptString);
                            String str612 = str51;
                            str37 = str10;
                            String str74 = str50;
                            if (jSONArray6.getJSONObject(i5).optString(str37).contains(str7)) {
                                str38 = str47;
                                iA = 2;
                            } else {
                                iA = wVar.a(strOptString, true);
                                if (-1 != iA) {
                                    str38 = str47;
                                    iA = !jSONArray6.getJSONObject(i5).optString(str37).equals(str38) ? 1 : 0;
                                } else {
                                    str38 = str47;
                                    iA = !jSONArray6.getJSONObject(i5).optString(str37).equals(str38) ? 1 : 0;
                                }
                            }
                            jSONObject12.put(strOptString, iA);
                            jSONObject11.put(jSONArray6.getJSONObject(i5).optString(str55), arrayList);
                            str47 = str38;
                            i6 = i11 + 1;
                            str50 = str74;
                            str10 = str37;
                            str51 = str612;
                        }
                        str33 = str51;
                        str34 = str47;
                        str35 = str10;
                        str36 = str50;
                        OTLogger.a(4, "SdkListHelper", "Saving SDK Status map = " + jSONObject12);
                        wVar.a.edit().putString("OT_INTERNAL_SDK_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObject12)).apply();
                        jSONArray.put(jSONObject11);
                    } else {
                        i6 = 0;
                        while (i6 < jSONArray6.getJSONObject(i5).getJSONArray(str51).length()) {
                            int i12 = i6;
                            strOptString = jSONArray6.getJSONObject(i5).getJSONArray(str51).getJSONObject(i6).optString("SdkId");
                            arrayList.add(strOptString);
                            String str613 = str51;
                            str37 = str10;
                            String str75 = str50;
                            if (jSONArray6.getJSONObject(i5).optString(str37).contains(str7)) {
                                str38 = str47;
                                iA = 2;
                            } else {
                                iA = wVar.a(strOptString, true);
                                if (-1 != iA) {
                                    str38 = str47;
                                    iA = !jSONArray6.getJSONObject(i5).optString(str37).equals(str38) ? 1 : 0;
                                } else {
                                    str38 = str47;
                                    iA = !jSONArray6.getJSONObject(i5).optString(str37).equals(str38) ? 1 : 0;
                                }
                            }
                            jSONObject12.put(strOptString, iA);
                            jSONObject11.put(jSONArray6.getJSONObject(i5).optString(str55), arrayList);
                            str47 = str38;
                            i6 = i12 + 1;
                            str50 = str75;
                            str10 = str37;
                            str51 = str613;
                        }
                        str33 = str51;
                        str34 = str47;
                        str35 = str10;
                        str36 = str50;
                        OTLogger.a(4, "SdkListHelper", "Saving SDK Status map = " + jSONObject12);
                        wVar.a.edit().putString("OT_INTERNAL_SDK_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObject12)).apply();
                        jSONArray.put(jSONObject11);
                    }
                    i5++;
                    str55 = str55;
                    str47 = str34;
                    str9 = str611;
                    str50 = str36;
                    str6 = str610;
                    str10 = str35;
                    str51 = str33;
                }
                str17 = str6;
                str18 = str51;
                str19 = str9;
                str20 = str55;
                str21 = str47;
                str22 = str10;
                str23 = str50;
                wVar.a.edit().putString("OTT_INTERNAL_SDK_GROUP_MAP", JSONObjectInstrumentation.toString(jSONObject11)).apply();
            } else {
                str17 = str6;
                str18 = "FirstPartyCookies";
                str19 = str9;
                str20 = str55;
                str21 = str47;
                str22 = str10;
                str23 = "IsIabPurpose";
            }
        } else {
            str17 = str6;
            str18 = "FirstPartyCookies";
            str19 = str9;
            str20 = str55;
            str21 = str47;
            str22 = str10;
            str23 = "IsIabPurpose";
        }
        if (jSONObject.getJSONObject(str12).getJSONObject(str14).has(str16)) {
            jSONArray3 = jSONObject.getJSONObject(str12).getJSONObject(str14).getJSONArray(str16);
            if (jSONArray3.length() > 0) {
                string = this.b.a().getString("OTT_CONSENT_STATUS", null);
                itKeys = new JSONObject(this.b.a().getString(str46, null)).keys();
                jSONArray4 = new JSONArray();
                while (itKeys.hasNext()) {
                    jSONArray4.put(itKeys.next());
                }
                this.b.a().edit().putString("OTT_CONSENTABLE_PARENT_GROUPS", JSONArrayInstrumentation.toString(jSONArray4)).apply();
                if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    jSONObject2 = new JSONObject(string);
                } else {
                    jSONObject2 = new JSONObject();
                }
                i = 0;
                while (i < jSONArray3.length()) {
                    jSONObject10 = jSONArray3.getJSONObject(i);
                    if (jSONObject2.has(jSONObject10.optString(str20))) {
                        str30 = str23;
                        if (jSONObject10.getBoolean(str30)) {
                            str29 = str16;
                            str32 = str7;
                            if (jSONObject10.getString(str22).contains(str32)) {
                                str28 = str18;
                                str7 = str32;
                                if (jSONObject10.getJSONArray(str28).length() > 0) {
                                    str23 = str30;
                                    str31 = str4;
                                }
                                jSONObject2.put(jSONObject10.optString(str20), !jSONObject10.getString(str22).equals(str21) ? 1 : 0);
                                i4 = 0;
                                while (i4 < jSONArray4.length()) {
                                    String str76 = str31;
                                    if (!jSONArray4.getString(i4).equals(jSONArray3.getJSONObject(i).optString(str20))) {
                                    }
                                    i4++;
                                    str31 = str76;
                                }
                                str4 = str31;
                                i++;
                                str18 = str28;
                                str16 = str29;
                            } else {
                                str28 = str18;
                                str7 = str32;
                            }
                        } else {
                            str28 = str18;
                            str29 = str16;
                        }
                    } else {
                        str28 = str18;
                        str29 = str16;
                        str30 = str23;
                    }
                    if (d.a(jSONObject10, this.h)) {
                        str23 = str30;
                        str31 = str4;
                    } else {
                        str23 = str30;
                        str31 = str4;
                        if (jSONObject10.optBoolean(str19, false)) {
                            jSONObject2.put(jSONObject10.optString(str20), !jSONObject10.getString(str22).equals(str21) ? 1 : 0);
                        }
                    }
                    i4 = 0;
                    while (i4 < jSONArray4.length()) {
                        String str77 = str31;
                        if (!jSONArray4.getString(i4).equals(jSONArray3.getJSONObject(i).optString(str20))) {
                        }
                        i4++;
                        str31 = str77;
                    }
                    str4 = str31;
                    i++;
                    str18 = str28;
                    str16 = str29;
                }
                str24 = str16;
                jSONObjectE = this.c.e();
                if (new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).a(jSONObjectE)) {
                    a(jSONArray3, true, jSONObject2);
                }
                OTLogger.a(3, "OTData", "valid groups : " + jSONObject2);
                this.c.a.a().edit().putBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", a(jSONObject)).apply();
                if (com.onetrust.otpublishers.headless.Internal.b.a(this.c.a.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false)) {
                    string2 = this.b.a().getString(str17, null);
                    if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                        jSONObject3 = new JSONObject(string2);
                    } else {
                        jSONObject3 = new JSONObject();
                    }
                    jSONArray5 = new JSONArray();
                    if (jSONObject.has("profile")) {
                        jSONObject8 = jSONObject.getJSONObject("profile");
                        if (jSONObject8.has("sync")) {
                            jSONObject9 = jSONObject8.getJSONObject("sync");
                            if (jSONObject9.has("allPurposesUpdatedAfterSync")) {
                                string7 = jSONObject9.getString("allPurposesUpdatedAfterSync");
                                OTLogger.a(4, "OTData", "Storing allPurposesUpdatedAfterSync = " + string7);
                                this.b.a().edit().putString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", string7).apply();
                                bVar = new com.onetrust.otpublishers.headless.Internal.b();
                                if (u.a(string7, false)) {
                                    bVar.a(this.a, 2);
                                }
                            }
                            if (jSONObject9.has("eTag")) {
                                String string13 = jSONObject9.getString("eTag");
                                OTLogger.a(4, "OTData", "Storing ETag = " + string13);
                                this.b.a().edit().putString("OT_ProfileSyncETag", string13).apply();
                            }
                            if (jSONObject9.has("preferences")) {
                                jSONArray5 = jSONObject9.getJSONArray("preferences");
                            }
                        }
                    }
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray5)) {
                        string6 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string6);
                        }
                        if (j == 0) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                    while (i2 < jSONArray5.length()) {
                        jSONObject7 = jSONArray5.getJSONObject(i2);
                        string3 = jSONObject7.getString("id");
                        string4 = jSONObject7.getString("status");
                        if (com.onetrust.otpublishers.headless.Internal.b.a(jSONObject7.getString("updatedAfterSync"), false)) {
                            locale = Locale.ENGLISH;
                            if (jSONObject3.has(string3.toUpperCase(locale))) {
                                string5 = jSONObject3.getString(string3.toUpperCase(locale));
                                if (jSONObject2.has(string5)) {
                                    zA = a(jSONObject2, string3, string4, string5, zA);
                                }
                            }
                        }
                    }
                    jSONObject4 = new JSONObject();
                    if (jSONObject.has("profile")) {
                        jSONObject5 = jSONObject.getJSONObject("profile");
                        if (jSONObject5.has("sync")) {
                            jSONObject6 = jSONObject5.getJSONObject("sync");
                            if (jSONObject6.has("parentToggleState")) {
                                jSONObject4 = jSONObject6.getJSONObject("parentToggleState");
                            }
                        }
                    }
                    jSONArrayNames = jSONObject4.names();
                    if (jSONArrayNames != null) {
                        while (i3 < jSONArrayNames.length()) {
                            String string14 = jSONArrayNames.getString(i3);
                            zA = a(jSONObject2, string14, jSONObject4.getString(string14), zA);
                        }
                    }
                    a(zA);
                    d(jSONObject);
                }
                if (this.c.k() < 3) {
                    new s(this.a).a(jSONObject2);
                }
                this.b.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject2)).apply();
            } else {
                str24 = str16;
            }
        } else {
            str24 = str16;
        }
        if (!jSONObject.getJSONObject(str12).getJSONObject(str14).optBoolean("IsConsentLoggingEnabled")) {
            OTLogger.a(5, "OTData", "Consent Logging not enabled");
            this.c.a.a().edit().putBoolean("OT_CONSENT_LOG_ENABLED", false).apply();
        } else {
            this.c.a.a().edit().putBoolean("OT_CONSENT_LOG_ENABLED", true).apply();
            if (z9 != this.b.a().getBoolean(str, false)) {
                context = this.a;
                StringBuilder sb3 = new StringBuilder();
                String str78 = str2;
                sb3.append(str78);
                str25 = str3;
                sb3.append(str25);
                sharedPreferences = context.getSharedPreferences(sb3.toString(), 0);
                sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, str25, false).a();
                bool = Boolean.FALSE;
                if (u.a(sharedPreferencesA.getString(str15, bool.toString()), false)) {
                    str26 = str13;
                    fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString(str26, str27));
                    z3 = true;
                } else {
                    str26 = str13;
                    z3 = false;
                    fVar = null;
                }
                if (z3) {
                    str27 = str5;
                    str27 = str5;
                    sharedPreferences = fVar;
                }
                str27 = str5;
                str27 = str5;
                sharedPreferences.edit().putString("consentPayload", str27).apply();
                context2 = this.a;
                sharedPreferences2 = context2.getSharedPreferences(str78 + str25, 0);
                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, str25, false).a().getString(str15, bool.toString()), false)) {
                    fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences2, sharedPreferences2.getString(str26, str27));
                    z4 = true;
                } else {
                    z4 = false;
                    fVar2 = null;
                }
                if (z4) {
                    sharedPreferences2 = fVar2;
                }
                sharedPreferences2.edit().putString("OT_CL_DEFAULT_PAYLOAD", str27).apply();
            }
            new c(this.b).a(jSONObject, jSONArray2, this.a);
        }
        z5 = this.h;
        this.b.a().edit().putString("OTT_FORMATTED_DATA_TO_RETURN", JSONObjectInstrumentation.toString(jSONObject)).apply();
        return z12;
    }

    public final boolean a(String str, OTCallback oTCallback, OTResponse oTResponse, boolean z) {
        boolean zA = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("domain")) {
                String strOptString = jSONObject.getJSONObject("domain").getJSONObject("ruleDetails").optString("type", "");
                d dVar = this.i;
                com.onetrust.otpublishers.headless.Internal.Preferences.d dVar2 = this.b;
                dVar.getClass();
                dVar2.a().edit().putString("OT_TEMPLATE_TYPE", strOptString).apply();
                boolean zOptBoolean = jSONObject.getJSONObject("domain").optBoolean("AuthenticatedConsent");
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = this.c;
                eVar.getClass();
                OTLogger.a(3, "authenticatedConsentFlow", "saveAuthenticatedConsentFlag = " + zOptBoolean);
                eVar.a.a().edit().putBoolean("OT_AUTHENTICATED_CONSENT_SERVER_FLAG", zOptBoolean).apply();
            }
            if (!jSONObject.has("culture")) {
                return false;
            }
            zA = a(jSONObject, z);
            b(jSONObject);
            return zA;
        } catch (JSONException e) {
            OTLogger.a(6, "OTData", "error in formatting ott data with err = " + e.getMessage());
            return zA;
        }
    }

    public JSONArray a(List<String> list, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.e.a(jSONArray, jSONArray2, i, new JSONObject());
                } catch (JSONException e) {
                    OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e.getMessage());
                }
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                if (jSONArray2.getJSONObject(i2).has("CustomGroupId")) {
                    arrayList.add(jSONArray2.getJSONObject(i2).getString("CustomGroupId"));
                }
            }
        } catch (JSONException e2) {
            OTLogger.a(6, "OTData", "error while computing all categories e:" + e2.toString());
        }
        if (list.isEmpty()) {
            list = arrayList;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i3 = 0; i3 < list.size(); i3++) {
            try {
                a(jSONArray, jSONArray3, list.get(i3).trim());
            } catch (JSONException e3) {
                OTLogger.a(6, "OTData", "Error on parsing SDK list. Error msg = " + e3.getMessage());
            }
        }
        OTLogger.a(3, "ContentValues", "getSDKList Final: " + jSONArray3);
        return jSONArray3;
    }

    public boolean a(SharedPreferences sharedPreferences, JSONObject jSONObject, boolean z, JSONObject jSONObject2, String str) {
        if (str != null) {
            String strOptString = jSONObject2.optString(str.toLowerCase(Locale.ROOT));
            OTLogger.a(3, "OTData", "hasGrpConfigChanged: group type - " + strOptString + "group -" + str);
            if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString) && !"BRANCH".equalsIgnoreCase(strOptString) && !strOptString.equalsIgnoreCase("IAB2_STACK") && !strOptString.equalsIgnoreCase("IAB2V2_STACK")) {
                return a(sharedPreferences, jSONObject, z, str);
            }
        }
        return z;
    }

    public void a(JSONArray jSONArray, JSONObject jSONObject, int i) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        boolean zEquals = jSONObject2.getString("Status").equals(ClientStateIndication.Inactive.ELEMENT);
        int i2 = !zEquals ? 1 : 0;
        String strOptString = jSONObject2.optString("Parent");
        if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getBoolean("ShowInPopup") && d.a(jSONObject2, this.h)) {
            jSONObject.put(jSONObject2.optString("CustomGroupId"), i2);
            boolean zB = this.c.b(strOptString);
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString) || !zEquals || zB || strOptString.startsWith("IABV2") || strOptString.startsWith("IAB2V2") || strOptString.startsWith("ISFV2") || strOptString.startsWith("ISF2V2")) {
                return;
            }
            jSONObject.put(strOptString, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x03d5 A[Catch: JSONException -> 0x03dd, TRY_LEAVE, TryCatch #24 {JSONException -> 0x03dd, blocks: (B:107:0x02f7, B:109:0x03d5, B:114:0x03e1, B:120:0x0410, B:119:0x03f0, B:116:0x03e7), top: B:397:0x02f7, inners: #15 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0460 A[Catch: JSONException -> 0x0468, TRY_LEAVE, TryCatch #21 {JSONException -> 0x0468, blocks: (B:125:0x045a, B:127:0x0460), top: B:391:0x045a }] */
    /* JADX WARN: Code duplicated, block: B:134:0x048e A[Catch: JSONException -> 0x062d, TryCatch #14 {JSONException -> 0x062d, blocks: (B:132:0x0483, B:134:0x048e, B:136:0x0498), top: B:377:0x0483 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0498 A[Catch: JSONException -> 0x062d, TRY_LEAVE, TryCatch #14 {JSONException -> 0x062d, blocks: (B:132:0x0483, B:134:0x048e, B:136:0x0498), top: B:377:0x0483 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x04da  */
    /* JADX WARN: Code duplicated, block: B:148:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:152:0x050e A[Catch: JSONException -> 0x04eb, TRY_ENTER, TryCatch #13 {JSONException -> 0x04eb, blocks: (B:145:0x04de, B:149:0x04f9, B:152:0x050e, B:154:0x0518, B:158:0x0528, B:159:0x0535, B:161:0x053d, B:163:0x054b), top: B:375:0x04de }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0518 A[Catch: JSONException -> 0x04eb, TryCatch #13 {JSONException -> 0x04eb, blocks: (B:145:0x04de, B:149:0x04f9, B:152:0x050e, B:154:0x0518, B:158:0x0528, B:159:0x0535, B:161:0x053d, B:163:0x054b), top: B:375:0x04de }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0523  */
    /* JADX WARN: Code duplicated, block: B:157:0x0526  */
    /* JADX WARN: Code duplicated, block: B:161:0x053d A[Catch: JSONException -> 0x04eb, TryCatch #13 {JSONException -> 0x04eb, blocks: (B:145:0x04de, B:149:0x04f9, B:152:0x050e, B:154:0x0518, B:158:0x0528, B:159:0x0535, B:161:0x053d, B:163:0x054b), top: B:375:0x04de }] */
    /* JADX WARN: Code duplicated, block: B:163:0x054b A[Catch: JSONException -> 0x04eb, TRY_LEAVE, TryCatch #13 {JSONException -> 0x04eb, blocks: (B:145:0x04de, B:149:0x04f9, B:152:0x050e, B:154:0x0518, B:158:0x0528, B:159:0x0535, B:161:0x053d, B:163:0x054b), top: B:375:0x04de }] */
    /* JADX WARN: Code duplicated, block: B:169:0x057f  */
    /* JADX WARN: Code duplicated, block: B:177:0x05b7 A[Catch: JSONException -> 0x05fa, TryCatch #5 {JSONException -> 0x05fa, blocks: (B:175:0x05b1, B:177:0x05b7, B:179:0x05c3, B:181:0x05cb, B:184:0x05e8), top: B:360:0x05b1, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x05c3 A[Catch: JSONException -> 0x05fa, TRY_LEAVE, TryCatch #5 {JSONException -> 0x05fa, blocks: (B:175:0x05b1, B:177:0x05b7, B:179:0x05c3, B:181:0x05cb, B:184:0x05e8), top: B:360:0x05b1, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:200:0x0633  */
    /* JADX WARN: Code duplicated, block: B:204:0x0665  */
    /* JADX WARN: Code duplicated, block: B:214:0x06a9 A[Catch: JSONException -> 0x06b6, TryCatch #12 {JSONException -> 0x06b6, blocks: (B:212:0x06a3, B:214:0x06a9, B:219:0x06bf), top: B:374:0x06a3 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x06bf A[Catch: JSONException -> 0x06b6, TRY_LEAVE, TryCatch #12 {JSONException -> 0x06b6, blocks: (B:212:0x06a3, B:214:0x06a9, B:219:0x06bf), top: B:374:0x06a3 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x06df A[Catch: JSONException -> 0x06e7, TRY_LEAVE, TryCatch #19 {JSONException -> 0x06e7, blocks: (B:221:0x06d5, B:223:0x06df), top: B:387:0x06d5 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:230:0x06f8 A[Catch: JSONException -> 0x0701, LOOP:1: B:351:0x06f2->B:230:0x06f8, LOOP_END, TryCatch #0 {JSONException -> 0x0701, blocks: (B:233:0x0703, B:235:0x0712, B:237:0x0718, B:228:0x06f2, B:230:0x06f8), top: B:351:0x06f2 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x0712 A[Catch: JSONException -> 0x0701, TryCatch #0 {JSONException -> 0x0701, blocks: (B:233:0x0703, B:235:0x0712, B:237:0x0718, B:228:0x06f2, B:230:0x06f8), top: B:351:0x06f2 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x075e A[Catch: JSONException -> 0x0766, TRY_LEAVE, TryCatch #18 {JSONException -> 0x0766, blocks: (B:248:0x0758, B:250:0x075e), top: B:385:0x0758 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x07ea A[Catch: JSONException -> 0x0803, TryCatch #1 {JSONException -> 0x0803, blocks: (B:262:0x07df, B:264:0x07ea, B:266:0x07f6, B:268:0x07fe, B:271:0x0805), top: B:353:0x07df }] */
    /* JADX WARN: Code duplicated, block: B:266:0x07f6 A[Catch: JSONException -> 0x0803, TryCatch #1 {JSONException -> 0x0803, blocks: (B:262:0x07df, B:264:0x07ea, B:266:0x07f6, B:268:0x07fe, B:271:0x0805), top: B:353:0x07df }] */
    /* JADX WARN: Code duplicated, block: B:268:0x07fe A[Catch: JSONException -> 0x0803, TryCatch #1 {JSONException -> 0x0803, blocks: (B:262:0x07df, B:264:0x07ea, B:266:0x07f6, B:268:0x07fe, B:271:0x0805), top: B:353:0x07df }] */
    /* JADX WARN: Code duplicated, block: B:271:0x0805 A[Catch: JSONException -> 0x0803, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0803, blocks: (B:262:0x07df, B:264:0x07ea, B:266:0x07f6, B:268:0x07fe, B:271:0x0805), top: B:353:0x07df }] */
    /* JADX WARN: Code duplicated, block: B:273:0x080b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0826  */
    /* JADX WARN: Code duplicated, block: B:280:0x0837 A[Catch: JSONException -> 0x083f, TRY_LEAVE, TryCatch #8 {JSONException -> 0x083f, blocks: (B:278:0x0831, B:280:0x0837), top: B:366:0x0831 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x0887 A[Catch: Exception -> 0x089e, TryCatch #11 {Exception -> 0x089e, blocks: (B:285:0x087e, B:287:0x0887, B:289:0x0892), top: B:372:0x087e }] */
    /* JADX WARN: Code duplicated, block: B:289:0x0892 A[Catch: Exception -> 0x089e, TRY_LEAVE, TryCatch #11 {Exception -> 0x089e, blocks: (B:285:0x087e, B:287:0x0887, B:289:0x0892), top: B:372:0x087e }] */
    /* JADX WARN: Code duplicated, block: B:295:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:298:0x08da  */
    /* JADX WARN: Code duplicated, block: B:29:0x0125  */
    /* JADX WARN: Code duplicated, block: B:302:0x08ec A[Catch: JSONException -> 0x08fc, TRY_LEAVE, TryCatch #6 {JSONException -> 0x08fc, blocks: (B:299:0x08df, B:300:0x08e6, B:302:0x08ec), top: B:362:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:308:0x094a  */
    /* JADX WARN: Code duplicated, block: B:310:0x0984  */
    /* JADX WARN: Code duplicated, block: B:313:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:314:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:317:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:321:0x09d1 A[Catch: JSONException -> 0x09dc, TRY_LEAVE, TryCatch #22 {JSONException -> 0x09dc, blocks: (B:319:0x09c6, B:321:0x09d1), top: B:393:0x09c6 }] */
    /* JADX WARN: Code duplicated, block: B:325:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:328:0x0a0c  */
    /* JADX WARN: Code duplicated, block: B:329:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:332:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:333:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:337:0x0a8a A[Catch: JSONException -> 0x0aa0, TryCatch #26 {JSONException -> 0x0aa0, blocks: (B:335:0x0a75, B:337:0x0a8a, B:339:0x0a90, B:342:0x0a97, B:345:0x0aa2), top: B:401:0x0a75 }] */
    /* JADX WARN: Code duplicated, block: B:341:0x0a95 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:349:0x0ad3  */
    /* JADX WARN: Code duplicated, block: B:353:0x07df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x05b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0831 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0795 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x03e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x0758 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x045a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x09c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0585 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:163:0x054b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:308:0x094a, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public boolean a(String str, OTCallback oTCallback, OTResponse oTResponse, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i;
        JSONObject jSONObject;
        String string;
        com.onetrust.otpublishers.headless.UI.b.b.a aVarB;
        Context context;
        String str9;
        String str10;
        String str11;
        String str12;
        JSONObject jSONObjectOptJSONObject;
        boolean zA;
        JSONObject jSONObject2;
        String str13;
        String str14;
        String str15;
        String string2;
        String str16;
        com.onetrust.otpublishers.headless.UI.b.b.c cVarC;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str17;
        JSONObject jSONObject5;
        String string3;
        com.onetrust.otpublishers.headless.UI.b.b.b bVarA;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        JSONObject jSONObjectE;
        boolean z2;
        String string4;
        long j;
        boolean z3;
        g gVar;
        boolean zA2;
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar;
        Context context2;
        JSONObject jSONObject6;
        JSONArray jSONArray;
        Context context3;
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar2;
        String str18;
        SharedPreferences sharedPreferences;
        boolean zA3;
        JSONObject jSONObject7;
        JSONArray jSONArray2;
        int i2;
        c cVar;
        JSONObject jSONObject8;
        JSONObject jSONObjectE2;
        String string5;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        int i3;
        JSONObject jSONObject9;
        JSONObject jSONObject10;
        JSONObject jSONObject11;
        SharedPreferences sharedPreferences2;
        String str19;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject12;
        String string6;
        JSONObject jSONObject13;
        JSONObject jSONObjectOptJSONObject3;
        SharedPreferences sharedPreferences3;
        JSONObject jSONObjectE3;
        String str20;
        String string7;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        Date dateA;
        Date dateA2;
        String str21 = "culture";
        String str22 = "OT_ACTIVE_PROFILE_ID";
        String str23 = "AppDataParser";
        if (z) {
            Context context4 = this.a;
            str2 = "OTData";
            SharedPreferences sharedPreferences4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            str3 = "OTT_DEFAULT_USER";
            str4 = "com.onetrust.otpublishers.headless.preference";
            if (u.a(context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                z5 = true;
            } else {
                z5 = false;
                fVar2 = null;
            }
            if (z5) {
                sharedPreferences4 = fVar2;
            }
            if (!sharedPreferences4.contains("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS") && sharedPreferences4.contains("OT_IAB_TCStr_Created")) {
                String string8 = sharedPreferences4.getString("OT_IAB_TCStr_Created", "");
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string8) && (dateA2 = com.onetrust.otpublishers.headless.Internal.b.a(string8)) != null) {
                    sharedPreferences4.edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", dateA2.getTime()).apply();
                    OTLogger.a(2, "TCStringDate", "Updating tc string created date in milliseconds,Date = " + string8 + " , milliseconds = " + dateA2.getTime());
                }
            }
            if (!sharedPreferences4.contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS") && sharedPreferences4.contains("OT_IAB_TCStr_LastUpdated")) {
                String string9 = sharedPreferences4.getString("OT_IAB_TCStr_LastUpdated", "");
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string9) && (dateA = com.onetrust.otpublishers.headless.Internal.b.a(string9)) != null) {
                    sharedPreferences4.edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateA.getTime()).apply();
                    OTLogger.a(2, "TCStringDate", "Updating tc string updated date in milliseconds,Date = " + string9 + " , milliseconds = " + dateA.getTime());
                }
            }
        } else {
            str2 = "OTData";
            str3 = "OTT_DEFAULT_USER";
            str22 = "OT_ACTIVE_PROFILE_ID";
            str4 = "com.onetrust.otpublishers.headless.preference";
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar3 = this.b;
        try {
            SharedPreferences sharedPreferencesA = dVar3.a();
            c cVar2 = new c(this.b);
            if (str != null) {
                JSONObject jSONObject14 = new JSONObject(str);
                if (jSONObject14.has("culture")) {
                    try {
                        cVar2.a(true, "parsing and saving OTT data", "");
                        JSONObject jSONObject15 = jSONObject14.getJSONObject("culture");
                        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                        str20 = "";
                        if (jSONObject15 == null) {
                            try {
                                string7 = jSONObject15.toString();
                            } catch (Exception e) {
                                e = e;
                                str6 = r11;
                                str5 = str20;
                                str7 = "MobileData";
                                str8 = "DomainData";
                                i = 6;
                                OTLogger.a(i, str2, "error while parsing ott data " + e.getMessage());
                                jSONObject = new JSONObject();
                                jSONObjectE3 = this.c.e();
                                JSONObject jSONObjectB = this.c.b();
                                b(jSONObject, jSONObjectE3, "AlertNoticeText");
                                b(jSONObject, jSONObjectE3, "AlertCloseText");
                                b(jSONObject, jSONObjectE3, "AlertMoreInfoText");
                                b(jSONObject, jSONObjectE3, "CookieSettingButtonText");
                                b(jSONObject, jSONObjectE3, "AlertAllowCookiesText");
                                b(jSONObject, jSONObjectE3, "BannerTitle");
                                a(jSONObject, jSONObjectE3, "ForceConsent");
                                b(jSONObject, jSONObjectE3, "BannerPosition");
                                b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
                                a(jSONObject, jSONObjectE3, "showBannerCloseButton");
                                b(jSONObject, jSONObjectE3, "AlertLayout");
                                a(jSONObject, jSONObjectE3, "Flat");
                                a(jSONObject, jSONObjectE3, "FloatingFlat");
                                a(jSONObject, jSONObjectE3, "FloatingRoundedCorner");
                                a(jSONObject, jSONObjectE3, "FloatingRoundedIcon");
                                a(jSONObject, jSONObjectE3, "FloatingRounded");
                                a(jSONObject, jSONObjectE3, "CenterRounded");
                                b(jSONObject, jSONObjectE3, "BannerIABPartnersLink");
                                b(jSONObject, jSONObjectE3, "BannerPurposeTitle");
                                b(jSONObject, jSONObjectE3, "BannerPurposeDescription");
                                b(jSONObject, jSONObjectE3, "BannerFeatureTitle");
                                b(jSONObject, jSONObjectE3, "BannerFeatureDescription");
                                b(jSONObject, jSONObjectE3, "BannerLink");
                                b(jSONObject, jSONObjectE3, "BannerLinkText");
                                a(jSONObject, jSONObjectE3, "BannerShowRejectAllButton");
                                b(jSONObject, jSONObjectE3, "BannerRejectAllButtonText");
                                a(jSONObject, jSONObjectE3, "BannerSettingsButtonDisplayLink");
                                b(jSONObject, jSONObjectB, "BannerCustomCSS");
                                b(jSONObject, jSONObjectB, "BannerMPButtonColor");
                                b(jSONObject, jSONObjectB, "BannerMPButtonTextColor");
                                b(jSONObject, jSONObjectB, "TextColor");
                                b(jSONObject, jSONObjectB, "ButtonColor");
                                b(jSONObject, jSONObjectB, "ButtonTextColor");
                                b(jSONObject, jSONObjectB, "BackgroundColor");
                                b(jSONObject, jSONObjectB, "OptanonLogo");
                                b(jSONObject, jSONObjectB, "BannerLinksTextColor");
                                a(jSONObject, jSONObjectB, "ShowBannerAcceptButton");
                                a(jSONObject, jSONObjectB, "ShowBannerCookieSettings");
                                a(jSONObject, jSONObjectE3);
                                b(jSONObject, jSONObjectE3, "BannerAdditionalDescription");
                                b(jSONObject, jSONObjectE3, "BannerAdditionalDescPlacement");
                                if (jSONObjectE3.has("ReconsentFrequencyDays")) {
                                    jSONObject.put("ReconsentFrequencyDays", jSONObjectE3.getInt("ReconsentFrequencyDays"));
                                }
                                if (jSONObjectE3.has("IABReconsentFrequencyDays")) {
                                    try {
                                        jSONObject.put("IABReconsentFrequencyDays", jSONObjectE3.getInt("IABReconsentFrequencyDays"));
                                    } catch (JSONException e2) {
                                        OTLogger.a(i, str2, "Error in appending pc int data key. key = IABReconsentFrequencyDaysError message : " + e2.getMessage());
                                    }
                                }
                                b(jSONObject, jSONObjectE3, "PCPrivacyLinkActionAriaLabel");
                                b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
                                b(jSONObject, jSONObjectE3, "BannerLogoAriaLabel");
                                string = JSONObjectInstrumentation.toString(jSONObject);
                                this.b.a().edit().putString("OTT_BANNER_DATA", string).apply();
                                aVarB = com.onetrust.otpublishers.headless.UI.b.b.a.b();
                                aVarB.getClass();
                                if (string != null) {
                                    try {
                                        if (!string.isEmpty()) {
                                            aVarB.a = new JSONObject(string);
                                        }
                                    } catch (JSONException e3) {
                                        OTLogger.a(i, "OneTrust", "Banner Data not found on TV, err = " + e3.getMessage());
                                    }
                                }
                                context = this.a;
                                jSONObject9 = new JSONObject(str);
                                if (jSONObject9.has(str21)) {
                                    jSONObject10 = jSONObject9.getJSONObject(str21);
                                    if (jSONObject10.has(str7)) {
                                        jSONObject11 = jSONObject10.getJSONObject(str7);
                                        StringBuilder sb = new StringBuilder();
                                        str9 = str4;
                                        try {
                                            sb.append(str9);
                                            str12 = str3;
                                            try {
                                                sb.append(str12);
                                                sharedPreferences2 = context.getSharedPreferences(sb.toString(), 0);
                                                str10 = str6;
                                                try {
                                                    if (u.a(context.getSharedPreferences(str9 + str12, 0).getString(str10, Boolean.FALSE.toString()), false)) {
                                                        str19 = str22;
                                                        str11 = str5;
                                                        try {
                                                            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences2, sharedPreferences2.getString(str19, str11));
                                                            z4 = true;
                                                        } catch (JSONException e4) {
                                                            e = e4;
                                                            str22 = str19;
                                                            str23 = str23;
                                                            OTLogger.a(4, str23, "Error in parseMobileData , message = " + e.getMessage());
                                                            jSONObjectOptJSONObject = this.c.e().optJSONObject("LegIntSettings");
                                                            if (jSONObjectOptJSONObject != null) {
                                                                this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                            }
                                                            zA = a(str, oTCallback, oTResponse, z);
                                                            jSONObject2 = new JSONObject();
                                                            JSONObject jSONObjectB2 = this.c.b();
                                                            jSONObjectE2 = this.c.e();
                                                            c(jSONObject2, jSONObjectE2);
                                                            b(jSONObject2, jSONObjectB2);
                                                            str13 = str11;
                                                            str14 = str10;
                                                            string5 = this.b.a().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
                                                            if (string5 == null) {
                                                                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                                                str9 = str9;
                                                                str12 = str12;
                                                                str15 = "Groups";
                                                            } else {
                                                                JSONObject jSONObject16 = new JSONObject(string5);
                                                                jSONArray3 = new JSONArray();
                                                                str15 = "Groups";
                                                                try {
                                                                    jSONArray4 = jSONObject16.getJSONObject(str21).getJSONObject(str8).getJSONArray(str15);
                                                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray4)) {
                                                                        jSONObject2.put(str15, jSONArray3);
                                                                        str9 = str9;
                                                                        str12 = str12;
                                                                    } else {
                                                                        str9 = str9;
                                                                        str12 = str12;
                                                                        for (i3 = 0; i3 < jSONArray4.length(); i3++) {
                                                                            try {
                                                                                a(jSONArray3, jSONArray4, i3);
                                                                                jSONObject2.put(str15, jSONArray3);
                                                                            } catch (JSONException e5) {
                                                                                e = e5;
                                                                                OTLogger.a(6, str2, "Error on parsing preference center data. Error msg = " + e.getMessage());
                                                                            }
                                                                        }
                                                                    }
                                                                    u.a(jSONArray3, this.b.a());
                                                                    if (jSONObjectE2.has("LegIntSettings")) {
                                                                        jSONObject2.put("LegIntSettings", jSONObjectE2.getJSONObject("LegIntSettings"));
                                                                    }
                                                                } catch (JSONException e6) {
                                                                    e = e6;
                                                                    str9 = str9;
                                                                    str12 = str12;
                                                                }
                                                                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                                            }
                                                            str16 = string2;
                                                            cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
                                                            cVarC.getClass();
                                                            if (str16 != null) {
                                                                try {
                                                                    if (!str16.isEmpty()) {
                                                                        cVarC.a = new JSONObject(str16);
                                                                    }
                                                                } catch (JSONException e7) {
                                                                    OTLogger.a(6, "OneTrust", "PC Data not found, err = " + e7.getMessage());
                                                                }
                                                            }
                                                            this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
                                                            if (zA) {
                                                                try {
                                                                    new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
                                                                } catch (JSONException e8) {
                                                                    OTLogger.a(6, str2, "Error on getting globalVendorListUrl : " + e8.getMessage());
                                                                }
                                                            }
                                                            if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                                                                str17 = str13;
                                                            } else {
                                                                try {
                                                                    jSONObject3 = new JSONObject(str);
                                                                    if (jSONObject3.has(str21)) {
                                                                        jSONObject4 = jSONObject3.getJSONObject(str21);
                                                                        if (jSONObject4.has("OTTData")) {
                                                                            jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                            if (jSONObject5 == null) {
                                                                                string3 = jSONObject5.toString();
                                                                            } else {
                                                                                string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                            }
                                                                            str17 = string3;
                                                                        } else {
                                                                            str17 = null;
                                                                        }
                                                                    } else {
                                                                        str17 = str13;
                                                                    }
                                                                } catch (JSONException e9) {
                                                                    OTLogger.a(6, str23, "error while parsing OTT data, err : " + e9.getMessage());
                                                                }
                                                            }
                                                            bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
                                                            bVarA.getClass();
                                                            if (str17 != null) {
                                                                try {
                                                                    if (!str17.isEmpty()) {
                                                                        bVarA.a = new JSONObject(str17);
                                                                    }
                                                                } catch (JSONException e10) {
                                                                    OTLogger.a(6, "OneTrust", "OTT Data not found on TV, err = " + e10.getMessage());
                                                                }
                                                            }
                                                            this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
                                                            b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
                                                            cVar = new c(this.b);
                                                            if (str != null) {
                                                                jSONObject8 = new JSONObject(str);
                                                                if (jSONObject8.has(str21)) {
                                                                    cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                                                                }
                                                            }
                                                            if (this.c.b.b()) {
                                                                OTLogger.a(3, str2, "setting vendors to object if empty");
                                                                oTPublishersHeadlessSDK.reInitVendorArray();
                                                            }
                                                            eVar = this.c;
                                                            jSONObjectE = eVar.e();
                                                            if (jSONObjectE.has("IABDataCategories")) {
                                                                jSONObject7 = new JSONObject();
                                                                try {
                                                                    jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
                                                                    for (i2 = 0; i2 < jSONArray2.length(); i2++) {
                                                                        JSONObject jSONObject17 = jSONArray2.getJSONObject(i2);
                                                                        jSONObject7.put(jSONObject17.getString("Id"), jSONObject17);
                                                                    }
                                                                } catch (JSONException e11) {
                                                                    OTLogger.a(6, str23, "Error on parsing data categories from culture data. Error : " + e11.getMessage());
                                                                }
                                                                OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
                                                                eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
                                                            }
                                                            if (z) {
                                                                context3 = this.a;
                                                                str18 = str12;
                                                                dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
                                                                sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
                                                                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
                                                                }
                                                                PreferenceManager.getDefaultSharedPreferences(context3);
                                                                if (d.a(this.i.a(this.b))) {
                                                                    z2 = true;
                                                                    if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                        zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                                                                    }
                                                                    if (zA3) {
                                                                        try {
                                                                            if (!a(new JSONObject(str))) {
                                                                                new r(this.a).c();
                                                                            }
                                                                        } catch (JSONException e12) {
                                                                            OTLogger.a(6, str2, "Error while parsing ottWholeData, error = " + e12.getMessage());
                                                                        }
                                                                    }
                                                                } else {
                                                                    z2 = true;
                                                                }
                                                                zA3 = false;
                                                                if (zA3) {
                                                                    if (!a(new JSONObject(str))) {
                                                                        new r(this.a).c();
                                                                    }
                                                                }
                                                            } else {
                                                                z2 = true;
                                                            }
                                                            string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                            if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                                                                j = 0;
                                                            } else {
                                                                j = Long.parseLong(string4);
                                                            }
                                                            if (j == 0) {
                                                                z3 = z2;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            a(str, z3);
                                                            JSONObject jSONObjectE4 = this.c.e();
                                                            new a0().a(jSONObjectE4, this.c);
                                                            new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE4));
                                                            gVar = new g();
                                                            zA2 = d.a(this.i.a(this.b));
                                                            JSONObject jSONObjectOptJSONObject4 = jSONObjectE4.optJSONObject("LegIntSettings");
                                                            dVar = this.b;
                                                            context2 = this.a;
                                                            jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
                                                            jSONArray = new JSONObject(str16).getJSONArray(str15);
                                                            boolean zA4 = g.a(jSONObjectOptJSONObject4, false);
                                                            if (jSONArray != null) {
                                                                gVar.a(jSONArray, jSONObject6, context2);
                                                                if (zA2) {
                                                                    gVar.a(jSONArray, new q(context2), dVar);
                                                                }
                                                            }
                                                            dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
                                                            if (z) {
                                                                c(this.c.l());
                                                                b();
                                                            }
                                                            return zA;
                                                        }
                                                    } else {
                                                        str19 = str22;
                                                        str11 = str5;
                                                        z4 = false;
                                                        fVar = null;
                                                    }
                                                    new com.onetrust.otpublishers.headless.gpp.b(context);
                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                            boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                            if (z4) {
                                                                sharedPreferences3 = fVar;
                                                            } else {
                                                                sharedPreferences3 = sharedPreferences2;
                                                            }
                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean).apply();
                                                        }
                                                    }
                                                    if (jSONObject11.has("CustomJSON")) {
                                                        jSONObject13 = jSONObject11.getJSONObject("CustomJSON");
                                                        if (jSONObject13.has("OverrideTheme")) {
                                                            String string10 = jSONObject13.getString("OverrideTheme");
                                                            str22 = str19;
                                                            str23 = str23;
                                                            try {
                                                                OTLogger.a(4, str23, "Mobile data, override theme = " + string10);
                                                                dVar3.a().edit().putString("OT_MOBILE_DATA_OVERRIDE_THEME", string10).apply();
                                                            } catch (JSONException e13) {
                                                                e = e13;
                                                                OTLogger.a(4, str23, "Error in parseMobileData , message = " + e.getMessage());
                                                            }
                                                        } else {
                                                            str22 = str19;
                                                            str23 = str23;
                                                        }
                                                        if (z) {
                                                            try {
                                                                JSONObject jSONObject18 = jSONObject11.getJSONObject("ucPurposesData");
                                                                z ucpHandler = oTPublishersHeadlessSDK.getUcpHandler();
                                                                ucpHandler.a(jSONObject18);
                                                                ucpHandler.a();
                                                            } catch (JSONException e14) {
                                                                OTLogger.a(6, str23, "Error in parseUCPData :" + e14.getMessage());
                                                            }
                                                            try {
                                                                if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                                    jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                                    if (jSONObject12.has("objectToLI")) {
                                                                        string6 = jSONObject12.getString("objectToLI");
                                                                        OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                                        if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                                            string6 = "ObjectToLI";
                                                                        }
                                                                        dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                                    }
                                                                }
                                                            } catch (JSONException e15) {
                                                                OTLogger.a(6, "RejectAllFlow", "Error on parsing reject all flag. Error = " + e15.getMessage());
                                                            }
                                                        } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                            jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                            if (jSONObject12.has("objectToLI")) {
                                                                string6 = jSONObject12.getString("objectToLI");
                                                                OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                                if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                                    string6 = "ObjectToLI";
                                                                }
                                                                dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                            }
                                                        }
                                                    } else {
                                                        str22 = str19;
                                                        str23 = str23;
                                                        if (z) {
                                                            JSONObject jSONObject19 = jSONObject11.getJSONObject("ucPurposesData");
                                                            z ucpHandler2 = oTPublishersHeadlessSDK.getUcpHandler();
                                                            ucpHandler2.a(jSONObject19);
                                                            ucpHandler2.a();
                                                            if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                                jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                                if (jSONObject12.has("objectToLI")) {
                                                                    string6 = jSONObject12.getString("objectToLI");
                                                                    OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                                        string6 = "ObjectToLI";
                                                                    }
                                                                    dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                                }
                                                            }
                                                        } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                            jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                            if (jSONObject12.has("objectToLI")) {
                                                                string6 = jSONObject12.getString("objectToLI");
                                                                OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                                if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                                    string6 = "ObjectToLI";
                                                                }
                                                                dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                            }
                                                        }
                                                    }
                                                } catch (JSONException e16) {
                                                    e = e16;
                                                    str11 = str5;
                                                    OTLogger.a(4, str23, "Error in parseMobileData , message = " + e.getMessage());
                                                    jSONObjectOptJSONObject = this.c.e().optJSONObject("LegIntSettings");
                                                    if (jSONObjectOptJSONObject != null) {
                                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                    }
                                                    zA = a(str, oTCallback, oTResponse, z);
                                                    jSONObject2 = new JSONObject();
                                                    JSONObject jSONObjectB3 = this.c.b();
                                                    jSONObjectE2 = this.c.e();
                                                    c(jSONObject2, jSONObjectE2);
                                                    b(jSONObject2, jSONObjectB3);
                                                    str13 = str11;
                                                    str14 = str10;
                                                    string5 = this.b.a().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
                                                    if (string5 == null) {
                                                        string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                                        str9 = str9;
                                                        str12 = str12;
                                                        str15 = "Groups";
                                                    } else {
                                                        JSONObject jSONObject110 = new JSONObject(string5);
                                                        jSONArray3 = new JSONArray();
                                                        str15 = "Groups";
                                                        jSONArray4 = jSONObject110.getJSONObject(str21).getJSONObject(str8).getJSONArray(str15);
                                                        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray4)) {
                                                            jSONObject2.put(str15, jSONArray3);
                                                            str9 = str9;
                                                            str12 = str12;
                                                        } else {
                                                            str9 = str9;
                                                            str12 = str12;
                                                            while (i3 < jSONArray4.length()) {
                                                                a(jSONArray3, jSONArray4, i3);
                                                                jSONObject2.put(str15, jSONArray3);
                                                            }
                                                        }
                                                        u.a(jSONArray3, this.b.a());
                                                        if (jSONObjectE2.has("LegIntSettings")) {
                                                            jSONObject2.put("LegIntSettings", jSONObjectE2.getJSONObject("LegIntSettings"));
                                                        }
                                                        string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                                    }
                                                    str16 = string2;
                                                    cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
                                                    cVarC.getClass();
                                                    if (str16 != null) {
                                                        if (!str16.isEmpty()) {
                                                            cVarC.a = new JSONObject(str16);
                                                        }
                                                    }
                                                    this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
                                                    if (zA) {
                                                        new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                                                        jSONObject3 = new JSONObject(str);
                                                        if (jSONObject3.has(str21)) {
                                                            jSONObject4 = jSONObject3.getJSONObject(str21);
                                                            if (jSONObject4.has("OTTData")) {
                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                if (jSONObject5 == null) {
                                                                    string3 = jSONObject5.toString();
                                                                } else {
                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                }
                                                                str17 = string3;
                                                            } else {
                                                                str17 = null;
                                                            }
                                                        } else {
                                                            str17 = str13;
                                                        }
                                                    } else {
                                                        str17 = str13;
                                                    }
                                                    bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
                                                    bVarA.getClass();
                                                    if (str17 != null) {
                                                        if (!str17.isEmpty()) {
                                                            bVarA.a = new JSONObject(str17);
                                                        }
                                                    }
                                                    this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
                                                    b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
                                                    cVar = new c(this.b);
                                                    if (str != null) {
                                                        jSONObject8 = new JSONObject(str);
                                                        if (jSONObject8.has(str21)) {
                                                            cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                                                        }
                                                    }
                                                    if (this.c.b.b()) {
                                                        OTLogger.a(3, str2, "setting vendors to object if empty");
                                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                                    }
                                                    eVar = this.c;
                                                    jSONObjectE = eVar.e();
                                                    if (jSONObjectE.has("IABDataCategories")) {
                                                        jSONObject7 = new JSONObject();
                                                        jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
                                                        while (i2 < jSONArray2.length()) {
                                                            JSONObject jSONObject111 = jSONArray2.getJSONObject(i2);
                                                            jSONObject7.put(jSONObject111.getString("Id"), jSONObject111);
                                                        }
                                                        OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
                                                        eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
                                                    }
                                                    if (z) {
                                                        context3 = this.a;
                                                        str18 = str12;
                                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
                                                        sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
                                                        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
                                                        }
                                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                                        if (d.a(this.i.a(this.b))) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = true;
                                                            if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                                                            }
                                                            if (zA3) {
                                                                if (!a(new JSONObject(str))) {
                                                                    new r(this.a).c();
                                                                }
                                                            }
                                                        }
                                                        zA3 = false;
                                                        if (zA3) {
                                                            if (!a(new JSONObject(str))) {
                                                                new r(this.a).c();
                                                            }
                                                        }
                                                    } else {
                                                        z2 = true;
                                                    }
                                                    string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                                                        j = 0;
                                                    } else {
                                                        j = Long.parseLong(string4);
                                                    }
                                                    if (j == 0) {
                                                        z3 = z2;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    a(str, z3);
                                                    JSONObject jSONObjectE5 = this.c.e();
                                                    new a0().a(jSONObjectE5, this.c);
                                                    new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE5));
                                                    gVar = new g();
                                                    zA2 = d.a(this.i.a(this.b));
                                                    JSONObject jSONObjectOptJSONObject5 = jSONObjectE5.optJSONObject("LegIntSettings");
                                                    dVar = this.b;
                                                    context2 = this.a;
                                                    jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
                                                    jSONArray = new JSONObject(str16).getJSONArray(str15);
                                                    boolean zA5 = g.a(jSONObjectOptJSONObject5, false);
                                                    if (jSONArray != null) {
                                                        gVar.a(jSONArray, jSONObject6, context2);
                                                        if (zA2) {
                                                            gVar.a(jSONArray, new q(context2), dVar);
                                                        }
                                                    }
                                                    dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
                                                    if (z) {
                                                        c(this.c.l());
                                                        b();
                                                    }
                                                    return zA;
                                                }
                                            } catch (JSONException e17) {
                                                e = e17;
                                                str10 = str6;
                                            }
                                        } catch (JSONException e18) {
                                            e = e18;
                                            str10 = str6;
                                            str11 = str5;
                                            str12 = str3;
                                            OTLogger.a(4, str23, "Error in parseMobileData , message = " + e.getMessage());
                                            jSONObjectOptJSONObject = this.c.e().optJSONObject("LegIntSettings");
                                            if (jSONObjectOptJSONObject != null) {
                                                this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                            }
                                            zA = a(str, oTCallback, oTResponse, z);
                                            jSONObject2 = new JSONObject();
                                            JSONObject jSONObjectB4 = this.c.b();
                                            jSONObjectE2 = this.c.e();
                                            c(jSONObject2, jSONObjectE2);
                                            b(jSONObject2, jSONObjectB4);
                                            str13 = str11;
                                            str14 = str10;
                                            string5 = this.b.a().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
                                            if (string5 == null) {
                                                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                                str9 = str9;
                                                str12 = str12;
                                                str15 = "Groups";
                                            } else {
                                                JSONObject jSONObject112 = new JSONObject(string5);
                                                jSONArray3 = new JSONArray();
                                                str15 = "Groups";
                                                jSONArray4 = jSONObject112.getJSONObject(str21).getJSONObject(str8).getJSONArray(str15);
                                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray4)) {
                                                    jSONObject2.put(str15, jSONArray3);
                                                    str9 = str9;
                                                    str12 = str12;
                                                } else {
                                                    str9 = str9;
                                                    str12 = str12;
                                                    while (i3 < jSONArray4.length()) {
                                                        a(jSONArray3, jSONArray4, i3);
                                                        jSONObject2.put(str15, jSONArray3);
                                                    }
                                                }
                                                u.a(jSONArray3, this.b.a());
                                                if (jSONObjectE2.has("LegIntSettings")) {
                                                    jSONObject2.put("LegIntSettings", jSONObjectE2.getJSONObject("LegIntSettings"));
                                                }
                                                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                            }
                                            str16 = string2;
                                            cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
                                            cVarC.getClass();
                                            if (str16 != null) {
                                                if (!str16.isEmpty()) {
                                                    cVarC.a = new JSONObject(str16);
                                                }
                                            }
                                            this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
                                            if (zA) {
                                                new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                                                jSONObject3 = new JSONObject(str);
                                                if (jSONObject3.has(str21)) {
                                                    jSONObject4 = jSONObject3.getJSONObject(str21);
                                                    if (jSONObject4.has("OTTData")) {
                                                        jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                        if (jSONObject5 == null) {
                                                            string3 = jSONObject5.toString();
                                                        } else {
                                                            string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                        }
                                                        str17 = string3;
                                                    } else {
                                                        str17 = null;
                                                    }
                                                } else {
                                                    str17 = str13;
                                                }
                                            } else {
                                                str17 = str13;
                                            }
                                            bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
                                            bVarA.getClass();
                                            if (str17 != null) {
                                                if (!str17.isEmpty()) {
                                                    bVarA.a = new JSONObject(str17);
                                                }
                                            }
                                            this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
                                            b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
                                            cVar = new c(this.b);
                                            if (str != null) {
                                                jSONObject8 = new JSONObject(str);
                                                if (jSONObject8.has(str21)) {
                                                    cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                                                }
                                            }
                                            if (this.c.b.b()) {
                                                OTLogger.a(3, str2, "setting vendors to object if empty");
                                                oTPublishersHeadlessSDK.reInitVendorArray();
                                            }
                                            eVar = this.c;
                                            jSONObjectE = eVar.e();
                                            if (jSONObjectE.has("IABDataCategories")) {
                                                jSONObject7 = new JSONObject();
                                                jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
                                                while (i2 < jSONArray2.length()) {
                                                    JSONObject jSONObject113 = jSONArray2.getJSONObject(i2);
                                                    jSONObject7.put(jSONObject113.getString("Id"), jSONObject113);
                                                }
                                                OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
                                                eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
                                            }
                                            if (z) {
                                                context3 = this.a;
                                                str18 = str12;
                                                dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
                                                sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
                                                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
                                                }
                                                PreferenceManager.getDefaultSharedPreferences(context3);
                                                if (d.a(this.i.a(this.b))) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                    if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                        zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                                                    }
                                                    if (zA3) {
                                                        if (!a(new JSONObject(str))) {
                                                            new r(this.a).c();
                                                        }
                                                    }
                                                }
                                                zA3 = false;
                                                if (zA3) {
                                                    if (!a(new JSONObject(str))) {
                                                        new r(this.a).c();
                                                    }
                                                }
                                            } else {
                                                z2 = true;
                                            }
                                            string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                            if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                                                j = 0;
                                            } else {
                                                j = Long.parseLong(string4);
                                            }
                                            if (j == 0) {
                                                z3 = z2;
                                            } else {
                                                z3 = false;
                                            }
                                            a(str, z3);
                                            JSONObject jSONObjectE6 = this.c.e();
                                            new a0().a(jSONObjectE6, this.c);
                                            new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE6));
                                            gVar = new g();
                                            zA2 = d.a(this.i.a(this.b));
                                            JSONObject jSONObjectOptJSONObject6 = jSONObjectE6.optJSONObject("LegIntSettings");
                                            dVar = this.b;
                                            context2 = this.a;
                                            jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
                                            jSONArray = new JSONObject(str16).getJSONArray(str15);
                                            boolean zA6 = g.a(jSONObjectOptJSONObject6, false);
                                            if (jSONArray != null) {
                                                gVar.a(jSONArray, jSONObject6, context2);
                                                if (zA2) {
                                                    gVar.a(jSONArray, new q(context2), dVar);
                                                }
                                            }
                                            dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
                                            if (z) {
                                                c(this.c.l());
                                                b();
                                            }
                                            return zA;
                                        }
                                    } else {
                                        str23 = str23;
                                        str9 = str4;
                                        str10 = str6;
                                        str11 = str5;
                                        str12 = str3;
                                    }
                                } else {
                                    str23 = str23;
                                    str9 = str4;
                                    str10 = str6;
                                    str11 = str5;
                                    str12 = str3;
                                }
                                jSONObjectOptJSONObject = this.c.e().optJSONObject("LegIntSettings");
                                if (jSONObjectOptJSONObject != null) {
                                    this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                }
                                zA = a(str, oTCallback, oTResponse, z);
                                jSONObject2 = new JSONObject();
                                JSONObject jSONObjectB5 = this.c.b();
                                jSONObjectE2 = this.c.e();
                                c(jSONObject2, jSONObjectE2);
                                b(jSONObject2, jSONObjectB5);
                                str13 = str11;
                                str14 = str10;
                                try {
                                    string5 = this.b.a().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
                                    if (string5 == null) {
                                        string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                        str9 = str9;
                                        str12 = str12;
                                        str15 = "Groups";
                                    } else {
                                        JSONObject jSONObject114 = new JSONObject(string5);
                                        jSONArray3 = new JSONArray();
                                        str15 = "Groups";
                                        jSONArray4 = jSONObject114.getJSONObject(str21).getJSONObject(str8).getJSONArray(str15);
                                        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray4)) {
                                            jSONObject2.put(str15, jSONArray3);
                                            str9 = str9;
                                            str12 = str12;
                                        } else {
                                            str9 = str9;
                                            str12 = str12;
                                            while (i3 < jSONArray4.length()) {
                                                a(jSONArray3, jSONArray4, i3);
                                                jSONObject2.put(str15, jSONArray3);
                                            }
                                        }
                                        u.a(jSONArray3, this.b.a());
                                        if (jSONObjectE2.has("LegIntSettings")) {
                                            jSONObject2.put("LegIntSettings", jSONObjectE2.getJSONObject("LegIntSettings"));
                                        }
                                        string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                    }
                                } catch (JSONException e19) {
                                    e = e19;
                                    str15 = "Groups";
                                    OTLogger.a(6, str2, "Error on parsing preference center data. Error msg = " + e.getMessage());
                                    string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                    str16 = string2;
                                    cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
                                    cVarC.getClass();
                                    if (str16 != null) {
                                        if (!str16.isEmpty()) {
                                            cVarC.a = new JSONObject(str16);
                                        }
                                    }
                                    this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
                                    if (zA) {
                                        new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                                        jSONObject3 = new JSONObject(str);
                                        if (jSONObject3.has(str21)) {
                                            jSONObject4 = jSONObject3.getJSONObject(str21);
                                            if (jSONObject4.has("OTTData")) {
                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                if (jSONObject5 == null) {
                                                    string3 = jSONObject5.toString();
                                                } else {
                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                }
                                                str17 = string3;
                                            } else {
                                                str17 = null;
                                            }
                                        } else {
                                            str17 = str13;
                                        }
                                    } else {
                                        str17 = str13;
                                    }
                                    bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
                                    bVarA.getClass();
                                    if (str17 != null) {
                                        if (!str17.isEmpty()) {
                                            bVarA.a = new JSONObject(str17);
                                        }
                                    }
                                    this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
                                    b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
                                    cVar = new c(this.b);
                                    if (str != null) {
                                        jSONObject8 = new JSONObject(str);
                                        if (jSONObject8.has(str21)) {
                                            cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                                        }
                                    }
                                    if (this.c.b.b()) {
                                        OTLogger.a(3, str2, "setting vendors to object if empty");
                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                    }
                                    eVar = this.c;
                                    jSONObjectE = eVar.e();
                                    if (jSONObjectE.has("IABDataCategories")) {
                                        jSONObject7 = new JSONObject();
                                        jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
                                        while (i2 < jSONArray2.length()) {
                                            JSONObject jSONObject115 = jSONArray2.getJSONObject(i2);
                                            jSONObject7.put(jSONObject115.getString("Id"), jSONObject115);
                                        }
                                        OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
                                        eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
                                    }
                                    if (z) {
                                        context3 = this.a;
                                        str18 = str12;
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
                                        sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
                                        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
                                        }
                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                        if (d.a(this.i.a(this.b))) {
                                            z2 = true;
                                        } else {
                                            z2 = true;
                                            if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                                            }
                                            if (zA3) {
                                                if (!a(new JSONObject(str))) {
                                                    new r(this.a).c();
                                                }
                                            }
                                        }
                                        zA3 = false;
                                        if (zA3) {
                                            if (!a(new JSONObject(str))) {
                                                new r(this.a).c();
                                            }
                                        }
                                    } else {
                                        z2 = true;
                                    }
                                    string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(string4);
                                    }
                                    if (j == 0) {
                                        z3 = z2;
                                    } else {
                                        z3 = false;
                                    }
                                    a(str, z3);
                                    JSONObject jSONObjectE7 = this.c.e();
                                    new a0().a(jSONObjectE7, this.c);
                                    new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE7));
                                    gVar = new g();
                                    zA2 = d.a(this.i.a(this.b));
                                    JSONObject jSONObjectOptJSONObject7 = jSONObjectE7.optJSONObject("LegIntSettings");
                                    dVar = this.b;
                                    context2 = this.a;
                                    jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
                                    jSONArray = new JSONObject(str16).getJSONArray(str15);
                                    boolean zA7 = g.a(jSONObjectOptJSONObject7, false);
                                    if (jSONArray != null) {
                                        gVar.a(jSONArray, jSONObject6, context2);
                                        if (zA2) {
                                            gVar.a(jSONArray, new q(context2), dVar);
                                        }
                                    }
                                    dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
                                    if (z) {
                                        c(this.c.l());
                                        b();
                                    }
                                    return zA;
                                }
                                str16 = string2;
                                cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
                                cVarC.getClass();
                                if (str16 != null) {
                                    if (!str16.isEmpty()) {
                                        cVarC.a = new JSONObject(str16);
                                    }
                                }
                                this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
                                if (zA) {
                                    new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                                    jSONObject3 = new JSONObject(str);
                                    if (jSONObject3.has(str21)) {
                                        jSONObject4 = jSONObject3.getJSONObject(str21);
                                        if (jSONObject4.has("OTTData")) {
                                            jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                            if (jSONObject5 == null) {
                                                string3 = jSONObject5.toString();
                                            } else {
                                                string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                            }
                                            str17 = string3;
                                        } else {
                                            str17 = null;
                                        }
                                    } else {
                                        str17 = str13;
                                    }
                                } else {
                                    str17 = str13;
                                }
                                bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
                                bVarA.getClass();
                                if (str17 != null) {
                                    if (!str17.isEmpty()) {
                                        bVarA.a = new JSONObject(str17);
                                    }
                                }
                                this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
                                b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
                                cVar = new c(this.b);
                                if (str != null) {
                                    jSONObject8 = new JSONObject(str);
                                    if (jSONObject8.has(str21)) {
                                        cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                                    }
                                }
                                if (this.c.b.b()) {
                                    OTLogger.a(3, str2, "setting vendors to object if empty");
                                    oTPublishersHeadlessSDK.reInitVendorArray();
                                }
                                eVar = this.c;
                                jSONObjectE = eVar.e();
                                if (jSONObjectE.has("IABDataCategories")) {
                                    jSONObject7 = new JSONObject();
                                    jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
                                    while (i2 < jSONArray2.length()) {
                                        JSONObject jSONObject116 = jSONArray2.getJSONObject(i2);
                                        jSONObject7.put(jSONObject116.getString("Id"), jSONObject116);
                                    }
                                    OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
                                    eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
                                }
                                if (z) {
                                    context3 = this.a;
                                    str18 = str12;
                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
                                    sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
                                    if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
                                    }
                                    PreferenceManager.getDefaultSharedPreferences(context3);
                                    if (d.a(this.i.a(this.b))) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                        if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                            zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                                        }
                                        if (zA3) {
                                            if (!a(new JSONObject(str))) {
                                                new r(this.a).c();
                                            }
                                        }
                                    }
                                    zA3 = false;
                                    if (zA3) {
                                        if (!a(new JSONObject(str))) {
                                            new r(this.a).c();
                                        }
                                    }
                                } else {
                                    z2 = true;
                                }
                                string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(string4);
                                }
                                if (j == 0) {
                                    z3 = z2;
                                } else {
                                    z3 = false;
                                }
                                a(str, z3);
                                JSONObject jSONObjectE8 = this.c.e();
                                new a0().a(jSONObjectE8, this.c);
                                new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE8));
                                gVar = new g();
                                zA2 = d.a(this.i.a(this.b));
                                JSONObject jSONObjectOptJSONObject8 = jSONObjectE8.optJSONObject("LegIntSettings");
                                dVar = this.b;
                                context2 = this.a;
                                jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
                                jSONArray = new JSONObject(str16).getJSONArray(str15);
                                boolean zA8 = g.a(jSONObjectOptJSONObject8, false);
                                if (jSONArray != null) {
                                    gVar.a(jSONArray, jSONObject6, context2);
                                    if (zA2) {
                                        gVar.a(jSONArray, new q(context2), dVar);
                                    }
                                }
                                dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
                                if (z) {
                                    c(this.c.l());
                                    b();
                                }
                                return zA;
                            }
                        } else {
                            try {
                                string7 = JSONObjectInstrumentation.toString(jSONObject15);
                            } catch (Exception e20) {
                                e = e20;
                                str6 = r11;
                                str5 = str20;
                                str7 = "MobileData";
                                str8 = "DomainData";
                                i = 6;
                                OTLogger.a(i, str2, "error while parsing ott data " + e.getMessage());
                                jSONObject = new JSONObject();
                                jSONObjectE3 = this.c.e();
                                JSONObject jSONObjectB6 = this.c.b();
                                b(jSONObject, jSONObjectE3, "AlertNoticeText");
                                b(jSONObject, jSONObjectE3, "AlertCloseText");
                                b(jSONObject, jSONObjectE3, "AlertMoreInfoText");
                                b(jSONObject, jSONObjectE3, "CookieSettingButtonText");
                                b(jSONObject, jSONObjectE3, "AlertAllowCookiesText");
                                b(jSONObject, jSONObjectE3, "BannerTitle");
                                a(jSONObject, jSONObjectE3, "ForceConsent");
                                b(jSONObject, jSONObjectE3, "BannerPosition");
                                b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
                                a(jSONObject, jSONObjectE3, "showBannerCloseButton");
                                b(jSONObject, jSONObjectE3, "AlertLayout");
                                a(jSONObject, jSONObjectE3, "Flat");
                                a(jSONObject, jSONObjectE3, "FloatingFlat");
                                a(jSONObject, jSONObjectE3, "FloatingRoundedCorner");
                                a(jSONObject, jSONObjectE3, "FloatingRoundedIcon");
                                a(jSONObject, jSONObjectE3, "FloatingRounded");
                                a(jSONObject, jSONObjectE3, "CenterRounded");
                                b(jSONObject, jSONObjectE3, "BannerIABPartnersLink");
                                b(jSONObject, jSONObjectE3, "BannerPurposeTitle");
                                b(jSONObject, jSONObjectE3, "BannerPurposeDescription");
                                b(jSONObject, jSONObjectE3, "BannerFeatureTitle");
                                b(jSONObject, jSONObjectE3, "BannerFeatureDescription");
                                b(jSONObject, jSONObjectE3, "BannerLink");
                                b(jSONObject, jSONObjectE3, "BannerLinkText");
                                a(jSONObject, jSONObjectE3, "BannerShowRejectAllButton");
                                b(jSONObject, jSONObjectE3, "BannerRejectAllButtonText");
                                a(jSONObject, jSONObjectE3, "BannerSettingsButtonDisplayLink");
                                b(jSONObject, jSONObjectB6, "BannerCustomCSS");
                                b(jSONObject, jSONObjectB6, "BannerMPButtonColor");
                                b(jSONObject, jSONObjectB6, "BannerMPButtonTextColor");
                                b(jSONObject, jSONObjectB6, "TextColor");
                                b(jSONObject, jSONObjectB6, "ButtonColor");
                                b(jSONObject, jSONObjectB6, "ButtonTextColor");
                                b(jSONObject, jSONObjectB6, "BackgroundColor");
                                b(jSONObject, jSONObjectB6, "OptanonLogo");
                                b(jSONObject, jSONObjectB6, "BannerLinksTextColor");
                                a(jSONObject, jSONObjectB6, "ShowBannerAcceptButton");
                                a(jSONObject, jSONObjectB6, "ShowBannerCookieSettings");
                                a(jSONObject, jSONObjectE3);
                                b(jSONObject, jSONObjectE3, "BannerAdditionalDescription");
                                b(jSONObject, jSONObjectE3, "BannerAdditionalDescPlacement");
                                if (jSONObjectE3.has("ReconsentFrequencyDays")) {
                                    jSONObject.put("ReconsentFrequencyDays", jSONObjectE3.getInt("ReconsentFrequencyDays"));
                                }
                                if (jSONObjectE3.has("IABReconsentFrequencyDays")) {
                                    jSONObject.put("IABReconsentFrequencyDays", jSONObjectE3.getInt("IABReconsentFrequencyDays"));
                                }
                                b(jSONObject, jSONObjectE3, "PCPrivacyLinkActionAriaLabel");
                                b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
                                b(jSONObject, jSONObjectE3, "BannerLogoAriaLabel");
                                string = JSONObjectInstrumentation.toString(jSONObject);
                                this.b.a().edit().putString("OTT_BANNER_DATA", string).apply();
                                aVarB = com.onetrust.otpublishers.headless.UI.b.b.a.b();
                                aVarB.getClass();
                                if (string != null) {
                                    if (!string.isEmpty()) {
                                        aVarB.a = new JSONObject(string);
                                    }
                                }
                                context = this.a;
                                jSONObject9 = new JSONObject(str);
                                if (jSONObject9.has(str21)) {
                                    jSONObject10 = jSONObject9.getJSONObject(str21);
                                    if (jSONObject10.has(str7)) {
                                        jSONObject11 = jSONObject10.getJSONObject(str7);
                                        StringBuilder sb2 = new StringBuilder();
                                        str9 = str4;
                                        sb2.append(str9);
                                        str12 = str3;
                                        sb2.append(str12);
                                        sharedPreferences2 = context.getSharedPreferences(sb2.toString(), 0);
                                        str10 = str6;
                                        if (u.a(context.getSharedPreferences(str9 + str12, 0).getString(str10, Boolean.FALSE.toString()), false)) {
                                            str19 = str22;
                                            str11 = str5;
                                            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences2, sharedPreferences2.getString(str19, str11));
                                            z4 = true;
                                        } else {
                                            str19 = str22;
                                            str11 = str5;
                                            z4 = false;
                                            fVar = null;
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.b(context);
                                        jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                boolean zOptBoolean2 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                if (z4) {
                                                    sharedPreferences3 = fVar;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences2;
                                                }
                                                sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean2).apply();
                                            }
                                        }
                                        if (jSONObject11.has("CustomJSON")) {
                                            jSONObject13 = jSONObject11.getJSONObject("CustomJSON");
                                            if (jSONObject13.has("OverrideTheme")) {
                                                String string11 = jSONObject13.getString("OverrideTheme");
                                                str22 = str19;
                                                str23 = str23;
                                                OTLogger.a(4, str23, "Mobile data, override theme = " + string11);
                                                dVar3.a().edit().putString("OT_MOBILE_DATA_OVERRIDE_THEME", string11).apply();
                                            } else {
                                                str22 = str19;
                                                str23 = str23;
                                            }
                                            if (z) {
                                                JSONObject jSONObject117 = jSONObject11.getJSONObject("ucPurposesData");
                                                z ucpHandler3 = oTPublishersHeadlessSDK.getUcpHandler();
                                                ucpHandler3.a(jSONObject117);
                                                ucpHandler3.a();
                                                if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                    jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                    if (jSONObject12.has("objectToLI")) {
                                                        string6 = jSONObject12.getString("objectToLI");
                                                        OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                        if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                            string6 = "ObjectToLI";
                                                        }
                                                        dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                    }
                                                }
                                            } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                if (jSONObject12.has("objectToLI")) {
                                                    string6 = jSONObject12.getString("objectToLI");
                                                    OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                        string6 = "ObjectToLI";
                                                    }
                                                    dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                }
                                            }
                                        } else {
                                            str22 = str19;
                                            str23 = str23;
                                            if (z) {
                                                JSONObject jSONObject118 = jSONObject11.getJSONObject("ucPurposesData");
                                                z ucpHandler4 = oTPublishersHeadlessSDK.getUcpHandler();
                                                ucpHandler4.a(jSONObject118);
                                                ucpHandler4.a();
                                                if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                    jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                    if (jSONObject12.has("objectToLI")) {
                                                        string6 = jSONObject12.getString("objectToLI");
                                                        OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                        if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                            string6 = "ObjectToLI";
                                                        }
                                                        dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                    }
                                                }
                                            } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                if (jSONObject12.has("objectToLI")) {
                                                    string6 = jSONObject12.getString("objectToLI");
                                                    OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                        string6 = "ObjectToLI";
                                                    }
                                                    dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                }
                                            }
                                        }
                                    } else {
                                        str23 = str23;
                                        str9 = str4;
                                        str10 = str6;
                                        str11 = str5;
                                        str12 = str3;
                                    }
                                } else {
                                    str23 = str23;
                                    str9 = str4;
                                    str10 = str6;
                                    str11 = str5;
                                    str12 = str3;
                                }
                                jSONObjectOptJSONObject = this.c.e().optJSONObject("LegIntSettings");
                                if (jSONObjectOptJSONObject != null) {
                                    this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                }
                                zA = a(str, oTCallback, oTResponse, z);
                                jSONObject2 = new JSONObject();
                                JSONObject jSONObjectB7 = this.c.b();
                                jSONObjectE2 = this.c.e();
                                c(jSONObject2, jSONObjectE2);
                                b(jSONObject2, jSONObjectB7);
                                str13 = str11;
                                str14 = str10;
                                string5 = this.b.a().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
                                if (string5 == null) {
                                    string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                    str9 = str9;
                                    str12 = str12;
                                    str15 = "Groups";
                                } else {
                                    JSONObject jSONObject119 = new JSONObject(string5);
                                    jSONArray3 = new JSONArray();
                                    str15 = "Groups";
                                    jSONArray4 = jSONObject119.getJSONObject(str21).getJSONObject(str8).getJSONArray(str15);
                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray4)) {
                                        jSONObject2.put(str15, jSONArray3);
                                        str9 = str9;
                                        str12 = str12;
                                    } else {
                                        str9 = str9;
                                        str12 = str12;
                                        while (i3 < jSONArray4.length()) {
                                            a(jSONArray3, jSONArray4, i3);
                                            jSONObject2.put(str15, jSONArray3);
                                        }
                                    }
                                    u.a(jSONArray3, this.b.a());
                                    if (jSONObjectE2.has("LegIntSettings")) {
                                        jSONObject2.put("LegIntSettings", jSONObjectE2.getJSONObject("LegIntSettings"));
                                    }
                                    string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                }
                                str16 = string2;
                                cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
                                cVarC.getClass();
                                if (str16 != null) {
                                    if (!str16.isEmpty()) {
                                        cVarC.a = new JSONObject(str16);
                                    }
                                }
                                this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
                                if (zA) {
                                    new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                                    jSONObject3 = new JSONObject(str);
                                    if (jSONObject3.has(str21)) {
                                        jSONObject4 = jSONObject3.getJSONObject(str21);
                                        if (jSONObject4.has("OTTData")) {
                                            jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                            if (jSONObject5 == null) {
                                                string3 = jSONObject5.toString();
                                            } else {
                                                string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                            }
                                            str17 = string3;
                                        } else {
                                            str17 = null;
                                        }
                                    } else {
                                        str17 = str13;
                                    }
                                } else {
                                    str17 = str13;
                                }
                                bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
                                bVarA.getClass();
                                if (str17 != null) {
                                    if (!str17.isEmpty()) {
                                        bVarA.a = new JSONObject(str17);
                                    }
                                }
                                this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
                                b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
                                cVar = new c(this.b);
                                if (str != null) {
                                    jSONObject8 = new JSONObject(str);
                                    if (jSONObject8.has(str21)) {
                                        cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                                    }
                                }
                                if (this.c.b.b()) {
                                    OTLogger.a(3, str2, "setting vendors to object if empty");
                                    oTPublishersHeadlessSDK.reInitVendorArray();
                                }
                                eVar = this.c;
                                jSONObjectE = eVar.e();
                                if (jSONObjectE.has("IABDataCategories")) {
                                    jSONObject7 = new JSONObject();
                                    jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
                                    while (i2 < jSONArray2.length()) {
                                        JSONObject jSONObject1110 = jSONArray2.getJSONObject(i2);
                                        jSONObject7.put(jSONObject1110.getString("Id"), jSONObject1110);
                                    }
                                    OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
                                    eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
                                }
                                if (z) {
                                    context3 = this.a;
                                    str18 = str12;
                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
                                    sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
                                    if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
                                    }
                                    PreferenceManager.getDefaultSharedPreferences(context3);
                                    if (d.a(this.i.a(this.b))) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                        if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                            zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                                        }
                                        if (zA3) {
                                            if (!a(new JSONObject(str))) {
                                                new r(this.a).c();
                                            }
                                        }
                                    }
                                    zA3 = false;
                                    if (zA3) {
                                        if (!a(new JSONObject(str))) {
                                            new r(this.a).c();
                                        }
                                    }
                                } else {
                                    z2 = true;
                                }
                                string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(string4);
                                }
                                if (j == 0) {
                                    z3 = z2;
                                } else {
                                    z3 = false;
                                }
                                a(str, z3);
                                JSONObject jSONObjectE9 = this.c.e();
                                new a0().a(jSONObjectE9, this.c);
                                new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE9));
                                gVar = new g();
                                zA2 = d.a(this.i.a(this.b));
                                JSONObject jSONObjectOptJSONObject9 = jSONObjectE9.optJSONObject("LegIntSettings");
                                dVar = this.b;
                                context2 = this.a;
                                jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
                                jSONArray = new JSONObject(str16).getJSONArray(str15);
                                boolean zA9 = g.a(jSONObjectOptJSONObject9, false);
                                if (jSONArray != null) {
                                    gVar.a(jSONArray, jSONObject6, context2);
                                    if (zA2) {
                                        gVar.a(jSONArray, new q(context2), dVar);
                                    }
                                }
                                dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
                                if (z) {
                                    c(this.c.l());
                                    b();
                                }
                                return zA;
                            }
                        }
                        str6 = r11;
                        try {
                            editorEdit.putString("OT_CULTURE_DATA", string7).apply();
                            cVar2.a(true, sharedPreferencesA, jSONObject15, this.d);
                            if (jSONObject15.has("CommonData")) {
                                JSONObject jSONObject20 = jSONObject15.getJSONObject("CommonData");
                                sharedPreferencesA.edit().putString("OTT_CULTURE_COMMON_DATA", jSONObject20 == null ? jSONObject20.toString() : JSONObjectInstrumentation.toString(jSONObject20)).apply();
                                cVar2.a(true, "common data : ", jSONObject20 == null ? jSONObject20.toString() : JSONObjectInstrumentation.toString(jSONObject20));
                            }
                            if (jSONObject15.has("MobileData")) {
                                JSONObject jSONObject21 = jSONObject15.getJSONObject("MobileData");
                                sharedPreferencesA.edit().putString("OT_MOBILE_DATA", jSONObject21 == null ? jSONObject21.toString() : JSONObjectInstrumentation.toString(jSONObject21)).apply();
                                cVar2.a(true, "mobile data json : ", jSONObject21 == null ? jSONObject21.toString() : JSONObjectInstrumentation.toString(jSONObject21));
                            }
                        } catch (Exception e21) {
                            e = e21;
                            str5 = str20;
                            str7 = "MobileData";
                            str8 = "DomainData";
                            i = 6;
                            OTLogger.a(i, str2, "error while parsing ott data " + e.getMessage());
                            jSONObject = new JSONObject();
                            jSONObjectE3 = this.c.e();
                            JSONObject jSONObjectB8 = this.c.b();
                            b(jSONObject, jSONObjectE3, "AlertNoticeText");
                            b(jSONObject, jSONObjectE3, "AlertCloseText");
                            b(jSONObject, jSONObjectE3, "AlertMoreInfoText");
                            b(jSONObject, jSONObjectE3, "CookieSettingButtonText");
                            b(jSONObject, jSONObjectE3, "AlertAllowCookiesText");
                            b(jSONObject, jSONObjectE3, "BannerTitle");
                            a(jSONObject, jSONObjectE3, "ForceConsent");
                            b(jSONObject, jSONObjectE3, "BannerPosition");
                            b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
                            a(jSONObject, jSONObjectE3, "showBannerCloseButton");
                            b(jSONObject, jSONObjectE3, "AlertLayout");
                            a(jSONObject, jSONObjectE3, "Flat");
                            a(jSONObject, jSONObjectE3, "FloatingFlat");
                            a(jSONObject, jSONObjectE3, "FloatingRoundedCorner");
                            a(jSONObject, jSONObjectE3, "FloatingRoundedIcon");
                            a(jSONObject, jSONObjectE3, "FloatingRounded");
                            a(jSONObject, jSONObjectE3, "CenterRounded");
                            b(jSONObject, jSONObjectE3, "BannerIABPartnersLink");
                            b(jSONObject, jSONObjectE3, "BannerPurposeTitle");
                            b(jSONObject, jSONObjectE3, "BannerPurposeDescription");
                            b(jSONObject, jSONObjectE3, "BannerFeatureTitle");
                            b(jSONObject, jSONObjectE3, "BannerFeatureDescription");
                            b(jSONObject, jSONObjectE3, "BannerLink");
                            b(jSONObject, jSONObjectE3, "BannerLinkText");
                            a(jSONObject, jSONObjectE3, "BannerShowRejectAllButton");
                            b(jSONObject, jSONObjectE3, "BannerRejectAllButtonText");
                            a(jSONObject, jSONObjectE3, "BannerSettingsButtonDisplayLink");
                            b(jSONObject, jSONObjectB8, "BannerCustomCSS");
                            b(jSONObject, jSONObjectB8, "BannerMPButtonColor");
                            b(jSONObject, jSONObjectB8, "BannerMPButtonTextColor");
                            b(jSONObject, jSONObjectB8, "TextColor");
                            b(jSONObject, jSONObjectB8, "ButtonColor");
                            b(jSONObject, jSONObjectB8, "ButtonTextColor");
                            b(jSONObject, jSONObjectB8, "BackgroundColor");
                            b(jSONObject, jSONObjectB8, "OptanonLogo");
                            b(jSONObject, jSONObjectB8, "BannerLinksTextColor");
                            a(jSONObject, jSONObjectB8, "ShowBannerAcceptButton");
                            a(jSONObject, jSONObjectB8, "ShowBannerCookieSettings");
                            a(jSONObject, jSONObjectE3);
                            b(jSONObject, jSONObjectE3, "BannerAdditionalDescription");
                            b(jSONObject, jSONObjectE3, "BannerAdditionalDescPlacement");
                            if (jSONObjectE3.has("ReconsentFrequencyDays")) {
                                jSONObject.put("ReconsentFrequencyDays", jSONObjectE3.getInt("ReconsentFrequencyDays"));
                            }
                            if (jSONObjectE3.has("IABReconsentFrequencyDays")) {
                                jSONObject.put("IABReconsentFrequencyDays", jSONObjectE3.getInt("IABReconsentFrequencyDays"));
                            }
                            b(jSONObject, jSONObjectE3, "PCPrivacyLinkActionAriaLabel");
                            b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
                            b(jSONObject, jSONObjectE3, "BannerLogoAriaLabel");
                            string = JSONObjectInstrumentation.toString(jSONObject);
                            this.b.a().edit().putString("OTT_BANNER_DATA", string).apply();
                            aVarB = com.onetrust.otpublishers.headless.UI.b.b.a.b();
                            aVarB.getClass();
                            if (string != null) {
                                if (!string.isEmpty()) {
                                    aVarB.a = new JSONObject(string);
                                }
                            }
                            context = this.a;
                            jSONObject9 = new JSONObject(str);
                            if (jSONObject9.has(str21)) {
                                jSONObject10 = jSONObject9.getJSONObject(str21);
                                if (jSONObject10.has(str7)) {
                                    jSONObject11 = jSONObject10.getJSONObject(str7);
                                    StringBuilder sb3 = new StringBuilder();
                                    str9 = str4;
                                    sb3.append(str9);
                                    str12 = str3;
                                    sb3.append(str12);
                                    sharedPreferences2 = context.getSharedPreferences(sb3.toString(), 0);
                                    str10 = str6;
                                    if (u.a(context.getSharedPreferences(str9 + str12, 0).getString(str10, Boolean.FALSE.toString()), false)) {
                                        str19 = str22;
                                        str11 = str5;
                                        fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences2, sharedPreferences2.getString(str19, str11));
                                        z4 = true;
                                    } else {
                                        str19 = str22;
                                        str11 = str5;
                                        z4 = false;
                                        fVar = null;
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.b(context);
                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                            boolean zOptBoolean3 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                            if (z4) {
                                                sharedPreferences3 = fVar;
                                            } else {
                                                sharedPreferences3 = sharedPreferences2;
                                            }
                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean3).apply();
                                        }
                                    }
                                    if (jSONObject11.has("CustomJSON")) {
                                        jSONObject13 = jSONObject11.getJSONObject("CustomJSON");
                                        if (jSONObject13.has("OverrideTheme")) {
                                            String string12 = jSONObject13.getString("OverrideTheme");
                                            str22 = str19;
                                            str23 = str23;
                                            OTLogger.a(4, str23, "Mobile data, override theme = " + string12);
                                            dVar3.a().edit().putString("OT_MOBILE_DATA_OVERRIDE_THEME", string12).apply();
                                        } else {
                                            str22 = str19;
                                            str23 = str23;
                                        }
                                        if (z) {
                                            JSONObject jSONObject1111 = jSONObject11.getJSONObject("ucPurposesData");
                                            z ucpHandler5 = oTPublishersHeadlessSDK.getUcpHandler();
                                            ucpHandler5.a(jSONObject1111);
                                            ucpHandler5.a();
                                            if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                if (jSONObject12.has("objectToLI")) {
                                                    string6 = jSONObject12.getString("objectToLI");
                                                    OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                        string6 = "ObjectToLI";
                                                    }
                                                    dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                }
                                            }
                                        } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                            jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                            if (jSONObject12.has("objectToLI")) {
                                                string6 = jSONObject12.getString("objectToLI");
                                                OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                    string6 = "ObjectToLI";
                                                }
                                                dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                            }
                                        }
                                    } else {
                                        str22 = str19;
                                        str23 = str23;
                                        if (z) {
                                            JSONObject jSONObject1112 = jSONObject11.getJSONObject("ucPurposesData");
                                            z ucpHandler6 = oTPublishersHeadlessSDK.getUcpHandler();
                                            ucpHandler6.a(jSONObject1112);
                                            ucpHandler6.a();
                                            if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                                jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                                if (jSONObject12.has("objectToLI")) {
                                                    string6 = jSONObject12.getString("objectToLI");
                                                    OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                        string6 = "ObjectToLI";
                                                    }
                                                    dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                                }
                                            }
                                        } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                            jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                            if (jSONObject12.has("objectToLI")) {
                                                string6 = jSONObject12.getString("objectToLI");
                                                OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                                if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                                    string6 = "ObjectToLI";
                                                }
                                                dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                            }
                                        }
                                    }
                                } else {
                                    str23 = str23;
                                    str9 = str4;
                                    str10 = str6;
                                    str11 = str5;
                                    str12 = str3;
                                }
                            } else {
                                str23 = str23;
                                str9 = str4;
                                str10 = str6;
                                str11 = str5;
                                str12 = str3;
                            }
                            jSONObjectOptJSONObject = this.c.e().optJSONObject("LegIntSettings");
                            if (jSONObjectOptJSONObject != null) {
                                this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                            }
                            zA = a(str, oTCallback, oTResponse, z);
                            jSONObject2 = new JSONObject();
                            JSONObject jSONObjectB9 = this.c.b();
                            jSONObjectE2 = this.c.e();
                            c(jSONObject2, jSONObjectE2);
                            b(jSONObject2, jSONObjectB9);
                            str13 = str11;
                            str14 = str10;
                            string5 = this.b.a().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
                            if (string5 == null) {
                                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                str9 = str9;
                                str12 = str12;
                                str15 = "Groups";
                            } else {
                                JSONObject jSONObject1113 = new JSONObject(string5);
                                jSONArray3 = new JSONArray();
                                str15 = "Groups";
                                jSONArray4 = jSONObject1113.getJSONObject(str21).getJSONObject(str8).getJSONArray(str15);
                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray4)) {
                                    jSONObject2.put(str15, jSONArray3);
                                    str9 = str9;
                                    str12 = str12;
                                } else {
                                    str9 = str9;
                                    str12 = str12;
                                    while (i3 < jSONArray4.length()) {
                                        a(jSONArray3, jSONArray4, i3);
                                        jSONObject2.put(str15, jSONArray3);
                                    }
                                }
                                u.a(jSONArray3, this.b.a());
                                if (jSONObjectE2.has("LegIntSettings")) {
                                    jSONObject2.put("LegIntSettings", jSONObjectE2.getJSONObject("LegIntSettings"));
                                }
                                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                            }
                            str16 = string2;
                            cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
                            cVarC.getClass();
                            if (str16 != null) {
                                if (!str16.isEmpty()) {
                                    cVarC.a = new JSONObject(str16);
                                }
                            }
                            this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
                            if (zA) {
                                new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                                jSONObject3 = new JSONObject(str);
                                if (jSONObject3.has(str21)) {
                                    jSONObject4 = jSONObject3.getJSONObject(str21);
                                    if (jSONObject4.has("OTTData")) {
                                        jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                        if (jSONObject5 == null) {
                                            string3 = jSONObject5.toString();
                                        } else {
                                            string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                        }
                                        str17 = string3;
                                    } else {
                                        str17 = null;
                                    }
                                } else {
                                    str17 = str13;
                                }
                            } else {
                                str17 = str13;
                            }
                            bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
                            bVarA.getClass();
                            if (str17 != null) {
                                if (!str17.isEmpty()) {
                                    bVarA.a = new JSONObject(str17);
                                }
                            }
                            this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
                            b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
                            cVar = new c(this.b);
                            if (str != null) {
                                jSONObject8 = new JSONObject(str);
                                if (jSONObject8.has(str21)) {
                                    cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                                }
                            }
                            if (this.c.b.b()) {
                                OTLogger.a(3, str2, "setting vendors to object if empty");
                                oTPublishersHeadlessSDK.reInitVendorArray();
                            }
                            eVar = this.c;
                            jSONObjectE = eVar.e();
                            if (jSONObjectE.has("IABDataCategories")) {
                                jSONObject7 = new JSONObject();
                                jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
                                while (i2 < jSONArray2.length()) {
                                    JSONObject jSONObject1114 = jSONArray2.getJSONObject(i2);
                                    jSONObject7.put(jSONObject1114.getString("Id"), jSONObject1114);
                                }
                                OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
                                eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
                            }
                            if (z) {
                                context3 = this.a;
                                str18 = str12;
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
                                sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
                                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
                                }
                                PreferenceManager.getDefaultSharedPreferences(context3);
                                if (d.a(this.i.a(this.b))) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                    if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                        zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                                    }
                                    if (zA3) {
                                        if (!a(new JSONObject(str))) {
                                            new r(this.a).c();
                                        }
                                    }
                                }
                                zA3 = false;
                                if (zA3) {
                                    if (!a(new JSONObject(str))) {
                                        new r(this.a).c();
                                    }
                                }
                            } else {
                                z2 = true;
                            }
                            string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
                            if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                                j = 0;
                            } else {
                                j = Long.parseLong(string4);
                            }
                            if (j == 0) {
                                z3 = z2;
                            } else {
                                z3 = false;
                            }
                            a(str, z3);
                            JSONObject jSONObjectE10 = this.c.e();
                            new a0().a(jSONObjectE10, this.c);
                            new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE10));
                            gVar = new g();
                            zA2 = d.a(this.i.a(this.b));
                            JSONObject jSONObjectOptJSONObject10 = jSONObjectE10.optJSONObject("LegIntSettings");
                            dVar = this.b;
                            context2 = this.a;
                            jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
                            jSONArray = new JSONObject(str16).getJSONArray(str15);
                            boolean zA10 = g.a(jSONObjectOptJSONObject10, false);
                            if (jSONArray != null) {
                                gVar.a(jSONArray, jSONObject6, context2);
                                if (zA2) {
                                    gVar.a(jSONArray, new q(context2), dVar);
                                }
                            }
                            dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
                            if (z) {
                                c(this.c.l());
                                b();
                            }
                            return zA;
                        }
                    } catch (Exception e22) {
                        e = e22;
                        str20 = "";
                    }
                } else {
                    str20 = "";
                    str6 = "OT_ENABLE_MULTI_PROFILE";
                }
                str21 = "culture";
                dVar3 = dVar3;
                str23 = str23;
                str2 = str2;
                str3 = str3;
                str5 = str20;
                z = z;
                str7 = "MobileData";
                str8 = "DomainData";
                i = 6;
                try {
                    cVar2.a(true, sharedPreferencesA, jSONObject14, this.a, this.c, this.i.a((jSONObject14.has("culture") && jSONObject14.getJSONObject("culture").has("DomainData")) ? jSONObject14.getJSONObject("culture").getJSONObject("DomainData") : new JSONObject()), z);
                    if (jSONObject14.has("status")) {
                        JSONObject jSONObject22 = jSONObject14.getJSONObject("status");
                        sharedPreferencesA.edit().putString("OT_API_FETCH_STATUS_DATA", jSONObject22 == null ? jSONObject22.toString() : JSONObjectInstrumentation.toString(jSONObject22)).apply();
                    }
                    if (z && jSONObject14.has("profile")) {
                        JSONObject jSONObject23 = jSONObject14.getJSONObject("profile");
                        sharedPreferencesA.edit().putString("OT_PROFILE_DATA", jSONObject23 == null ? jSONObject23.toString() : JSONObjectInstrumentation.toString(jSONObject23)).apply();
                    }
                } catch (Exception e23) {
                    e = e23;
                    OTLogger.a(i, str2, "error while parsing ott data " + e.getMessage());
                }
            } else {
                str5 = "";
                str21 = "culture";
                str6 = r11;
                dVar3 = dVar3;
                str23 = str23;
                str2 = str2;
                str3 = str3;
                z = z;
                str7 = "MobileData";
                str8 = "DomainData";
                i = 6;
            }
        } catch (Exception e24) {
            e = e24;
            str5 = "";
            str21 = "culture";
            str6 = r11;
            dVar3 = dVar3;
            str23 = str23;
            str2 = str2;
            str3 = str3;
            z = z;
            str7 = "MobileData";
            str8 = "DomainData";
            i = 6;
        }
        jSONObject = new JSONObject();
        try {
            jSONObjectE3 = this.c.e();
            JSONObject jSONObjectB10 = this.c.b();
            b(jSONObject, jSONObjectE3, "AlertNoticeText");
            b(jSONObject, jSONObjectE3, "AlertCloseText");
            b(jSONObject, jSONObjectE3, "AlertMoreInfoText");
            b(jSONObject, jSONObjectE3, "CookieSettingButtonText");
            b(jSONObject, jSONObjectE3, "AlertAllowCookiesText");
            b(jSONObject, jSONObjectE3, "BannerTitle");
            a(jSONObject, jSONObjectE3, "ForceConsent");
            b(jSONObject, jSONObjectE3, "BannerPosition");
            b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
            a(jSONObject, jSONObjectE3, "showBannerCloseButton");
            b(jSONObject, jSONObjectE3, "AlertLayout");
            a(jSONObject, jSONObjectE3, "Flat");
            a(jSONObject, jSONObjectE3, "FloatingFlat");
            a(jSONObject, jSONObjectE3, "FloatingRoundedCorner");
            a(jSONObject, jSONObjectE3, "FloatingRoundedIcon");
            a(jSONObject, jSONObjectE3, "FloatingRounded");
            a(jSONObject, jSONObjectE3, "CenterRounded");
            b(jSONObject, jSONObjectE3, "BannerIABPartnersLink");
            b(jSONObject, jSONObjectE3, "BannerPurposeTitle");
            b(jSONObject, jSONObjectE3, "BannerPurposeDescription");
            b(jSONObject, jSONObjectE3, "BannerFeatureTitle");
            b(jSONObject, jSONObjectE3, "BannerFeatureDescription");
            b(jSONObject, jSONObjectE3, "BannerLink");
            b(jSONObject, jSONObjectE3, "BannerLinkText");
            a(jSONObject, jSONObjectE3, "BannerShowRejectAllButton");
            b(jSONObject, jSONObjectE3, "BannerRejectAllButtonText");
            a(jSONObject, jSONObjectE3, "BannerSettingsButtonDisplayLink");
            b(jSONObject, jSONObjectB10, "BannerCustomCSS");
            b(jSONObject, jSONObjectB10, "BannerMPButtonColor");
            b(jSONObject, jSONObjectB10, "BannerMPButtonTextColor");
            b(jSONObject, jSONObjectB10, "TextColor");
            b(jSONObject, jSONObjectB10, "ButtonColor");
            b(jSONObject, jSONObjectB10, "ButtonTextColor");
            b(jSONObject, jSONObjectB10, "BackgroundColor");
            b(jSONObject, jSONObjectB10, "OptanonLogo");
            b(jSONObject, jSONObjectB10, "BannerLinksTextColor");
            a(jSONObject, jSONObjectB10, "ShowBannerAcceptButton");
            a(jSONObject, jSONObjectB10, "ShowBannerCookieSettings");
            a(jSONObject, jSONObjectE3);
            b(jSONObject, jSONObjectE3, "BannerAdditionalDescription");
            b(jSONObject, jSONObjectE3, "BannerAdditionalDescPlacement");
            if (jSONObjectE3.has("ReconsentFrequencyDays")) {
                jSONObject.put("ReconsentFrequencyDays", jSONObjectE3.getInt("ReconsentFrequencyDays"));
            }
            if (jSONObjectE3.has("IABReconsentFrequencyDays")) {
                jSONObject.put("IABReconsentFrequencyDays", jSONObjectE3.getInt("IABReconsentFrequencyDays"));
            }
            b(jSONObject, jSONObjectE3, "PCPrivacyLinkActionAriaLabel");
            b(jSONObject, jSONObjectE3, "BannerCloseButtonText");
            b(jSONObject, jSONObjectE3, "BannerLogoAriaLabel");
        } catch (JSONException e25) {
            OTLogger.a(i, str2, "Error on parsing preference center data. Error msg = " + e25.getMessage());
        }
        string = JSONObjectInstrumentation.toString(jSONObject);
        this.b.a().edit().putString("OTT_BANNER_DATA", string).apply();
        aVarB = com.onetrust.otpublishers.headless.UI.b.b.a.b();
        aVarB.getClass();
        if (string != null) {
            if (!string.isEmpty()) {
                aVarB.a = new JSONObject(string);
            }
        }
        context = this.a;
        try {
            jSONObject9 = new JSONObject(str);
            if (jSONObject9.has(str21)) {
                jSONObject10 = jSONObject9.getJSONObject(str21);
                if (jSONObject10.has(str7)) {
                    jSONObject11 = jSONObject10.getJSONObject(str7);
                    StringBuilder sb4 = new StringBuilder();
                    str9 = str4;
                    sb4.append(str9);
                    str12 = str3;
                    sb4.append(str12);
                    sharedPreferences2 = context.getSharedPreferences(sb4.toString(), 0);
                    str10 = str6;
                    if (u.a(context.getSharedPreferences(str9 + str12, 0).getString(str10, Boolean.FALSE.toString()), false)) {
                        str19 = str22;
                        str11 = str5;
                        fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences2, sharedPreferences2.getString(str19, str11));
                        z4 = true;
                    } else {
                        str19 = str22;
                        str11 = str5;
                        z4 = false;
                        fVar = null;
                    }
                    new com.onetrust.otpublishers.headless.gpp.b(context);
                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                            boolean zOptBoolean4 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                            if (z4) {
                                sharedPreferences3 = fVar;
                            } else {
                                sharedPreferences3 = sharedPreferences2;
                            }
                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean4).apply();
                        }
                    }
                    if (jSONObject11.has("CustomJSON")) {
                        jSONObject13 = jSONObject11.getJSONObject("CustomJSON");
                        if (jSONObject13.has("OverrideTheme")) {
                            String string13 = jSONObject13.getString("OverrideTheme");
                            str22 = str19;
                            str23 = str23;
                            OTLogger.a(4, str23, "Mobile data, override theme = " + string13);
                            dVar3.a().edit().putString("OT_MOBILE_DATA_OVERRIDE_THEME", string13).apply();
                        } else {
                            str22 = str19;
                            str23 = str23;
                        }
                        if (z) {
                            JSONObject jSONObject1115 = jSONObject11.getJSONObject("ucPurposesData");
                            z ucpHandler7 = oTPublishersHeadlessSDK.getUcpHandler();
                            ucpHandler7.a(jSONObject1115);
                            ucpHandler7.a();
                            if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                if (jSONObject12.has("objectToLI")) {
                                    string6 = jSONObject12.getString("objectToLI");
                                    OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                        string6 = "ObjectToLI";
                                    }
                                    dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                }
                            }
                        } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                            jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                            if (jSONObject12.has("objectToLI")) {
                                string6 = jSONObject12.getString("objectToLI");
                                OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                    string6 = "ObjectToLI";
                                }
                                dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                            }
                        }
                    } else {
                        str22 = str19;
                        str23 = str23;
                        if (z) {
                            JSONObject jSONObject1116 = jSONObject11.getJSONObject("ucPurposesData");
                            z ucpHandler8 = oTPublishersHeadlessSDK.getUcpHandler();
                            ucpHandler8.a(jSONObject1116);
                            ucpHandler8.a();
                            if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                                jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                                if (jSONObject12.has("objectToLI")) {
                                    string6 = jSONObject12.getString("objectToLI");
                                    OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                        string6 = "ObjectToLI";
                                    }
                                    dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                                }
                            }
                        } else if (jSONObject11.has(OTVendorListMode.GENERAL)) {
                            jSONObject12 = jSONObject11.getJSONObject(OTVendorListMode.GENERAL);
                            if (jSONObject12.has("objectToLI")) {
                                string6 = jSONObject12.getString("objectToLI");
                                OTLogger.a(4, "RejectAllFlow", "Mobile data, reject all type = " + string6);
                                if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                    string6 = "ObjectToLI";
                                }
                                dVar3.a().edit().putString("OT_SDK_REJECT_ALL_TYPE", string6).apply();
                            }
                        }
                    }
                } else {
                    str23 = str23;
                    str9 = str4;
                    str10 = str6;
                    str11 = str5;
                    str12 = str3;
                }
            } else {
                str23 = str23;
                str9 = str4;
                str10 = str6;
                str11 = str5;
                str12 = str3;
            }
        } catch (JSONException e26) {
            e = e26;
            str9 = str4;
        }
        jSONObjectOptJSONObject = this.c.e().optJSONObject("LegIntSettings");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("PAllowLI")) {
            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
        }
        zA = a(str, oTCallback, oTResponse, z);
        jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObjectB11 = this.c.b();
            jSONObjectE2 = this.c.e();
            c(jSONObject2, jSONObjectE2);
            b(jSONObject2, jSONObjectB11);
            str13 = str11;
            str14 = str10;
            string5 = this.b.a().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
            if (string5 == null) {
                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                str9 = str9;
                str12 = str12;
                str15 = "Groups";
            } else {
                JSONObject jSONObject1117 = new JSONObject(string5);
                jSONArray3 = new JSONArray();
                str15 = "Groups";
                jSONArray4 = jSONObject1117.getJSONObject(str21).getJSONObject(str8).getJSONArray(str15);
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray4)) {
                    jSONObject2.put(str15, jSONArray3);
                    str9 = str9;
                    str12 = str12;
                } else {
                    str9 = str9;
                    str12 = str12;
                    while (i3 < jSONArray4.length()) {
                        a(jSONArray3, jSONArray4, i3);
                        jSONObject2.put(str15, jSONArray3);
                    }
                }
                u.a(jSONArray3, this.b.a());
                if (jSONObjectE2.has("LegIntSettings") && !jSONObjectE2.isNull("LegIntSettings")) {
                    jSONObject2.put("LegIntSettings", jSONObjectE2.getJSONObject("LegIntSettings"));
                }
                string2 = JSONObjectInstrumentation.toString(jSONObject2);
            }
        } catch (JSONException e27) {
            e = e27;
            str13 = str11;
            str14 = str10;
        }
        str16 = string2;
        cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
        cVarC.getClass();
        if (str16 != null) {
            if (!str16.isEmpty()) {
                cVarC.a = new JSONObject(str16);
            }
        }
        this.b.a().edit().putString("OTT_PC_DATA", str16).apply();
        if (zA) {
            new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(new JSONObject(str).getJSONObject("domain").getJSONObject(com.onetrust.otpublishers.headless.Internal.b.a(this.c.u())).getString("globalVendorListUrl"), oTCallback, oTResponse);
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            jSONObject3 = new JSONObject(str);
            if (jSONObject3.has(str21)) {
                jSONObject4 = jSONObject3.getJSONObject(str21);
                if (jSONObject4.has("OTTData")) {
                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                    if (jSONObject5 == null) {
                        string3 = jSONObject5.toString();
                    } else {
                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                    }
                    str17 = string3;
                } else {
                    str17 = null;
                }
            } else {
                str17 = str13;
            }
        } else {
            str17 = str13;
        }
        bVarA = com.onetrust.otpublishers.headless.UI.b.b.b.a();
        bVarA.getClass();
        if (str17 != null) {
            if (!str17.isEmpty()) {
                bVarA.a = new JSONObject(str17);
            }
        }
        this.b.a().edit().putString("OT_OTT_DATA", str17).apply();
        b(str16, this.c.a.a().getBoolean("OT_CONSENT_LOG_ENABLED", true));
        try {
            cVar = new c(this.b);
            if (str != null) {
                jSONObject8 = new JSONObject(str);
                if (jSONObject8.has(str21)) {
                    cVar.a(jSONObject8.getJSONObject(str21), this.a, this.c);
                }
            }
        } catch (Exception e28) {
            OTLogger.a(6, str2, "error while parsing general vendors ott data " + e28.getMessage());
        }
        if (this.c.b.b()) {
            OTLogger.a(3, str2, "setting vendors to object if empty");
            oTPublishersHeadlessSDK.reInitVendorArray();
        }
        eVar = this.c;
        jSONObjectE = eVar.e();
        if (jSONObjectE.has("IABDataCategories")) {
            jSONObject7 = new JSONObject();
            jSONArray2 = jSONObjectE.getJSONArray("IABDataCategories");
            while (i2 < jSONArray2.length()) {
                JSONObject jSONObject1118 = jSONArray2.getJSONObject(i2);
                jSONObject7.put(jSONObject1118.getString("Id"), jSONObject1118);
            }
            OTLogger.a(3, "IAB2V2Flow", "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject7));
            eVar.a.a().edit().putString("OT_DATA_DECLARATION_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject7)).apply();
        }
        if (z) {
            context3 = this.a;
            str18 = str12;
            dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18);
            sharedPreferences = context3.getSharedPreferences(str9 + str18, 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, str18, false).a().getString(str14, Boolean.FALSE.toString()), false)) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString(str22, str13));
            }
            PreferenceManager.getDefaultSharedPreferences(context3);
            if (d.a(this.i.a(this.b))) {
                z2 = true;
            } else {
                z2 = true;
                if (dVar2.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                    zA3 = com.onetrust.otpublishers.headless.Internal.b.a(dVar2.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
                }
                if (zA3) {
                    if (!a(new JSONObject(str))) {
                        new r(this.a).c();
                    }
                }
            }
            zA3 = false;
            if (zA3) {
                if (!a(new JSONObject(str))) {
                    new r(this.a).c();
                }
            }
        } else {
            z2 = true;
        }
        string4 = this.b.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
            j = 0;
        } else {
            j = Long.parseLong(string4);
        }
        if (j == 0) {
            z3 = z2;
        } else {
            z3 = false;
        }
        a(str, z3);
        JSONObject jSONObjectE11 = this.c.e();
        new a0().a(jSONObjectE11, this.c);
        new d().a(this.b.a(), this.e, this.f, this.g, this.i.a(jSONObjectE11));
        gVar = new g();
        zA2 = d.a(this.i.a(this.b));
        JSONObject jSONObjectOptJSONObject11 = jSONObjectE11.optJSONObject("LegIntSettings");
        dVar = this.b;
        context2 = this.a;
        try {
            jSONObject6 = new JSONObject(dVar.a().getString("OTT_CONSENT_STATUS", "{}"));
            jSONArray = new JSONObject(str16).getJSONArray(str15);
            boolean zA11 = g.a(jSONObjectOptJSONObject11, false);
            if (jSONArray != null && jSONArray.length() > 0) {
                gVar.a(jSONArray, jSONObject6, context2);
                if (zA2 && zA11) {
                    gVar.a(jSONArray, new q(context2), dVar);
                }
            }
            dVar.a().edit().putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject6)).apply();
        } catch (JSONException e29) {
            OTLogger.a(6, "OneTrust", "error while setting default status of parent category,err: " + e29.toString());
        }
        if (z) {
            c(this.c.l());
            b();
        }
        return zA;
    }

    public void a(boolean z) {
        OTLogger.a(3, "ContentValues", "saveSyncNotificationShowFlag: " + z);
        this.b.a().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", z ? 12 : 10).apply();
    }

    public static boolean a(JSONObject jSONObject, String str, String str2, boolean z) {
        int iA = a(str2);
        if (!jSONObject.has(str) || iA == -1 || iA == jSONObject.getInt(str)) {
            return z;
        }
        OTLogger.a(4, "OTData", "Parent status setting to " + iA + ", groupID = " + str);
        jSONObject.put(str, iA);
        return true;
    }

    public static boolean a(JSONObject jSONObject, String str, String str2, String str3, boolean z) {
        int iA = a(str2);
        if (iA == -1 || iA == jSONObject.getInt(str3)) {
            return z;
        }
        OTLogger.a(4, "OTData", "Status setting to " + iA + ", groupID = " + str3 + ", purpose id = " + str);
        jSONObject.put(str3, iA);
        return true;
    }

    public final void a(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        JSONObject jSONObject = jSONArray2.getJSONObject(i);
        if (!jSONObject.has("SubGroups")) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
            if (jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getString("Parent").isEmpty()) {
                if (jSONObject2.getJSONArray("FirstPartyCookies").length() <= 0) {
                    return;
                }
            } else if (!jSONObject2.getBoolean("IsIabPurpose") || !jSONObject2.getString("Parent").isEmpty() || !jSONObject2.getBoolean("ShowInPopup") || !d.a(jSONObject2, this.h)) {
                return;
            }
            jSONArray.put(jSONObject2);
            return;
        }
        if (jSONObject.getBoolean("ShowInPopup")) {
            jSONArray.put(jSONObject);
        }
    }
}
