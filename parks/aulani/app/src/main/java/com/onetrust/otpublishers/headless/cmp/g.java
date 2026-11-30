package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.preference.PreferenceManager;
import androidx.appcompat.app.AlertDialog;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.id.android.core.deviceregistration.Defaults;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g {
    public static boolean a = true;
    public static String b = "";
    public static String c = "";

    public static final class a {
        public static String a() {
            return g.b;
        }

        public static String b() {
            return g.c;
        }

        public static boolean c() {
            return g.a;
        }

        @JvmStatic
        public static String a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter(str2, "cmpKeyName");
            return g.a ? str2 : str;
        }
    }

    @JvmStatic
    public static final Object a(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "nonCMPKeyName");
        return a ? Integer.valueOf(i) : str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    public static long b(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    public static int c(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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

    public static String d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return j(context) ? "Android TV" : Defaults.PLATFORM;
    }

    public static String e(Context context) {
        return d(context) + "/" + Build.VERSION.SDK_INT;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0064  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    public static String f(Context context) {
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
                if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    public static boolean h(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    /* JADX WARN: Code duplicated, block: B:12:0x005e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:17:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:39:0x010d  */
    public static boolean i(Context context) {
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
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = a;
        if (z4) {
            if (C0158h.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
        boolean zA = com.onetrust.otpublishers.headless.Internal.a.a((string4 == null || string4.length() == 0) ? new JSONObject() : new JSONObject(string4));
        if (!zA) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            boolean z5 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
            C0155e.a("isConnected = ", z5, 4, "NWUtils");
            if (!z5) {
                return false;
            }
        }
        return sharedPreferences.getBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true) || zA;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    public static boolean j(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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

    public static void k(Context context) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        OTLogger.d("OTCMP", "Migrating Non cmp data to CMP data");
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
        if (!dVar.f()) {
            OTLogger.a("multiProfileEnabled", "migrateActiveUserData flow ,calling enableMultiProfile.");
            dVar.b();
        }
        if (c(context) == -1) {
            a(2, context);
        }
        SharedPreferences sharedPreferencesB = new com.onetrust.otpublishers.headless.Internal.Preferences.e("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", context).b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        SharedPreferences sharedPreferencesB2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", context).b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB2, "getSharedPreferences(...)");
        String string = sharedPreferencesB.getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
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
                try {
                    str = string8;
                    try {
                        z = false;
                        try {
                            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context).c(string9), 0);
                            length = length;
                            try {
                                SharedPreferences sharedPreferencesB3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, string9, (Object) null).b();
                                Intrinsics.checkNotNullExpressionValue(sharedPreferencesB3, "getSharedPreferences(...)");
                                try {
                                    String string10 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string10) || string10 == null || Long.parseLong(string10) <= 0) {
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
                                                editorEdit2.putString("OT_CMP_OT_CONSENT_STR", d.a(context, sharedPreferences, string9, string7, string2, str, oTSdkParamsA, Long.parseLong(string10)));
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

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    public static void a(int i, Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (z2) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    public static void a(Context context, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z3) {
            if (z3) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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

    /* JADX WARN: Code duplicated, block: B:87:0x0190  */
    /* JADX WARN: Code duplicated, block: B:89:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x019a  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String a(String str, boolean z, Context context) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Object obj;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "interactionType");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (str2.hashCode()) {
            case -1779112261:
                if (str2.equals(OTConsentInteractionType.SDK_LIST_REJECT_ALL)) {
                    str2 = "SDK_LIST_REJECT_ALL";
                }
                break;
            case -1747305322:
                if (str2.equals(OTConsentInteractionType.GOOGLE_ADS_CONFIRM)) {
                    str2 = "GOOGLE_ADS_CONFIRM";
                }
                break;
            case -1512849659:
                if (str2.equals(OTConsentInteractionType.GOOGLE_ADS_OPT_OUT)) {
                    str2 = "GOOGLE_ADS_OPTOUT";
                }
                break;
            case -1459438256:
                if (str2.equals(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING)) {
                    str2 = "BANNER_CONTINUE_WITHOUT_ACCEPTING";
                }
                break;
            case -1400785255:
                if (str2.equals(OTConsentInteractionType.PC_REJECT_ALL)) {
                    str2 = "PREFERENCE_CENTER_REJECT_ALL";
                }
                break;
            case -1092776909:
                if (str2.equals(OTConsentInteractionType.VENDOR_LIST_CONFIRM)) {
                    str2 = "VENDOR_LIST_CONFIRM";
                }
                break;
            case -1012041507:
                if (str2.equals(OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL)) {
                    str2 = "VENDOR_LIST_ALLOW_ALL";
                }
                break;
            case -839096495:
                if (str2.equals(OTConsentInteractionType.BANNER_CLOSE)) {
                    str2 = "BANNER_CLOSE";
                }
                break;
            case -558785747:
                if (str2.equals(OTConsentInteractionType.VENDOR_LIST_REJECT_ALL)) {
                    str2 = "VENDOR_LIST_REJECT_ALL";
                }
                break;
            case 472613775:
                if (str2.equals(OTConsentInteractionType.SDK_LIST_ALLOW_ALL)) {
                    str2 = "SDK_LIST_ALLOW_ALL";
                }
                break;
            case 592315365:
                if (str2.equals(OTConsentInteractionType.SYNC_PROFILE)) {
                    str2 = OTConsentInteractionType.SYNC_PROFILE;
                }
                break;
            case 912162759:
                if (str2.equals(OTConsentInteractionType.BANNER_REJECT_ALL)) {
                    str2 = "BANNER_REJECT_ALL";
                }
                break;
            case 1242892359:
                if (str2.equals(OTConsentInteractionType.PC_CONFIRM)) {
                    str2 = "PREFERENCE_CENTER_CONFIRM";
                }
                break;
            case 1390713091:
                if (str2.equals(OTConsentInteractionType.BANNER_ALLOW_ALL)) {
                    str2 = "BANNER_ALLOW_ALL";
                }
                break;
            case 1593196529:
                if (str2.equals(OTConsentInteractionType.PC_ALLOW_ALL)) {
                    str2 = "PREFERENCE_CENTER_ALLOW_ALL";
                }
                break;
            case 1684183909:
                if (str2.equals(OTConsentInteractionType.SDK_LIST_CONFIRM)) {
                    str2 = "SDK_LIST_CONFIRM";
                }
                break;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interactionType", str2);
        String strA = a(context);
        String strE = e(context);
        String property = System.getProperty("http.agent");
        String str3 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(property == null ? "Unknown" : property, new char[]{' '}, false, 0, 6, (Object) null));
        jSONObject.put("UserAgent", strA + " " + strE + " " + (str3 != null ? str3 : "Unknown"));
        if (z) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = a;
            if (z3) {
                if (z3) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            JSONObject jSONObjectA = a(sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", ""));
            JSONObject jSONObjectA2 = a(sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", ""));
            JSONArray jSONArray = new JSONArray();
            int length = jSONObjectA.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArrayNames = jSONObjectA.names();
                Object obj2 = jSONArrayNames != null ? jSONArrayNames.get(i) : null;
                int i2 = length;
                boolean z4 = jSONObjectA.optInt(String.valueOf(obj2)) == 1;
                int i3 = i;
                new JSONObject().put("groupId", String.valueOf(obj2));
                jSONObject3.put("groupId", obj2);
                jSONObject3.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, z4);
                if (jSONObjectA2.has(String.valueOf(obj2))) {
                    jSONObject3.put("liStatus", jSONObjectA2.optInt(String.valueOf(obj2)) == 1);
                }
                if (jSONObject3.length() > 0) {
                    jSONArray.put(jSONObject3);
                }
                i = i3 + 1;
                length = i2;
            }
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
                jSONObject5.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, z6);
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
                jSONObject7.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, jSONObject6.getInt("consentStatus") == 1);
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
                jSONObject9.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, jSONObject8.getInt("consentStatus") == 1);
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
                jSONObject11.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, jSONObject10.getInt("toggleStatus") >= 1);
                jSONObject11.put("liStatus", false);
                jSONArray5.put(jSONObject11);
            }
            if (jSONArray5.length() > 0) {
                jSONObject2.put("generalVendorsStatus", jSONArray5);
            }
            jSONObject.put(OTVendorUtils.CONSENT_TYPE, jSONObject2);
        }
        JSONObject jSONObjectL = l(context);
        if (jSONObjectL != null && jSONObjectL.length() > 0) {
            jSONObject.put("customDataElements", jSONObjectL);
        }
        OTLogger.a("OTCMP", "getConsentApiInputData: " + jSONObject);
        String string3 = !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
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
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        Intrinsics.checkNotNullParameter(str2, "url");
        return (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) ? StringsKt.replace(str2, ".io", ".dev", true) : str2;
    }

    public static String a(long j, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar) {
        String str;
        Intrinsics.checkNotNullParameter(cVar, "vendorDetailData");
        if (j <= 0) {
            return "0 " + cVar.n();
        }
        long j2 = 2629746;
        int i = (int) (j / j2);
        int i2 = ((int) (j % j2)) / 86400;
        String str2 = "";
        if (i == 0) {
            str = "";
        } else if (i != 1) {
            str = i + " " + cVar.p();
        } else {
            str = i + " " + cVar.o();
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 < 30) {
                    str2 = i2 + " " + cVar.n();
                }
                if (30 == i2) {
                    int i3 = i + 1;
                    if (i3 == 1) {
                        str = i3 + " " + cVar.o();
                    } else {
                        str = i3 + " " + cVar.p();
                    }
                }
            } else {
                str2 = i2 + " " + cVar.m();
            }
        } else if (str == null || str.length() == 0) {
            str2 = "0 " + cVar.n();
        }
        return str + " " + str2;
    }

    public static void a(Context context, final BottomSheetDialogFragment bottomSheetDialogFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        new AlertDialog.Builder(context).setTitle("No Data Found").setMessage("Unable to render UI as data was not fetched successfully. Please try after some time.").setCancelable(true).setPositiveButton(MessagingConstants.Push.TrackingKeys.ACTION_DISMISS, new DialogInterface.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.g$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                g.a(bottomSheetDialogFragment, dialogInterface, i);
            }
        }).show();
    }

    public static final void a(BottomSheetDialogFragment bottomSheetDialogFragment, DialogInterface dialogInterface, int i) {
        if (bottomSheetDialogFragment != null) {
            bottomSheetDialogFragment.dismiss();
        }
    }

    public static void a(String str, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "cmpSharedPref");
        if (str != null && !Intrinsics.areEqual(str, NewRelicUtils.NULL_STRING) && str.length() == 0) {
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
}
