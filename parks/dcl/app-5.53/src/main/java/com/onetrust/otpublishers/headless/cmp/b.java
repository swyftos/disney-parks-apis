package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$string;
import com.onetrust.otpublishers.headless.cmp.api.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPAPIDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPAPIDataHandler.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPAPIDataHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 5 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,1357:1\n1#2:1358\n32#3,2:1359\n32#3,2:1427\n39#4,12:1361\n39#4,12:1373\n39#4,12:1385\n39#4,12:1397\n39#4,12:1409\n429#5:1421\n502#5,5:1422\n*S KotlinDebug\n*F\n+ 1 OTCMPAPIDataHandler.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPAPIDataHandler\n*L\n370#1:1359,2\n889#1:1427,2\n422#1:1361,12\n649#1:1373,12\n650#1:1385,12\n651#1:1397,12\n652#1:1409,12\n858#1:1421\n858#1:1422,5\n*E\n"})
public final class b {
    public final Context a;
    public final SharedPreferences b;
    public final Lazy c;

    public static final class a {
        @JvmStatic
        public static void a(JSONArray jSONArray, JSONArray jSONArray2) throws JSONException {
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Name", jSONArray2.getJSONObject(i).getString("name"));
                jSONObject.put("SdkId", jSONArray2.getJSONObject(i).getString("sdkId"));
                jSONObject.put("Description", jSONArray2.getJSONObject(i).getString("description"));
                if (jSONArray2.getJSONObject(i).has("toggleStatus")) {
                    jSONObject.put("toggleStatus", jSONArray2.getJSONObject(i).getInt("toggleStatus"));
                }
                jSONArray.put(jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.b$b, reason: collision with other inner class name */
    public static final class C0063b extends Lambda implements Function0<com.onetrust.otpublishers.headless.cmp.a> {
        public final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0063b(Context context) {
            super(0);
            this.a = context;
        }

        public final Object invoke() {
            return new com.onetrust.otpublishers.headless.cmp.a(this.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0073  */
    /* JADX WARN: Code duplicated, block: B:12:0x0077  */
    /* JADX WARN: Code duplicated, block: B:13:0x007d  */
    /* JADX WARN: Code duplicated, block: B:16:0x008e  */
    /* JADX WARN: Code duplicated, block: B:17:0x009a  */
    public b(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        this.c = LazyKt.lazy(new C0063b(context));
        this.a = context;
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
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

    public final void b(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("groups");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdks");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    jSONObject2.put(jSONArrayOptJSONArray.get(i).toString(), 2);
                }
            }
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    jSONObject3.put(jSONArrayOptJSONArray2.get(i2).toString(), 2);
                }
            }
            SharedPreferences sharedPreferences = this.b;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
                editorEdit.putString("OT_CMP_ALWAYS_ACTIVE_GROUPS", JSONObjectInstrumentation.toString(jSONObject2));
                editorEdit.putString("OT_CMP_ALWAYS_ACTIVE_SDKS", JSONObjectInstrumentation.toString(jSONObject3));
                editorEdit.apply();
            }
            OTLogger.a("OTCMP", "save always active groups : " + jSONObject2);
            OTLogger.a("OTCMP", "save always active SDKs : " + jSONObject3);
        } catch (JSONException e) {
            OTLogger.c("OTCMP", "JSON parsing error in always active IDs: " + e.getMessage());
        } catch (Exception e2) {
            OTLogger.c("OTCMP", "Unexpected error in always active IDs: " + e2.getMessage());
        }
    }

