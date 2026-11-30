package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class j0 {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;

    public j0(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        this.a = eVar;
    }

    public static void b(SharedPreferences sharedPreferences, JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Models.d dVar) {
        long j;
        if (jSONObject.has("DomainData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("DomainData");
            f("culture data : ", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
            sharedPreferences.edit().putString("OTT_CULTURE_DOMAIN_DATA", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
            if (jSONObject2.has("LastReconsentDate")) {
                String string = dVar.b.getString("OTT_LAST_RE_CONSENT_DATE", String.valueOf(-1L));
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    OTLogger.a("ShowBanner", 4, "Last re-consent date not initialized, it will be set once OT SDK initialized.");
                    j = -1;
                } else {
                    j = Long.parseLong(string);
                }
                if (j == -1) {
                    String string2 = !jSONObject2.isNull("LastReconsentDate") ? jSONObject2.get("LastReconsentDate").toString() : "";
                    OTLogger.a("ShowBanner", 4, "Initializing the last re-consent date to - " + string2);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2) || jSONObject2.isNull("LastReconsentDate")) {
                        h0.a(dVar.b, "OTT_LAST_RE_CONSENT_DATE", "0");
                    } else {
                        h0.a(dVar.b, "OTT_LAST_RE_CONSENT_DATE", string2);
                    }
                }
            }
            sharedPreferences.edit().putBoolean("IS_IAB2_V2_TEMPLATE_FLAG", com.onetrust.otpublishers.headless.Internal.d.x(jSONObject2.optString("IabType"))).apply();
        }
    }

    public static void c(e eVar, String str, boolean z) {
        if (z) {
            return;
        }
        eVar.getClass();
        OTLogger.a("GoogleVendorHelper", 3, "Google Vendor list Api called ");
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new d(eVar, null));
    }

    public static void d(com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, JSONObject jSONObject) {
        if (jSONObject.has("IABDataCategories")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("IABDataCategories");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject2.put(jSONObject3.getString("Id"), jSONObject3);
                }
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on parsing data categories from culture data. Error : "), 6, "AppDataParser");
            }
            gVar.getClass();
            OTLogger.a("IAB2V2Flow", 3, "Setting saveDataDeclarationCategories = " + JSONObjectInstrumentation.toString(jSONObject2));
            z.a(jSONObject2, gVar.a.b().edit(), "OT_DATA_DECLARATION_CATEGORIES");
        }
    }

    public static void e(final String str, final e eVar) {
        String proxyDomainURLString;
        MalformedURLException e;
        w.a("IAB template and google vendors enabled, fetching global google vendors from url : ", 3, str, "AppDataParser");
        OTNetworkRequestCallback oTNetworkRequestCallback = null;
        try {
            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.GoogleVendors(new URL(str)));
            if (!proxyDomainURLString.isEmpty()) {
                try {
                    oTNetworkRequestCallback = new OTNetworkRequestCallback() { // from class: com.onetrust.otpublishers.headless.Internal.Helper.i0
                        @Override // com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback
                        public final void onCompletion(boolean z) {
                            j0.c(eVar, str, z);
                        }
                    };
                } catch (MalformedURLException e2) {
                    e = e2;
                    OTLogger.a("AppDataParser", 6, "Error on getting google vendor list url : " + e.getMessage());
                }
                str = proxyDomainURLString;
            }
        } catch (MalformedURLException e3) {
            proxyDomainURLString = str;
            e = e3;
        }
        OTLogger.a("GoogleVendorHelper", 3, "Google Vendor list Api called ");
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new d(eVar, oTNetworkRequestCallback));
    }

    public static void f(String str, String str2) {
        OTLogger.a("AppDataParser", 3, str + str2);
    }

    public static void g(JSONArray jSONArray, JSONObject jSONObject, int i, boolean z) throws JSONException {
        if (!(jSONObject.getBoolean("IsIabPurpose") && jSONObject.getBoolean("ShowInPopup") && k0.i(jSONObject, z)) && jSONObject.getJSONArray("FirstPartyCookies").length() <= 0) {
            return;
        }
        if (jSONArray.getJSONObject(i).has("SubGroups")) {
            jSONArray.getJSONObject(i).getJSONArray("SubGroups").put(jSONObject);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONObject);
        jSONArray.getJSONObject(i).put("SubGroups", jSONArray2);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    public static void h(JSONObject jSONObject, Context context, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar) {
        JSONObject jSONObject2;
        boolean z;
        int iA;
        if (jSONObject.has("MobileData")) {
            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject.getJSONObject("MobileData"))) {
                OTLogger.a("OneTrust", 3, "Cannot parse General Vendor data because data is corrupt");
                return;
            }
            JSONObject jSONObjectH = new com.onetrust.otpublishers.headless.UI.UIProperty.t(context).h();
            if (jSONObjectH.has("generalVendors")) {
                JSONObject jSONObject3 = jSONObjectH.getJSONObject("generalVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL);
                    boolean zOptBoolean = jSONObject4.optBoolean("show");
                    gVar.c.f(zOptBoolean);
                    OTLogger.a("GeneralVendors", 3, "General Vendors configured : " + zOptBoolean);
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("vendorDetails");
                    if (!zOptBoolean || com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                        return;
                    }
                    boolean zOptBoolean2 = jSONObject4.optBoolean("vendorLevelOptOut");
                    gVar.c.g(zOptBoolean2);
                    OTLogger.a("GeneralVendors", 3, "General Vendors toggle configured : " + zOptBoolean2);
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(context);
                    try {
                        JSONArray jSONArrayNames = jSONObjectOptJSONObject.names();
                        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                            return;
                        }
                        JSONObject jSONObjectB = gVar.c.b();
                        for (int i = 0; i < jSONArrayNames.length(); i++) {
                            String string = jSONArrayNames.getString(i);
                            JSONObject jSONObject5 = jSONObjectOptJSONObject.getJSONObject(string);
                            String string2 = jSONObject5.getString("Id");
                            if (!jSONObjectB.has(string)) {
                                JSONArray jSONArrayNames2 = jSONObjectB.names();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= jSONObjectB.length()) {
                                        jSONObject2 = null;
                                        break;
                                    }
                                    JSONObject jSONObject6 = jSONObjectB.getJSONObject(jSONArrayNames2.getString(i2));
                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject6) && jSONObject6.getString("Id").equalsIgnoreCase(string2)) {
                                        jSONObject2 = jSONObject6;
                                        break;
                                    }
                                    i2++;
                                }
                            } else {
                                jSONObject2 = jSONObjectB.getJSONObject(string);
                            }
                            if (jSONObject2 == null) {
                                iA = s0.a(jSONObject5, zOptBoolean2, -1, gVar, oTPublishersHeadlessSDK);
                            } else if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2) || !jSONObject2.has("CookiesCategoryIds")) {
                                if (jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE) == -1 || !zOptBoolean2) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                iA = s0.a(jSONObject5, z, jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE), gVar, oTPublishersHeadlessSDK);
                            } else {
                                JSONArray jSONArray = jSONObject2.getJSONArray("CookiesCategoryIds");
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= jSONArray.length()) {
                                        if (jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE) == -1) {
                                            z = false;
                                        } else {
                                            z = false;
                                        }
                                        iA = s0.a(jSONObject5, z, jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE), gVar, oTPublishersHeadlessSDK);
                                    } else if (gVar.l(jSONArray.getString(i3).trim())) {
                                        iA = 2;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                            jSONObject5.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(iA));
                        }
                        OTLogger.a("GeneralVendors", 4, "General Vendors saved as " + jSONObjectOptJSONObject);
                        gVar.c.d(JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
                    } catch (JSONException e) {
                        g0.a("error while parsing General Vendor data: ", e, 6, "GeneralVendors");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:102:0x0264 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0266  */
    /* JADX WARN: Code duplicated, block: B:104:0x0268  */
    /* JADX WARN: Code duplicated, block: B:108:0x0272  */
    /* JADX WARN: Code duplicated, block: B:109:0x0274  */
    /* JADX WARN: Code duplicated, block: B:111:0x0278  */
    /* JADX WARN: Code duplicated, block: B:112:0x027f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0296  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x02ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:122:0x02af  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x02bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:136:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:13:0x0082  */
    /* JADX WARN: Code duplicated, block: B:15:0x0086  */
    /* JADX WARN: Code duplicated, block: B:16:0x008d  */
    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX WARN: Code duplicated, block: B:20:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x012d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0130  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:48:0x013d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0154  */
    /* JADX WARN: Code duplicated, block: B:53:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0163  */
    /* JADX WARN: Code duplicated, block: B:55:0x016b  */
    /* JADX WARN: Code duplicated, block: B:58:0x017e  */
    /* JADX WARN: Code duplicated, block: B:61:0x019f  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0215  */
    /* JADX WARN: Code duplicated, block: B:81:0x021b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0222  */
    /* JADX WARN: Code duplicated, block: B:85:0x0234  */
    /* JADX WARN: Code duplicated, block: B:88:0x0241 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0246 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0248  */
    /* JADX WARN: Code duplicated, block: B:92:0x024a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0254  */
    /* JADX WARN: Code duplicated, block: B:98:0x025b  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x017e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x01fb, please report this as an issue */
    public static void i(JSONObject jSONObject, JSONArray jSONArray, Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        String string;
        String str;
        SharedPreferences sharedPreferences2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Models.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        SharedPreferences sharedPreferences4;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        String string3;
        SharedPreferences sharedPreferences5;
        SharedPreferences sharedPreferences6;
        SharedPreferences sharedPreferences7;
        String string4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Models.a aVar4 = new com.onetrust.otpublishers.headless.Internal.Models.a();
        com.onetrust.otpublishers.headless.Internal.Models.b bVar = new com.onetrust.otpublishers.headless.Internal.Models.b();
        if (jSONObject.getJSONObject("culture").getJSONObject("CommonData").has("ConsentIntegration")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("culture").getJSONObject("CommonData").getJSONObject("ConsentIntegration");
            SharedPreferences sharedPreferences8 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
            String str2 = "";
            if (z5) {
                if (a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences8, string5);
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                    z = false;
                }
            }
            SharedPreferences sharedPreferences9 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z6) {
                if (a0.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                    hVar2 = hVar;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences9, string6);
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar2;
                } else {
                    sharedPreferences = sharedPreferences8;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (jSONObject2 == null) {
                    string = jSONObject2.toString();
                } else {
                    string = JSONObjectInstrumentation.toString(jSONObject2);
                }
                editorEdit.putString("OT_CONSENT_INTEGRATION_DATA", string).apply();
                str = "AppDataParser";
                if (jSONObject2.optString("ConsentApi") != null) {
                    OTLogger.a("AppDataParser", 4, "error while constructing consent payload");
                    return;
                }
                sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                try {
                    if (z2) {
                        if (z2) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            aVar2 = aVar4;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string7);
                            z3 = true;
                        }
                        hVar3 = null;
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5 = aVar3;
                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z4) {
                            if (z4) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string8);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                                sharedPreferences4 = aVar5;
                            } else if (z3) {
                                sharedPreferences4 = hVar3;
                            } else {
                                sharedPreferences4 = sharedPreferences2;
                            }
                            string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            if (string2 == null) {
                                string2 = "";
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                    string3 = UUID.randomUUID().toString();
                                    v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                                }
                                str2 = string3;
                                if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                                    sharedPreferences5 = aVar5;
                                } else if (z3) {
                                    sharedPreferences5 = hVar3;
                                } else {
                                    sharedPreferences5 = sharedPreferences2;
                                }
                                h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                                if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                                    sharedPreferences6 = aVar5;
                                } else if (z3) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences2;
                                }
                                sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                            } else {
                                if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                                    sharedPreferences7 = aVar5;
                                } else if (z3) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences2;
                                }
                                string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                if (string4 != null) {
                                    str2 = string4;
                                }
                            }
                            bVar.c = str2;
                            bVar.b = jSONArray;
                            bVar.a = jSONObject2.optString("RequestInformation");
                            com.onetrust.otpublishers.headless.Internal.Models.a aVar6 = aVar2;
                            aVar6.a = jSONObject2.optString("ConsentApi");
                            aVar6.b = bVar;
                            new q0(context).c(aVar6);
                        }
                        sharedPreferences2 = sharedPreferences2;
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z3) {
                                sharedPreferences4 = hVar3;
                            } else {
                                sharedPreferences4 = sharedPreferences2;
                            }
                        } else if (z3) {
                            sharedPreferences4 = hVar3;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                        string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                        if (string2 == null) {
                            string2 = "";
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z3) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences2;
                                }
                            } else if (z3) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences2;
                            }
                            string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            if (string4 != null) {
                                str2 = string4;
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                string3 = UUID.randomUUID().toString();
                                v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                            }
                            str2 = string3;
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z3) {
                                    sharedPreferences5 = hVar3;
                                } else {
                                    sharedPreferences5 = sharedPreferences2;
                                }
                            } else if (z3) {
                                sharedPreferences5 = hVar3;
                            } else {
                                sharedPreferences5 = sharedPreferences2;
                            }
                            h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z3) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences2;
                                }
                            } else if (z3) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences2;
                            }
                            sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                        }
                        bVar.c = str2;
                        bVar.b = jSONArray;
                        bVar.a = jSONObject2.optString("RequestInformation");
                        com.onetrust.otpublishers.headless.Internal.Models.a aVar7 = aVar2;
                        aVar7.a = jSONObject2.optString("ConsentApi");
                        aVar7.b = bVar;
                        new q0(context).c(aVar7);
                    }
                    str = "AppDataParser";
                    if (z4) {
                        if (z4) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string9);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z3) {
                                sharedPreferences4 = hVar3;
                            } else {
                                sharedPreferences4 = sharedPreferences2;
                            }
                        } else if (z3) {
                            sharedPreferences4 = hVar3;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                        string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                        if (string2 == null) {
                            string2 = "";
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z3) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences2;
                                }
                            } else if (z3) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences2;
                            }
                            string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            if (string4 != null) {
                                str2 = string4;
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                string3 = UUID.randomUUID().toString();
                                v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                            }
                            str2 = string3;
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z3) {
                                    sharedPreferences5 = hVar3;
                                } else {
                                    sharedPreferences5 = sharedPreferences2;
                                }
                            } else if (z3) {
                                sharedPreferences5 = hVar3;
                            } else {
                                sharedPreferences5 = sharedPreferences2;
                            }
                            h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z3) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences2;
                                }
                            } else if (z3) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences2;
                            }
                            sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                        }
                        bVar.c = str2;
                        bVar.b = jSONArray;
                        bVar.a = jSONObject2.optString("RequestInformation");
                        com.onetrust.otpublishers.headless.Internal.Models.a aVar8 = aVar2;
                        aVar8.a = jSONObject2.optString("ConsentApi");
                        aVar8.b = bVar;
                        new q0(context).c(aVar8);
                    }
                    sharedPreferences2 = sharedPreferences2;
                    new q0(context).c(aVar8);
                } catch (Exception unused) {
                    OTLogger.a(str, 4, "could not construct consent logging data");
                    return;
                }
                aVar2 = aVar4;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                    z3 = true;
                } else {
                    aVar3 = null;
                    z3 = false;
                    hVar3 = null;
                }
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar9 = aVar3;
                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z3) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                } else if (z3) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences2;
                }
                string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string2 == null) {
                    string2 = "";
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences2;
                    }
                    string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string4 != null) {
                        str2 = string4;
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        string3 = UUID.randomUUID().toString();
                        v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                    }
                    str2 = string3;
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences5 = hVar3;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences5 = hVar3;
                    } else {
                        sharedPreferences5 = sharedPreferences2;
                    }
                    h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences2;
                    }
                    sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                }
                bVar.c = str2;
                bVar.b = jSONArray;
                bVar.a = jSONObject2.optString("RequestInformation");
                com.onetrust.otpublishers.headless.Internal.Models.a aVar10 = aVar2;
                aVar10.a = jSONObject2.optString("ConsentApi");
                aVar10.b = bVar;
            } else {
                aVar = aVar;
            }
            hVar2 = hVar;
            if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z) {
                    sharedPreferences = hVar2;
                } else {
                    sharedPreferences = sharedPreferences8;
                }
            } else if (z) {
                sharedPreferences = hVar2;
            } else {
                sharedPreferences = sharedPreferences8;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            if (jSONObject2 == null) {
                string = jSONObject2.toString();
            } else {
                string = JSONObjectInstrumentation.toString(jSONObject2);
            }
            editorEdit2.putString("OT_CONSENT_INTEGRATION_DATA", string).apply();
            str = "AppDataParser";
            if (jSONObject2.optString("ConsentApi") != null) {
                OTLogger.a("AppDataParser", 4, "error while constructing consent payload");
                return;
            }
            sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z2) {
                if (z2) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    aVar2 = aVar4;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string10);
                    z3 = true;
                }
                hVar3 = null;
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar11 = aVar3;
                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z4) {
                    if (z4) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences4 = hVar3;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                    string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string2 == null) {
                        string2 = "";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z3) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences2;
                            }
                        } else if (z3) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences2;
                        }
                        string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                        if (string4 != null) {
                            str2 = string4;
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            string3 = UUID.randomUUID().toString();
                            v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                        }
                        str2 = string3;
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z3) {
                                sharedPreferences5 = hVar3;
                            } else {
                                sharedPreferences5 = sharedPreferences2;
                            }
                        } else if (z3) {
                            sharedPreferences5 = hVar3;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                        h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z3) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences2;
                            }
                        } else if (z3) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences2;
                        }
                        sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                    }
                    bVar.c = str2;
                    bVar.b = jSONArray;
                    bVar.a = jSONObject2.optString("RequestInformation");
                    com.onetrust.otpublishers.headless.Internal.Models.a aVar12 = aVar2;
                    aVar12.a = jSONObject2.optString("ConsentApi");
                    aVar12.b = bVar;
                    new q0(context).c(aVar12);
                }
                sharedPreferences2 = sharedPreferences2;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z3) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                } else if (z3) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences2;
                }
                string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string2 == null) {
                    string2 = "";
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences2;
                    }
                    string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string4 != null) {
                        str2 = string4;
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        string3 = UUID.randomUUID().toString();
                        v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                    }
                    str2 = string3;
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences5 = hVar3;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences5 = hVar3;
                    } else {
                        sharedPreferences5 = sharedPreferences2;
                    }
                    h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences2;
                    }
                    sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                }
                bVar.c = str2;
                bVar.b = jSONArray;
                bVar.a = jSONObject2.optString("RequestInformation");
                com.onetrust.otpublishers.headless.Internal.Models.a aVar13 = aVar2;
                aVar13.a = jSONObject2.optString("ConsentApi");
                aVar13.b = bVar;
                new q0(context).c(aVar13);
            }
            str = "AppDataParser";
            aVar2 = aVar4;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar3 = null;
                z3 = true;
            } else {
                aVar3 = null;
                z3 = false;
                hVar3 = null;
            }
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar14 = aVar3;
            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            z4 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z4) {
                if (z4) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string12 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string12);
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z3) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                } else if (z3) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences2;
                }
                string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string2 == null) {
                    string2 = "";
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences2;
                    }
                    string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string4 != null) {
                        str2 = string4;
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        string3 = UUID.randomUUID().toString();
                        v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                    }
                    str2 = string3;
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences5 = hVar3;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences5 = hVar3;
                    } else {
                        sharedPreferences5 = sharedPreferences2;
                    }
                    h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences2;
                        }
                    } else if (z3) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences2;
                    }
                    sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                }
                bVar.c = str2;
                bVar.b = jSONArray;
                bVar.a = jSONObject2.optString("RequestInformation");
                com.onetrust.otpublishers.headless.Internal.Models.a aVar15 = aVar2;
                aVar15.a = jSONObject2.optString("ConsentApi");
                aVar15.b = bVar;
                new q0(context).c(aVar15);
            }
            sharedPreferences2 = sharedPreferences2;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z3) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences2;
                }
            } else if (z3) {
                sharedPreferences4 = hVar3;
            } else {
                sharedPreferences4 = sharedPreferences2;
            }
            string2 = sharedPreferences4.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
            if (string2 == null) {
                string2 = "";
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z3) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences2;
                    }
                } else if (z3) {
                    sharedPreferences7 = hVar3;
                } else {
                    sharedPreferences7 = sharedPreferences2;
                }
                string4 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string4 != null) {
                    str2 = string4;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                string3 = eVar4.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                    string3 = UUID.randomUUID().toString();
                    v.a(eVar4, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                }
                str2 = string3;
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z3) {
                        sharedPreferences5 = hVar3;
                    } else {
                        sharedPreferences5 = sharedPreferences2;
                    }
                } else if (z3) {
                    sharedPreferences5 = hVar3;
                } else {
                    sharedPreferences5 = sharedPreferences2;
                }
                h0.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z3) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences2;
                    }
                } else if (z3) {
                    sharedPreferences6 = hVar3;
                } else {
                    sharedPreferences6 = sharedPreferences2;
                }
                sharedPreferences6.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
            }
            bVar.c = str2;
            bVar.b = jSONArray;
            bVar.a = jSONObject2.optString("RequestInformation");
            com.onetrust.otpublishers.headless.Internal.Models.a aVar16 = aVar2;
            aVar16.a = jSONObject2.optString("ConsentApi");
            aVar16.b = bVar;
            new q0(context).c(aVar16);
        }
    }

    public static void j(JSONObject jSONObject, boolean z) {
        JSONArray jSONArray = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
        for (int i = 0; i < jSONArray.length(); i++) {
            if (!jSONArray.getJSONObject(i).getString("Parent").isEmpty()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                String string = jSONArray.getJSONObject(i).getString("Parent");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        if (string.equals(jSONArray.getJSONObject(i2).optString("CustomGroupId"))) {
                            g(jSONArray, jSONObject2, i2, z);
                        }
                    } catch (JSONException e) {
                        b0.a(e, new StringBuilder("error while moving subgroups with err = "), 6, "AppDataParser");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x026b  */
    /* JADX WARN: Code duplicated, block: B:105:0x026f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0275  */
    /* JADX WARN: Code duplicated, block: B:109:0x0286  */
    /* JADX WARN: Code duplicated, block: B:110:0x0293  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:38:0x0107  */
    /* JADX WARN: Code duplicated, block: B:57:0x017e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0182  */
    /* JADX WARN: Code duplicated, block: B:60:0x0188  */
    /* JADX WARN: Code duplicated, block: B:63:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c  */
    public final void a(SharedPreferences sharedPreferences, JSONObject jSONObject, Context context, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, boolean z, boolean z2) {
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        String string;
        if (jSONObject.has("domain")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("domain");
            sharedPreferences.edit().putString("OTT_DOMAIN_DATA", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
            JSONObject jSONObject3 = jSONObject.getJSONObject("domain");
            f("domain info : ", jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3));
            if (jSONObject2.has("SyncGroupId") && !jSONObject2.isNull("SyncGroupId")) {
                f("Sync groupID : ", jSONObject2.get("SyncGroupId").toString());
                sharedPreferences.edit().putString("OT_SYNC_GROUP_ID", jSONObject2.get("SyncGroupId").toString()).apply();
            }
            if (jSONObject2.has("ScriptType")) {
                String string2 = jSONObject2.getString("ScriptType");
                sharedPreferences.edit().putString("OT_SCRIPT_TYPE", string2).apply();
                f("SCRIPT_TYPE ", string2);
            }
            e eVar4 = new e(context);
            JSONObject jSONObjectY = gVar.y();
            boolean z6 = false;
            if (jSONObjectY.has("preferenceCenterData")) {
                JSONObject jSONObject4 = jSONObjectY.getJSONObject("preferenceCenterData");
                if (jSONObject4.has("googleVendors")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("googleVendors");
                    if (jSONObject5.has(OTVendorListMode.GENERAL)) {
                        z3 = jSONObject5.getJSONObject(OTVendorListMode.GENERAL).getBoolean("show");
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            x.a("Is google vendors enabled ? = ", z3, 3, "AppDataParser");
            this.a.b().edit().putBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", z3).apply();
            if (z3) {
                if (jSONObject2.has("GoogleData")) {
                    String string3 = jSONObject2.getString("GoogleData");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        string = null;
                    } else {
                        JSONObject jSONObject6 = new JSONObject(string3);
                        if (jSONObject6.has("googleVendorListUrl")) {
                            string = jSONObject6.getString("googleVendorListUrl");
                        } else {
                            string = null;
                        }
                    }
                    h0.a(sharedPreferences, "OT_GOOGLE_VENDOR_DATA", string3);
                } else {
                    string = null;
                }
                if (z2 && !com.onetrust.otpublishers.headless.Internal.d.v(string) && z) {
                    e(string, eVar4);
                    return;
                }
                return;
            }
            if (z) {
                PreferenceManager.getDefaultSharedPreferences(context).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "").apply();
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z7 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z7) {
                    if (a0.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string4);
                        z4 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                            aVar = null;
                        } else {
                            z4 = false;
                            aVar = null;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z4 = true;
                        aVar = null;
                    } else {
                        z4 = false;
                        aVar = null;
                        hVar = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z4) {
                    sharedPreferences2 = aVar;
                } else if (z4) {
                    sharedPreferences2 = hVar;
                }
                h0.a(sharedPreferences2, "OT_GOOGLE_VENDOR_DATA", "");
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z8 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z8) {
                    if (a0.a(Boolean.FALSE, (z8 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string5);
                        z5 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z5 = true;
                            aVar2 = null;
                        } else {
                            z5 = false;
                            aVar2 = null;
                        }
                    }
                    hVar2 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z5 = true;
                        aVar2 = null;
                    } else {
                        z5 = false;
                        aVar2 = null;
                        hVar2 = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z5) {
                    sharedPreferences3 = aVar2;
                } else if (z5) {
                    sharedPreferences3 = hVar2;
                }
                h0.a(sharedPreferences3, "OT_GOOGLE_GVL_COMPLETE_OBJECT", "");
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z9 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z9) {
                    if (a0.a(Boolean.FALSE, (z9 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string6);
                        z6 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z6 = true;
                            aVar3 = null;
                        } else {
                            aVar3 = null;
                        }
                    }
                    hVar3 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z6 = true;
                        aVar3 = null;
                    } else {
                        aVar3 = null;
                        hVar3 = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z6) {
                    sharedPreferences4 = aVar3;
                } else if (z6) {
                    sharedPreferences4 = hVar3;
                }
                h0.a(sharedPreferences4, "OT_GOOGLE_ACTIVE_VENDOR_LIST", "");
            }
        }
    }
}
