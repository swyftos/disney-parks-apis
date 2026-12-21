package com.onetrust.otpublishers.headless.cmp;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.preference.PreferenceManager;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.ProfileAgeRange;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.k;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0104l;
import com.twilio.voice.EventKeys;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPUtils.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,1102:1\n1#2:1103\n39#3,12:1104\n*S KotlinDebug\n*F\n+ 1 OTCMPUtils.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPUtils\n*L\n979#1:1104,12\n*E\n"})
public final class h {
    public static boolean a = true;
    public static String b = "";
    public static String c = "";

    public static final class a {
        public static String a() {
            return h.b;
        }

        public static String b() {
            return h.c;
        }

        public static boolean c() {
            return h.a;
        }

        @JvmStatic
        public static String a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter(str2, "cmpKeyName");
            return h.a ? str2 : str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static void a(int i, Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putInt("OT_CMP_MIGRATION_STATUS", i).apply();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static long b(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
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
    public static int c(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getInt("OT_CMP_MIGRATION_STATUS", -1);
    }

    public static String d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return j(context) ? "Android TV" : "Android";
    }

    public static String e(Context context) {
        return d(context) + "/" + Build.VERSION.SDK_INT;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static String f(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return String.valueOf(sharedPreferences.getString("OT_CMP_INTERNAL_SDK_GROUP_MAP", ""));
    }

    public static JSONObject g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b().getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        if (string == null || string.length() == 0) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject(string);
        OTLogger.a("OTCMP", "getVendorCountForCategory " + jSONObject);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    public static boolean h(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        return sharedPreferences.getBoolean("OTT_LOAD_OFFLINE_DATA", false);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:26:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0124  */
    /* JADX WARN: Code duplicated, block: B:47:0x0135  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141  */
    public static boolean i(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean z3 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
        OTLogger.a("NWUtils", 4, "isConnected = " + z3);
        if (!z3) {
            return false;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = a;
        if (z4) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                z = true;
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new b.C0063b(context));
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z5 = a;
        if (z5) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                z2 = true;
                aVar2 = aVar3;
                gVar2 = null;
            } else {
                if (a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar2 = null;
                } else {
                    z2 = false;
                    aVar2 = null;
                    gVar2 = null;
                }
            }
        } else {
            if (a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
                aVar2 = null;
            } else {
                z2 = false;
                aVar2 = null;
                gVar2 = null;
            }
        }
        if (a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = gVar2;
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
        boolean zA = com.onetrust.otpublishers.headless.Internal.a.a((string4 == null || string4.length() == 0) ? new JSONObject() : new JSONObject(string4));
        String string5 = sharedPreferences2.getString("OT_CMP_VENDOR_DATA", "");
        return sharedPreferences.getBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true) || zA || ((string5 != null ? string5 : "").length() == 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static boolean j(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getInt("OT_UI_MODE_TYPE", 102) == 101;
    }

    public static void k(Context context) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        OTLogger.d("OTCMP", "Migrating Non cmp data to CMP data");
        com.onetrust.otpublishers.headless.Internal.profile.c cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
        if (!cVar.h()) {
            OTLogger.a("multiProfileEnabled", "migrateActiveUserData flow ,calling enableMultiProfile.");
            cVar.b();
        }
        SharedPreferences sharedPreferencesB = new com.onetrust.otpublishers.headless.Internal.Preferences.e("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", context).b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        SharedPreferences sharedPreferencesB2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", context).b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB2, "getSharedPreferences(...)");
        String string = sharedPreferencesB.getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            OTLogger.a("OTCMP", "No profile data to migrate. Skipping migration.");
            return;
        }
        JSONArray jSONArray = new JSONArray(string);
        if (jSONArray.length() == 0) {
            OTLogger.a("OTCMP", "Profile map is empty. Skipping migration.");
            return;
        }
        if (c(context) == -1) {
            a(2, context);
            OTLogger.d("OTCMP", "Migration status set to IN_PROGRESS. Starting data migration.");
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
                String strC = new com.onetrust.otpublishers.headless.Internal.profile.c(context).c(string9);
                try {
                    StringBuilder sb = new StringBuilder();
                    str = string8;
                    try {
                        sb.append("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        sb.append(strC);
                        z = false;
                        try {
                            SharedPreferences sharedPreferences = context.getSharedPreferences(sb.toString(), 0);
                            length = length;
                            try {
                                SharedPreferences sharedPreferencesB3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, string9, (Object) null).b();
                                Intrinsics.checkNotNullExpressionValue(sharedPreferencesB3, "getSharedPreferences(...)");
                                try {
                                    String string10 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                                    if (com.onetrust.otpublishers.headless.Internal.d.a(string10) || string10 == null || Long.parseLong(string10) <= 0) {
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
                                            OTSdkParams oTSdkParamsA = com.onetrust.otpublishers.headless.Internal.d.a(sharedPreferences, editorEdit2, string4, string5, str2);
                                            Intrinsics.checkNotNullExpressionValue(oTSdkParamsA, "saveAndGetSDKParams(...)");
                                            Intrinsics.checkNotNull(sharedPreferences);
                                            string5 = string5;
                                            str = str;
                                            i2 = i2;
                                            string7 = string7;
                                            string6 = str2;
                                            z = false;
                                            try {
                                                editorEdit2.putString("OT_CMP_OT_CONSENT_STR", e.a(context, sharedPreferences, string9, string7, string2, str, oTSdkParamsA, Long.parseLong(string10)));
                                                if (StringsKt.equals(string9, string3, true)) {
                                                    Intrinsics.checkNotNull(editorEdit2);
                                                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                                    Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
                                                    a(defaultSharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_TCSTRING);
                                                    a(defaultSharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_TCFEU2_STRING);
                                                    a(defaultSharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
                                                    a(defaultSharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_HDR_GPP_STRING);
                                                } else {
                                                    Intrinsics.checkNotNull(editorEdit2);
                                                    a(sharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_TCSTRING);
                                                    a(sharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_TCFEU2_STRING);
                                                    a(sharedPreferences, editorEdit2, OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
                                                    a(sharedPreferences, editorEdit2, OTGppKeys.IAB_GPP_HDR_GPP_STRING);
                                                }
                                                editorEdit2.apply();
                                            } catch (Exception e) {
                                                e = e;
                                                OTLogger.c("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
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
                                    OTLogger.c("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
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
                                OTLogger.c("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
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
                    OTLogger.c("OTCMP", "Error on cmp migration profile flow : " + e.getMessage());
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
        if (c(context) < 5) {
            a(5, context);
        }
    }

    public static JSONObject l(Context context) {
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
                OTLogger.c("OTCMP", "Error parsing customDataElements JSON: " + e.getMessage());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static void m(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
        editorEdit.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static void a(Context context, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z3) {
            if (z3) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z2 = true;
            } else {
                aVar = null;
            }
        }
        if (a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        sharedPreferences.edit().putBoolean("OT_CMP_OFFLINE_DATA_FLAG", z).apply();
    }

    public static void a(SharedPreferences sharedPreferences, SharedPreferences.Editor editor, String str) {
        String string = sharedPreferences.getString(str, "");
        if (string == null || string.length() == 0) {
            return;
        }
        editor.putString(str, string);
    }

    public static String a(Context context) {
        try {
            return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString() + "/" + context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Error getting app name and version: " + e.getMessage());
            return "Unknown App/1.0.0";
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x018b  */
    /* JADX WARN: Code duplicated, block: B:90:0x018f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0195  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String a(String str, boolean z, Context context) throws JSONException {
        String str2;
        Context context2;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Object obj;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String str4 = str;
        Intrinsics.checkNotNullParameter(str4, "interactionType");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (str4.hashCode()) {
            case -1779112261:
                if (str4.equals(OTConsentInteractionType.SDK_LIST_REJECT_ALL)) {
                    str4 = "SDK_LIST_REJECT_ALL";
                }
                break;
            case -1747305322:
                if (str4.equals(OTConsentInteractionType.GOOGLE_ADS_CONFIRM)) {
                    str4 = "GOOGLE_ADS_CONFIRM";
                }
                break;
            case -1512849659:
                if (str4.equals(OTConsentInteractionType.GOOGLE_ADS_OPT_OUT)) {
                    str4 = "GOOGLE_ADS_OPTOUT";
                }
                break;
            case -1459438256:
                if (str4.equals(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING)) {
                    str4 = "BANNER_CONTINUE_WITHOUT_ACCEPTING";
                }
                break;
            case -1400785255:
                if (str4.equals(OTConsentInteractionType.PC_REJECT_ALL)) {
                    str4 = "PREFERENCE_CENTER_REJECT_ALL";
                }
                break;
            case -1092776909:
                if (str4.equals(OTConsentInteractionType.VENDOR_LIST_CONFIRM)) {
                    str4 = "VENDOR_LIST_CONFIRM";
                }
                break;
            case -1012041507:
                if (str4.equals(OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL)) {
                    str4 = "VENDOR_LIST_ALLOW_ALL";
                }
                break;
            case -839096495:
                if (str4.equals(OTConsentInteractionType.BANNER_CLOSE)) {
                    str4 = "BANNER_CLOSE";
                }
                break;
            case -558785747:
                if (str4.equals(OTConsentInteractionType.VENDOR_LIST_REJECT_ALL)) {
                    str4 = "VENDOR_LIST_REJECT_ALL";
                }
                break;
            case 472613775:
                if (str4.equals(OTConsentInteractionType.SDK_LIST_ALLOW_ALL)) {
                    str4 = "SDK_LIST_ALLOW_ALL";
                }
                break;
            case 592315365:
                if (str4.equals(OTConsentInteractionType.SYNC_PROFILE)) {
                    str4 = OTConsentInteractionType.SYNC_PROFILE;
                }
                break;
            case 912162759:
                if (str4.equals(OTConsentInteractionType.BANNER_REJECT_ALL)) {
                    str4 = "BANNER_REJECT_ALL";
                }
                break;
            case 1242892359:
                if (str4.equals(OTConsentInteractionType.PC_CONFIRM)) {
                    str4 = "PREFERENCE_CENTER_CONFIRM";
                }
                break;
            case 1390713091:
                if (str4.equals(OTConsentInteractionType.BANNER_ALLOW_ALL)) {
                    str4 = "BANNER_ALLOW_ALL";
                }
                break;
            case 1593196529:
                if (str4.equals(OTConsentInteractionType.PC_ALLOW_ALL)) {
                    str4 = "PREFERENCE_CENTER_ALLOW_ALL";
                }
                break;
            case 1684183909:
                if (str4.equals(OTConsentInteractionType.SDK_LIST_CONFIRM)) {
                    str4 = "SDK_LIST_CONFIRM";
                }
                break;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interactionType", str4);
        String strA = a(context);
        String strE = e(context);
        String property = System.getProperty("http.agent");
        String str5 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(property == null ? "Unknown" : property, new char[]{SafeJsonPrimitive.NULL_CHAR}, false, 0, 6, (Object) null));
        jSONObject.put("UserAgent", strA + " " + strE + " " + (str5 != null ? str5 : "Unknown"));
        String str6 = "OTCMP";
        if (z) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = a;
            if (z3) {
                if (z3) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                    }
                }
                gVar = null;
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    gVar = null;
                }
            }
            if (a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = gVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectA = a(sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", ""));
            JSONObject jSONObjectA2 = a(sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", ""));
            JSONArray jSONArray = new JSONArray();
            int length = jSONObjectA.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObject3 = new JSONObject();
                int i2 = length;
                JSONArray jSONArrayNames = jSONObjectA.names();
                Object obj2 = jSONArrayNames != null ? jSONArrayNames.get(i) : null;
                int i3 = i;
                String str7 = str6;
                boolean z4 = jSONObjectA.optInt(String.valueOf(obj2)) == 1;
                new JSONObject().put("groupId", String.valueOf(obj2));
                jSONObject3.put("groupId", obj2);
                jSONObject3.put("status", z4);
                if (jSONObjectA2.has(String.valueOf(obj2))) {
                    jSONObject3.put("liStatus", jSONObjectA2.optInt(String.valueOf(obj2)) == 1);
                }
                if (jSONObject3.length() > 0) {
                    jSONArray.put(jSONObject3);
                }
                i = i3 + 1;
                length = i2;
                str6 = str7;
            }
            str2 = str6;
            int i4 = 0;
            for (int length2 = jSONObjectA2.length(); i4 < length2; length2 = length2) {
                JSONObject jSONObject4 = new JSONObject();
                JSONArray jSONArrayNames2 = jSONObjectA2.names();
                String string2 = (jSONArrayNames2 == null || (obj = jSONArrayNames2.get(i4)) == null) ? null : obj.toString();
                if (!jSONObjectA.has(string2)) {
                    boolean z5 = jSONObjectA2.optInt(string2) == 1;
                    jSONObject4.put("groupId", string2);
                    jSONObject4.put("liStatus", z5);
                }
                if (jSONObject4.length() > 0) {
                    jSONArray.put(jSONObject4);
                }
                i4++;
            }
            jSONObject2.put("purposesStatus", jSONArray);
            JSONObject jSONObjectA3 = a(sharedPreferences.getString("OT_CMP_SDK_IDS", ""));
            JSONArray jSONArray2 = new JSONArray();
            int length3 = jSONObjectA3.length();
            for (int i5 = 0; i5 < length3; i5++) {
                JSONObject jSONObject5 = new JSONObject();
                JSONArray jSONArrayNames3 = jSONObjectA3.names();
                Object obj3 = jSONArrayNames3 != null ? jSONArrayNames3.get(i5) : null;
                boolean z6 = jSONObjectA3.optInt(obj3 != null ? obj3.toString() : null) == 1;
                jSONObject5.put("sdkId", obj3);
                jSONObject5.put("status", z6);
                jSONArray2.put(jSONObject5);
            }
            if (jSONArray2.length() > 0) {
                jSONObject2.put("sdkStatus", jSONArray2);
            }
            JSONObject jSONObjectA4 = a(sharedPreferences.getString("OT_CMP_ACTIVE_VL", ""));
            JSONArray jSONArray3 = new JSONArray();
            int length4 = jSONObjectA4.length();
            for (int i6 = 0; i6 < length4; i6++) {
                JSONArray jSONArrayNames4 = jSONObjectA4.names();
                Object obj4 = jSONArrayNames4 != null ? jSONArrayNames4.get(i6) : null;
                JSONObject jSONObject6 = jSONObjectA4.getJSONObject(String.valueOf(obj4));
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("vId", obj4);
                jSONObject7.put("status", jSONObject6.getInt("consentStatus") == 1);
                jSONObject7.put("liStatus", jSONObject6.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) == 1);
                jSONArray3.put(jSONObject7);
            }
            if (jSONArray3.length() > 0) {
                jSONObject2.put("iabVendorsStatus", jSONArray3);
            }
            JSONObject jSONObjectA5 = a(sharedPreferences.getString("OT_CMP_ACTIVE_GOOGLE_VL", ""));
            JSONArray jSONArray4 = new JSONArray();
            int length5 = jSONObjectA5.length();
            for (int i7 = 0; i7 < length5; i7++) {
                JSONArray jSONArrayNames5 = jSONObjectA5.names();
                Object obj5 = jSONArrayNames5 != null ? jSONArrayNames5.get(i7) : null;
                JSONObject jSONObject8 = jSONObjectA5.getJSONObject(String.valueOf(obj5));
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("vId", obj5);
                jSONObject9.put("status", jSONObject8.getInt("consentStatus") == 1);
                jSONObject9.put("liStatus", false);
                jSONArray4.put(jSONObject9);
            }
            if (jSONArray4.length() > 0) {
                jSONObject2.put("googleVendorsStatus", jSONArray4);
            }
            JSONObject jSONObjectA6 = a(sharedPreferences.getString("OT_CMP_ACTIVE_GENERAL_VL", ""));
            JSONArray jSONArray5 = new JSONArray();
            int length6 = jSONObjectA6.length();
            for (int i8 = 0; i8 < length6; i8++) {
                JSONArray jSONArrayNames6 = jSONObjectA6.names();
                Object obj6 = jSONArrayNames6 != null ? jSONArrayNames6.get(i8) : null;
                JSONObject jSONObject10 = jSONObjectA6.getJSONObject(String.valueOf(obj6));
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("vId", obj6);
                jSONObject11.put("status", jSONObject10.getInt("toggleStatus") >= 1);
                jSONObject11.put("liStatus", false);
                jSONArray5.put(jSONObject11);
            }
            if (jSONArray5.length() > 0) {
                jSONObject2.put("generalVendorsStatus", jSONArray5);
            }
            jSONObject.put(OTVendorUtils.CONSENT_TYPE, jSONObject2);
        } else {
            str2 = "OTCMP";
        }
        if (Intrinsics.areEqual(str4, "AGEGATE_RANGE")) {
            context2 = context;
            ProfileAgeRange profileAgeRangeA = new com.onetrust.otpublishers.headless.cmp.a(context2).a();
            JSONObject jSONObject12 = new JSONObject();
            if (profileAgeRangeA != null) {
                Integer num = profileAgeRangeA.upperBound;
                if (num != null) {
                    jSONObject12.put("upperBound", num.intValue());
                }
                Integer num2 = profileAgeRangeA.lowerBound;
                if (num2 != null) {
                    Integer num3 = num2.intValue() > 0 ? num2 : null;
                    if (num3 != null) {
                        jSONObject12.put("lowerBound", num3.intValue());
                    }
                }
                str3 = str2;
            } else {
                str3 = str2;
                OTLogger.d(str3, "AgeGate: AGEGATE_RANGE interaction requested but no stored range found");
            }
            jSONObject.put("ageGate", jSONObject12);
        } else {
            context2 = context;
            str3 = str2;
        }
        JSONObject jSONObjectL = l(context2);
        if (jSONObjectL != null && jSONObjectL.length() > 0) {
            jSONObject.put("customDataElements", jSONObjectL);
        }
        OTLogger.a(str3, "getConsentApiInputData: " + jSONObject);
        String string3 = JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    public static void a(long j, long j2, int i) {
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

    public static String a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "environment");
        Intrinsics.checkNotNullParameter(str2, EventKeys.URL);
        return (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) ? StringsKt.replace(str2, ".io", ".dev", true) : str2;
    }

    public static String a(long j, k kVar) {
        String str;
        Intrinsics.checkNotNullParameter(kVar, "vendorDetailData");
        if (j <= 0) {
            return "0 " + kVar.n();
        }
        long j2 = 2629746;
        int i = (int) (j / j2);
        int i2 = ((int) (j % j2)) / 86400;
        String str2 = "";
        if (i == 0) {
            str = "";
        } else if (i != 1) {
            str = i + " " + kVar.p();
        } else {
            str = i + " " + kVar.o();
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 < 30) {
                    str2 = i2 + " " + kVar.n();
                }
                if (30 == i2) {
                    int i3 = i + 1;
                    if (i3 == 1) {
                        str = i3 + " " + kVar.o();
                    } else {
                        str = i3 + " " + kVar.p();
                    }
                }
            } else {
                str2 = i2 + " " + kVar.m();
            }
        } else if (str == null || str.length() == 0) {
            str2 = "0 " + kVar.n();
        }
        return str + " " + str2;
    }

    public static void a(Context context, final ViewOnClickListenerC0104l viewOnClickListenerC0104l) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof Activity)) {
            OTLogger.c("OTCMP", "showDialog: Context is not an Activity");
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isDestroyed() || activity.isFinishing()) {
            OTLogger.c("OTCMP", "showDialog: Activity is destroyed or finishing");
            return;
        }
        try {
            new AlertDialog.Builder(context).setTitle("No Data Found").setMessage("Unable to render UI as data was not fetched successfully. Please try after some time.").setCancelable(true).setPositiveButton("Dismiss", new DialogInterface.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.h$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    h.a(viewOnClickListenerC0104l, dialogInterface, i);
                }
            }).show();
        } catch (Exception e) {
            OTLogger.c("OTCMP", "showDialog: Failed to show dialog - " + e.getMessage());
        }
    }

    public static final void a(BottomSheetDialogFragment bottomSheetDialogFragment, DialogInterface dialogInterface, int i) {
        if (bottomSheetDialogFragment != null) {
            bottomSheetDialogFragment.dismiss();
        }
    }

    public static void a(String str, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "cmpSharedPref");
        if (str != null && !Intrinsics.areEqual(str, SafeJsonPrimitive.NULL_STRING) && str.length() == 0) {
            sharedPreferences.edit().putBoolean("OT_CMP_UC_PURPOSE_FLOW_ENABLED", false).apply();
        } else if (str != null) {
            sharedPreferences.edit().putBoolean("OT_CMP_UC_PURPOSE_FLOW_ENABLED", StringsKt.equals(str, "true", true)).apply();
        }
    }

    public static JSONObject a(String str) {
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

    public static JSONArray a(Context context, JSONArray jSONArray) {
        if (context != null && jSONArray != null && !com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObjectA = new com.onetrust.otpublishers.headless.cmp.preference.a(context).a();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    String strOptString = jSONArray.optString(i);
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0 && jSONObjectA.has(strOptString)) {
                        jSONArray2.put(jSONObjectA.optString(strOptString));
                    }
                } catch (Exception e) {
                    OTLogger.c("OTCMP", "Error creating SDK object: " + e.getMessage());
                }
            }
            return jSONArray2;
        }
        return new JSONArray();
    }

    public static ArrayList a(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        JSONArray jSONArrayB = com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.b(new b(fragmentActivity).g());
        Intrinsics.checkNotNullExpressionValue(jSONArrayB, "getCategories(...)");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayB.length();
        for (int i = 0; i < length; i++) {
            try {
                String strOptString = jSONArrayB.getJSONObject(i).optString("groupId", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                arrayList.add(strOptString);
            } catch (JSONException e) {
                OTLogger.c("OTCMP", "addCategoriesToMapForClearFilter: " + e);
            }
        }
        return arrayList;
    }

    public static String a(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "object");
        if (!jSONObject.has("identifier") && !jSONObject.has("name")) {
            return "";
        }
        String strOptString = jSONObject.optString("identifier");
        if (strOptString.length() == 0) {
            strOptString = jSONObject.optString("name");
        }
        Intrinsics.checkNotNull(strOptString);
        return strOptString;
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONArray2, "translatedArray");
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            jSONArray2.put(jSONObject != null ? jSONObject.getJSONObject(jSONArray.get(i).toString()) : null);
        }
    }
}
