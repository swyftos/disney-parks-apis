package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.h0;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Helper.k0;
import com.onetrust.otpublishers.headless.Internal.Helper.l0;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.cmp.api.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPAPIDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPAPIDataHandler.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPAPIDataHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,960:1\n1#2:961\n32#3,2:962\n32#3,2:970\n429#4:964\n502#4,5:965\n*S KotlinDebug\n*F\n+ 1 OTCMPAPIDataHandler.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPAPIDataHandler\n*L\n286#1:962,2\n726#1:970,2\n701#1:964\n701#1:965,5\n*E\n"})
public final class a {
    public final Context a;
    public final SharedPreferences b;

    /* JADX WARN: Code duplicated, block: B:10:0x0068  */
    /* JADX WARN: Code duplicated, block: B:12:0x006c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0072  */
    /* JADX WARN: Code duplicated, block: B:16:0x0083  */
    /* JADX WARN: Code duplicated, block: B:17:0x008f  */
    public a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        this.a = context;
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        this.b = sharedPreferences;
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 == null || string2.length() == 0) {
            return;
        }
        new JSONObject(string2);
    }

    public static void d(String str, SharedPreferences.Editor editor, String str2) {
        if (StringsKt.equals(str, OTIABTCFKeys.IABTCF_TCSTRING, true) || StringsKt.equals(str, OTGppKeys.IAB_GPP_TCFEU2_STRING, true) || StringsKt.equals(str, OTGppKeys.IAB_GPP_HDR_GPP_STRING, true) || StringsKt.equals(str, OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, true)) {
            editor.putString(str, str2);
            if (StringsKt.equals(str, OTGppKeys.IAB_GPP_HDR_GPP_STRING, true)) {
                OTLogger.c("OTCMP", "Gpp string: " + str2 + " ");
            }
        }
        if (StringsKt.equals(str, "IABGPP_TCFEU2_AddtlConsent", true)) {
            editor.putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, str2);
        }
    }

    public static void i(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String strOptString;
        if (jSONObject.has("consentToggleStatus") && jSONObject.optInt("consentToggleStatus") == 2 && (strOptString = jSONObject.optString("groupId")) != null) {
            Intrinsics.checkNotNull(strOptString);
            jSONObject2.put(strOptString, 2);
            OTLogger.c("OTCMP", "Added always active group: " + strOptString);
        }
    }

    public static void j(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies");
        if (jSONArrayOptJSONArray != null) {
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("name") && jSONObjectOptJSONObject.has("sdkId")) {
                        jSONObject2.put(jSONObjectOptJSONObject.optString("sdkId"), jSONObjectOptJSONObject.optString("name"));
                        if (jSONObjectOptJSONObject.has("toggleStatus") && jSONObjectOptJSONObject.getInt("toggleStatus") == 2) {
                            jSONObject3.put(jSONObjectOptJSONObject.optString("sdkId"), 2);
                        }
                    }
                }
            }
        }
    }

    public static void o(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "purposesItem");
        Intrinsics.checkNotNullParameter(jSONObject2, "sdkGroupObj");
        ArrayList arrayList = new ArrayList();
        if (!jSONObject.has("firstPartyCookies") || jSONObject.getJSONArray("firstPartyCookies").length() <= 0) {
            return;
        }
        String strOptString = jSONObject.optString("groupId");
        int length = jSONObject.getJSONArray("firstPartyCookies").length();
        for (int i = 0; i < length; i++) {
            String strOptString2 = jSONObject.getJSONArray("firstPartyCookies").getJSONObject(i).optString("sdkId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            arrayList.add(strOptString2);
        }
        jSONObject2.put(strOptString, new JSONArray((Collection) arrayList));
    }

    public static void s(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2.has("vendorsLinkedInfo")) {
            String string = jSONObject2.getString("vendorsLinkedInfo");
            Intrinsics.checkNotNull(string);
            StringBuilder sb = new StringBuilder();
            int length = string.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = string.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "filterTo(StringBuilder(), predicate).toString()");
            jSONObject.put(jSONObject2.optString("groupId"), string2);
        }
    }

    public final void A(String str) throws JSONException {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorPutBoolean2;
        Context context = this.a;
        if (context != null) {
            com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = new com.onetrust.otpublishers.headless.Internal.Preferences.b(context);
            com.onetrust.otpublishers.headless.Internal.Preferences.b.b(context);
            JSONObject jSONObject = new JSONObject(str);
            SharedPreferences sharedPreferences2 = this.b;
            Intrinsics.checkNotNull(sharedPreferences2);
            SharedPreferences.Editor editorEdit5 = sharedPreferences2.edit();
            String strOptString = jSONObject.optString("otConsentString");
            editorEdit5.putString("OT_CMP_OT_CONSENT_STR", strOptString);
            OTLogger.c("OTCMP", "consent string from response - " + strOptString);
            editorEdit5.putString("OT_CMP_CONSENT_RECEIPT", jSONObject.optString("receipt"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("appConfig");
            if (jSONObjectOptJSONObject != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("showBanner");
                SharedPreferences sharedPreferences3 = this.b;
                if (sharedPreferences3 != null && (editorEdit4 = sharedPreferences3.edit()) != null && (editorPutBoolean2 = editorEdit4.putBoolean("OT_CMP_SHOW_BANNER", zOptBoolean)) != null) {
                    editorPutBoolean2.apply();
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("countryCode");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String strOptString3 = jSONObjectOptJSONObject.optString("regionCode");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                f(strOptString2, strOptString3);
                if (jSONObjectOptJSONObject.has("gcmInfo")) {
                    JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject("gcmInfo");
                    SharedPreferences sharedPreferences4 = this.b;
                    if (sharedPreferences4 != null && (editorEdit3 = sharedPreferences4.edit()) != null) {
                        SharedPreferences.Editor editorPutString2 = editorEdit3.putString("OT_CMP_GCM_DATA", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
                        if (editorPutString2 != null) {
                            editorPutString2.apply();
                        }
                    }
                }
                Context context2 = this.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                if (jSONObjectOptJSONObject.has("multiProfileConsent")) {
                    JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject("multiProfileConsent");
                    boolean zOptBoolean2 = jSONObject3.optBoolean("downloadDataAfterSwitch", false);
                    int iOptInt = jSONObject3.optInt("maxProfilesLimit", 6);
                    OTLogger.a("MultiprofileConsent", 3, "Multiprofile consent isEnabled = true, downloadAfterSwitch = " + zOptBoolean2 + " , maximumProfileLimit = " + iOptInt);
                    SharedPreferences.Editor editorEdit6 = eVar.b().edit();
                    editorEdit6.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", true);
                    editorEdit6.putBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", true);
                    editorEdit6.putInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", iOptInt);
                    editorEdit6.apply();
                } else {
                    SharedPreferences.Editor editorEdit7 = eVar.b().edit();
                    editorEdit7.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false);
                    editorEdit7.remove("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH");
                    editorEdit7.remove("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT");
                    editorEdit7.apply();
                }
                String strOptString4 = jSONObjectOptJSONObject.optString("templateType", "");
                if (strOptString4.equals("IAB2V2") && (sharedPreferences = this.b) != null && (editorEdit2 = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit2.putBoolean("IS_IAB2_V2_TEMPLATE_FLAG", true)) != null) {
                    editorPutBoolean.apply();
                }
                SharedPreferences sharedPreferences5 = this.b;
                if (sharedPreferences5 != null && (editorEdit = sharedPreferences5.edit()) != null && (editorPutString = editorEdit.putString("OT_CMP_TEMPLATE_TYPE", strOptString4)) != null) {
                    editorPutString.apply();
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("storageKeys");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    if (StringsKt.startsWith$default(next, "IAB", false, 2, (Object) null)) {
                        Object obj = jSONObjectOptJSONObject2.get(next);
                        if (obj instanceof Integer) {
                            bVar.a(((Number) obj).intValue(), next);
                            OTLogger.c("OTCMP", next + " : " + obj);
                        } else if (obj instanceof String) {
                            String str2 = (String) obj;
                            bVar.d(next, str2);
                            Intrinsics.checkNotNull(editorEdit5);
                            d(next, editorEdit5, str2);
                            OTLogger.c("OTCMP", next + " : " + obj);
                        } else if (obj instanceof Boolean) {
                            bVar.a(com.onetrust.otpublishers.headless.cmp.consent.b.b(((Boolean) obj).booleanValue()), next);
                            OTLogger.c("OTCMP", next + " : " + obj);
                        }
                    }
                }
            }
            editorEdit5.apply();
        }
    }

    public final void B(String str) throws JSONException {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            h0.a(sharedPreferences, "OT_CMP_UCP_DATA", str);
        }
        OTLogger.a("OTCMP", 3, "UCP data saved successfully");
        g(str, false);
    }

    public final OTUIDisplayReason a(Context context, boolean z) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
            jSONObject = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
        } else {
            SharedPreferences sharedPreferences2 = this.b;
            Intrinsics.checkNotNull(sharedPreferences2);
            String string2 = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            jSONObject = (string2 == null || string2.length() == 0) ? new JSONObject() : new JSONObject(string2);
        }
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(-1, context.getString(nh0.f.w));
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject) || com.onetrust.otpublishers.headless.Internal.a.d(jSONObject.optJSONObject("appConfig"))) {
            return oTUIDisplayReason;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("appConfig");
        return new OTUIDisplayReason(jSONObject2.optInt("bannerReasonCode"), jSONObject2.optString("bannerReason"));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0066  */
    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:18:0x008e  */
    public final void b() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        sharedPreferences.edit().remove("OT_CMP_ACTIVE_GOOGLE_VL").apply();
        Context context = this.a;
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string);
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences2 = aVar;
        } else if (z) {
            sharedPreferences2 = hVar;
        }
        sharedPreferences2.edit().remove("OT_GOOGLE_VENDORS_ENABLED_STATE").apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(String str) throws JSONException, NoWhenBranchMatchedException {
        int iP;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(str, "otDataValue");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_BANNER_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        A(str);
        g(str, false);
        x(str);
        if (str.length() != 0) {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("bannerUIData") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("bannerUIData")) != null) {
                j.b(this.a, jSONObjectOptJSONObject);
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(this.a) < 1) {
            com.onetrust.otpublishers.headless.Internal.d.e(0, this.a);
        }
        OTLogger.a("otSDKCMPFlowLog", 3, "OT_CMP_PC_DATA_FETCH_REQUIRED set to true.");
        SharedPreferences sharedPreferences2 = this.b;
        Intrinsics.checkNotNull(sharedPreferences2);
        sharedPreferences2.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true).apply();
        SharedPreferences sharedPreferences3 = this.b;
        Intrinsics.checkNotNull(sharedPreferences3);
        sharedPreferences3.edit().remove("OT_CMP_PC_DATA").apply();
        SharedPreferences sharedPreferences4 = this.b;
        Intrinsics.checkNotNull(sharedPreferences4);
        sharedPreferences4.edit().remove("OT_CMP_ACTIVE_VL").apply();
        SharedPreferences sharedPreferences5 = this.b;
        Intrinsics.checkNotNull(sharedPreferences5);
        sharedPreferences5.edit().remove("OT_CMP_ACTIVE_GOOGLE_VL").apply();
        SharedPreferences sharedPreferences6 = this.b;
        Intrinsics.checkNotNull(sharedPreferences6);
        sharedPreferences6.edit().remove("OT_CMP_ACTIVE_GENERAL_VL").apply();
        Context context = this.a;
        if (context == null || 5 > (iP = h.p(context)) || iP >= 8 || h.u(context)) {
            return;
        }
        h.h(7, context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c3  */
    public final void e(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException, NoWhenBranchMatchedException {
        JSONObject jSONObjectOptJSONObject;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(str, "responseBody");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_PC_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        x(str);
        if (str != null && str.length() != 0 && (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("appConfig")) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("templateType");
            Context context = this.a;
            Intrinsics.checkNotNull(context);
            boolean z = false;
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string);
                } else {
                    if (h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences2 = aVar;
            } else if (z) {
                sharedPreferences2 = hVar;
            }
            h0.a(sharedPreferences2, "OT_TEMPLATE_TYPE", strOptString);
        }
        u(str);
        A(str);
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitiateLocalVariable();
        }
    }

    public final void f(String str, String str2) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                Context context = this.a;
                Intrinsics.checkNotNull(context);
                OTGeolocationModel oTGeolocationModelC = new com.onetrust.otpublishers.headless.Internal.Helper.a(context).c(str, 2, str2);
                if (oTGeolocationModelC != null) {
                    OTLogger.h("OneTrust", "Geolocation - country: " + oTGeolocationModelC.country + " , region: " + oTGeolocationModelC.state);
                }
            } catch (Exception e) {
                OTLogger.g("NetworkRequestHandler", "Error while saving geolocation " + e.getMessage());
            }
        }
    }

    public final void g(String str, boolean z) throws JSONException {
        Iterator<String> itKeys;
        if (str == null || str.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("storageKeys");
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_GroupConsents") : null;
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
            if (z) {
                JSONObject jSONObject2 = new JSONObject();
                SharedPreferences sharedPreferences2 = this.b;
                Intrinsics.checkNotNull(sharedPreferences2);
                String string = sharedPreferences2.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                SharedPreferences sharedPreferences3 = this.b;
                Intrinsics.checkNotNull(sharedPreferences3);
                String string2 = sharedPreferences3.getString("OT_CMP_LAST_CONSENTED_DATE", "");
                if (string != null && string.length() != 0) {
                    Intrinsics.checkNotNull(string2);
                    if (string2.length() > 0) {
                        JSONObject jSONObject3 = new JSONObject(string);
                        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                            Intrinsics.checkNotNull(itKeys);
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                int i = jSONObjectOptJSONObject2.getInt(next);
                                if (jSONObject3.optInt(next, -1) != i) {
                                    jSONObject2.put(next, i);
                                }
                            }
                        }
                    }
                }
                Intrinsics.checkNotNull(string2);
                if (string2.length() == 0 && jSONObjectOptJSONObject2 != null) {
                    jSONObject2 = jSONObjectOptJSONObject2;
                }
                if (jSONObject2.length() > 0) {
                    new l0(this.a).f(jSONObject2);
                }
            } else if (jSONObjectOptJSONObject2 != null) {
                new l0(this.a).f(jSONObjectOptJSONObject2);
            }
            if (jSONObjectOptJSONObject != null) {
                editorEdit.putString("OT_CMP_LAST_CONSENTED_DATE", jSONObjectOptJSONObject.optString("OT_LastConsentedDate"));
            }
            editorEdit.putString("OT_CMP_CONSENT_STATUS_MAP", String.valueOf(jSONObjectOptJSONObject2));
            OTLogger.c("OTCMP", "saved consent map with status: " + jSONObjectOptJSONObject2);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_SdkConsents") : null;
        if (jSONObjectOptJSONObject3 != null) {
            editorEdit.putString("OT_CMP_SDK_IDS", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3));
            OTLogger.c("OTCMP", "save sdk id with status: " + jSONObjectOptJSONObject3);
            new l0(this.a).d(jSONObjectOptJSONObject3);
        }
        editorEdit.apply();
        y(jSONObject.optJSONObject("ucPurposesData"));
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_UCPConsents") : null;
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject4)) {
            JSONArray jSONArrayNames = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.names() : null;
            Intrinsics.checkNotNull(jSONArrayNames);
            int length = jSONArrayNames.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject4 = jSONObjectOptJSONObject4.getJSONObject(jSONArrayNames.get(i2).toString());
                if (!jSONObject4.has("userConsentStatus")) {
                    jSONObject4.put("userConsentStatus", jSONObject4.optInt("consentStatus"));
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject4.optJSONObject("options");
                if (!jSONObject4.has("userConsentOptions")) {
                    jSONObject4.put("userConsentOptions", jSONObjectOptJSONObject5);
                } else if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject5)) {
                    JSONObject jSONObjectOptJSONObject6 = jSONObject4.optJSONObject("userConsentOptions");
                    JSONObject jSONObject5 = new JSONObject();
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject5);
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject5.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject6) || !jSONObjectOptJSONObject6.has(next2)) {
                            jSONObject5.put(next2, jSONObjectOptJSONObject5.get(next2));
                        } else {
                            jSONObject5.put(next2, jSONObjectOptJSONObject6.get(next2));
                        }
                        jSONObject4.put("userConsentOptions", jSONObject5);
                    }
                }
            }
            OTLogger.c("OTCMP", "UCP consent saved as " + jSONObjectOptJSONObject4);
            editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", jSONObjectOptJSONObject4 == null ? jSONObjectOptJSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject4));
            editorEdit.apply();
        }
        if (z) {
            new l0(this.a).b(h.a.c());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        Context context;
        String str;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(OTVendorListMode.GENERAL);
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enableConsent", false) && (context = this.a) != null && com.onetrust.otpublishers.headless.Internal.d.A(context)) {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
            boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).o(zIsLimitAdTrackingEnabled)) {
                if (zIsLimitAdTrackingEnabled) {
                    str = OTConsentInteractionType.GOOGLE_ADS_CONFIRM;
                } else {
                    if (zIsLimitAdTrackingEnabled) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = OTConsentInteractionType.GOOGLE_ADS_OPT_OUT;
                }
                String str2 = zIsLimitAdTrackingEnabled ? "Confirmed" : "Opted Out";
                OTLogger.c("OTCMP", "Google Ad consent status updated: " + str2 + ", Interaction Type: " + str + ", Environment: " + h.a.a());
                new v(context).m(str, h.a.a(), false, false);
            }
        }
    }

    public final JSONObject k() {
        try {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_ACTIVE_GENERAL_VL", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error while getting culture data json on getGeneralVendorsData, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public final void l(String str) {
        com.onetrust.otpublishers.headless.Internal.Helper.a aVar;
        OTGeolocationModel oTGeolocationModelA;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(str, "consentApiResponse");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("OT_CMP_CONSENT_API_RESPONSE_DATA", str)) != null) {
            editorPutString.apply();
        }
        A(str);
        g(str, true);
        Context context = this.a;
        if (context == null || (oTGeolocationModelA = (aVar = new com.onetrust.otpublishers.headless.Internal.Helper.a(context)).a(2)) == null) {
            return;
        }
        aVar.c(oTGeolocationModelA.country, 3, oTGeolocationModelA.state);
        OTLogger.a("GLDataHandler", 4, "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
    }

    public final void m(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_VENDOR_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        JSONObject jSONObject = new JSONObject();
        if (str != null && str.length() != 0) {
            A(str);
            jSONObject = new JSONObject(str);
        }
        v(jSONObject);
        r(jSONObject);
        n(jSONObject);
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitVendorArray();
        }
    }

    public final void n(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("generalVendors")) {
            Context context = this.a;
            Intrinsics.checkNotNull(context);
            new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).c.f(false);
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("generalVendors");
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
            Context context2 = this.a;
            Intrinsics.checkNotNull(context2);
            new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2).c.f(false);
            return;
        }
        OTLogger.c("OTCMP", "parse general VendorData: " + jSONObject2);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        sharedPreferences.edit().putString("OT_CMP_ACTIVE_GENERAL_VL", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
        Context context3 = this.a;
        Intrinsics.checkNotNull(context3);
        new com.onetrust.otpublishers.headless.Internal.Preferences.g(context3).c.f(true);
        if (jSONObject.has("vendorListUIData")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("vendorListUIData");
            if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL);
                if (jSONObject4.has("showTogglesForGeneralVendors")) {
                    Context context4 = this.a;
                    Intrinsics.checkNotNull(context4);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.g(context4).c.g(jSONObject4.optBoolean("showTogglesForGeneralVendors", false));
                }
            }
        }
    }

    public final JSONObject p() {
        try {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_ACTIVE_GOOGLE_VL", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error while getting culture data json on getGoogleVendorsData, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public final void q(String str) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(str, "consentApiResponse");
        JSONObject jSONObject = new JSONObject(str);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strOptString = jSONObject.optString("otConsentString");
        editorEdit.putString("OT_CMP_OT_CONSENT_STR", strOptString);
        OTLogger.c("OTCMP", "consent string from response - " + strOptString);
        editorEdit.putString("OT_CMP_CONSENT_RECEIPT", jSONObject.optString("receipt"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("storageKeys");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("OT_UCPConsents")) != null) {
            Intrinsics.checkNotNull(jSONObjectOptJSONObject);
            editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
            OTLogger.c("OTCMP", "UCP: consent saved from API response as " + jSONObjectOptJSONObject);
        }
        editorEdit.apply();
    }

    public final void r(JSONObject jSONObject) {
        if (!jSONObject.has("googleVendors")) {
            b();
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.getJSONObject("googleVendors").optJSONObject("vendors");
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
            b();
            return;
        }
        OTLogger.c("OTCMP", "parse google VendorData: " + jSONObjectOptJSONObject);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        sharedPreferences.edit().putString("OT_CMP_ACTIVE_GOOGLE_VL", jSONObjectOptJSONObject == null ? jSONObjectOptJSONObject.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject)).apply();
        Context context = this.a;
        Intrinsics.checkNotNull(context);
        k0.d(new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER"));
    }

    public final JSONArray t() {
        JSONArray jSONArray = new JSONArray();
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences != null ? sharedPreferences.getString("OT_CMP_PC_GROUPS", "") : null;
        return (string == null || string.length() == 0) ? jSONArray : new JSONArray(string);
    }

    public final void u(String str) throws JSONException {
        int i;
        if (str != null) {
            JSONArray jSONArray = new JSONObject(str).getJSONObject("pcUIData").getJSONObject("purposeTree").getJSONArray("purposes");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObject6 = new JSONObject();
            JSONObject jSONObject7 = new JSONObject();
            int length = jSONArray.length();
            int i2 = 0;
            while (i2 < length) {
                JSONObject jSONObject8 = jSONArray.getJSONObject(i2);
                Intrinsics.checkNotNull(jSONObject8);
                if (jSONObject8.has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) {
                    jSONObject.put(jSONObject8.getString("groupId"), jSONObject8.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE));
                }
                s(jSONObject2, jSONObject8);
                i(jSONObject8, jSONObject3);
                j(jSONObject8, jSONObject5, jSONObject7);
                JSONArray jSONArrayOptJSONArray = jSONObject8.optJSONArray("children");
                o(jSONObject8, jSONObject4);
                if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                    i = length;
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                    int i3 = 0;
                    for (int length2 = jSONArrayOptJSONArray.length(); i3 < length2; length2 = length2) {
                        int i4 = length;
                        JSONObject jSONObject9 = jSONArrayOptJSONArray.getJSONObject(i3);
                        Intrinsics.checkNotNull(jSONObject9);
                        if (jSONObject9.has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) {
                            jSONObject.put(jSONObject9.getString("groupId"), jSONObject9.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE));
                        }
                        s(jSONObject2, jSONObject9);
                        o(jSONObject9, jSONObject4);
                        i(jSONObject9, jSONObject3);
                        j(jSONObject9, jSONObject5, jSONObject7);
                        jSONArray2.put(jSONObject9.optString("groupId"));
                        i3++;
                        length = i4;
                    }
                    i = length;
                    jSONObject6.put(jSONObject8.optString("groupId"), jSONArray2);
                }
                i2++;
                jSONArray = jSONArray;
                length = i;
            }
            JSONArray jSONArray3 = jSONArray;
            SharedPreferences sharedPreferences = this.b;
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_PC_GROUPS", JSONArrayInstrumentation.toString(jSONArray3));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_LI_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObject));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_VENDOR_COUNT_FOR_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject2));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_SDKS_ID_NAME_MAP", JSONObjectInstrumentation.toString(jSONObject5));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject3));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_INTERNAL_SDK_GROUP_MAP", JSONObjectInstrumentation.toString(jSONObject4));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_PARENT_SUBGROUP_MAP_WITH_TOGGLES", JSONObjectInstrumentation.toString(jSONObject6));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_ALWAYS_ACTIVE_SDKS", JSONObjectInstrumentation.toString(jSONObject7));
            }
            OTLogger.c("OTCMP", "save vendor count map: " + jSONObject2);
            OTLogger.c("OTCMP", "save leg int map with status: " + jSONObject);
            OTLogger.c("OTCMP", "save always active groups : " + jSONObject3);
            OTLogger.c("OTCMP", "save sdk map with groups : " + jSONObject4);
            OTLogger.c("OTCMP", "save sdks : " + jSONObject5);
            OTLogger.c("OTCMP", "save parent - child map with toggles : " + jSONObject6);
            OTLogger.c("OTCMP", "save always active sdks : " + jSONObject7);
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }
    }

    public final void v(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("iab2V2Vendors")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("iab2V2Vendors");
            if (jSONObject2.has("vendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("vendors");
                OTLogger.c("OTCMP", "parse IAB VendorData: " + jSONObject3);
                SharedPreferences sharedPreferences = this.b;
                Intrinsics.checkNotNull(sharedPreferences);
                z.a(jSONObject3, sharedPreferences.edit(), "OT_CMP_ACTIVE_VL");
            }
            Intrinsics.checkNotNull(jSONObject2);
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("purposes");
            if (jSONObjectOptJSONObject != null) {
                jSONObject4.put("purposes", jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("specialPurposes");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObject4.put("specialPurposes", jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("specialFeatures");
            if (jSONObjectOptJSONObject3 != null) {
                jSONObject4.put("specialFeatures", jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("features");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObject4.put("features", jSONObjectOptJSONObject4);
            }
            SharedPreferences sharedPreferences2 = this.b;
            Intrinsics.checkNotNull(sharedPreferences2);
            sharedPreferences2.edit().putString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", JSONObjectInstrumentation.toString(jSONObject4)).apply();
            if (jSONObject2.has("iabDataCategories")) {
                SharedPreferences sharedPreferences3 = this.b;
                Intrinsics.checkNotNull(sharedPreferences3);
                SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                JSONObject jSONObject5 = jSONObject2.getJSONObject("iabDataCategories");
                editorEdit.putString("OT_CMP_DATA_DECLARATION_CATEGORIES", jSONObject5 == null ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5)).apply();
            }
        }
    }

    public final JSONObject w() {
        String string;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (string = sharedPreferences.getString("OT_CMP_PROMPTS_DATA", null)) != null && string.length() != 0) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.g("OTCMP", "Error parsing prompts data: " + e.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void x(String str) throws NoWhenBranchMatchedException {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("prompts");
                if (jSONObjectOptJSONObject != null) {
                    OTLogger.c("OTCMP", "Storing prompts data in savePrompts");
                    editorEdit.putString("OT_CMP_PROMPTS_DATA", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("googleAd");
                    if (jSONObjectOptJSONObject2 != null) {
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
                        h(jSONObjectOptJSONObject2);
                    }
                } else {
                    OTLogger.c("OTCMP", "No 'prompts' object found in data, removing stored prompts data.");
                    editorEdit.remove("OT_CMP_PROMPTS_DATA");
                }
                editorEdit.apply();
                Unit unit = Unit.INSTANCE;
            } catch (JSONException e) {
                OTLogger.g("OTCMP", "Error parsing otDataValue in savePrompts: " + e.getMessage() + ". Stored prompts data will not be changed.");
            }
        }
    }

    public final void y(JSONObject jSONObject) throws JSONException {
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
            return;
        }
        Intrinsics.checkNotNull(jSONObject);
        if (jSONObject.has("purposes")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
            JSONObject jSONObject2 = new JSONObject();
            Intrinsics.checkNotNull(jSONArrayOptJSONArray);
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                String strOptString = jSONObject3.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("customPreferences");
                JSONObject jSONObject4 = new JSONObject();
                Intrinsics.checkNotNull(jSONArrayOptJSONArray2);
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray2)) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObject5 = jSONArrayOptJSONArray2.getJSONObject(i2);
                        String strOptString2 = jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                        JSONArray jSONArrayOptJSONArray3 = jSONObject5.optJSONArray("options");
                        if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray3)) {
                            JSONArray jSONArray = new JSONArray();
                            int length3 = jSONArrayOptJSONArray3.length();
                            for (int i3 = 0; i3 < length3; i3++) {
                                jSONArray.put(jSONArrayOptJSONArray3.getJSONObject(i3).optString(DistributedTracing.NR_ID_ATTRIBUTE));
                            }
                            jSONObject4.put(strOptString2, jSONArray);
                        }
                    }
                    jSONObject2.put(strOptString, jSONObject4);
                }
            }
            Context context = this.a;
            Intrinsics.checkNotNull(context);
            z.a(jSONObject2, new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b().edit(), "OT_CMP_UCP_HIERARCHY");
            OTLogger.c("OTCMP", "saveUCPurposeHierarchyData: " + jSONObject2);
        }
    }

    public final JSONObject z() {
        String string;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (string = sharedPreferences.getString("OT_CMP_UCP_DATA", null)) != null && string.length() != 0) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.g("OTCMP", "Error parsing ucp data: " + e.getMessage());
            }
        }
        return null;
    }
}
