package com.onetrust.otpublishers.headless.Internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.preference.PreferenceManager;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.C0094b;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0103k;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0104l;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.u;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.B;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.ViewOnFocusChangeListenerC0134l;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class d {
    public static final List<Class<?>> a = Arrays.asList(C0094b.class, ViewOnClickListenerC0104l.class, B.class, v.class, ViewOnClickListenerC0103k.class, A.class, n.class, m.class, u.class, ViewOnFocusChangeListenerC0134l.class);

    /* JADX WARN: Code duplicated, block: B:20:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4 A[RETURN] */
    public static boolean d(String str) {
        if (a(str)) {
            return false;
        }
        HashSet hashSet = new HashSet(Arrays.asList(Locale.getISOLanguages()));
        HashSet hashSet2 = new HashSet(Arrays.asList(Locale.getISOCountries()));
        Locale[] availableLocales = Locale.getAvailableLocales();
        String[] strArr = new String[availableLocales.length + 1];
        for (int i = 0; i < availableLocales.length; i++) {
            strArr[i] = availableLocales[i].toString().replace("_", "-").trim();
        }
        HashSet hashSet3 = new HashSet(Arrays.asList(strArr));
        if (!str.contains("-")) {
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            if (hashSet3.contains(lowerCase) || hashSet.contains(lowerCase)) {
                return true;
            }
            return false;
        }
        try {
            String str2 = str.split("-")[1];
            Locale locale = Locale.ENGLISH;
            String upperCase = str2.toUpperCase(locale);
            if (hashSet.contains(str.split("-")[0].toLowerCase(locale)) && hashSet2.contains(upperCase)) {
                return true;
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException e) {
            OTLogger.a("OTUtils", 3, "Exception while validating language code, err: " + e.getMessage());
        }
    }

    public static void e(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        if (uiModeManager.getCurrentModeType() == 4) {
            OTLogger.a("OneTrust", 4, "SDK rendering on TV device");
            f.a(101, context);
        } else {
            OTLogger.a("OneTrust", 4, "SDK rendering on mobile device");
            f.a(102, context);
        }
    }

    public static void a(Context context, boolean z) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putBoolean("ALWAYS_OPEN_URLS_IN_BROWSERS", z);
        editorEdit.apply();
    }

    public static void b(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OT_UX_SDK_THEME", str);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00aa  */
    public static boolean c(Context context) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
        if (a(string)) {
            string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
        }
        boolean zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string);
        if (!zEqualsIgnoreCase) {
            String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (a(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN.equalsIgnoreCase(string2);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String string4 = sharedPreferences.getString("OT_MOBILE_DATA_OVERRIDE_THEME", null);
        if (!a(string4)) {
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("Mobile data, overrideTheme = ", 3, string4, "OTUtils");
            if (OTThemeConstants.NO_SDK_THEME_OVERRIDE.equalsIgnoreCase(string4)) {
                return false;
            }
            if (OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string4)) {
                return true;
            }
        }
        return zEqualsIgnoreCase;
    }

    public static boolean b(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo != null) {
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr == null) {
                    OTLogger.a("OTUtils", 3, "App requestedPermissionsList is empty.");
                } else {
                    for (String str : strArr) {
                        if ("com.google.android.gms.permission.AD_ID".equalsIgnoreCase(str)) {
                            z = true;
                            OTLogger.a("GoogleAdInfo", 3, "Is appRequestedGoogleAdPermission = " + z);
                            return z;
                        }
                    }
                }
                z = false;
                OTLogger.a("GoogleAdInfo", 3, "Is appRequestedGoogleAdPermission = " + z);
                return z;
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Issue on reading PackageInfo for google ad permission. Error = "), 6, "GoogleAdInfo");
        }
        return false;
    }

    public static void a(Context context, JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OTT_UX_PARAMS_JSON", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0051  */
    /* JADX WARN: Code duplicated, block: B:13:0x0055  */
    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    /* JADX WARN: Code duplicated, block: B:17:0x006c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
    public static int a(Context context) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        e eVar2;
        g gVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        e eVar3;
        e eVar4;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = h.a;
        if (z3) {
            if (z3) {
                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        if (sharedPreferences.contains("OneTrustBannerShownToUser")) {
            return sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z4 = h.a;
        if (z4) {
            if (z4) {
                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                z2 = true;
                gVar2 = null;
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                } else {
                    gVar2 = null;
                }
                aVar2 = null;
            }
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                gVar2 = null;
            }
            aVar2 = null;
        }
        if (h.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = gVar2;
        }
        if (!sharedPreferences2.contains("OneTrustBannerShownToUser")) {
            return -1;
        }
        int i = sharedPreferences2.getInt("OneTrustBannerShownToUser", -1);
        sharedPreferences.edit().putInt("OneTrustBannerShownToUser", i).apply();
        sharedPreferences2.edit().remove("OneTrustBannerShownToUser").apply();
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:22:0x00db  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00fd  */
    public static void d(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        e eVar2;
        try {
            com.onetrust.otpublishers.headless.Internal.profile.c cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
            String string = cVar.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (!a(string)) {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    cVar.a(jSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error on clearing multi-profile files. Error = "), 6, "OneTrust");
        }
        new e(context, ".OT_CMP_DEFAULT_USER", 0).a();
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(context).a(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING);
        new com.onetrust.otpublishers.headless.gpp.a(context).a();
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(context).a(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(context).a("IABGPP_TCFEU2_AddtlConsent");
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = h.a;
        boolean z2 = true;
        if (z) {
            if (z) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                    z2 = false;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
                z2 = false;
            }
        }
        if (h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        String strA = c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string3 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string3 != null && string3.length() != 0) {
            new JSONObject(string3);
        }
        boolean z3 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        com.onetrust.otpublishers.headless.Internal.Helper.m.a(z3).getClass();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = com.onetrust.otpublishers.headless.Internal.Helper.m.a(context, defaultSharedPreferences);
            if (a.a(jSONObject)) {
                for (String str : com.onetrust.otpublishers.headless.Internal.Helper.m.b) {
                    if (str.endsWith(".int")) {
                        String strReplace = str.replace(".int", "");
                        jSONObject.put(strReplace, defaultSharedPreferences.getInt(strReplace, -1));
                    } else if (str.endsWith(".string")) {
                        String strReplace2 = str.replace(".string", "");
                        jSONObject.put(strReplace2, defaultSharedPreferences.getString(strReplace2, ""));
                    }
                }
            }
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e2, new StringBuilder("error while getting all string : "), 6, "TCF2Encoder");
        }
        if (!a(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject))) {
            com.onetrust.otpublishers.headless.Internal.Helper.m.a(z3).getClass();
            com.onetrust.otpublishers.headless.Internal.Helper.m.a(context);
        }
        a(-1, context);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static void a(int i, Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        g gVar = null;
        if (z2) {
            if (z2) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        sharedPreferences.edit().putInt("OneTrustBannerShownToUser", i).apply();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0255  */
    /* JADX WARN: Code duplicated, block: B:106:0x026b  */
    /* JADX WARN: Code duplicated, block: B:109:0x028c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x0291 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0293  */
    /* JADX WARN: Code duplicated, block: B:113:0x0295  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0052  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x02c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:14:0x005c  */
    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    /* JADX WARN: Code duplicated, block: B:74:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0204  */
    /* JADX WARN: Code duplicated, block: B:92:0x0215  */
    /* JADX WARN: Code duplicated, block: B:95:0x022c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0242  */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x01b9, please report this as an issue */
    public static void a(Context context, OTSdkParams oTSdkParams, boolean z) {
        e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editor;
        e eVar2;
        SharedPreferences.Editor editor2;
        int i;
        e eVar3;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        g gVar2;
        SharedPreferences sharedPreferences2;
        boolean z3;
        e eVar4;
        int i3;
        com.onetrust.otpublishers.headless.Internal.profile.c cVar;
        String strD;
        SharedPreferences sharedPreferences3;
        String string;
        e eVar5;
        SharedPreferences sharedPreferences4;
        e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.c cVar2;
        String strD2;
        e eVar7;
        SharedPreferences sharedPreferences5;
        e eVar8;
        e eVar9;
        SharedPreferences sharedPreferences6 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = h.a;
        if (z4) {
            if (z4) {
                eVar9 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar9 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences6, string2);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    gVar = null;
                }
            }
            z2 = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z2 = true;
            } else {
                z2 = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences = aVar;
        } else {
            sharedPreferences = z2 ? gVar : sharedPreferences6;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (oTSdkParams != null) {
            if (oTSdkParams.getCreateProfile() != null) {
                editorEdit.putString("OTT_CREATE_CONSENT_PROFILE_STRING", oTSdkParams.getCreateProfile());
            }
            if (oTSdkParams.getOTCountryCode() != null) {
                editorEdit.putString("OTT_COUNTRY_CODE", oTSdkParams.getOTCountryCode());
            }
            if (oTSdkParams.getOTRegionCode() != null) {
                editorEdit.putString("OTT_REGION_CODE", oTSdkParams.getOTRegionCode());
            }
            if (oTSdkParams.getOTSdkAPIVersion() != null) {
                editorEdit.putString("OTT_SDK_API_VERSION", oTSdkParams.getOTSdkAPIVersion());
            }
            if (oTSdkParams.getOtBannerHeight() != null) {
                editorEdit.putString("OTT_BANNER_POSITION", oTSdkParams.getOtBannerHeight());
            } else {
                editorEdit.putString("OTT_BANNER_POSITION", "");
            }
            OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
            if (otProfileSyncParams != null) {
                if (otProfileSyncParams.getSyncProfile() != null) {
                    editorEdit.putString("OTT_PROFILE_SYNC_PROFILE_STRING", otProfileSyncParams.getSyncProfile());
                }
                String identifier = otProfileSyncParams.getIdentifier();
                if (identifier == null) {
                    OTLogger.a("OTUtils", 4, "setDataSubjectIdentifier: Pass a valid identifier.");
                    otProfileSyncParams = otProfileSyncParams;
                    editor2 = editorEdit;
                } else {
                    SharedPreferences sharedPreferences7 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z5 = h.a;
                    if (z5) {
                        if (z5) {
                            eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string3 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                            editor2 = editorEdit;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences7, string3);
                            gVar2 = null;
                            i = 0;
                        }
                        i2 = 1;
                        sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
                        z3 = h.a;
                        if (z3) {
                            if (z3) {
                                eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                            } else {
                                eVar6 = new e(context, "OTT_DEFAULT_USER", i);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                cVar2 = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                                strD2 = cVar2.d(string4);
                                if (strD2 == null) {
                                    strD2 = cVar2.d();
                                }
                                sb.append(strD2);
                                i3 = 0;
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb.toString(), 0));
                            } else {
                                i = 0;
                            }
                            if (identifier.isEmpty()) {
                                if (h.a) {
                                    eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i3);
                                } else {
                                    eVar5 = new e(context, "OTT_DEFAULT_USER", i3);
                                }
                                string = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                                if (a(string)) {
                                    string = UUID.randomUUID().toString();
                                    eVar5.b().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                                }
                                com.onetrust.otpublishers.headless.Internal.Helper.b.a("Generated identifier = ", 4, string, "OTUtils");
                                if (!h.a && i2 != 0) {
                                    sharedPreferences4 = aVar2;
                                } else if (i2 != 0) {
                                    sharedPreferences4 = gVar2;
                                } else {
                                    sharedPreferences4 = sharedPreferences7;
                                }
                                sharedPreferences4.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                            } else {
                                if (!h.a && i2 != 0) {
                                    sharedPreferences3 = aVar2;
                                } else if (i2 != 0) {
                                    sharedPreferences3 = gVar2;
                                } else {
                                    sharedPreferences3 = sharedPreferences7;
                                }
                                sharedPreferences3.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                                string = identifier;
                            }
                            if (!h.a && i2 != 0) {
                                sharedPreferences7 = aVar2;
                            } else if (i2 != 0) {
                                sharedPreferences7 = gVar2;
                            }
                            sharedPreferences7.edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", string).apply();
                        } else {
                            aVar2 = aVar2;
                        }
                        if (h.a) {
                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar4 = new e(context, "OTT_DEFAULT_USER", i);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                            strD = cVar.d(string5);
                            if (strD == null) {
                                strD = cVar.d();
                            }
                            sb2.append(strD);
                            i3 = 0;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb2.toString(), 0));
                        } else {
                            i3 = 0;
                        }
                        if (identifier.isEmpty()) {
                            if (h.a) {
                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i3);
                            } else {
                                eVar5 = new e(context, "OTT_DEFAULT_USER", i3);
                            }
                            string = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (a(string)) {
                                string = UUID.randomUUID().toString();
                                eVar5.b().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.b.a("Generated identifier = ", 4, string, "OTUtils");
                            if (!h.a) {
                                if (i2 != 0) {
                                    sharedPreferences4 = gVar2;
                                } else {
                                    sharedPreferences4 = sharedPreferences7;
                                }
                            } else if (i2 != 0) {
                                sharedPreferences4 = gVar2;
                            } else {
                                sharedPreferences4 = sharedPreferences7;
                            }
                            sharedPreferences4.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                        } else {
                            if (!h.a) {
                                if (i2 != 0) {
                                    sharedPreferences3 = gVar2;
                                } else {
                                    sharedPreferences3 = sharedPreferences7;
                                }
                            } else if (i2 != 0) {
                                sharedPreferences3 = gVar2;
                            } else {
                                sharedPreferences3 = sharedPreferences7;
                            }
                            sharedPreferences3.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                            string = identifier;
                        }
                        if (!h.a) {
                            if (i2 != 0) {
                                sharedPreferences7 = gVar2;
                            }
                        } else if (i2 != 0) {
                            sharedPreferences7 = gVar2;
                        }
                        sharedPreferences7.edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", string).apply();
                    } else {
                        otProfileSyncParams = otProfileSyncParams;
                    }
                    editor2 = editorEdit;
                    if (h.a) {
                        i = 0;
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i = 0;
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar2 = new g(context, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        i2 = 1;
                    } else {
                        i2 = i;
                        aVar2 = null;
                        gVar2 = null;
                    }
                    sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
                    z3 = h.a;
                    if (z3) {
                        if (z3) {
                            eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar6 = new e(context, "OTT_DEFAULT_USER", i);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            cVar2 = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                            strD2 = cVar2.d(string6);
                            if (strD2 == null) {
                                strD2 = cVar2.d();
                            }
                            sb3.append(strD2);
                            i3 = 0;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb3.toString(), 0));
                        } else {
                            i = 0;
                        }
                        if (identifier.isEmpty()) {
                            if (h.a) {
                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i3);
                            } else {
                                eVar5 = new e(context, "OTT_DEFAULT_USER", i3);
                            }
                            string = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (a(string)) {
                                string = UUID.randomUUID().toString();
                                eVar5.b().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                            }
                            com.onetrust.otpublishers.headless.Internal.Helper.b.a("Generated identifier = ", 4, string, "OTUtils");
                            if (!h.a) {
                                if (i2 != 0) {
                                    sharedPreferences4 = gVar2;
                                } else {
                                    sharedPreferences4 = sharedPreferences7;
                                }
                            } else if (i2 != 0) {
                                sharedPreferences4 = gVar2;
                            } else {
                                sharedPreferences4 = sharedPreferences7;
                            }
                            sharedPreferences4.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                        } else {
                            if (!h.a) {
                                if (i2 != 0) {
                                    sharedPreferences3 = gVar2;
                                } else {
                                    sharedPreferences3 = sharedPreferences7;
                                }
                            } else if (i2 != 0) {
                                sharedPreferences3 = gVar2;
                            } else {
                                sharedPreferences3 = sharedPreferences7;
                            }
                            sharedPreferences3.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                            string = identifier;
                        }
                        if (!h.a) {
                            if (i2 != 0) {
                                sharedPreferences7 = gVar2;
                            }
                        } else if (i2 != 0) {
                            sharedPreferences7 = gVar2;
                        }
                        sharedPreferences7.edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", string).apply();
                    } else {
                        aVar2 = aVar2;
                    }
                    if (h.a) {
                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar4 = new e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                        strD = cVar.d(string7);
                        if (strD == null) {
                            strD = cVar.d();
                        }
                        sb4.append(strD);
                        i3 = 0;
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb4.toString(), 0));
                    } else {
                        i3 = 0;
                    }
                    if (identifier.isEmpty()) {
                        if (h.a) {
                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i3);
                        } else {
                            eVar5 = new e(context, "OTT_DEFAULT_USER", i3);
                        }
                        string = eVar5.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (a(string)) {
                            string = UUID.randomUUID().toString();
                            eVar5.b().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                        }
                        com.onetrust.otpublishers.headless.Internal.Helper.b.a("Generated identifier = ", 4, string, "OTUtils");
                        if (!h.a) {
                            if (i2 != 0) {
                                sharedPreferences4 = gVar2;
                            } else {
                                sharedPreferences4 = sharedPreferences7;
                            }
                        } else if (i2 != 0) {
                            sharedPreferences4 = gVar2;
                        } else {
                            sharedPreferences4 = sharedPreferences7;
                        }
                        sharedPreferences4.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                    } else {
                        if (!h.a) {
                            if (i2 != 0) {
                                sharedPreferences3 = gVar2;
                            } else {
                                sharedPreferences3 = sharedPreferences7;
                            }
                        } else if (i2 != 0) {
                            sharedPreferences3 = gVar2;
                        } else {
                            sharedPreferences3 = sharedPreferences7;
                        }
                        sharedPreferences3.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                        string = identifier;
                    }
                    if (!h.a) {
                        if (i2 != 0) {
                            sharedPreferences7 = gVar2;
                        }
                    } else if (i2 != 0) {
                        sharedPreferences7 = gVar2;
                    }
                    sharedPreferences7.edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", string).apply();
                }
                if (a(identifier)) {
                    if (h.a && z2) {
                        sharedPreferences5 = aVar;
                    } else {
                        sharedPreferences5 = z2 ? gVar : sharedPreferences6;
                    }
                    SharedPreferences.Editor editorEdit2 = sharedPreferences5.edit();
                    if (h.a) {
                        eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    editorEdit2.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar8.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                } else {
                    if (h.a && z2) {
                        sharedPreferences6 = aVar;
                    } else if (z2) {
                        sharedPreferences6 = gVar;
                    }
                    sharedPreferences6.edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", identifier).apply();
                }
                String identifierType = otProfileSyncParams.getIdentifierType();
                if (identifierType != null) {
                    editor = editor2;
                    editor.putString("OTT_IDENTIFIER_TYPE", identifierType);
                } else {
                    editor = editor2;
                }
                if (otProfileSyncParams.getSyncProfileAuth() != null) {
                    editor.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", otProfileSyncParams.getSyncProfileAuth());
                }
                if (otProfileSyncParams.getTenantId() != null) {
                    editor.putString("OTT_PROFILE_TENANT_ID", otProfileSyncParams.getTenantId());
                }
                if (otProfileSyncParams.getSyncGroupId() != null) {
                    editor.putString("OTT_PROFILE_SYNC_GROUP_ID", otProfileSyncParams.getSyncGroupId());
                }
                OTLogger.a("OTUtils", 3, "OTSync Profile params : " + otProfileSyncParams);
            } else {
                SharedPreferences sharedPreferences8 = sharedPreferences6;
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = aVar;
                editor = editorEdit;
                g gVar3 = gVar;
                if (h.a && z2) {
                    sharedPreferences8 = aVar3;
                } else if (z2) {
                    sharedPreferences8 = gVar3;
                }
                SharedPreferences.Editor editorEdit3 = sharedPreferences8.edit();
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                editorEdit3.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar2.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
            }
            OTUXParams oTUXParams = oTSdkParams.getOTUXParams();
            if (oTUXParams != null) {
                if (oTUXParams.getUxParam() != null) {
                    a(context, oTUXParams.getUxParam());
                }
                if (oTUXParams.getOTSDKTheme() != null) {
                    b(context, oTUXParams.getOTSDKTheme());
                }
                a(context, oTUXParams.getAlwaysOpenUrlsInBrowser());
            }
        } else {
            editor = editorEdit;
        }
        editor.putBoolean("OTT_LOAD_OFFLINE_DATA", z);
        editor.apply();
        OTLogger.a("OTUtils", 4, "saving OTSDK parameters to preferences");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c A[Catch: Exception -> 0x004a, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0015, B:8:0x0035, B:10:0x0039, B:15:0x004c, B:16:0x0054, B:18:0x005a, B:21:0x0074, B:25:0x007e), top: B:37:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a A[Catch: Exception -> 0x004a, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0015, B:8:0x0035, B:10:0x0039, B:15:0x004c, B:16:0x0054, B:18:0x005a, B:21:0x0074, B:25:0x007e), top: B:37:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e A[Catch: Exception -> 0x004a, TRY_LEAVE, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0015, B:8:0x0035, B:10:0x0039, B:15:0x004c, B:16:0x0054, B:18:0x005a, B:21:0x0074, B:25:0x007e), top: B:37:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:16:0x0054->B:41:?, LOOP_END, SYNTHETIC] */
    public static void a(Context context, CustomTabsIntent customTabsIntent, Uri uri, String str) {
        String str2;
        List<ResolveInfo> listQueryIntentActivities;
        Iterator<ResolveInfo> it;
        String str3;
        String str4;
        Intent intent;
        ActivityInfo activityInfo;
        if (context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getBoolean("ALWAYS_OPEN_URLS_IN_BROWSERS", false)) {
            Intent intent2 = customTabsIntent.intent;
            try {
                PackageManager packageManager = context.getPackageManager();
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                intent3.addCategory("android.intent.category.BROWSABLE");
                ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent3, 65536);
                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                    str2 = activityInfo.packageName;
                    Intent intent4 = new Intent("android.support.customtabs.action.CustomTabsService");
                    intent4.setPackage(str2);
                    if (packageManager.resolveService(intent4, 0) == null) {
                        listQueryIntentActivities = packageManager.queryIntentActivities(intent3, 0);
                        it = listQueryIntentActivities.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                str4 = it.next().activityInfo.packageName;
                                intent = new Intent("android.support.customtabs.action.CustomTabsService");
                                intent.setPackage(str4);
                                if (packageManager.resolveService(intent, 0) != null) {
                                    str2 = str4;
                                    break;
                                }
                            } else {
                                if (listQueryIntentActivities.isEmpty()) {
                                    str3 = "com.android.chrome";
                                } else {
                                    str3 = listQueryIntentActivities.get(0).activityInfo.packageName;
                                }
                                str2 = str3;
                                break;
                            }
                        }
                    }
                } else {
                    listQueryIntentActivities = packageManager.queryIntentActivities(intent3, 0);
                    it = listQueryIntentActivities.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            str4 = it.next().activityInfo.packageName;
                            intent = new Intent("android.support.customtabs.action.CustomTabsService");
                            intent.setPackage(str4);
                            if (packageManager.resolveService(intent, 0) != null) {
                                str2 = str4;
                                break;
                            }
                        } else {
                            if (listQueryIntentActivities.isEmpty()) {
                                str3 = "com.android.chrome";
                            } else {
                                str3 = listQueryIntentActivities.get(0).activityInfo.packageName;
                            }
                            str2 = str3;
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Error getting custom tabs package: "), 6, "OneTrust");
                str2 = null;
            }
            intent2.setPackage(str2);
            try {
                customTabsIntent.launchUrl(context, uri);
                return;
            } catch (Exception unused) {
                com.onetrust.otpublishers.headless.Internal.Helper.b.a("Could not find the custom tabs package ", 6, str, "OneTrust");
                customTabsIntent.intent.setPackage(null);
                customTabsIntent.launchUrl(context, uri);
                return;
            }
        }
        customTabsIntent.launchUrl(context, uri);
    }

    public static boolean a(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:14:0x0066  */
    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    public static void a(Context context, String str, String str2, String str3, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        SharedPreferences sharedPreferences4;
        SharedPreferences sharedPreferences5;
        SharedPreferences sharedPreferences6;
        e eVar2;
        boolean z = false;
        SharedPreferences sharedPreferences7 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z2 = h.a;
        g gVar = null;
        if (z2) {
            if (z2) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences7, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    gVar = new g(context, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                gVar = new g(context, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else {
            sharedPreferences = z ? gVar : sharedPreferences7;
        }
        String string2 = sharedPreferences.getString("OTT_BLOBLOCATION", "");
        if (h.a && z) {
            sharedPreferences2 = aVar;
        } else {
            sharedPreferences2 = z ? gVar : sharedPreferences7;
        }
        String string3 = sharedPreferences2.getString("OTT_DOMAIN", "");
        if (h.a && z) {
            sharedPreferences3 = aVar;
        } else {
            sharedPreferences3 = z ? gVar : sharedPreferences7;
        }
        String string4 = sharedPreferences3.getString("OTT_LANG_CODE", "");
        String str4 = string2.trim() + string3.trim();
        String str5 = str.trim() + str2.trim();
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = aVar;
        OTLogger.a("OTUtils", 4, "OTT data parameters" + str4 + "," + str5);
        boolean zEquals = str4.equals(str5);
        if (a(string2) && a(string3) && a(string4)) {
            if (h.a && z) {
                sharedPreferences6 = aVar2;
            } else {
                sharedPreferences6 = z ? gVar : sharedPreferences7;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences6.edit();
            editorEdit.putString("OTT_BLOBLOCATION", str);
            editorEdit.putString("OTT_DOMAIN", str2);
            editorEdit.putString("OTT_LANG_CODE", str3);
            editorEdit.apply();
            OTLogger.a("OTUtils", 4, "saving init parameters to preferences");
            return;
        }
        if (!zEquals) {
            d(context);
            oTPublishersHeadlessSDK.reInitiateLocalVariable();
            if (h.a && z) {
                sharedPreferences5 = aVar2;
            } else {
                sharedPreferences5 = z ? gVar : sharedPreferences7;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences5.edit();
            editorEdit2.putString("OTT_BLOBLOCATION", str);
            editorEdit2.putString("OTT_DOMAIN", str2);
            editorEdit2.putString("OTT_LANG_CODE", str3);
            editorEdit2.apply();
            OTLogger.a("OTUtils", 4, "saving init parameters to preferences");
            OTLogger.a("OTUtils", 4, "OTT data parameters changed");
            return;
        }
        if (!string4.equals(str3)) {
            if (h.a && z) {
                sharedPreferences4 = aVar2;
            } else {
                sharedPreferences4 = z ? gVar : sharedPreferences7;
            }
            sharedPreferences4.edit().putString("OTT_LANG_CODE", str3).apply();
        }
        OTLogger.a("OTUtils", 4, "OTT data parameters not changed");
    }

    public static OTSdkParams a(SharedPreferences sharedPreferences, SharedPreferences.Editor editor, String str, String str2, String str3) {
        String string = sharedPreferences.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
        String string2 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
        String string3 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
        String string4 = sharedPreferences.getString("OTT_IDENTIFIER_TYPE", null);
        String string5 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
        String string6 = sharedPreferences.getString("OTT_PROFILE_TENANT_ID", null);
        String string7 = sharedPreferences.getString("OTT_PROFILE_SYNC_GROUP_ID", null);
        OTProfileSyncParams.OTProfileSyncParamsBuilder oTProfileSyncParamsBuilderNewInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        if (string2 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfile(string2);
            editor.putString("OTT_PROFILE_SYNC_PROFILE_STRING", string2);
        }
        if (string3 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifier(string3);
            editor.putString("OTT_DATA_SUBJECT_IDENTIFIER", string3);
        }
        if (string4 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifierType(string4);
            editor.putString("OTT_IDENTIFIER_TYPE", string4);
        }
        if (string5 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfileAuth(string5);
            editor.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", string5);
        }
        if (string6 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setTenantId(string6);
            editor.putString("OTT_PROFILE_TENANT_ID", string6);
        }
        if (string7 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncGroupId(string7);
            editor.putString("OTT_PROFILE_SYNC_GROUP_ID", string7);
        }
        OTSdkParams.SdkParamsBuilder profileSyncParams = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(oTProfileSyncParamsBuilderNewInstance.build());
        if (string != null) {
            profileSyncParams = profileSyncParams.shouldCreateProfile(string);
            editor.putString("OTT_CREATE_CONSENT_PROFILE_STRING", string);
        }
        if (str3 != null) {
            profileSyncParams = profileSyncParams.setAPIVersion(str3);
        }
        if (str != null) {
            profileSyncParams = profileSyncParams.setOTRegionCode(str);
        }
        if (str2 != null) {
            profileSyncParams = profileSyncParams.setOTCountryCode(str2);
        }
        editor.apply();
        return profileSyncParams.build();
    }

    public static void a(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
            if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(context, "OT_BANNERloadExternalURL")) {
                a(context, customTabsIntentBuild, uri, str);
            }
        } catch (Exception unused) {
            OTLogger.a("OneTrust", 6, "Could not find class androidx.browser.customtabs.CustomTabsIntent$Builder, add implementation 'androidx.browser:browser:{version}' to gradle file");
        }
    }

    public static boolean a(FragmentActivity fragmentActivity, String str) {
        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(str);
        if (fragmentFindFragmentByTag == null) {
            return false;
        }
        Iterator<Class<?>> it = a.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(fragmentFindFragmentByTag)) {
                return true;
            }
        }
        return false;
    }

    public static String a(long j, boolean z, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat;
        if (!z) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault(Locale.Category.FORMAT));
        } else {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault(Locale.Category.FORMAT));
        }
        simpleDateFormat.setTimeZone(timeZone);
        Date date = new Date();
        date.setTime(j);
        return simpleDateFormat.format(date);
    }

    public static boolean b(String str) {
        return str.equals("IAB2_FEATURE") || str.equals("IAB2V2_FEATURE");
    }

    public static boolean c(String str) {
        return str.equals("IAB2_SPL_PURPOSE") || str.equals("IAB2V2_SPL_PURPOSE");
    }
}
