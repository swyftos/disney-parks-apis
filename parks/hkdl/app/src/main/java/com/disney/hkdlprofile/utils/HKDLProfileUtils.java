package com.disney.hkdlprofile.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.webkit.CookieManager;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.analytics.AnalyticsConstants;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import com.disney.hkdlprofile.domain.ProfileInfoUseCase;
import com.disney.hkdlprofile.login.views.LoginFragment;
import com.disney.hkdlprofile.model.HKDLAvatar;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.hkdlprofile.model.HKDLProfileEnvironmentKt;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.hkdlprofile.model.HybridAction;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public final class HKDLProfileUtils {
    public static final String PREFERENCE_KEY_HKDL_ENVIRONMENT = "PREFERENCE_KEY_HKDL_ENVIRONMENT";
    public static final String PREF_KEY = "HKDL_PROFILE_PREF_KEY";
    public static final String TAG = "HKDLProfileUtils";
    private static HybridAction hybridAction;
    static ProfileInfoUseCase infoUseCase = new ProfileInfoUseCase();
    private static String hybridUrl = "";

    public static void cleanOldPortalTokenIfNeeded(Context context) {
        if (((String) EncryptedSharedPreferenceKt.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_PORTAL_TOKEN", String.class)) != null) {
            context.getSharedPreferences("PREFERENCE_KEY_PROFILE", 0).edit().remove("PREFERENCE_KEY_PROFILE_PORTAL_TOKEN").apply();
        }
    }

    public static String get15AnniversaryCardFace(Context context) {
        return getCurrentBasePath(context) + "/profile-svc/me/magic-access-management/cards";
    }

    public static String getAvatarObjPath(Context context) {
        return getCurrentBasePath(context) + "/api/wdpro/explorer-service/public/finder/detail/avatarName;entityType=Avatar;destination=hkdl?region=INTLΩ";
    }

    public static String getAvatarTokenPath(Context context) {
        return getCurrentBasePath(context) + "/authentication/get-client-token/";
    }

    private static HybridWebConfig getConfigLanguageAppend(HybridWebConfig hybridWebConfig, Context context, LocaleUtility.LocaleType localeType) {
        String currentBasePath = getCurrentBasePath(context);
        if (hybridWebConfig != null) {
            for (int i = 0; i < hybridWebConfig.getEntryPoints().size(); i++) {
                String startUrl = ((EntryPointsConfig) hybridWebConfig.getEntryPoints().get(i)).getStartUrl();
                if (startUrl.contains(currentBasePath)) {
                    StringBuilder sb = new StringBuilder(startUrl);
                    sb.insert(sb.indexOf(currentBasePath) + currentBasePath.length(), getLanguageParam(localeType));
                    startUrl = sb.toString();
                    ((EntryPointsConfig) hybridWebConfig.getEntryPoints().get(i)).setStartUrl(startUrl);
                }
                LogInstrumentation.d(TAG, "startUrl: language " + startUrl);
            }
        }
        return hybridWebConfig;
    }

    public static String getCurrentBasePath(Context context) {
        return getHKDLProfileEnvironment(context).getHKDLProfileWebViewBaseUrl();
    }

    public static String getCurrentBasePathDomain(Context context) {
        return getHKDLProfileEnvironment(context).getHKDLProfileWebViewBaseUrl().replace("https://", "").replace("http://", "");
    }

    public static HKDLAvatar getHKDLAvatarObj(Context context) {
        if (infoUseCase.getIsMigrating()) {
            HKDLAvatar migrationCachedAvatar = infoUseCase.getMigrationCachedAvatar();
            return migrationCachedAvatar != null ? migrationCachedAvatar : new HKDLAvatar();
        }
        infoUseCase.handleMigration(context);
        HKDLAvatar hKDLAvatar = (HKDLAvatar) EncryptedSharedPreferenceKt.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_HKDL_AVATAR", HKDLAvatar.class);
        return hKDLAvatar != null ? hKDLAvatar : new HKDLAvatar();
    }

    public static HKDLProfileEnvironment getHKDLProfileEnvironment(Context context) {
        return HKDLProfileEnvironmentKt.hkdlProfileEnvironment(context);
    }

    public static HKDLUserProfile getHKDLUserProfileObj(Context context) {
        if (infoUseCase.getIsMigrating()) {
            HKDLUserProfile migrationCachedProfileObj = infoUseCase.getMigrationCachedProfileObj();
            return migrationCachedProfileObj == null ? new HKDLUserProfile() : migrationCachedProfileObj;
        }
        infoUseCase.handleMigration(context);
        HKDLUserProfile hKDLUserProfile = (HKDLUserProfile) EncryptedSharedPreferenceKt.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_USERPROFILE", HKDLUserProfile.class);
        return hKDLUserProfile == null ? new HKDLUserProfile() : hKDLUserProfile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HybridWebConfig getHybridWebConfig(String str, Context context, qm.j jVar) {
        String str2;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(R.raw.hybridconfig)));
        HKDLProfileEnvironment hkdlProfileEnvironment = HKDLProfileEnvironmentKt.hkdlProfileEnvironment(context);
        LocaleUtility.LocaleType localeType = LocaleUtility.LocaleType.LocaleTypeV1;
        str.getClass();
        switch (str) {
            case "MA_CARD_REGISTRATION":
                str2 = hkdlProfileEnvironment.getHKDLProfileWebViewBaseUrl() + "/profile/magic-access-cards/registration";
                break;
            case "CUSTOM_ENTRY":
                str2 = HKDLProfileWebServices.CUSTOM_URL;
                break;
            case "LOGIN":
                str2 = hkdlProfileEnvironment + HKDLProfileConstants.LOGIN_PATH;
                new AnalyticsTracker(jVar).trackPage("tools/login");
                break;
            case "PROFILE":
                ((HKDLProfileWebServices) context).setBottomNavigationBarVisibility(0);
                str2 = hkdlProfileEnvironment.getHKDLProfileWebViewBaseUrl() + "/profile";
                localeType = LocaleUtility.LocaleType.LocaleTypeV2;
                new AnalyticsTracker(jVar).trackPage(AnalyticsConstants.state.PROFILE_STATE);
                break;
            case "HKDL_LOAD_HTML_WEB_ENTRY":
                str2 = "";
                break;
            case "REGISTRATION":
                str2 = hkdlProfileEnvironment.getHKDLProfileWebViewBaseUrl() + "/registration";
                new AnalyticsTracker(jVar).trackPage(AnalyticsConstants.state.CREATE_MY_ACCOUNT_STATE);
                break;
            case "HOWTOPLAY_ENTRY":
                new AnalyticsTracker(jVar).trackPage(AnalyticsConstants.state.HOWTOPLAY_STATE);
                str2 = "https://www.hongkongdisneyland.com/magic-access-members/page.html?uuid=891deff76cee44028e6e0e23a4b58891";
                break;
            case "FORGOT_PASSWORD":
                str2 = hkdlProfileEnvironment.getHKDLProfileWebViewBaseUrl() + LoginFragment.FORGET_PASSWORD_URL;
                new AnalyticsTracker(jVar).trackPage("tools/login/resetpassword");
                break;
            default:
                str2 = hkdlProfileEnvironment.getHKDLProfileWebViewBaseUrl() + "/profile";
                localeType = LocaleUtility.LocaleType.LocaleTypeV2;
                new AnalyticsTracker(jVar).trackPage(AnalyticsConstants.state.PROFILE_STATE);
                break;
        }
        HybridWebConfig hybridWebConfig = (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), bufferedReader, HybridWebConfig.class);
        for (int i = 0; i < hybridWebConfig.getEntryPoints().size(); i++) {
            ((EntryPointsConfig) hybridWebConfig.getEntryPoints().get(i)).setStartUrl(str2);
            LogInstrumentation.d(TAG, "getStartUrl " + ((EntryPointsConfig) hybridWebConfig.getEntryPoints().get(i)).getStartUrl());
        }
        return getConfigLanguageAppend(hybridWebConfig, context, localeType);
    }

    public static String getLOCALHOST_LOGIN_URL(Context context) {
        String str = getCurrentBasePath(context) + HKDLProfileConstants.LOGIN_PATH;
        LogInstrumentation.d(TAG, "getLOCALHOST_LOGIN_URL: loginUrl: " + str);
        return str;
    }

    private static String getLanguageParam(LocaleUtility.LocaleType localeType) {
        if (getLocale(localeType) == "") {
            return "";
        }
        return "/" + getLocale(localeType);
    }

    public static String getLocale() {
        return getLocale(LocaleUtility.LocaleType.LocaleTypeV1);
    }

    public static String getPortalToken(Context context) {
        return LocalLoginTokenDataSource.INSTANCE.getProfileSessionToken(context);
    }

    public static String getProfileAccessToken(Context context) {
        return LocalLoginTokenDataSource.INSTANCE.getProfileA2SAccessToken(context);
    }

    public static Boolean isA2SAccessTokenLoggedIn(Context context) {
        boolean zContains = false;
        try {
            zContains = context.getSharedPreferences("PREFERENCE_KEY_PROFILE", 0).contains(HKDLProfileConstants.PreferenceKey.PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN);
        } catch (Exception unused) {
        }
        return Boolean.valueOf(zContains);
    }

    public static Boolean isCardDateTimeInValid(String str) {
        try {
            if (str.isEmpty()) {
                return Boolean.FALSE;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ssZ");
            Date date = new Date();
            Date date2 = simpleDateFormat.parse(str);
            return (date2 == null || date2.getTime() <= date.getTime()) ? Boolean.FALSE : Boolean.TRUE;
        } catch (ParseException e) {
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    public static Boolean isLoggedIn(Context context) {
        boolean zContains = false;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("PREFERENCE_KEY_PROFILE", 0);
            zContains = sharedPreferences.contains("PREFERENCE_KEY_PROFILE_PORTAL_TOKEN") ? true : sharedPreferences.contains(HKDLProfileConstants.PreferenceKey.PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN);
        } catch (Exception unused) {
        }
        return Boolean.valueOf(zContains);
    }

    public static void showGeneralApiErrorMsnManualDismiss(androidx.fragment.app.r rVar) {
        showGeneralApiErrorMsnManualDismiss(rVar, Boolean.TRUE);
    }

    public static void showWeakConnectionDialog(final androidx.fragment.app.r rVar) {
        new com.disney.wdpro.support.dialog.c.b(rVar.getResources().getString(R.string.weak_or_no_internet_connection), "", rVar).x().c(new ErrorBannerFragment.d() { // from class: com.disney.hkdlprofile.utils.HKDLProfileUtils.1
            public void onErrorBannerDismiss(String str) {
                LogInstrumentation.d(HKDLProfileWebServices.TAG, "onErrorBannerDismiss: $tag");
                if (rVar.isDestroyed()) {
                    return;
                }
                rVar.onBackPressed();
            }

            public void onErrorBannerRetry(String str) {
            }
        }).e().showAllowingStateLoss(rVar.getSupportFragmentManager(), "ERROR_BANNER_TAG");
    }

    public static void signOut(Context context, HKDLDAPICallInterface hKDLDAPICallInterface) {
        LogInstrumentation.d(TAG, "services signOut");
        try {
            context.getSharedPreferences("PREFERENCE_KEY_PROFILE", 0).edit().clear().apply();
            CookieManager.getInstance().removeAllCookie();
            String fileNameFromString = HKDLCommonResourceManager.ResourcePath.Companion.getFileNameFromString("/my-experiences/svc/");
            File file = new File(context.getFilesDir(), fileNameFromString);
            if (file.exists()) {
                file.delete();
                file.getName();
            }
            context.getSharedPreferences("kSharedPreferences", 0).edit().remove(fileNameFromString).apply();
            if (hKDLDAPICallInterface != null) {
                hKDLDAPICallInterface.onSuccess("signOut success ");
            }
        } catch (Exception unused) {
        }
    }

    public static void storeHKDLAvatarObj(HKDLAvatar hKDLAvatar, Context context) {
        EncryptedSharedPreferenceKt.saveEncryptedToSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_HKDL_AVATAR", hKDLAvatar);
    }

    public static void storeHKDLUserProfileObj(HKDLUserProfile hKDLUserProfile, Context context) {
        EncryptedSharedPreferenceKt.saveEncryptedToSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_USERPROFILE", hKDLUserProfile);
    }

    public static void storePortalToken(String str, Context context) {
        EncryptedSharedPreferenceKt.saveEncryptedToSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_PORTAL_TOKEN", str);
    }

    public static void storeProfileA2SAccessToken(Context context, String str) {
        LocalLoginTokenDataSource.INSTANCE.storeProfileA2SAccessToken(context, str);
    }

    public static String urlEncode(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public Map<String, String> getDeviceDataForLoginParamHashMap(Context context) {
        PackageInfo packageInfo;
        String str;
        String str2 = TAG;
        LogInstrumentation.d(str2, "getDeviceDataForLoginParamHashMap: ");
        HashMap map = new HashMap();
        String str3 = Build.VERSION.RELEASE;
        LogInstrumentation.d(str2, "getDeviceDataForLoginParamHashMap: xPlatformVersion " + str3);
        String str4 = "";
        if (str3.length() > 6) {
            LogInstrumentation.e(str2, "getDeviceDataForLoginParamHashMap: xPlatformVersion.length() > 11");
            str3 = "";
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo == null || (str = packageInfo.versionName) == null) {
            str = "";
        }
        String strReplaceAll = str.replace("-", "").replaceAll("[^0-9.]", "");
        if (strReplaceAll.length() > 6) {
            LogInstrumentation.e(TAG, "getDeviceDataForLoginParamHashMap: xAppVersion.length()>6");
            strReplaceAll = "";
        }
        String string = UUID.randomUUID().toString();
        if (string.length() > 255) {
            LogInstrumentation.e(TAG, "getDeviceDataForLoginParamHashMap: xPushToken.length()>255");
        } else {
            str4 = string;
        }
        map.put("X-Platform", "ANDROID");
        map.put("X-Platform-Version", str3);
        map.put("X-App-Version", strReplaceAll);
        map.put("user-agent", "DisneyRAWebView/Android");
        map.put("X-Push-Token", str4);
        map.put("X-Platform-Identifier", "ANDROID");
        LogInstrumentation.d(TAG, "getDeviceDataForLoginParamHashMap: " + map.toString());
        return map;
    }

    public static String getLocale(LocaleUtility.LocaleType localeType) {
        String lowerCase = Resources.getSystem().getConfiguration().getLocales().get(0).toString().toLowerCase();
        String str = TAG;
        LogInstrumentation.d(str, "setLanguageSetUp: " + lowerCase);
        if (lowerCase.contains("zh")) {
            if (lowerCase.contains("hant")) {
                LogInstrumentation.d(str, "getLanguageParam: /zh-hk");
                return "zh-hk";
            }
            LogInstrumentation.d(str, "getLanguageParam: /zh-cn");
            return "zh-cn";
        }
        if (lowerCase.contains("ja")) {
            LogInstrumentation.d(str, "getLanguageParam: /ja");
            return "ja";
        }
        if (lowerCase.contains("ko")) {
            LogInstrumentation.d(str, "getLanguageParam: /ko");
            return "ko";
        }
        LogInstrumentation.d(str, "getLanguageParam: empty");
        return localeType == LocaleUtility.LocaleType.LocaleTypeV2 ? "en_US" : "";
    }

    public static void showGeneralApiErrorMsnManualDismiss(final androidx.fragment.app.r rVar, final Boolean bool) {
        String str = TAG;
        LogInstrumentation.d(str, "showGeneralApiErrorMsnManualDismiss: ");
        LogInstrumentation.d(str, "showGeneralApiErrorMsnManualDismiss: including timeout");
        new com.disney.wdpro.support.dialog.c.b(rVar.getString(R.string.we_ran_into_a_problem_loading_the_information_you_requested_please_try_again_later), "ERROR_BANNER_TAG", rVar).u(com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR).z(rVar.getString(R.string.oops_something_isn_t_right)).c(new ErrorBannerFragment.d() { // from class: com.disney.hkdlprofile.utils.HKDLProfileUtils.2
            public void onErrorBannerDismiss(String str2) {
                if (!bool.booleanValue() || rVar.isDestroyed()) {
                    return;
                }
                rVar.onBackPressed();
            }

            public void onErrorBannerRetry(String str2) {
            }
        }).e().showAllowingStateLoss(rVar.getSupportFragmentManager(), "ERROR_BANNER_TAG");
    }
}
