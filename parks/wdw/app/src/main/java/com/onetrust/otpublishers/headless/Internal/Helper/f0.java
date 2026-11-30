package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class f0 {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e b;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g c;
    public final com.onetrust.otpublishers.headless.Internal.Models.d d;
    public JSONArray f;
    public JSONArray g;
    public boolean h;
    public final k0 i = new k0();
    public boolean e = false;

    public f0(Context context) {
        this.a = context;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        this.d = new com.onetrust.otpublishers.headless.Internal.Models.d(context);
    }

    public static void C(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        u("MainText", jSONObject, jSONObject2);
        u("MainInfoText", jSONObject, jSONObject2);
        u("AboutText", jSONObject, jSONObject2);
        u("AboutLink", jSONObject, jSONObject2);
        u("AlwaysActiveText", jSONObject, jSONObject2);
        u("VendorLevelOptOut", jSONObject, jSONObject2);
        u("PreferenceCenterPosition", jSONObject, jSONObject2);
        u("PreferenceCenterConfirmText", jSONObject, jSONObject2);
        u("VendorListText", jSONObject, jSONObject2);
        u("PCGrpDescLinkPosition", jSONObject, jSONObject2);
        u("ThirdPartyCookieListText", jSONObject, jSONObject2);
        u("PreferenceCenterManagePreferencesText", jSONObject, jSONObject2);
        e("ShowPreferenceCenterCloseButton", jSONObject, jSONObject2);
        u("CloseText", jSONObject, jSONObject2);
        u("AddLinksToCookiepedia", jSONObject, jSONObject2);
        u("CookieListEnabled", jSONObject, jSONObject2);
        u("Center", jSONObject, jSONObject2);
        u("Panel", jSONObject, jSONObject2);
        u("Popup", jSONObject, jSONObject2);
        u("List", jSONObject, jSONObject2);
        u("Tab", jSONObject, jSONObject2);
        u("PCFirstPartyCookieListText", jSONObject, jSONObject2);
        u("PCViewCookiesText", jSONObject, jSONObject2);
        u("PCenterBackText", jSONObject, jSONObject2);
        u("PCenterVendorsListText", jSONObject, jSONObject2);
        u("PCIABVendorsText", jSONObject, jSONObject2);
        u("PCenterViewPrivacyPolicyText", jSONObject, jSONObject2);
        u("PCenterClearFiltersText", jSONObject, jSONObject2);
        u("PCenterApplyFiltersText", jSONObject, jSONObject2);
        u("PCenterAllowAllConsentText", jSONObject, jSONObject2);
        u("PCenterRejectAllButtonText", jSONObject, jSONObject2);
        e("PCenterShowRejectAllButton", jSONObject, jSONObject2);
        u("ConfirmText", jSONObject, jSONObject2);
        u("PCenterCookiesListText", jSONObject, jSONObject2);
        u("PCenterCancelFiltersText", jSONObject, jSONObject2);
        e("PCenterEnableAccordion", jSONObject, jSONObject2);
        e("IsIabEnabled", jSONObject, jSONObject2);
        u("PCGrpDescType", jSONObject, jSONObject2);
        u("PCVendorFullLegalText", jSONObject, jSONObject2);
        u("IabType", jSONObject, jSONObject2);
        u("PCenterVendorListDescText", jSONObject, jSONObject2);
        u("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObject2);
        u("PCLogoScreenReader", jSONObject, jSONObject2);
        u("PCDSIDCopyAriaLabel", jSONObject, jSONObject2);
        u("CloseText", jSONObject, jSONObject2);
        u("PCenterVendorListSearch", jSONObject, jSONObject2);
        u("PCenterCookieListSearch", jSONObject, jSONObject2);
        u("PCenterVendorListFilterAria", jSONObject, jSONObject2);
        u("PCenterCookieListFilterAria", jSONObject, jSONObject2);
        u("PCVendorListFilterUnselectedAriaLabel", jSONObject, jSONObject2);
        u("PCVendorListFilterSelectedAriaLabel", jSONObject, jSONObject2);
        u("PCIllusText", jSONObject, jSONObject2);
        u("BannerCloseButtonText", jSONObject, jSONObject2);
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
        jSONObject.put("SDKLanguageCode", f.x(jSONObject2));
        jSONObject.put("PCVendorsCountText", jSONObject2.optString("PCVendorsCountText", ""));
        jSONObject.put("PCVendorsCountFeatureText", jSONObject2.optString("PCVendorsCountFeatureText", ""));
        jSONObject.put("PCVendorsCountSpcFeatureText", jSONObject2.optString("PCVendorsCountSpcFeatureText", ""));
        jSONObject.put("PCVendorsCountSpcPurposeText", jSONObject2.optString("PCVendorsCountSpcPurposeText", ""));
    }

    public static JSONArray a(List list, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.g.c(jSONArray, jSONArray2, i, new JSONObject());
                } catch (JSONException e) {
                    OTLogger.a("OTSDKListFilter", 6, "Error on parsing Categories list. Error msg = " + e.getMessage());
                }
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                if (jSONArray2.getJSONObject(i2).has("CustomGroupId")) {
                    arrayList.add(jSONArray2.getJSONObject(i2).getString("CustomGroupId"));
                }
            }
        } catch (JSONException e2) {
            d0.a(e2, new StringBuilder("error while computing all categories e:"), 6, "OTData");
        }
        if (list.isEmpty()) {
            list = arrayList;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i3 = 0; i3 < list.size(); i3++) {
            try {
                i(jSONArray, jSONArray3, ((String) list.get(i3)).trim());
            } catch (JSONException e3) {
                b0.a(e3, new StringBuilder("Error on parsing SDK list. Error msg = "), 6, "OTData");
            }
        }
        OTLogger.a("ContentValues", 3, "getSDKList Final: " + jSONArray3);
        return jSONArray3;
    }

    public static void d(String str, JSONObject jSONObject) throws JSONException {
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

    public static void e(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getBoolean(str));
            } catch (JSONException e) {
                StringBuilder sb = new StringBuilder("Error in appending pc boolean data. key = ");
                sb.append(str);
                sb.append("Error message : ");
                b0.a(e, sb, 6, "OTData");
            }
        }
    }

    public static void g(JSONArray jSONArray, JSONArray jSONArray2) throws JSONException {
        for (int i = 0; i < jSONArray2.length(); i++) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
            Intrinsics.checkNotNullParameter("Name", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("name", "cmpKeyName");
            jSONObject.put("Name", jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a ? "name" : "Name"));
            JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
            Intrinsics.checkNotNullParameter("SdkId", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("sdkId", "cmpKeyName");
            jSONObject.put("SdkId", jSONObject3.getString(com.onetrust.otpublishers.headless.cmp.h.a ? "sdkId" : "SdkId"));
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i);
            Intrinsics.checkNotNullParameter("Description", "nonCMPKeyName");
            String str = OTUXParamsKeys.OT_UX_DESCRIPTION;
            Intrinsics.checkNotNullParameter(OTUXParamsKeys.OT_UX_DESCRIPTION, "cmpKeyName");
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                str = "Description";
            }
            jSONObject.put("Description", jSONObject4.getString(str));
            jSONArray.put(jSONObject);
        }
    }

    public static void i(JSONArray jSONArray, JSONArray jSONArray2, String str) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONArray jSONArray3 = jSONArray.getJSONObject(i).getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a.b("FirstPartyCookies", "firstPartyCookies"));
            String strOptString = jSONArray.getJSONObject(i).optString(com.onetrust.otpublishers.headless.cmp.h.a.b("CustomGroupId", "groupId"), "");
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (strOptString.equals(str)) {
                g(jSONArray2, jSONArray3);
                boolean zOptBoolean = jSONObject.optBoolean("ShowSubgroup");
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    zOptBoolean = jSONObject.has("children") && jSONObject.getJSONArray("children").length() > 0;
                }
                if (!jSONObject.has(com.onetrust.otpublishers.headless.cmp.h.a.b("SubGroups", "children")) || zOptBoolean) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                    if (i2 >= jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "children" : "SubGroups").length()) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                    JSONObject jSONObject2 = jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "children" : "SubGroups").getJSONObject(i2);
                    Intrinsics.checkNotNullParameter("FirstPartyCookies", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("firstPartyCookies", "cmpKeyName");
                    g(jSONArray2, jSONObject2.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "firstPartyCookies" : "FirstPartyCookies"));
                    i2++;
                }
            } else {
                if (jSONObject.has(com.onetrust.otpublishers.headless.cmp.h.a.b("SubGroups", "children")) && !com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a.b("SubGroups", "children")))) {
                    int i3 = 0;
                    while (true) {
                        Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                        Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                        if (i3 < jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "children" : "SubGroups").length()) {
                            Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                            Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                            JSONObject jSONObject3 = jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "children" : "SubGroups").getJSONObject(i3);
                            Intrinsics.checkNotNullParameter("CustomGroupId", "nonCMPKeyName");
                            Intrinsics.checkNotNullParameter("groupId", "cmpKeyName");
                            if (str.equalsIgnoreCase(jSONObject3.optString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupId" : "CustomGroupId", ""))) {
                                Intrinsics.checkNotNullParameter("FirstPartyCookies", "nonCMPKeyName");
                                Intrinsics.checkNotNullParameter("firstPartyCookies", "cmpKeyName");
                                g(jSONArray2, jSONObject3.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "firstPartyCookies" : "FirstPartyCookies"));
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public static void j(JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, int i, JSONObject jSONObject2, JSONArray jSONArray3) throws JSONException {
        String strOptString;
        if (com.onetrust.otpublishers.headless.Internal.d.v(jSONArray2.getJSONObject(i).optString("PurposeId"))) {
            strOptString = "OT_PURPOSE_ID_" + i;
        } else {
            jSONObject2.put("Id", jSONArray2.getJSONObject(i).optString("PurposeId"));
            int consentStatusForGroupId = oTPublishersHeadlessSDK.getConsentStatusForGroupId(jSONArray2.getJSONObject(i).optString("CustomGroupId"), jSONArray2.getJSONObject(i).getString("Status"));
            String str = ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY;
            jSONObject2.put("TransactionType", consentStatusForGroupId == 0 ? "NOTGIVEN" : ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY);
            jSONArray.put(jSONObject2);
            strOptString = jSONArray2.getJSONObject(i).optString("PurposeId");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("Id", jSONArray2.getJSONObject(i).optString("PurposeId"));
            if (jSONArray2.getJSONObject(i).getString("Status").equals("inactive")) {
                str = "NOTGIVEN";
            }
            jSONObject3.put("TransactionType", str);
            jSONArray3.put(jSONObject3);
        }
        jSONObject.put(strOptString, jSONArray2.getJSONObject(i).optString("CustomGroupId", ""));
    }

    public static void m(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2.has("IsIabEnabled") && jSONObject2.has("IabType")) {
            jSONObject.put("IsIabEnabled", jSONObject2.getBoolean("IsIabEnabled"));
            jSONObject.put("IabType", jSONObject2.getString("IabType"));
            if (!jSONObject2.getBoolean("IsIabEnabled") || "".equals(jSONObject2.getString("IabType"))) {
                return;
            }
            u("BannerDPDTitle", jSONObject, jSONObject2);
            if (!jSONObject2.has("BannerDPDDescription") || jSONObject2.isNull("BannerDPDDescription")) {
                return;
            }
            jSONObject.put("BannerDPDDescription", jSONObject2.get("BannerDPDDescription").toString());
        }
    }

    public static boolean p(SharedPreferences sharedPreferences, JSONObject jSONObject, boolean z, JSONObject jSONObject2, String str) {
        if (str == null) {
            return z;
        }
        String strOptString = jSONObject2.optString(str.toLowerCase(Locale.ROOT));
        OTLogger.a("OTData", 3, "hasGrpConfigChanged: group type - " + strOptString + "group -" + str);
        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString) || "BRANCH".equalsIgnoreCase(strOptString) || strOptString.equalsIgnoreCase("IAB2_STACK") || strOptString.equalsIgnoreCase("IAB2V2_STACK") || jSONObject.has(str) || z) {
            return z;
        }
        sharedPreferences.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", true).apply();
        return true;
    }

    public static boolean r(JSONObject jSONObject) throws JSONException {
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

    public static void u(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getString(str));
            } catch (JSONException e) {
                StringBuilder sb = new StringBuilder("Error in appending pc data key. key = ");
                sb.append(str);
                sb.append("Error message : ");
                b0.a(e, sb, 6, "OTData");
            }
        }
    }

    public static void y(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        u("PcTextColor", jSONObject, jSONObject2);
        u("PcButtonColor", jSONObject, jSONObject2);
        u("PcButtonColor", jSONObject, jSONObject2);
        u("PcButtonTextColor", jSONObject, jSONObject2);
        u("PcBackgroundColor", jSONObject, jSONObject2);
        u("PcMenuColor", jSONObject, jSONObject2);
        u("PcMenuHighLightColor", jSONObject, jSONObject2);
        u("PcLinksTextColor", jSONObject, jSONObject2);
        u("OptanonLogo", jSONObject, jSONObject2);
        e("ShowCookieList", jSONObject, jSONObject2);
        e("PCShowCookieHost", jSONObject, jSONObject2);
        e("PCShowCookieDuration", jSONObject, jSONObject2);
        e("PCShowCookieType", jSONObject, jSONObject2);
        e("PCShowCookieCategory", jSONObject, jSONObject2);
        u("BConsentText", jSONObject, jSONObject2);
        u("BLegitInterestText", jSONObject, jSONObject2);
        if (jSONObject2.has("PCShowCookieDescription") && !jSONObject2.isNull("PCShowCookieDescription")) {
            jSONObject.put("PCShowCookieDescription", jSONObject2.get("PCShowCookieDescription").toString());
        }
        u("AllowHostOptOut", jSONObject, jSONObject2);
        u("IabLegalTextUrl", jSONObject, jSONObject2);
        jSONObject.put("BConsentPurposesText", jSONObject2.optString("BConsentPurposesText", ""));
        jSONObject.put("BLegitimateInterestPurposesText", jSONObject2.optString("BLegitimateInterestPurposesText", ""));
        jSONObject.put("BSpecialFeaturesText", jSONObject2.optString("BSpecialFeaturesText", ""));
        jSONObject.put("BSpecialPurposesText", jSONObject2.optString("BSpecialPurposesText", ""));
        jSONObject.put("BFeaturesText", jSONObject2.optString("BFeaturesText", ""));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102 A[Catch: Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:46:0x00f6, B:49:0x0102, B:51:0x0113, B:54:0x0121, B:56:0x0132, B:57:0x0137, B:58:0x016c, B:60:0x0172), top: B:65:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0113 A[Catch: Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:46:0x00f6, B:49:0x0102, B:51:0x0113, B:54:0x0121, B:56:0x0132, B:57:0x0137, B:58:0x016c, B:60:0x0172), top: B:65:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0132 A[Catch: Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:46:0x00f6, B:49:0x0102, B:51:0x0113, B:54:0x0121, B:56:0x0132, B:57:0x0137, B:58:0x016c, B:60:0x0172), top: B:65:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0172 A[Catch: Exception -> 0x011f, TRY_LEAVE, TryCatch #0 {Exception -> 0x011f, blocks: (B:46:0x00f6, B:49:0x0102, B:51:0x0113, B:54:0x0121, B:56:0x0132, B:57:0x0137, B:58:0x016c, B:60:0x0172), top: B:65:0x00f6 }] */
    public final void A(String str, boolean z) {
        JSONObject jSONObject;
        SharedPreferences sharedPreferencesB;
        JSONArray jSONArrayNames;
        String string;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String string2;
        boolean zP;
        int i;
        f0 f0Var = this;
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject8 = new JSONObject();
        try {
            JSONArray jSONArray3 = new JSONObject(str).getJSONArray("Groups");
            String string3 = f0Var.b.b().getString("OTT_CONSENT_LOG_DATA", "");
            String string4 = f0Var.b.b().getString("OT_CL_DEFAULT_PAYLOAD", "");
            try {
                String string5 = f0Var.b.b().getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                    jSONObject5 = new JSONObject(string3);
                }
                JSONObject jSONObject9 = jSONObject5;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                    jSONObject6 = new JSONObject(string4);
                }
                JSONObject jSONObject10 = jSONObject6;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                    jSONObject7 = new JSONObject(string5);
                }
                if (jSONObject9.has("consentPayload")) {
                    jSONArray = jSONObject9.getJSONObject("consentPayload").getJSONArray("purposes");
                }
                JSONArray jSONArray4 = jSONArray;
                JSONArray jSONArray5 = jSONObject10.has("consentPayload") ? jSONObject10.getJSONObject("consentPayload").getJSONArray("purposes") : jSONArray2;
                int i2 = 0;
                while (i2 < jSONArray3.length()) {
                    jSONObject = jSONObject4;
                    JSONObject jSONObject11 = jSONObject7;
                    try {
                        f0Var = this;
                        try {
                            f0Var.n(jSONObject, jSONObject11, jSONArray4, jSONArray5, jSONArray3.getJSONObject(i2), z, jSONObject8);
                            i2++;
                            jSONObject7 = jSONObject11;
                            jSONObject4 = jSONObject;
                        } catch (JSONException e) {
                            e = e;
                            b0.a(e, new StringBuilder("Error in saveValidUIGroups , message = "), 6, "OTData");
                            if (!f0Var.c.D()) {
                                sharedPreferencesB = f0Var.b.b();
                                try {
                                    jSONArrayNames = jSONObject.names();
                                    if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                                        string = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                                        jSONObject2 = new JSONObject();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                            jSONObject2 = new JSONObject(string.toLowerCase(Locale.ROOT));
                                        }
                                        jSONObject3 = new JSONObject();
                                        string2 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                            jSONObject3 = new JSONObject(string2);
                                        }
                                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                                        zP = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                                        for (i = 0; i < jSONArrayNames.length(); i++) {
                                            zP = p(sharedPreferencesB, jSONObject3, zP, jSONObject2, jSONArrayNames.getString(i));
                                        }
                                    }
                                } catch (Exception e2) {
                                    OTLogger.a("OTData", 6, "setGroupConfigChangedFlag template:" + e2);
                                }
                            }
                            SharedPreferences.Editor editorEdit = f0Var.b.b().edit();
                            editorEdit.putString("OT_UI_VALID_GROUP_IDS", JSONObjectInstrumentation.toString(jSONObject));
                            editorEdit.putString("OTT_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject8));
                            editorEdit.apply();
                            OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        f0Var = this;
                        b0.a(e, new StringBuilder("Error in saveValidUIGroups , message = "), 6, "OTData");
                        if (!f0Var.c.D()) {
                            sharedPreferencesB = f0Var.b.b();
                            jSONArrayNames = jSONObject.names();
                            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                                string = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                                jSONObject2 = new JSONObject();
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                    jSONObject2 = new JSONObject(string.toLowerCase(Locale.ROOT));
                                }
                                jSONObject3 = new JSONObject();
                                string2 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                    jSONObject3 = new JSONObject(string2);
                                }
                                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                                zP = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                                while (i < jSONArrayNames.length()) {
                                    zP = p(sharedPreferencesB, jSONObject3, zP, jSONObject2, jSONArrayNames.getString(i));
                                }
                            }
                        }
                        SharedPreferences.Editor editorEdit2 = f0Var.b.b().edit();
                        editorEdit2.putString("OT_UI_VALID_GROUP_IDS", JSONObjectInstrumentation.toString(jSONObject));
                        editorEdit2.putString("OTT_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject8));
                        editorEdit2.apply();
                        OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
                    }
                }
                f0Var = this;
                jSONObject = jSONObject4;
                JSONObject jSONObject12 = jSONObject7;
                if (z) {
                    f0Var.o(jSONObject9, jSONObject10, jSONObject12, jSONArray4);
                }
            } catch (JSONException e4) {
                e = e4;
                f0Var = this;
                jSONObject = jSONObject4;
                b0.a(e, new StringBuilder("Error in saveValidUIGroups , message = "), 6, "OTData");
                if (!f0Var.c.D()) {
                    sharedPreferencesB = f0Var.b.b();
                    jSONArrayNames = jSONObject.names();
                    if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                        string = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                        jSONObject2 = new JSONObject();
                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            jSONObject2 = new JSONObject(string.toLowerCase(Locale.ROOT));
                        }
                        jSONObject3 = new JSONObject();
                        string2 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            jSONObject3 = new JSONObject(string2);
                        }
                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                        zP = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                        while (i < jSONArrayNames.length()) {
                            zP = p(sharedPreferencesB, jSONObject3, zP, jSONObject2, jSONArrayNames.getString(i));
                        }
                    }
                }
                SharedPreferences.Editor editorEdit3 = f0Var.b.b().edit();
                editorEdit3.putString("OT_UI_VALID_GROUP_IDS", JSONObjectInstrumentation.toString(jSONObject));
                editorEdit3.putString("OTT_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject8));
                editorEdit3.apply();
                OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
            }
        } catch (JSONException e5) {
            e = e5;
        }
        if (!f0Var.c.D()) {
            sharedPreferencesB = f0Var.b.b();
            jSONArrayNames = jSONObject.names();
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                string = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                jSONObject2 = new JSONObject();
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject2 = new JSONObject(string.toLowerCase(Locale.ROOT));
                }
                jSONObject3 = new JSONObject();
                string2 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    jSONObject3 = new JSONObject(string2);
                }
                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                zP = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                while (i < jSONArrayNames.length()) {
                    zP = p(sharedPreferencesB, jSONObject3, zP, jSONObject2, jSONArrayNames.getString(i));
                }
            }
        }
        SharedPreferences.Editor editorEdit4 = f0Var.b.b().edit();
        editorEdit4.putString("OT_UI_VALID_GROUP_IDS", JSONObjectInstrumentation.toString(jSONObject));
        editorEdit4.putString("OTT_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject8));
        editorEdit4.apply();
        OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public final void B(JSONObject jSONObject) {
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
            b0.a(e, new StringBuilder("Error in  parse GoogleAddGeneralData , message = "), 4, "AppDataParser");
        }
        if (jSONObject3 != null) {
            try {
                if (jSONObject3.has("enableConsent") && jSONObject3.getBoolean("enableConsent") && com.onetrust.otpublishers.headless.Internal.d.A(this.a)) {
                    new c().d(this.a, jSONObject3);
                }
            } catch (JSONException e2) {
                b0.a(e2, new StringBuilder("Error on checking google add consent logging state. Error = "), 6, "GoogleAdInfo");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0272  */
    public final void D(JSONObject jSONObject) throws JSONException {
        String str;
        f0 f0Var = this;
        String str2 = "UCPurposesDataHandler";
        String strOptString = "";
        String string = f0Var.b.b().getString("OT_UC_PURPOSES_UI_SERVER_DATA", "");
        JSONObject jSONObject2 = new JSONObject(f0Var.b.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        JSONObject jSONObject3 = new JSONObject(f0Var.b.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
        String string2 = f0Var.b.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        JSONObject jSONObject4 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
            jSONObject4 = new JSONObject(string2);
        }
        JSONObject jSONObject5 = new JSONObject(string);
        if (jSONObject5.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject6 = jSONObject5.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject6.has("show")) {
                strOptString = jSONObject6.optString("show");
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.b(strOptString)) {
            OTLogger.a("OTData", 3, "UCP is not enabled from Admin UI for this app id!");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("profile")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("profile");
            if (jSONObject7.has("sync")) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject("sync");
                if (jSONObject8.has("ucpreferences")) {
                    jSONArray = jSONObject8.getJSONArray("ucpreferences");
                }
            }
        }
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject9 = jSONArray.getJSONObject(i);
            String string3 = jSONObject9.getString("id");
            String string4 = jSONObject9.getString("status");
            JSONArray jSONArray2 = jSONObject9.getJSONArray("topics");
            JSONObject jSONObject10 = jSONObject9.getJSONObject("customPreferences");
            if (jSONObject2.has(string3)) {
                p pVar = new p(f0Var.a);
                boolean zEquals = string4.equals("ACTIVE");
                try {
                    JSONObject jSONObjectOptJSONObject = pVar.d.optJSONObject(string3);
                    if (pVar.d.has(string3)) {
                        jSONObjectOptJSONObject.put("userConsentStatus", zEquals ? "ACTIVE" : "OPT_OUT");
                    } else {
                        OTLogger.a(str2, 5, "Invalid ID passed to update UCP Consent values");
                    }
                    OTLogger.a(str2, 3, "Updated purpose object : " + pVar.d.optJSONObject(string3));
                    o.b(pVar.a, pVar.d, pVar.f, pVar.e);
                    pVar.s(pVar.d);
                } catch (JSONException e) {
                    b0.a(e, new StringBuilder("Error in updating consent for purposes :"), 6, str2);
                }
                JSONArray jSONArrayT = pVar.t(string3);
                for (int i2 = 0; i2 < jSONArrayT.length(); i2++) {
                    JSONObject jSONObject11 = jSONArrayT.getJSONObject(i2);
                    pVar.u(jSONObject11.optString("purposeTopicId"), jSONObject11.optString("id"), false);
                }
                if (jSONArray2.length() > 0) {
                    int i3 = 0;
                    while (i3 < jSONArray2.length()) {
                        String strOptString2 = jSONArray2.optString(i3);
                        String str3 = strOptString2 + string3;
                        JSONArray jSONArrayT2 = pVar.t(string3);
                        int i4 = i3;
                        String str4 = str2;
                        for (int i5 = 0; i5 < jSONArrayT2.length(); i5++) {
                            if (jSONArrayT2.getJSONObject(i5).getString("purposeTopicId").equals(str3) && jSONObject3.has(str3)) {
                                pVar.u(str3, strOptString2, true);
                            }
                        }
                        i3 = i4 + 1;
                        str2 = str4;
                    }
                }
                str = str2;
                if (jSONObject10.length() > 0) {
                    Iterator<String> itKeys = jSONObject10.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayN = pVar.n(next);
                        for (int i6 = 0; i6 < jSONArrayN.length(); i6++) {
                            JSONObject jSONObject12 = jSONArrayN.getJSONObject(i6);
                            pVar.q(jSONObject12.optString("customPreferenceId"), jSONObject12.optString("purposeOptionsId"), false);
                        }
                        JSONArray jSONArrayC = pVar.c(string3);
                        int i7 = 0;
                        while (i7 < jSONArrayC.length()) {
                            if (jSONArrayC.getJSONObject(i7).getString("id").equals(next) && string3.equals(jSONArrayC.getJSONObject(i7).getString("purposeId"))) {
                                JSONArray jSONArray3 = new JSONArray(jSONObject10.getString(next));
                                if (jSONArray3.length() > 0) {
                                    int i8 = 0;
                                    while (i8 < jSONArray3.length()) {
                                        String strOptString3 = jSONArray3.optString(i8);
                                        JSONArray jSONArray4 = jSONArrayC;
                                        JSONArray jSONArrayN2 = pVar.n(next);
                                        JSONArray jSONArray5 = jSONArray;
                                        int i9 = i8;
                                        int i10 = 0;
                                        while (i10 < jSONArrayN2.length()) {
                                            String str5 = strOptString3 + string3 + next;
                                            String str6 = strOptString3;
                                            if (jSONArrayN2.getJSONObject(i10).getString("purposeOptionsId").equals(str5) && jSONObject4.has(str5)) {
                                                pVar.q(next, str5, true);
                                            }
                                            i10++;
                                            strOptString3 = str6;
                                        }
                                        i8 = i9 + 1;
                                        jSONArrayC = jSONArray4;
                                        jSONArray = jSONArray5;
                                    }
                                }
                            }
                            i7++;
                            itKeys = itKeys;
                            jSONArrayC = jSONArrayC;
                            jSONArray = jSONArray;
                        }
                    }
                }
            } else {
                str = str2;
            }
            i++;
            f0Var = this;
            str2 = str;
            jSONArray = jSONArray;
        }
    }

    public final void b() {
        String string = this.b.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("purposes")) {
                d("purposes", jSONObject);
            }
            if (jSONObject.has("purposeLegitimateInterests")) {
                d("purposeLegitimateInterests", jSONObject);
            }
            if (jSONObject.has("special_feature_opt_ins")) {
                d("special_feature_opt_ins", jSONObject);
            }
            this.b.b().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", JSONObjectInstrumentation.toString(jSONObject)).apply();
            OTLogger.a("OTData", 3, "iab related values cleared on auto re-consent");
        } catch (JSONException e) {
            d0.a(e, new StringBuilder("Error when setting IAB default values on auto reconsent,"), 6, "OTData");
        }
    }

    public final void c(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("culture")) {
                    j0.h(jSONObject.getJSONObject("culture"), this.a, this.c);
                }
            } catch (Exception e) {
                c0.a(e, new StringBuilder("error while parsing general vendors ott data "), 6, "OTData");
            }
        }
    }

    public final void f(String str, boolean z) {
        if (z) {
            try {
                if (r(new JSONObject(str))) {
                    String strX = new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).x();
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strX)) {
                        return;
                    }
                    new f0(this.a).l(new JSONObject(strX).getJSONArray("Groups"), false, new JSONObject());
                }
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on cleanUpIabIfPurposeIfConsentExpired, error: "), 6, "OTData");
            }
        }
    }

    public final void h(JSONArray jSONArray, JSONArray jSONArray2, int i) throws JSONException {
        JSONObject jSONObject = jSONArray2.getJSONObject(i);
        if (jSONObject.has("SubGroups")) {
            if (jSONObject.getBoolean("ShowInPopup")) {
                jSONArray.put(jSONObject);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
        if (jSONObject2.getString(LSEventsConstantsKt.TYPE).equals("COOKIE") && jSONObject2.getString("Parent").isEmpty()) {
            if (jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) {
                jSONArray.put(jSONObject2);
            }
        } else if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getString("Parent").isEmpty() && jSONObject2.getBoolean("ShowInPopup") && k0.i(jSONObject2, this.h)) {
            jSONArray.put(jSONObject2);
        }
    }

    public final void k(JSONArray jSONArray, JSONObject jSONObject, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        boolean zEquals = jSONObject2.getString("Status").equals("inactive");
        int i2 = !zEquals ? 1 : 0;
        String strOptString = jSONObject2.optString("Parent");
        if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getBoolean("ShowInPopup") && k0.i(jSONObject2, this.h)) {
            jSONObject.put(jSONObject2.optString("CustomGroupId"), i2);
            boolean zL = this.c.l(strOptString);
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString) || !zEquals || zL || strOptString.startsWith("IABV2") || strOptString.startsWith("IAB2V2") || strOptString.startsWith("ISFV2") || strOptString.startsWith("ISF2V2")) {
                return;
            }
            jSONObject.put(strOptString, i2);
        }
    }

    public final void l(JSONArray jSONArray, boolean z, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(this.b.b().getString("OTT_CONSENT_STATUS", "{}"));
            if (!z) {
                b();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() > 0) {
                w(jSONArray, z, jSONObject);
            }
        } catch (Exception e) {
            c0.a(e, new StringBuilder("error while clearing IAB values on re-consent, err : "), 6, "OTData");
        }
        Context context = this.a;
        OTLogger.a("GoogleVendorHelper", 3, "Resetting user consent on Google vendor list.");
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        String string = eVar.b().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null);
        JSONObject jSONObject3 = new JSONObject();
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return;
        }
        try {
            jSONObject3 = new JSONObject(string);
        } catch (JSONException e2) {
            b0.a(e2, new StringBuilder("Error on parsing google vendors on clearUserConsent, error = "), 6, "GoogleVendorHelper");
        }
        e.c(context, eVar, new JSONObject(), jSONObject3);
    }

    public final void n(JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject3, boolean z, JSONObject jSONObject4) throws JSONException {
        if (jSONObject3.has("CustomGroupId")) {
            String string = jSONObject3.getString("CustomGroupId");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                return;
            }
            jSONObject.put(string.toLowerCase(Locale.ENGLISH), -1);
            if (jSONObject3.getString("Status").contains("always")) {
                jSONObject4.put(string, jSONObject3.getString("Status"));
            }
            if (jSONObject3.has("SubGroups")) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray("SubGroups");
                for (int i = 0; i < jSONArray3.length(); i++) {
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i);
                    if (jSONObject5.has("CustomGroupId")) {
                        String string2 = jSONObject5.getString("CustomGroupId");
                        jSONObject.put(string2.toLowerCase(Locale.ENGLISH), -1);
                        if (jSONObject5.getString("Status").contains("always")) {
                            jSONObject4.put(string2, jSONObject5.getString("Status"));
                        }
                    }
                }
            }
            if (z && jSONObject3.optString("Parent").isEmpty() && jSONObject3.getJSONArray("FirstPartyCookies").length() == 0 && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject3.optString("PurposeId"))) {
                JSONObject jSONObject6 = new JSONObject();
                String strOptString = jSONObject3.optString("PurposeId");
                String str = jSONObject3.optString("Status").contains("always") ? "NO_CHOICE" : new OTPublishersHeadlessSDK(this.a).getConsentStatusForGroupId(jSONObject3.optString("CustomGroupId"), jSONObject3.optString("Status")) == 0 ? "NOTGIVEN" : ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    return;
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject7 = jSONArray.getJSONObject(i2);
                    if (jSONObject7.has("Id") && strOptString.equalsIgnoreCase(jSONObject7.getString("Id"))) {
                        return;
                    }
                }
                if (k0.i(jSONObject3, this.h)) {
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

    public final void o(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONArray jSONArray) throws JSONException {
        jSONObject.getJSONObject("consentPayload").put("purposes", jSONArray);
        jSONObject2.getJSONObject("consentPayload").put("purposes", jSONArray);
        SharedPreferences.Editor editorEdit = this.b.b().edit();
        editorEdit.putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject));
        editorEdit.putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject2));
        editorEdit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3));
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0286 A[Catch: Exception -> 0x01ea, TRY_LEAVE, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b6 A[Catch: Exception -> 0x02c9, TryCatch #17 {Exception -> 0x02c9, blocks: (B:107:0x02ab, B:109:0x02b6, B:111:0x02c4, B:115:0x02d0, B:114:0x02cc, B:117:0x02d9, B:119:0x02e1, B:121:0x02ef, B:123:0x02f8, B:122:0x02f4), top: B:436:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02c4 A[Catch: Exception -> 0x02c9, TryCatch #17 {Exception -> 0x02c9, blocks: (B:107:0x02ab, B:109:0x02b6, B:111:0x02c4, B:115:0x02d0, B:114:0x02cc, B:117:0x02d9, B:119:0x02e1, B:121:0x02ef, B:123:0x02f8, B:122:0x02f4), top: B:436:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02cc A[Catch: Exception -> 0x02c9, TryCatch #17 {Exception -> 0x02c9, blocks: (B:107:0x02ab, B:109:0x02b6, B:111:0x02c4, B:115:0x02d0, B:114:0x02cc, B:117:0x02d9, B:119:0x02e1, B:121:0x02ef, B:123:0x02f8, B:122:0x02f4), top: B:436:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02d9 A[Catch: Exception -> 0x02c9, TryCatch #17 {Exception -> 0x02c9, blocks: (B:107:0x02ab, B:109:0x02b6, B:111:0x02c4, B:115:0x02d0, B:114:0x02cc, B:117:0x02d9, B:119:0x02e1, B:121:0x02ef, B:123:0x02f8, B:122:0x02f4), top: B:436:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ef A[Catch: Exception -> 0x02c9, TryCatch #17 {Exception -> 0x02c9, blocks: (B:107:0x02ab, B:109:0x02b6, B:111:0x02c4, B:115:0x02d0, B:114:0x02cc, B:117:0x02d9, B:119:0x02e1, B:121:0x02ef, B:123:0x02f8, B:122:0x02f4), top: B:436:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f4 A[Catch: Exception -> 0x02c9, TryCatch #17 {Exception -> 0x02c9, blocks: (B:107:0x02ab, B:109:0x02b6, B:111:0x02c4, B:115:0x02d0, B:114:0x02cc, B:117:0x02d9, B:119:0x02e1, B:121:0x02ef, B:123:0x02f8, B:122:0x02f4), top: B:436:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0317  */
    /* JADX WARN: Code duplicated, block: B:132:0x041d A[Catch: JSONException -> 0x0425, TryCatch #14 {JSONException -> 0x0425, blocks: (B:130:0x033e, B:132:0x041d, B:135:0x0427, B:141:0x044b, B:140:0x0438, B:137:0x042f), top: B:430:0x033e, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x048d A[Catch: JSONException -> 0x0495, TRY_LEAVE, TryCatch #24 {JSONException -> 0x0495, blocks: (B:146:0x0487, B:148:0x048d), top: B:450:0x0487 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x04ad A[Catch: JSONException -> 0x0678, TryCatch #10 {JSONException -> 0x0678, blocks: (B:153:0x04a2, B:155:0x04ad, B:157:0x04b7), top: B:422:0x04a2 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x04b7 A[Catch: JSONException -> 0x0678, TRY_LEAVE, TryCatch #10 {JSONException -> 0x0678, blocks: (B:153:0x04a2, B:155:0x04ad, B:157:0x04b7), top: B:422:0x04a2 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x04cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x04cf A[Catch: JSONException -> 0x04d5, TRY_LEAVE, TryCatch #23 {JSONException -> 0x04d5, blocks: (B:159:0x04c0, B:162:0x04cf), top: B:448:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0505  */
    /* JADX WARN: Code duplicated, block: B:192:0x0550  */
    /* JADX WARN: Code duplicated, block: B:197:0x0583  */
    /* JADX WARN: Code duplicated, block: B:205:0x05a2 A[Catch: JSONException -> 0x0534, TryCatch #7 {JSONException -> 0x0534, blocks: (B:179:0x0526, B:210:0x05cc, B:212:0x05dd, B:214:0x05e9, B:220:0x05fa, B:221:0x0607, B:223:0x060f, B:225:0x061d, B:198:0x0594, B:202:0x059b, B:206:0x05a8, B:208:0x05bc, B:205:0x05a2), top: B:416:0x04cb }] */
    /* JADX WARN: Code duplicated, block: B:208:0x05bc A[Catch: JSONException -> 0x0534, TryCatch #7 {JSONException -> 0x0534, blocks: (B:179:0x0526, B:210:0x05cc, B:212:0x05dd, B:214:0x05e9, B:220:0x05fa, B:221:0x0607, B:223:0x060f, B:225:0x061d, B:198:0x0594, B:202:0x059b, B:206:0x05a8, B:208:0x05bc, B:205:0x05a2), top: B:416:0x04cb }] */
    /* JADX WARN: Code duplicated, block: B:209:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:212:0x05dd A[Catch: JSONException -> 0x0534, TryCatch #7 {JSONException -> 0x0534, blocks: (B:179:0x0526, B:210:0x05cc, B:212:0x05dd, B:214:0x05e9, B:220:0x05fa, B:221:0x0607, B:223:0x060f, B:225:0x061d, B:198:0x0594, B:202:0x059b, B:206:0x05a8, B:208:0x05bc, B:205:0x05a2), top: B:416:0x04cb }] */
    /* JADX WARN: Code duplicated, block: B:214:0x05e9 A[Catch: JSONException -> 0x0534, TryCatch #7 {JSONException -> 0x0534, blocks: (B:179:0x0526, B:210:0x05cc, B:212:0x05dd, B:214:0x05e9, B:220:0x05fa, B:221:0x0607, B:223:0x060f, B:225:0x061d, B:198:0x0594, B:202:0x059b, B:206:0x05a8, B:208:0x05bc, B:205:0x05a2), top: B:416:0x04cb }] */
    /* JADX WARN: Code duplicated, block: B:216:0x05f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x05f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:223:0x060f A[Catch: JSONException -> 0x0534, TryCatch #7 {JSONException -> 0x0534, blocks: (B:179:0x0526, B:210:0x05cc, B:212:0x05dd, B:214:0x05e9, B:220:0x05fa, B:221:0x0607, B:223:0x060f, B:225:0x061d, B:198:0x0594, B:202:0x059b, B:206:0x05a8, B:208:0x05bc, B:205:0x05a2), top: B:416:0x04cb }] */
    /* JADX WARN: Code duplicated, block: B:225:0x061d A[Catch: JSONException -> 0x0534, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0534, blocks: (B:179:0x0526, B:210:0x05cc, B:212:0x05dd, B:214:0x05e9, B:220:0x05fa, B:221:0x0607, B:223:0x060f, B:225:0x061d, B:198:0x0594, B:202:0x059b, B:206:0x05a8, B:208:0x05bc, B:205:0x05a2), top: B:416:0x04cb }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0641  */
    /* JADX WARN: Code duplicated, block: B:241:0x067d  */
    /* JADX WARN: Code duplicated, block: B:245:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:252:0x06c4 A[Catch: JSONException -> 0x06f5, TRY_LEAVE, TryCatch #8 {JSONException -> 0x06f5, blocks: (B:250:0x06be, B:252:0x06c4), top: B:418:0x06be }] */
    /* JADX WARN: Code duplicated, block: B:259:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:262:0x0701 A[Catch: JSONException -> 0x06f2, TRY_LEAVE, TryCatch #6 {JSONException -> 0x06f2, blocks: (B:254:0x06ca, B:260:0x06fb, B:262:0x0701), top: B:414:0x06ca }] */
    /* JADX WARN: Code duplicated, block: B:267:0x070f  */
    /* JADX WARN: Code duplicated, block: B:275:0x073c A[Catch: JSONException -> 0x074a, TRY_LEAVE, TryCatch #26 {JSONException -> 0x074a, blocks: (B:273:0x0736, B:275:0x073c), top: B:454:0x0736 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:283:0x076f  */
    /* JADX WARN: Code duplicated, block: B:288:0x07a4 A[Catch: MalformedURLException | JSONException -> 0x0772, TRY_LEAVE, TryCatch #11 {MalformedURLException | JSONException -> 0x0772, blocks: (B:281:0x0765, B:286:0x0776, B:288:0x07a4), top: B:424:0x0765 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:293:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:297:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:302:0x07e0 A[Catch: JSONException -> 0x07f9, TryCatch #3 {JSONException -> 0x07f9, blocks: (B:300:0x07d5, B:302:0x07e0, B:304:0x07ec, B:306:0x07f4, B:309:0x07fb), top: B:409:0x07d5 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x07ec A[Catch: JSONException -> 0x07f9, TryCatch #3 {JSONException -> 0x07f9, blocks: (B:300:0x07d5, B:302:0x07e0, B:304:0x07ec, B:306:0x07f4, B:309:0x07fb), top: B:409:0x07d5 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x07f4 A[Catch: JSONException -> 0x07f9, TryCatch #3 {JSONException -> 0x07f9, blocks: (B:300:0x07d5, B:302:0x07e0, B:304:0x07ec, B:306:0x07f4, B:309:0x07fb), top: B:409:0x07d5 }] */
    /* JADX WARN: Code duplicated, block: B:309:0x07fb A[Catch: JSONException -> 0x07f9, TRY_LEAVE, TryCatch #3 {JSONException -> 0x07f9, blocks: (B:300:0x07d5, B:302:0x07e0, B:304:0x07ec, B:306:0x07f4, B:309:0x07fb), top: B:409:0x07d5 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0801  */
    /* JADX WARN: Code duplicated, block: B:313:0x080e  */
    /* JADX WARN: Code duplicated, block: B:318:0x081f A[Catch: JSONException -> 0x0827, TRY_LEAVE, TryCatch #15 {JSONException -> 0x0827, blocks: (B:316:0x0819, B:318:0x081f), top: B:432:0x0819 }] */
    /* JADX WARN: Code duplicated, block: B:324:0x0850  */
    /* JADX WARN: Code duplicated, block: B:327:0x085f  */
    /* JADX WARN: Code duplicated, block: B:329:0x087a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x087c  */
    /* JADX WARN: Code duplicated, block: B:331:0x0882  */
    /* JADX WARN: Code duplicated, block: B:334:0x0893  */
    /* JADX WARN: Code duplicated, block: B:335:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:337:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:338:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:341:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:344:0x090d  */
    /* JADX WARN: Code duplicated, block: B:347:0x0914  */
    /* JADX WARN: Code duplicated, block: B:348:0x0916  */
    /* JADX WARN: Code duplicated, block: B:351:0x0926  */
    /* JADX WARN: Code duplicated, block: B:354:0x0938  */
    /* JADX WARN: Code duplicated, block: B:356:0x0940  */
    /* JADX WARN: Code duplicated, block: B:359:0x0962 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:360:0x0964  */
    /* JADX WARN: Code duplicated, block: B:361:0x096a  */
    /* JADX WARN: Code duplicated, block: B:364:0x097b  */
    /* JADX WARN: Code duplicated, block: B:365:0x0996  */
    /* JADX WARN: Code duplicated, block: B:367:0x099a  */
    /* JADX WARN: Code duplicated, block: B:368:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:371:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:374:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:375:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:378:0x09db  */
    /* JADX WARN: Code duplicated, block: B:379:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:383:0x09ec A[Catch: JSONException -> 0x0a03, TryCatch #1 {JSONException -> 0x0a03, blocks: (B:381:0x09e1, B:383:0x09ec, B:385:0x09f8), top: B:405:0x09e1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x010b  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:397:0x0a65  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a67  */
    /* JADX WARN: Code duplicated, block: B:401:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:409:0x07d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x042f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:0x0765 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x04ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x0819 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x0598 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x0487 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x0647 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x0736 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x017b A[Catch: Exception -> 0x0300, TRY_LEAVE, TryCatch #21 {Exception -> 0x0300, blocks: (B:51:0x016e, B:53:0x017b), top: B:444:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ba A[Catch: Exception -> 0x0249, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x0249, blocks: (B:55:0x0186, B:63:0x01ba), top: B:438:0x0186 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d3 A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e1 A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01fa A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:76:0x020a A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:77:0x020f A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:81:0x021c A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0228 A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:84:0x022d A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:87:0x023c A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0241 A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:92:0x024d  */
    /* JADX WARN: Code duplicated, block: B:95:0x025d A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0270 A[Catch: Exception -> 0x01ea, TryCatch #2 {Exception -> 0x01ea, blocks: (B:65:0x01bf, B:67:0x01d3, B:69:0x01e1, B:74:0x01ff, B:76:0x020a, B:78:0x0213, B:77:0x020f, B:73:0x01fa, B:79:0x0216, B:81:0x021c, B:83:0x0228, B:85:0x0231, B:87:0x023c, B:89:0x0245, B:88:0x0241, B:84:0x022d, B:93:0x0251, B:95:0x025d, B:97:0x0267, B:99:0x0275, B:101:0x0286, B:98:0x0270), top: B:407:0x01bf }] */
    /* JADX WARN: Instruction removed from duplicated block: B:225:0x061d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:334:0x0893, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:364:0x097b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v196 */
    /* JADX WARN: Type inference failed for: r0v59, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r0v68, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v30 */
    /* JADX WARN: Type inference failed for: r21v31 */
    /* JADX WARN: Type inference failed for: r21v32 */
    /* JADX WARN: Type inference failed for: r21v33 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r4v40, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v22, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r8v24, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v65 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    public final boolean q(String str, OTCallback oTCallback, OTResponse oTResponse, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z) {
        String str2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        String str3;
        int i;
        String str4;
        String str5;
        JSONObject jSONObject;
        String string;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVarG;
        Context context;
        String str6;
        ?? r9;
        JSONObject jSONObjectR;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2;
        String str7;
        boolean zS;
        boolean z2;
        String str8;
        String strT;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH;
        String str9;
        ?? r21;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Network.h hVar;
        String proxyDomainURLString;
        ?? r22;
        OTResponse oTResponse2;
        OTCallback e0Var;
        ?? r23;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        ?? r5;
        JSONObject jSONObject5;
        String string3;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVarE;
        JSONObject jSONObject6;
        String str10;
        String str11;
        String str12;
        ?? r10;
        String str13;
        String str14;
        String str15;
        boolean z3;
        Context context2;
        ?? sharedPreferences;
        boolean z4;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String string4;
        long j;
        boolean z6;
        String strOptString;
        String string5;
        ?? r11;
        JSONObject jSONObject7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        Context context3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        ?? sharedPreferences2;
        boolean z7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        ?? r12;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        ?? r13;
        boolean zV;
        ?? r0;
        String string6;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        JSONObject jSONObject10;
        JSONObject jSONObject11;
        SharedPreferences sharedPreferences3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        boolean z9;
        JSONObject jSONObjectOptJSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        JSONObject jSONObject12;
        JSONObject jSONObjectOptJSONObject3;
        String str16;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        String str17;
        String str18;
        JSONObject jSONObjectR2;
        SharedPreferences sharedPreferencesB;
        j0 j0Var;
        JSONObject jSONObject13;
        String str19;
        JSONObject jSONObject14;
        j0 j0Var2;
        String string7;
        JSONObject jSONObject15;
        String string8;
        String string9;
        JSONObject jSONObject16;
        String string10;
        String string11;
        JSONObject jSONObject17;
        String strOptString2;
        boolean z10;
        JSONObject jSONObject18;
        String string12;
        JSONObject jSONObject19;
        String string13;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z11;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        Date dateP;
        Date dateP2;
        String str20 = "DomainData";
        String str21 = "MobileData";
        String str22 = "OTData";
        str22 = "OTCMP";
        str22 = "OT_ENABLE_MULTI_PROFILE";
        String str23 = "com.onetrust.otpublishers.headless.preference";
        String str24 = "";
        String str25 = "ReconsentFrequencyDays";
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                if (z) {
                                    Context context4 = this.a;
                                    SharedPreferences sharedPreferences4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                    boolean z12 = com.onetrust.otpublishers.headless.cmp.h.a;
                                    if (z12) {
                                        if (a0.a(Boolean.FALSE, (z12 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string14 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                            str2 = "activeprofileId = ";
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences4, string14);
                                            z11 = true;
                                        }
                                        hVar3 = null;
                                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z11) {
                                            sharedPreferences4 = aVar2;
                                        } else if (z11) {
                                            sharedPreferences4 = hVar3;
                                        }
                                        if (sharedPreferences4.contains("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS") && sharedPreferences4.contains("OT_IAB_TCStr_Created")) {
                                            String string15 = sharedPreferences4.getString("OT_IAB_TCStr_Created", "");
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(string15) && (dateP2 = com.onetrust.otpublishers.headless.Internal.d.p(string15)) != null) {
                                                sharedPreferences4.edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", dateP2.getTime()).apply();
                                                OTLogger.a("TCStringDate", 2, "Updating tc string created date in milliseconds,Date = " + string15 + " , milliseconds = " + dateP2.getTime());
                                            }
                                        }
                                        if (sharedPreferences4.contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS") && sharedPreferences4.contains("OT_IAB_TCStr_LastUpdated")) {
                                            String string16 = sharedPreferences4.getString("OT_IAB_TCStr_LastUpdated", "");
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(string16) && (dateP = com.onetrust.otpublishers.headless.Internal.d.p(string16)) != null) {
                                                sharedPreferences4.edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateP.getTime()).apply();
                                                OTLogger.a("TCStringDate", 2, "Updating tc string updated date in milliseconds,Date = " + string16 + " , milliseconds = " + dateP.getTime());
                                            }
                                        }
                                        eVar = this.b;
                                        sharedPreferencesB = eVar.b();
                                        j0Var = new j0(this.b);
                                        if (str != null) {
                                            jSONObject13 = new JSONObject(str);
                                            if (jSONObject13.has("culture")) {
                                                try {
                                                    j0.f("parsing and saving OTT data", "");
                                                    jSONObject14 = jSONObject13.getJSONObject("culture");
                                                    SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
                                                    j0Var2 = j0Var;
                                                    if (jSONObject14 == null) {
                                                        try {
                                                            string7 = jSONObject14.toString();
                                                        } catch (Exception e) {
                                                            e = e;
                                                            str3 = "OT_ACTIVE_PROFILE_ID";
                                                            i = 6;
                                                            str4 = "culture";
                                                            str5 = str24;
                                                            c0.a(e, new StringBuilder("error while parsing ott data "), i, str22);
                                                            jSONObject = new JSONObject();
                                                            jSONObjectR2 = this.c.r();
                                                            JSONObject jSONObjectM = this.c.m();
                                                            u("AlertNoticeText", jSONObject, jSONObjectR2);
                                                            u("AlertCloseText", jSONObject, jSONObjectR2);
                                                            u("AlertMoreInfoText", jSONObject, jSONObjectR2);
                                                            u("CookieSettingButtonText", jSONObject, jSONObjectR2);
                                                            u("AlertAllowCookiesText", jSONObject, jSONObjectR2);
                                                            u("BannerTitle", jSONObject, jSONObjectR2);
                                                            e("ForceConsent", jSONObject, jSONObjectR2);
                                                            u("BannerPosition", jSONObject, jSONObjectR2);
                                                            u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                                            e("showBannerCloseButton", jSONObject, jSONObjectR2);
                                                            u("AlertLayout", jSONObject, jSONObjectR2);
                                                            e("Flat", jSONObject, jSONObjectR2);
                                                            e("FloatingFlat", jSONObject, jSONObjectR2);
                                                            e("FloatingRoundedCorner", jSONObject, jSONObjectR2);
                                                            e("FloatingRoundedIcon", jSONObject, jSONObjectR2);
                                                            e("FloatingRounded", jSONObject, jSONObjectR2);
                                                            e("CenterRounded", jSONObject, jSONObjectR2);
                                                            u("BannerIABPartnersLink", jSONObject, jSONObjectR2);
                                                            u("BannerPurposeTitle", jSONObject, jSONObjectR2);
                                                            u("BannerPurposeDescription", jSONObject, jSONObjectR2);
                                                            u("BannerFeatureTitle", jSONObject, jSONObjectR2);
                                                            u("BannerFeatureDescription", jSONObject, jSONObjectR2);
                                                            u("BannerLink", jSONObject, jSONObjectR2);
                                                            u("BannerLinkText", jSONObject, jSONObjectR2);
                                                            e("BannerShowRejectAllButton", jSONObject, jSONObjectR2);
                                                            u("BannerRejectAllButtonText", jSONObject, jSONObjectR2);
                                                            e("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectR2);
                                                            u("BannerCustomCSS", jSONObject, jSONObjectM);
                                                            u("BannerMPButtonColor", jSONObject, jSONObjectM);
                                                            u("BannerMPButtonTextColor", jSONObject, jSONObjectM);
                                                            u("TextColor", jSONObject, jSONObjectM);
                                                            u("ButtonColor", jSONObject, jSONObjectM);
                                                            u("ButtonTextColor", jSONObject, jSONObjectM);
                                                            u("BackgroundColor", jSONObject, jSONObjectM);
                                                            u("OptanonLogo", jSONObject, jSONObjectM);
                                                            u("BannerLinksTextColor", jSONObject, jSONObjectM);
                                                            e("ShowBannerAcceptButton", jSONObject, jSONObjectM);
                                                            e("ShowBannerCookieSettings", jSONObject, jSONObjectM);
                                                            m(jSONObject, jSONObjectR2);
                                                            u("BannerAdditionalDescription", jSONObject, jSONObjectR2);
                                                            u("BannerAdditionalDescPlacement", jSONObject, jSONObjectR2);
                                                            if (jSONObjectR2.has(str25)) {
                                                                jSONObject.put(str25, jSONObjectR2.getInt(str25));
                                                            }
                                                            if (jSONObjectR2.has("IABReconsentFrequencyDays")) {
                                                                try {
                                                                    jSONObject.put("IABReconsentFrequencyDays", jSONObjectR2.getInt("IABReconsentFrequencyDays"));
                                                                } catch (JSONException e2) {
                                                                    OTLogger.a(str22, i, "Error in appending pc int data key. key = IABReconsentFrequencyDaysError message : " + e2.getMessage());
                                                                }
                                                            }
                                                            u("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectR2);
                                                            u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                                            u("BannerLogoAriaLabel", jSONObject, jSONObjectR2);
                                                            string = JSONObjectInstrumentation.toString(jSONObject);
                                                            this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                                            aVarG = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
                                                            aVarG.getClass();
                                                            str25 = "OneTrust";
                                                            if (string != null) {
                                                                try {
                                                                    if (!string.isEmpty()) {
                                                                        aVarG.a = new JSONObject(string);
                                                                    }
                                                                } catch (JSONException e3) {
                                                                    b0.a(e3, new StringBuilder("Banner Data not found on TV, err = "), i, "OneTrust");
                                                                }
                                                            }
                                                            context = this.a;
                                                            jSONObject9 = new JSONObject(str);
                                                            if (jSONObject9.has(str4)) {
                                                                jSONObject10 = jSONObject9.getJSONObject(str4);
                                                                if (jSONObject10.has(str21)) {
                                                                    jSONObject11 = jSONObject10.getJSONObject(str21);
                                                                    j.b(context, jSONObject11);
                                                                    str23 = str23;
                                                                    try {
                                                                        str3 = null;
                                                                        sharedPreferences3 = context.getSharedPreferences(str23.concat("OTT_DEFAULT_USER"), 0);
                                                                        str5 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                        try {
                                                                            if (str5 != 0) {
                                                                                if (str5 != 0) {
                                                                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    try {
                                                                                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                                    } catch (JSONException e4) {
                                                                                        e = e4;
                                                                                        str25 = "OneTrust";
                                                                                        str23 = str23;
                                                                                        str5 = str5;
                                                                                        str21 = str22;
                                                                                        str2 = str2;
                                                                                        str3 = str3;
                                                                                        str22 = str22;
                                                                                        str22 = str22;
                                                                                        str6 = "AppDataParser";
                                                                                        b0.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str6);
                                                                                        r9 = str5;
                                                                                        jSONObjectR = this.c.r();
                                                                                        jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                                                        if (jSONObjectOptJSONObject != null) {
                                                                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                        }
                                                                                        jSONObject8 = new JSONObject(str);
                                                                                        str7 = "domain";
                                                                                        if (jSONObject8.has(str7)) {
                                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                                            try {
                                                                                                String strOptString3 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                                                                k0 k0Var = this.i;
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11 = this.b;
                                                                                                k0Var.getClass();
                                                                                                k0.e(eVar11, strOptString3);
                                                                                                this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                                                            } catch (JSONException e5) {
                                                                                                e = e5;
                                                                                                zS = false;
                                                                                                z2 = zS;
                                                                                                str8 = str22;
                                                                                                b0.a(e, new StringBuilder("error in formatting ott data with err = "), 6, str8);
                                                                                                strT = t();
                                                                                                cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                                                                cVarH.getClass();
                                                                                                if (strT != null) {
                                                                                                    try {
                                                                                                        if (!strT.isEmpty()) {
                                                                                                            cVarH.a = new JSONObject(strT);
                                                                                                        }
                                                                                                    } catch (JSONException e6) {
                                                                                                        str9 = str25;
                                                                                                        b0.a(e6, new StringBuilder("PC Data not found, err = "), 6, str9);
                                                                                                    }
                                                                                                }
                                                                                                str9 = str25;
                                                                                                v.a(this.b, "OTT_PC_DATA", strT);
                                                                                                if (z2) {
                                                                                                    try {
                                                                                                        string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                                        hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                                        if (proxyDomainURLString.isEmpty()) {
                                                                                                            r22 = r9;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            e0Var = oTCallback;
                                                                                                        } else {
                                                                                                            r22 = r9;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            try {
                                                                                                                e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                                                                string2 = proxyDomainURLString;
                                                                                                                r22 = r22;
                                                                                                            } catch (MalformedURLException | JSONException e7) {
                                                                                                                e = e7;
                                                                                                                r21 = r22;
                                                                                                                c0.a(e, new StringBuilder("Error on getting globalVendorListUrl : "), 6, str8);
                                                                                                                r23 = r21;
                                                                                                            }
                                                                                                        }
                                                                                                        hVar.g(string2, e0Var, oTResponse2);
                                                                                                        r23 = r22;
                                                                                                    } catch (MalformedURLException | JSONException e8) {
                                                                                                        e = e8;
                                                                                                        r21 = r9;
                                                                                                    }
                                                                                                } else {
                                                                                                    r23 = r9;
                                                                                                }
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                                                                    r5 = r23;
                                                                                                } else {
                                                                                                    try {
                                                                                                        jSONObject3 = new JSONObject(str);
                                                                                                        if (jSONObject3.has(str4)) {
                                                                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                            if (jSONObject4.has("OTTData")) {
                                                                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                                if (jSONObject5 == null) {
                                                                                                                    string3 = jSONObject5.toString();
                                                                                                                } else {
                                                                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                                }
                                                                                                                r5 = string3;
                                                                                                            } else {
                                                                                                                r5 = 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            r5 = r23;
                                                                                                        }
                                                                                                    } catch (JSONException e9) {
                                                                                                        b0.a(e9, new StringBuilder("error while parsing OTT data, err : "), 6, str6);
                                                                                                    }
                                                                                                }
                                                                                                bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                                                                bVarE.getClass();
                                                                                                if (r5 != 0) {
                                                                                                    try {
                                                                                                        if (!r5.isEmpty()) {
                                                                                                            bVarE.a = new JSONObject((String) r5);
                                                                                                        }
                                                                                                    } catch (JSONException e10) {
                                                                                                        b0.a(e10, new StringBuilder("OTT Data not found on TV, err = "), 6, str9);
                                                                                                    }
                                                                                                }
                                                                                                v.a(this.b, "OT_OTT_DATA", r5);
                                                                                                A(strT, this.c.q());
                                                                                                c(str);
                                                                                                if (this.c.c.h()) {
                                                                                                    OTLogger.c(str8, "setting vendors to object if empty");
                                                                                                    oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                                }
                                                                                                j0.d(this.c, jSONObjectR);
                                                                                                if (z) {
                                                                                                    context3 = this.a;
                                                                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                                    str12 = str23;
                                                                                                    sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                                                                    z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                                    if (z7) {
                                                                                                        if (z7) {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                                                            ?? r14 = r23;
                                                                                                            str14 = str3;
                                                                                                            String string17 = sharedPreferences2.getString(str14, r14);
                                                                                                            eVar5 = eVar4;
                                                                                                            str11 = strT;
                                                                                                            str13 = str2;
                                                                                                            jSONObject6 = jSONObjectR;
                                                                                                            str10 = str8;
                                                                                                            str15 = str22;
                                                                                                            OTLogger.a(str15, 3, str13 + string17);
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string17);
                                                                                                            r13 = r14;
                                                                                                        } else {
                                                                                                            jSONObject6 = jSONObjectR;
                                                                                                            str10 = str8;
                                                                                                            eVar5 = eVar4;
                                                                                                            str11 = strT;
                                                                                                            r12 = r23;
                                                                                                            str13 = str2;
                                                                                                            str14 = str3;
                                                                                                            str15 = str22;
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            r13 = r12;
                                                                                                            if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                                r13 = r12;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        jSONObject6 = jSONObjectR;
                                                                                                        str10 = str8;
                                                                                                        eVar5 = eVar4;
                                                                                                        str11 = strT;
                                                                                                        r12 = r23;
                                                                                                        str13 = str2;
                                                                                                        str14 = str3;
                                                                                                        str15 = str22;
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        r13 = r12;
                                                                                                        if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                            r13 = r12;
                                                                                                        }
                                                                                                    }
                                                                                                    PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                                    k0 k0Var2 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar12 = this.b;
                                                                                                    k0Var2.getClass();
                                                                                                    String string18 = eVar12.b().getString("OT_TEMPLATE_TYPE", r13);
                                                                                                    zV = com.onetrust.otpublishers.headless.Internal.d.v(string18);
                                                                                                    r0 = string18;
                                                                                                    if (zV) {
                                                                                                        r0 = r13;
                                                                                                    }
                                                                                                    if (k0.h(r0)) {
                                                                                                        z3 = true;
                                                                                                        if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                                                            string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                            if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                                                                z8 = Boolean.parseBoolean(string6);
                                                                                                            }
                                                                                                        }
                                                                                                        v(str, z8);
                                                                                                        r10 = r13;
                                                                                                    } else {
                                                                                                        z3 = true;
                                                                                                    }
                                                                                                    z8 = false;
                                                                                                    v(str, z8);
                                                                                                    r10 = r13;
                                                                                                } else {
                                                                                                    jSONObject6 = jSONObjectR;
                                                                                                    str10 = str8;
                                                                                                    str11 = strT;
                                                                                                    str12 = str23;
                                                                                                    r10 = r23;
                                                                                                    str13 = str2;
                                                                                                    str14 = str3;
                                                                                                    str15 = str22;
                                                                                                    z3 = true;
                                                                                                }
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar13 = this.b;
                                                                                                context2 = this.a;
                                                                                                sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                                z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                                if (z4) {
                                                                                                    if (z4) {
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                                                        String string19 = sharedPreferences.getString(str14, r10);
                                                                                                        OTLogger.a(str15, 3, str13 + string19);
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string19);
                                                                                                        z5 = false;
                                                                                                    } else {
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                            z5 = false;
                                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                        z5 = false;
                                                                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        z5 = false;
                                                                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                                    }
                                                                                                }
                                                                                                string4 = eVar13.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                                                                    j = 0;
                                                                                                } else {
                                                                                                    j = Long.parseLong(string4);
                                                                                                }
                                                                                                if (j == 0) {
                                                                                                    z6 = z3;
                                                                                                } else {
                                                                                                    z6 = z5;
                                                                                                }
                                                                                                f(str, z6);
                                                                                                jSONObject7 = new JSONObject(str);
                                                                                                if (jSONObject7.has(str4)) {
                                                                                                    new l(this.a).f(jSONObject7);
                                                                                                }
                                                                                                JSONObject jSONObject20 = jSONObject6;
                                                                                                r.d(this.c, jSONObject20);
                                                                                                SharedPreferences sharedPreferencesB2 = this.b.b();
                                                                                                boolean z13 = this.e;
                                                                                                JSONArray jSONArray = this.f;
                                                                                                JSONArray jSONArray2 = this.g;
                                                                                                this.i.getClass();
                                                                                                strOptString = jSONObject20.optString("IabType");
                                                                                                if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                                    z3 = z5;
                                                                                                }
                                                                                                k0.c(sharedPreferencesB2, z13, jSONArray, jSONArray2, z3);
                                                                                                k0 k0Var3 = this.i;
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar14 = this.b;
                                                                                                k0Var3.getClass();
                                                                                                string5 = eVar14.b().getString("OT_TEMPLATE_TYPE", r10);
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                                                                    r11 = r10;
                                                                                                } else {
                                                                                                    r11 = string5;
                                                                                                }
                                                                                                o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                                                                if (z) {
                                                                                                    B(this.c.y());
                                                                                                    z();
                                                                                                }
                                                                                                return z2;
                                                                                            }
                                                                                        } else {
                                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                                        }
                                                                                        if (jSONObject8.has(str4)) {
                                                                                            zS = s(jSONObject8, z);
                                                                                            try {
                                                                                                x(jSONObject8);
                                                                                                z2 = zS;
                                                                                                str8 = str22;
                                                                                            } catch (JSONException e11) {
                                                                                                e = e11;
                                                                                                z2 = zS;
                                                                                                str8 = str22;
                                                                                                b0.a(e, new StringBuilder("error in formatting ott data with err = "), 6, str8);
                                                                                            }
                                                                                        } else {
                                                                                            str8 = str22;
                                                                                            z2 = false;
                                                                                        }
                                                                                        strT = t();
                                                                                        cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                                                        cVarH.getClass();
                                                                                        if (strT != null) {
                                                                                            if (!strT.isEmpty()) {
                                                                                                cVarH.a = new JSONObject(strT);
                                                                                            }
                                                                                        }
                                                                                        str9 = str25;
                                                                                        v.a(this.b, "OTT_PC_DATA", strT);
                                                                                        if (z2) {
                                                                                            string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                            hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                            if (proxyDomainURLString.isEmpty()) {
                                                                                                r22 = r9;
                                                                                                oTResponse2 = oTResponse;
                                                                                                e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                                                string2 = proxyDomainURLString;
                                                                                                r22 = r22;
                                                                                            } else {
                                                                                                r22 = r9;
                                                                                                oTResponse2 = oTResponse;
                                                                                                e0Var = oTCallback;
                                                                                            }
                                                                                            hVar.g(string2, e0Var, oTResponse2);
                                                                                            r23 = r22;
                                                                                        } else {
                                                                                            r23 = r9;
                                                                                        }
                                                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                                                            jSONObject3 = new JSONObject(str);
                                                                                            if (jSONObject3.has(str4)) {
                                                                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                if (jSONObject4.has("OTTData")) {
                                                                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                    if (jSONObject5 == null) {
                                                                                                        string3 = jSONObject5.toString();
                                                                                                    } else {
                                                                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                    }
                                                                                                    r5 = string3;
                                                                                                } else {
                                                                                                    r5 = 0;
                                                                                                }
                                                                                            } else {
                                                                                                r5 = r23;
                                                                                            }
                                                                                        } else {
                                                                                            r5 = r23;
                                                                                        }
                                                                                        bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                                                        bVarE.getClass();
                                                                                        if (r5 != 0) {
                                                                                            if (!r5.isEmpty()) {
                                                                                                bVarE.a = new JSONObject((String) r5);
                                                                                            }
                                                                                        }
                                                                                        v.a(this.b, "OT_OTT_DATA", r5);
                                                                                        A(strT, this.c.q());
                                                                                        c(str);
                                                                                        if (this.c.c.h()) {
                                                                                            OTLogger.c(str8, "setting vendors to object if empty");
                                                                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                        }
                                                                                        j0.d(this.c, jSONObjectR);
                                                                                        if (z) {
                                                                                            context3 = this.a;
                                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                            str12 = str23;
                                                                                            sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                                                            z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                            if (z7) {
                                                                                                jSONObject6 = jSONObjectR;
                                                                                                str10 = str8;
                                                                                                eVar5 = eVar4;
                                                                                                str11 = strT;
                                                                                                r12 = r23;
                                                                                                str13 = str2;
                                                                                                str14 = str3;
                                                                                                str15 = str22;
                                                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                r13 = r12;
                                                                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                    r13 = r12;
                                                                                                }
                                                                                            } else {
                                                                                                if (z7) {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                                                    ?? r15 = r23;
                                                                                                    str14 = str3;
                                                                                                    String string110 = sharedPreferences2.getString(str14, r15);
                                                                                                    eVar5 = eVar4;
                                                                                                    str11 = strT;
                                                                                                    str13 = str2;
                                                                                                    jSONObject6 = jSONObjectR;
                                                                                                    str10 = str8;
                                                                                                    str15 = str22;
                                                                                                    OTLogger.a(str15, 3, str13 + string110);
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string110);
                                                                                                    r13 = r15;
                                                                                                } else {
                                                                                                    jSONObject6 = jSONObjectR;
                                                                                                    str10 = str8;
                                                                                                    eVar5 = eVar4;
                                                                                                    str11 = strT;
                                                                                                    r12 = r23;
                                                                                                    str13 = str2;
                                                                                                    str14 = str3;
                                                                                                    str15 = str22;
                                                                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    r13 = r12;
                                                                                                    if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                        r13 = r12;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                            k0 k0Var4 = this.i;
                                                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar15 = this.b;
                                                                                            k0Var4.getClass();
                                                                                            String string111 = eVar15.b().getString("OT_TEMPLATE_TYPE", r13);
                                                                                            zV = com.onetrust.otpublishers.headless.Internal.d.v(string111);
                                                                                            r0 = string111;
                                                                                            if (zV) {
                                                                                                r0 = r13;
                                                                                            }
                                                                                            if (k0.h(r0)) {
                                                                                                z3 = true;
                                                                                            } else {
                                                                                                z3 = true;
                                                                                                if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                                                    string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                                                        z8 = Boolean.parseBoolean(string6);
                                                                                                    }
                                                                                                }
                                                                                                v(str, z8);
                                                                                                r10 = r13;
                                                                                            }
                                                                                            z8 = false;
                                                                                            v(str, z8);
                                                                                            r10 = r13;
                                                                                        } else {
                                                                                            jSONObject6 = jSONObjectR;
                                                                                            str10 = str8;
                                                                                            str11 = strT;
                                                                                            str12 = str23;
                                                                                            r10 = r23;
                                                                                            str13 = str2;
                                                                                            str14 = str3;
                                                                                            str15 = str22;
                                                                                            z3 = true;
                                                                                        }
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar16 = this.b;
                                                                                        context2 = this.a;
                                                                                        sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                        if (z4) {
                                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                z5 = false;
                                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                z5 = false;
                                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                            }
                                                                                        } else {
                                                                                            if (z4) {
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                                                String string112 = sharedPreferences.getString(str14, r10);
                                                                                                OTLogger.a(str15, 3, str13 + string112);
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string112);
                                                                                                z5 = false;
                                                                                            } else {
                                                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                    z5 = false;
                                                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    z5 = false;
                                                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        string4 = eVar16.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                                                            j = 0;
                                                                                        } else {
                                                                                            j = Long.parseLong(string4);
                                                                                        }
                                                                                        if (j == 0) {
                                                                                            z6 = z3;
                                                                                        } else {
                                                                                            z6 = z5;
                                                                                        }
                                                                                        f(str, z6);
                                                                                        jSONObject7 = new JSONObject(str);
                                                                                        if (jSONObject7.has(str4)) {
                                                                                            new l(this.a).f(jSONObject7);
                                                                                        }
                                                                                        JSONObject jSONObject21 = jSONObject6;
                                                                                        r.d(this.c, jSONObject21);
                                                                                        SharedPreferences sharedPreferencesB3 = this.b.b();
                                                                                        boolean z14 = this.e;
                                                                                        JSONArray jSONArray3 = this.f;
                                                                                        JSONArray jSONArray4 = this.g;
                                                                                        this.i.getClass();
                                                                                        strOptString = jSONObject21.optString("IabType");
                                                                                        if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                            z3 = z5;
                                                                                        }
                                                                                        k0.c(sharedPreferencesB3, z14, jSONArray3, jSONArray4, z3);
                                                                                        k0 k0Var5 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar17 = this.b;
                                                                                        k0Var5.getClass();
                                                                                        string5 = eVar17.b().getString("OT_TEMPLATE_TYPE", r10);
                                                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                                                            r11 = r10;
                                                                                        } else {
                                                                                            r11 = string5;
                                                                                        }
                                                                                        o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                                                        if (z) {
                                                                                            B(this.c.y());
                                                                                            z();
                                                                                        }
                                                                                        return z2;
                                                                                    }
                                                                                }
                                                                                str21 = str22;
                                                                                try {
                                                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString(str21, Boolean.FALSE.toString()))) {
                                                                                        str17 = str5;
                                                                                        str3 = str3;
                                                                                        try {
                                                                                            String string20 = sharedPreferences3.getString(str3, str17);
                                                                                            str23 = str23;
                                                                                            try {
                                                                                                str25 = "OneTrust";
                                                                                                str18 = str2;
                                                                                                try {
                                                                                                    str2 = str18;
                                                                                                    str22 = str22;
                                                                                                    str22 = str22;
                                                                                                    OTLogger.a(str22, 3, str18 + string20);
                                                                                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string20);
                                                                                                    hVar2 = null;
                                                                                                    str16 = str17;
                                                                                                } catch (JSONException e12) {
                                                                                                    e = e12;
                                                                                                    str2 = str18;
                                                                                                    str5 = str17;
                                                                                                    str6 = "AppDataParser";
                                                                                                    b0.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str6);
                                                                                                    r9 = str5;
                                                                                                    jSONObjectR = this.c.r();
                                                                                                    jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                                                                    if (jSONObjectOptJSONObject != null) {
                                                                                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                                    }
                                                                                                    jSONObject8 = new JSONObject(str);
                                                                                                    str7 = "domain";
                                                                                                    if (jSONObject8.has(str7)) {
                                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                                        String strOptString4 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                                                                        k0 k0Var6 = this.i;
                                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar18 = this.b;
                                                                                                        k0Var6.getClass();
                                                                                                        k0.e(eVar18, strOptString4);
                                                                                                        this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                                                                    } else {
                                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                                    }
                                                                                                    if (jSONObject8.has(str4)) {
                                                                                                        zS = s(jSONObject8, z);
                                                                                                        x(jSONObject8);
                                                                                                        z2 = zS;
                                                                                                        str8 = str22;
                                                                                                    } else {
                                                                                                        str8 = str22;
                                                                                                        z2 = false;
                                                                                                    }
                                                                                                    strT = t();
                                                                                                    cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                                                                    cVarH.getClass();
                                                                                                    if (strT != null) {
                                                                                                        if (!strT.isEmpty()) {
                                                                                                            cVarH.a = new JSONObject(strT);
                                                                                                        }
                                                                                                    }
                                                                                                    str9 = str25;
                                                                                                    v.a(this.b, "OTT_PC_DATA", strT);
                                                                                                    if (z2) {
                                                                                                        string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                                        hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                                        if (proxyDomainURLString.isEmpty()) {
                                                                                                            r22 = r9;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                                                            string2 = proxyDomainURLString;
                                                                                                            r22 = r22;
                                                                                                        } else {
                                                                                                            r22 = r9;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            e0Var = oTCallback;
                                                                                                        }
                                                                                                        hVar.g(string2, e0Var, oTResponse2);
                                                                                                        r23 = r22;
                                                                                                    } else {
                                                                                                        r23 = r9;
                                                                                                    }
                                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                                                                        jSONObject3 = new JSONObject(str);
                                                                                                        if (jSONObject3.has(str4)) {
                                                                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                            if (jSONObject4.has("OTTData")) {
                                                                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                                if (jSONObject5 == null) {
                                                                                                                    string3 = jSONObject5.toString();
                                                                                                                } else {
                                                                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                                }
                                                                                                                r5 = string3;
                                                                                                            } else {
                                                                                                                r5 = 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            r5 = r23;
                                                                                                        }
                                                                                                    } else {
                                                                                                        r5 = r23;
                                                                                                    }
                                                                                                    bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                                                                    bVarE.getClass();
                                                                                                    if (r5 != 0) {
                                                                                                        if (!r5.isEmpty()) {
                                                                                                            bVarE.a = new JSONObject((String) r5);
                                                                                                        }
                                                                                                    }
                                                                                                    v.a(this.b, "OT_OTT_DATA", r5);
                                                                                                    A(strT, this.c.q());
                                                                                                    c(str);
                                                                                                    if (this.c.c.h()) {
                                                                                                        OTLogger.c(str8, "setting vendors to object if empty");
                                                                                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                                    }
                                                                                                    j0.d(this.c, jSONObjectR);
                                                                                                    if (z) {
                                                                                                        context3 = this.a;
                                                                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                                        str12 = str23;
                                                                                                        sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                                                                        z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                                        if (z7) {
                                                                                                            jSONObject6 = jSONObjectR;
                                                                                                            str10 = str8;
                                                                                                            eVar5 = eVar4;
                                                                                                            str11 = strT;
                                                                                                            r12 = r23;
                                                                                                            str13 = str2;
                                                                                                            str14 = str3;
                                                                                                            str15 = str22;
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            r13 = r12;
                                                                                                            if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                                r13 = r12;
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (z7) {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                                                                ?? r16 = r23;
                                                                                                                str14 = str3;
                                                                                                                String string113 = sharedPreferences2.getString(str14, r16);
                                                                                                                eVar5 = eVar4;
                                                                                                                str11 = strT;
                                                                                                                str13 = str2;
                                                                                                                jSONObject6 = jSONObjectR;
                                                                                                                str10 = str8;
                                                                                                                str15 = str22;
                                                                                                                OTLogger.a(str15, 3, str13 + string113);
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string113);
                                                                                                                r13 = r16;
                                                                                                            } else {
                                                                                                                jSONObject6 = jSONObjectR;
                                                                                                                str10 = str8;
                                                                                                                eVar5 = eVar4;
                                                                                                                str11 = strT;
                                                                                                                r12 = r23;
                                                                                                                str13 = str2;
                                                                                                                str14 = str3;
                                                                                                                str15 = str22;
                                                                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                                } else {
                                                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                                }
                                                                                                                r13 = r12;
                                                                                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                                    r13 = r12;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                                        k0 k0Var7 = this.i;
                                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar19 = this.b;
                                                                                                        k0Var7.getClass();
                                                                                                        String string114 = eVar19.b().getString("OT_TEMPLATE_TYPE", r13);
                                                                                                        zV = com.onetrust.otpublishers.headless.Internal.d.v(string114);
                                                                                                        r0 = string114;
                                                                                                        if (zV) {
                                                                                                            r0 = r13;
                                                                                                        }
                                                                                                        if (k0.h(r0)) {
                                                                                                            z3 = true;
                                                                                                        } else {
                                                                                                            z3 = true;
                                                                                                            if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                                                                string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                                                                    z8 = Boolean.parseBoolean(string6);
                                                                                                                }
                                                                                                            }
                                                                                                            v(str, z8);
                                                                                                            r10 = r13;
                                                                                                        }
                                                                                                        z8 = false;
                                                                                                        v(str, z8);
                                                                                                        r10 = r13;
                                                                                                    } else {
                                                                                                        jSONObject6 = jSONObjectR;
                                                                                                        str10 = str8;
                                                                                                        str11 = strT;
                                                                                                        str12 = str23;
                                                                                                        r10 = r23;
                                                                                                        str13 = str2;
                                                                                                        str14 = str3;
                                                                                                        str15 = str22;
                                                                                                        z3 = true;
                                                                                                    }
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar110 = this.b;
                                                                                                    context2 = this.a;
                                                                                                    sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                                    z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                                    if (z4) {
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                            z5 = false;
                                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (z4) {
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                                                            String string115 = sharedPreferences.getString(str14, r10);
                                                                                                            OTLogger.a(str15, 3, str13 + string115);
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string115);
                                                                                                            z5 = false;
                                                                                                        } else {
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                                z5 = false;
                                                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                z5 = false;
                                                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    string4 = eVar110.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                                                                        j = 0;
                                                                                                    } else {
                                                                                                        j = Long.parseLong(string4);
                                                                                                    }
                                                                                                    if (j == 0) {
                                                                                                        z6 = z3;
                                                                                                    } else {
                                                                                                        z6 = z5;
                                                                                                    }
                                                                                                    f(str, z6);
                                                                                                    jSONObject7 = new JSONObject(str);
                                                                                                    if (jSONObject7.has(str4)) {
                                                                                                        new l(this.a).f(jSONObject7);
                                                                                                    }
                                                                                                    JSONObject jSONObject22 = jSONObject6;
                                                                                                    r.d(this.c, jSONObject22);
                                                                                                    SharedPreferences sharedPreferencesB4 = this.b.b();
                                                                                                    boolean z15 = this.e;
                                                                                                    JSONArray jSONArray5 = this.f;
                                                                                                    JSONArray jSONArray6 = this.g;
                                                                                                    this.i.getClass();
                                                                                                    strOptString = jSONObject22.optString("IabType");
                                                                                                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                                        z3 = z5;
                                                                                                    }
                                                                                                    k0.c(sharedPreferencesB4, z15, jSONArray5, jSONArray6, z3);
                                                                                                    k0 k0Var8 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111 = this.b;
                                                                                                    k0Var8.getClass();
                                                                                                    string5 = eVar111.b().getString("OT_TEMPLATE_TYPE", r10);
                                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                                                                        r11 = r10;
                                                                                                    } else {
                                                                                                        r11 = string5;
                                                                                                    }
                                                                                                    o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                                                                    if (z) {
                                                                                                        B(this.c.y());
                                                                                                        z();
                                                                                                    }
                                                                                                    return z2;
                                                                                                }
                                                                                            } catch (JSONException e13) {
                                                                                                e = e13;
                                                                                                str2 = str2;
                                                                                                str5 = str17;
                                                                                                str6 = "AppDataParser";
                                                                                                b0.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str6);
                                                                                                r9 = str5;
                                                                                                jSONObjectR = this.c.r();
                                                                                                jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                                                                if (jSONObjectOptJSONObject != null) {
                                                                                                    this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                                }
                                                                                                jSONObject8 = new JSONObject(str);
                                                                                                str7 = "domain";
                                                                                                if (jSONObject8.has(str7)) {
                                                                                                    jSONObject2 = jSONObjectOptJSONObject;
                                                                                                    String strOptString5 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                                                                    k0 k0Var9 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar112 = this.b;
                                                                                                    k0Var9.getClass();
                                                                                                    k0.e(eVar112, strOptString5);
                                                                                                    this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                                                                } else {
                                                                                                    jSONObject2 = jSONObjectOptJSONObject;
                                                                                                }
                                                                                                if (jSONObject8.has(str4)) {
                                                                                                    zS = s(jSONObject8, z);
                                                                                                    x(jSONObject8);
                                                                                                    z2 = zS;
                                                                                                    str8 = str22;
                                                                                                } else {
                                                                                                    str8 = str22;
                                                                                                    z2 = false;
                                                                                                }
                                                                                                strT = t();
                                                                                                cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                                                                cVarH.getClass();
                                                                                                if (strT != null) {
                                                                                                    if (!strT.isEmpty()) {
                                                                                                        cVarH.a = new JSONObject(strT);
                                                                                                    }
                                                                                                }
                                                                                                str9 = str25;
                                                                                                v.a(this.b, "OTT_PC_DATA", strT);
                                                                                                if (z2) {
                                                                                                    string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                                    hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                                                                    proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                                    if (proxyDomainURLString.isEmpty()) {
                                                                                                        r22 = r9;
                                                                                                        oTResponse2 = oTResponse;
                                                                                                        e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                                                        string2 = proxyDomainURLString;
                                                                                                        r22 = r22;
                                                                                                    } else {
                                                                                                        r22 = r9;
                                                                                                        oTResponse2 = oTResponse;
                                                                                                        e0Var = oTCallback;
                                                                                                    }
                                                                                                    hVar.g(string2, e0Var, oTResponse2);
                                                                                                    r23 = r22;
                                                                                                } else {
                                                                                                    r23 = r9;
                                                                                                }
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                                                                    jSONObject3 = new JSONObject(str);
                                                                                                    if (jSONObject3.has(str4)) {
                                                                                                        jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                        if (jSONObject4.has("OTTData")) {
                                                                                                            jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                            if (jSONObject5 == null) {
                                                                                                                string3 = jSONObject5.toString();
                                                                                                            } else {
                                                                                                                string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                            }
                                                                                                            r5 = string3;
                                                                                                        } else {
                                                                                                            r5 = 0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        r5 = r23;
                                                                                                    }
                                                                                                } else {
                                                                                                    r5 = r23;
                                                                                                }
                                                                                                bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                                                                bVarE.getClass();
                                                                                                if (r5 != 0) {
                                                                                                    if (!r5.isEmpty()) {
                                                                                                        bVarE.a = new JSONObject((String) r5);
                                                                                                    }
                                                                                                }
                                                                                                v.a(this.b, "OT_OTT_DATA", r5);
                                                                                                A(strT, this.c.q());
                                                                                                c(str);
                                                                                                if (this.c.c.h()) {
                                                                                                    OTLogger.c(str8, "setting vendors to object if empty");
                                                                                                    oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                                }
                                                                                                j0.d(this.c, jSONObjectR);
                                                                                                if (z) {
                                                                                                    context3 = this.a;
                                                                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                                    str12 = str23;
                                                                                                    sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                                                                    z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                                    if (z7) {
                                                                                                        jSONObject6 = jSONObjectR;
                                                                                                        str10 = str8;
                                                                                                        eVar5 = eVar4;
                                                                                                        str11 = strT;
                                                                                                        r12 = r23;
                                                                                                        str13 = str2;
                                                                                                        str14 = str3;
                                                                                                        str15 = str22;
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        r13 = r12;
                                                                                                        if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                            r13 = r12;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (z7) {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                                                            ?? r17 = r23;
                                                                                                            str14 = str3;
                                                                                                            String string116 = sharedPreferences2.getString(str14, r17);
                                                                                                            eVar5 = eVar4;
                                                                                                            str11 = strT;
                                                                                                            str13 = str2;
                                                                                                            jSONObject6 = jSONObjectR;
                                                                                                            str10 = str8;
                                                                                                            str15 = str22;
                                                                                                            OTLogger.a(str15, 3, str13 + string116);
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string116);
                                                                                                            r13 = r17;
                                                                                                        } else {
                                                                                                            jSONObject6 = jSONObjectR;
                                                                                                            str10 = str8;
                                                                                                            eVar5 = eVar4;
                                                                                                            str11 = strT;
                                                                                                            r12 = r23;
                                                                                                            str13 = str2;
                                                                                                            str14 = str3;
                                                                                                            str15 = str22;
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            r13 = r12;
                                                                                                            if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                                r13 = r12;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                                    k0 k0Var10 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar113 = this.b;
                                                                                                    k0Var10.getClass();
                                                                                                    String string117 = eVar113.b().getString("OT_TEMPLATE_TYPE", r13);
                                                                                                    zV = com.onetrust.otpublishers.headless.Internal.d.v(string117);
                                                                                                    r0 = string117;
                                                                                                    if (zV) {
                                                                                                        r0 = r13;
                                                                                                    }
                                                                                                    if (k0.h(r0)) {
                                                                                                        z3 = true;
                                                                                                    } else {
                                                                                                        z3 = true;
                                                                                                        if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                                                            string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                            if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                                                                z8 = Boolean.parseBoolean(string6);
                                                                                                            }
                                                                                                        }
                                                                                                        v(str, z8);
                                                                                                        r10 = r13;
                                                                                                    }
                                                                                                    z8 = false;
                                                                                                    v(str, z8);
                                                                                                    r10 = r13;
                                                                                                } else {
                                                                                                    jSONObject6 = jSONObjectR;
                                                                                                    str10 = str8;
                                                                                                    str11 = strT;
                                                                                                    str12 = str23;
                                                                                                    r10 = r23;
                                                                                                    str13 = str2;
                                                                                                    str14 = str3;
                                                                                                    str15 = str22;
                                                                                                    z3 = true;
                                                                                                }
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar114 = this.b;
                                                                                                context2 = this.a;
                                                                                                sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                                z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                                if (z4) {
                                                                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                        z5 = false;
                                                                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        z5 = false;
                                                                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                                    }
                                                                                                } else {
                                                                                                    if (z4) {
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                                                        String string118 = sharedPreferences.getString(str14, r10);
                                                                                                        OTLogger.a(str15, 3, str13 + string118);
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string118);
                                                                                                        z5 = false;
                                                                                                    } else {
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                            z5 = false;
                                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                string4 = eVar114.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                                                                    j = 0;
                                                                                                } else {
                                                                                                    j = Long.parseLong(string4);
                                                                                                }
                                                                                                if (j == 0) {
                                                                                                    z6 = z3;
                                                                                                } else {
                                                                                                    z6 = z5;
                                                                                                }
                                                                                                f(str, z6);
                                                                                                jSONObject7 = new JSONObject(str);
                                                                                                if (jSONObject7.has(str4)) {
                                                                                                    new l(this.a).f(jSONObject7);
                                                                                                }
                                                                                                JSONObject jSONObject23 = jSONObject6;
                                                                                                r.d(this.c, jSONObject23);
                                                                                                SharedPreferences sharedPreferencesB5 = this.b.b();
                                                                                                boolean z16 = this.e;
                                                                                                JSONArray jSONArray7 = this.f;
                                                                                                JSONArray jSONArray8 = this.g;
                                                                                                this.i.getClass();
                                                                                                strOptString = jSONObject23.optString("IabType");
                                                                                                if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                                    z3 = z5;
                                                                                                }
                                                                                                k0.c(sharedPreferencesB5, z16, jSONArray7, jSONArray8, z3);
                                                                                                k0 k0Var11 = this.i;
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar115 = this.b;
                                                                                                k0Var11.getClass();
                                                                                                string5 = eVar115.b().getString("OT_TEMPLATE_TYPE", r10);
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                                                                    r11 = r10;
                                                                                                } else {
                                                                                                    r11 = string5;
                                                                                                }
                                                                                                o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                                                                if (z) {
                                                                                                    B(this.c.y());
                                                                                                    z();
                                                                                                }
                                                                                                return z2;
                                                                                            }
                                                                                        } catch (JSONException e14) {
                                                                                            e = e14;
                                                                                            str23 = str23;
                                                                                        }
                                                                                    }
                                                                                    z9 = true;
                                                                                    str5 = str16;
                                                                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                                                            boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                if (z9) {
                                                                                                    sharedPreferences3 = hVar2;
                                                                                                }
                                                                                            } else if (z9) {
                                                                                                sharedPreferences3 = hVar2;
                                                                                            }
                                                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean).apply();
                                                                                        }
                                                                                    }
                                                                                    if (jSONObject11.has("CustomJSON")) {
                                                                                        jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                                        if (jSONObject12.has("OverrideTheme")) {
                                                                                            String string21 = jSONObject12.getString("OverrideTheme");
                                                                                            str6 = "AppDataParser";
                                                                                            try {
                                                                                                OTLogger.a(str6, 4, "Mobile data, override theme = " + string21);
                                                                                                eVar9 = eVar;
                                                                                                com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string21);
                                                                                            } catch (JSONException e15) {
                                                                                                e = e15;
                                                                                                b0.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str6);
                                                                                                r9 = str5;
                                                                                            }
                                                                                        } else {
                                                                                            eVar9 = eVar;
                                                                                            str6 = "AppDataParser";
                                                                                        }
                                                                                        if (z) {
                                                                                            try {
                                                                                                JSONObject jSONObject24 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                                p ucpHandler = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                                ucpHandler.l(jSONObject24);
                                                                                                ucpHandler.e();
                                                                                            } catch (JSONException e16) {
                                                                                                OTLogger.a(str6, 6, "Error in parseUCPData :" + e16.getMessage());
                                                                                            }
                                                                                        }
                                                                                        new k(eVar9).a(jSONObject11);
                                                                                        r9 = str5;
                                                                                    } else {
                                                                                        eVar9 = eVar;
                                                                                        str6 = "AppDataParser";
                                                                                        if (z) {
                                                                                            JSONObject jSONObject25 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                            p ucpHandler2 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                            ucpHandler2.l(jSONObject25);
                                                                                            ucpHandler2.e();
                                                                                        }
                                                                                        new k(eVar9).a(jSONObject11);
                                                                                        r9 = str5;
                                                                                    }
                                                                                } catch (JSONException e17) {
                                                                                    e = e17;
                                                                                    str25 = "OneTrust";
                                                                                    str23 = str23;
                                                                                    str22 = str22;
                                                                                    str5 = str5;
                                                                                    str2 = str2;
                                                                                    str3 = str3;
                                                                                }
                                                                            } else {
                                                                                str21 = str22;
                                                                            }
                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                try {
                                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } catch (JSONException e18) {
                                                                                    e = e18;
                                                                                    str6 = "AppDataParser";
                                                                                    b0.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str6);
                                                                                    r9 = str5;
                                                                                    jSONObjectR = this.c.r();
                                                                                    jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                                                    if (jSONObjectOptJSONObject != null) {
                                                                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                    }
                                                                                    jSONObject8 = new JSONObject(str);
                                                                                    str7 = "domain";
                                                                                    if (jSONObject8.has(str7)) {
                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                        String strOptString6 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                                                        k0 k0Var12 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar116 = this.b;
                                                                                        k0Var12.getClass();
                                                                                        k0.e(eVar116, strOptString6);
                                                                                        this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                                                    } else {
                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                    }
                                                                                    if (jSONObject8.has(str4)) {
                                                                                        zS = s(jSONObject8, z);
                                                                                        x(jSONObject8);
                                                                                        z2 = zS;
                                                                                        str8 = str22;
                                                                                    } else {
                                                                                        str8 = str22;
                                                                                        z2 = false;
                                                                                    }
                                                                                    strT = t();
                                                                                    cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                                                    cVarH.getClass();
                                                                                    if (strT != null) {
                                                                                        if (!strT.isEmpty()) {
                                                                                            cVarH.a = new JSONObject(strT);
                                                                                        }
                                                                                    }
                                                                                    str9 = str25;
                                                                                    v.a(this.b, "OTT_PC_DATA", strT);
                                                                                    if (z2) {
                                                                                        string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                        hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                        if (proxyDomainURLString.isEmpty()) {
                                                                                            r22 = r9;
                                                                                            oTResponse2 = oTResponse;
                                                                                            e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                                            string2 = proxyDomainURLString;
                                                                                            r22 = r22;
                                                                                        } else {
                                                                                            r22 = r9;
                                                                                            oTResponse2 = oTResponse;
                                                                                            e0Var = oTCallback;
                                                                                        }
                                                                                        hVar.g(string2, e0Var, oTResponse2);
                                                                                        r23 = r22;
                                                                                    } else {
                                                                                        r23 = r9;
                                                                                    }
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                                                        jSONObject3 = new JSONObject(str);
                                                                                        if (jSONObject3.has(str4)) {
                                                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                            if (jSONObject4.has("OTTData")) {
                                                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                if (jSONObject5 == null) {
                                                                                                    string3 = jSONObject5.toString();
                                                                                                } else {
                                                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                }
                                                                                                r5 = string3;
                                                                                            } else {
                                                                                                r5 = 0;
                                                                                            }
                                                                                        } else {
                                                                                            r5 = r23;
                                                                                        }
                                                                                    } else {
                                                                                        r5 = r23;
                                                                                    }
                                                                                    bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                                                    bVarE.getClass();
                                                                                    if (r5 != 0) {
                                                                                        if (!r5.isEmpty()) {
                                                                                            bVarE.a = new JSONObject((String) r5);
                                                                                        }
                                                                                    }
                                                                                    v.a(this.b, "OT_OTT_DATA", r5);
                                                                                    A(strT, this.c.q());
                                                                                    c(str);
                                                                                    if (this.c.c.h()) {
                                                                                        OTLogger.c(str8, "setting vendors to object if empty");
                                                                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                    }
                                                                                    j0.d(this.c, jSONObjectR);
                                                                                    if (z) {
                                                                                        context3 = this.a;
                                                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                        str12 = str23;
                                                                                        sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                                                        z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                        if (z7) {
                                                                                            jSONObject6 = jSONObjectR;
                                                                                            str10 = str8;
                                                                                            eVar5 = eVar4;
                                                                                            str11 = strT;
                                                                                            r12 = r23;
                                                                                            str13 = str2;
                                                                                            str14 = str3;
                                                                                            str15 = str22;
                                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            r13 = r12;
                                                                                            if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                r13 = r12;
                                                                                            }
                                                                                        } else {
                                                                                            if (z7) {
                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                                                ?? r18 = r23;
                                                                                                str14 = str3;
                                                                                                String string119 = sharedPreferences2.getString(str14, r18);
                                                                                                eVar5 = eVar4;
                                                                                                str11 = strT;
                                                                                                str13 = str2;
                                                                                                jSONObject6 = jSONObjectR;
                                                                                                str10 = str8;
                                                                                                str15 = str22;
                                                                                                OTLogger.a(str15, 3, str13 + string119);
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string119);
                                                                                                r13 = r18;
                                                                                            } else {
                                                                                                jSONObject6 = jSONObjectR;
                                                                                                str10 = str8;
                                                                                                eVar5 = eVar4;
                                                                                                str11 = strT;
                                                                                                r12 = r23;
                                                                                                str13 = str2;
                                                                                                str14 = str3;
                                                                                                str15 = str22;
                                                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                r13 = r12;
                                                                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                                    r13 = r12;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                        k0 k0Var13 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar117 = this.b;
                                                                                        k0Var13.getClass();
                                                                                        String string1110 = eVar117.b().getString("OT_TEMPLATE_TYPE", r13);
                                                                                        zV = com.onetrust.otpublishers.headless.Internal.d.v(string1110);
                                                                                        r0 = string1110;
                                                                                        if (zV) {
                                                                                            r0 = r13;
                                                                                        }
                                                                                        if (k0.h(r0)) {
                                                                                            z3 = true;
                                                                                        } else {
                                                                                            z3 = true;
                                                                                            if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                                                string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                                                    z8 = Boolean.parseBoolean(string6);
                                                                                                }
                                                                                            }
                                                                                            v(str, z8);
                                                                                            r10 = r13;
                                                                                        }
                                                                                        z8 = false;
                                                                                        v(str, z8);
                                                                                        r10 = r13;
                                                                                    } else {
                                                                                        jSONObject6 = jSONObjectR;
                                                                                        str10 = str8;
                                                                                        str11 = strT;
                                                                                        str12 = str23;
                                                                                        r10 = r23;
                                                                                        str13 = str2;
                                                                                        str14 = str3;
                                                                                        str15 = str22;
                                                                                        z3 = true;
                                                                                    }
                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar118 = this.b;
                                                                                    context2 = this.a;
                                                                                    sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                    z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                                    if (z4) {
                                                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                            z5 = false;
                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                        } else {
                                                                                            z5 = false;
                                                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                        }
                                                                                        if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                        }
                                                                                    } else {
                                                                                        if (z4) {
                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                        } else {
                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                        }
                                                                                        if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                                            String string1111 = sharedPreferences.getString(str14, r10);
                                                                                            OTLogger.a(str15, 3, str13 + string1111);
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string1111);
                                                                                            z5 = false;
                                                                                        } else {
                                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                                z5 = false;
                                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                z5 = false;
                                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    string4 = eVar118.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                                                        j = 0;
                                                                                    } else {
                                                                                        j = Long.parseLong(string4);
                                                                                    }
                                                                                    if (j == 0) {
                                                                                        z6 = z3;
                                                                                    } else {
                                                                                        z6 = z5;
                                                                                    }
                                                                                    f(str, z6);
                                                                                    jSONObject7 = new JSONObject(str);
                                                                                    if (jSONObject7.has(str4)) {
                                                                                        new l(this.a).f(jSONObject7);
                                                                                    }
                                                                                    JSONObject jSONObject26 = jSONObject6;
                                                                                    r.d(this.c, jSONObject26);
                                                                                    SharedPreferences sharedPreferencesB6 = this.b.b();
                                                                                    boolean z17 = this.e;
                                                                                    JSONArray jSONArray9 = this.f;
                                                                                    JSONArray jSONArray10 = this.g;
                                                                                    this.i.getClass();
                                                                                    strOptString = jSONObject26.optString("IabType");
                                                                                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                        z3 = z5;
                                                                                    }
                                                                                    k0.c(sharedPreferencesB6, z17, jSONArray9, jSONArray10, z3);
                                                                                    k0 k0Var14 = this.i;
                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar119 = this.b;
                                                                                    k0Var14.getClass();
                                                                                    string5 = eVar119.b().getString("OT_TEMPLATE_TYPE", r10);
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                                                        r11 = r10;
                                                                                    } else {
                                                                                        r11 = string5;
                                                                                    }
                                                                                    o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                                                    if (z) {
                                                                                        B(this.c.y());
                                                                                        z();
                                                                                    }
                                                                                    return z2;
                                                                                }
                                                                            } else {
                                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                            }
                                                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString(str21, Boolean.FALSE.toString()))) {
                                                                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str3, str5));
                                                                                aVar = null;
                                                                                str16 = str5;
                                                                                z9 = true;
                                                                                str5 = str16;
                                                                            } else {
                                                                                aVar = null;
                                                                                hVar2 = null;
                                                                                z9 = false;
                                                                                str5 = str5;
                                                                            }
                                                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                            jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                                                    boolean zOptBoolean2 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                        if (z9) {
                                                                                            sharedPreferences3 = hVar2;
                                                                                        }
                                                                                    } else if (z9) {
                                                                                        sharedPreferences3 = hVar2;
                                                                                    }
                                                                                    sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean2).apply();
                                                                                }
                                                                            }
                                                                            if (jSONObject11.has("CustomJSON")) {
                                                                                jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                                if (jSONObject12.has("OverrideTheme")) {
                                                                                    String string22 = jSONObject12.getString("OverrideTheme");
                                                                                    str6 = "AppDataParser";
                                                                                    OTLogger.a(str6, 4, "Mobile data, override theme = " + string22);
                                                                                    eVar9 = eVar;
                                                                                    com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string22);
                                                                                } else {
                                                                                    eVar9 = eVar;
                                                                                    str6 = "AppDataParser";
                                                                                }
                                                                                if (z) {
                                                                                    JSONObject jSONObject27 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                    p ucpHandler3 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                    ucpHandler3.l(jSONObject27);
                                                                                    ucpHandler3.e();
                                                                                }
                                                                                new k(eVar9).a(jSONObject11);
                                                                                r9 = str5;
                                                                            } else {
                                                                                eVar9 = eVar;
                                                                                str6 = "AppDataParser";
                                                                                if (z) {
                                                                                    JSONObject jSONObject28 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                    p ucpHandler4 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                    ucpHandler4.l(jSONObject28);
                                                                                    ucpHandler4.e();
                                                                                }
                                                                                new k(eVar9).a(jSONObject11);
                                                                                r9 = str5;
                                                                            }
                                                                        } catch (JSONException e19) {
                                                                            e = e19;
                                                                        }
                                                                    } catch (JSONException e20) {
                                                                        e = e20;
                                                                        str23 = str23;
                                                                        str5 = str5;
                                                                        str6 = "AppDataParser";
                                                                        str21 = str22;
                                                                        str2 = str2;
                                                                        str3 = str3;
                                                                        str22 = str22;
                                                                        str22 = str22;
                                                                        b0.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str6);
                                                                        r9 = str5;
                                                                        jSONObjectR = this.c.r();
                                                                        jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                                        if (jSONObjectOptJSONObject != null) {
                                                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                        }
                                                                        jSONObject8 = new JSONObject(str);
                                                                        str7 = "domain";
                                                                        if (jSONObject8.has(str7)) {
                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                            String strOptString7 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                                            k0 k0Var15 = this.i;
                                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1110 = this.b;
                                                                            k0Var15.getClass();
                                                                            k0.e(eVar1110, strOptString7);
                                                                            this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                                        } else {
                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                        }
                                                                        if (jSONObject8.has(str4)) {
                                                                            zS = s(jSONObject8, z);
                                                                            x(jSONObject8);
                                                                            z2 = zS;
                                                                            str8 = str22;
                                                                        } else {
                                                                            str8 = str22;
                                                                            z2 = false;
                                                                        }
                                                                        strT = t();
                                                                        cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                                        cVarH.getClass();
                                                                        if (strT != null) {
                                                                            if (!strT.isEmpty()) {
                                                                                cVarH.a = new JSONObject(strT);
                                                                            }
                                                                        }
                                                                        str9 = str25;
                                                                        v.a(this.b, "OTT_PC_DATA", strT);
                                                                        if (z2) {
                                                                            string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                            hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                            if (proxyDomainURLString.isEmpty()) {
                                                                                r22 = r9;
                                                                                oTResponse2 = oTResponse;
                                                                                e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                                string2 = proxyDomainURLString;
                                                                                r22 = r22;
                                                                            } else {
                                                                                r22 = r9;
                                                                                oTResponse2 = oTResponse;
                                                                                e0Var = oTCallback;
                                                                            }
                                                                            hVar.g(string2, e0Var, oTResponse2);
                                                                            r23 = r22;
                                                                        } else {
                                                                            r23 = r9;
                                                                        }
                                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                                            jSONObject3 = new JSONObject(str);
                                                                            if (jSONObject3.has(str4)) {
                                                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                if (jSONObject4.has("OTTData")) {
                                                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                    if (jSONObject5 == null) {
                                                                                        string3 = jSONObject5.toString();
                                                                                    } else {
                                                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                    }
                                                                                    r5 = string3;
                                                                                } else {
                                                                                    r5 = 0;
                                                                                }
                                                                            } else {
                                                                                r5 = r23;
                                                                            }
                                                                        } else {
                                                                            r5 = r23;
                                                                        }
                                                                        bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                                        bVarE.getClass();
                                                                        if (r5 != 0) {
                                                                            if (!r5.isEmpty()) {
                                                                                bVarE.a = new JSONObject((String) r5);
                                                                            }
                                                                        }
                                                                        v.a(this.b, "OT_OTT_DATA", r5);
                                                                        A(strT, this.c.q());
                                                                        c(str);
                                                                        if (this.c.c.h()) {
                                                                            OTLogger.c(str8, "setting vendors to object if empty");
                                                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                                                        }
                                                                        j0.d(this.c, jSONObjectR);
                                                                        if (z) {
                                                                            context3 = this.a;
                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                            str12 = str23;
                                                                            sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                                            z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                            if (z7) {
                                                                                jSONObject6 = jSONObjectR;
                                                                                str10 = str8;
                                                                                eVar5 = eVar4;
                                                                                str11 = strT;
                                                                                r12 = r23;
                                                                                str13 = str2;
                                                                                str14 = str3;
                                                                                str15 = str22;
                                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                }
                                                                                r13 = r12;
                                                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                    r13 = r12;
                                                                                }
                                                                            } else {
                                                                                if (z7) {
                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                }
                                                                                if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                                    ?? r19 = r23;
                                                                                    str14 = str3;
                                                                                    String string1112 = sharedPreferences2.getString(str14, r19);
                                                                                    eVar5 = eVar4;
                                                                                    str11 = strT;
                                                                                    str13 = str2;
                                                                                    jSONObject6 = jSONObjectR;
                                                                                    str10 = str8;
                                                                                    str15 = str22;
                                                                                    OTLogger.a(str15, 3, str13 + string1112);
                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string1112);
                                                                                    r13 = r19;
                                                                                } else {
                                                                                    jSONObject6 = jSONObjectR;
                                                                                    str10 = str8;
                                                                                    eVar5 = eVar4;
                                                                                    str11 = strT;
                                                                                    r12 = r23;
                                                                                    str13 = str2;
                                                                                    str14 = str3;
                                                                                    str15 = str22;
                                                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                    } else {
                                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                    }
                                                                                    r13 = r12;
                                                                                    if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                                        r13 = r12;
                                                                                    }
                                                                                }
                                                                            }
                                                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                                                            k0 k0Var16 = this.i;
                                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1111 = this.b;
                                                                            k0Var16.getClass();
                                                                            String string1113 = eVar1111.b().getString("OT_TEMPLATE_TYPE", r13);
                                                                            zV = com.onetrust.otpublishers.headless.Internal.d.v(string1113);
                                                                            r0 = string1113;
                                                                            if (zV) {
                                                                                r0 = r13;
                                                                            }
                                                                            if (k0.h(r0)) {
                                                                                z3 = true;
                                                                            } else {
                                                                                z3 = true;
                                                                                if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                                    string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                                        z8 = Boolean.parseBoolean(string6);
                                                                                    }
                                                                                }
                                                                                v(str, z8);
                                                                                r10 = r13;
                                                                            }
                                                                            z8 = false;
                                                                            v(str, z8);
                                                                            r10 = r13;
                                                                        } else {
                                                                            jSONObject6 = jSONObjectR;
                                                                            str10 = str8;
                                                                            str11 = strT;
                                                                            str12 = str23;
                                                                            r10 = r23;
                                                                            str13 = str2;
                                                                            str14 = str3;
                                                                            str15 = str22;
                                                                            z3 = true;
                                                                        }
                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1112 = this.b;
                                                                        context2 = this.a;
                                                                        sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                        if (z4) {
                                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                z5 = false;
                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                            } else {
                                                                                z5 = false;
                                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                            }
                                                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                            }
                                                                        } else {
                                                                            if (z4) {
                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                            } else {
                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                            }
                                                                            if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                                String string1114 = sharedPreferences.getString(str14, r10);
                                                                                OTLogger.a(str15, 3, str13 + string1114);
                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string1114);
                                                                                z5 = false;
                                                                            } else {
                                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                    z5 = false;
                                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    z5 = false;
                                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                }
                                                                                if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                                }
                                                                            }
                                                                        }
                                                                        string4 = eVar1112.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                                            j = 0;
                                                                        } else {
                                                                            j = Long.parseLong(string4);
                                                                        }
                                                                        if (j == 0) {
                                                                            z6 = z3;
                                                                        } else {
                                                                            z6 = z5;
                                                                        }
                                                                        f(str, z6);
                                                                        jSONObject7 = new JSONObject(str);
                                                                        if (jSONObject7.has(str4)) {
                                                                            new l(this.a).f(jSONObject7);
                                                                        }
                                                                        JSONObject jSONObject29 = jSONObject6;
                                                                        r.d(this.c, jSONObject29);
                                                                        SharedPreferences sharedPreferencesB7 = this.b.b();
                                                                        boolean z18 = this.e;
                                                                        JSONArray jSONArray11 = this.f;
                                                                        JSONArray jSONArray12 = this.g;
                                                                        this.i.getClass();
                                                                        strOptString = jSONObject29.optString("IabType");
                                                                        if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                            z3 = z5;
                                                                        }
                                                                        k0.c(sharedPreferencesB7, z18, jSONArray11, jSONArray12, z3);
                                                                        k0 k0Var17 = this.i;
                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1113 = this.b;
                                                                        k0Var17.getClass();
                                                                        string5 = eVar1113.b().getString("OT_TEMPLATE_TYPE", r10);
                                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                                            r11 = r10;
                                                                        } else {
                                                                            r11 = string5;
                                                                        }
                                                                        o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                                        if (z) {
                                                                            B(this.c.y());
                                                                            z();
                                                                        }
                                                                        return z2;
                                                                    }
                                                                } else {
                                                                    str25 = "OneTrust";
                                                                    r9 = str5;
                                                                    str6 = "AppDataParser";
                                                                    str21 = str22;
                                                                    str2 = str2;
                                                                    str3 = str3;
                                                                    str22 = str22;
                                                                    str22 = str22;
                                                                }
                                                            } else {
                                                                str25 = "OneTrust";
                                                                r9 = str5;
                                                                str6 = "AppDataParser";
                                                                str21 = str22;
                                                                str2 = str2;
                                                                str3 = str3;
                                                                str22 = str22;
                                                                str22 = str22;
                                                            }
                                                            jSONObjectR = this.c.r();
                                                            jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                            if (jSONObjectOptJSONObject != null) {
                                                                this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                            }
                                                            jSONObject8 = new JSONObject(str);
                                                            str7 = "domain";
                                                            if (jSONObject8.has(str7)) {
                                                                jSONObject2 = jSONObjectOptJSONObject;
                                                                String strOptString8 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                                k0 k0Var18 = this.i;
                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1114 = this.b;
                                                                k0Var18.getClass();
                                                                k0.e(eVar1114, strOptString8);
                                                                this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                            } else {
                                                                jSONObject2 = jSONObjectOptJSONObject;
                                                            }
                                                            if (jSONObject8.has(str4)) {
                                                                zS = s(jSONObject8, z);
                                                                x(jSONObject8);
                                                                z2 = zS;
                                                                str8 = str22;
                                                            } else {
                                                                str8 = str22;
                                                                z2 = false;
                                                            }
                                                            strT = t();
                                                            cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                            cVarH.getClass();
                                                            if (strT != null) {
                                                                if (!strT.isEmpty()) {
                                                                    cVarH.a = new JSONObject(strT);
                                                                }
                                                            }
                                                            str9 = str25;
                                                            v.a(this.b, "OTT_PC_DATA", strT);
                                                            if (z2) {
                                                                string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                                proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                if (proxyDomainURLString.isEmpty()) {
                                                                    r22 = r9;
                                                                    oTResponse2 = oTResponse;
                                                                    e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                    string2 = proxyDomainURLString;
                                                                    r22 = r22;
                                                                } else {
                                                                    r22 = r9;
                                                                    oTResponse2 = oTResponse;
                                                                    e0Var = oTCallback;
                                                                }
                                                                hVar.g(string2, e0Var, oTResponse2);
                                                                r23 = r22;
                                                            } else {
                                                                r23 = r9;
                                                            }
                                                            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                                jSONObject3 = new JSONObject(str);
                                                                if (jSONObject3.has(str4)) {
                                                                    jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                    if (jSONObject4.has("OTTData")) {
                                                                        jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                        if (jSONObject5 == null) {
                                                                            string3 = jSONObject5.toString();
                                                                        } else {
                                                                            string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                        }
                                                                        r5 = string3;
                                                                    } else {
                                                                        r5 = 0;
                                                                    }
                                                                } else {
                                                                    r5 = r23;
                                                                }
                                                            } else {
                                                                r5 = r23;
                                                            }
                                                            bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                            bVarE.getClass();
                                                            if (r5 != 0) {
                                                                if (!r5.isEmpty()) {
                                                                    bVarE.a = new JSONObject((String) r5);
                                                                }
                                                            }
                                                            v.a(this.b, "OT_OTT_DATA", r5);
                                                            A(strT, this.c.q());
                                                            c(str);
                                                            if (this.c.c.h()) {
                                                                OTLogger.c(str8, "setting vendors to object if empty");
                                                                oTPublishersHeadlessSDK.reInitVendorArray();
                                                            }
                                                            j0.d(this.c, jSONObjectR);
                                                            if (z) {
                                                                context3 = this.a;
                                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                str12 = str23;
                                                                sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                                z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                if (z7) {
                                                                    jSONObject6 = jSONObjectR;
                                                                    str10 = str8;
                                                                    eVar5 = eVar4;
                                                                    str11 = strT;
                                                                    r12 = r23;
                                                                    str13 = str2;
                                                                    str14 = str3;
                                                                    str15 = str22;
                                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    r13 = r12;
                                                                    if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                        r13 = r12;
                                                                    }
                                                                } else {
                                                                    if (z7) {
                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                        ?? r110 = r23;
                                                                        str14 = str3;
                                                                        String string1115 = sharedPreferences2.getString(str14, r110);
                                                                        eVar5 = eVar4;
                                                                        str11 = strT;
                                                                        str13 = str2;
                                                                        jSONObject6 = jSONObjectR;
                                                                        str10 = str8;
                                                                        str15 = str22;
                                                                        OTLogger.a(str15, 3, str13 + string1115);
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string1115);
                                                                        r13 = r110;
                                                                    } else {
                                                                        jSONObject6 = jSONObjectR;
                                                                        str10 = str8;
                                                                        eVar5 = eVar4;
                                                                        str11 = strT;
                                                                        r12 = r23;
                                                                        str13 = str2;
                                                                        str14 = str3;
                                                                        str15 = str22;
                                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                        } else {
                                                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                        }
                                                                        r13 = r12;
                                                                        if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                            r13 = r12;
                                                                        }
                                                                    }
                                                                }
                                                                PreferenceManager.getDefaultSharedPreferences(context3);
                                                                k0 k0Var19 = this.i;
                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1115 = this.b;
                                                                k0Var19.getClass();
                                                                String string1116 = eVar1115.b().getString("OT_TEMPLATE_TYPE", r13);
                                                                zV = com.onetrust.otpublishers.headless.Internal.d.v(string1116);
                                                                r0 = string1116;
                                                                if (zV) {
                                                                    r0 = r13;
                                                                }
                                                                if (k0.h(r0)) {
                                                                    z3 = true;
                                                                } else {
                                                                    z3 = true;
                                                                    if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                        string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                            z8 = Boolean.parseBoolean(string6);
                                                                        }
                                                                    }
                                                                    v(str, z8);
                                                                    r10 = r13;
                                                                }
                                                                z8 = false;
                                                                v(str, z8);
                                                                r10 = r13;
                                                            } else {
                                                                jSONObject6 = jSONObjectR;
                                                                str10 = str8;
                                                                str11 = strT;
                                                                str12 = str23;
                                                                r10 = r23;
                                                                str13 = str2;
                                                                str14 = str3;
                                                                str15 = str22;
                                                                z3 = true;
                                                            }
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1116 = this.b;
                                                            context2 = this.a;
                                                            sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                            z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                            if (z4) {
                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                    z5 = false;
                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    z5 = false;
                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                }
                                                            } else {
                                                                if (z4) {
                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                    String string1117 = sharedPreferences.getString(str14, r10);
                                                                    OTLogger.a(str15, 3, str13 + string1117);
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string1117);
                                                                    z5 = false;
                                                                } else {
                                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                        z5 = false;
                                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        z5 = false;
                                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                    }
                                                                }
                                                            }
                                                            string4 = eVar1116.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                            if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                                j = 0;
                                                            } else {
                                                                j = Long.parseLong(string4);
                                                            }
                                                            if (j == 0) {
                                                                z6 = z3;
                                                            } else {
                                                                z6 = z5;
                                                            }
                                                            f(str, z6);
                                                            jSONObject7 = new JSONObject(str);
                                                            if (jSONObject7.has(str4)) {
                                                                new l(this.a).f(jSONObject7);
                                                            }
                                                            JSONObject jSONObject210 = jSONObject6;
                                                            r.d(this.c, jSONObject210);
                                                            SharedPreferences sharedPreferencesB8 = this.b.b();
                                                            boolean z19 = this.e;
                                                            JSONArray jSONArray13 = this.f;
                                                            JSONArray jSONArray14 = this.g;
                                                            this.i.getClass();
                                                            strOptString = jSONObject210.optString("IabType");
                                                            if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                z3 = z5;
                                                            }
                                                            k0.c(sharedPreferencesB8, z19, jSONArray13, jSONArray14, z3);
                                                            k0 k0Var110 = this.i;
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1117 = this.b;
                                                            k0Var110.getClass();
                                                            string5 = eVar1117.b().getString("OT_TEMPLATE_TYPE", r10);
                                                            if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                                r11 = r10;
                                                            } else {
                                                                r11 = string5;
                                                            }
                                                            o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                            if (z) {
                                                                B(this.c.y());
                                                                z();
                                                            }
                                                            return z2;
                                                        }
                                                    } else {
                                                        string7 = JSONObjectInstrumentation.toString(jSONObject14);
                                                    }
                                                    str19 = "OT_ACTIVE_PROFILE_ID";
                                                    try {
                                                        editorEdit.putString("OT_CULTURE_DATA", string7).apply();
                                                        j0.b(sharedPreferencesB, jSONObject14, this.d);
                                                        if (jSONObject14.has("CommonData")) {
                                                            jSONObject16 = jSONObject14.getJSONObject("CommonData");
                                                            SharedPreferences.Editor editorEdit2 = sharedPreferencesB.edit();
                                                            if (jSONObject16 == null) {
                                                                string10 = jSONObject16.toString();
                                                            } else {
                                                                string10 = JSONObjectInstrumentation.toString(jSONObject16);
                                                            }
                                                            editorEdit2.putString("OTT_CULTURE_COMMON_DATA", string10).apply();
                                                            if (jSONObject16 == null) {
                                                                string11 = jSONObject16.toString();
                                                            } else {
                                                                string11 = JSONObjectInstrumentation.toString(jSONObject16);
                                                            }
                                                            j0.f("common data : ", string11);
                                                        }
                                                        if (jSONObject14.has("MobileData")) {
                                                            jSONObject15 = jSONObject14.getJSONObject("MobileData");
                                                            SharedPreferences.Editor editorEdit3 = sharedPreferencesB.edit();
                                                            if (jSONObject15 == null) {
                                                                string8 = jSONObject15.toString();
                                                            } else {
                                                                string8 = JSONObjectInstrumentation.toString(jSONObject15);
                                                            }
                                                            editorEdit3.putString("OT_MOBILE_DATA", string8).apply();
                                                            if (jSONObject15 == null) {
                                                                string9 = jSONObject15.toString();
                                                            } else {
                                                                string9 = JSONObjectInstrumentation.toString(jSONObject15);
                                                            }
                                                            j0.f("mobile data json : ", string9);
                                                        }
                                                    } catch (Exception e21) {
                                                        e = e21;
                                                        str3 = str19;
                                                        i = 6;
                                                        str4 = "culture";
                                                        str5 = str24;
                                                        c0.a(e, new StringBuilder("error while parsing ott data "), i, str22);
                                                        jSONObject = new JSONObject();
                                                        jSONObjectR2 = this.c.r();
                                                        JSONObject jSONObjectM2 = this.c.m();
                                                        u("AlertNoticeText", jSONObject, jSONObjectR2);
                                                        u("AlertCloseText", jSONObject, jSONObjectR2);
                                                        u("AlertMoreInfoText", jSONObject, jSONObjectR2);
                                                        u("CookieSettingButtonText", jSONObject, jSONObjectR2);
                                                        u("AlertAllowCookiesText", jSONObject, jSONObjectR2);
                                                        u("BannerTitle", jSONObject, jSONObjectR2);
                                                        e("ForceConsent", jSONObject, jSONObjectR2);
                                                        u("BannerPosition", jSONObject, jSONObjectR2);
                                                        u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                                        e("showBannerCloseButton", jSONObject, jSONObjectR2);
                                                        u("AlertLayout", jSONObject, jSONObjectR2);
                                                        e("Flat", jSONObject, jSONObjectR2);
                                                        e("FloatingFlat", jSONObject, jSONObjectR2);
                                                        e("FloatingRoundedCorner", jSONObject, jSONObjectR2);
                                                        e("FloatingRoundedIcon", jSONObject, jSONObjectR2);
                                                        e("FloatingRounded", jSONObject, jSONObjectR2);
                                                        e("CenterRounded", jSONObject, jSONObjectR2);
                                                        u("BannerIABPartnersLink", jSONObject, jSONObjectR2);
                                                        u("BannerPurposeTitle", jSONObject, jSONObjectR2);
                                                        u("BannerPurposeDescription", jSONObject, jSONObjectR2);
                                                        u("BannerFeatureTitle", jSONObject, jSONObjectR2);
                                                        u("BannerFeatureDescription", jSONObject, jSONObjectR2);
                                                        u("BannerLink", jSONObject, jSONObjectR2);
                                                        u("BannerLinkText", jSONObject, jSONObjectR2);
                                                        e("BannerShowRejectAllButton", jSONObject, jSONObjectR2);
                                                        u("BannerRejectAllButtonText", jSONObject, jSONObjectR2);
                                                        e("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectR2);
                                                        u("BannerCustomCSS", jSONObject, jSONObjectM2);
                                                        u("BannerMPButtonColor", jSONObject, jSONObjectM2);
                                                        u("BannerMPButtonTextColor", jSONObject, jSONObjectM2);
                                                        u("TextColor", jSONObject, jSONObjectM2);
                                                        u("ButtonColor", jSONObject, jSONObjectM2);
                                                        u("ButtonTextColor", jSONObject, jSONObjectM2);
                                                        u("BackgroundColor", jSONObject, jSONObjectM2);
                                                        u("OptanonLogo", jSONObject, jSONObjectM2);
                                                        u("BannerLinksTextColor", jSONObject, jSONObjectM2);
                                                        e("ShowBannerAcceptButton", jSONObject, jSONObjectM2);
                                                        e("ShowBannerCookieSettings", jSONObject, jSONObjectM2);
                                                        m(jSONObject, jSONObjectR2);
                                                        u("BannerAdditionalDescription", jSONObject, jSONObjectR2);
                                                        u("BannerAdditionalDescPlacement", jSONObject, jSONObjectR2);
                                                        if (jSONObjectR2.has(str25)) {
                                                            jSONObject.put(str25, jSONObjectR2.getInt(str25));
                                                        }
                                                        if (jSONObjectR2.has("IABReconsentFrequencyDays")) {
                                                            jSONObject.put("IABReconsentFrequencyDays", jSONObjectR2.getInt("IABReconsentFrequencyDays"));
                                                        }
                                                        u("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectR2);
                                                        u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                                        u("BannerLogoAriaLabel", jSONObject, jSONObjectR2);
                                                        string = JSONObjectInstrumentation.toString(jSONObject);
                                                        this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                                        aVarG = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
                                                        aVarG.getClass();
                                                        str25 = "OneTrust";
                                                        if (string != null) {
                                                            if (!string.isEmpty()) {
                                                                aVarG.a = new JSONObject(string);
                                                            }
                                                        }
                                                        context = this.a;
                                                        jSONObject9 = new JSONObject(str);
                                                        if (jSONObject9.has(str4)) {
                                                            jSONObject10 = jSONObject9.getJSONObject(str4);
                                                            if (jSONObject10.has(str21)) {
                                                                jSONObject11 = jSONObject10.getJSONObject(str21);
                                                                j.b(context, jSONObject11);
                                                                str23 = str23;
                                                                str3 = null;
                                                                sharedPreferences3 = context.getSharedPreferences(str23.concat("OTT_DEFAULT_USER"), 0);
                                                                str5 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                                if (str5 != 0) {
                                                                    if (str5 != 0) {
                                                                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    str21 = str22;
                                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString(str21, Boolean.FALSE.toString()))) {
                                                                        str17 = str5;
                                                                        str3 = str3;
                                                                        String string23 = sharedPreferences3.getString(str3, str17);
                                                                        str23 = str23;
                                                                        str25 = "OneTrust";
                                                                        str18 = str2;
                                                                        str2 = str18;
                                                                        str22 = str22;
                                                                        str22 = str22;
                                                                        OTLogger.a(str22, 3, str18 + string23);
                                                                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string23);
                                                                        hVar2 = null;
                                                                        str16 = str17;
                                                                    }
                                                                    z9 = true;
                                                                    str5 = str16;
                                                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                                            boolean zOptBoolean3 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                                if (z9) {
                                                                                    sharedPreferences3 = hVar2;
                                                                                }
                                                                            } else if (z9) {
                                                                                sharedPreferences3 = hVar2;
                                                                            }
                                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean3).apply();
                                                                        }
                                                                    }
                                                                    if (jSONObject11.has("CustomJSON")) {
                                                                        jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                        if (jSONObject12.has("OverrideTheme")) {
                                                                            String string24 = jSONObject12.getString("OverrideTheme");
                                                                            str6 = "AppDataParser";
                                                                            OTLogger.a(str6, 4, "Mobile data, override theme = " + string24);
                                                                            eVar9 = eVar;
                                                                            com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string24);
                                                                        } else {
                                                                            eVar9 = eVar;
                                                                            str6 = "AppDataParser";
                                                                        }
                                                                        if (z) {
                                                                            JSONObject jSONObject211 = jSONObject11.getJSONObject("ucPurposesData");
                                                                            p ucpHandler5 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                            ucpHandler5.l(jSONObject211);
                                                                            ucpHandler5.e();
                                                                        }
                                                                        new k(eVar9).a(jSONObject11);
                                                                        r9 = str5;
                                                                    } else {
                                                                        eVar9 = eVar;
                                                                        str6 = "AppDataParser";
                                                                        if (z) {
                                                                            JSONObject jSONObject212 = jSONObject11.getJSONObject("ucPurposesData");
                                                                            p ucpHandler6 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                            ucpHandler6.l(jSONObject212);
                                                                            ucpHandler6.e();
                                                                        }
                                                                        new k(eVar9).a(jSONObject11);
                                                                        r9 = str5;
                                                                    }
                                                                } else {
                                                                    str21 = str22;
                                                                }
                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString(str21, Boolean.FALSE.toString()))) {
                                                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str3, str5));
                                                                    aVar = null;
                                                                    str16 = str5;
                                                                    z9 = true;
                                                                    str5 = str16;
                                                                } else {
                                                                    aVar = null;
                                                                    hVar2 = null;
                                                                    z9 = false;
                                                                    str5 = str5;
                                                                }
                                                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                                        boolean zOptBoolean4 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                            if (z9) {
                                                                                sharedPreferences3 = hVar2;
                                                                            }
                                                                        } else if (z9) {
                                                                            sharedPreferences3 = hVar2;
                                                                        }
                                                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean4).apply();
                                                                    }
                                                                }
                                                                if (jSONObject11.has("CustomJSON")) {
                                                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                    if (jSONObject12.has("OverrideTheme")) {
                                                                        String string25 = jSONObject12.getString("OverrideTheme");
                                                                        str6 = "AppDataParser";
                                                                        OTLogger.a(str6, 4, "Mobile data, override theme = " + string25);
                                                                        eVar9 = eVar;
                                                                        com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string25);
                                                                    } else {
                                                                        eVar9 = eVar;
                                                                        str6 = "AppDataParser";
                                                                    }
                                                                    if (z) {
                                                                        JSONObject jSONObject213 = jSONObject11.getJSONObject("ucPurposesData");
                                                                        p ucpHandler7 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                        ucpHandler7.l(jSONObject213);
                                                                        ucpHandler7.e();
                                                                    }
                                                                    new k(eVar9).a(jSONObject11);
                                                                    r9 = str5;
                                                                } else {
                                                                    eVar9 = eVar;
                                                                    str6 = "AppDataParser";
                                                                    if (z) {
                                                                        JSONObject jSONObject214 = jSONObject11.getJSONObject("ucPurposesData");
                                                                        p ucpHandler8 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                        ucpHandler8.l(jSONObject214);
                                                                        ucpHandler8.e();
                                                                    }
                                                                    new k(eVar9).a(jSONObject11);
                                                                    r9 = str5;
                                                                }
                                                            } else {
                                                                str25 = "OneTrust";
                                                                r9 = str5;
                                                                str6 = "AppDataParser";
                                                                str21 = str22;
                                                                str2 = str2;
                                                                str3 = str3;
                                                                str22 = str22;
                                                                str22 = str22;
                                                            }
                                                        } else {
                                                            str25 = "OneTrust";
                                                            r9 = str5;
                                                            str6 = "AppDataParser";
                                                            str21 = str22;
                                                            str2 = str2;
                                                            str3 = str3;
                                                            str22 = str22;
                                                            str22 = str22;
                                                        }
                                                        jSONObjectR = this.c.r();
                                                        jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                        if (jSONObjectOptJSONObject != null) {
                                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                        }
                                                        jSONObject8 = new JSONObject(str);
                                                        str7 = "domain";
                                                        if (jSONObject8.has(str7)) {
                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                            String strOptString9 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                            k0 k0Var111 = this.i;
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1118 = this.b;
                                                            k0Var111.getClass();
                                                            k0.e(eVar1118, strOptString9);
                                                            this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                        } else {
                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                        }
                                                        if (jSONObject8.has(str4)) {
                                                            zS = s(jSONObject8, z);
                                                            x(jSONObject8);
                                                            z2 = zS;
                                                            str8 = str22;
                                                        } else {
                                                            str8 = str22;
                                                            z2 = false;
                                                        }
                                                        strT = t();
                                                        cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                        cVarH.getClass();
                                                        if (strT != null) {
                                                            if (!strT.isEmpty()) {
                                                                cVarH.a = new JSONObject(strT);
                                                            }
                                                        }
                                                        str9 = str25;
                                                        v.a(this.b, "OTT_PC_DATA", strT);
                                                        if (z2) {
                                                            string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                            hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                            if (proxyDomainURLString.isEmpty()) {
                                                                r22 = r9;
                                                                oTResponse2 = oTResponse;
                                                                e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                                string2 = proxyDomainURLString;
                                                                r22 = r22;
                                                            } else {
                                                                r22 = r9;
                                                                oTResponse2 = oTResponse;
                                                                e0Var = oTCallback;
                                                            }
                                                            hVar.g(string2, e0Var, oTResponse2);
                                                            r23 = r22;
                                                        } else {
                                                            r23 = r9;
                                                        }
                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                            jSONObject3 = new JSONObject(str);
                                                            if (jSONObject3.has(str4)) {
                                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                if (jSONObject4.has("OTTData")) {
                                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                    if (jSONObject5 == null) {
                                                                        string3 = jSONObject5.toString();
                                                                    } else {
                                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                    }
                                                                    r5 = string3;
                                                                } else {
                                                                    r5 = 0;
                                                                }
                                                            } else {
                                                                r5 = r23;
                                                            }
                                                        } else {
                                                            r5 = r23;
                                                        }
                                                        bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                        bVarE.getClass();
                                                        if (r5 != 0) {
                                                            if (!r5.isEmpty()) {
                                                                bVarE.a = new JSONObject((String) r5);
                                                            }
                                                        }
                                                        v.a(this.b, "OT_OTT_DATA", r5);
                                                        A(strT, this.c.q());
                                                        c(str);
                                                        if (this.c.c.h()) {
                                                            OTLogger.c(str8, "setting vendors to object if empty");
                                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                                        }
                                                        j0.d(this.c, jSONObjectR);
                                                        if (z) {
                                                            context3 = this.a;
                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                            str12 = str23;
                                                            sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                            z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                            if (z7) {
                                                                jSONObject6 = jSONObjectR;
                                                                str10 = str8;
                                                                eVar5 = eVar4;
                                                                str11 = strT;
                                                                r12 = r23;
                                                                str13 = str2;
                                                                str14 = str3;
                                                                str15 = str22;
                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                r13 = r12;
                                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                    r13 = r12;
                                                                }
                                                            } else {
                                                                if (z7) {
                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                    ?? r111 = r23;
                                                                    str14 = str3;
                                                                    String string1118 = sharedPreferences2.getString(str14, r111);
                                                                    eVar5 = eVar4;
                                                                    str11 = strT;
                                                                    str13 = str2;
                                                                    jSONObject6 = jSONObjectR;
                                                                    str10 = str8;
                                                                    str15 = str22;
                                                                    OTLogger.a(str15, 3, str13 + string1118);
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string1118);
                                                                    r13 = r111;
                                                                } else {
                                                                    jSONObject6 = jSONObjectR;
                                                                    str10 = str8;
                                                                    eVar5 = eVar4;
                                                                    str11 = strT;
                                                                    r12 = r23;
                                                                    str13 = str2;
                                                                    str14 = str3;
                                                                    str15 = str22;
                                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    r13 = r12;
                                                                    if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                        r13 = r12;
                                                                    }
                                                                }
                                                            }
                                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                                            k0 k0Var112 = this.i;
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1119 = this.b;
                                                            k0Var112.getClass();
                                                            String string1119 = eVar1119.b().getString("OT_TEMPLATE_TYPE", r13);
                                                            zV = com.onetrust.otpublishers.headless.Internal.d.v(string1119);
                                                            r0 = string1119;
                                                            if (zV) {
                                                                r0 = r13;
                                                            }
                                                            if (k0.h(r0)) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = true;
                                                                if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                    string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                        z8 = Boolean.parseBoolean(string6);
                                                                    }
                                                                }
                                                                v(str, z8);
                                                                r10 = r13;
                                                            }
                                                            z8 = false;
                                                            v(str, z8);
                                                            r10 = r13;
                                                        } else {
                                                            jSONObject6 = jSONObjectR;
                                                            str10 = str8;
                                                            str11 = strT;
                                                            str12 = str23;
                                                            r10 = r23;
                                                            str13 = str2;
                                                            str14 = str3;
                                                            str15 = str22;
                                                            z3 = true;
                                                        }
                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11110 = this.b;
                                                        context2 = this.a;
                                                        sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                        if (z4) {
                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                z5 = false;
                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                z5 = false;
                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                            }
                                                        } else {
                                                            if (z4) {
                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                                String string11110 = sharedPreferences.getString(str14, r10);
                                                                OTLogger.a(str15, 3, str13 + string11110);
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11110);
                                                                z5 = false;
                                                            } else {
                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                    z5 = false;
                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    z5 = false;
                                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                                }
                                                            }
                                                        }
                                                        string4 = eVar11110.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                            j = 0;
                                                        } else {
                                                            j = Long.parseLong(string4);
                                                        }
                                                        if (j == 0) {
                                                            z6 = z3;
                                                        } else {
                                                            z6 = z5;
                                                        }
                                                        f(str, z6);
                                                        jSONObject7 = new JSONObject(str);
                                                        if (jSONObject7.has(str4)) {
                                                            new l(this.a).f(jSONObject7);
                                                        }
                                                        JSONObject jSONObject215 = jSONObject6;
                                                        r.d(this.c, jSONObject215);
                                                        SharedPreferences sharedPreferencesB9 = this.b.b();
                                                        boolean z110 = this.e;
                                                        JSONArray jSONArray15 = this.f;
                                                        JSONArray jSONArray16 = this.g;
                                                        this.i.getClass();
                                                        strOptString = jSONObject215.optString("IabType");
                                                        if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                            z3 = z5;
                                                        }
                                                        k0.c(sharedPreferencesB9, z110, jSONArray15, jSONArray16, z3);
                                                        k0 k0Var113 = this.i;
                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11111 = this.b;
                                                        k0Var113.getClass();
                                                        string5 = eVar11111.b().getString("OT_TEMPLATE_TYPE", r10);
                                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                            r11 = r10;
                                                        } else {
                                                            r11 = string5;
                                                        }
                                                        o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                        if (z) {
                                                            B(this.c.y());
                                                            z();
                                                        }
                                                        return z2;
                                                    }
                                                } catch (Exception e22) {
                                                    e = e22;
                                                    str19 = "OT_ACTIVE_PROFILE_ID";
                                                    str3 = str19;
                                                    i = 6;
                                                    str4 = "culture";
                                                    str5 = str24;
                                                    c0.a(e, new StringBuilder("error while parsing ott data "), i, str22);
                                                    jSONObject = new JSONObject();
                                                    jSONObjectR2 = this.c.r();
                                                    JSONObject jSONObjectM3 = this.c.m();
                                                    u("AlertNoticeText", jSONObject, jSONObjectR2);
                                                    u("AlertCloseText", jSONObject, jSONObjectR2);
                                                    u("AlertMoreInfoText", jSONObject, jSONObjectR2);
                                                    u("CookieSettingButtonText", jSONObject, jSONObjectR2);
                                                    u("AlertAllowCookiesText", jSONObject, jSONObjectR2);
                                                    u("BannerTitle", jSONObject, jSONObjectR2);
                                                    e("ForceConsent", jSONObject, jSONObjectR2);
                                                    u("BannerPosition", jSONObject, jSONObjectR2);
                                                    u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                                    e("showBannerCloseButton", jSONObject, jSONObjectR2);
                                                    u("AlertLayout", jSONObject, jSONObjectR2);
                                                    e("Flat", jSONObject, jSONObjectR2);
                                                    e("FloatingFlat", jSONObject, jSONObjectR2);
                                                    e("FloatingRoundedCorner", jSONObject, jSONObjectR2);
                                                    e("FloatingRoundedIcon", jSONObject, jSONObjectR2);
                                                    e("FloatingRounded", jSONObject, jSONObjectR2);
                                                    e("CenterRounded", jSONObject, jSONObjectR2);
                                                    u("BannerIABPartnersLink", jSONObject, jSONObjectR2);
                                                    u("BannerPurposeTitle", jSONObject, jSONObjectR2);
                                                    u("BannerPurposeDescription", jSONObject, jSONObjectR2);
                                                    u("BannerFeatureTitle", jSONObject, jSONObjectR2);
                                                    u("BannerFeatureDescription", jSONObject, jSONObjectR2);
                                                    u("BannerLink", jSONObject, jSONObjectR2);
                                                    u("BannerLinkText", jSONObject, jSONObjectR2);
                                                    e("BannerShowRejectAllButton", jSONObject, jSONObjectR2);
                                                    u("BannerRejectAllButtonText", jSONObject, jSONObjectR2);
                                                    e("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectR2);
                                                    u("BannerCustomCSS", jSONObject, jSONObjectM3);
                                                    u("BannerMPButtonColor", jSONObject, jSONObjectM3);
                                                    u("BannerMPButtonTextColor", jSONObject, jSONObjectM3);
                                                    u("TextColor", jSONObject, jSONObjectM3);
                                                    u("ButtonColor", jSONObject, jSONObjectM3);
                                                    u("ButtonTextColor", jSONObject, jSONObjectM3);
                                                    u("BackgroundColor", jSONObject, jSONObjectM3);
                                                    u("OptanonLogo", jSONObject, jSONObjectM3);
                                                    u("BannerLinksTextColor", jSONObject, jSONObjectM3);
                                                    e("ShowBannerAcceptButton", jSONObject, jSONObjectM3);
                                                    e("ShowBannerCookieSettings", jSONObject, jSONObjectM3);
                                                    m(jSONObject, jSONObjectR2);
                                                    u("BannerAdditionalDescription", jSONObject, jSONObjectR2);
                                                    u("BannerAdditionalDescPlacement", jSONObject, jSONObjectR2);
                                                    if (jSONObjectR2.has(str25)) {
                                                        jSONObject.put(str25, jSONObjectR2.getInt(str25));
                                                    }
                                                    if (jSONObjectR2.has("IABReconsentFrequencyDays")) {
                                                        jSONObject.put("IABReconsentFrequencyDays", jSONObjectR2.getInt("IABReconsentFrequencyDays"));
                                                    }
                                                    u("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectR2);
                                                    u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                                    u("BannerLogoAriaLabel", jSONObject, jSONObjectR2);
                                                    string = JSONObjectInstrumentation.toString(jSONObject);
                                                    this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                                    aVarG = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
                                                    aVarG.getClass();
                                                    str25 = "OneTrust";
                                                    if (string != null) {
                                                        if (!string.isEmpty()) {
                                                            aVarG.a = new JSONObject(string);
                                                        }
                                                    }
                                                    context = this.a;
                                                    jSONObject9 = new JSONObject(str);
                                                    if (jSONObject9.has(str4)) {
                                                        jSONObject10 = jSONObject9.getJSONObject(str4);
                                                        if (jSONObject10.has(str21)) {
                                                            jSONObject11 = jSONObject10.getJSONObject(str21);
                                                            j.b(context, jSONObject11);
                                                            str23 = str23;
                                                            str3 = null;
                                                            sharedPreferences3 = context.getSharedPreferences(str23.concat("OTT_DEFAULT_USER"), 0);
                                                            str5 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                            if (str5 != 0) {
                                                                if (str5 != 0) {
                                                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                str21 = str22;
                                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString(str21, Boolean.FALSE.toString()))) {
                                                                    str17 = str5;
                                                                    str3 = str3;
                                                                    String string26 = sharedPreferences3.getString(str3, str17);
                                                                    str23 = str23;
                                                                    str25 = "OneTrust";
                                                                    str18 = str2;
                                                                    str2 = str18;
                                                                    str22 = str22;
                                                                    str22 = str22;
                                                                    OTLogger.a(str22, 3, str18 + string26);
                                                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string26);
                                                                    hVar2 = null;
                                                                    str16 = str17;
                                                                }
                                                                z9 = true;
                                                                str5 = str16;
                                                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                                        boolean zOptBoolean5 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                            if (z9) {
                                                                                sharedPreferences3 = hVar2;
                                                                            }
                                                                        } else if (z9) {
                                                                            sharedPreferences3 = hVar2;
                                                                        }
                                                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean5).apply();
                                                                    }
                                                                }
                                                                if (jSONObject11.has("CustomJSON")) {
                                                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                    if (jSONObject12.has("OverrideTheme")) {
                                                                        String string27 = jSONObject12.getString("OverrideTheme");
                                                                        str6 = "AppDataParser";
                                                                        OTLogger.a(str6, 4, "Mobile data, override theme = " + string27);
                                                                        eVar9 = eVar;
                                                                        com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string27);
                                                                    } else {
                                                                        eVar9 = eVar;
                                                                        str6 = "AppDataParser";
                                                                    }
                                                                    if (z) {
                                                                        JSONObject jSONObject216 = jSONObject11.getJSONObject("ucPurposesData");
                                                                        p ucpHandler9 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                        ucpHandler9.l(jSONObject216);
                                                                        ucpHandler9.e();
                                                                    }
                                                                    new k(eVar9).a(jSONObject11);
                                                                    r9 = str5;
                                                                } else {
                                                                    eVar9 = eVar;
                                                                    str6 = "AppDataParser";
                                                                    if (z) {
                                                                        JSONObject jSONObject217 = jSONObject11.getJSONObject("ucPurposesData");
                                                                        p ucpHandler10 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                        ucpHandler10.l(jSONObject217);
                                                                        ucpHandler10.e();
                                                                    }
                                                                    new k(eVar9).a(jSONObject11);
                                                                    r9 = str5;
                                                                }
                                                            } else {
                                                                str21 = str22;
                                                            }
                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString(str21, Boolean.FALSE.toString()))) {
                                                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str3, str5));
                                                                aVar = null;
                                                                str16 = str5;
                                                                z9 = true;
                                                                str5 = str16;
                                                            } else {
                                                                aVar = null;
                                                                hVar2 = null;
                                                                z9 = false;
                                                                str5 = str5;
                                                            }
                                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                                            jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                                    boolean zOptBoolean6 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                        if (z9) {
                                                                            sharedPreferences3 = hVar2;
                                                                        }
                                                                    } else if (z9) {
                                                                        sharedPreferences3 = hVar2;
                                                                    }
                                                                    sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean6).apply();
                                                                }
                                                            }
                                                            if (jSONObject11.has("CustomJSON")) {
                                                                jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                if (jSONObject12.has("OverrideTheme")) {
                                                                    String string28 = jSONObject12.getString("OverrideTheme");
                                                                    str6 = "AppDataParser";
                                                                    OTLogger.a(str6, 4, "Mobile data, override theme = " + string28);
                                                                    eVar9 = eVar;
                                                                    com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string28);
                                                                } else {
                                                                    eVar9 = eVar;
                                                                    str6 = "AppDataParser";
                                                                }
                                                                if (z) {
                                                                    JSONObject jSONObject218 = jSONObject11.getJSONObject("ucPurposesData");
                                                                    p ucpHandler11 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                    ucpHandler11.l(jSONObject218);
                                                                    ucpHandler11.e();
                                                                }
                                                                new k(eVar9).a(jSONObject11);
                                                                r9 = str5;
                                                            } else {
                                                                eVar9 = eVar;
                                                                str6 = "AppDataParser";
                                                                if (z) {
                                                                    JSONObject jSONObject219 = jSONObject11.getJSONObject("ucPurposesData");
                                                                    p ucpHandler12 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                    ucpHandler12.l(jSONObject219);
                                                                    ucpHandler12.e();
                                                                }
                                                                new k(eVar9).a(jSONObject11);
                                                                r9 = str5;
                                                            }
                                                        } else {
                                                            str25 = "OneTrust";
                                                            r9 = str5;
                                                            str6 = "AppDataParser";
                                                            str21 = str22;
                                                            str2 = str2;
                                                            str3 = str3;
                                                            str22 = str22;
                                                            str22 = str22;
                                                        }
                                                    } else {
                                                        str25 = "OneTrust";
                                                        r9 = str5;
                                                        str6 = "AppDataParser";
                                                        str21 = str22;
                                                        str2 = str2;
                                                        str3 = str3;
                                                        str22 = str22;
                                                        str22 = str22;
                                                    }
                                                    jSONObjectR = this.c.r();
                                                    jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                                    if (jSONObjectOptJSONObject != null) {
                                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                    }
                                                    jSONObject8 = new JSONObject(str);
                                                    str7 = "domain";
                                                    if (jSONObject8.has(str7)) {
                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                        String strOptString10 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                                        k0 k0Var114 = this.i;
                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11112 = this.b;
                                                        k0Var114.getClass();
                                                        k0.e(eVar11112, strOptString10);
                                                        this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                                    } else {
                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                    }
                                                    if (jSONObject8.has(str4)) {
                                                        zS = s(jSONObject8, z);
                                                        x(jSONObject8);
                                                        z2 = zS;
                                                        str8 = str22;
                                                    } else {
                                                        str8 = str22;
                                                        z2 = false;
                                                    }
                                                    strT = t();
                                                    cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                                    cVarH.getClass();
                                                    if (strT != null) {
                                                        if (!strT.isEmpty()) {
                                                            cVarH.a = new JSONObject(strT);
                                                        }
                                                    }
                                                    str9 = str25;
                                                    v.a(this.b, "OTT_PC_DATA", strT);
                                                    if (z2) {
                                                        string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                        hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                        if (proxyDomainURLString.isEmpty()) {
                                                            r22 = r9;
                                                            oTResponse2 = oTResponse;
                                                            e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                            string2 = proxyDomainURLString;
                                                            r22 = r22;
                                                        } else {
                                                            r22 = r9;
                                                            oTResponse2 = oTResponse;
                                                            e0Var = oTCallback;
                                                        }
                                                        hVar.g(string2, e0Var, oTResponse2);
                                                        r23 = r22;
                                                    } else {
                                                        r23 = r9;
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                                        jSONObject3 = new JSONObject(str);
                                                        if (jSONObject3.has(str4)) {
                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                            if (jSONObject4.has("OTTData")) {
                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                if (jSONObject5 == null) {
                                                                    string3 = jSONObject5.toString();
                                                                } else {
                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                }
                                                                r5 = string3;
                                                            } else {
                                                                r5 = 0;
                                                            }
                                                        } else {
                                                            r5 = r23;
                                                        }
                                                    } else {
                                                        r5 = r23;
                                                    }
                                                    bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                                    bVarE.getClass();
                                                    if (r5 != 0) {
                                                        if (!r5.isEmpty()) {
                                                            bVarE.a = new JSONObject((String) r5);
                                                        }
                                                    }
                                                    v.a(this.b, "OT_OTT_DATA", r5);
                                                    A(strT, this.c.q());
                                                    c(str);
                                                    if (this.c.c.h()) {
                                                        OTLogger.c(str8, "setting vendors to object if empty");
                                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                                    }
                                                    j0.d(this.c, jSONObjectR);
                                                    if (z) {
                                                        context3 = this.a;
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                        str12 = str23;
                                                        sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                                        z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                        if (z7) {
                                                            jSONObject6 = jSONObjectR;
                                                            str10 = str8;
                                                            eVar5 = eVar4;
                                                            str11 = strT;
                                                            r12 = r23;
                                                            str13 = str2;
                                                            str14 = str3;
                                                            str15 = str22;
                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            r13 = r12;
                                                            if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                r13 = r12;
                                                            }
                                                        } else {
                                                            if (z7) {
                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                                ?? r112 = r23;
                                                                str14 = str3;
                                                                String string11111 = sharedPreferences2.getString(str14, r112);
                                                                eVar5 = eVar4;
                                                                str11 = strT;
                                                                str13 = str2;
                                                                jSONObject6 = jSONObjectR;
                                                                str10 = str8;
                                                                str15 = str22;
                                                                OTLogger.a(str15, 3, str13 + string11111);
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string11111);
                                                                r13 = r112;
                                                            } else {
                                                                jSONObject6 = jSONObjectR;
                                                                str10 = str8;
                                                                eVar5 = eVar4;
                                                                str11 = strT;
                                                                r12 = r23;
                                                                str13 = str2;
                                                                str14 = str3;
                                                                str15 = str22;
                                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                r13 = r12;
                                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                                    r13 = r12;
                                                                }
                                                            }
                                                        }
                                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                                        k0 k0Var115 = this.i;
                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11113 = this.b;
                                                        k0Var115.getClass();
                                                        String string11112 = eVar11113.b().getString("OT_TEMPLATE_TYPE", r13);
                                                        zV = com.onetrust.otpublishers.headless.Internal.d.v(string11112);
                                                        r0 = string11112;
                                                        if (zV) {
                                                            r0 = r13;
                                                        }
                                                        if (k0.h(r0)) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = true;
                                                            if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                                string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                                    z8 = Boolean.parseBoolean(string6);
                                                                }
                                                            }
                                                            v(str, z8);
                                                            r10 = r13;
                                                        }
                                                        z8 = false;
                                                        v(str, z8);
                                                        r10 = r13;
                                                    } else {
                                                        jSONObject6 = jSONObjectR;
                                                        str10 = str8;
                                                        str11 = strT;
                                                        str12 = str23;
                                                        r10 = r23;
                                                        str13 = str2;
                                                        str14 = str3;
                                                        str15 = str22;
                                                        z3 = true;
                                                    }
                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11114 = this.b;
                                                    context2 = this.a;
                                                    sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                    z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                    if (z4) {
                                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                            z5 = false;
                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            z5 = false;
                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                        }
                                                    } else {
                                                        if (z4) {
                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                            String string11113 = sharedPreferences.getString(str14, r10);
                                                            OTLogger.a(str15, 3, str13 + string11113);
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11113);
                                                            z5 = false;
                                                        } else {
                                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                                z5 = false;
                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                z5 = false;
                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                            }
                                                        }
                                                    }
                                                    string4 = eVar11114.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                                        j = 0;
                                                    } else {
                                                        j = Long.parseLong(string4);
                                                    }
                                                    if (j == 0) {
                                                        z6 = z3;
                                                    } else {
                                                        z6 = z5;
                                                    }
                                                    f(str, z6);
                                                    jSONObject7 = new JSONObject(str);
                                                    if (jSONObject7.has(str4)) {
                                                        new l(this.a).f(jSONObject7);
                                                    }
                                                    JSONObject jSONObject2110 = jSONObject6;
                                                    r.d(this.c, jSONObject2110);
                                                    SharedPreferences sharedPreferencesB10 = this.b.b();
                                                    boolean z111 = this.e;
                                                    JSONArray jSONArray17 = this.f;
                                                    JSONArray jSONArray18 = this.g;
                                                    this.i.getClass();
                                                    strOptString = jSONObject2110.optString("IabType");
                                                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                        z3 = z5;
                                                    }
                                                    k0.c(sharedPreferencesB10, z111, jSONArray17, jSONArray18, z3);
                                                    k0 k0Var116 = this.i;
                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11115 = this.b;
                                                    k0Var116.getClass();
                                                    string5 = eVar11115.b().getString("OT_TEMPLATE_TYPE", r10);
                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                                        r11 = r10;
                                                    } else {
                                                        r11 = string5;
                                                    }
                                                    o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                                    if (z) {
                                                        B(this.c.y());
                                                        z();
                                                    }
                                                    return z2;
                                                }
                                            } else {
                                                j0Var2 = j0Var;
                                                str19 = "OT_ACTIVE_PROFILE_ID";
                                            }
                                            Context context5 = this.a;
                                            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = this.c;
                                            k0 k0Var20 = this.i;
                                            if (jSONObject13.has("culture") || !jSONObject13.getJSONObject("culture").has("DomainData")) {
                                                jSONObject17 = new JSONObject();
                                            } else {
                                                jSONObject17 = jSONObject13.getJSONObject("culture").getJSONObject("DomainData");
                                            }
                                            k0Var20.getClass();
                                            strOptString2 = jSONObject17.optString("IabType");
                                            if (!"IAB2".equalsIgnoreCase(strOptString2) || "IAB2V2".equalsIgnoreCase(strOptString2)) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            eVar = eVar;
                                            str20 = "DomainData";
                                            str22 = str22;
                                            str22 = str22;
                                            str2 = str2;
                                            str3 = str19;
                                            str22 = "OT_ENABLE_MULTI_PROFILE";
                                            str21 = "MobileData";
                                            str5 = "";
                                            i = 6;
                                            str4 = "culture";
                                            z = z;
                                            try {
                                                j0Var2.a(sharedPreferencesB, jSONObject13, context5, gVar, z10, z);
                                                if (jSONObject13.has("status")) {
                                                    jSONObject19 = jSONObject13.getJSONObject("status");
                                                    SharedPreferences.Editor editorEdit4 = sharedPreferencesB.edit();
                                                    if (jSONObject19 == null) {
                                                        string13 = jSONObject19.toString();
                                                    } else {
                                                        string13 = JSONObjectInstrumentation.toString(jSONObject19);
                                                    }
                                                    editorEdit4.putString("OT_API_FETCH_STATUS_DATA", string13).apply();
                                                }
                                                if (z && jSONObject13.has("profile")) {
                                                    jSONObject18 = jSONObject13.getJSONObject("profile");
                                                    SharedPreferences.Editor editorEdit5 = sharedPreferencesB.edit();
                                                    if (jSONObject18 == null) {
                                                        string12 = jSONObject18.toString();
                                                    } else {
                                                        string12 = JSONObjectInstrumentation.toString(jSONObject18);
                                                    }
                                                    editorEdit5.putString("OT_PROFILE_DATA", string12).apply();
                                                }
                                            } catch (Exception e23) {
                                                e = e23;
                                                str5 = str5;
                                                c0.a(e, new StringBuilder("error while parsing ott data "), i, str22);
                                            }
                                        } else {
                                            z = z;
                                            str3 = "OT_ACTIVE_PROFILE_ID";
                                            eVar = eVar;
                                            str20 = "DomainData";
                                            str22 = str22;
                                            str22 = str22;
                                            str2 = str2;
                                            str22 = "OT_ENABLE_MULTI_PROFILE";
                                            str21 = "MobileData";
                                            i = 6;
                                            str5 = "";
                                            str4 = "culture";
                                        }
                                        jSONObject = new JSONObject();
                                        jSONObjectR2 = this.c.r();
                                        JSONObject jSONObjectM4 = this.c.m();
                                        u("AlertNoticeText", jSONObject, jSONObjectR2);
                                        u("AlertCloseText", jSONObject, jSONObjectR2);
                                        u("AlertMoreInfoText", jSONObject, jSONObjectR2);
                                        u("CookieSettingButtonText", jSONObject, jSONObjectR2);
                                        u("AlertAllowCookiesText", jSONObject, jSONObjectR2);
                                        u("BannerTitle", jSONObject, jSONObjectR2);
                                        e("ForceConsent", jSONObject, jSONObjectR2);
                                        u("BannerPosition", jSONObject, jSONObjectR2);
                                        u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                        e("showBannerCloseButton", jSONObject, jSONObjectR2);
                                        u("AlertLayout", jSONObject, jSONObjectR2);
                                        e("Flat", jSONObject, jSONObjectR2);
                                        e("FloatingFlat", jSONObject, jSONObjectR2);
                                        e("FloatingRoundedCorner", jSONObject, jSONObjectR2);
                                        e("FloatingRoundedIcon", jSONObject, jSONObjectR2);
                                        e("FloatingRounded", jSONObject, jSONObjectR2);
                                        e("CenterRounded", jSONObject, jSONObjectR2);
                                        u("BannerIABPartnersLink", jSONObject, jSONObjectR2);
                                        u("BannerPurposeTitle", jSONObject, jSONObjectR2);
                                        u("BannerPurposeDescription", jSONObject, jSONObjectR2);
                                        u("BannerFeatureTitle", jSONObject, jSONObjectR2);
                                        u("BannerFeatureDescription", jSONObject, jSONObjectR2);
                                        u("BannerLink", jSONObject, jSONObjectR2);
                                        u("BannerLinkText", jSONObject, jSONObjectR2);
                                        e("BannerShowRejectAllButton", jSONObject, jSONObjectR2);
                                        u("BannerRejectAllButtonText", jSONObject, jSONObjectR2);
                                        e("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectR2);
                                        u("BannerCustomCSS", jSONObject, jSONObjectM4);
                                        u("BannerMPButtonColor", jSONObject, jSONObjectM4);
                                        u("BannerMPButtonTextColor", jSONObject, jSONObjectM4);
                                        u("TextColor", jSONObject, jSONObjectM4);
                                        u("ButtonColor", jSONObject, jSONObjectM4);
                                        u("ButtonTextColor", jSONObject, jSONObjectM4);
                                        u("BackgroundColor", jSONObject, jSONObjectM4);
                                        u("OptanonLogo", jSONObject, jSONObjectM4);
                                        u("BannerLinksTextColor", jSONObject, jSONObjectM4);
                                        e("ShowBannerAcceptButton", jSONObject, jSONObjectM4);
                                        e("ShowBannerCookieSettings", jSONObject, jSONObjectM4);
                                        m(jSONObject, jSONObjectR2);
                                        u("BannerAdditionalDescription", jSONObject, jSONObjectR2);
                                        u("BannerAdditionalDescPlacement", jSONObject, jSONObjectR2);
                                        if (jSONObjectR2.has(str25)) {
                                            jSONObject.put(str25, jSONObjectR2.getInt(str25));
                                        }
                                        if (jSONObjectR2.has("IABReconsentFrequencyDays")) {
                                            jSONObject.put("IABReconsentFrequencyDays", jSONObjectR2.getInt("IABReconsentFrequencyDays"));
                                        }
                                        u("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectR2);
                                        u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                        u("BannerLogoAriaLabel", jSONObject, jSONObjectR2);
                                        string = JSONObjectInstrumentation.toString(jSONObject);
                                        this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                        aVarG = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
                                        aVarG.getClass();
                                        str25 = "OneTrust";
                                        if (string != null) {
                                            if (!string.isEmpty()) {
                                                aVarG.a = new JSONObject(string);
                                            }
                                        }
                                        context = this.a;
                                        jSONObject9 = new JSONObject(str);
                                        if (jSONObject9.has(str4)) {
                                            jSONObject10 = jSONObject9.getJSONObject(str4);
                                            if (jSONObject10.has(str21)) {
                                                jSONObject11 = jSONObject10.getJSONObject(str21);
                                                j.b(context, jSONObject11);
                                                str23 = str23;
                                                str3 = null;
                                                sharedPreferences3 = context.getSharedPreferences(str23.concat("OTT_DEFAULT_USER"), 0);
                                                str5 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                if (str5 != 0) {
                                                    if (str5 != 0) {
                                                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    str21 = str22;
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString(str21, Boolean.FALSE.toString()))) {
                                                        str17 = str5;
                                                        str3 = str3;
                                                        String string29 = sharedPreferences3.getString(str3, str17);
                                                        str23 = str23;
                                                        str25 = "OneTrust";
                                                        str18 = str2;
                                                        str2 = str18;
                                                        str22 = str22;
                                                        str22 = str22;
                                                        OTLogger.a(str22, 3, str18 + string29);
                                                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string29);
                                                        hVar2 = null;
                                                        str16 = str17;
                                                    }
                                                    z9 = true;
                                                    str5 = str16;
                                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                            boolean zOptBoolean7 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                            if (!com.onetrust.otpublishers.headless.cmp.h.a && z9) {
                                                                sharedPreferences3 = aVar;
                                                            } else if (z9) {
                                                                sharedPreferences3 = hVar2;
                                                            }
                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean7).apply();
                                                        }
                                                    }
                                                    if (jSONObject11.has("CustomJSON")) {
                                                        jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                        if (jSONObject12.has("OverrideTheme")) {
                                                            String string210 = jSONObject12.getString("OverrideTheme");
                                                            str6 = "AppDataParser";
                                                            OTLogger.a(str6, 4, "Mobile data, override theme = " + string210);
                                                            eVar9 = eVar;
                                                            com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string210);
                                                        } else {
                                                            eVar9 = eVar;
                                                            str6 = "AppDataParser";
                                                        }
                                                        if (z) {
                                                            JSONObject jSONObject2111 = jSONObject11.getJSONObject("ucPurposesData");
                                                            p ucpHandler13 = oTPublishersHeadlessSDK.getUcpHandler();
                                                            ucpHandler13.l(jSONObject2111);
                                                            ucpHandler13.e();
                                                        }
                                                        new k(eVar9).a(jSONObject11);
                                                        r9 = str5;
                                                    } else {
                                                        eVar9 = eVar;
                                                        str6 = "AppDataParser";
                                                        if (z) {
                                                            JSONObject jSONObject2112 = jSONObject11.getJSONObject("ucPurposesData");
                                                            p ucpHandler14 = oTPublishersHeadlessSDK.getUcpHandler();
                                                            ucpHandler14.l(jSONObject2112);
                                                            ucpHandler14.e();
                                                        }
                                                        new k(eVar9).a(jSONObject11);
                                                        r9 = str5;
                                                    }
                                                } else {
                                                    str21 = str22;
                                                }
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString(str21, Boolean.FALSE.toString()))) {
                                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str3, str5));
                                                    aVar = null;
                                                    str16 = str5;
                                                    z9 = true;
                                                    str5 = str16;
                                                } else {
                                                    aVar = null;
                                                    hVar2 = null;
                                                    z9 = false;
                                                    str5 = str5;
                                                }
                                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                        boolean zOptBoolean8 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                            if (z9) {
                                                                sharedPreferences3 = hVar2;
                                                            }
                                                        } else if (z9) {
                                                            sharedPreferences3 = hVar2;
                                                        }
                                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean8).apply();
                                                    }
                                                }
                                                if (jSONObject11.has("CustomJSON")) {
                                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                    if (jSONObject12.has("OverrideTheme")) {
                                                        String string211 = jSONObject12.getString("OverrideTheme");
                                                        str6 = "AppDataParser";
                                                        OTLogger.a(str6, 4, "Mobile data, override theme = " + string211);
                                                        eVar9 = eVar;
                                                        com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string211);
                                                    } else {
                                                        eVar9 = eVar;
                                                        str6 = "AppDataParser";
                                                    }
                                                    if (z) {
                                                        JSONObject jSONObject2113 = jSONObject11.getJSONObject("ucPurposesData");
                                                        p ucpHandler15 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler15.l(jSONObject2113);
                                                        ucpHandler15.e();
                                                    }
                                                    new k(eVar9).a(jSONObject11);
                                                    r9 = str5;
                                                } else {
                                                    eVar9 = eVar;
                                                    str6 = "AppDataParser";
                                                    if (z) {
                                                        JSONObject jSONObject2114 = jSONObject11.getJSONObject("ucPurposesData");
                                                        p ucpHandler16 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler16.l(jSONObject2114);
                                                        ucpHandler16.e();
                                                    }
                                                    new k(eVar9).a(jSONObject11);
                                                    r9 = str5;
                                                }
                                            } else {
                                                str25 = "OneTrust";
                                                r9 = str5;
                                                str6 = "AppDataParser";
                                                str21 = str22;
                                                str2 = str2;
                                                str3 = str3;
                                                str22 = str22;
                                                str22 = str22;
                                            }
                                        } else {
                                            str25 = "OneTrust";
                                            r9 = str5;
                                            str6 = "AppDataParser";
                                            str21 = str22;
                                            str2 = str2;
                                            str3 = str3;
                                            str22 = str22;
                                            str22 = str22;
                                        }
                                        jSONObjectR = this.c.r();
                                        jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("PAllowLI")) {
                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                        }
                                        jSONObject8 = new JSONObject(str);
                                        str7 = "domain";
                                        if (jSONObject8.has(str7)) {
                                            jSONObject2 = jSONObjectOptJSONObject;
                                            String strOptString11 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                            k0 k0Var117 = this.i;
                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11116 = this.b;
                                            k0Var117.getClass();
                                            k0.e(eVar11116, strOptString11);
                                            this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                        } else {
                                            jSONObject2 = jSONObjectOptJSONObject;
                                        }
                                        if (jSONObject8.has(str4)) {
                                            zS = s(jSONObject8, z);
                                            x(jSONObject8);
                                            z2 = zS;
                                            str8 = str22;
                                        } else {
                                            str8 = str22;
                                            z2 = false;
                                        }
                                        strT = t();
                                        cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                        cVarH.getClass();
                                        if (strT != null) {
                                            if (!strT.isEmpty()) {
                                                cVarH.a = new JSONObject(strT);
                                            }
                                        }
                                        str9 = str25;
                                        v.a(this.b, "OTT_PC_DATA", strT);
                                        if (z2) {
                                            string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                            hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                            if (proxyDomainURLString.isEmpty()) {
                                                r22 = r9;
                                                oTResponse2 = oTResponse;
                                                e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                                string2 = proxyDomainURLString;
                                                r22 = r22;
                                            } else {
                                                r22 = r9;
                                                oTResponse2 = oTResponse;
                                                e0Var = oTCallback;
                                            }
                                            hVar.g(string2, e0Var, oTResponse2);
                                            r23 = r22;
                                        } else {
                                            r23 = r9;
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                            jSONObject3 = new JSONObject(str);
                                            if (jSONObject3.has(str4)) {
                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                if (jSONObject4.has("OTTData")) {
                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                    if (jSONObject5 == null) {
                                                        string3 = jSONObject5.toString();
                                                    } else {
                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                    }
                                                    r5 = string3;
                                                } else {
                                                    r5 = 0;
                                                }
                                            } else {
                                                r5 = r23;
                                            }
                                        } else {
                                            r5 = r23;
                                        }
                                        bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                        bVarE.getClass();
                                        if (r5 != 0) {
                                            if (!r5.isEmpty()) {
                                                bVarE.a = new JSONObject((String) r5);
                                            }
                                        }
                                        v.a(this.b, "OT_OTT_DATA", r5);
                                        A(strT, this.c.q());
                                        c(str);
                                        if (this.c.c.h()) {
                                            OTLogger.c(str8, "setting vendors to object if empty");
                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                        }
                                        j0.d(this.c, jSONObjectR);
                                        if (z) {
                                            context3 = this.a;
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                            str12 = str23;
                                            sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                            z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                            if (z7) {
                                                jSONObject6 = jSONObjectR;
                                                str10 = str8;
                                                eVar5 = eVar4;
                                                str11 = strT;
                                                r12 = r23;
                                                str13 = str2;
                                                str14 = str3;
                                                str15 = str22;
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                }
                                                r13 = r12;
                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                    r13 = r12;
                                                }
                                            } else {
                                                if (z7) {
                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                    ?? r113 = r23;
                                                    str14 = str3;
                                                    String string11114 = sharedPreferences2.getString(str14, r113);
                                                    eVar5 = eVar4;
                                                    str11 = strT;
                                                    str13 = str2;
                                                    jSONObject6 = jSONObjectR;
                                                    str10 = str8;
                                                    str15 = str22;
                                                    OTLogger.a(str15, 3, str13 + string11114);
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string11114);
                                                    r13 = r113;
                                                } else {
                                                    jSONObject6 = jSONObjectR;
                                                    str10 = str8;
                                                    eVar5 = eVar4;
                                                    str11 = strT;
                                                    r12 = r23;
                                                    str13 = str2;
                                                    str14 = str3;
                                                    str15 = str22;
                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    r13 = r12;
                                                    if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                        r13 = r12;
                                                    }
                                                }
                                            }
                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                            k0 k0Var118 = this.i;
                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11117 = this.b;
                                            k0Var118.getClass();
                                            String string11115 = eVar11117.b().getString("OT_TEMPLATE_TYPE", r13);
                                            zV = com.onetrust.otpublishers.headless.Internal.d.v(string11115);
                                            r0 = string11115;
                                            if (zV) {
                                                r0 = r13;
                                            }
                                            if (k0.h(r0)) {
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                                if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                    string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                        z8 = Boolean.parseBoolean(string6);
                                                    }
                                                }
                                                v(str, z8);
                                                r10 = r13;
                                            }
                                            z8 = false;
                                            v(str, z8);
                                            r10 = r13;
                                        } else {
                                            jSONObject6 = jSONObjectR;
                                            str10 = str8;
                                            str11 = strT;
                                            str12 = str23;
                                            r10 = r23;
                                            str13 = str2;
                                            str14 = str3;
                                            str15 = str22;
                                            z3 = true;
                                        }
                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11118 = this.b;
                                        context2 = this.a;
                                        sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                        if (z4) {
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                z5 = false;
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                z5 = false;
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                            }
                                        } else {
                                            if (z4) {
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                                String string11116 = sharedPreferences.getString(str14, r10);
                                                OTLogger.a(str15, 3, str13 + string11116);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11116);
                                                z5 = false;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    z5 = false;
                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    z5 = false;
                                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                                }
                                            }
                                        }
                                        string4 = eVar11118.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                            j = 0;
                                        } else {
                                            j = Long.parseLong(string4);
                                        }
                                        if (j == 0) {
                                            z6 = z3;
                                        } else {
                                            z6 = z5;
                                        }
                                        f(str, z6);
                                        jSONObject7 = new JSONObject(str);
                                        if (jSONObject7.has(str4) && jSONObject7.getJSONObject(str4).has(str20)) {
                                            new l(this.a).f(jSONObject7);
                                        }
                                        JSONObject jSONObject2115 = jSONObject6;
                                        r.d(this.c, jSONObject2115);
                                        SharedPreferences sharedPreferencesB11 = this.b.b();
                                        boolean z112 = this.e;
                                        JSONArray jSONArray19 = this.f;
                                        JSONArray jSONArray110 = this.g;
                                        this.i.getClass();
                                        strOptString = jSONObject2115.optString("IabType");
                                        if (!"IAB2".equalsIgnoreCase(strOptString) && !"IAB2V2".equalsIgnoreCase(strOptString)) {
                                            z3 = z5;
                                        }
                                        k0.c(sharedPreferencesB11, z112, jSONArray19, jSONArray110, z3);
                                        k0 k0Var119 = this.i;
                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11119 = this.b;
                                        k0Var119.getClass();
                                        string5 = eVar11119.b().getString("OT_TEMPLATE_TYPE", r10);
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                            r11 = r10;
                                        } else {
                                            r11 = string5;
                                        }
                                        o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                        if (z) {
                                            B(this.c.y());
                                            z();
                                        }
                                        return z2;
                                    }
                                    str22 = "OTData";
                                    str2 = "activeprofileId = ";
                                    if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z11 = true;
                                    } else {
                                        aVar2 = null;
                                        z11 = false;
                                        hVar3 = null;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                        if (z11) {
                                            sharedPreferences4 = hVar3;
                                        }
                                    } else if (z11) {
                                        sharedPreferences4 = hVar3;
                                    }
                                    if (sharedPreferences4.contains("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS")) {
                                    }
                                    if (sharedPreferences4.contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS")) {
                                    }
                                    eVar = this.b;
                                    sharedPreferencesB = eVar.b();
                                    j0Var = new j0(this.b);
                                    if (str != null) {
                                        jSONObject13 = new JSONObject(str);
                                        if (jSONObject13.has("culture")) {
                                            j0.f("parsing and saving OTT data", "");
                                            jSONObject14 = jSONObject13.getJSONObject("culture");
                                            SharedPreferences.Editor editorEdit6 = sharedPreferencesB.edit();
                                            j0Var2 = j0Var;
                                            if (jSONObject14 == null) {
                                                string7 = jSONObject14.toString();
                                            } else {
                                                string7 = JSONObjectInstrumentation.toString(jSONObject14);
                                            }
                                            str19 = "OT_ACTIVE_PROFILE_ID";
                                            editorEdit6.putString("OT_CULTURE_DATA", string7).apply();
                                            j0.b(sharedPreferencesB, jSONObject14, this.d);
                                            if (jSONObject14.has("CommonData")) {
                                                jSONObject16 = jSONObject14.getJSONObject("CommonData");
                                                SharedPreferences.Editor editorEdit7 = sharedPreferencesB.edit();
                                                if (jSONObject16 == null) {
                                                    string10 = jSONObject16.toString();
                                                } else {
                                                    string10 = JSONObjectInstrumentation.toString(jSONObject16);
                                                }
                                                editorEdit7.putString("OTT_CULTURE_COMMON_DATA", string10).apply();
                                                if (jSONObject16 == null) {
                                                    string11 = jSONObject16.toString();
                                                } else {
                                                    string11 = JSONObjectInstrumentation.toString(jSONObject16);
                                                }
                                                j0.f("common data : ", string11);
                                            }
                                            if (jSONObject14.has("MobileData")) {
                                                jSONObject15 = jSONObject14.getJSONObject("MobileData");
                                                SharedPreferences.Editor editorEdit8 = sharedPreferencesB.edit();
                                                if (jSONObject15 == null) {
                                                    string8 = jSONObject15.toString();
                                                } else {
                                                    string8 = JSONObjectInstrumentation.toString(jSONObject15);
                                                }
                                                editorEdit8.putString("OT_MOBILE_DATA", string8).apply();
                                                if (jSONObject15 == null) {
                                                    string9 = jSONObject15.toString();
                                                } else {
                                                    string9 = JSONObjectInstrumentation.toString(jSONObject15);
                                                }
                                                j0.f("mobile data json : ", string9);
                                            }
                                        } else {
                                            j0Var2 = j0Var;
                                            str19 = "OT_ACTIVE_PROFILE_ID";
                                        }
                                        Context context6 = this.a;
                                        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = this.c;
                                        k0 k0Var21 = this.i;
                                        if (jSONObject13.has("culture")) {
                                            jSONObject17 = new JSONObject();
                                        } else {
                                            jSONObject17 = new JSONObject();
                                        }
                                        k0Var21.getClass();
                                        strOptString2 = jSONObject17.optString("IabType");
                                        if ("IAB2".equalsIgnoreCase(strOptString2)) {
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                        }
                                        eVar = eVar;
                                        str20 = "DomainData";
                                        str22 = str22;
                                        str22 = str22;
                                        str2 = str2;
                                        str3 = str19;
                                        str22 = "OT_ENABLE_MULTI_PROFILE";
                                        str21 = "MobileData";
                                        str5 = "";
                                        i = 6;
                                        str4 = "culture";
                                        z = z;
                                        j0Var2.a(sharedPreferencesB, jSONObject13, context6, gVar2, z10, z);
                                        if (jSONObject13.has("status")) {
                                            jSONObject19 = jSONObject13.getJSONObject("status");
                                            SharedPreferences.Editor editorEdit9 = sharedPreferencesB.edit();
                                            if (jSONObject19 == null) {
                                                string13 = jSONObject19.toString();
                                            } else {
                                                string13 = JSONObjectInstrumentation.toString(jSONObject19);
                                            }
                                            editorEdit9.putString("OT_API_FETCH_STATUS_DATA", string13).apply();
                                        }
                                        if (z) {
                                            jSONObject18 = jSONObject13.getJSONObject("profile");
                                            SharedPreferences.Editor editorEdit10 = sharedPreferencesB.edit();
                                            if (jSONObject18 == null) {
                                                string12 = jSONObject18.toString();
                                            } else {
                                                string12 = JSONObjectInstrumentation.toString(jSONObject18);
                                            }
                                            editorEdit10.putString("OT_PROFILE_DATA", string12).apply();
                                        }
                                    } else {
                                        z = z;
                                        str3 = "OT_ACTIVE_PROFILE_ID";
                                        eVar = eVar;
                                        str20 = "DomainData";
                                        str22 = str22;
                                        str22 = str22;
                                        str2 = str2;
                                        str22 = "OT_ENABLE_MULTI_PROFILE";
                                        str21 = "MobileData";
                                        i = 6;
                                        str5 = "";
                                        str4 = "culture";
                                    }
                                    jSONObject = new JSONObject();
                                    jSONObjectR2 = this.c.r();
                                    JSONObject jSONObjectM5 = this.c.m();
                                    u("AlertNoticeText", jSONObject, jSONObjectR2);
                                    u("AlertCloseText", jSONObject, jSONObjectR2);
                                    u("AlertMoreInfoText", jSONObject, jSONObjectR2);
                                    u("CookieSettingButtonText", jSONObject, jSONObjectR2);
                                    u("AlertAllowCookiesText", jSONObject, jSONObjectR2);
                                    u("BannerTitle", jSONObject, jSONObjectR2);
                                    e("ForceConsent", jSONObject, jSONObjectR2);
                                    u("BannerPosition", jSONObject, jSONObjectR2);
                                    u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                    e("showBannerCloseButton", jSONObject, jSONObjectR2);
                                    u("AlertLayout", jSONObject, jSONObjectR2);
                                    e("Flat", jSONObject, jSONObjectR2);
                                    e("FloatingFlat", jSONObject, jSONObjectR2);
                                    e("FloatingRoundedCorner", jSONObject, jSONObjectR2);
                                    e("FloatingRoundedIcon", jSONObject, jSONObjectR2);
                                    e("FloatingRounded", jSONObject, jSONObjectR2);
                                    e("CenterRounded", jSONObject, jSONObjectR2);
                                    u("BannerIABPartnersLink", jSONObject, jSONObjectR2);
                                    u("BannerPurposeTitle", jSONObject, jSONObjectR2);
                                    u("BannerPurposeDescription", jSONObject, jSONObjectR2);
                                    u("BannerFeatureTitle", jSONObject, jSONObjectR2);
                                    u("BannerFeatureDescription", jSONObject, jSONObjectR2);
                                    u("BannerLink", jSONObject, jSONObjectR2);
                                    u("BannerLinkText", jSONObject, jSONObjectR2);
                                    e("BannerShowRejectAllButton", jSONObject, jSONObjectR2);
                                    u("BannerRejectAllButtonText", jSONObject, jSONObjectR2);
                                    e("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectR2);
                                    u("BannerCustomCSS", jSONObject, jSONObjectM5);
                                    u("BannerMPButtonColor", jSONObject, jSONObjectM5);
                                    u("BannerMPButtonTextColor", jSONObject, jSONObjectM5);
                                    u("TextColor", jSONObject, jSONObjectM5);
                                    u("ButtonColor", jSONObject, jSONObjectM5);
                                    u("ButtonTextColor", jSONObject, jSONObjectM5);
                                    u("BackgroundColor", jSONObject, jSONObjectM5);
                                    u("OptanonLogo", jSONObject, jSONObjectM5);
                                    u("BannerLinksTextColor", jSONObject, jSONObjectM5);
                                    e("ShowBannerAcceptButton", jSONObject, jSONObjectM5);
                                    e("ShowBannerCookieSettings", jSONObject, jSONObjectM5);
                                    m(jSONObject, jSONObjectR2);
                                    u("BannerAdditionalDescription", jSONObject, jSONObjectR2);
                                    u("BannerAdditionalDescPlacement", jSONObject, jSONObjectR2);
                                    if (jSONObjectR2.has(str25)) {
                                        jSONObject.put(str25, jSONObjectR2.getInt(str25));
                                    }
                                    if (jSONObjectR2.has("IABReconsentFrequencyDays")) {
                                        jSONObject.put("IABReconsentFrequencyDays", jSONObjectR2.getInt("IABReconsentFrequencyDays"));
                                    }
                                    u("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectR2);
                                    u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                                    u("BannerLogoAriaLabel", jSONObject, jSONObjectR2);
                                    string = JSONObjectInstrumentation.toString(jSONObject);
                                    this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                    aVarG = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
                                    aVarG.getClass();
                                    str25 = "OneTrust";
                                    if (string != null) {
                                        if (!string.isEmpty()) {
                                            aVarG.a = new JSONObject(string);
                                        }
                                    }
                                    context = this.a;
                                    jSONObject9 = new JSONObject(str);
                                    if (jSONObject9.has(str4)) {
                                        jSONObject10 = jSONObject9.getJSONObject(str4);
                                        if (jSONObject10.has(str21)) {
                                            jSONObject11 = jSONObject10.getJSONObject(str21);
                                            j.b(context, jSONObject11);
                                            str23 = str23;
                                            str3 = null;
                                            sharedPreferences3 = context.getSharedPreferences(str23.concat("OTT_DEFAULT_USER"), 0);
                                            str5 = com.onetrust.otpublishers.headless.cmp.h.a;
                                            if (str5 != 0) {
                                                if (str5 != 0) {
                                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                str21 = str22;
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString(str21, Boolean.FALSE.toString()))) {
                                                    str17 = str5;
                                                    str3 = str3;
                                                    String string212 = sharedPreferences3.getString(str3, str17);
                                                    str23 = str23;
                                                    str25 = "OneTrust";
                                                    str18 = str2;
                                                    str2 = str18;
                                                    str22 = str22;
                                                    str22 = str22;
                                                    OTLogger.a(str22, 3, str18 + string212);
                                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string212);
                                                    hVar2 = null;
                                                    str16 = str17;
                                                }
                                                z9 = true;
                                                str5 = str16;
                                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                        boolean zOptBoolean9 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                            if (z9) {
                                                                sharedPreferences3 = hVar2;
                                                            }
                                                        } else if (z9) {
                                                            sharedPreferences3 = hVar2;
                                                        }
                                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean9).apply();
                                                    }
                                                }
                                                if (jSONObject11.has("CustomJSON")) {
                                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                    if (jSONObject12.has("OverrideTheme")) {
                                                        String string213 = jSONObject12.getString("OverrideTheme");
                                                        str6 = "AppDataParser";
                                                        OTLogger.a(str6, 4, "Mobile data, override theme = " + string213);
                                                        eVar9 = eVar;
                                                        com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string213);
                                                    } else {
                                                        eVar9 = eVar;
                                                        str6 = "AppDataParser";
                                                    }
                                                    if (z) {
                                                        JSONObject jSONObject2116 = jSONObject11.getJSONObject("ucPurposesData");
                                                        p ucpHandler17 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler17.l(jSONObject2116);
                                                        ucpHandler17.e();
                                                    }
                                                    new k(eVar9).a(jSONObject11);
                                                    r9 = str5;
                                                } else {
                                                    eVar9 = eVar;
                                                    str6 = "AppDataParser";
                                                    if (z) {
                                                        JSONObject jSONObject2117 = jSONObject11.getJSONObject("ucPurposesData");
                                                        p ucpHandler18 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler18.l(jSONObject2117);
                                                        ucpHandler18.e();
                                                    }
                                                    new k(eVar9).a(jSONObject11);
                                                    r9 = str5;
                                                }
                                            } else {
                                                str21 = str22;
                                            }
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString(str21, Boolean.FALSE.toString()))) {
                                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str3, str5));
                                                aVar = null;
                                                str16 = str5;
                                                z9 = true;
                                                str5 = str16;
                                            } else {
                                                aVar = null;
                                                hVar2 = null;
                                                z9 = false;
                                                str5 = str5;
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                                    boolean zOptBoolean10 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                        if (z9) {
                                                            sharedPreferences3 = hVar2;
                                                        }
                                                    } else if (z9) {
                                                        sharedPreferences3 = hVar2;
                                                    }
                                                    sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean10).apply();
                                                }
                                            }
                                            if (jSONObject11.has("CustomJSON")) {
                                                jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                if (jSONObject12.has("OverrideTheme")) {
                                                    String string214 = jSONObject12.getString("OverrideTheme");
                                                    str6 = "AppDataParser";
                                                    OTLogger.a(str6, 4, "Mobile data, override theme = " + string214);
                                                    eVar9 = eVar;
                                                    com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string214);
                                                } else {
                                                    eVar9 = eVar;
                                                    str6 = "AppDataParser";
                                                }
                                                if (z) {
                                                    JSONObject jSONObject2118 = jSONObject11.getJSONObject("ucPurposesData");
                                                    p ucpHandler19 = oTPublishersHeadlessSDK.getUcpHandler();
                                                    ucpHandler19.l(jSONObject2118);
                                                    ucpHandler19.e();
                                                }
                                                new k(eVar9).a(jSONObject11);
                                                r9 = str5;
                                            } else {
                                                eVar9 = eVar;
                                                str6 = "AppDataParser";
                                                if (z) {
                                                    JSONObject jSONObject2119 = jSONObject11.getJSONObject("ucPurposesData");
                                                    p ucpHandler110 = oTPublishersHeadlessSDK.getUcpHandler();
                                                    ucpHandler110.l(jSONObject2119);
                                                    ucpHandler110.e();
                                                }
                                                new k(eVar9).a(jSONObject11);
                                                r9 = str5;
                                            }
                                        } else {
                                            str25 = "OneTrust";
                                            r9 = str5;
                                            str6 = "AppDataParser";
                                            str21 = str22;
                                            str2 = str2;
                                            str3 = str3;
                                            str22 = str22;
                                            str22 = str22;
                                        }
                                    } else {
                                        str25 = "OneTrust";
                                        r9 = str5;
                                        str6 = "AppDataParser";
                                        str21 = str22;
                                        str2 = str2;
                                        str3 = str3;
                                        str22 = str22;
                                        str22 = str22;
                                    }
                                    jSONObjectR = this.c.r();
                                    jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
                                    if (jSONObjectOptJSONObject != null) {
                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                    }
                                    jSONObject8 = new JSONObject(str);
                                    str7 = "domain";
                                    if (jSONObject8.has(str7)) {
                                        jSONObject2 = jSONObjectOptJSONObject;
                                        String strOptString12 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                        k0 k0Var1110 = this.i;
                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111110 = this.b;
                                        k0Var1110.getClass();
                                        k0.e(eVar111110, strOptString12);
                                        this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                    } else {
                                        jSONObject2 = jSONObjectOptJSONObject;
                                    }
                                    if (jSONObject8.has(str4)) {
                                        zS = s(jSONObject8, z);
                                        x(jSONObject8);
                                        z2 = zS;
                                        str8 = str22;
                                    } else {
                                        str8 = str22;
                                        z2 = false;
                                    }
                                    strT = t();
                                    cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                                    cVarH.getClass();
                                    if (strT != null) {
                                        if (!strT.isEmpty()) {
                                            cVarH.a = new JSONObject(strT);
                                        }
                                    }
                                    str9 = str25;
                                    v.a(this.b, "OTT_PC_DATA", strT);
                                    if (z2) {
                                        string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                        hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                        if (proxyDomainURLString.isEmpty()) {
                                            r22 = r9;
                                            oTResponse2 = oTResponse;
                                            e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                                            string2 = proxyDomainURLString;
                                            r22 = r22;
                                        } else {
                                            r22 = r9;
                                            oTResponse2 = oTResponse;
                                            e0Var = oTCallback;
                                        }
                                        hVar.g(string2, e0Var, oTResponse2);
                                        r23 = r22;
                                    } else {
                                        r23 = r9;
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                                        jSONObject3 = new JSONObject(str);
                                        if (jSONObject3.has(str4)) {
                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                            if (jSONObject4.has("OTTData")) {
                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                if (jSONObject5 == null) {
                                                    string3 = jSONObject5.toString();
                                                } else {
                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                }
                                                r5 = string3;
                                            } else {
                                                r5 = 0;
                                            }
                                        } else {
                                            r5 = r23;
                                        }
                                    } else {
                                        r5 = r23;
                                    }
                                    bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
                                    bVarE.getClass();
                                    if (r5 != 0) {
                                        if (!r5.isEmpty()) {
                                            bVarE.a = new JSONObject((String) r5);
                                        }
                                    }
                                    v.a(this.b, "OT_OTT_DATA", r5);
                                    A(strT, this.c.q());
                                    c(str);
                                    if (this.c.c.h()) {
                                        OTLogger.c(str8, "setting vendors to object if empty");
                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                    }
                                    j0.d(this.c, jSONObjectR);
                                    if (z) {
                                        context3 = this.a;
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                        str12 = str23;
                                        sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
                                        z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                                        if (z7) {
                                            jSONObject6 = jSONObjectR;
                                            str10 = str8;
                                            eVar5 = eVar4;
                                            str11 = strT;
                                            r12 = r23;
                                            str13 = str2;
                                            str14 = str3;
                                            str15 = str22;
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                            }
                                            r13 = r12;
                                            if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                r13 = r12;
                                            }
                                        } else {
                                            if (z7) {
                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                                                ?? r114 = r23;
                                                str14 = str3;
                                                String string11117 = sharedPreferences2.getString(str14, r114);
                                                eVar5 = eVar4;
                                                str11 = strT;
                                                str13 = str2;
                                                jSONObject6 = jSONObjectR;
                                                str10 = str8;
                                                str15 = str22;
                                                OTLogger.a(str15, 3, str13 + string11117);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string11117);
                                                r13 = r114;
                                            } else {
                                                jSONObject6 = jSONObjectR;
                                                str10 = str8;
                                                eVar5 = eVar4;
                                                str11 = strT;
                                                r12 = r23;
                                                str13 = str2;
                                                str14 = str3;
                                                str15 = str22;
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                }
                                                r13 = r12;
                                                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                                                    r13 = r12;
                                                }
                                            }
                                        }
                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                        k0 k0Var1111 = this.i;
                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111111 = this.b;
                                        k0Var1111.getClass();
                                        String string11118 = eVar111111.b().getString("OT_TEMPLATE_TYPE", r13);
                                        zV = com.onetrust.otpublishers.headless.Internal.d.v(string11118);
                                        r0 = string11118;
                                        if (zV) {
                                            r0 = r13;
                                        }
                                        if (k0.h(r0)) {
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                            if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                                                string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                                                    z8 = Boolean.parseBoolean(string6);
                                                }
                                            }
                                            v(str, z8);
                                            r10 = r13;
                                        }
                                        z8 = false;
                                        v(str, z8);
                                        r10 = r13;
                                    } else {
                                        jSONObject6 = jSONObjectR;
                                        str10 = str8;
                                        str11 = strT;
                                        str12 = str23;
                                        r10 = r23;
                                        str13 = str2;
                                        str14 = str3;
                                        str15 = str22;
                                        z3 = true;
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111112 = this.b;
                                    context2 = this.a;
                                    sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
                                    z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                    if (z4) {
                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            z5 = false;
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            z5 = false;
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                        }
                                    } else {
                                        if (z4) {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                                            String string11119 = sharedPreferences.getString(str14, r10);
                                            OTLogger.a(str15, 3, str13 + string11119);
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11119);
                                            z5 = false;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                z5 = false;
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                z5 = false;
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                                            }
                                        }
                                    }
                                    string4 = eVar111112.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(string4);
                                    }
                                    if (j == 0) {
                                        z6 = z3;
                                    } else {
                                        z6 = z5;
                                    }
                                    f(str, z6);
                                    jSONObject7 = new JSONObject(str);
                                    if (jSONObject7.has(str4)) {
                                        new l(this.a).f(jSONObject7);
                                    }
                                    JSONObject jSONObject21110 = jSONObject6;
                                    r.d(this.c, jSONObject21110);
                                    SharedPreferences sharedPreferencesB12 = this.b.b();
                                    boolean z113 = this.e;
                                    JSONArray jSONArray111 = this.f;
                                    JSONArray jSONArray112 = this.g;
                                    this.i.getClass();
                                    strOptString = jSONObject21110.optString("IabType");
                                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                        z3 = z5;
                                    }
                                    k0.c(sharedPreferencesB12, z113, jSONArray111, jSONArray112, z3);
                                    k0 k0Var1112 = this.i;
                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111113 = this.b;
                                    k0Var1112.getClass();
                                    string5 = eVar111113.b().getString("OT_TEMPLATE_TYPE", r10);
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                        r11 = r10;
                                    } else {
                                        r11 = string5;
                                    }
                                    o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
                                    if (z) {
                                        B(this.c.y());
                                        z();
                                    }
                                    return z2;
                                }
                                str22 = "OTData";
                                str2 = "activeprofileId = ";
                                str22 = "OTCMP";
                                if (jSONObject8.has(str7)) {
                                    jSONObject2 = jSONObjectOptJSONObject;
                                    String strOptString13 = jSONObject8.getJSONObject(str7).getJSONObject("ruleDetails").optString("type", r9);
                                    k0 k0Var1113 = this.i;
                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111114 = this.b;
                                    k0Var1113.getClass();
                                    k0.e(eVar111114, strOptString13);
                                    this.c.g(jSONObject8.getJSONObject(str7).optBoolean("AuthenticatedConsent"));
                                } else {
                                    jSONObject2 = jSONObjectOptJSONObject;
                                }
                                if (jSONObject8.has(str4)) {
                                    zS = s(jSONObject8, z);
                                    x(jSONObject8);
                                    z2 = zS;
                                    str8 = str22;
                                } else {
                                    str8 = str22;
                                    z2 = false;
                                }
                            } catch (JSONException e24) {
                                e = e24;
                                jSONObject2 = jSONObjectOptJSONObject;
                            }
                            jSONObject8 = new JSONObject(str);
                            str7 = "domain";
                        } catch (JSONException e25) {
                            e = e25;
                            jSONObject2 = jSONObjectOptJSONObject;
                            str7 = "domain";
                        }
                        sharedPreferencesB = eVar.b();
                        j0Var = new j0(this.b);
                        if (str != null) {
                            jSONObject13 = new JSONObject(str);
                            if (jSONObject13.has("culture")) {
                                j0.f("parsing and saving OTT data", "");
                                jSONObject14 = jSONObject13.getJSONObject("culture");
                                SharedPreferences.Editor editorEdit11 = sharedPreferencesB.edit();
                                j0Var2 = j0Var;
                                if (jSONObject14 == null) {
                                    string7 = jSONObject14.toString();
                                } else {
                                    string7 = JSONObjectInstrumentation.toString(jSONObject14);
                                }
                                str19 = "OT_ACTIVE_PROFILE_ID";
                                editorEdit11.putString("OT_CULTURE_DATA", string7).apply();
                                j0.b(sharedPreferencesB, jSONObject14, this.d);
                                if (jSONObject14.has("CommonData")) {
                                    jSONObject16 = jSONObject14.getJSONObject("CommonData");
                                    SharedPreferences.Editor editorEdit12 = sharedPreferencesB.edit();
                                    if (jSONObject16 == null) {
                                        string10 = jSONObject16.toString();
                                    } else {
                                        string10 = JSONObjectInstrumentation.toString(jSONObject16);
                                    }
                                    editorEdit12.putString("OTT_CULTURE_COMMON_DATA", string10).apply();
                                    if (jSONObject16 == null) {
                                        string11 = jSONObject16.toString();
                                    } else {
                                        string11 = JSONObjectInstrumentation.toString(jSONObject16);
                                    }
                                    j0.f("common data : ", string11);
                                }
                                if (jSONObject14.has("MobileData")) {
                                    jSONObject15 = jSONObject14.getJSONObject("MobileData");
                                    SharedPreferences.Editor editorEdit13 = sharedPreferencesB.edit();
                                    if (jSONObject15 == null) {
                                        string8 = jSONObject15.toString();
                                    } else {
                                        string8 = JSONObjectInstrumentation.toString(jSONObject15);
                                    }
                                    editorEdit13.putString("OT_MOBILE_DATA", string8).apply();
                                    if (jSONObject15 == null) {
                                        string9 = jSONObject15.toString();
                                    } else {
                                        string9 = JSONObjectInstrumentation.toString(jSONObject15);
                                    }
                                    j0.f("mobile data json : ", string9);
                                }
                            } else {
                                j0Var2 = j0Var;
                                str19 = "OT_ACTIVE_PROFILE_ID";
                            }
                            Context context7 = this.a;
                            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar3 = this.c;
                            k0 k0Var22 = this.i;
                            if (jSONObject13.has("culture")) {
                                jSONObject17 = new JSONObject();
                            } else {
                                jSONObject17 = new JSONObject();
                            }
                            k0Var22.getClass();
                            strOptString2 = jSONObject17.optString("IabType");
                            if ("IAB2".equalsIgnoreCase(strOptString2)) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            eVar = eVar;
                            str20 = "DomainData";
                            str22 = str22;
                            str22 = str22;
                            str2 = str2;
                            str3 = str19;
                            str22 = "OT_ENABLE_MULTI_PROFILE";
                            str21 = "MobileData";
                            str5 = "";
                            i = 6;
                            str4 = "culture";
                            z = z;
                            j0Var2.a(sharedPreferencesB, jSONObject13, context7, gVar3, z10, z);
                            if (jSONObject13.has("status")) {
                                jSONObject19 = jSONObject13.getJSONObject("status");
                                SharedPreferences.Editor editorEdit14 = sharedPreferencesB.edit();
                                if (jSONObject19 == null) {
                                    string13 = jSONObject19.toString();
                                } else {
                                    string13 = JSONObjectInstrumentation.toString(jSONObject19);
                                }
                                editorEdit14.putString("OT_API_FETCH_STATUS_DATA", string13).apply();
                            }
                            if (z) {
                                jSONObject18 = jSONObject13.getJSONObject("profile");
                                SharedPreferences.Editor editorEdit15 = sharedPreferencesB.edit();
                                if (jSONObject18 == null) {
                                    string12 = jSONObject18.toString();
                                } else {
                                    string12 = JSONObjectInstrumentation.toString(jSONObject18);
                                }
                                editorEdit15.putString("OT_PROFILE_DATA", string12).apply();
                            }
                        } else {
                            z = z;
                            str3 = "OT_ACTIVE_PROFILE_ID";
                            eVar = eVar;
                            str20 = "DomainData";
                            str22 = str22;
                            str22 = str22;
                            str2 = str2;
                            str22 = "OT_ENABLE_MULTI_PROFILE";
                            str21 = "MobileData";
                            i = 6;
                            str5 = "";
                            str4 = "culture";
                        }
                    } catch (Exception e26) {
                        e = e26;
                        z = z;
                        str3 = "OT_ACTIVE_PROFILE_ID";
                        eVar = eVar;
                        str20 = "DomainData";
                        str22 = str22;
                        str22 = str22;
                        str2 = str2;
                        i = 6;
                    }
                    jSONObjectR2 = this.c.r();
                    JSONObject jSONObjectM6 = this.c.m();
                    u("AlertNoticeText", jSONObject, jSONObjectR2);
                    u("AlertCloseText", jSONObject, jSONObjectR2);
                    u("AlertMoreInfoText", jSONObject, jSONObjectR2);
                    u("CookieSettingButtonText", jSONObject, jSONObjectR2);
                    u("AlertAllowCookiesText", jSONObject, jSONObjectR2);
                    u("BannerTitle", jSONObject, jSONObjectR2);
                    e("ForceConsent", jSONObject, jSONObjectR2);
                    u("BannerPosition", jSONObject, jSONObjectR2);
                    u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                    e("showBannerCloseButton", jSONObject, jSONObjectR2);
                    u("AlertLayout", jSONObject, jSONObjectR2);
                    e("Flat", jSONObject, jSONObjectR2);
                    e("FloatingFlat", jSONObject, jSONObjectR2);
                    e("FloatingRoundedCorner", jSONObject, jSONObjectR2);
                    e("FloatingRoundedIcon", jSONObject, jSONObjectR2);
                    e("FloatingRounded", jSONObject, jSONObjectR2);
                    e("CenterRounded", jSONObject, jSONObjectR2);
                    u("BannerIABPartnersLink", jSONObject, jSONObjectR2);
                    u("BannerPurposeTitle", jSONObject, jSONObjectR2);
                    u("BannerPurposeDescription", jSONObject, jSONObjectR2);
                    u("BannerFeatureTitle", jSONObject, jSONObjectR2);
                    u("BannerFeatureDescription", jSONObject, jSONObjectR2);
                    u("BannerLink", jSONObject, jSONObjectR2);
                    u("BannerLinkText", jSONObject, jSONObjectR2);
                    e("BannerShowRejectAllButton", jSONObject, jSONObjectR2);
                    u("BannerRejectAllButtonText", jSONObject, jSONObjectR2);
                    e("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectR2);
                    u("BannerCustomCSS", jSONObject, jSONObjectM6);
                    u("BannerMPButtonColor", jSONObject, jSONObjectM6);
                    u("BannerMPButtonTextColor", jSONObject, jSONObjectM6);
                    u("TextColor", jSONObject, jSONObjectM6);
                    u("ButtonColor", jSONObject, jSONObjectM6);
                    u("ButtonTextColor", jSONObject, jSONObjectM6);
                    u("BackgroundColor", jSONObject, jSONObjectM6);
                    u("OptanonLogo", jSONObject, jSONObjectM6);
                    u("BannerLinksTextColor", jSONObject, jSONObjectM6);
                    e("ShowBannerAcceptButton", jSONObject, jSONObjectM6);
                    e("ShowBannerCookieSettings", jSONObject, jSONObjectM6);
                    m(jSONObject, jSONObjectR2);
                    u("BannerAdditionalDescription", jSONObject, jSONObjectR2);
                    u("BannerAdditionalDescPlacement", jSONObject, jSONObjectR2);
                    if (jSONObjectR2.has(str25)) {
                        jSONObject.put(str25, jSONObjectR2.getInt(str25));
                    }
                    if (jSONObjectR2.has("IABReconsentFrequencyDays")) {
                        jSONObject.put("IABReconsentFrequencyDays", jSONObjectR2.getInt("IABReconsentFrequencyDays"));
                    }
                    u("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectR2);
                    u("BannerCloseButtonText", jSONObject, jSONObjectR2);
                    u("BannerLogoAriaLabel", jSONObject, jSONObjectR2);
                } catch (JSONException e27) {
                    b0.a(e27, new StringBuilder("Error on parsing preference center data. Error msg = "), i, str22);
                }
                jSONObject9 = new JSONObject(str);
                if (jSONObject9.has(str4)) {
                    jSONObject10 = jSONObject9.getJSONObject(str4);
                    if (jSONObject10.has(str21)) {
                        jSONObject11 = jSONObject10.getJSONObject(str21);
                        j.b(context, jSONObject11);
                        str23 = str23;
                        str3 = null;
                        sharedPreferences3 = context.getSharedPreferences(str23.concat("OTT_DEFAULT_USER"), 0);
                        str5 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (str5 != 0) {
                            if (str5 != 0) {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            str21 = str22;
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString(str21, Boolean.FALSE.toString()))) {
                                str17 = str5;
                                str3 = str3;
                                String string215 = sharedPreferences3.getString(str3, str17);
                                str23 = str23;
                                str25 = "OneTrust";
                                str18 = str2;
                                str2 = str18;
                                str22 = str22;
                                str22 = str22;
                                OTLogger.a(str22, 3, str18 + string215);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string215);
                                hVar2 = null;
                                str16 = str17;
                            }
                            z9 = true;
                            str5 = str16;
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                    boolean zOptBoolean11 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar2;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar2;
                                    }
                                    sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean11).apply();
                                }
                            }
                            if (jSONObject11.has("CustomJSON")) {
                                jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                if (jSONObject12.has("OverrideTheme")) {
                                    String string216 = jSONObject12.getString("OverrideTheme");
                                    str6 = "AppDataParser";
                                    OTLogger.a(str6, 4, "Mobile data, override theme = " + string216);
                                    eVar9 = eVar;
                                    com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string216);
                                } else {
                                    eVar9 = eVar;
                                    str6 = "AppDataParser";
                                }
                                if (z) {
                                    JSONObject jSONObject21111 = jSONObject11.getJSONObject("ucPurposesData");
                                    p ucpHandler111 = oTPublishersHeadlessSDK.getUcpHandler();
                                    ucpHandler111.l(jSONObject21111);
                                    ucpHandler111.e();
                                }
                                new k(eVar9).a(jSONObject11);
                                r9 = str5;
                            } else {
                                eVar9 = eVar;
                                str6 = "AppDataParser";
                                if (z) {
                                    JSONObject jSONObject21112 = jSONObject11.getJSONObject("ucPurposesData");
                                    p ucpHandler112 = oTPublishersHeadlessSDK.getUcpHandler();
                                    ucpHandler112.l(jSONObject21112);
                                    ucpHandler112.e();
                                }
                                new k(eVar9).a(jSONObject11);
                                r9 = str5;
                            }
                        } else {
                            str21 = str22;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString(str21, Boolean.FALSE.toString()))) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str3, str5));
                            aVar = null;
                            str16 = str5;
                            z9 = true;
                            str5 = str16;
                        } else {
                            aVar = null;
                            hVar2 = null;
                            z9 = false;
                            str5 = str5;
                        }
                        new com.onetrust.otpublishers.headless.gpp.c(context);
                        jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                                boolean zOptBoolean12 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar2;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar2;
                                }
                                sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean12).apply();
                            }
                        }
                        if (jSONObject11.has("CustomJSON")) {
                            jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                            if (jSONObject12.has("OverrideTheme")) {
                                String string217 = jSONObject12.getString("OverrideTheme");
                                str6 = "AppDataParser";
                                OTLogger.a(str6, 4, "Mobile data, override theme = " + string217);
                                eVar9 = eVar;
                                com.onetrust.otpublishers.headless.Internal.d.j(eVar9, string217);
                            } else {
                                eVar9 = eVar;
                                str6 = "AppDataParser";
                            }
                            if (z) {
                                JSONObject jSONObject21113 = jSONObject11.getJSONObject("ucPurposesData");
                                p ucpHandler113 = oTPublishersHeadlessSDK.getUcpHandler();
                                ucpHandler113.l(jSONObject21113);
                                ucpHandler113.e();
                            }
                            new k(eVar9).a(jSONObject11);
                            r9 = str5;
                        } else {
                            eVar9 = eVar;
                            str6 = "AppDataParser";
                            if (z) {
                                JSONObject jSONObject21114 = jSONObject11.getJSONObject("ucPurposesData");
                                p ucpHandler114 = oTPublishersHeadlessSDK.getUcpHandler();
                                ucpHandler114.l(jSONObject21114);
                                ucpHandler114.e();
                            }
                            new k(eVar9).a(jSONObject11);
                            r9 = str5;
                        }
                    } else {
                        str25 = "OneTrust";
                        r9 = str5;
                        str6 = "AppDataParser";
                        str21 = str22;
                        str2 = str2;
                        str3 = str3;
                        str22 = str22;
                        str22 = str22;
                    }
                } else {
                    str25 = "OneTrust";
                    r9 = str5;
                    str6 = "AppDataParser";
                    str21 = str22;
                    str2 = str2;
                    str3 = str3;
                    str22 = str22;
                    str22 = str22;
                }
            } catch (JSONException e28) {
                e = e28;
            }
            jSONObject7 = new JSONObject(str);
            if (jSONObject7.has(str4)) {
                new l(this.a).f(jSONObject7);
            }
        } catch (JSONException e29) {
            OTLogger.g(str10, "Error on parsing ottWholeData. Error = " + e29.getMessage());
        }
        eVar = this.b;
        jSONObject = new JSONObject();
        string = JSONObjectInstrumentation.toString(jSONObject);
        this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
        aVarG = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
        aVarG.getClass();
        str25 = "OneTrust";
        if (string != null) {
            if (!string.isEmpty()) {
                aVarG.a = new JSONObject(string);
            }
        }
        context = this.a;
        jSONObjectR = this.c.r();
        jSONObjectOptJSONObject = jSONObjectR.optJSONObject("LegIntSettings");
        if (jSONObjectOptJSONObject != null) {
            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
        }
        strT = t();
        cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        cVarH.getClass();
        if (strT != null) {
            if (!strT.isEmpty()) {
                cVarH.a = new JSONObject(strT);
            }
        }
        str9 = str25;
        v.a(this.b, "OTT_PC_DATA", strT);
        if (z2) {
            string2 = new JSONObject(str).getJSONObject(str7).getJSONObject(this.c.D() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
            hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
            if (proxyDomainURLString.isEmpty()) {
                r22 = r9;
                oTResponse2 = oTResponse;
                e0Var = new e0(oTCallback, hVar, string2, oTResponse2);
                string2 = proxyDomainURLString;
                r22 = r22;
            } else {
                r22 = r9;
                oTResponse2 = oTResponse;
                e0Var = oTCallback;
            }
            hVar.g(string2, e0Var, oTResponse2);
            r23 = r22;
        } else {
            r23 = r9;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            jSONObject3 = new JSONObject(str);
            if (jSONObject3.has(str4)) {
                jSONObject4 = jSONObject3.getJSONObject(str4);
                if (jSONObject4.has("OTTData")) {
                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                    if (jSONObject5 == null) {
                        string3 = jSONObject5.toString();
                    } else {
                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                    }
                    r5 = string3;
                } else {
                    r5 = 0;
                }
            } else {
                r5 = r23;
            }
        } else {
            r5 = r23;
        }
        bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
        bVarE.getClass();
        if (r5 != 0) {
            if (!r5.isEmpty()) {
                bVarE.a = new JSONObject((String) r5);
            }
        }
        v.a(this.b, "OT_OTT_DATA", r5);
        A(strT, this.c.q());
        c(str);
        if (this.c.c.h()) {
            OTLogger.c(str8, "setting vendors to object if empty");
            oTPublishersHeadlessSDK.reInitVendorArray();
        }
        j0.d(this.c, jSONObjectR);
        if (z) {
            context3 = this.a;
            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
            str12 = str23;
            sharedPreferences2 = context3.getSharedPreferences(str12.concat("OTT_DEFAULT_USER"), 0);
            z7 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z7) {
                jSONObject6 = jSONObjectR;
                str10 = str8;
                eVar5 = eVar4;
                str11 = strT;
                r12 = r23;
                str13 = str2;
                str14 = str3;
                str15 = str22;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                r13 = r12;
                if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                    r13 = r12;
                }
            } else {
                if (z7) {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar7.b(), str21)) {
                    ?? r115 = r23;
                    str14 = str3;
                    String string111110 = sharedPreferences2.getString(str14, r115);
                    eVar5 = eVar4;
                    str11 = strT;
                    str13 = str2;
                    jSONObject6 = jSONObjectR;
                    str10 = str8;
                    str15 = str22;
                    OTLogger.a(str15, 3, str13 + string111110);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string111110);
                    r13 = r115;
                } else {
                    jSONObject6 = jSONObjectR;
                    str10 = str8;
                    eVar5 = eVar4;
                    str11 = strT;
                    r12 = r23;
                    str13 = str2;
                    str14 = str3;
                    str15 = str22;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    r13 = r12;
                    if (a0.a(Boolean.FALSE, eVar6.b(), str21)) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str14, r12));
                        r13 = r12;
                    }
                }
            }
            PreferenceManager.getDefaultSharedPreferences(context3);
            k0 k0Var1114 = this.i;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111115 = this.b;
            k0Var1114.getClass();
            String string111111 = eVar111115.b().getString("OT_TEMPLATE_TYPE", r13);
            zV = com.onetrust.otpublishers.headless.Internal.d.v(string111111);
            r0 = string111111;
            if (zV) {
                r0 = r13;
            }
            if (k0.h(r0)) {
                z3 = true;
            } else {
                z3 = true;
                if (eVar5.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) != 2) {
                    string6 = eVar5.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                        z8 = Boolean.parseBoolean(string6);
                    }
                }
                v(str, z8);
                r10 = r13;
            }
            z8 = false;
            v(str, z8);
            r10 = r13;
        } else {
            jSONObject6 = jSONObjectR;
            str10 = str8;
            str11 = strT;
            str12 = str23;
            r10 = r23;
            str13 = str2;
            str14 = str3;
            str15 = str22;
            z3 = true;
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111116 = this.b;
        context2 = this.a;
        sharedPreferences = context2.getSharedPreferences(str12.concat(".OT_CMP_DEFAULT_USER"), 0);
        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                z5 = false;
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z5 = false;
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
            }
        } else {
            if (z4) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar3.b(), str21)) {
                String string111112 = sharedPreferences.getString(str14, r10);
                OTLogger.a(str15, 3, str13 + string111112);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string111112);
                z5 = false;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    z5 = false;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z5 = false;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), str21)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str14, r10));
                }
            }
        }
        string4 = eVar111116.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
            j = 0;
        } else {
            j = Long.parseLong(string4);
        }
        if (j == 0) {
            z6 = z3;
        } else {
            z6 = z5;
        }
        f(str, z6);
        JSONObject jSONObject21115 = jSONObject6;
        r.d(this.c, jSONObject21115);
        SharedPreferences sharedPreferencesB13 = this.b.b();
        boolean z114 = this.e;
        JSONArray jSONArray113 = this.f;
        JSONArray jSONArray114 = this.g;
        this.i.getClass();
        strOptString = jSONObject21115.optString("IabType");
        if (!"IAB2".equalsIgnoreCase(strOptString)) {
            z3 = z5;
        }
        k0.c(sharedPreferencesB13, z114, jSONArray113, jSONArray114, z3);
        k0 k0Var1115 = this.i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111117 = this.b;
        k0Var1115.getClass();
        string5 = eVar111117.b().getString("OT_TEMPLATE_TYPE", r10);
        if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
            r11 = r10;
        } else {
            r11 = string5;
        }
        o0.c(str11, k0.h(r11), jSONObject2, this.b, this.a);
        if (z) {
            B(this.c.y());
            z();
        }
        return z2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:134:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:143:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:150:0x0434  */
    /* JADX WARN: Code duplicated, block: B:204:0x0623  */
    /* JADX WARN: Code duplicated, block: B:206:0x0637  */
    /* JADX WARN: Code duplicated, block: B:271:0x083c  */
    /* JADX WARN: Code duplicated, block: B:272:0x083f  */
    /* JADX WARN: Code duplicated, block: B:275:0x0849  */
    /* JADX WARN: Code duplicated, block: B:281:0x085e  */
    /* JADX WARN: Code duplicated, block: B:283:0x087a  */
    /* JADX WARN: Code duplicated, block: B:284:0x087c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0882  */
    /* JADX WARN: Code duplicated, block: B:288:0x088e  */
    /* JADX WARN: Code duplicated, block: B:290:0x089c  */
    /* JADX WARN: Code duplicated, block: B:292:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:304:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:306:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:312:0x0909  */
    /* JADX WARN: Code duplicated, block: B:314:0x0915  */
    /* JADX WARN: Code duplicated, block: B:316:0x0921  */
    /* JADX WARN: Code duplicated, block: B:319:0x092d  */
    /* JADX WARN: Code duplicated, block: B:322:0x0934  */
    /* JADX WARN: Code duplicated, block: B:324:0x0944  */
    /* JADX WARN: Code duplicated, block: B:335:0x0969  */
    /* JADX WARN: Code duplicated, block: B:338:0x0970  */
    /* JADX WARN: Code duplicated, block: B:340:0x0973  */
    /* JADX WARN: Code duplicated, block: B:343:0x0998  */
    /* JADX WARN: Code duplicated, block: B:344:0x099a  */
    /* JADX WARN: Code duplicated, block: B:348:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:350:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:370:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:373:0x0a79 A[Catch: Exception -> 0x0ab4, TryCatch #3 {Exception -> 0x0ab4, blocks: (B:371:0x0a68, B:373:0x0a79, B:376:0x0ab6), top: B:398:0x0a68 }] */
    /* JADX WARN: Code duplicated, block: B:402:0x043c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x065c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x08fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x08fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x08fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x08fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x020a  */
    public final boolean s(JSONObject jSONObject, boolean z) throws JSONException {
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        JSONArray jSONArray;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z3;
        String str12;
        boolean z4;
        int i;
        JSONObject jSONObject2;
        JSONArray jSONArrayNames;
        int i2;
        int i3;
        String string;
        String string2;
        int i4;
        JSONObject jSONObject3;
        String str13;
        JSONObject jSONObject4;
        String string3;
        String string4;
        String string5;
        boolean z5;
        Locale locale;
        String string6;
        int i5;
        int i6;
        String string7;
        long j;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        int i7;
        JSONObject jSONObject5;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        String str19;
        String str20;
        String str21;
        JSONArray jSONArray4;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        f fVar;
        String str22;
        boolean z6;
        String str23;
        String str24;
        f0 f0Var = this;
        SharedPreferences sharedPreferencesB = f0Var.b.b();
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        if (!jSONObject.getJSONObject("culture").has("DomainData")) {
            return false;
        }
        boolean z7 = sharedPreferencesB.getBoolean("IS_IAB2_TEMPLATE", false);
        boolean z8 = sharedPreferencesB.getBoolean("IS_IAB2_V2_TEMPLATE", false);
        String strOptString = jSONObject.getJSONObject("culture").getJSONObject("DomainData").optString("IabType");
        if (k0.h(strOptString)) {
            boolean zX = com.onetrust.otpublishers.headless.Internal.d.x(strOptString);
            z2 = z && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.getJSONObject("domain").getJSONObject(zX ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl"));
            editorEdit.putBoolean("IS_IAB2_TEMPLATE", true);
            if (zX) {
                if (z7 && !z8) {
                    f0Var.b();
                    z7 = false;
                }
                editorEdit.putBoolean("IS_IAB2_V2_TEMPLATE", true);
                editorEdit.putBoolean("IS_IAB2_V0_TEMPLATE", false);
            } else {
                if (z7 && z8) {
                    f0Var.b();
                    z7 = false;
                }
                editorEdit.putBoolean("IS_IAB2_V0_TEMPLATE", true);
                editorEdit.putBoolean("IS_IAB2_V2_TEMPLATE", false);
            }
            editorEdit.apply();
        } else {
            editorEdit.putBoolean("IS_IAB2_TEMPLATE", false);
            editorEdit.putBoolean("IS_IAB2_V2_TEMPLATE", false);
            editorEdit.putBoolean("IS_IAB2_V0_TEMPLATE", false);
            editorEdit.apply();
            z2 = false;
        }
        JSONArray jSONArray5 = new JSONArray();
        JSONArray jSONArray6 = new JSONArray();
        JSONObject jSONObject8 = jSONObject.getJSONObject("culture").getJSONObject("DomainData");
        String str25 = "HasConsentOptOut";
        boolean z9 = (!jSONObject8.has("LegIntSettings") || jSONObject8.isNull("LegIntSettings")) ? false : jSONObject8.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
        String str26 = "ShowInPopup";
        boolean z10 = z2;
        String str27 = "FirstPartyCookies";
        String str28 = "always";
        boolean z11 = z7;
        String str29 = "IsIabPurpose";
        String str30 = "Status";
        String str31 = "inactive";
        if (jSONObject8.has("Groups")) {
            JSONArray jSONArray7 = jSONArray5;
            JSONArray jSONArray8 = jSONObject8.getJSONArray("Groups");
            if (jSONArray8.length() > 0) {
                f0Var.c.f(jSONArray8);
                String string8 = f0Var.b.b().getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", null);
                OTLogger.a("ContentValues", 3, "saved Purpose - Group map:" + string8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(string8)) {
                    jSONObject5 = new JSONObject();
                } else {
                    jSONObject5 = new JSONObject(string8);
                    f0Var.e = true;
                }
                JSONObject jSONObject9 = jSONObject5;
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(f0Var.a);
                JSONObject jSONObject10 = new JSONObject();
                JSONObject jSONObject11 = new JSONObject();
                JSONObject jSONObject12 = new JSONObject();
                JSONObject jSONObject13 = new JSONObject();
                JSONObject jSONObject14 = new JSONObject();
                JSONObject jSONObject15 = new JSONObject();
                f0Var.f = new JSONArray();
                f0Var.g = new JSONArray();
                int i8 = 0;
                while (true) {
                    JSONObject jSONObject16 = jSONObject12;
                    JSONObject jSONObject17 = jSONObject11;
                    if (i8 < jSONArray8.length()) {
                        JSONObject jSONObject18 = new JSONObject();
                        JSONObject jSONObject19 = jSONArray8.getJSONObject(i8);
                        boolean z12 = jSONObject19.getBoolean(str29);
                        int i9 = i8;
                        if (z12) {
                            JSONArray jSONArray9 = jSONArray7;
                            jSONArray2 = jSONArray8;
                            jSONArray3 = jSONArray9;
                        } else {
                            JSONArray jSONArray10 = jSONArray8;
                            if (jSONObject19.getString(str30).contains(str28) || jSONObject19.getJSONArray(str27).length() <= 0) {
                                jSONArray3 = jSONArray7;
                                jSONArray2 = jSONArray10;
                            } else {
                                jSONArray3 = jSONArray7;
                                jSONArray2 = jSONArray10;
                                j(jSONArray3, jSONArray2, jSONObject9, oTPublishersHeadlessSDK, i9, jSONObject18, jSONArray6);
                            }
                            str19 = str29;
                            str21 = str27;
                            jSONArray4 = jSONArray3;
                            jSONObject6 = jSONObject15;
                            jSONObject7 = jSONObject18;
                            if (jSONObject19.getString(str30).contains(str28)) {
                                str23 = str25;
                                if (jSONObject19.getJSONArray(str21).length() <= 0 && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject19.optString("PurposeId"))) {
                                    jSONObject7.put("Id", jSONObject19.optString("PurposeId"));
                                    jSONObject7.put("TransactionType", "NO_CHOICE");
                                    jSONArray4.put(jSONObject7);
                                    JSONObject jSONObject20 = new JSONObject();
                                    jSONObject20.put("Id", jSONObject19.optString("PurposeId"));
                                    jSONObject20.put("TransactionType", "NO_CHOICE");
                                    jSONArray6.put(jSONObject20);
                                }
                                str24 = str19;
                                if (!jSONObject19.getBoolean(str24) && jSONObject19.getBoolean("ShowInPopup") && k0.i(jSONObject19, f0Var.h) && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject19.optString("PurposeId"))) {
                                    jSONObject7.put("Id", jSONObject19.optString("PurposeId"));
                                    jSONObject7.put("TransactionType", "NO_CHOICE");
                                    jSONArray4.put(jSONObject7);
                                    JSONObject jSONObject21 = new JSONObject();
                                    jSONObject21.put("Id", jSONObject19.optString("PurposeId"));
                                    jSONObject21.put("TransactionType", "NO_CHOICE");
                                    jSONArray6.put(jSONObject21);
                                }
                            } else {
                                str30 = str30;
                                str28 = str28;
                                str23 = str25;
                                str24 = str19;
                            }
                            i8 = i9 + 1;
                            jSONObject15 = jSONObject6;
                            str28 = str28;
                            jSONObject9 = jSONObject9;
                            str25 = str23;
                            jSONObject11 = jSONObject17;
                            str27 = str21;
                            jSONArray6 = jSONArray6;
                            jSONObject12 = jSONObject16;
                            jSONArray8 = jSONArray2;
                            jSONArray7 = jSONArray4;
                            str29 = str24;
                            str30 = str30;
                        }
                        if (z12) {
                            JSONArray jSONArray11 = jSONArray3;
                            if (k0.i(jSONObject19, f0Var.h)) {
                                String strOptString2 = jSONObject19.optString(LSEventsConstantsKt.TYPE);
                                strOptString2.getClass();
                                str19 = str29;
                                switch (strOptString2) {
                                    case "IAB2_PURPOSE":
                                    case "IAB2V2_PURPOSE":
                                        str20 = "purposes";
                                        break;
                                    case "IAB2V2_SPL_FEATURE":
                                    case "IAB2_SPL_FEATURE":
                                        str20 = "special_feature_opt_ins";
                                        break;
                                    case "IAB2V2_STACK":
                                    case "IAB2_STACK":
                                        str20 = "stacks";
                                        break;
                                    default:
                                        str20 = null;
                                        break;
                                }
                                str21 = str27;
                                f fVar2 = new f(f0Var.a);
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(str20) && jSONObject19.has("CustomGroupId")) {
                                    String strR = f.r(jSONObject19.getString("CustomGroupId"));
                                    boolean z13 = jSONObject19.getBoolean("ShowInPopup");
                                    if (str20.equals("purposes") && z13) {
                                        String str32 = str20;
                                        if (jSONObject19.optBoolean(str25, false)) {
                                            fVar = fVar2;
                                            str22 = strR;
                                            jSONObject10.put(str22, fVar.a(strR, str32, jSONObject19.getString(str30), f0Var.b, true, jSONObject8));
                                        } else {
                                            fVar = fVar2;
                                            str22 = strR;
                                        }
                                        jSONObject15.put(jSONObject19.getString("CustomGroupId"), str32);
                                        if (str22.equals("1")) {
                                            z6 = false;
                                            f0Var.b.b().edit().putInt("OT_IAB_PURPOSEONETREATMENT", 0).apply();
                                        } else {
                                            z6 = false;
                                        }
                                        if (jSONObject19.optBoolean("HasLegIntOptOut", z6) && z9) {
                                            String str33 = str22;
                                            jSONObject14.put(str33, fVar.a(str33, "purposeLegitimateInterests", jSONObject19.optBoolean("HasLegIntOptOut", z6) ? "active" : str31, f0Var.b, true, jSONObject8));
                                        }
                                        j(jSONArray11, jSONArray2, jSONObject9, oTPublishersHeadlessSDK, i9, jSONObject18, jSONArray6);
                                        JSONArray jSONArray12 = jSONArray2;
                                        JSONArray jSONArray13 = f0Var.g;
                                        if (!jSONObject19.optBoolean(str25, false) && jSONObject19.has("PurposeId")) {
                                            jSONArray13.put(jSONObject19.getString("PurposeId"));
                                        }
                                        jSONArray4 = jSONArray11;
                                        jSONArray2 = jSONArray12;
                                    } else {
                                        JSONArray jSONArray14 = jSONArray2;
                                        if (str20.equals("special_feature_opt_ins") && z13) {
                                            String str34 = str20;
                                            jSONObject17.put(strR, fVar2.a(strR, str34, jSONObject19.getString(str30), f0Var.b, true, jSONObject8));
                                            jSONObject15.put(jSONObject19.getString("CustomGroupId"), str34);
                                            jSONArray2 = jSONArray14;
                                            j(jSONArray11, jSONArray2, jSONObject9, oTPublishersHeadlessSDK, i9, jSONObject18, jSONArray6);
                                            jSONArray4 = jSONArray11;
                                            jSONArray6 = jSONArray6;
                                            jSONObject16 = jSONObject16;
                                            jSONObject6 = jSONObject15;
                                            jSONObject7 = jSONObject18;
                                        } else {
                                            String str35 = str20;
                                            jSONArray4 = jSONArray11;
                                            jSONArray2 = jSONArray14;
                                            jSONArray6 = jSONArray6;
                                            jSONObject9 = jSONObject9;
                                            jSONObject6 = jSONObject15;
                                            jSONObject7 = jSONObject18;
                                            if (str35.equals("stacks")) {
                                                int iA = fVar2.a(strR, str35, jSONObject19.getString(str30), f0Var.b, true, jSONObject8);
                                                jSONObject17 = jSONObject17;
                                                jSONObject16 = jSONObject16;
                                                jSONObject16.put(strR, iA);
                                            } else {
                                                jSONObject17 = jSONObject17;
                                                jSONObject16 = jSONObject16;
                                            }
                                        }
                                    }
                                    if (jSONObject19.getString(str30).contains(str28)) {
                                        str23 = str25;
                                        if (jSONObject19.getJSONArray(str21).length() <= 0) {
                                        }
                                        str24 = str19;
                                        if (!jSONObject19.getBoolean(str24)) {
                                        }
                                    } else {
                                        str30 = str30;
                                        str28 = str28;
                                        str23 = str25;
                                        str24 = str19;
                                    }
                                    i8 = i9 + 1;
                                    jSONObject15 = jSONObject6;
                                    str28 = str28;
                                    jSONObject9 = jSONObject9;
                                    str25 = str23;
                                    jSONObject11 = jSONObject17;
                                    str27 = str21;
                                    jSONArray6 = jSONArray6;
                                    jSONObject12 = jSONObject16;
                                    jSONArray8 = jSONArray2;
                                    jSONArray7 = jSONArray4;
                                    str29 = str24;
                                    str30 = str30;
                                }
                            } else {
                                f0Var.f.put(jSONObject19.optString("PurposeId"));
                                str19 = str29;
                                str21 = str27;
                            }
                            jSONArray4 = jSONArray11;
                        } else {
                            str19 = str29;
                            str21 = str27;
                            jSONArray4 = jSONArray3;
                        }
                        jSONObject6 = jSONObject15;
                        jSONObject7 = jSONObject18;
                        if (jSONObject19.getString(str30).contains(str28)) {
                            str23 = str25;
                            if (jSONObject19.getJSONArray(str21).length() <= 0) {
                            }
                            str24 = str19;
                            if (!jSONObject19.getBoolean(str24)) {
                            }
                        } else {
                            str30 = str30;
                            str28 = str28;
                            str23 = str25;
                            str24 = str19;
                        }
                        i8 = i9 + 1;
                        jSONObject15 = jSONObject6;
                        str28 = str28;
                        jSONObject9 = jSONObject9;
                        str25 = str23;
                        jSONObject11 = jSONObject17;
                        str27 = str21;
                        jSONArray6 = jSONArray6;
                        jSONObject12 = jSONObject16;
                        jSONArray8 = jSONArray2;
                        jSONArray7 = jSONArray4;
                        str29 = str24;
                        str30 = str30;
                    } else {
                        str2 = str30;
                        str3 = str28;
                        JSONArray jSONArray15 = jSONArray6;
                        str6 = str29;
                        str7 = str27;
                        jSONArray = jSONArray7;
                        JSONObject jSONObject22 = jSONObject9;
                        JSONObject jSONObject23 = jSONObject15;
                        str4 = str25;
                        jSONObject13.put("purposes", jSONObject10);
                        jSONObject13.put("purposeLegitimateInterests", jSONObject14);
                        jSONObject13.put("special_feature_opt_ins", jSONObject17);
                        jSONObject13.put("stacks", jSONObject16);
                        SharedPreferences.Editor editorEdit2 = f0Var.b.b().edit();
                        if (com.onetrust.otpublishers.headless.Internal.d.C(f0Var.a)) {
                            editorEdit2.putString("OTT_IAB_CONSENTABLE_PURPOSES", JSONObjectInstrumentation.toString(jSONObject13));
                        }
                        str = "OTT_INTERNAL_PURPOSE_GROUP_MAP";
                        editorEdit2.putString(str, JSONObjectInstrumentation.toString(jSONObject22));
                        str5 = "ContentValues";
                        OTLogger.a(str5, 3, "new Purpose - Group map : " + jSONObject22);
                        editorEdit2.putString("OT_IAB_PURPOSE_TYPES", JSONObjectInstrumentation.toString(jSONObject23));
                        editorEdit2.putString("OT_CL_DEFAULT_TRANSACTION_VALUES", JSONArrayInstrumentation.toString(jSONArray15));
                        editorEdit2.apply();
                    }
                }
            } else {
                str = "OTT_INTERNAL_PURPOSE_GROUP_MAP";
                str2 = "Status";
                str3 = "always";
                str4 = "HasConsentOptOut";
                str5 = "ContentValues";
                str6 = "IsIabPurpose";
                str7 = "FirstPartyCookies";
                jSONArray = jSONArray7;
            }
        } else {
            str = "OTT_INTERNAL_PURPOSE_GROUP_MAP";
            str2 = "Status";
            str3 = "always";
            str4 = "HasConsentOptOut";
            str5 = "ContentValues";
            str6 = "IsIabPurpose";
            str7 = "FirstPartyCookies";
            jSONArray = jSONArray5;
        }
        JSONObject jSONObject24 = jSONObject;
        String str36 = "culture";
        JSONObject jSONObject25 = jSONObject24.getJSONObject(str36).getJSONObject("DomainData");
        String str37 = "OTT_DEFAULT_USER";
        String str38 = ".OT_CMP_DEFAULT_USER";
        JSONArray jSONArray16 = jSONArray;
        try {
            if (jSONObject25.has("Groups")) {
                str8 = "DomainData";
                JSONArray jSONArray17 = jSONObject25.getJSONArray("Groups");
                if (jSONArray17.length() > 0) {
                    String str39 = str5;
                    String string9 = f0Var.b.b().getString("OTT_CONSENT_STATUS", null);
                    String string10 = f0Var.b.b().getString("OTT_PARENT_GROUPS", null);
                    JSONObject jSONObject26 = new JSONObject();
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string10)) {
                        jSONObject26 = new JSONObject(string10);
                    }
                    Iterator<String> itKeys = jSONObject26.keys();
                    JSONArray jSONArray18 = new JSONArray();
                    while (itKeys.hasNext()) {
                        jSONArray18.put(itKeys.next());
                    }
                    f0Var.b.b().edit().putString("OTT_CONSENTABLE_PARENT_GROUPS", JSONArrayInstrumentation.toString(jSONArray18)).apply();
                    JSONObject jSONObject27 = !com.onetrust.otpublishers.headless.Internal.d.v(string9) ? new JSONObject(string9) : new JSONObject();
                    int i10 = 0;
                    while (i10 < jSONArray17.length()) {
                        JSONObject jSONObject28 = jSONArray17.getJSONObject(i10);
                        if (jSONObject27.has(jSONObject28.optString("CustomGroupId")) || jSONObject28.getBoolean(str6)) {
                            str14 = str38;
                            str15 = str3;
                            str16 = str2;
                        } else {
                            str14 = str38;
                            str16 = str2;
                            str15 = str3;
                            if (!jSONObject28.getString(str16).contains(str15) && jSONObject28.getJSONArray(str7).length() > 0) {
                                str3 = str15;
                                str17 = str4;
                            }
                            str4 = str17;
                            str18 = str31;
                            jSONObject27.put(jSONObject28.optString("CustomGroupId"), !jSONObject28.getString(str16).equals(str18) ? 1 : 0);
                            i7 = 0;
                            while (i7 < jSONArray18.length()) {
                                String str40 = str26;
                                if (!jSONArray18.getString(i7).equals(jSONArray17.getJSONObject(i10).optString("CustomGroupId")) && !jSONObject27.has(jSONArray17.getJSONObject(i10).optString("CustomGroupId"))) {
                                    jSONObject27.put(jSONArray18.getString(i7), !jSONArray17.getJSONObject(i10).getString(str16).equals(str18) ? 1 : 0);
                                }
                                i7++;
                                str26 = str40;
                            }
                            i10++;
                            str31 = str18;
                            str2 = str16;
                            str38 = str14;
                        }
                        if (k0.i(jSONObject28, f0Var.h) && !jSONObject27.has(jSONObject28.optString("CustomGroupId")) && jSONObject28.optBoolean(str6, false) && jSONObject28.optBoolean(str26, false)) {
                            str3 = str15;
                            str17 = str4;
                            if (jSONObject28.optBoolean(str17, false)) {
                                str4 = str17;
                                str18 = str31;
                                jSONObject27.put(jSONObject28.optString("CustomGroupId"), !jSONObject28.getString(str16).equals(str18) ? 1 : 0);
                            } else {
                                str4 = str17;
                            }
                            i7 = 0;
                            while (i7 < jSONArray18.length()) {
                                String str41 = str26;
                                if (!jSONArray18.getString(i7).equals(jSONArray17.getJSONObject(i10).optString("CustomGroupId"))) {
                                }
                                i7++;
                                str26 = str41;
                            }
                            i10++;
                            str31 = str18;
                            str2 = str16;
                            str38 = str14;
                        } else {
                            str3 = str15;
                        }
                        str18 = str31;
                        i7 = 0;
                        while (i7 < jSONArray18.length()) {
                            String str42 = str26;
                            if (!jSONArray18.getString(i7).equals(jSONArray17.getJSONObject(i10).optString("CustomGroupId"))) {
                            }
                            i7++;
                            str26 = str42;
                        }
                        i10++;
                        str31 = str18;
                        str2 = str16;
                        str38 = str14;
                    }
                    String str43 = str38;
                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(f0Var.a).a(jSONObject25)) {
                        f0Var.i.getClass();
                        String strOptString3 = jSONObject25.optString("IabType");
                        if ("IAB2".equalsIgnoreCase(strOptString3) || "IAB2V2".equalsIgnoreCase(strOptString3)) {
                            f0Var.l(jSONArray17, true, jSONObject27);
                        }
                    }
                    OTLogger.a("OTData", 3, "valid groups : " + jSONObject27);
                    f0Var.c.a.b().edit().putBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", r(jSONObject)).apply();
                    if (f0Var.c.E()) {
                        String string11 = f0Var.b.b().getString(str, null);
                        JSONObject jSONObject29 = !com.onetrust.otpublishers.headless.Internal.d.v(string11) ? new JSONObject(string11) : new JSONObject();
                        JSONArray jSONArray19 = new JSONArray();
                        jSONObject24 = jSONObject;
                        if (jSONObject24.has("profile")) {
                            JSONObject jSONObject30 = jSONObject24.getJSONObject("profile");
                            if (jSONObject30.has("sync")) {
                                JSONObject jSONObject31 = jSONObject30.getJSONObject("sync");
                                if (jSONObject31.has("allPurposesUpdatedAfterSync")) {
                                    String string12 = jSONObject31.getString("allPurposesUpdatedAfterSync");
                                    w.a("Storing allPurposesUpdatedAfterSync = ", 4, string12, "OTData");
                                    f0Var.b.b().edit().putString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", string12).apply();
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(string12) && com.onetrust.otpublishers.headless.Internal.d.a(f0Var.a) < 1) {
                                        com.onetrust.otpublishers.headless.Internal.d.e(2, f0Var.a);
                                    }
                                }
                                if (jSONObject31.has("eTag")) {
                                    String string13 = jSONObject31.getString("eTag");
                                    w.a("Storing ETag = ", 4, string13, "OTData");
                                    v.a(f0Var.b, "OT_ProfileSyncETag", string13);
                                }
                                if (jSONObject31.has("preferences")) {
                                    jSONArray19 = jSONObject31.getJSONArray("preferences");
                                }
                            }
                        }
                        try {
                            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray19)) {
                                str12 = "sync";
                                str10 = "";
                                str37 = "OTT_DEFAULT_USER";
                                str9 = str43;
                            } else {
                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2 = f0Var.b;
                                Context context = f0Var.a;
                                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                                boolean z14 = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z14) {
                                    if (z14) {
                                        str9 = str43;
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str9, 0);
                                        str37 = "OTT_DEFAULT_USER";
                                    } else {
                                        str9 = str43;
                                        str37 = "OTT_DEFAULT_USER";
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str37, 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        str10 = "";
                                        String string14 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", str10);
                                        eVar2 = eVar2;
                                        str12 = "sync";
                                        StringBuilder sbA = u.a("activeprofileId = ", string14, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        String strP = dVar.p(string14);
                                        if (strP == null) {
                                            strP = dVar.o();
                                        }
                                        y.a(sbA, strP, context, 0, sharedPreferences);
                                    } else {
                                        str10 = "";
                                        i6 = 0;
                                    }
                                    string7 = eVar2.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string7)) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(string7);
                                    }
                                    boolean z15 = j == 0;
                                    z4 = z15;
                                    for (i = 0; i < jSONArray19.length(); i++) {
                                        JSONObject jSONObject32 = jSONArray19.getJSONObject(i);
                                        string3 = jSONObject32.getString("id");
                                        string4 = jSONObject32.getString("status");
                                        string5 = jSONObject32.getString("updatedAfterSync");
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                            z5 = false;
                                        } else {
                                            z5 = Boolean.parseBoolean(string5);
                                        }
                                        if (z5) {
                                            locale = Locale.ENGLISH;
                                            if (jSONObject29.has(string3.toUpperCase(locale))) {
                                                string6 = jSONObject29.getString(string3.toUpperCase(locale));
                                                if (jSONObject27.has(string6)) {
                                                    if (!"OPT_OUT".equalsIgnoreCase(string4) || "PENDING".equalsIgnoreCase(string4) || "EXPIRED".equalsIgnoreCase(string4) || "WITHDRAWN".equalsIgnoreCase(string4)) {
                                                        i5 = 0;
                                                    } else {
                                                        i5 = "ACTIVE".equalsIgnoreCase(string4) ? 1 : -1;
                                                    }
                                                    if (i5 == -1 && i5 != jSONObject27.getInt(string6)) {
                                                        OTLogger.a("OTData", 4, "Status setting to " + i5 + ", groupID = " + string6 + ", purpose id = " + string3);
                                                        jSONObject27.put(string6, i5);
                                                        z4 = true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    jSONObject2 = new JSONObject();
                                    if (jSONObject24.has("profile")) {
                                        jSONObject3 = jSONObject24.getJSONObject("profile");
                                        str13 = str12;
                                        if (jSONObject3.has(str13)) {
                                            jSONObject4 = jSONObject3.getJSONObject(str13);
                                            if (jSONObject4.has("parentToggleState")) {
                                                jSONObject2 = jSONObject4.getJSONObject("parentToggleState");
                                            }
                                        }
                                    }
                                    jSONArrayNames = jSONObject2.names();
                                    if (jSONArrayNames != null) {
                                        for (i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                                            string = jSONArrayNames.getString(i3);
                                            string2 = jSONObject2.getString(string);
                                            if (!"OPT_OUT".equalsIgnoreCase(string2) || "PENDING".equalsIgnoreCase(string2) || "EXPIRED".equalsIgnoreCase(string2) || "WITHDRAWN".equalsIgnoreCase(string2)) {
                                                i4 = 0;
                                            } else {
                                                i4 = "ACTIVE".equalsIgnoreCase(string2) ? 1 : -1;
                                            }
                                            if (jSONObject27.has(string)) {
                                                if (i4 == -1 && i4 != jSONObject27.getInt(string)) {
                                                    OTLogger.a("OTData", 4, "Parent status setting to " + i4 + ", groupID = " + string);
                                                    jSONObject27.put(string, i4);
                                                    z4 = true;
                                                }
                                            }
                                        }
                                    }
                                    x.a("saveSyncNotificationShowFlag: ", z4, 3, str39);
                                    if (z4) {
                                        i2 = 12;
                                    } else {
                                        i2 = 10;
                                    }
                                    f0Var = this;
                                    f0Var.b.b().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", i2).apply();
                                    D(jSONObject);
                                } else {
                                    i6 = 0;
                                    str10 = "";
                                    str37 = "OTT_DEFAULT_USER";
                                    str9 = str43;
                                }
                                str12 = "sync";
                                if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str9, i6) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str37, i6)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string15 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", str10);
                                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    String strP2 = dVar2.p(string15);
                                    if (strP2 == null) {
                                        strP2 = dVar2.o();
                                    }
                                    y.a(sb, strP2, context, 0, sharedPreferences);
                                }
                                string7 = eVar2.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string7)) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(string7);
                                }
                                if (j == 0) {
                                }
                                z4 = z15;
                                while (i < jSONArray19.length()) {
                                    JSONObject jSONObject33 = jSONArray19.getJSONObject(i);
                                    string3 = jSONObject33.getString("id");
                                    string4 = jSONObject33.getString("status");
                                    string5 = jSONObject33.getString("updatedAfterSync");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                        z5 = false;
                                    } else {
                                        z5 = Boolean.parseBoolean(string5);
                                    }
                                    if (z5) {
                                        locale = Locale.ENGLISH;
                                        if (jSONObject29.has(string3.toUpperCase(locale))) {
                                            string6 = jSONObject29.getString(string3.toUpperCase(locale));
                                            if (jSONObject27.has(string6)) {
                                                if ("OPT_OUT".equalsIgnoreCase(string4)) {
                                                    i5 = 0;
                                                } else {
                                                    i5 = 0;
                                                }
                                                if (i5 == -1) {
                                                }
                                            }
                                        }
                                    }
                                }
                                jSONObject2 = new JSONObject();
                                if (jSONObject24.has("profile")) {
                                    jSONObject3 = jSONObject24.getJSONObject("profile");
                                    str13 = str12;
                                    if (jSONObject3.has(str13)) {
                                        jSONObject4 = jSONObject3.getJSONObject(str13);
                                        if (jSONObject4.has("parentToggleState")) {
                                            jSONObject2 = jSONObject4.getJSONObject("parentToggleState");
                                        }
                                    }
                                }
                                jSONArrayNames = jSONObject2.names();
                                if (jSONArrayNames != null) {
                                    while (i3 < jSONArrayNames.length()) {
                                        string = jSONArrayNames.getString(i3);
                                        string2 = jSONObject2.getString(string);
                                        if ("OPT_OUT".equalsIgnoreCase(string2)) {
                                            i4 = 0;
                                        } else {
                                            i4 = 0;
                                        }
                                        if (jSONObject27.has(string)) {
                                            if (i4 == -1) {
                                            }
                                        }
                                    }
                                }
                                x.a("saveSyncNotificationShowFlag: ", z4, 3, str39);
                                if (z4) {
                                    i2 = 12;
                                } else {
                                    i2 = 10;
                                }
                                f0Var = this;
                                f0Var.b.b().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", i2).apply();
                                D(jSONObject);
                            }
                            D(jSONObject);
                        } catch (Exception e) {
                            c0.a(e, new StringBuilder("UCP profile sync, error message = "), 6, "OTData");
                        }
                        z4 = z15;
                        while (i < jSONArray19.length()) {
                            JSONObject jSONObject34 = jSONArray19.getJSONObject(i);
                            string3 = jSONObject34.getString("id");
                            string4 = jSONObject34.getString("status");
                            string5 = jSONObject34.getString("updatedAfterSync");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                                z5 = false;
                            } else {
                                z5 = Boolean.parseBoolean(string5);
                            }
                            if (z5) {
                                locale = Locale.ENGLISH;
                                if (jSONObject29.has(string3.toUpperCase(locale))) {
                                    string6 = jSONObject29.getString(string3.toUpperCase(locale));
                                    if (jSONObject27.has(string6)) {
                                        if ("OPT_OUT".equalsIgnoreCase(string4)) {
                                            i5 = 0;
                                        } else {
                                            i5 = 0;
                                        }
                                        if (i5 == -1) {
                                        }
                                    }
                                }
                            }
                        }
                        jSONObject2 = new JSONObject();
                        if (jSONObject24.has("profile")) {
                            jSONObject3 = jSONObject24.getJSONObject("profile");
                            str13 = str12;
                            if (jSONObject3.has(str13)) {
                                jSONObject4 = jSONObject3.getJSONObject(str13);
                                if (jSONObject4.has("parentToggleState")) {
                                    jSONObject2 = jSONObject4.getJSONObject("parentToggleState");
                                }
                            }
                        }
                        jSONArrayNames = jSONObject2.names();
                        if (jSONArrayNames != null) {
                            while (i3 < jSONArrayNames.length()) {
                                string = jSONArrayNames.getString(i3);
                                string2 = jSONObject2.getString(string);
                                if ("OPT_OUT".equalsIgnoreCase(string2)) {
                                    i4 = 0;
                                } else {
                                    i4 = 0;
                                }
                                if (jSONObject27.has(string)) {
                                    if (i4 == -1) {
                                    }
                                }
                            }
                        }
                        x.a("saveSyncNotificationShowFlag: ", z4, 3, str39);
                        if (z4) {
                            i2 = 12;
                        } else {
                            i2 = 10;
                        }
                        f0Var = this;
                        f0Var.b.b().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", i2).apply();
                    } else {
                        jSONObject24 = jSONObject;
                        str10 = "";
                        str37 = "OTT_DEFAULT_USER";
                        str9 = str43;
                    }
                    try {
                        if (f0Var.c.a.b().getInt("OT_MIGRATION_STATUS", 5) < 3) {
                            new i(f0Var.a).b(jSONObject27);
                        }
                    } catch (Exception e2) {
                        c0.a(e2, new StringBuilder("Migration Handler exception, error message = "), 6, "OTData");
                    }
                    z.a(jSONObject27, f0Var.b.b().edit(), "OTT_CONSENT_STATUS");
                    str36 = str36;
                }
                str11 = str8;
                if (jSONObject24.getJSONObject(str36).getJSONObject(str11).optBoolean("IsConsentLoggingEnabled")) {
                    f0Var.c.a.b().edit().putBoolean("OT_CONSENT_LOG_ENABLED", true).apply();
                    try {
                        if (z11 != f0Var.b.b().getBoolean("IS_IAB2_TEMPLATE", false)) {
                            Context context2 = f0Var.a;
                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, str37);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, str9);
                            eVar3.b().edit().putString("consentPayload", str10).apply();
                            Context context3 = f0Var.a;
                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str37);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str9);
                            eVar4.b().edit().putString("OT_CL_DEFAULT_PAYLOAD", str10).apply();
                        }
                        j0.i(jSONObject24, jSONArray16, f0Var.a);
                    } catch (Exception e3) {
                        c0.a(e3, new StringBuilder("could not parse consent logging data. Error message = "), 6, "OTData");
                    }
                } else {
                    OTLogger.a("OTData", 5, "Consent Logging not enabled");
                    f0Var.c.a.b().edit().putBoolean("OT_CONSENT_LOG_ENABLED", false).apply();
                }
                z3 = f0Var.h;
                if (jSONObject24.getJSONObject(str36).has(str11) && jSONObject24.getJSONObject(str36).getJSONObject(str11).has("Groups")) {
                    j0.j(jSONObject24, z3);
                }
                editorEdit.putString("OTT_FORMATTED_DATA_TO_RETURN", JSONObjectInstrumentation.toString(jSONObject24));
                editorEdit.apply();
                return z10;
            }
            str8 = "DomainData";
            if (jSONObject24.getJSONObject(str36).has(str11)) {
                j0.j(jSONObject24, z3);
            }
        } catch (JSONException e4) {
            b0.a(e4, new StringBuilder("error while formatting groups with err = "), 6, "AppDataParser");
        }
        str9 = ".OT_CMP_DEFAULT_USER";
        str10 = "";
        str11 = str8;
        if (jSONObject24.getJSONObject(str36).getJSONObject(str11).optBoolean("IsConsentLoggingEnabled")) {
            OTLogger.a("OTData", 5, "Consent Logging not enabled");
            f0Var.c.a.b().edit().putBoolean("OT_CONSENT_LOG_ENABLED", false).apply();
        } else {
            f0Var.c.a.b().edit().putBoolean("OT_CONSENT_LOG_ENABLED", true).apply();
            if (z11 != f0Var.b.b().getBoolean("IS_IAB2_TEMPLATE", false)) {
                Context context4 = f0Var.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, str37);
                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, str9);
                eVar5.b().edit().putString("consentPayload", str10).apply();
                Context context5 = f0Var.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, str37);
                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, str9);
                eVar6.b().edit().putString("OT_CL_DEFAULT_PAYLOAD", str10).apply();
            }
            j0.i(jSONObject24, jSONArray16, f0Var.a);
        }
        z3 = f0Var.h;
        editorEdit.putString("OTT_FORMATTED_DATA_TO_RETURN", JSONObjectInstrumentation.toString(jSONObject24));
        editorEdit.apply();
        return z10;
    }

    public final String t() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectM = this.c.m();
            JSONObject jSONObjectR = this.c.r();
            C(jSONObject, jSONObjectR);
            y(jSONObject, jSONObjectM);
            String string = this.b.b().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
            if (string == null) {
                return JSONObjectInstrumentation.toString(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject(string);
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = jSONObject2.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray2)) {
                jSONObject.put("Groups", jSONArray);
            } else {
                for (int i = 0; i < jSONArray2.length(); i++) {
                    h(jSONArray, jSONArray2, i);
                    jSONObject.put("Groups", jSONArray);
                }
            }
            j.c(jSONArray, this.b.b());
            if (jSONObjectR.has("LegIntSettings") && !jSONObjectR.isNull("LegIntSettings")) {
                jSONObject.put("LegIntSettings", jSONObjectR.getJSONObject("LegIntSettings"));
            }
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error on parsing preference center data. Error msg = "), 6, "OTData");
        }
    }

    public final void v(String str, boolean z) {
        if (z) {
            try {
                if (r(new JSONObject(str))) {
                    return;
                }
                new g(this.a).a();
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error while parsing ottWholeData, error = "), 6, "OTData");
            }
        }
    }

    public final void w(JSONArray jSONArray, boolean z, JSONObject jSONObject) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            k(jSONArray, jSONObject, i);
        }
        if (z) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b.b().edit();
        editorEdit.putString("OTT_CONSENT_STATUS", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        String string = this.b.b().getString("OT_IAB_DEFAULT_AVL", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            editorEdit.putString("OT_IAB_ACTIVE_VENDORLIST", string);
        }
        editorEdit.apply();
    }

    public final void x(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
        if (jSONObject2.has("MobileData")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("MobileData");
            k0 k0Var = this.i;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = this.b;
            k0Var.getClass();
            String string = eVar.b().getString("OT_TEMPLATE_TYPE", "");
            String str = com.onetrust.otpublishers.headless.Internal.d.v(string) ? "" : string;
            if (("IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str)) && !jSONObject3.optJSONObject("ccpaData").optBoolean("computeCCPA")) {
                new m0(this.a).e();
            }
        }
    }

    public final void z() {
        String string = this.b.b().getString("OTT_CONSENT_STATUS", "");
        String string2 = this.b.b().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string3 = this.b.b().getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject = new JSONObject(string);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                JSONArray jSONArrayNames = new JSONObject(string2).names();
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        jSONObject.put(jSONArrayNames.getString(i), 1);
                    }
                }
            }
            new l0(this.a).e(jSONObject);
            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                return;
            }
            new l0(this.a).d(new JSONObject(string3));
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while broadcasting default consent values : "), 6, "OTData");
        }
    }
}
