package com.onetrust.otpublishers.headless.Internal;

import android.app.UiModeManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.preference.PreferenceManager;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0153c;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0163m;
import com.onetrust.otpublishers.headless.Internal.Helper.C0168s;
import com.onetrust.otpublishers.headless.Internal.Helper.w;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.A;
import com.onetrust.otpublishers.headless.UI.fragment.C0206b;
import com.onetrust.otpublishers.headless.UI.fragment.C0215k;
import com.onetrust.otpublishers.headless.UI.fragment.L;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0212h;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0213i;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0214j;
import com.onetrust.otpublishers.headless.UI.fragment.r;
import com.onetrust.otpublishers.headless.UI.fragment.u;
import com.onetrust.otpublishers.headless.cmp.g;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.ViewOnFocusChangeListenerC0235l;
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

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d {
    public static final List<Class<?>> a = Arrays.asList(C0206b.class, ViewOnClickListenerC0213i.class, f.class, A.class, I.class, ViewOnClickListenerC0212h.class, u.class, com.onetrust.otpublishers.headless.UI.TVUI.fragments.I.class, e.class, H.class, L.class, C0215k.class, ViewOnClickListenerC0214j.class, r.class, ViewOnFocusChangeListenerC0235l.class);

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str) {
        C0153c.a(eVar, "OT_MOBILE_DATA_OVERRIDE_THEME", str);
    }

    public static boolean c(Context context, String str) {
        if (str == null) {
            OTLogger.a("OTUtils", 4, "setDataSubjectIdentifier: Pass a valid identifier.");
            return false;
        }
        w wVar = new w(context);
        if (str.isEmpty()) {
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            String string = eVar.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (d(string)) {
                string = UUID.randomUUID().toString();
                C0153c.a(eVar, "OT_GENERIC_PROFILE_IDENTIFIER", string);
            }
            str = string;
            C0154d.a("Generated identifier = ", 4, str, "OTUtils");
            wVar.b.a(1);
        } else {
            wVar.b.a(2);
        }
        wVar.b.f(str);
        wVar.a();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0054  */
    /* JADX WARN: Code duplicated, block: B:14:0x0058  */
    /* JADX WARN: Code duplicated, block: B:15:0x005e  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[PHI: r1
  0x0083: PHI (r1v14 com.onetrust.otpublishers.headless.Internal.Preferences.a) = 
  (r1v10 com.onetrust.otpublishers.headless.Internal.Preferences.a)
  (r1v24 com.onetrust.otpublishers.headless.Internal.Preferences.a)
 binds: [B:44:0x00f6, B:22:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0088 A[PHI: r2
  0x0088: PHI (r2v8 com.onetrust.otpublishers.headless.Internal.Preferences.h) = 
  (r2v4 com.onetrust.otpublishers.headless.Internal.Preferences.h)
  (r2v15 com.onetrust.otpublishers.headless.Internal.Preferences.h)
 binds: [B:46:0x00f9, B:24:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
    public static OTSdkParams d(Context context) {
        SharedPreferences sharedPreferences;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z = true;
        if (g.a) {
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = g.a;
            if (z2) {
                if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
        } else {
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z3 = g.a;
            if (z3) {
                if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z) {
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

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    public static String e(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = g.a;
        h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_SCRIPT_TYPE", "");
        return d(string2) ? "" : string2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    public static String f(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = g.a;
        h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_SYNC_GROUP_ID", "");
        return d(string2) ? "" : string2;
    }

    public static boolean g(Context context) {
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
        } catch (PackageManager.NameNotFoundException e) {
            OTLogger.a("GoogleAdInfo", 6, "Issue on reading PackageInfo for google ad permission. Error = " + e.getMessage());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    public static boolean h(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = g.a;
        boolean z2 = true;
        h hVar = null;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:40:0x0131  */
    /* JADX WARN: Code duplicated, block: B:42:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x013b  */
    /* JADX WARN: Code duplicated, block: B:46:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x01de  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ea  */
    public static void j(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        h hVar2;
        try {
            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String string = dVar.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (!d(string)) {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    dVar.a(jSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error on clearing multi-profile files. Error = "), 6, "OneTrust");
        }
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, g.a ? ".OT_CMP_DEFAULT_USER" : "OTT_DEFAULT_USER", 0).a();
        new C0168s(context).a();
        new com.onetrust.otpublishers.headless.gpp.c(context).a();
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(context).a(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(context).a("IABGPP_TCFEU2_AddtlConsent");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z3 = g.a;
        if (!z3) {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                hVar = null;
                z = false;
            }
        } else if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
            z = true;
            hVar = null;
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                hVar = null;
                z = false;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z4 = g.a;
        if (!z4) {
            if (g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        } else if (C0158h.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
        } else {
            if (g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        boolean z5 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        C0155e.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
        if (g.a) {
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z6 = g.a;
            if (z6) {
                if (C0158h.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string4);
                    hVar2 = null;
                } else {
                    if (g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        z2 = false;
                        aVar2 = null;
                        hVar2 = null;
                    }
                }
                z2 = true;
            } else {
                if (g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    z2 = false;
                    aVar2 = null;
                    hVar2 = null;
                }
            }
            if (g.a && z2) {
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
        com.onetrust.otpublishers.headless.Internal.Helper.L.a(z5).getClass();
        JSONObject jSONObjectB = com.onetrust.otpublishers.headless.Internal.Helper.L.b(context);
        if (!d(!(jSONObjectB instanceof JSONObject) ? jSONObjectB.toString() : JSONObjectInstrumentation.toString(jSONObjectB))) {
            com.onetrust.otpublishers.headless.Internal.Helper.L.a(z5).getClass();
            com.onetrust.otpublishers.headless.Internal.Helper.L.a(context);
        }
        a(-1, context);
    }

    public static void k(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        if (uiModeManager.getCurrentModeType() == 4) {
            OTLogger.a("OneTrust", 4, "SDK rendering on TV device");
            gVar.a(101, context);
        } else {
            OTLogger.a("OneTrust", 4, "SDK rendering on mobile device");
            gVar.a(102, context);
        }
    }

    public static void b(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OT_UX_SDK_THEME", str);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:25:0x009f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    public static boolean i(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
        if (d(string)) {
            string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
        }
        boolean zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string);
        if (!zEqualsIgnoreCase) {
            String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (d(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN.equalsIgnoreCase(string2);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string4 = sharedPreferences.getString("OT_MOBILE_DATA_OVERRIDE_THEME", null);
        if (!d(string4)) {
            C0154d.a("Mobile data, overrideTheme = ", 3, string4, "OTUtils");
            if (OTThemeConstants.NO_SDK_THEME_OVERRIDE.equalsIgnoreCase(string4)) {
                return false;
            }
            if (OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string4)) {
                return true;
            }
        }
        return zEqualsIgnoreCase;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    public static String b(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = g.a;
        h hVar = null;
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
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getString("OTT_CONSENT_STATUS", "");
    }

    public static boolean g(String str) {
        return str.equals("IAB2_SPL_PURPOSE") || str.equals("IAB2V2_SPL_PURPOSE");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5 A[RETURN] */
    public static boolean h(String str) {
        if (d(str)) {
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

    public static boolean e(String str) {
        if (d(str)) {
            return false;
        }
        return "IAB2V2".equalsIgnoreCase(str);
    }

    public static boolean f(String str) {
        return str.equals("IAB2_FEATURE") || str.equals("IAB2V2_FEATURE");
    }

    public static Date b(String str) {
        try {
            return new Date(str);
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Error on converting tc string date on update, message = "), 6, "OTUtils");
            return null;
        }
    }

    public static boolean d(String str) {
        return str == null || str.length() == 0;
    }

    public static String c(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (d(string)) {
            string = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        return d(string) ? "" : string;
    }

    public static JSONObject c(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in converting stringJSONObjectValue : ").append(str).append(" to JSONObject. Error msg = "), 6, "OTUtils");
            return null;
        }
    }

    public static void a(Context context, JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OTT_UX_PARAMS_JSON", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    public static int a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z3 = g.a;
        h hVar2 = null;
        if (z3) {
            if (z3) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                z = true;
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        boolean z4 = g.a;
        if (z4 && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        if (z4) {
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z5 = g.a;
            if (z5) {
                if (z5) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                } else {
                    if (g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        aVar2 = null;
                    }
                }
                z2 = true;
            } else {
                if (g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                }
            }
            if (g.a && z2) {
                sharedPreferences = aVar2;
            } else if (z2) {
                sharedPreferences = hVar2;
            }
        }
        return sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    public static void a(int i, Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        h hVar = null;
        if (g.a) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = g.a;
            if (z3) {
                if (z3) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z2 = true;
                } else {
                    if (g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar2 = null;
                        z2 = true;
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar2 = null;
                        z2 = false;
                    }
                }
            } else {
                if (g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar2 = null;
                    z2 = true;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar2 = null;
                    z2 = false;
                }
            }
            if (g.a && z2) {
                sharedPreferences = aVar2;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            sharedPreferences.edit().putInt("OneTrustBannerShownToUser", i).apply();
            return;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z4 = g.a;
        if (z4) {
            if (z4) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                z = true;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    z = true;
                    hVar = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                    z = false;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                z = true;
                hVar = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                aVar = null;
                z = false;
            }
        }
        if (g.a && z) {
            sharedPreferences2 = aVar;
        } else if (z) {
            sharedPreferences2 = hVar;
        }
        sharedPreferences2.edit().putInt("OneTrustBannerShownToUser", i).apply();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00de  */
    public static void a(JSONArray jSONArray, Context context, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = g.a;
        boolean z3 = true;
        h hVar = null;
        if (z2) {
            if (z2) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z3 = false;
                    aVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z3 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z4 = g.a;
        if (z4) {
            if (z4) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (g.a && z3) {
            sharedPreferences = aVar;
        } else if (z3) {
            sharedPreferences = hVar;
        }
        boolean z5 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        C0155e.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
        if (z) {
            OTLogger.a("OTUtils", 3, "Clearing IAB data from storage as saved TC string got expired");
            new C0163m(context).a(jSONArray, false, new JSONObject());
            com.onetrust.otpublishers.headless.Internal.Helper.L.a(z5).getClass();
            com.onetrust.otpublishers.headless.Internal.Helper.L.a(context);
            com.onetrust.otpublishers.headless.gpp.c cVar = new com.onetrust.otpublishers.headless.gpp.c(context);
            if (cVar.b.isEmpty()) {
                cVar.c();
            }
            if (cVar.b.keySet().isEmpty()) {
                return;
            }
            for (String str : cVar.b.keySet()) {
                if (!d(str) && (str.startsWith("IABGPP_TCFEU2_") || str.equalsIgnoreCase(OTGppKeys.IAB_GPP_TCFEU2_STRING))) {
                    cVar.c.a(str);
                }
            }
        }
    }

    public static void a(Context context, String str, String str2, String str3, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        if (g.a) {
            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        }
        String string = eVar.b().getString("OTT_BLOBLOCATION", "");
        String string2 = eVar.b().getString("OTT_DOMAIN", "");
        String string3 = eVar.b().getString("OTT_LANG_CODE", "");
        String str4 = string.trim() + string2.trim();
        String str5 = str.trim() + str2.trim();
        OTLogger.a("OTUtils", 4, "OTT data parameters" + str4 + "," + str5);
        boolean zEquals = str4.equals(str5);
        if (d(string) && d(string2) && d(string3)) {
            SharedPreferences.Editor editorEdit = eVar.b().edit();
            editorEdit.putString("OTT_BLOBLOCATION", str);
            editorEdit.putString("OTT_DOMAIN", str2);
            editorEdit.putString("OTT_LANG_CODE", str3);
            editorEdit.apply();
            OTLogger.a("OTUtils", 4, "saving init parameters to preferences");
            return;
        }
        if (!zEquals) {
            j(context);
            oTPublishersHeadlessSDK.reInitiateLocalVariable();
            SharedPreferences.Editor editorEdit2 = eVar.b().edit();
            editorEdit2.putString("OTT_BLOBLOCATION", str);
            editorEdit2.putString("OTT_DOMAIN", str2);
            editorEdit2.putString("OTT_LANG_CODE", str3);
            editorEdit2.apply();
            OTLogger.a("OTUtils", 4, "saving init parameters to preferences");
            OTLogger.a("OTUtils", 4, "OTT data parameters changed");
            return;
        }
        if (!string3.equals(str3)) {
            C0153c.a(eVar, "OTT_LANG_CODE", str3);
        }
        OTLogger.a("OTUtils", 4, "OTT data parameters not changed");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0263  */
    /* JADX WARN: Code duplicated, block: B:103:0x0275  */
    /* JADX WARN: Code duplicated, block: B:106:0x029b  */
    /* JADX WARN: Code duplicated, block: B:108:0x029f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:114:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x02c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0302  */
    /* JADX WARN: Code duplicated, block: B:138:0x0316  */
    /* JADX WARN: Code duplicated, block: B:140:0x031c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0328  */
    /* JADX WARN: Code duplicated, block: B:143:0x032f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0346  */
    /* JADX WARN: Code duplicated, block: B:148:0x034f  */
    /* JADX WARN: Code duplicated, block: B:151:0x035a  */
    /* JADX WARN: Code duplicated, block: B:154:0x0369  */
    /* JADX WARN: Code duplicated, block: B:157:0x0378  */
    /* JADX WARN: Code duplicated, block: B:159:0x0397  */
    /* JADX WARN: Code duplicated, block: B:161:0x039d  */
    /* JADX WARN: Code duplicated, block: B:163:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:168:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:173:0x03df  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x016d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x0190  */
    /* JADX WARN: Code duplicated, block: B:70:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x019b  */
    /* JADX WARN: Code duplicated, block: B:72:0x019e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x020e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0224 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0226  */
    /* JADX WARN: Code duplicated, block: B:93:0x022c  */
    /* JADX WARN: Code duplicated, block: B:96:0x023d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:99:0x025c  */
    public static void a(Context context, OTSdkParams oTSdkParams, boolean z) {
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z3;
        SharedPreferences hVar;
        SharedPreferences sharedPreferences;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences2;
        String string;
        SharedPreferences sharedPreferences3;
        boolean z4;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        SharedPreferences sharedPreferences4;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        SharedPreferences sharedPreferences5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        OTProfileSyncParams otProfileSyncParams;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        OTUXParams oTUXParams;
        String identifier;
        String identifierType;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        if (g.a) {
            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        }
        SharedPreferences.Editor editorEdit = eVar11.b().edit();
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
            boolean z6 = g.a;
            if (z6) {
                if (z6) {
                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    z2 = syncWebSDKConsent;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences6, string2);
                    z3 = true;
                } else {
                    z2 = syncWebSDKConsent;
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z3 = true;
                } else {
                    aVar = null;
                    z3 = false;
                    hVar = null;
                }
            }
            SharedPreferences sharedPreferences7 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z7 = g.a;
            if (z7) {
                if (z7) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    sharedPreferences = sharedPreferences6;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences7, string3);
                }
                if (!z2) {
                    if (!g.a && z3) {
                        hVar = aVar;
                    } else if (!z3) {
                        hVar = sharedPreferences;
                    }
                    hVar.edit().putInt("OT_MIGRATION_STATUS", 5).apply();
                    OTLogger.a("OTUtils", 4, "syncWebSDKConsent Disabled.");
                    str = "OTUtils";
                } else {
                    if (!g.a && z3) {
                        sharedPreferences2 = aVar;
                    } else if (z3) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences;
                    }
                    string = sharedPreferences2.getString("OTT_DOMAIN", "");
                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z4 = g.a;
                    if (z4) {
                        if (z4) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            str = "OTUtils";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string4);
                        }
                        sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z5 = g.a;
                        if (!z5) {
                            if (z5) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string5);
                            } else {
                                if (g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        } else {
                            if (g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                        if (!string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                            if (!g.a && z3) {
                                hVar = aVar;
                            } else if (!z3) {
                                hVar = sharedPreferences;
                            }
                            hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                            OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                        } else {
                            if (!g.a && z3) {
                                sharedPreferences5 = aVar;
                            } else if (z3) {
                                sharedPreferences5 = hVar;
                            } else {
                                sharedPreferences5 = sharedPreferences;
                            }
                            if (sharedPreferences5.getInt("OT_MIGRATION_STATUS", 5) != 3) {
                                if (!g.a && z3) {
                                    hVar = aVar;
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
                    if (g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = g.a;
                    if (!z5) {
                        if (z5) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string6);
                        } else {
                            if (g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    } else {
                        if (g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                    if (!string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                        if (!g.a) {
                            if (!z3) {
                                hVar = sharedPreferences;
                            }
                        } else if (!z3) {
                            hVar = sharedPreferences;
                        }
                        hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if (!g.a) {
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
                            if (!g.a) {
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
                    c(context, identifier);
                    if (g.a) {
                        if (d(identifier)) {
                            SharedPreferences.Editor editorEdit2 = eVar11.b().edit();
                            if (g.a) {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            editorEdit2.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar8.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                        } else {
                            C0153c.a(eVar11, "OTT_DATA_SUBJECT_IDENTIFIER", identifier);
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
                    String str3 = "OTSync Profile params : " + otProfileSyncParams;
                    str2 = str;
                    OTLogger.a(str2, 3, str3);
                } else {
                    str2 = str;
                    if (g.a) {
                        SharedPreferences.Editor editorEdit3 = eVar11.b().edit();
                        if (g.a) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        editorEdit3.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar7.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                    }
                }
                oTUXParams = oTSdkParams.getOTUXParams();
                if (oTUXParams != null) {
                    if (oTUXParams.getUxParam() != null) {
                        a(context, oTUXParams.getUxParam());
                    }
                    if (oTUXParams.getOTSDKTheme() != null) {
                        b(context, oTUXParams.getOTSDKTheme());
                    }
                }
            } else {
                aVar = aVar;
            }
            sharedPreferences = sharedPreferences6;
            if (g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!z2) {
                if (!g.a) {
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
                if (!g.a) {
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
                z4 = g.a;
                if (z4) {
                    if (z4) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        str = "OTUtils";
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string7);
                    }
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = g.a;
                    if (!z5) {
                        if (z5) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string8 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string8);
                        } else {
                            if (g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    } else {
                        if (g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                    if (!string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                        if (!g.a) {
                            if (!z3) {
                                hVar = sharedPreferences;
                            }
                        } else if (!z3) {
                            hVar = sharedPreferences;
                        }
                        hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if (!g.a) {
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
                            if (!g.a) {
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
                if (g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z5 = g.a;
                if (!z5) {
                    if (z5) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string9);
                    } else {
                        if (g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (g.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (!string.trim().equals(context.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", "").trim())) {
                    if (!g.a) {
                        if (!z3) {
                            hVar = sharedPreferences;
                        }
                    } else if (!z3) {
                        hVar = sharedPreferences;
                    }
                    hVar.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                    OTLogger.a("OneTrust", 5, "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                } else {
                    if (!g.a) {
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
                        if (!g.a) {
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
                c(context, identifier);
                if (g.a) {
                    if (d(identifier)) {
                        SharedPreferences.Editor editorEdit4 = eVar11.b().edit();
                        if (g.a) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        editorEdit4.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar8.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                    } else {
                        C0153c.a(eVar11, "OTT_DATA_SUBJECT_IDENTIFIER", identifier);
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
                String str4 = "OTSync Profile params : " + otProfileSyncParams;
                str2 = str;
                OTLogger.a(str2, 3, str4);
            } else {
                str2 = str;
                if (g.a) {
                    SharedPreferences.Editor editorEdit5 = eVar11.b().edit();
                    if (g.a) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    editorEdit5.putString("OTT_DATA_SUBJECT_IDENTIFIER", eVar7.b().getString("OT_ACTIVE_PROFILE_ID", "")).apply();
                }
            }
            oTUXParams = oTSdkParams.getOTUXParams();
            if (oTUXParams != null) {
                if (oTUXParams.getUxParam() != null) {
                    a(context, oTUXParams.getUxParam());
                }
                if (oTUXParams.getOTSDKTheme() != null) {
                    b(context, oTUXParams.getOTSDKTheme());
                }
            }
        }
        editorEdit.putBoolean("OTT_LOAD_OFFLINE_DATA", z);
        editorEdit.apply();
        OTLogger.a(str2, 4, "saving OTSDK parameters to preferences");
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

    public static boolean a(JSONArray jSONArray, JSONObject jSONObject, long j, Context context) {
        if (-1 != j && !com.onetrust.otpublishers.headless.Internal.Helper.I.a(context)) {
            int days = (int) TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - j);
            if (jSONObject != null && jSONObject.has("IABReconsentFrequencyDays")) {
                try {
                    boolean z = days > jSONObject.getInt("IABReconsentFrequencyDays");
                    a(jSONArray, context, z);
                    return z;
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("Error on getting IAB reconsent frequency days,  message = "), 6, "OTUtils");
                }
            }
        }
        return false;
    }

    public static boolean a(String str, JSONObject jSONObject) {
        if (str != null && !d(str) && !EndpointInfo.UNPERSONALIZED_ENDPOINT_ID.equals(str)) {
            int days = (int) TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - Long.parseLong(str));
            if (jSONObject != null && jSONObject.has("ReconsentFrequencyDays") && days >= jSONObject.optInt("ReconsentFrequencyDays", 0)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(context, "OT_BANNERloadExternalURL")) {
                customTabsIntentBuild.launchUrl(context, uri);
            }
        } catch (ActivityNotFoundException unused) {
            C0154d.a("Could not load the url : URL passed may be invalid ", 6, str, "OneTrust");
        } catch (Exception unused2) {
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

    public static Date a(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").parse(str);
        } catch (ParseException e) {
            OTLogger.a("OTUtils", 6, "Error on converting tc string date, message = " + e.getMessage());
            return null;
        } catch (Exception e2) {
            C0160j.a(e2, new StringBuilder("Error on converting date. Error msg = "), 6, "OTUtils");
            return null;
        }
    }
}
