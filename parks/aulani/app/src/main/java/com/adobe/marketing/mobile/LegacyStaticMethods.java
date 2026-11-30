package com.adobe.marketing.mobile;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.bumptech.glide.load.Key;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTracker;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyStaticMethods {
    static final String ADID_DSID = "DSID_20914";
    private static final String AID_JSON_ID_KEY = "id";
    private static final String CARRIER_NAME_KEY = "a.CarrierName";
    private static final String DEVICE_NAME_KEY = "a.DeviceName";
    protected static final String LAST_KNOWN_TIMESTAMP_KEY = "ADBLastKnownTimestampKey";
    protected static final String LIBRARY_VERSION = "4.17.0-AN";
    static final String MCPNS_DPID = "20919";
    private static final String NO_ACTIVITY_MESSAGE = "Message - No Current Activity (Messages must have a reference to the current activity to work properly)";
    private static final String NO_CONTEXT_MESSAGE = "Config - No Application Context (Application context must be set prior to calling any library functions.)";
    private static final String PUSH_ID_ENABLED_ACTION_NAME = "Push";
    private static final String RESOLUTION_KEY = "a.Resolution";
    private static final String RUN_MODE_APPLICATION = "Application";
    private static final String RUN_MODE_EXTENSION = "Extension";
    private static final String RUN_MODE_KEY = "a.RunMode";
    private static boolean _debugLogging;
    private static final String[] encodedChars = {"%00", "%01", "%02", "%03", "%04", "%05", "%06", "%07", "%08", "%09", "%0A", "%0B", "%0C", "%0D", "%0E", "%0F", "%10", "%11", "%12", "%13", "%14", "%15", "%16", "%17", "%18", "%19", "%1A", "%1B", "%1C", "%1D", "%1E", "%1F", "%20", "%21", "%22", "%23", "%24", "%25", "%26", "%27", "%28", "%29", "*", "%2B", "%2C", "-", ".", "%2F", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID, AdobeNotificationTrackingHelper.ACTION_OPENED, AdobeNotificationTrackingHelper.ACTION_CLICKED, "3", "4", "5", "6", AdobeNotificationTrackingHelper.ACTION_IMPRESSION, "8", "9", "%3A", "%3B", "%3C", "%3D", "%3E", "%3F", "%40", "A", "B", CoreConstants.Wrapper.Type.CORDOVA, "D", "E", CoreConstants.Wrapper.Type.FLUTTER, ErrorCodeUtils.ERROR_CODE_G, "H", "I", "J", "K", "L", "M", CoreConstants.Wrapper.Type.NONE, "O", "P", "Q", CoreConstants.Wrapper.Type.REACT_NATIVE, "S", "T", CoreConstants.Wrapper.Type.UNITY, "V", "W", CoreConstants.Wrapper.Type.XAMARIN, "Y", "Z", "%5B", "%5C", "%5D", "%5E", "_", "%60", "a", "b", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY, "u", "v", "w", "x", "y", "z", "%7B", "%7C", "%7D", "%7E", "%7F", "%80", "%81", "%82", "%83", "%84", "%85", "%86", "%87", "%88", "%89", "%8A", "%8B", "%8C", "%8D", "%8E", "%8F", "%90", "%91", "%92", "%93", "%94", "%95", "%96", "%97", "%98", "%99", "%9A", "%9B", "%9C", "%9D", "%9E", "%9F", "%A0", "%A1", "%A2", "%A3", "%A4", "%A5", "%A6", "%A7", "%A8", "%A9", "%AA", "%AB", "%AC", "%AD", "%AE", "%AF", "%B0", "%B1", "%B2", "%B3", "%B4", "%B5", "%B6", "%B7", "%B8", "%B9", "%BA", "%BB", "%BC", "%BD", "%BE", "%BF", "%C0", "%C1", "%C2", "%C3", "%C4", "%C5", "%C6", "%C7", "%C8", "%C9", "%CA", "%CB", "%CC", "%CD", "%CE", "%CF", "%D0", "%D1", "%D2", "%D3", "%D4", "%D5", "%D6", "%D7", "%D8", "%D9", "%DA", "%DB", "%DC", "%DD", "%DE", "%DF", "%E0", "%E1", "%E2", "%E3", "%E4", "%E5", "%E6", "%E7", "%E8", "%E9", "%EA", "%EB", "%EC", "%ED", "%EE", "%EF", "%F0", "%F1", "%F2", "%F3", "%F4", "%F5", "%F6", "%F7", "%F8", "%F9", "%FA", "%FB", "%FC", "%FD", "%FE", "%FF"};
    private static final boolean[] utf8Mask = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, true, true, false, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
    private static final boolean[] contextDataMask = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
    private static LegacyConfig.ApplicationType _appType = LegacyConfig.ApplicationType.APPLICATION_TYPE_HANDHELD;
    private static boolean _isWearable = false;
    private static String appID = null;
    private static final Object _applicationIDMutex = new Object();
    private static String appName = null;
    private static final Object _applicationNameMutex = new Object();
    private static String versionName = null;
    private static final Object _applicationVersionMutex = new Object();
    private static int versionCode = -1;
    private static final Object _applicationVersionCodeMutex = new Object();
    private static HashMap<String, Object> defaultData = null;
    private static final Object _defaultDataMutex = new Object();
    private static String resolution = null;
    private static final Object _resolutionMutex = new Object();
    private static String carrier = null;
    private static final Object _carrierMutex = new Object();
    private static String operatingSystem = null;
    private static final Object _operatingSystemMutex = new Object();
    private static String timestamp = null;
    private static final Object _timestampMutex = new Object();
    private static ExecutorService mediaExecutor = null;
    private static final Object _mediaExecutorMutex = new Object();
    private static ExecutorService timedActionsExecutor = null;
    private static final Object _timedActionsExecutorMutex = new Object();
    private static ExecutorService sharedExecutor = null;
    private static final Object _sharedExecutorMutex = new Object();
    private static ExecutorService analyticsExecutor = null;
    private static final Object _analyticsExecutorMutex = new Object();
    private static ExecutorService messagesExecutor = null;
    private static final Object _messagesExecutorMutex = new Object();
    private static ExecutorService thirdPartyCallbacksExecutor = null;
    private static final Object _thirdPartyCallbacksExecutorMutex = new Object();
    private static ExecutorService messageImageCachingExecutor = null;
    private static final Object _messageImageCachingExecutorMutex = new Object();
    private static ExecutorService audienceExecutor = null;
    private static final Object _audienceExecutorMutex = new Object();
    private static ExecutorService piiExecutor = null;
    private static final Object _piiExecutorMutex = new Object();
    static final Map<String, String> _contextDataKeyWhiteList = new HashMap(CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS);
    static int _contextDataKeyWhiteListCount = 0;
    private static Context sharedContext = null;
    private static WeakReference<Activity> _activity = null;
    private static final Object _currentActivityMutex = new Object();
    private static final char[] BYTE_TO_HEX = "000102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F202122232425262728292A2B2C2D2E2F303132333435363738393A3B3C3D3E3F404142434445464748494A4B4C4D4E4F505152535455565758595A5B5C5D5E5F606162636465666768696A6B6C6D6E6F707172737475767778797A7B7C7D7E7F808182838485868788898A8B8C8D8E8F909192939495969798999A9B9C9D9E9FA0A1A2A3A4A5A6A7A8A9AAABACADAEAFB0B1B2B3B4B5B6B7B8B9BABBBCBDBEBFC0C1C2C3C4C5C6C7C8C9CACBCCCDCECFD0D1D2D3D4D5D6D7D8D9DADBDCDDDEDFE0E1E2E3E4E5E6E7E8E9EAEBECEDEEEFF0F1F2F3F4F5F6F7F8F9FAFBFCFDFEFF".toCharArray();
    private static final char[] hexArray = "0123456789abcdef".toCharArray();
    private static String userAgent = null;
    private static final Object _userAgentMutex = new Object();

    LegacyStaticMethods() {
    }

    protected static class NullContextException extends Exception {
        protected NullContextException(String str) {
            super(str);
        }
    }

    protected static class NullActivityException extends Exception {
        protected NullActivityException(String str) {
            super(str);
        }
    }

    protected static String getApplicationID() {
        String str;
        synchronized (_applicationIDMutex) {
            if (appID == null) {
                appID = (getApplicationName() != null ? getApplicationName() : "") + ((getApplicationVersion() == null || getApplicationVersion().length() <= 0) ? "" : " " + getApplicationVersion() + " ") + (getApplicationVersionCode() != 0 ? String.format(Locale.US, "(%d)", Integer.valueOf(getApplicationVersionCode())) : "");
                try {
                    SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
                    sharedPreferencesEditor.putString(MigrationConstants.V4.Lifecycle.APPLICATION_ID, appID);
                    sharedPreferencesEditor.commit();
                } catch (NullContextException e) {
                    logWarningFormat("Config - Unable to set Application ID in preferences (%s)", e.getLocalizedMessage());
                }
                str = appID;
            } else {
                str = appID;
            }
            throw th;
        }
        return str;
    }

    private static String getApplicationName() {
        String str;
        synchronized (_applicationNameMutex) {
            if (appName == null) {
                appName = "";
                try {
                    PackageManager packageManager = getSharedContext().getPackageManager();
                    if (packageManager != null) {
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(getSharedContext().getPackageName(), 0);
                        if (applicationInfo != null) {
                            appName = packageManager.getApplicationLabel(applicationInfo) != null ? (String) packageManager.getApplicationLabel(applicationInfo) : "";
                        } else {
                            logWarningFormat("Analytics - ApplicationInfo was null", new Object[0]);
                            appName = "";
                        }
                    } else {
                        logWarningFormat("Analytics - PackageManager was null", new Object[0]);
                        appName = "";
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    logWarningFormat("Analytics - PackageManager couldn't find application name (%s)", e.toString());
                    appName = "";
                } catch (NullContextException e2) {
                    logErrorFormat("Config - Unable to get package to pull application name. (%s)", e2.getMessage());
                    appName = "";
                }
                str = appName;
            } else {
                str = appName;
            }
            throw th;
        }
        return str;
    }

    protected static String getApplicationVersion() {
        String str;
        synchronized (_applicationVersionMutex) {
            if (versionName == null) {
                versionName = "";
                try {
                    try {
                        PackageManager packageManager = getSharedContext().getPackageManager();
                        if (packageManager != null) {
                            PackageInfo packageInfo = packageManager.getPackageInfo(getSharedContext().getPackageName(), 0);
                            if (packageInfo != null) {
                                versionName = packageInfo.versionName != null ? packageInfo.versionName : "";
                            } else {
                                logWarningFormat("Analytics - PackageInfo was null", new Object[0]);
                                versionName = "";
                            }
                        } else {
                            logWarningFormat("Analytics - PackageManager was null", new Object[0]);
                            versionName = "";
                        }
                    } catch (NullContextException e) {
                        logErrorFormat("Config - Unable to get package to pull application version. (%s)", e.getMessage());
                        versionName = "";
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    logWarningFormat("Analytics - PackageManager couldn't find application version (%s)", e2.toString());
                    versionName = "";
                }
                str = versionName;
            } else {
                str = versionName;
            }
            throw th;
        }
        return str;
    }

    protected static int getApplicationVersionCode() {
        int i;
        synchronized (_applicationVersionCodeMutex) {
            if (versionCode == -1) {
                try {
                    PackageManager packageManager = getSharedContext().getPackageManager();
                    if (packageManager != null) {
                        PackageInfo packageInfo = packageManager.getPackageInfo(getSharedContext().getPackageName(), 0);
                        if (packageInfo != null) {
                            versionCode = packageInfo.versionCode > 0 ? packageInfo.versionCode : 0;
                        } else {
                            logWarningFormat("Analytics - PackageInfo was null", new Object[0]);
                            versionCode = 0;
                        }
                    } else {
                        logWarningFormat("Analytics - PackageManager was null", new Object[0]);
                        versionCode = 0;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    logWarningFormat("Analytics - PackageManager couldn't find application version code (%s)", e.toString());
                    versionCode = 0;
                } catch (NullContextException e2) {
                    logErrorFormat("Config - Unable to get package to pull application version code. (%s)", e2.getMessage());
                    versionCode = 0;
                }
                i = versionCode;
            } else {
                i = versionCode;
            }
            throw th;
        }
        return i;
    }

    protected static HashMap<String, Object> getDefaultData() {
        HashMap<String, Object> map;
        synchronized (_defaultDataMutex) {
            if (defaultData == null) {
                HashMap<String, Object> map2 = new HashMap<>();
                defaultData = map2;
                map2.put("a.DeviceName", Build.MODEL);
                defaultData.put("a.Resolution", getResolution());
                defaultData.put(AnalyticsConstants.ContextDataKeys.OPERATING_SYSTEM, getOperatingSystem());
                defaultData.put("a.CarrierName", getCarrier());
                defaultData.put(AnalyticsConstants.ContextDataKeys.APPLICATION_IDENTIFIER, getApplicationID());
                defaultData.put("a.RunMode", isWearableApp() ? RUN_MODE_EXTENSION : RUN_MODE_APPLICATION);
            }
            map = defaultData;
        }
        return map;
    }

    protected static String getResolution() {
        String str;
        synchronized (_resolutionMutex) {
            if (resolution == null) {
                try {
                    DisplayMetrics displayMetrics = getSharedContext().getResources().getDisplayMetrics();
                    resolution = displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
                } catch (NullContextException e) {
                    logErrorFormat("Config - Error getting device resolution. (%s)", e.getMessage());
                }
                str = resolution;
            } else {
                str = resolution;
            }
            throw th;
        }
        return str;
    }

    protected static String getCarrier() {
        String str;
        synchronized (_carrierMutex) {
            if (carrier == null) {
                try {
                    carrier = ((TelephonyManager) getSharedContext().getSystemService("phone")).getNetworkOperatorName();
                } catch (NullContextException e) {
                    logErrorFormat("Config - Error getting device carrier. (%s)", e.getMessage());
                }
                str = carrier;
            } else {
                str = carrier;
            }
            throw th;
        }
        return str;
    }

    protected static String getOperatingSystem() {
        String str;
        synchronized (_operatingSystemMutex) {
            if (operatingSystem == null) {
                operatingSystem = "Android " + getAndroidVersion();
                try {
                    SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
                    sharedPreferencesEditor.putString(MigrationConstants.V4.Lifecycle.OS, operatingSystem);
                    sharedPreferencesEditor.commit();
                } catch (NullContextException e) {
                    logWarningFormat("Config - Unable to set OS version in preferences (%s)", e.getLocalizedMessage());
                }
                str = operatingSystem;
            } else {
                str = operatingSystem;
            }
            throw th;
        }
        return str;
    }

    protected static String getTimestampString() {
        String str;
        synchronized (_timestampMutex) {
            if (timestamp == null) {
                Date date = new Date();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                timestamp = "00/00/0000 00:00:00 0 " + ((calendar.getTimeZone().getOffset(1, calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(7), (((((calendar.get(11) * 60) + calendar.get(12)) * 60) + calendar.get(13)) * 1000) + calendar.get(14)) / OneIDTracker.CONTEXT_TIMEOUT_MILLI_SEC) * (-1));
            }
            str = timestamp;
        }
        return str;
    }

    protected static File getCacheDirectory() {
        try {
            return getSharedContext().getCacheDir();
        } catch (NullContextException e) {
            logErrorFormat("Config - Error getting cache directory. (%s)", e.getMessage());
            return null;
        }
    }

    protected static ExecutorService getMediaExecutor() {
        ExecutorService executorService;
        synchronized (_mediaExecutorMutex) {
            if (mediaExecutor == null) {
                mediaExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = mediaExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getTimedActionsExecutor() {
        ExecutorService executorService;
        synchronized (_timedActionsExecutorMutex) {
            if (timedActionsExecutor == null) {
                timedActionsExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = timedActionsExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getSharedExecutor() {
        ExecutorService executorService;
        synchronized (_sharedExecutorMutex) {
            if (sharedExecutor == null) {
                sharedExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = sharedExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getAnalyticsExecutor() {
        ExecutorService executorService;
        synchronized (_analyticsExecutorMutex) {
            if (analyticsExecutor == null) {
                analyticsExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = analyticsExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getMessagesExecutor() {
        ExecutorService executorService;
        synchronized (_messagesExecutorMutex) {
            if (messagesExecutor == null) {
                messagesExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = messagesExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getThirdPartyCallbacksExecutor() {
        ExecutorService executorService;
        synchronized (_thirdPartyCallbacksExecutorMutex) {
            if (thirdPartyCallbacksExecutor == null) {
                thirdPartyCallbacksExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = thirdPartyCallbacksExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getMessageImageCachingExecutor() {
        ExecutorService executorService;
        synchronized (_messageImageCachingExecutorMutex) {
            if (messageImageCachingExecutor == null) {
                messageImageCachingExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = messageImageCachingExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getAudienceExecutor() {
        ExecutorService executorService;
        synchronized (_audienceExecutorMutex) {
            if (audienceExecutor == null) {
                audienceExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = audienceExecutor;
        }
        return executorService;
    }

    protected static ExecutorService getPIIExecutor() {
        ExecutorService executorService;
        synchronized (_piiExecutorMutex) {
            if (piiExecutor == null) {
                piiExecutor = Executors.newSingleThreadExecutor();
            }
            executorService = piiExecutor;
        }
        return executorService;
    }

    protected static void setDebugLogging(boolean z) {
        _debugLogging = z;
    }

    protected static boolean getDebugLogging() {
        return _debugLogging;
    }

    protected static void setApplicationType(LegacyConfig.ApplicationType applicationType) {
        _appType = applicationType;
        _isWearable = applicationType == LegacyConfig.ApplicationType.APPLICATION_TYPE_WEARABLE;
    }

    protected static LegacyConfig.ApplicationType getApplicationType() {
        return _appType;
    }

    protected static boolean isWearableApp() {
        return _isWearable;
    }

    protected static void serializeToQueryString(Map<String, Object> map, StringBuilder sb) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strURLEncode = URLEncode(entry.getKey());
            if (strURLEncode != null) {
                Object value = entry.getValue();
                if (value instanceof LegacyContextData) {
                    LegacyContextData legacyContextData = (LegacyContextData) value;
                    if (legacyContextData.value != null) {
                        serializeKeyValuePair(strURLEncode, legacyContextData.value, sb);
                    }
                    if (legacyContextData.contextData != null && legacyContextData.contextData.size() > 0) {
                        sb.append("&");
                        sb.append(strURLEncode);
                        sb.append(".");
                        serializeToQueryString(legacyContextData.contextData, sb);
                        sb.append("&.");
                        sb.append(strURLEncode);
                    }
                } else {
                    serializeKeyValuePair(strURLEncode, value, sb);
                }
            }
        }
    }

    private static void serializeKeyValuePair(String str, Object obj, StringBuilder sb) {
        if (str == null || obj == null || (obj instanceof LegacyContextData) || str.length() <= 0) {
            return;
        }
        if (!(obj instanceof String) || ((String) obj).length() > 0) {
            sb.append("&");
            sb.append(str);
            sb.append("=");
            if (obj instanceof List) {
                sb.append(URLEncode(join((List) obj, ",")));
            } else {
                sb.append(URLEncode(obj.toString()));
            }
        }
    }

    protected static String join(Iterable<?> iterable, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (!it.hasNext()) {
                break;
            }
            sb.append(str);
        }
        return sb.toString();
    }

    protected static String URLEncode(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
            int length = bytes.length;
            int i = 0;
            while (i < length && utf8Mask[bytes[i] & 255]) {
                i++;
            }
            if (i == length) {
                return str;
            }
            StringBuilder sb = new StringBuilder(bytes.length << 1);
            if (i > 0) {
                sb.append(new String(bytes, 0, i, Key.STRING_CHARSET_NAME));
            }
            while (i < length) {
                sb.append(encodedChars[bytes[i] & 255]);
                i++;
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            logWarningFormat("UnsupportedEncodingException : " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    protected static void logErrorFormat(String str, Object... objArr) {
        MobileServicesPlatform.error("Adobe Mobile Services", "ADBMobile Error : " + str, objArr);
    }

    protected static void logWarningFormat(String str, Object... objArr) {
        MobileServicesPlatform.warning("Adobe Mobile Services", "ADBMobile Warning : " + str, objArr);
    }

    protected static void logDebugFormat(String str, Object... objArr) {
        MobileServicesPlatform.debug("Adobe Mobile Services", "ADBMobile Debug : " + str, objArr);
    }

    protected static LegacyContextData translateLegacyContextData(Map<String, Object> map) {
        LegacyContextData legacyContextData = new LegacyContextData();
        for (Map.Entry<String, Object> entry : cleanContextDataDictionary(map).entrySet()) {
            String key = entry.getKey();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                int iIndexOf = key.indexOf(46, i);
                if (iIndexOf >= 0) {
                    arrayList.add(key.substring(i, iIndexOf));
                    i = iIndexOf + 1;
                }
            }
            arrayList.add(key.substring(i, key.length()));
            addValueToHashMap(entry.getValue(), legacyContextData, arrayList, 0);
        }
        return legacyContextData;
    }

    protected static Map<String, Object> cleanContextDataDictionary(Map<String, Object> map) {
        if (map == null) {
            return new HashMap();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strCleanLegacyContextDataKey = cleanLegacyContextDataKey(entry.getKey());
            if (strCleanLegacyContextDataKey != null) {
                map2.put(strCleanLegacyContextDataKey, entry.getValue());
            }
        }
        return map2;
    }

    protected static String cleanLegacyContextDataKey(String str) {
        if (str == null) {
            return null;
        }
        Map<String, String> map = _contextDataKeyWhiteList;
        synchronized (map) {
            String str2 = map.get(str);
            if (str2 != null) {
                return str2;
            }
            try {
                byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
                byte[] bArr = new byte[bytes.length];
                int i = 0;
                byte b = 0;
                for (byte b2 : bytes) {
                    if ((b2 != 46 || b != 46) && contextDataMask[b2 & 255]) {
                        bArr[i] = b2;
                        i++;
                        b = b2;
                    }
                }
                if (i == 0) {
                    return null;
                }
                int i2 = bArr[0] == 46 ? 1 : 0;
                int i3 = (i - (bArr[i + (-1)] == 46 ? 1 : 0)) - i2;
                if (i3 <= 0) {
                    return null;
                }
                String str3 = new String(bArr, i2, i3, Key.STRING_CHARSET_NAME);
                Map<String, String> map2 = _contextDataKeyWhiteList;
                synchronized (map2) {
                    if (_contextDataKeyWhiteListCount > 250) {
                        map2.clear();
                        _contextDataKeyWhiteListCount = 0;
                    }
                    map2.put(str, str3);
                    _contextDataKeyWhiteListCount++;
                }
                return str3;
            } catch (UnsupportedEncodingException e) {
                logErrorFormat("Analytics - Unable to clean context data key (%s)", e.getLocalizedMessage());
                return null;
            }
        }
    }

    private static void addValueToHashMap(Object obj, LegacyContextData legacyContextData, List<String> list, int i) {
        if (legacyContextData == null || list == null) {
            return;
        }
        int size = list.size();
        String str = i < size ? list.get(i) : null;
        if (str == null) {
            return;
        }
        LegacyContextData legacyContextData2 = new LegacyContextData();
        if (legacyContextData.containsKey(str)) {
            legacyContextData2 = legacyContextData.get(str);
        }
        if (size - 1 == i) {
            legacyContextData2.value = obj;
            legacyContextData.put(str, legacyContextData2);
        } else {
            legacyContextData.put(str, legacyContextData2);
            addValueToHashMap(obj, legacyContextData2, list, i + 1);
        }
    }

    protected static long getTimeSince1970() {
        return System.currentTimeMillis() / 1000;
    }

    protected static String getDefaultAcceptLanguage() {
        Configuration configuration;
        Locale locale;
        try {
            Resources resources = getSharedContext().getResources();
            if (resources == null || (configuration = resources.getConfiguration()) == null || (locale = configuration.locale) == null) {
                return null;
            }
            return locale.toString().replace('_', '-');
        } catch (NullContextException e) {
            logErrorFormat("Config - Error getting application resources for default accepted language. (%s)", e.getMessage());
            return null;
        }
    }

    private static String getAndroidVersion() {
        return Build.VERSION.RELEASE;
    }

    protected static Context getSharedContext() throws NullContextException {
        Context context = sharedContext;
        if (context != null) {
            return context;
        }
        throw new NullContextException(NO_CONTEXT_MESSAGE);
    }

    protected static void setSharedContext(Context context) {
        if (context != null) {
            if (context instanceof Activity) {
                sharedContext = context.getApplicationContext();
            } else {
                sharedContext = context;
            }
        }
    }

    protected static HashMap<String, Object> mapFromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap<String, Object> map = new HashMap<>();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, jSONObject.getString(next));
            } catch (JSONException e) {
                logWarningFormat("Problem parsing json data (%s)", e.getLocalizedMessage());
            }
        }
        return map;
    }

    static JSONObject mapToJson(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List) {
                try {
                    jSONObject.put(key, listToJson((List) value));
                } catch (JSONException unused) {
                }
            } else if (value instanceof Map) {
                jSONObject.put(key, mapToJson((Map) value));
            } else {
                jSONObject.put(key, value);
            }
        }
        return jSONObject;
    }

    static JSONArray listToJson(List<Object> list) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof List) {
                jSONArray.put(listToJson((List) obj));
            } else if (obj instanceof Map) {
                jSONArray.put(mapToJson((Map) obj));
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    protected static void setCurrentActivity(Activity activity) {
        synchronized (_currentActivityMutex) {
            _activity = new WeakReference<>(activity);
        }
    }

    protected static Activity getCurrentActivity() throws NullActivityException {
        Activity currentActivity = MobileServicesPlatform.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity;
        }
        throw new NullActivityException(NO_ACTIVITY_MESSAGE);
    }

    protected static String expandTokens(String str, Map<String, String> map) {
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                str = str.replace(entry.getKey(), entry.getValue());
            }
            return str;
        } catch (Exception e) {
            logDebugFormat("Unable to expand tokens (%s)", e.toString());
            return str;
        }
    }

    protected static int getCurrentOrientation() {
        try {
            return getCurrentActivity().getResources().getConfiguration().orientation;
        } catch (NullActivityException unused) {
            return -1;
        }
    }

    protected static String getHexString(String str) {
        if (str != null && str.length() > 0) {
            try {
                byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
                int length = bytes.length;
                char[] cArr = new char[length << 1];
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i + 1;
                    int i4 = (bytes[i] & 255) << 1;
                    char[] cArr2 = BYTE_TO_HEX;
                    cArr[i2] = cArr2[i4];
                    i2 += 2;
                    cArr[i2 + 1] = cArr2[i4 + 1];
                    i = i3;
                }
                return new String(cArr);
            } catch (UnsupportedEncodingException e) {
                logDebugFormat("Failed to get hex from string (%s)", e.getMessage());
            }
        }
        return null;
    }

    protected static String hexToString(String str) {
        if (str != null && str.length() > 0 && str.length() % 2 == 0) {
            int length = str.length();
            byte[] bArr = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
            }
            try {
                return new String(bArr, Key.STRING_CHARSET_NAME);
            } catch (UnsupportedEncodingException e) {
                logDebugFormat("Failed to get string from hex (%s)", e.getMessage());
            }
        }
        return null;
    }

    protected static String appendLegacyContextData(Map<String, Object> map, String str) {
        String strGroup;
        if (str != null && map != null && map.size() != 0) {
            Matcher matcher = Pattern.compile(".*(&c\\.(.*)&\\.c).*").matcher(str);
            if (matcher.matches() && (strGroup = matcher.group(2)) != null) {
                HashMap map2 = new HashMap(64);
                ArrayList arrayList = new ArrayList(16);
                for (String str2 : strGroup.split("&")) {
                    if (str2.endsWith(".") && !str2.contains("=")) {
                        arrayList.add(str2);
                    } else if (str2.startsWith(".")) {
                        if (arrayList.size() > 0) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                    } else {
                        String[] strArrSplit = str2.split("=");
                        if (strArrSplit.length == 2) {
                            try {
                                map2.put(contextDataStringPath(arrayList, strArrSplit[0]), URLDecoder.decode(strArrSplit[1], Key.STRING_CHARSET_NAME));
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
                map2.putAll(map);
                StringBuilder sb = new StringBuilder(str.substring(0, matcher.start(1)));
                HashMap map3 = new HashMap();
                map3.put(AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, translateLegacyContextData(map2));
                serializeToQueryString(map3, sb);
                sb.append(str.substring(matcher.end(1)));
                return sb.toString();
            }
        }
        return str;
    }

    protected static String contextDataStringPath(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        sb.append(str);
        return sb.toString();
    }

    private static Locale getDeviceLocale() {
        try {
            Resources resources = getSharedContext().getResources();
            if (resources == null) {
                return Locale.US;
            }
            Configuration configuration = resources.getConfiguration();
            if (configuration == null) {
                return Locale.US;
            }
            return configuration.locale != null ? configuration.locale : Locale.US;
        } catch (NullContextException e) {
            logErrorFormat("Config - Error getting application resources for device locale. (%s)", e.getMessage());
            return Locale.US;
        }
    }

    protected static String getIso8601Date() {
        return getIso8601Date(new Date());
    }

    protected static String getIso8601Date(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZZZ", getDeviceLocale());
        if (date == null) {
            date = new Date();
        }
        return simpleDateFormat.format(date);
    }

    static String getSha1HashedString(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
                messageDigest.update(bytes, 0, bytes.length);
                byte[] bArrDigest = messageDigest.digest();
                char[] cArr = new char[bArrDigest.length * 2];
                for (int i = 0; i < bArrDigest.length; i++) {
                    byte b = bArrDigest[i];
                    int i2 = i * 2;
                    char[] cArr2 = hexArray;
                    cArr[i2] = cArr2[(b & 255) >>> 4];
                    cArr[i2 + 1] = cArr2[b & 15];
                }
                return new String(cArr);
            } catch (UnsupportedEncodingException e) {
                logDebugFormat("ADBMobile - error while attempting to encode a string (%s)", e);
            } catch (NoSuchAlgorithmException e2) {
                logDebugFormat("ADBMobile - error while attempting to encode a string (%s)", e2);
            }
        }
        return null;
    }

    protected static String getDefaultUserAgent() {
        String str;
        synchronized (_userAgentMutex) {
            if (userAgent == null) {
                userAgent = "Mozilla/5.0 (Linux; U; Android " + getAndroidVersion() + "; " + getDefaultAcceptLanguage() + "; " + Build.MODEL + " Build/" + Build.ID + ")";
            }
            str = userAgent;
        }
        return str;
    }

    static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    protected static void reset() {
        appID = null;
        appName = null;
        synchronized (_defaultDataMutex) {
            defaultData = null;
        }
        resolution = null;
        versionCode = -1;
        versionName = null;
        carrier = null;
        operatingSystem = null;
        sharedContext = null;
        _activity = null;
        _contextDataKeyWhiteList.clear();
        _contextDataKeyWhiteListCount = 0;
        _appType = LegacyConfig.ApplicationType.APPLICATION_TYPE_HANDHELD;
        _isWearable = false;
    }
}
