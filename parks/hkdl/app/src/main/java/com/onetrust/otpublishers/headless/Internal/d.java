package com.onetrust.otpublishers.headless.Internal;

import android.app.UiModeManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.preference.PreferenceManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.c0;
import com.onetrust.otpublishers.headless.Internal.Helper.f0;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Helper.m;
import com.onetrust.otpublishers.headless.Internal.Helper.m0;
import com.onetrust.otpublishers.headless.Internal.Helper.q0;
import com.onetrust.otpublishers.headless.Internal.Helper.v;
import com.onetrust.otpublishers.headless.Internal.Helper.w;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.s;
import com.onetrust.otpublishers.headless.UI.fragment.a2;
import com.onetrust.otpublishers.headless.UI.fragment.b1;
import com.onetrust.otpublishers.headless.UI.fragment.e1;
import com.onetrust.otpublishers.headless.UI.fragment.h1;
import com.onetrust.otpublishers.headless.UI.fragment.i0;
import com.onetrust.otpublishers.headless.UI.fragment.r1;
import com.onetrust.otpublishers.headless.UI.fragment.v2;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.x;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.t;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.y2;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class d {
    public static final List<Class<?>> a = Arrays.asList(i0.class, e1.class, a0.class, s.class, t.class, b1.class, v2.class, com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0.class, x.class, p.class, com.onetrust.otpublishers.headless.UI.fragment.s.class, r1.class, h1.class, a2.class, y2.class);

    public static boolean A(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH);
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
        } catch (PackageManager.NameNotFoundException e) {
            OTLogger.a("GoogleAdInfo", 6, "Issue on reading PackageInfo for google ad permission. Error = " + e.getMessage());
        }
        return false;
    }

    public static boolean B(String str) {
        return str.equals("IAB2_SPL_PURPOSE") || str.equals("IAB2V2_SPL_PURPOSE");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    public static boolean C(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = h.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4 A[RETURN] */
    public static boolean D(String str) {
        if (v(str)) {
            return false;
        }
        HashSet hashSet = new HashSet(Arrays.asList(Locale.getISOLanguages()));
        HashSet hashSet2 = new HashSet(Arrays.asList(Locale.getISOCountries()));
        Locale[] availableLocales = Locale.getAvailableLocales();
        String[] strArr = new String[availableLocales.length + 1];
        for (int i = 0; i < availableLocales.length; i++) {
            strArr[i] = availableLocales[i].toString().replace(ComposeSessionReplayConstants.CacheKeys.SEPARATOR, "-").trim();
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

    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00aa  */
    public static boolean E(Context context) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
        if (v(string)) {
            string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
        }
        boolean zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string);
        if (!zEqualsIgnoreCase) {
            String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (v(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN.equalsIgnoreCase(string2);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string4 = sharedPreferences.getString("OT_MOBILE_DATA_OVERRIDE_THEME", null);
        if (!v(string4)) {
            w.a("Mobile data, overrideTheme = ", 3, string4, "OTUtils");
            if (OTThemeConstants.NO_SDK_THEME_OVERRIDE.equalsIgnoreCase(string4)) {
                return false;
            }
            if (OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string4)) {
                return true;
            }
        }
        return zEqualsIgnoreCase;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0133  */
    /* JADX WARN: Code duplicated, block: B:43:0x0139  */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7  */
    public static void F(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        e eVar2;
        e eVar3;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        try {
            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String string = dVar.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (!v(string)) {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    dVar.h(jSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error on clearing multi-profile files. Error = "), 6, "OneTrust");
        }
        new e(context, h.a ? ".OT_CMP_DEFAULT_USER" : "OTT_DEFAULT_USER", 0).a();
        new m0(context).a();
        new com.onetrust.otpublishers.headless.gpp.c(context).a();
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(context).c(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(context).c("IABGPP_TCFEU2_AddtlConsent");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z3 = h.a;
        if (!z3) {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                hVar = null;
                z = false;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
            z = true;
            hVar = null;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                hVar = null;
                z = false;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z4 = h.a;
        if (!z4) {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        } else if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        boolean z5 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        com.onetrust.otpublishers.headless.Internal.Helper.x.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
        if (h.a) {
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z6 = h.a;
            if (z6) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string4);
                    hVar2 = null;
                } else {
                    if (h.a) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        z2 = false;
                        aVar2 = null;
                        hVar2 = null;
                    }
                }
                z2 = true;
            } else {
                if (h.a) {
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    z2 = false;
                    aVar2 = null;
                    hVar2 = null;
                }
            }
            if (h.a && z2) {
                sharedPreferences3 = aVar2;
            } else if (z2) {
                sharedPreferences3 = hVar2;
            }
            String strA = c.a(sharedPreferences3, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences3);
            String string5 = sharedPreferences3.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string5 != null && string5.length() != 0) {
                new JSONObject(string5);
            }
            z5 = sharedPreferences3.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        }
        m.b(z5).getClass();
        JSONObject jSONObjectN = m.n(context);
        if (!v(jSONObjectN == null ? jSONObjectN.toString() : JSONObjectInstrumentation.toString(jSONObjectN))) {
            m.b(z5).getClass();
            m.h(context);
        }
        e(-1, context);
    }

    public static void G(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        g gVar = new g(context);
        if (uiModeManager.getCurrentModeType() == 4) {
            OTLogger.a("OneTrust", 4, "SDK rendering on TV device");
            gVar.e(101, context);
        } else {
            OTLogger.a("OneTrust", 4, "SDK rendering on mobile device");
            gVar.e(102, context);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
    public static int a(Context context) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z3 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2 = null;
        if (z3) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                z = true;
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        boolean z4 = h.a;
        if (z4 && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        if (z4) {
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z5 = h.a;
            if (z5) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z5 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                } else {
                    if (h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        aVar2 = null;
                    }
                }
                z2 = true;
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                }
            }
            if (h.a && z2) {
                sharedPreferences = aVar2;
            } else if (z2) {
                sharedPreferences = hVar2;
            }
        }
        return sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
    }

    public static OTSdkParams b(SharedPreferences sharedPreferences, SharedPreferences.Editor editor, String str, String str2, String str3) {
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

    public static String c(long j, boolean z, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat = !z ? new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault(Locale.Category.FORMAT)) : new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault(Locale.Category.FORMAT));
        simpleDateFormat.setTimeZone(timeZone);
        Date date = new Date();
        date.setTime(j);
        return simpleDateFormat.format(date);
    }

    public static Date d(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").parse(str);
        } catch (ParseException e) {
            OTLogger.a("OTUtils", 6, "Error on converting tc string date, message = " + e.getMessage());
            return null;
        } catch (Exception e2) {
            c0.a(e2, new StringBuilder("Error on converting date. Error msg = "), 6, "OTUtils");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    public static void e(int i, Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (h.a) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z2 = true;
                } else {
                    if (h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar2 = null;
                        z2 = true;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar2 = null;
                        z2 = false;
                    }
                }
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar2 = null;
                    z2 = true;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar2 = null;
                    z2 = false;
                }
            }
            if (h.a && z2) {
                sharedPreferences = aVar2;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            sharedPreferences.edit().putInt("OneTrustBannerShownToUser", i).apply();
            return;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z4 = h.a;
        if (z4) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                z = true;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    z = true;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                    z = false;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                z = true;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                aVar = null;
                z = false;
            }
        }
        if (h.a && z) {
            sharedPreferences2 = aVar;
        } else if (z) {
            sharedPreferences2 = hVar;
        }
        sharedPreferences2.edit().putInt("OneTrustBannerShownToUser", i).apply();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0264  */
    /* JADX WARN: Code duplicated, block: B:105:0x0276  */
    /* JADX WARN: Code duplicated, block: B:108:0x029c  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x02a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:116:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x02c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x02de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:137:0x0303  */
    /* JADX WARN: Code duplicated, block: B:140:0x0317  */
    /* JADX WARN: Code duplicated, block: B:142:0x031d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0329  */
    /* JADX WARN: Code duplicated, block: B:145:0x0330  */
    /* JADX WARN: Code duplicated, block: B:147:0x0347  */
    /* JADX WARN: Code duplicated, block: B:150:0x0350  */
    /* JADX WARN: Code duplicated, block: B:153:0x035b  */
    /* JADX WARN: Code duplicated, block: B:156:0x036a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0379  */
    /* JADX WARN: Code duplicated, block: B:161:0x0397  */
    /* JADX WARN: Code duplicated, block: B:163:0x039d  */
    /* JADX WARN: Code duplicated, block: B:165:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:166:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:170:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:175:0x03df  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:71:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x019c  */
    /* JADX WARN: Code duplicated, block: B:73:0x019f  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0210  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:95:0x022e  */
    /* JADX WARN: Code duplicated, block: B:98:0x023f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0259  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x01d1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x023f, please report this as an issue */
    public static void f(Context context, OTSdkParams oTSdkParams, boolean z) {
        boolean z2;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z3;
        SharedPreferences hVar;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        String string;
        SharedPreferences sharedPreferences3;
        boolean z4;
        String str;
        e eVar2;
        SharedPreferences sharedPreferences4;
        boolean z5;
        e eVar3;
        SharedPreferences sharedPreferences5;
        e eVar4;
        e eVar5;
        OTProfileSyncParams otProfileSyncParams;
        e eVar6;
        OTUXParams oTUXParams;
        String identifier;
        String identifierType;
        e eVar7;
        e eVar8 = new e(context, "OTT_DEFAULT_USER");
        if (h.a) {
            eVar8 = new e(context, ".OT_CMP_DEFAULT_USER");
        }
        SharedPreferences.Editor editorEdit = eVar8.b().edit();
        String str2 = "OTUtils";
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
            boolean syncWebSDKConsent = oTSdkParams.getSyncWebSDKConsent();
            SharedPreferences sharedPreferences6 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z6 = h.a;
            if (z6) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    z2 = syncWebSDKConsent;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences6, string2);
                    z3 = true;
                } else {
                    z2 = syncWebSDKConsent;
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z3 = true;
                    } else {
                        aVar = null;
                        z3 = false;
                    }
                }
                hVar = null;
            } else {
                z2 = syncWebSDKConsent;
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z3 = true;
                } else {
                    aVar = null;
                    z3 = false;
                    hVar = null;
                }
            }
            SharedPreferences sharedPreferences7 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z7 = h.a;
            if (z7) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z7 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    sharedPreferences = sharedPreferences6;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences7, string3);
                }
                if (z2) {
                    if (!h.a && z3) {
                        sharedPreferences2 = aVar;
                    } else if (z3) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences;
                    }
                    string = sharedPreferences2.getString("OTT_DOMAIN", "");
                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z4 = h.a;
                    if (z4) {
                        if (z4) {
                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            str = "OTUtils";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string4);
                        }
                        sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z5 = h.a;
                        if (z5) {
                            if (z5) {
                                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string5);
                            } else {
                                if (h.a) {
                                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        } else {
                            if (h.a) {
                                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                        if (string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                            if (!h.a && z3) {
                                sharedPreferences5 = aVar;
                            } else if (z3) {
                                sharedPreferences5 = hVar;
                            } else {
                                sharedPreferences5 = sharedPreferences;
                            }
                            if (sharedPreferences5.getInt("OT_MIGRATION_STATUS", 5) != 3) {
                                if (!h.a && z3) {
                                    hVar = aVar;
                                } else if (!z3) {
                                    hVar = sharedPreferences;
                                }
                                hVar.edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                                OTLogger.a("OneTrust", 4, "Configured for Syncing data from Web SDK");
                            }
                        } else {
                            if (!h.a && z3) {
                                hVar = aVar;
                            } else if (!z3) {
                                hVar = sharedPreferences;
                            }
                            hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                            OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                        }
                    } else {
                        string = string;
                    }
                    str = "OTUtils";
                    if (h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = h.a;
                    if (z5) {
                        if (h.a) {
                            eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z5) {
                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string6);
                        } else {
                            if (h.a) {
                                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    if (string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                        if (!h.a) {
                            if (!z3) {
                                hVar = sharedPreferences;
                            }
                        } else if (!z3) {
                            hVar = sharedPreferences;
                        }
                        hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if (!h.a) {
                            if (z3) {
                                sharedPreferences5 = hVar;
                            } else {
                                sharedPreferences5 = sharedPreferences;
                            }
                        } else if (z3) {
                            sharedPreferences5 = hVar;
                        } else {
                            sharedPreferences5 = sharedPreferences;
                        }
                        if (sharedPreferences5.getInt("OT_MIGRATION_STATUS", 5) != 3) {
                            if (!h.a) {
                                if (!z3) {
                                    hVar = sharedPreferences;
                                }
                            } else if (!z3) {
                                hVar = sharedPreferences;
                            }
                            hVar.edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                            OTLogger.a("OneTrust", 4, "Configured for Syncing data from Web SDK");
                        }
                    }
                } else {
                    if (!h.a && z3) {
                        hVar = aVar;
                    } else if (!z3) {
                        hVar = sharedPreferences;
                    }
                    hVar.edit().putInt("OT_MIGRATION_STATUS", 5).apply();
                    OTLogger.a("OTUtils", 4, "syncWebSDKConsent Disabled.");
                    str = "OTUtils";
                }
                otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
                if (otProfileSyncParams != null) {
                    if (otProfileSyncParams.getSyncProfile() != null) {
                        editorEdit.putString("OTT_PROFILE_SYNC_PROFILE_STRING", otProfileSyncParams.getSyncProfile());
                    }
                    identifier = otProfileSyncParams.getIdentifier();
                    t(context, identifier);
                    if (h.a) {
                        if (v(identifier)) {
                            SharedPreferences.Editor editorEdit2 = eVar8.b().edit();
                            if (h.a) {
                                eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            editorEdit2.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar7.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                        } else {
                            v.a(eVar8, "OTT_DATA_SUBJECT_IDENTIFIER", identifier);
                        }
                    }
                    identifierType = otProfileSyncParams.getIdentifierType();
                    if (identifierType != null) {
                        editorEdit.putString("OTT_IDENTIFIER_TYPE", identifierType);
                    }
                    if (otProfileSyncParams.getSyncProfileAuth() != null) {
                        editorEdit.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", otProfileSyncParams.getSyncProfileAuth());
                    }
                    if (otProfileSyncParams.getTenantId() != null) {
                        editorEdit.putString("OTT_PROFILE_TENANT_ID", otProfileSyncParams.getTenantId());
                    }
                    if (otProfileSyncParams.getSyncGroupId() != null) {
                        editorEdit.putString("OTT_PROFILE_SYNC_GROUP_ID", otProfileSyncParams.getSyncGroupId());
                    }
                    str2 = str;
                    OTLogger.a(str2, 3, "OTSync Profile params : " + otProfileSyncParams);
                } else {
                    str2 = str;
                    if (h.a) {
                        SharedPreferences.Editor editorEdit3 = eVar8.b().edit();
                        if (h.a) {
                            eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        editorEdit3.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar6.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                    }
                }
                oTUXParams = oTSdkParams.getOTUXParams();
                if (oTUXParams != null) {
                    if (oTUXParams.getUxParam() != null) {
                        i(context, oTUXParams.getUxParam());
                    }
                    if (oTUXParams.getOTSDKTheme() != null) {
                        q(context, oTUXParams.getOTSDKTheme());
                    }
                }
            } else {
                aVar = aVar;
            }
            sharedPreferences = sharedPreferences6;
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (z2) {
                if (!h.a) {
                    if (!z3) {
                        hVar = sharedPreferences;
                    }
                } else if (!z3) {
                    hVar = sharedPreferences;
                }
                hVar.edit().putInt("OT_MIGRATION_STATUS", 5).apply();
                OTLogger.a("OTUtils", 4, "syncWebSDKConsent Disabled.");
                str = "OTUtils";
            } else {
                if (!h.a) {
                    if (z3) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences;
                    }
                } else if (z3) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences;
                }
                string = sharedPreferences2.getString("OTT_DOMAIN", "");
                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z4 = h.a;
                if (z4) {
                    if (z4) {
                        eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        str = "OTUtils";
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string7);
                    }
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = h.a;
                    if (z5) {
                        if (h.a) {
                            eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z5) {
                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string8 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string8);
                        } else {
                            if (h.a) {
                                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    if (string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                        if (!h.a) {
                            if (!z3) {
                                hVar = sharedPreferences;
                            }
                        } else if (!z3) {
                            hVar = sharedPreferences;
                        }
                        hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if (!h.a) {
                            if (z3) {
                                sharedPreferences5 = hVar;
                            } else {
                                sharedPreferences5 = sharedPreferences;
                            }
                        } else if (z3) {
                            sharedPreferences5 = hVar;
                        } else {
                            sharedPreferences5 = sharedPreferences;
                        }
                        if (sharedPreferences5.getInt("OT_MIGRATION_STATUS", 5) != 3) {
                            if (!h.a) {
                                if (!z3) {
                                    hVar = sharedPreferences;
                                }
                            } else if (!z3) {
                                hVar = sharedPreferences;
                            }
                            hVar.edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                            OTLogger.a("OneTrust", 4, "Configured for Syncing data from Web SDK");
                        }
                    }
                } else {
                    string = string;
                }
                str = "OTUtils";
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z5 = h.a;
                if (z5) {
                    if (h.a) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                } else {
                    if (z5) {
                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string9);
                    } else {
                        if (h.a) {
                            eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                }
                if (string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                    if (!h.a) {
                        if (!z3) {
                            hVar = sharedPreferences;
                        }
                    } else if (!z3) {
                        hVar = sharedPreferences;
                    }
                    hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                    OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                } else {
                    if (!h.a) {
                        if (z3) {
                            sharedPreferences5 = hVar;
                        } else {
                            sharedPreferences5 = sharedPreferences;
                        }
                    } else if (z3) {
                        sharedPreferences5 = hVar;
                    } else {
                        sharedPreferences5 = sharedPreferences;
                    }
                    if (sharedPreferences5.getInt("OT_MIGRATION_STATUS", 5) != 3) {
                        if (!h.a) {
                            if (!z3) {
                                hVar = sharedPreferences;
                            }
                        } else if (!z3) {
                            hVar = sharedPreferences;
                        }
                        hVar.edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                        OTLogger.a("OneTrust", 4, "Configured for Syncing data from Web SDK");
                    }
                }
            }
            otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
            if (otProfileSyncParams != null) {
                if (otProfileSyncParams.getSyncProfile() != null) {
                    editorEdit.putString("OTT_PROFILE_SYNC_PROFILE_STRING", otProfileSyncParams.getSyncProfile());
                }
                identifier = otProfileSyncParams.getIdentifier();
                t(context, identifier);
                if (h.a) {
                    if (v(identifier)) {
                        SharedPreferences.Editor editorEdit4 = eVar8.b().edit();
                        if (h.a) {
                            eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        editorEdit4.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar7.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                    } else {
                        v.a(eVar8, "OTT_DATA_SUBJECT_IDENTIFIER", identifier);
                    }
                }
                identifierType = otProfileSyncParams.getIdentifierType();
                if (identifierType != null) {
                    editorEdit.putString("OTT_IDENTIFIER_TYPE", identifierType);
                }
                if (otProfileSyncParams.getSyncProfileAuth() != null) {
                    editorEdit.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", otProfileSyncParams.getSyncProfileAuth());
                }
                if (otProfileSyncParams.getTenantId() != null) {
                    editorEdit.putString("OTT_PROFILE_TENANT_ID", otProfileSyncParams.getTenantId());
                }
                if (otProfileSyncParams.getSyncGroupId() != null) {
                    editorEdit.putString("OTT_PROFILE_SYNC_GROUP_ID", otProfileSyncParams.getSyncGroupId());
                }
                str2 = str;
                OTLogger.a(str2, 3, "OTSync Profile params : " + otProfileSyncParams);
            } else {
                str2 = str;
                if (h.a) {
                    SharedPreferences.Editor editorEdit5 = eVar8.b().edit();
                    if (h.a) {
                        eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    editorEdit5.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar6.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                }
            }
            oTUXParams = oTSdkParams.getOTUXParams();
            if (oTUXParams != null) {
                if (oTUXParams.getUxParam() != null) {
                    i(context, oTUXParams.getUxParam());
                }
                if (oTUXParams.getOTSDKTheme() != null) {
                    q(context, oTUXParams.getOTSDKTheme());
                }
            }
        }
        editorEdit.putBoolean("OTT_LOAD_OFFLINE_DATA", z);
        editorEdit.apply();
        OTLogger.a(str2, 4, "saving OTSDK parameters to preferences");
    }

    public static void g(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            u.c cVarA = new u.c.e().a();
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(context, "OT_BANNERloadExternalURL")) {
                cVarA.b(context, uri);
            }
        } catch (ActivityNotFoundException unused) {
            w.a("Could not load the url : URL passed may be invalid ", 6, str, "OneTrust");
        } catch (Exception unused2) {
            OTLogger.a("OneTrust", 6, "Could not find class androidx.browser.customtabs.CustomTabsIntent$Builder, add implementation 'androidx.browser:browser:{version}' to gradle file");
        }
    }

    public static void h(Context context, String str, String str2, String str3, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        e eVar = new e(context, "OTT_DEFAULT_USER");
        if (h.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER");
        }
        String string = eVar.b().getString("OTT_BLOBLOCATION", "");
        String string2 = eVar.b().getString("OTT_DOMAIN", "");
        String string3 = eVar.b().getString("OTT_LANG_CODE", "");
        String str4 = string.trim() + string2.trim();
        String str5 = str.trim() + str2.trim();
        OTLogger.a("OTUtils", 4, "OTT data parameters" + str4 + "," + str5);
        boolean zEquals = str4.equals(str5);
        if (v(string) && v(string2) && v(string3)) {
            SharedPreferences.Editor editorEdit = eVar.b().edit();
            editorEdit.putString("OTT_BLOBLOCATION", str);
            editorEdit.putString("OTT_DOMAIN", str2);
            editorEdit.putString("OTT_LANG_CODE", str3);
            editorEdit.apply();
            OTLogger.a("OTUtils", 4, "saving init parameters to preferences");
            return;
        }
        if (zEquals) {
            if (!string3.equals(str3)) {
                v.a(eVar, "OTT_LANG_CODE", str3);
            }
            OTLogger.a("OTUtils", 4, "OTT data parameters not changed");
            return;
        }
        F(context);
        oTPublishersHeadlessSDK.reInitiateLocalVariable();
        SharedPreferences.Editor editorEdit2 = eVar.b().edit();
        editorEdit2.putString("OTT_BLOBLOCATION", str);
        editorEdit2.putString("OTT_DOMAIN", str2);
        editorEdit2.putString("OTT_LANG_CODE", str3);
        editorEdit2.apply();
        OTLogger.a("OTUtils", 4, "saving init parameters to preferences");
        OTLogger.a("OTUtils", 4, "OTT data parameters changed");
    }

    public static void i(Context context, JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OTT_UX_PARAMS_JSON", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        editorEdit.apply();
    }

    public static void j(e eVar, String str) {
        v.a(eVar, "OT_MOBILE_DATA_OVERRIDE_THEME", str);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00be  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    public static void k(JSONArray jSONArray, Context context, boolean z) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = h.a;
        boolean z3 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (!z2) {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z3 = false;
                aVar = null;
            }
        } else if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z3 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z4 = h.a;
        if (!z4) {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        } else if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (h.a && z3) {
            sharedPreferences = aVar;
        } else if (z3) {
            sharedPreferences = hVar;
        }
        boolean z5 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        com.onetrust.otpublishers.headless.Internal.Helper.x.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
        if (z) {
            OTLogger.a("OTUtils", 3, "Clearing IAB data from storage as saved TC string got expired");
            new f0(context).l(jSONArray, false, new JSONObject());
            m.b(z5).getClass();
            m.h(context);
            com.onetrust.otpublishers.headless.gpp.c cVar = new com.onetrust.otpublishers.headless.gpp.c(context);
            if (cVar.b.isEmpty()) {
                cVar.f();
            }
            if (cVar.b.keySet().isEmpty()) {
                return;
            }
            for (String str : cVar.b.keySet()) {
                if (!v(str) && (str.startsWith("IABGPP_TCFEU2_") || str.equalsIgnoreCase(OTGppKeys.IAB_GPP_TCFEU2_STRING))) {
                    cVar.c.c(str);
                }
            }
        }
    }

    public static boolean l(r rVar, String str) {
        Fragment fragmentO0 = rVar.getSupportFragmentManager().o0(str);
        if (fragmentO0 == null) {
            return false;
        }
        Iterator<Class<?>> it = a.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(fragmentO0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(String str, JSONObject jSONObject) {
        if (str != null && !v(str) && !"0".equals(str)) {
            int days = (int) TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - Long.parseLong(str));
            if (jSONObject != null && jSONObject.has("ReconsentFrequencyDays") && days >= jSONObject.optInt("ReconsentFrequencyDays", 0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(JSONArray jSONArray, JSONObject jSONObject, long j, Context context) {
        if (-1 != j && !j.d(context)) {
            int days = (int) TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - j);
            if (jSONObject != null && jSONObject.has("IABReconsentFrequencyDays")) {
                try {
                    boolean z = days > jSONObject.getInt("IABReconsentFrequencyDays");
                    k(jSONArray, context, z);
                    return z;
                } catch (JSONException e) {
                    b0.a(e, new StringBuilder("Error on getting IAB reconsent frequency days,  message = "), 6, "OTUtils");
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static String o(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getString("OTT_CONSENT_STATUS", "");
    }

    public static Date p(String str) {
        try {
            return new Date(str);
        } catch (Exception e) {
            c0.a(e, new StringBuilder("Error on converting tc string date on update, message = "), 6, "OTUtils");
            return null;
        }
    }

    public static void q(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OT_UX_SDK_THEME", str);
        editorEdit.apply();
    }

    public static String r(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (v(string)) {
            string = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        return v(string) ? "" : string;
    }

    public static JSONObject s(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Error in converting stringJSONObjectValue : ");
            sb.append(str);
            sb.append(" to JSONObject. Error msg = ");
            b0.a(e, sb, 6, "OTUtils");
            return null;
        }
    }

    public static boolean t(Context context, String str) {
        if (str == null) {
            OTLogger.a("OTUtils", 4, "setDataSubjectIdentifier: Pass a valid identifier.");
            return false;
        }
        q0 q0Var = new q0(context);
        if (str.isEmpty()) {
            e eVar = h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0);
            String string = eVar.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (v(string)) {
                string = UUID.randomUUID().toString();
                v.a(eVar, "OT_GENERIC_PROFILE_IDENTIFIER", string);
            }
            str = string;
            w.a("Generated identifier = ", 4, str, "OTUtils");
            q0Var.b.d(1);
        } else {
            q0Var.b.d(2);
        }
        q0Var.b.u(str);
        q0Var.a();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0057  */
    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code duplicated, block: B:18:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[PHI: r1
  0x0082: PHI (r1v14 com.onetrust.otpublishers.headless.Internal.Preferences.a) = 
  (r1v10 com.onetrust.otpublishers.headless.Internal.Preferences.a)
  (r1v24 com.onetrust.otpublishers.headless.Internal.Preferences.a)
 binds: [B:44:0x00f4, B:22:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0087 A[PHI: r2
  0x0087: PHI (r2v7 com.onetrust.otpublishers.headless.Internal.Preferences.h) = 
  (r2v4 com.onetrust.otpublishers.headless.Internal.Preferences.h)
  (r2v14 com.onetrust.otpublishers.headless.Internal.Preferences.h)
 binds: [B:46:0x00f7, B:24:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    public static OTSdkParams u(Context context) {
        SharedPreferences sharedPreferences;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        e eVar2;
        boolean z = true;
        if (h.a) {
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
        } else {
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z3 = h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
        }
        String string3 = sharedPreferences.getString("OTT_REGION_CODE", null);
        String string4 = sharedPreferences.getString("OTT_COUNTRY_CODE", null);
        String string5 = sharedPreferences.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
        String string6 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
        String string7 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
        String string8 = sharedPreferences.getString("OTT_IDENTIFIER_TYPE", null);
        String string9 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
        String string10 = sharedPreferences.getString("OTT_PROFILE_TENANT_ID", null);
        String string11 = sharedPreferences.getString("OTT_PROFILE_SYNC_GROUP_ID", null);
        OTProfileSyncParams.OTProfileSyncParamsBuilder oTProfileSyncParamsBuilderNewInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        if (string6 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfile(string6);
        }
        if (string7 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifier(string7);
        }
        if (string8 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifierType(string8);
        }
        if (string9 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfileAuth(string9);
        }
        if (string10 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setTenantId(string10);
        }
        if (string11 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncGroupId(string11);
        }
        OTSdkParams.SdkParamsBuilder profileSyncParams = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(oTProfileSyncParamsBuilderNewInstance.build());
        if (string5 != null) {
            profileSyncParams = profileSyncParams.shouldCreateProfile(string5);
        }
        String string12 = sharedPreferences.getString("OTT_SDK_API_VERSION", null);
        if (string12 != null) {
            profileSyncParams = profileSyncParams.setAPIVersion(string12);
        }
        if (string3 != null) {
            profileSyncParams = profileSyncParams.setOTRegionCode(string3);
        }
        if (string4 != null) {
            profileSyncParams = profileSyncParams.setOTCountryCode(string4);
        }
        return profileSyncParams.build();
    }

    public static boolean v(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static String w(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_SCRIPT_TYPE", "");
        return v(string2) ? "" : string2;
    }

    public static boolean x(String str) {
        if (v(str)) {
            return false;
        }
        return "IAB2V2".equalsIgnoreCase(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static String y(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_SYNC_GROUP_ID", "");
        return v(string2) ? "" : string2;
    }

    public static boolean z(String str) {
        return str.equals("IAB2_FEATURE") || str.equals("IAB2V2_FEATURE");
    }
}
