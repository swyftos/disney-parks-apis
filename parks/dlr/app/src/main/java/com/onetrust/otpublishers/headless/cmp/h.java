package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPUtils.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,997:1\n1#2:998\n*E\n"})
public final class h {
    public static boolean a = true;

    @NotNull
    public static String b = "";

    @NotNull
    public static String c = "";

    public static final class a {
        @NotNull
        public static String a() {
            return h.b;
        }

        @JvmStatic
        @NotNull
        public static String b(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter(str2, "cmpKeyName");
            return h.a ? str2 : str;
        }

        @NotNull
        public static String c() {
            return h.c;
        }

        public static boolean d() {
            return h.a;
        }
    }

    @JvmStatic
    @NotNull
    public static final Object a(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "nonCMPKeyName");
        return a ? Integer.valueOf(i) : str;
    }

    @NotNull
    public static String b(long j, @NotNull com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar) {
        String str;
        Intrinsics.checkNotNullParameter(cVar, "vendorDetailData");
        if (j <= 0) {
            return "0 " + cVar.m();
        }
        long j2 = 2629746;
        int i = (int) (j / j2);
        int i2 = ((int) (j % j2)) / 86400;
        String str2 = "";
        if (i == 0) {
            str = "";
        } else if (i != 1) {
            str = i + EADetailsManagerImpl.NAME_SPACER + cVar.o();
        } else {
            str = i + EADetailsManagerImpl.NAME_SPACER + cVar.n();
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 < 30) {
                    str2 = i2 + EADetailsManagerImpl.NAME_SPACER + cVar.m();
                }
                if (30 == i2) {
                    int i3 = i + 1;
                    if (i3 == 1) {
                        str = i3 + EADetailsManagerImpl.NAME_SPACER + cVar.n();
                    } else {
                        str = i3 + EADetailsManagerImpl.NAME_SPACER + cVar.o();
                    }
                }
            } else {
                str2 = i2 + EADetailsManagerImpl.NAME_SPACER + cVar.l();
            }
        } else if (str == null || str.length() == 0) {
            str2 = "0 " + cVar.m();
        }
        return str + EADetailsManagerImpl.NAME_SPACER + str2;
    }

    public static String c(Context context) {
        try {
            return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString() + "/" + context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            OTLogger.g("OTCMP", "Error getting app name and version: " + e.getMessage());
            return "Unknown App/1.0.0";
        }
    }

    @NotNull
    public static String d(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "environment");
        Intrinsics.checkNotNullParameter(str2, ItineraryHybridActivity.URL_PARAM);
        return (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) ? StringsKt.replace(str2, ".io", ".dev", true) : str2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01aa  */
    @NotNull
    public static String e(@NotNull String str, boolean z, @NotNull Context context) throws JSONException {
        Object obj;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Object obj2;
        Intrinsics.checkNotNullParameter(str, "interactionType");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (str) {
            case "SDKList - Reject All":
                obj = "SDK_LIST_REJECT_ALL";
                break;
            case "Google Ads - Confirm":
                obj = "GOOGLE_ADS_CONFIRM";
                break;
            case "PREFERENCE_CENTER_CLOSE":
                obj = "BANNER_CLOSE";
                break;
            case "Google Ads - OptOut":
                obj = "GOOGLE_ADS_OPTOUT";
                break;
            case "Banner - Continue Without Accepting":
                obj = "BANNER_CONTINUE_WITHOUT_ACCEPTING";
                break;
            case "Preference Center - Reject All":
                obj = "PREFERENCE_CENTER_REJECT_ALL";
                break;
            case "VendorList - Confirm":
                obj = "VENDOR_LIST_CONFIRM";
                break;
            case "VendorList - Allow All":
                obj = "VENDOR_LIST_ALLOW_ALL";
                break;
            case "Banner - Close":
                obj = "BANNER_CLOSE";
                break;
            case "VendorList - Reject All":
                obj = "VENDOR_LIST_REJECT_ALL";
                break;
            case "PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING":
                obj = "BANNER_CONTINUE_WITHOUT_ACCEPTING";
                break;
            case "SDKList - Allow All":
                obj = "SDK_LIST_ALLOW_ALL";
                break;
            case "SYNC_PROFILE":
                obj = OTConsentInteractionType.SYNC_PROFILE;
                break;
            case "Banner - Reject All":
                obj = "BANNER_REJECT_ALL";
                break;
            case "Preference Center - Confirm":
                obj = "PREFERENCE_CENTER_CONFIRM";
                break;
            case "Banner - Allow All":
                obj = "BANNER_ALLOW_ALL";
                break;
            case "Preference Center - Allow All":
                obj = "PREFERENCE_CENTER_ALLOW_ALL";
                break;
            case "SDKList - Confirm":
                obj = "SDK_LIST_CONFIRM";
                break;
            default:
                obj = "";
                break;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interactionType", obj);
        String strC = c(context);
        String strR = r(context);
        String property = System.getProperty("http.agent");
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(property == null ? "Unknown" : property, new char[]{' '}, false, 0, 6, (Object) null));
        jSONObject.put("UserAgent", strC + EADetailsManagerImpl.NAME_SPACER + strR + EADetailsManagerImpl.NAME_SPACER + (str2 != null ? str2 : "Unknown"));
        if (z) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = a;
            if (z3) {
                if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    z2 = true;
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                    }
                }
                hVar = null;
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectG = g(sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", ""));
            JSONObject jSONObjectG2 = g(sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", ""));
            JSONArray jSONArray = new JSONArray();
            int length = jSONObjectG.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArrayNames = jSONObjectG.names();
                Object obj3 = jSONArrayNames != null ? jSONArrayNames.get(i) : null;
                int i2 = length;
                boolean z4 = jSONObjectG.optInt(String.valueOf(obj3)) == 1;
                int i3 = i;
                new JSONObject().put("groupId", String.valueOf(obj3));
                jSONObject3.put("groupId", obj3);
                jSONObject3.put("status", z4);
                if (jSONObjectG2.has(String.valueOf(obj3))) {
                    jSONObject3.put("liStatus", jSONObjectG2.optInt(String.valueOf(obj3)) == 1);
                }
                if (jSONObject3.length() > 0) {
                    jSONArray.put(jSONObject3);
                }
                i = i3 + 1;
                length = i2;
            }
            int i4 = 0;
            for (int length2 = jSONObjectG2.length(); i4 < length2; length2 = length2) {
                JSONObject jSONObject4 = new JSONObject();
                JSONArray jSONArrayNames2 = jSONObjectG2.names();
                String string2 = (jSONArrayNames2 == null || (obj2 = jSONArrayNames2.get(i4)) == null) ? null : obj2.toString();
                if (!jSONObjectG.has(string2)) {
                    boolean z5 = jSONObjectG2.optInt(string2) == 1;
                    jSONObject4.put("groupId", string2);
                    jSONObject4.put("liStatus", z5);
                }
                if (jSONObject4.length() > 0) {
                    jSONArray.put(jSONObject4);
                }
                i4++;
            }
            jSONObject2.put("purposesStatus", jSONArray);
            JSONObject jSONObjectG3 = g(sharedPreferences.getString("OT_CMP_SDK_IDS", ""));
            JSONArray jSONArray2 = new JSONArray();
            int length3 = jSONObjectG3.length();
            for (int i5 = 0; i5 < length3; i5++) {
                JSONObject jSONObject5 = new JSONObject();
                JSONArray jSONArrayNames3 = jSONObjectG3.names();
                Object obj4 = jSONArrayNames3 != null ? jSONArrayNames3.get(i5) : null;
                boolean z6 = jSONObjectG3.optInt(obj4 != null ? obj4.toString() : null) == 1;
                jSONObject5.put("sdkId", obj4);
                jSONObject5.put("status", z6);
                jSONArray2.put(jSONObject5);
            }
            if (jSONArray2.length() > 0) {
                jSONObject2.put("sdkStatus", jSONArray2);
            }
            JSONObject jSONObjectG4 = g(sharedPreferences.getString("OT_CMP_ACTIVE_VL", ""));
            JSONArray jSONArray3 = new JSONArray();
            int length4 = jSONObjectG4.length();
            for (int i6 = 0; i6 < length4; i6++) {
                JSONArray jSONArrayNames4 = jSONObjectG4.names();
                Object obj5 = jSONArrayNames4 != null ? jSONArrayNames4.get(i6) : null;
                JSONObject jSONObject6 = jSONObjectG4.getJSONObject(String.valueOf(obj5));
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("vId", obj5);
                jSONObject7.put("status", jSONObject6.getInt("consentStatus") == 1);
                jSONObject7.put("liStatus", jSONObject6.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) == 1);
                jSONArray3.put(jSONObject7);
            }
            if (jSONArray3.length() > 0) {
                jSONObject2.put("iabVendorsStatus", jSONArray3);
            }
            JSONObject jSONObjectG5 = g(sharedPreferences.getString("OT_CMP_ACTIVE_GOOGLE_VL", ""));
            JSONArray jSONArray4 = new JSONArray();
            int length5 = jSONObjectG5.length();
            for (int i7 = 0; i7 < length5; i7++) {
                JSONArray jSONArrayNames5 = jSONObjectG5.names();
                Object obj6 = jSONArrayNames5 != null ? jSONArrayNames5.get(i7) : null;
                JSONObject jSONObject8 = jSONObjectG5.getJSONObject(String.valueOf(obj6));
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("vId", obj6);
                jSONObject9.put("status", jSONObject8.getInt("consentStatus") == 1);
                jSONObject9.put("liStatus", false);
                jSONArray4.put(jSONObject9);
            }
            if (jSONArray4.length() > 0) {
                jSONObject2.put("googleVendorsStatus", jSONArray4);
            }
            JSONObject jSONObjectG6 = g(sharedPreferences.getString("OT_CMP_ACTIVE_GENERAL_VL", ""));
            JSONArray jSONArray5 = new JSONArray();
            int length6 = jSONObjectG6.length();
            for (int i8 = 0; i8 < length6; i8++) {
                JSONArray jSONArrayNames6 = jSONObjectG6.names();
                Object obj7 = jSONArrayNames6 != null ? jSONArrayNames6.get(i8) : null;
                JSONObject jSONObject10 = jSONObjectG6.getJSONObject(String.valueOf(obj7));
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("vId", obj7);
                jSONObject11.put("status", jSONObject10.getInt("toggleStatus") >= 1);
                jSONObject11.put("liStatus", false);
                jSONArray5.put(jSONObject11);
            }
            if (jSONArray5.length() > 0) {
                jSONObject2.put("generalVendorsStatus", jSONArray5);
            }
            jSONObject.put(OTVendorUtils.CONSENT_TYPE, jSONObject2);
        }
        JSONObject jSONObjectY = y(context);
        if (jSONObjectY != null && jSONObjectY.length() > 0) {
            jSONObject.put("customDataElements", jSONObjectY);
        }
        OTLogger.c("OTCMP", "getConsentApiInputData: " + jSONObject);
        String string3 = JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    @NotNull
    public static JSONArray f(@Nullable Context context, @Nullable JSONArray jSONArray) {
        if (context == null || jSONArray == null || com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
            return new JSONArray();
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObjectB = new com.onetrust.otpublishers.headless.cmp.preference.a(context).b();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                String strOptString = jSONArray.optString(i);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0 && jSONObjectB.has(strOptString)) {
                    jSONArray2.put(jSONObjectB.optString(strOptString));
                }
            } catch (Exception e) {
                OTLogger.g("OTCMP", "Error creating SDK object: " + e.getMessage());
            }
        }
        return jSONArray2;
    }

    public static JSONObject g(String str) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return new JSONObject(str);
            }
        }
        return new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static void h(int i, @NotNull Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putInt("OT_CMP_MIGRATION_STATUS", i).apply();
    }

    public static void i(long j, long j2, int i) {
        String str;
        long j3 = j - j2;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j3);
        long j4 = j3 % ((long) 1000);
        switch (i) {
            case 10:
                str = "Time taken for Banner data fetch: ";
                break;
            case 11:
                str = "Time taken for PC data fetch: ";
                break;
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                str = "Time taken for Vendor data fetch: ";
                break;
            default:
                str = "Time taken for OT SDK CMP all network calls: ";
                break;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s %d.%d s", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds), Long.valueOf(j4)}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        OTLogger.a("OTCMP", 3, str2);
    }

    public static void j(@NotNull Context context, @Nullable final com.google.android.material.bottomsheet.b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        new androidx.appcompat.app.c.a(context).setTitle("No Data Found").h("Unable to render UI as data was not fetched successfully. Please try after some time.").b(true).o("Dismiss", new DialogInterface.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                h.m(bVar, dialogInterface, i);
            }
        }).r();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static void k(@NotNull Context context, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z2 = true;
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z2 = true;
            } else {
                aVar = null;
            }
        }
        if (a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        sharedPreferences.edit().putBoolean("OT_CMP_OFFLINE_DATA_FLAG", z).apply();
    }

    public static void l(SharedPreferences sharedPreferences, SharedPreferences.Editor editor, String str) {
        String string = sharedPreferences.getString(str, "");
        if (string == null || string.length() == 0) {
            return;
        }
        editor.putString(str, string);
    }

    public static final void m(com.google.android.material.bottomsheet.b bVar, DialogInterface dialogInterface, int i) {
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public static void n(@Nullable String str, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "cmpSharedPref");
        if (str != null && !Intrinsics.areEqual(str, BuildConfig.VERSION_NAME) && str.length() == 0) {
            sharedPreferences.edit().putBoolean("OT_CMP_UC_PURPOSE_FLOW_ENABLED", false).apply();
        } else if (str != null) {
            sharedPreferences.edit().putBoolean("OT_CMP_UC_PURPOSE_FLOW_ENABLED", StringsKt.equals(str, "true", true)).apply();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static long o(@NotNull Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_CMP_LAST_CONSENTED_DATE", "");
        if (string2 == null) {
            return 0L;
        }
        try {
            if (string2.length() == 0) {
                return 0L;
            }
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH).parse(string2);
            Intrinsics.checkNotNull(date, "null cannot be cast to non-null type java.util.Date");
            return date.getTime();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static int p(@NotNull Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getInt("OT_CMP_MIGRATION_STATUS", -1);
    }

    @NotNull
    public static String q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return w(context) ? "Android TV" : "Android";
    }

    public static String r(Context context) {
        return q(context) + "/" + Build.VERSION.SDK_INT;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    @NotNull
    public static String s(@NotNull Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (a) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = a;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar2 = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar2 = null;
                        z = false;
                    }
                }
            } else {
                if (a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar2 = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar2 = null;
                    z = false;
                }
            }
            if (a && z) {
                sharedPreferences = aVar2;
            } else if (z) {
                sharedPreferences = hVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return String.valueOf(sharedPreferences.getString("OT_CMP_INTERNAL_SDK_GROUP_MAP", ""));
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z3 = a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                    z = false;
                }
            }
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                aVar = null;
                z = false;
            }
        }
        if (a && z) {
            sharedPreferences2 = aVar;
        } else if (z) {
            sharedPreferences2 = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        return String.valueOf(sharedPreferences2.getString("OTT_INTERNAL_SDK_GROUP_MAP", ""));
    }

    @NotNull
    public static JSONObject t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b().getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        if (string == null || string.length() == 0) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject(string);
        OTLogger.c("OTCMP", "getVendorCountForCategory " + jSONObject);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    public static boolean u(@NotNull Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getBoolean("OTT_LOAD_OFFLINE_DATA", false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0059  */
    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0063  */
    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    /* JADX WARN: Code duplicated, block: B:41:0x0113  */
    public static boolean v(@NotNull Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                z = true;
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        if (!sharedPreferences.getBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true)) {
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z4 = a;
            if (z4) {
                if (a0.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                    z2 = true;
                    hVar2 = null;
                } else {
                    if (a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                        aVar2 = null;
                    } else {
                        z2 = false;
                        aVar2 = null;
                        hVar2 = null;
                    }
                }
            } else {
                if (a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar2 = null;
                } else {
                    z2 = false;
                    aVar2 = null;
                    hVar2 = null;
                }
            }
            if (a && z2) {
                sharedPreferences2 = aVar2;
            } else if (z2) {
                sharedPreferences2 = hVar2;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences2, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences2);
            String string3 = sharedPreferences2.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string3 != null && string3.length() != 0) {
                new JSONObject(string3);
            }
            Intrinsics.checkNotNull(sharedPreferences2);
            String string4 = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.a.d((string4 == null || string4.length() == 0) ? new JSONObject() : new JSONObject(string4))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static boolean w(@NotNull Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getInt("OT_UI_MODE_TYPE", 102) == 101;
    }

    public static void x(@NotNull Context context) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        OTLogger.h("OTCMP", "Migrating Non cmp data to CMP data");
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
        if (!dVar.t()) {
            OTLogger.c("multiProfileEnabled", "migrateActiveUserData flow ,calling enableMultiProfile.");
            dVar.j();
        }
        if (p(context) == -1) {
            h(2, context);
        }
        SharedPreferences sharedPreferencesB = new com.onetrust.otpublishers.headless.Internal.Preferences.e("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", context).b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        SharedPreferences sharedPreferencesB2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", context).b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB2, "getSharedPreferences(...)");
        String string = sharedPreferencesB.getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return;
        }
        JSONArray jSONArray = new JSONArray(string);
        if (jSONArray.length() == 0) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB2.edit();
        editorEdit.putString("OT_MULTI_PROFILE_ID_MAP", string);
        editorEdit.putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", sharedPreferencesB.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null));
        String string2 = sharedPreferencesB.getString("OTT_DOMAIN", "");
        editorEdit.putString("OTT_DOMAIN", string2);
        editorEdit.putString("OTT_LANG_CODE", sharedPreferencesB.getString("OTT_LANG_CODE", null));
        String string3 = sharedPreferencesB.getString("OT_ACTIVE_PROFILE_ID", null);
        editorEdit.putString("OT_ACTIVE_PROFILE_ID", string3);
        editorEdit.putString("OT_GENERIC_PROFILE_IDENTIFIER", sharedPreferencesB.getString("OT_GENERIC_PROFILE_IDENTIFIER", ""));
        String string4 = sharedPreferencesB.getString("OTT_REGION_CODE", "");
        editorEdit.putString("OTT_REGION_CODE", string4);
        String string5 = sharedPreferencesB.getString("OTT_COUNTRY_CODE", "");
        editorEdit.putString("OTT_COUNTRY_CODE", string5);
        String string6 = sharedPreferencesB.getString("OTT_SDK_API_VERSION", "");
        editorEdit.putString("OTT_SDK_API_VERSION", string6);
        String string7 = sharedPreferencesB.getString("OTT_BLOBLOCATION", "");
        editorEdit.putString("OTT_BLOBLOCATION", string7);
        boolean z2 = false;
        editorEdit.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", sharedPreferencesB.getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false));
        editorEdit.apply();
        String string8 = sharedPreferencesB.getString("OTT_FORMATTED_DATA_TO_RETURN", "");
        int length = jSONArray.length();
        int i = 0;
        while (i < length) {
            int i2 = i;
            try {
                String string9 = jSONArray.getString(i2);
                String strN = new com.onetrust.otpublishers.headless.Internal.profile.d(context).n(string9);
                try {
                    StringBuilder sb = new StringBuilder();
                    str = string8;
                    try {
                        sb.append("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        sb.append(strN);
                        z = false;
                        try {
                            SharedPreferences sharedPreferences = context.getSharedPreferences(sb.toString(), 0);
                            length = length;
                            try {
                                SharedPreferences sharedPreferencesB3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, string9, (Object) null).b();
                                Intrinsics.checkNotNullExpressionValue(sharedPreferencesB3, "getSharedPreferences(...)");
                                try {
                                    String string10 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string10) || string10 == null || Long.parseLong(string10) <= 0) {
                                        i2 = i2;
                                        string5 = string5;
                                        string7 = string7;
                                        str = str;
                                        z = false;
                                        string6 = string6;
                                    } else {
                                        SharedPreferences.Editor editorEdit2 = sharedPreferencesB3.edit();
                                        String str2 = string6;
                                        try {
                                            OTSdkParams oTSdkParamsB = com.onetrust.otpublishers.headless.Internal.d.b(sharedPreferences, editorEdit2, string4, string5, str2);
                                            Intrinsics.checkNotNullExpressionValue(oTSdkParamsB, "saveAndGetSDKParams(...)");
                                            Intrinsics.checkNotNull(sharedPreferences);
                                            string5 = string5;
                                            str = str;
                                            i2 = i2;
                                            string7 = string7;
                                            string6 = str2;
                                            z = false;
                                            try {
                                                editorEdit2.putString("OT_CMP_OT_CONSENT_STR", d.a(context, sharedPreferences, string9, string7, string2, str, oTSdkParamsB, Long.parseLong(string10)));
                                                if (StringsKt.equals(string9, string3, true)) {
                                                    Intrinsics.checkNotNull(editorEdit2);
                                                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                                    Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
                                                    l(defaultSharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_TCSTRING);
                                                    l(defaultSharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_TCFEU2_STRING);
                                                    l(defaultSharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
                                                    l(defaultSharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_HDR_GPP_STRING);
                                                } else {
                                                    Intrinsics.checkNotNull(editorEdit2);
                                                    l(sharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_TCSTRING);
                                                    l(sharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_TCFEU2_STRING);
                                                    l(sharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
                                                    l(sharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_HDR_GPP_STRING);
                                                }
                                                editorEdit2.apply();
                                            } catch (Exception e) {
                                                e = e;
                                                OTLogger.g("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            i2 = i2;
                                            string5 = string5;
                                            string7 = string7;
                                            str = str;
                                            z = false;
                                            string6 = str2;
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    z = false;
                                    string6 = string6;
                                    OTLogger.g("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
                                    i = i2 + 1;
                                    string7 = string7;
                                    string8 = str;
                                    string5 = string5;
                                    length = length;
                                    string6 = string6;
                                    z2 = z;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                string6 = string6;
                                OTLogger.g("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
                                i = i2 + 1;
                                string7 = string7;
                                string8 = str;
                                string5 = string5;
                                length = length;
                                string6 = string6;
                                z2 = z;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            length = length;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        length = length;
                    }
                } catch (Exception e7) {
                    e = e7;
                    z = false;
                    str = string8;
                    OTLogger.g("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
                    i = i2 + 1;
                    string7 = string7;
                    string8 = str;
                    string5 = string5;
                    length = length;
                    string6 = string6;
                    z2 = z;
                }
            } catch (Exception e8) {
                e = e8;
                z = z2;
            }
            i = i2 + 1;
            string7 = string7;
            string8 = str;
            string5 = string5;
            length = length;
            string6 = string6;
            z2 = z;
        }
        if (p(context) < 5) {
            h(5, context);
        }
    }

    public static JSONObject y(Context context) {
        String string = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b().getString("OT_DS_DATA_ELEMENT_OBJECT", "");
        if (string != null && string.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has("InteractionType")) {
                    jSONObject.remove("InteractionType");
                }
                if (jSONObject.has("Country")) {
                    jSONObject.remove("Country");
                }
                return jSONObject;
            } catch (JSONException e) {
                OTLogger.g("OTCMP", "Error parsing customDataElements JSON: " + e.getMessage());
            }
        }
        return null;
    }
}