    public final void c(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("generalVendors")) {
            Context context = this.a;
            Intrinsics.checkNotNull(context);
            new com.onetrust.otpublishers.headless.Internal.Preferences.f(context).c.a(false);
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("generalVendors");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
            Context context2 = this.a;
            Intrinsics.checkNotNull(context2);
            new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2).c.a(false);
            return;
        }
        OTLogger.a("OTCMP", "parse general VendorData: " + jSONObject2);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        sharedPreferences.edit().putString("OT_CMP_ACTIVE_GENERAL_VL", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
        Context context3 = this.a;
        Intrinsics.checkNotNull(context3);
        new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3).c.a(true);
        if (jSONObject.has("vendorListUIData")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("vendorListUIData");
            if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL);
                if (jSONObject4.has("showTogglesForGeneralVendors")) {
                    Context context4 = this.a;
                    Intrinsics.checkNotNull(context4);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.f(context4).c.b(jSONObject4.optBoolean("showTogglesForGeneralVendors", false));
                }
            }
        }
    }

    public final void d(String str) {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("prompts");
                if (jSONObjectOptJSONObject != null) {
                    OTLogger.a("OTCMP", "Storing prompts data in savePrompts");
                    editorEdit.putString("OT_CMP_PROMPTS_DATA", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("googleAd");
                    if (jSONObjectOptJSONObject2 != null) {
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
                        a(jSONObjectOptJSONObject2);
                    }
                } else {
                    OTLogger.a("OTCMP", "No 'prompts' object found in data, removing stored prompts data.");
                    editorEdit.remove("OT_CMP_PROMPTS_DATA");
                }
                editorEdit.apply();
                Unit unit = Unit.INSTANCE;
            } catch (JSONException e) {
                OTLogger.c("OTCMP", "Error parsing otDataValue in savePrompts: " + e.getMessage() + ". Stored prompts data will not be changed.");
            }
        }
    }

    public final void e(String str) throws JSONException {
        Context context = this.a;
        if (context != null) {
            JSONObject jSONObject = new JSONObject(str);
            SharedPreferences sharedPreferences = this.b;
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            String strOptString = jSONObject.optString("otConsentString");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0 && editorEdit != null) {
                editorEdit.putString("OT_CMP_OT_CONSENT_STR", strOptString);
            }
            OTLogger.a("OTCMP", "consent string from response - " + strOptString);
            String strOptString2 = jSONObject.optString("receipt");
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_CONSENT_RECEIPT", strOptString2);
            }
            f(jSONObject.optJSONObject("appConfig"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("storageKeys");
            if (jSONObjectOptJSONObject != null) {
                com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = new com.onetrust.otpublishers.headless.Internal.Preferences.b(context);
                bVar.a(context);
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    if (StringsKt.startsWith$default(next, "IAB", false, 2, (Object) null)) {
                        Object obj = jSONObjectOptJSONObject.get(next);
                        if (obj instanceof Integer) {
                            bVar.a(((Number) obj).intValue(), next);
                            OTLogger.a("OTCMP", next + " : " + obj);
                        } else if (obj instanceof String) {
                            String str2 = (String) obj;
                            bVar.a(next, str2);
                            if (editorEdit != null) {
                                a(next, editorEdit, str2);
                            }
                            OTLogger.a("OTCMP", next + " : " + obj);
                        } else if (obj instanceof Boolean) {
                            bVar.a(com.onetrust.otpublishers.headless.cmp.consent.b.a(((Boolean) obj).booleanValue()), next);
                            OTLogger.a("OTCMP", next + " : " + obj);
                        }
                    }
                    if (next.equals("OT_AgeGate") && editorEdit != null) {
                        editorEdit.putString("OT_AgeGate", jSONObjectOptJSONObject.optString(next));
                    }
                    if (next.equals("OT_AlwaysActiveIds")) {
                        JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(next);
                        Intrinsics.checkNotNull(jSONObject2);
                        b(jSONObject2);
                    }
                }
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }
    }

    public final void f(JSONObject jSONObject) throws JSONException {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutString2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorPutString3;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorEdit5;
        SharedPreferences.Editor editorEdit6;
        SharedPreferences.Editor editorPutBoolean2;
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("showBanner");
            SharedPreferences sharedPreferences2 = this.b;
            if (sharedPreferences2 != null && (editorEdit6 = sharedPreferences2.edit()) != null && (editorPutBoolean2 = editorEdit6.putBoolean("OT_CMP_SHOW_BANNER", zOptBoolean)) != null) {
                editorPutBoolean2.apply();
            }
            String strOptString = jSONObject.optString("countryCode");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("regionCode");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            a(strOptString, strOptString2);
            if (jSONObject.has("gcmInfo")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("gcmInfo");
                SharedPreferences sharedPreferences3 = this.b;
                if (sharedPreferences3 != null && (editorEdit5 = sharedPreferences3.edit()) != null) {
                    SharedPreferences.Editor editorPutString4 = editorEdit5.putString("OT_CMP_GCM_DATA", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
                    if (editorPutString4 != null) {
                        editorPutString4.apply();
                    }
                }
            } else {
                SharedPreferences sharedPreferences4 = this.b;
                if (sharedPreferences4 != null && (editorEdit = sharedPreferences4.edit()) != null && (editorPutString = editorEdit.putString("OT_CMP_GCM_DATA", "")) != null) {
                    editorPutString.apply();
                }
            }
            new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(jSONObject);
            String strOptString3 = jSONObject.optString("templateType", "");
            if (strOptString3.equals("IAB2V2") && (sharedPreferences = this.b) != null && (editorEdit4 = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit4.putBoolean("IS_IAB2_V2_TEMPLATE_FLAG", true)) != null) {
                editorPutBoolean.apply();
            }
            SharedPreferences sharedPreferences5 = this.b;
            if (sharedPreferences5 != null && (editorEdit3 = sharedPreferences5.edit()) != null && (editorPutString3 = editorEdit3.putString("OT_CMP_TEMPLATE_TYPE", strOptString3)) != null) {
                editorPutString3.apply();
            }
            String strOptString4 = jSONObject.optString("rejectAllButtonBehavior", "");
            OTLogger.a("OTCMP", "LI Button behavior - " + strOptString4);
            SharedPreferences sharedPreferences6 = this.b;
            if (sharedPreferences6 == null || (editorEdit2 = sharedPreferences6.edit()) == null || (editorPutString2 = editorEdit2.putString("OT_CMP_REJECT_BUTTON_LI_BEHAVIOUR", strOptString4)) == null) {
                return;
            }
            editorPutString2.apply();
        }
    }

    public final void g(JSONObject jSONObject) throws JSONException {
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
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
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray2)) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObject5 = jSONArrayOptJSONArray2.getJSONObject(i2);
                        String strOptString2 = jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                        JSONArray jSONArrayOptJSONArray3 = jSONObject5.optJSONArray("options");
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray3)) {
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
            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b().edit().putString("OT_CMP_UCP_HIERARCHY", JSONObjectInstrumentation.toString(jSONObject2)).apply();
            OTLogger.a("OTCMP", "saveUCPurposeHierarchyData: " + jSONObject2);
        }
    }

    public final JSONObject h() {
        String string;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (string = sharedPreferences.getString("OT_CMP_PROMPTS_DATA", null)) != null && string.length() != 0) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.c("OTCMP", "Error parsing prompts data: " + e.getMessage());
            }
        }
        return null;
    }

    public final JSONObject i() {
        String string;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (string = sharedPreferences.getString("OT_CMP_UCP_DATA", null)) != null && string.length() != 0) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.c("OTCMP", "Error parsing ucp data: " + e.getMessage());
            }
        }
        return null;
    }

    public final String j() {
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences != null ? sharedPreferences.getString("OT_CMP_VENDOR_DATA", "") : null;
        return string == null ? "" : string;
    }

    public final boolean k() {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", false);
        }
        return false;
    }

    public final void a(String str, boolean z) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Helper.i iVar;
        OTGeolocationModel oTGeolocationModelA;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(str, "consentApiResponse");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("OT_CMP_CONSENT_API_RESPONSE_DATA", str)) != null) {
            editorPutString.apply();
        }
        e(str);
        a(str, true, z);
        Context context = this.a;
        if (context != null && (oTGeolocationModelA = (iVar = new com.onetrust.otpublishers.headless.Internal.Helper.i(context)).a(2)) != null) {
            iVar.a(oTGeolocationModelA.country, 3, oTGeolocationModelA.state);
            OTLogger.a("GLDataHandler", 4, "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
        }
        SharedPreferences sharedPreferences2 = this.b;
        String string = sharedPreferences2 != null ? sharedPreferences2.getString("OT_CMP_GCM_DATA", "") : null;
        if (string == null || string.length() == 0) {
            OTLogger.a("OTCMP", 4, "GCM disabled in admin settings, not setting consent to Firebase.");
        } else {
            new com.onetrust.otpublishers.headless.gcm.b().a(this.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:166:0x0308  */
    /* JADX WARN: Code duplicated, block: B:172:0x0317  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0146  */
    /* JADX WARN: Code duplicated, block: B:47:0x014a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0161  */
    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
    public final void a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, String str2) {
        boolean z;
        boolean z2;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutBoolean;
        Context context;
        int iC;
        boolean z3;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorPutBoolean2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(str, "otDataValue");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_BANNER_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        Context context2 = this.a;
        com.onetrust.otpublishers.headless.Internal.Helper.i iVar = context2 != null ? new com.onetrust.otpublishers.headless.Internal.Helper.i(context2) : null;
        OTGeolocationModel oTGeolocationModelA = iVar != null ? iVar.a(2) : null;
        e(str);
        com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b bVar = new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a);
        a(str, false, !bVar.b(bVar.a(bVar.a()), str2));
        d(str);
        if (str.length() != 0) {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("bannerUIData") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("bannerUIData")) != null) {
                Context context3 = this.a;
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject) && jSONObjectOptJSONObject.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                        boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("useRTL");
                        new com.onetrust.otpublishers.headless.cmp.preference.a(context3).b(zOptBoolean);
                        OTLogger.a("OTTemplateUtils", 3, "saveUseRTLFlag: " + zOptBoolean);
                    }
                }
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(this.a) < 1) {
            com.onetrust.otpublishers.headless.Internal.d.a(0, this.a);
        }
        if (iVar == null) {
            z = true;
        } else {
            OTGeolocationModel oTGeolocationModelA2 = iVar.a(2);
            if (oTGeolocationModelA2 == null) {
                OTLogger.a("GLDataHandler", 4, "No current downloaded location found, geo change detected.");
            } else {
                if (oTGeolocationModelA == null) {
                    Context context4 = iVar.b;
                    Intrinsics.checkNotNullParameter(context4, "ctx");
                    new JSONObject();
                    new JSONObject();
                    LazyKt.lazy(new C0063b(context4));
                    Intrinsics.checkNotNull(context4);
                    SharedPreferences sharedPreferences2 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z5 = h.a;
                    if (z5) {
                        if (z5) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences2, string);
                            z4 = true;
                            gVar = null;
                        } else {
                            if (h.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                                z4 = true;
                            } else {
                                aVar = null;
                                gVar = null;
                                z4 = false;
                            }
                        }
                    } else {
                        if (h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z4 = true;
                        } else {
                            aVar = null;
                            gVar = null;
                            z4 = false;
                        }
                    }
                    if (h.a && z4) {
                        sharedPreferences2 = aVar;
                    } else if (z4) {
                        sharedPreferences2 = gVar;
                    }
                    String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences2, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences2);
                    String string2 = sharedPreferences2.getString("OT_CMP_LI_STATUS_MAP", null);
                    if (strA != null && strA.length() != 0) {
                        new JSONObject(strA);
                    }
                    if (string2 != null && string2.length() != 0) {
                        new JSONObject(string2);
                    }
                    if (sharedPreferences2.getBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", false)) {
                        OTLogger.a("GLDataHandler", 4, "No previously saved location found, but data is from offline source. Preserving PC/Vendor data.");
                        z = false;
                    } else {
                        OTLogger.a("GLDataHandler", 4, "No previously saved location found, geo change detected.");
                    }
                } else {
                    String str3 = oTGeolocationModelA2.country;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = oTGeolocationModelA2.state;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = oTGeolocationModelA.country;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = oTGeolocationModelA.state;
                    String str7 = str6 != null ? str6 : "";
                    z = (str5.equalsIgnoreCase(str3) && str7.equalsIgnoreCase(str4)) ? false : true;
                    if (z) {
                        OTLogger.a("GLDataHandler", 4, "Geolocation change detected. Previous: " + str5 + "/" + str7 + ", New: " + str3 + "/" + str4);
                    } else {
                        OTLogger.a("GLDataHandler", 4, "No geolocation change detected. PC/Vendor data preserved.");
                    }
                }
            }
            z = true;
        }
        if (z) {
            OTLogger.a("otSDKCMPFlowLog", 3, "OT_CMP_PC_DATA_FETCH_REQUIRED set to true.");
            SharedPreferences sharedPreferences3 = this.b;
            if (sharedPreferences3 != null && (editorEdit3 = sharedPreferences3.edit()) != null && (editorPutBoolean2 = editorEdit3.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true)) != null) {
                editorPutBoolean2.apply();
            }
            SharedPreferences sharedPreferences4 = this.b;
            if (sharedPreferences4 != null ? sharedPreferences4.getBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", false) : false) {
                OTLogger.a("otSDKCMPFlowLog", 3, "Offline PC/Vendor data retained as fallback until network fetch succeeds.");
            } else {
                SharedPreferences sharedPreferences5 = this.b;
                if (sharedPreferences5 != null) {
                    SharedPreferences.Editor editorEdit4 = sharedPreferences5.edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit4, "editor");
                    editorEdit4.remove("OT_CMP_PC_DATA");
                    editorEdit4.apply();
                }
                SharedPreferences sharedPreferences6 = this.b;
                if (sharedPreferences6 != null) {
                    SharedPreferences.Editor editorEdit5 = sharedPreferences6.edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit5, "editor");
                    editorEdit5.remove("OT_CMP_ACTIVE_VL");
                    editorEdit5.apply();
                }
                SharedPreferences sharedPreferences7 = this.b;
                if (sharedPreferences7 != null) {
                    SharedPreferences.Editor editorEdit6 = sharedPreferences7.edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit6, "editor");
                    editorEdit6.remove("OT_CMP_ACTIVE_GOOGLE_VL");
                    editorEdit6.apply();
                }
                SharedPreferences sharedPreferences8 = this.b;
                if (sharedPreferences8 != null) {
                    SharedPreferences.Editor editorEdit7 = sharedPreferences8.edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit7, "editor");
                    editorEdit7.remove("OT_CMP_ACTIVE_GENERAL_VL");
                    editorEdit7.apply();
                }
            }
            OTLogger.a("otSDKCMPFlowLog", 3, "PC and Vendor data cleared due to geolocation change. OT_CMP_PC_DATA_FETCH_REQUIRED set to true.");
        } else {
            boolean z6 = !com.onetrust.otpublishers.headless.Internal.a.a(f()) && f().length() > 0;
            boolean z7 = j().length() == 0;
            boolean zK = k();
            if (z6 && !z7 && zK) {
                SharedPreferences sharedPreferences9 = this.b;
                if (sharedPreferences9 != null && (editorEdit2 = sharedPreferences9.edit()) != null && (editorPutBoolean = editorEdit2.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false)) != null) {
                    editorPutBoolean.apply();
                }
                OTLogger.a("otSDKCMPFlowLog", 3, "No geolocation change detected. PC and Vendor data from offline source exist, no fetch required.");
            } else {
                SharedPreferences sharedPreferences10 = this.b;
                if (sharedPreferences10 == null || (editorEdit = sharedPreferences10.edit()) == null) {
                    z2 = true;
                } else {
                    z2 = true;
                    SharedPreferences.Editor editorPutBoolean3 = editorEdit.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true);
                    if (editorPutBoolean3 != null) {
                        editorPutBoolean3.apply();
                    }
                }
                OTLogger.a("otSDKCMPFlowLog", 3, "No geolocation change detected, but PC/Vendor data missing or not from offline source. PC fetch flagged for refresh when online.");
            }
            context = this.a;
            if (context != null) {
                iC = h.c(context);
                if (5 <= iC || iC >= 8) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (z3 && !h.h(context)) {
                    h.a(7, context);
                }
            }
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.reInitiateLocalVariable();
            }
        }
        z2 = true;
        context = this.a;
        if (context != null) {
            iC = h.c(context);
            if (5 <= iC) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z3) {
                h.a(7, context);
            }
        }
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitiateLocalVariable();
        }
    }

    public final JSONObject f() {
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        String string = sharedPreferences.getString("OT_CMP_PC_DATA", "");
        if (string != null && string.length() != 0) {
            return new JSONObject(string);
        }
        return new JSONObject();
    }

    public final JSONObject c() {
        try {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_ACTIVE_GENERAL_VL", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while getting culture data json on getGeneralVendorsData, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public final void d(JSONObject jSONObject) {
        if (jSONObject.has("googleVendors")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.getJSONObject("googleVendors").optJSONObject("vendors");
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                OTLogger.a("OTCMP", "parse google VendorData: " + jSONObjectOptJSONObject);
                SharedPreferences sharedPreferences = this.b;
                Intrinsics.checkNotNull(sharedPreferences);
                sharedPreferences.edit().putString("OT_CMP_ACTIVE_GOOGLE_VL", jSONObjectOptJSONObject == null ? jSONObjectOptJSONObject.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject)).apply();
                Context context = this.a;
                Intrinsics.checkNotNull(context);
                com.onetrust.otpublishers.headless.cmp.preference.a aVar = new com.onetrust.otpublishers.headless.cmp.preference.a(context);
                Context context2 = this.a;
                Intrinsics.checkNotNull(context2);
                aVar.b(context2);
                return;
            }
            a();
            return;
        }
        a();
    }

    public final JSONArray g() {
        JSONArray jSONArray = new JSONArray();
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences != null ? sharedPreferences.getString("OT_CMP_PC_GROUPS", "") : null;
        return (string == null || string.length() == 0) ? jSONArray : new JSONArray(string);
    }

    public final JSONObject d() {
        try {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_ACTIVE_GOOGLE_VL", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while getting culture data json on getGoogleVendorsData, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public final void c(String str) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (str != null) {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).getJSONObject("pcUIData").getJSONObject("purposeTree").optJSONArray("purposes");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            SharedPreferences sharedPreferences = this.b;
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            if (jSONArrayOptJSONArray != null) {
                Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                int length = jSONArrayOptJSONArray.length();
                int i = 0;
                while (i < length) {
                    JSONObject jSONObject6 = jSONArrayOptJSONArray.getJSONObject(i);
                    b(jSONObject, jSONObject6);
                    a(jSONObject6, jSONObject3, jSONObject4);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject6.optJSONArray("children");
                    Intrinsics.checkNotNull(jSONObject6);
                    a(jSONObject6, jSONObject2);
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray2)) {
                        jSONArray2 = jSONArrayOptJSONArray;
                    } else {
                        JSONArray jSONArray3 = new JSONArray();
                        Intrinsics.checkNotNull(jSONArrayOptJSONArray2);
                        int length2 = jSONArrayOptJSONArray2.length();
                        int i2 = 0;
                        while (i2 < length2) {
                            JSONArray jSONArray4 = jSONArrayOptJSONArray;
                            JSONObject jSONObject7 = jSONArrayOptJSONArray2.getJSONObject(i2);
                            b(jSONObject, jSONObject7);
                            Intrinsics.checkNotNull(jSONObject7);
                            a(jSONObject7, jSONObject2);
                            a(jSONObject7, jSONObject3, jSONObject4);
                            jSONArray3.put(jSONObject7.optString("groupId"));
                            i2++;
                            jSONArrayOptJSONArray = jSONArray4;
                        }
                        jSONArray2 = jSONArrayOptJSONArray;
                        jSONObject5.put(jSONObject6.optString("groupId"), jSONArray3);
                    }
                    i++;
                    jSONArrayOptJSONArray = jSONArray2;
                }
                jSONArray = jSONArrayOptJSONArray;
                if (editorEdit != null) {
                    editorEdit.putString("OT_CMP_PC_GROUPS", JSONArrayInstrumentation.toString(jSONArray));
                }
            } else {
                jSONArray = jSONArrayOptJSONArray;
            }
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) && editorEdit != null) {
                editorEdit.putString("OT_CMP_PC_GROUPS", JSONArrayInstrumentation.toString(new JSONArray()));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_VENDOR_COUNT_FOR_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_SDKS_ID_NAME_MAP", JSONObjectInstrumentation.toString(jSONObject3));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_NO_TOGGLE_SDKS", JSONObjectInstrumentation.toString(jSONObject4));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_INTERNAL_SDK_GROUP_MAP", JSONObjectInstrumentation.toString(jSONObject2));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_PARENT_SUBGROUP_MAP_WITH_TOGGLES", JSONObjectInstrumentation.toString(jSONObject5));
            }
            OTLogger.a("OTCMP", "save vendor count map: " + jSONObject);
            OTLogger.a("OTCMP", "save sdks : " + jSONObject3);
            OTLogger.a("OTCMP", "save sdk map with groups : " + jSONObject2);
            OTLogger.a("OTCMP", "save parent - child map with toggles : " + jSONObject5);
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }
    }

    public final void e(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("iab2V2Vendors")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("iab2V2Vendors");
            if (jSONObject2.has("vendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("vendors");
                OTLogger.a("OTCMP", "parse IAB VendorData: " + jSONObject3);
                SharedPreferences sharedPreferences = this.b;
                Intrinsics.checkNotNull(sharedPreferences);
                sharedPreferences.edit().putString("OT_CMP_ACTIVE_VL", jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)).apply();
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

    public final JSONObject e() {
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        String string = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
        if (string != null && string.length() != 0) {
            return new JSONObject(string);
        }
        return new JSONObject();
    }

    public final void b(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("storageKeys");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                return;
            }
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_GroupConsents") : null;
            if (jSONObjectOptJSONObject2 != null) {
                editorEdit.putString("OT_CMP_CONSENT_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject2));
                OTLogger.a("OTCMP", "PC save consent map: " + jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_GroupLIConsents") : null;
            if (jSONObjectOptJSONObject3 != null) {
                editorEdit.putString("OT_CMP_LI_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3));
                OTLogger.a("OTCMP", "PC save LI map: " + jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_SdkConsents") : null;
            if (jSONObjectOptJSONObject4 != null) {
                editorEdit.putString("OT_CMP_SDK_IDS", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject4));
                OTLogger.a("OTCMP", "PC save SDK map: " + jSONObjectOptJSONObject4);
            }
            editorEdit.apply();
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Error saving consent, LI and SDK maps from PC data: " + e.getMessage());
        }
    }

    public final void b(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_VENDOR_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        JSONObject jSONObject = new JSONObject();
        if (str != null && str.length() != 0) {
            e(str);
            jSONObject = new JSONObject(str);
        }
        e(jSONObject);
        d(jSONObject);
        c(jSONObject);
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitVendorArray();
        }
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 == null || !jSONObject2.has("vendorsLinkedInfo")) {
            return;
        }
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

    public final void b() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null ? sharedPreferences.getBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", false) : false) {
            SharedPreferences sharedPreferences2 = this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            String string = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            String string2 = sharedPreferences2.getString("OT_CMP_VENDOR_DATA", "");
            boolean z = true;
            if (!(string == null || string.length() == 0)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    Intrinsics.checkNotNullParameter(jSONObject, "pcJson");
                    if (jSONObject.has("storageKeys")) {
                        jSONObject.remove("storageKeys");
                    }
                    if (jSONObject.has("appConfig")) {
                        jSONObject.remove("appConfig");
                    }
                    if (jSONObject.has("otConsentString")) {
                        jSONObject.remove("otConsentString");
                    }
                    String string3 = JSONObjectInstrumentation.toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    a(string3, (OTPublishersHeadlessSDK) null);
                    OTLogger.a("otSDKCMPFlowLog", "Saved offline PC data to profile preferences after online banner fetch");
                } catch (JSONException e) {
                    OTLogger.c("otSDKCMPFlowLog", "Error parsing offline PC data: " + e.getMessage());
                }
            }
            if (string2 != null && string2.length() != 0) {
                z = false;
            }
            if (!z) {
                try {
                    JSONObject jSONObject2 = new JSONObject(string2);
                    Intrinsics.checkNotNullParameter(jSONObject2, "pcJson");
                    if (jSONObject2.has("storageKeys")) {
                        jSONObject2.remove("storageKeys");
                    }
                    if (jSONObject2.has("appConfig")) {
                        jSONObject2.remove("appConfig");
                    }
                    if (jSONObject2.has("otConsentString")) {
                        jSONObject2.remove("otConsentString");
                    }
                    b(JSONObjectInstrumentation.toString(jSONObject2), (OTPublishersHeadlessSDK) null);
                    OTLogger.a("otSDKCMPFlowLog", "Saved offline Vendor data to profile preferences after online banner fetch");
                } catch (JSONException e2) {
                    OTLogger.c("otSDKCMPFlowLog", "Error parsing offline Vendor data: " + e2.getMessage());
                }
            }
        }
        SharedPreferences sharedPreferences3 = this.b;
        if (sharedPreferences3 == null || (editorEdit = sharedPreferences3.edit()) == null || (editorPutBoolean = editorEdit.putBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", false)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, String str, boolean z) throws JSONException {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_UCP_DATA", str).apply();
        }
        OTLogger.a("OTCMP", "UCP data saved successfully, hadPendingRequest: " + z);
        a(str, false, true);
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitiateLocalVariable();
        }
    }

    public final void a(JSONObject jSONObject) {
        Context context;
        String str;
        String str2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(OTVendorListMode.GENERAL);
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enableConsent", false) && (context = this.a) != null && com.onetrust.otpublishers.headless.Internal.d.b(context)) {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
                boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                if (new com.onetrust.otpublishers.headless.Internal.Preferences.f(context).a(zIsLimitAdTrackingEnabled)) {
                    if (zIsLimitAdTrackingEnabled) {
                        str = OTConsentInteractionType.GOOGLE_ADS_CONFIRM;
                    } else if (!zIsLimitAdTrackingEnabled) {
                        str = OTConsentInteractionType.GOOGLE_ADS_OPT_OUT;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (zIsLimitAdTrackingEnabled) {
                        str2 = "Confirmed";
                    } else {
                        str2 = "Opted Out";
                    }
                    OTLogger.a("OTCMP", "Google Ad consent status updated: " + str2 + ", Interaction Type: " + str + ", Environment: " + h.a.a());
                    new p(context).a(str, h.a.a(), false, false);
                }
            } catch (Throwable th) {
                OTLogger.c("OTCMP", "Error on constructGoogleAdConsentLoggingPayload. Error = " + th.getMessage());
            }
        }
    }

    public static void a(String str, SharedPreferences.Editor editor, String str2) {
        if (StringsKt.equals(str, OTIABTCFKeys.IABTCF_TCSTRING, true) || StringsKt.equals(str, OTGppKeys.IAB_GPP_TCFEU2_STRING, true) || StringsKt.equals(str, OTGppKeys.IAB_GPP_HDR_GPP_STRING, true) || StringsKt.equals(str, OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, true)) {
            editor.putString(str, str2);
            if (StringsKt.equals(str, OTGppKeys.IAB_GPP_HDR_GPP_STRING, true)) {
                OTLogger.a("OTCMP", "Gpp string: " + str2 + " ");
            }
        }
        if (StringsKt.equals(str, "IABGPP_TCFEU2_AddtlConsent", true)) {
            editor.putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, str2);
        }
    }

    public final void a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(str, "responseBody");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_PC_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        d(str);
        if (str != null && str.length() != 0) {
            new JSONObject(str);
        }
        c(str);
        e(str);
        b(str);
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitiateLocalVariable();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0069  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    public final void a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorRemove = editorEdit.remove("OT_CMP_ACTIVE_GOOGLE_VL")) != null) {
            editorRemove.apply();
        }
        Context context = this.a;
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (z2) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string);
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences2 = aVar;
        } else if (z) {
            sharedPreferences2 = gVar;
        }
        sharedPreferences2.edit().remove("OT_GOOGLE_VENDORS_ENABLED_STATE").apply();
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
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

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) == null) {
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("name") && jSONObjectOptJSONObject.has("sdkId")) {
                    jSONObject2.put(jSONObjectOptJSONObject.optString("sdkId"), jSONObjectOptJSONObject.optString("name"));
                    if (jSONObjectOptJSONObject.optInt("toggleStatus", 0) == -1) {
                        jSONObject3.put(jSONObjectOptJSONObject.optString("sdkId"), -1);
                    }
                }
            }
        }
    }

    public final void a(String str, boolean z, boolean z2) throws JSONException {
        Iterator<String> itKeys;
        if (str == null || str.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("storageKeys");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_GroupConsents") : null;
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_SdkConsents") : null;
        if (jSONObjectOptJSONObject3 != null) {
            editorEdit.putString("OT_CMP_SDK_IDS", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3));
            OTLogger.a("OTCMP", "save sdk id with status: " + jSONObjectOptJSONObject3);
        }
        com.onetrust.otpublishers.headless.Internal.Helper.c cVar = new com.onetrust.otpublishers.headless.Internal.Helper.c(this.a);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
            if (z) {
                JSONObject jSONObject2 = new JSONObject();
                SharedPreferences sharedPreferences2 = this.b;
                Intrinsics.checkNotNull(sharedPreferences2);
                String string = sharedPreferences2.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                SharedPreferences sharedPreferences3 = this.b;
                Intrinsics.checkNotNull(sharedPreferences3);
                String string2 = sharedPreferences3.getString("OT_CMP_LAST_CONSENTED_DATE", "");
                if (string != null && string.length() != 0 && string2 != null && string2.length() > 0) {
                    JSONObject jSONObject3 = new JSONObject(string);
                    if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                        Intrinsics.checkNotNull(itKeys);
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Iterator<String> it = itKeys;
                            int i = jSONObjectOptJSONObject2.getInt(next);
                            String str2 = string2;
                            if (jSONObject3.optInt(next, -1) != i && ((com.onetrust.otpublishers.headless.cmp.a) this.c.getValue()).a(next)) {
                                jSONObject2.put(next, i);
                            }
                            itKeys = it;
                            string2 = str2;
                        }
                    }
                }
                String str3 = string2;
                if (str3 != null && str3.length() == 0 && jSONObjectOptJSONObject2 != null) {
                    jSONObject2 = jSONObjectOptJSONObject2;
                }
                if (z2) {
                    if (jSONObject2.length() > 0) {
                        cVar.b(jSONObject2);
                    }
                    if (jSONObjectOptJSONObject3 != null) {
                        cVar.a(jSONObjectOptJSONObject3);
                    }
                }
            } else if (z2) {
                if (jSONObjectOptJSONObject3 != null) {
                    cVar.a(jSONObjectOptJSONObject3);
                }
                if (jSONObjectOptJSONObject2 != null) {
                    cVar.b(jSONObjectOptJSONObject2);
                }
            }
            if (jSONObjectOptJSONObject != null) {
                editorEdit.putString("OT_CMP_LAST_CONSENTED_DATE", jSONObjectOptJSONObject.optString("OT_LastConsentedDate"));
            }
            editorEdit.putString("OT_CMP_CONSENT_STATUS_MAP", String.valueOf(jSONObjectOptJSONObject2));
            OTLogger.a("OTCMP", "saved consent map with status: " + jSONObjectOptJSONObject2);
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_GroupLIConsents") : null;
        OTLogger.a("OTCMP_DEBUG", "saveConsentAndSDKMap isConsentLoggingFlow=" + z);
        if (jSONObjectOptJSONObject4 != null) {
            editorEdit.putString("OT_CMP_LI_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject4));
            OTLogger.a("OTCMP", "save leg int purpose ids: " + jSONObjectOptJSONObject4);
        }
        editorEdit.apply();
        g(jSONObject.optJSONObject("ucPurposesData"));
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_UCPConsents") : null;
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject5)) {
            JSONArray jSONArrayNames = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.names() : null;
            Intrinsics.checkNotNull(jSONArrayNames);
            int length = jSONArrayNames.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject4 = jSONObjectOptJSONObject5.getJSONObject(jSONArrayNames.get(i2).toString());
                if (!jSONObject4.has("userConsentStatus")) {
                    jSONObject4.put("userConsentStatus", jSONObject4.optInt("consentStatus"));
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObject4.optJSONObject("options");
                if (!jSONObject4.has("userConsentOptions")) {
                    jSONObject4.put("userConsentOptions", jSONObjectOptJSONObject6);
                } else if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject6)) {
                    JSONObject jSONObjectOptJSONObject7 = jSONObject4.optJSONObject("userConsentOptions");
                    JSONObject jSONObject5 = new JSONObject();
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject6);
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject6.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject7) && jSONObjectOptJSONObject7.has(next2)) {
                            jSONObject5.put(next2, jSONObjectOptJSONObject7.get(next2));
                        } else {
                            jSONObject5.put(next2, jSONObjectOptJSONObject6.get(next2));
                        }
                        jSONObject4.put("userConsentOptions", jSONObject5);
                    }
                }
            }
            OTLogger.a("OTCMP", "UCP consent saved as " + jSONObjectOptJSONObject5);
            editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", jSONObjectOptJSONObject5 == null ? jSONObjectOptJSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject5));
            editorEdit.apply();
        }
        if (z) {
            cVar.a(h.a.b());
        }
    }

    public final OTUIDisplayReason a(Context context, boolean z) {
        JSONObject jSONObjectF;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            jSONObjectF = e();
        } else {
            jSONObjectF = f();
        }
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(-1, context.getString(R$string.str_ot_renderui_error_msg));
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectF) || com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectF.optJSONObject("appConfig"))) {
            return oTUIDisplayReason;
        }
        JSONObject jSONObject = jSONObjectF.getJSONObject("appConfig");
        return new OTUIDisplayReason(jSONObject.optInt("bannerReasonCode"), jSONObject.optString("bannerReason"));
    }

    public final void a(String str, String str2) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                Context context = this.a;
                Intrinsics.checkNotNull(context);
                OTGeolocationModel oTGeolocationModelA = new com.onetrust.otpublishers.headless.Internal.Helper.i(context).a(str, 2, str2);
                if (oTGeolocationModelA != null) {
                    OTLogger.d("OneTrust", "Geolocation - country: " + oTGeolocationModelA.country + " , region: " + oTGeolocationModelA.state);
                }
            } catch (Exception e) {
                OTLogger.c("NetworkRequestHandler", "Error while saving geolocation " + e.getMessage());
            }
        }
    }

    public final void a(String str) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(str, "consentApiResponse");
        JSONObject jSONObject = new JSONObject(str);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strOptString = jSONObject.optString("otConsentString");
        editorEdit.putString("OT_CMP_OT_CONSENT_STR", strOptString);
        OTLogger.a("OTCMP", "consent string from response - " + strOptString);
        editorEdit.putString("OT_CMP_CONSENT_RECEIPT", jSONObject.optString("receipt"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("storageKeys");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("OT_UCPConsents")) != null) {
            Intrinsics.checkNotNull(jSONObjectOptJSONObject);
            editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
            OTLogger.a("OTCMP", "UCP: consent saved from API response as " + jSONObjectOptJSONObject);
        }
        editorEdit.apply();
    }

    public static JSONArray a(List list, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(list, "groupList");
        Intrinsics.checkNotNullParameter(jSONArray, "groupData");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayB = com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.b(jSONArray);
            Intrinsics.checkNotNullExpressionValue(jSONArrayB, "getCategories(...)");
            int length = jSONArrayB.length();
            for (int i = 0; i < length; i++) {
                if (jSONArrayB.getJSONObject(i).has("CustomGroupId")) {
                    String string = jSONArrayB.getJSONObject(i).getString("CustomGroupId");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList.add(string);
                }
            }
        } catch (JSONException e) {
            OTLogger.c("OTCMP", "error while computing all categories e:" + e);
        }
        if (list.isEmpty()) {
            list = arrayList;
        }
        JSONArray jSONArray2 = new JSONArray();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                a(jSONArray, jSONArray2, StringsKt.trim((String) list.get(i2)).toString());
            } catch (JSONException e2) {
                OTLogger.c("OTCMP", "Error on parsing SDK list. Error msg = " + e2.getMessage());
            }
        }
        OTLogger.a("OTCMP", "getSDKList Final: " + jSONArray2);
        return jSONArray2;
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, String str) throws JSONException {
        JSONArray jSONArray3 = jSONArray;
        Intrinsics.checkNotNullParameter(jSONArray3, "groupData");
        Intrinsics.checkNotNullParameter(jSONArray2, OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
        Intrinsics.checkNotNullParameter(str, "groupId");
        int length = jSONArray3.length();
        int i = 0;
        while (i < length) {
            JSONArray jSONArray4 = jSONArray3.getJSONObject(i).getJSONArray("firstPartyCookies");
            String strOptString = jSONArray3.getJSONObject(i).optString("groupId", "");
            JSONObject jSONObject = jSONArray3.getJSONObject(i);
            if (Intrinsics.areEqual(strOptString, str)) {
                Intrinsics.checkNotNull(jSONArray4);
                a.a(jSONArray2, jSONArray4);
                boolean z = jSONObject.has("children") && jSONObject.getJSONArray("children").length() > 0;
                if (!jSONObject.has("children") || z) {
                    return;
                }
                Intrinsics.checkNotNull(jSONObject);
                Intrinsics.checkNotNullParameter(jSONArray2, OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
                Intrinsics.checkNotNullParameter(jSONObject, "groupObj");
                int length2 = jSONObject.getJSONArray("children").length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONArray jSONArray5 = jSONObject.getJSONArray("children").getJSONObject(i2).getJSONArray("firstPartyCookies");
                    Intrinsics.checkNotNullExpressionValue(jSONArray5, "getJSONArray(...)");
                    a.a(jSONArray2, jSONArray5);
                }
                return;
            }
            if (jSONObject.has("children") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.getJSONArray("children"))) {
                Intrinsics.checkNotNull(jSONObject);
                int length3 = jSONObject.getJSONArray("children").length();
                for (int i3 = 0; i3 < length3; i3++) {
                    JSONObject jSONObject2 = jSONObject.getJSONArray("children").getJSONObject(i3);
                    if (StringsKt.equals(str, jSONObject2.optString("groupId", ""), true)) {
                        JSONArray jSONArray6 = jSONObject2.getJSONArray("firstPartyCookies");
                        Intrinsics.checkNotNullExpressionValue(jSONArray6, "getJSONArray(...)");
                        a.a(jSONArray2, jSONArray6);
                    }
                }
            }
            i++;
            jSONArray3 = jSONArray;
        }
    }
}
