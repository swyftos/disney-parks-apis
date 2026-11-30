package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.assaabloy.mobilekeys.api.EndpointInfo;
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

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0166p {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;

    public C0166p(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        this.a = eVar;
    }

    public static void a(SharedPreferences sharedPreferences, JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Models.d dVar) {
        long j;
        if (jSONObject.has("DomainData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("DomainData");
            boolean z = jSONObject2 instanceof JSONObject;
            a("culture data : ", !z ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
            sharedPreferences.edit().putString("OTT_CULTURE_DOMAIN_DATA", !z ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
            if (jSONObject2.has("LastReconsentDate")) {
                String string = dVar.b.getString("OTT_LAST_RE_CONSENT_DATE", String.valueOf(-1L));
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    OTLogger.a("ShowBanner", 4, "Last re-consent date not initialized, it will be set once OT SDK initialized.");
                    j = -1;
                } else {
                    j = Long.parseLong(string);
                }
                if (j == -1) {
                    String string2 = !jSONObject2.isNull("LastReconsentDate") ? jSONObject2.get("LastReconsentDate").toString() : "";
                    OTLogger.a("ShowBanner", 4, "Initializing the last re-consent date to - " + string2);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2) || jSONObject2.isNull("LastReconsentDate")) {
                        C0165o.a(dVar.b, "OTT_LAST_RE_CONSENT_DATE", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                    } else {
                        C0165o.a(dVar.b, "OTT_LAST_RE_CONSENT_DATE", string2);
                    }
                }
            }
            sharedPreferences.edit().putBoolean("IS_IAB2_V2_TEMPLATE_FLAG", com.onetrust.otpublishers.headless.Internal.d.e(jSONObject2.optString("IabType"))).apply();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0275  */
    /* JADX WARN: Code duplicated, block: B:103:0x0279  */
    /* JADX WARN: Code duplicated, block: B:104:0x027f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0290  */
    /* JADX WARN: Code duplicated, block: B:108:0x029d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0188  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0192  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0203  */
    /* JADX WARN: Code duplicated, block: B:81:0x0209  */
    /* JADX WARN: Code duplicated, block: B:84:0x021a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0226  */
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
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        String string;
        if (jSONObject.has("domain")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("domain");
            sharedPreferences.edit().putString("OTT_DOMAIN_DATA", !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
            JSONObject jSONObject3 = jSONObject.getJSONObject("domain");
            a("domain info : ", !(jSONObject3 instanceof JSONObject) ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3));
            if (jSONObject2.has("SyncGroupId") && !jSONObject2.isNull("SyncGroupId")) {
                a("Sync groupID : ", jSONObject2.get("SyncGroupId").toString());
                sharedPreferences.edit().putString("OT_SYNC_GROUP_ID", jSONObject2.get("SyncGroupId").toString()).apply();
            }
            if (jSONObject2.has("ScriptType")) {
                String string2 = jSONObject2.getString("ScriptType");
                sharedPreferences.edit().putString("OT_SCRIPT_TYPE", string2).apply();
                a("SCRIPT_TYPE ", string2);
            }
            D d = new D(context);
            JSONObject jSONObjectI = gVar.i();
            boolean z6 = false;
            if (jSONObjectI.has("preferenceCenterData")) {
                JSONObject jSONObject4 = jSONObjectI.getJSONObject("preferenceCenterData");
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
            C0155e.a("Is google vendors enabled ? = ", z3, 3, "AppDataParser");
            this.a.b().edit().putBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", z3).apply();
            if (z3) {
                if (jSONObject2.has("GoogleData")) {
                    String string3 = jSONObject2.getString("GoogleData");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                        string = null;
                    } else {
                        JSONObject jSONObject6 = new JSONObject(string3);
                        if (jSONObject6.has("googleVendorListUrl")) {
                            string = jSONObject6.getString("googleVendorListUrl");
                        } else {
                            string = null;
                        }
                    }
                    C0165o.a(sharedPreferences, "OT_GOOGLE_VENDOR_DATA", string3);
                } else {
                    string = null;
                }
                if (z2 && !com.onetrust.otpublishers.headless.Internal.d.d(string) && z) {
                    a(string, d);
                    return;
                }
                return;
            }
            if (z) {
                PreferenceManager.getDefaultSharedPreferences(context).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "").apply();
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z7) {
                    if (z7) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string4);
                        z4 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z4 = true;
                        aVar = null;
                    } else {
                        z4 = false;
                        aVar = null;
                        hVar = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z4) {
                    sharedPreferences2 = aVar;
                } else if (z4) {
                    sharedPreferences2 = hVar;
                }
                C0165o.a(sharedPreferences2, "OT_GOOGLE_VENDOR_DATA", "");
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z8) {
                    if (z8) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string5);
                        z5 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z5 = true;
                        aVar2 = null;
                    } else {
                        z5 = false;
                        aVar2 = null;
                        hVar2 = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z5) {
                    sharedPreferences3 = aVar2;
                } else if (z5) {
                    sharedPreferences3 = hVar2;
                }
                C0165o.a(sharedPreferences3, "OT_GOOGLE_GVL_COMPLETE_OBJECT", "");
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z9) {
                    if (z9) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string6);
                        z6 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z6 = true;
                            aVar3 = null;
                        } else {
                            aVar3 = null;
                        }
                    }
                    hVar3 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z6 = true;
                        aVar3 = null;
                    } else {
                        aVar3 = null;
                        hVar3 = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z6) {
                    sharedPreferences4 = aVar3;
                } else if (z6) {
                    sharedPreferences4 = hVar3;
                }
                C0165o.a(sharedPreferences4, "OT_GOOGLE_ACTIVE_VENDOR_LIST", "");
            }
        }
    }

    public static void a(String str, String str2) {
        OTLogger.a("AppDataParser", 3, str + str2);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    public static void a(JSONObject jSONObject, Context context, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar) {
        String string;
        JSONObject jSONObject2;
        boolean z;
        int iA;
        if (jSONObject.has("MobileData")) {
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.getJSONObject("MobileData"))) {
                OTLogger.a("OneTrust", 3, "Cannot parse General Vendor data because data is corrupt");
                return;
            }
            JSONObject jSONObjectA = new com.onetrust.otpublishers.headless.UI.UIProperty.o(context).a();
            if (jSONObjectA.has("generalVendors")) {
                JSONObject jSONObject3 = jSONObjectA.getJSONObject("generalVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL);
                    boolean zOptBoolean = jSONObject4.optBoolean("show");
                    gVar.c.a(zOptBoolean);
                    OTLogger.a("GeneralVendors", 3, "General Vendors configured : " + zOptBoolean);
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("vendorDetails");
                    if (!zOptBoolean || com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                        return;
                    }
                    boolean zOptBoolean2 = jSONObject4.optBoolean("vendorLevelOptOut");
                    gVar.c.b(zOptBoolean2);
                    OTLogger.a("GeneralVendors", 3, "General Vendors toggle configured : " + zOptBoolean2);
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(context);
                    try {
                        JSONArray jSONArrayNames = jSONObjectOptJSONObject.names();
                        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                            return;
                        }
                        JSONObject jSONObjectA2 = gVar.c.a();
                        for (int i = 0; i < jSONArrayNames.length(); i++) {
                            String string2 = jSONArrayNames.getString(i);
                            JSONObject jSONObject5 = jSONObjectOptJSONObject.getJSONObject(string2);
                            String string3 = jSONObject5.getString("Id");
                            if (jSONObjectA2.has(string2)) {
                                jSONObject2 = jSONObjectA2.getJSONObject(string2);
                            } else {
                                JSONArray jSONArrayNames2 = jSONObjectA2.names();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= jSONObjectA2.length()) {
                                        jSONObject2 = null;
                                        break;
                                    }
                                    JSONObject jSONObject6 = jSONObjectA2.getJSONObject(jSONArrayNames2.getString(i2));
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject6) && jSONObject6.getString("Id").equalsIgnoreCase(string3)) {
                                        jSONObject2 = jSONObject6;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            if (jSONObject2 == null) {
                                iA = y.a(jSONObject5, zOptBoolean2, -1, gVar, oTPublishersHeadlessSDK);
                            } else if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2) && jSONObject2.has("CookiesCategoryIds")) {
                                JSONArray jSONArray = jSONObject2.getJSONArray("CookiesCategoryIds");
                                int i3 = 0;
                                while (true) {
                                    if (i3 < jSONArray.length()) {
                                        if (gVar.b(jSONArray.getString(i3).trim())) {
                                            iA = 2;
                                        } else {
                                            i3++;
                                        }
                                    } else {
                                        if (jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE) == -1) {
                                            z = false;
                                        } else {
                                            z = false;
                                        }
                                        iA = y.a(jSONObject5, z, jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE), gVar, oTPublishersHeadlessSDK);
                                    }
                                }
                            } else {
                                if (jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE) == -1 || !zOptBoolean2) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                iA = y.a(jSONObject5, z, jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE), gVar, oTPublishersHeadlessSDK);
                            }
                            jSONObject5.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(iA));
                        }
                        OTLogger.a("GeneralVendors", 4, "General Vendors saved as " + jSONObjectOptJSONObject);
                        com.onetrust.otpublishers.headless.Internal.Preferences.c cVar = gVar.c;
                        if (jSONObjectOptJSONObject instanceof JSONObject) {
                            JSONObject jSONObject7 = jSONObjectOptJSONObject;
                            string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject);
                        } else {
                            string = jSONObjectOptJSONObject.toString();
                        }
                        cVar.a(string);
                    } catch (JSONException e) {
                        C0164n.a("error while parsing General Vendor data: ", e, 6, "GeneralVendors");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0268 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x026a  */
    /* JADX WARN: Code duplicated, block: B:102:0x026c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0276  */
    /* JADX WARN: Code duplicated, block: B:107:0x0278  */
    /* JADX WARN: Code duplicated, block: B:109:0x027c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0283  */
    /* JADX WARN: Code duplicated, block: B:113:0x029a  */
    /* JADX WARN: Code duplicated, block: B:116:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x02af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x02c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:12:0x0081  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:14:0x0085  */
    /* JADX WARN: Code duplicated, block: B:15:0x008c  */
    /* JADX WARN: Code duplicated, block: B:18:0x009e  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0130  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:47:0x013f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:52:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0168  */
    /* JADX WARN: Code duplicated, block: B:54:0x0170  */
    /* JADX WARN: Code duplicated, block: B:57:0x0183  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:76:0x0219  */
    /* JADX WARN: Code duplicated, block: B:79:0x021f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0226  */
    /* JADX WARN: Code duplicated, block: B:83:0x0238  */
    /* JADX WARN: Code duplicated, block: B:86:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x024a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x024c  */
    /* JADX WARN: Code duplicated, block: B:90:0x024e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0258  */
    /* JADX WARN: Code duplicated, block: B:96:0x025f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0263 A[ADDED_TO_REGION] */
    public static void a(JSONObject jSONObject, JSONArray jSONArray, Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences;
        String string;
        String str;
        SharedPreferences sharedPreferences2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Models.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        SharedPreferences sharedPreferences4;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        String string3;
        SharedPreferences sharedPreferences5;
        SharedPreferences sharedPreferences6;
        SharedPreferences sharedPreferences7;
        String string4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        com.onetrust.otpublishers.headless.Internal.Models.a aVar4 = new com.onetrust.otpublishers.headless.Internal.Models.a();
        com.onetrust.otpublishers.headless.Internal.Models.b bVar = new com.onetrust.otpublishers.headless.Internal.Models.b();
        if (jSONObject.getJSONObject("culture").getJSONObject("CommonData").has("ConsentIntegration")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("culture").getJSONObject("CommonData").getJSONObject("ConsentIntegration");
            SharedPreferences sharedPreferences8 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.g.a;
            String str2 = "";
            if (z5) {
                if (z5) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences8, string5);
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z6) {
                if (z6) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                    hVar2 = hVar;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences9, string6);
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar2;
                } else {
                    sharedPreferences = sharedPreferences8;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (jSONObject2 instanceof JSONObject) {
                    string = JSONObjectInstrumentation.toString(jSONObject2);
                } else {
                    string = jSONObject2.toString();
                }
                editorEdit.putString("OT_CONSENT_INTEGRATION_DATA", string).apply();
                str = "AppDataParser";
                if (jSONObject2.optString("ConsentApi") != null) {
                    sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                    try {
                        if (z2) {
                            if (z2) {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                aVar2 = aVar4;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string7);
                                z3 = true;
                            }
                            hVar3 = null;
                            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5 = aVar3;
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z4) {
                                if (z4) {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string8);
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a && z3) {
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
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z3) {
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
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                        string3 = UUID.randomUUID().toString();
                                        C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                                    }
                                    str2 = string3;
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                                        sharedPreferences5 = aVar5;
                                    } else if (z3) {
                                        sharedPreferences5 = hVar3;
                                    } else {
                                        sharedPreferences5 = sharedPreferences2;
                                    }
                                    C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                                        sharedPreferences6 = aVar5;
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
                                com.onetrust.otpublishers.headless.Internal.Models.a aVar6 = aVar2;
                                aVar6.a = jSONObject2.optString("ConsentApi");
                                aVar6.b = bVar;
                                new w(context).a(aVar6);
                                return;
                            }
                            sharedPreferences2 = sharedPreferences2;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                    string3 = UUID.randomUUID().toString();
                                    C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                                }
                                str2 = string3;
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                                C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                            new w(context).a(aVar7);
                            return;
                        }
                        str = "AppDataParser";
                        if (z4) {
                            if (z4) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string9);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                    string3 = UUID.randomUUID().toString();
                                    C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                                }
                                str2 = string3;
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                                C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                            new w(context).a(aVar8);
                            return;
                        }
                        sharedPreferences2 = sharedPreferences2;
                        new w(context).a(aVar8);
                        return;
                    } catch (Exception unused) {
                        OTLogger.a(str, 4, "could not construct consent logging data");
                        return;
                    }
                    aVar2 = aVar4;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            string3 = UUID.randomUUID().toString();
                            C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                        }
                        str2 = string3;
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    OTLogger.a("AppDataParser", 4, "error while constructing consent payload");
                }
            } else {
                aVar = aVar;
            }
            hVar2 = hVar;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
            if (jSONObject2 instanceof JSONObject) {
                string = jSONObject2.toString();
            } else {
                string = JSONObjectInstrumentation.toString(jSONObject2);
            }
            editorEdit2.putString("OT_CONSENT_INTEGRATION_DATA", string).apply();
            str = "AppDataParser";
            if (jSONObject2.optString("ConsentApi") != null) {
                sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z2) {
                    if (z2) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        aVar2 = aVar4;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string10);
                        z3 = true;
                    }
                    hVar3 = null;
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar11 = aVar3;
                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z4) {
                        if (z4) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                string3 = UUID.randomUUID().toString();
                                C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                            }
                            str2 = string3;
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                            C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        new w(context).a(aVar12);
                        return;
                    }
                    sharedPreferences2 = sharedPreferences2;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            string3 = UUID.randomUUID().toString();
                            C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                        }
                        str2 = string3;
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    new w(context).a(aVar13);
                    return;
                }
                str = "AppDataParser";
                aVar2 = aVar4;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z4) {
                    if (z4) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string12 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string12);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            string3 = UUID.randomUUID().toString();
                            C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                        }
                        str2 = string3;
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    new w(context).a(aVar15);
                    return;
                }
                sharedPreferences2 = sharedPreferences2;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    string3 = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                        string3 = UUID.randomUUID().toString();
                        C0153c.a(eVar5, "OT_GENERIC_PROFILE_IDENTIFIER", string3);
                    }
                    str2 = string3;
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    C0165o.a(sharedPreferences5, "OTT_DATA_SUBJECT_IDENTIFIER", str2);
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                new w(context).a(aVar16);
                return;
            }
            OTLogger.a("AppDataParser", 4, "error while constructing consent payload");
        }
    }

    public static void a(JSONObject jSONObject, boolean z) {
        JSONArray jSONArray = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
        for (int i = 0; i < jSONArray.length(); i++) {
            if (!jSONArray.getJSONObject(i).getString("Parent").isEmpty()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                String string = jSONArray.getJSONObject(i).getString("Parent");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        if (string.equals(jSONArray.getJSONObject(i2).optString("CustomGroupId"))) {
                            a(jSONArray, jSONObject2, i2, z);
                        }
                    } catch (JSONException e) {
                        C0159i.a(e, new StringBuilder("error while moving subgroups with err = "), 6, "AppDataParser");
                    }
                }
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject, int i, boolean z) throws JSONException {
        if (!(jSONObject.getBoolean("IsIabPurpose") && jSONObject.getBoolean("ShowInPopup") && C0167q.a(jSONObject, z)) && jSONObject.getJSONArray("FirstPartyCookies").length() <= 0) {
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

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, JSONObject jSONObject) {
        if (jSONObject.has("IABDataCategories")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("IABDataCategories");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject2.put(jSONObject3.getString("Id"), jSONObject3);
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing data categories from culture data. Error : "), 6, "AppDataParser");
            }
            gVar.getClass();
            OTLogger.a("IAB2V2Flow", 3, "Setting saveDataDeclarationCategories = " + (!(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)));
            C0157g.a(jSONObject2, gVar.a.b().edit(), "OT_DATA_DECLARATION_CATEGORIES");
        }
    }

    public static void a(final String str, final D d) {
        String proxyDomainURLString;
        MalformedURLException e;
        C0154d.a("IAB template and google vendors enabled, fetching global google vendors from url : ", 3, str, "AppDataParser");
        OTNetworkRequestCallback oTNetworkRequestCallback = null;
        try {
            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.GoogleVendors(new URL(str)));
            if (!proxyDomainURLString.isEmpty()) {
                try {
                    oTNetworkRequestCallback = new OTNetworkRequestCallback() { // from class: com.onetrust.otpublishers.headless.Internal.Helper.p$$ExternalSyntheticLambda0
                        @Override // com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback
                        public final void onCompletion(boolean z) {
                            C0166p.a(d, str, z);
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
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new C(d, oTNetworkRequestCallback));
    }

    public static void a(D d, String str, boolean z) {
        if (z) {
            return;
        }
        d.getClass();
        OTLogger.a("GoogleVendorHelper", 3, "Google Vendor list Api called ");
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new C(d, null));
    }
}
