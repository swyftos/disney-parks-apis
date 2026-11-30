package com.adobe.marketing.mobile;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.bumptech.glide.load.Key;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyAcquisition {
    protected static final String ADB_DEEPLINK_TYPE_APP_LINK = "applink";
    protected static final String ADB_LIFECYCLE_PUSH_MESSAGE_ID_KEY = "pushmessageid";
    protected static final String ADB_TRACK_INTERNAL_ADOBE_LINK = "AdobeLink";
    protected static final String ADB_TRACK_INTERNAL_PUSH_CLICK_THROUGH = "PushMessage";
    protected static final String DEEPLINK_KEY = "deeplink";
    protected static final String LOCAL_NOTIFICATION_ID_KEY = "notificationid";
    protected static volatile boolean installAcquisitionHasRun = false;
    protected static volatile boolean lifecycleHasRun = false;
    protected static volatile boolean persistedDataHasRead = false;
    private static ReferrerTimeoutTask referrerTask;
    private static Timer referrerTimer;
    private static final Object referrerTimerMutex = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    public static long secToMs(long j) {
        return j * 1000;
    }

    LegacyAcquisition() {
    }

    protected static void init() {
        Map<String, Object> mapCheckReferrerDataForLaunch;
        HashMap map = new HashMap();
        try {
            if (MobileServicesPlatform.getSharedPreferences().contains(MigrationConstants.V4.Lifecycle.INSTALL_DATE) && (mapCheckReferrerDataForLaunch = checkReferrerDataForLaunch()) != null) {
                map.putAll(mapCheckReferrerDataForLaunch);
            }
        } catch (LegacyStaticMethods.NullContextException unused) {
        }
        lifecycleHasRun = true;
        MobileServicesExtension.collectAcquisitionData(null, map);
    }

    protected static void onResumeActivity(Activity activity) {
        Activity currentActivity;
        try {
            currentActivity = LegacyStaticMethods.getCurrentActivity();
        } catch (LegacyStaticMethods.NullActivityException unused) {
            currentActivity = null;
        }
        if (currentActivity == null || activity == null || !currentActivity.getComponentName().toString().equals(activity.getComponentName().toString())) {
            return;
        }
        LegacyMessages.checkForInAppMessage(null, null, null);
    }

    protected static void start(final Map<String, Object> map) {
        LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyAcquisition.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                LegacyAcquisition.checkForAdobeClickThrough(map, map2, map3);
                try {
                    if (!LegacyAcquisition.installAcquisitionHasRun && !MobileServicesPlatform.getSharedPreferences().contains(MigrationConstants.V4.Lifecycle.INSTALL_DATE)) {
                        long jSecToMs = LegacyAcquisition.secToMs(LegacyStaticMethods.getTimeSince1970());
                        SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
                        sharedPreferencesEditor.putLong(MigrationConstants.V4.Lifecycle.INSTALL_DATE, jSecToMs);
                        sharedPreferencesEditor.commit();
                        Map mapCheckReferrerDataForInstall = LegacyAcquisition.checkReferrerDataForInstall();
                        if (mapCheckReferrerDataForInstall != null) {
                            map2.putAll(mapCheckReferrerDataForInstall);
                            map3.putAll(mapCheckReferrerDataForInstall);
                        } else {
                            LegacyMobileConfig legacyMobileConfig = LegacyMobileConfig.getInstance();
                            if (!LegacyReferrerHandler.getReferrerProcessed() && legacyMobileConfig.getReferrerTimeout() > 0) {
                                synchronized (LegacyAcquisition.referrerTimerMutex) {
                                    if (LegacyAcquisition.referrerTask == null) {
                                        try {
                                            ReferrerTimeoutTask unused = LegacyAcquisition.referrerTask = new ReferrerTimeoutTask(map2);
                                            Timer unused2 = LegacyAcquisition.referrerTimer = new Timer();
                                            LegacyAcquisition.referrerTimer.schedule(LegacyAcquisition.referrerTask, legacyMobileConfig.getReferrerTimeout());
                                        } catch (Exception e) {
                                            LegacyStaticMethods.logErrorFormat("%s - Error creating referrer timer (%s)", "Mobile Services", e.getMessage());
                                        }
                                    }
                                }
                                return;
                            }
                        }
                    }
                } catch (LegacyStaticMethods.NullContextException unused3) {
                }
                LegacyAcquisition.installAcquisitionHasRun = true;
                MobileServicesExtension.collectAcquisitionData(map2, map2);
            }
        });
    }

    protected static void onPauseActivity() {
        try {
            if (LegacyStaticMethods.getCurrentActivity().isFinishing()) {
                LegacyMessages.resetAllInAppMessages();
            }
        } catch (LegacyStaticMethods.NullActivityException unused) {
        }
    }

    protected static void onAcquisitionDataReceived(Map<String, Object> map) {
        installAcquisitionHasRun = true;
        if (referrerTimer != null) {
            synchronized (referrerTimerMutex) {
                try {
                    referrerTimer.cancel();
                    referrerTask.receiveData(map);
                } catch (Exception e) {
                    LegacyStaticMethods.logErrorFormat("%s - Error cancelling referrer timer (%s)", "Mobile Services", e.getMessage());
                }
                referrerTask = null;
            }
            return;
        }
        HashMap map2 = new HashMap(map);
        MobileServicesExtension.collectAcquisitionData(map2, map2);
    }

    protected static void processAdobeDeepLink(Uri uri) {
        Map<String, Object> adobeDeepLinkQueryParameters = getAdobeDeepLinkQueryParameters(uri, ADB_DEEPLINK_TYPE_APP_LINK);
        if (adobeDeepLinkQueryParameters == null) {
            return;
        }
        LegacyReferrerHandler.saveReferrerDataFromOtherSource(adobeDeepLinkQueryParameters);
        if (!LegacyReferrerHandler.getReferrerProcessed()) {
            LegacyReferrerHandler.saveReferrerDataFromOtherSource(adobeDeepLinkQueryParameters);
        }
        onAcquisitionDataReceived(adobeDeepLinkQueryParameters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> checkReferrerDataForInstall() {
        try {
            if (MobileServicesPlatform.getSharedPreferences().contains("ADMS_Referrer_ContextData_Json_String") || MobileServicesPlatform.getSharedPreferences().contains(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CAMPAIGN)) {
                Map<String, Object> referrerDataFromSharedPreferences = getReferrerDataFromSharedPreferences();
                LegacyReferrerHandler.triggerDeepLink(LegacyReferrerHandler.getDeepLinkFromJSON(LegacyReferrerHandler.translateV3StringResponseToJSONObject(MobileServicesPlatform.getSharedPreferences().getString("ADMS_Referrer_ContextData_Json_String", null))));
                if (referrerDataFromSharedPreferences != null && referrerDataFromSharedPreferences.size() > 0) {
                    LegacyMobileConfig.getInstance().invokeAdobeDataCallback(LegacyConfig.MobileDataEvent.MOBILE_EVENT_ACQUISITION_INSTALL, referrerDataFromSharedPreferences);
                    return referrerDataFromSharedPreferences;
                }
            } else if (LegacyMobileConfig.getInstance().mobileReferrerConfigured() && LegacyMobileConfig.getInstance().getReferrerTimeout() > 0) {
                LegacyReferrerHandler.setReferrerProcessed(false);
                LegacyMessages.block3rdPartyCallbacksQueueForReferrer();
            }
        } catch (LegacyStaticMethods.NullContextException e) {
            LegacyStaticMethods.logErrorFormat("Acquisition - Error setting install data (%s).", e.getMessage());
        }
        return null;
    }

    private static Map<String, Object> checkReferrerDataForLaunch() {
        if (persistedDataHasRead) {
            return null;
        }
        persistedDataHasRead = true;
        Map<String, Object> referrerDataFromSharedPreferences = getReferrerDataFromSharedPreferences();
        if (referrerDataFromSharedPreferences != null && referrerDataFromSharedPreferences.size() > 0) {
            LegacyMobileConfig.getInstance().invokeAdobeDataCallback(LegacyConfig.MobileDataEvent.MOBILE_EVENT_ACQUISITION_LAUNCH, referrerDataFromSharedPreferences);
        }
        return referrerDataFromSharedPreferences;
    }

    private static Map<String, Object> getReferrerDataFromSharedPreferences() {
        String string;
        HashMap<String, Object> otherReferrerFields;
        try {
            if (MobileServicesPlatform.getSharedPreferences().contains("ADMS_Referrer_ContextData_Json_String")) {
                HashMap map = new HashMap();
                String strProcessReferrerDataFromV3Server = LegacyReferrerHandler.processReferrerDataFromV3Server(MobileServicesPlatform.getSharedPreferences().getString("ADMS_Referrer_ContextData_Json_String", null));
                map.putAll(LegacyReferrerHandler.parseV3ContextDataFromResponse(strProcessReferrerDataFromV3Server));
                if (map.size() > 0) {
                    map.putAll(LegacyReferrerHandler.processV3ResponseAndReturnAdobeData(strProcessReferrerDataFromV3Server));
                    return map;
                }
                HashMap<String, Object> googleReferrerFields = LegacyReferrerHandler.parseGoogleReferrerFields(strProcessReferrerDataFromV3Server);
                if (googleReferrerFields.containsKey("a.referrer.campaign.name") && googleReferrerFields.containsKey("a.referrer.campaign.source")) {
                    map.putAll(googleReferrerFields);
                }
                if (map.size() == 0 && (otherReferrerFields = LegacyReferrerHandler.parseOtherReferrerFields(strProcessReferrerDataFromV3Server)) != null && otherReferrerFields.size() > 0) {
                    map.putAll(otherReferrerFields);
                }
                return map;
            }
            if (MobileServicesPlatform.getSharedPreferences().contains(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CAMPAIGN)) {
                String string2 = MobileServicesPlatform.getSharedPreferences().getString(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_SOURCE, null);
                String string3 = MobileServicesPlatform.getSharedPreferences().getString(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_MEDIUM, null);
                String string4 = MobileServicesPlatform.getSharedPreferences().getString(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_TERM, null);
                String string5 = MobileServicesPlatform.getSharedPreferences().getString(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CONTENT, null);
                String string6 = MobileServicesPlatform.getSharedPreferences().getString(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CAMPAIGN, null);
                String string7 = MobileServicesPlatform.getSharedPreferences().getString(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_TRACKINGCODE, null);
                if (string2 != null && string6 != null) {
                    HashMap map2 = new HashMap();
                    map2.put("a.referrer.campaign.source", string2);
                    map2.put("a.referrer.campaign.medium", string3);
                    map2.put("a.referrer.campaign.term", string4);
                    map2.put("a.referrer.campaign.content", string5);
                    map2.put("a.referrer.campaign.name", string6);
                    map2.put("a.referrer.campaign.trackingcode", string7);
                    try {
                        try {
                            SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("googleReferrerData", new JSONObject(map2));
                            if (jSONObject instanceof JSONObject) {
                                string = JSONObjectInstrumentation.toString(jSONObject);
                            } else {
                                string = jSONObject.toString();
                            }
                            sharedPreferencesEditor.putString("ADMS_Referrer_ContextData_Json_String", string);
                            sharedPreferencesEditor.commit();
                            return map2;
                        } catch (JSONException e) {
                            LegacyStaticMethods.logErrorFormat("Analytics - Error persisting referrer data (%s)", e.getMessage());
                            return map2;
                        }
                    } catch (LegacyStaticMethods.NullContextException e2) {
                        LegacyStaticMethods.logErrorFormat("Analytics - Error persisting referrer data (%s)", e2.getMessage());
                        return map2;
                    }
                }
            }
        } catch (LegacyStaticMethods.NullContextException e3) {
            LegacyStaticMethods.logErrorFormat("Acquisition - Error pulling persisted Acquisition data (%s)", e3.getMessage());
        }
        return null;
    }

    private static Map<String, Object> checkForLinkClickThrough(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        String string = map.get("deeplink") == null ? null : map.get("deeplink").toString();
        if (string == null) {
            return null;
        }
        Map<String, Object> adobeDeepLinkQueryParameters = getAdobeDeepLinkQueryParameters(Uri.parse(string), ADB_DEEPLINK_TYPE_APP_LINK);
        HashMap map2 = new HashMap();
        if (adobeDeepLinkQueryParameters != null) {
            map2.putAll(adobeDeepLinkQueryParameters);
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkForAdobeClickThrough(Map<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3) {
        if (map == null) {
            return;
        }
        Map<String, Object> mapCheckForLinkClickThrough = checkForLinkClickThrough(map);
        if (mapCheckForLinkClickThrough != null) {
            map3.putAll(mapCheckForLinkClickThrough);
        }
        String str = null;
        String string = map.get(ADB_LIFECYCLE_PUSH_MESSAGE_ID_KEY) == null ? null : map.get(ADB_LIFECYCLE_PUSH_MESSAGE_ID_KEY).toString();
        String string2 = map.get(LOCAL_NOTIFICATION_ID_KEY) == null ? null : map.get(LOCAL_NOTIFICATION_ID_KEY).toString();
        HashMap map4 = new HashMap();
        if (string != null && string.length() > 0) {
            map4.put("a.push.payloadId", string);
            str = ADB_TRACK_INTERNAL_PUSH_CLICK_THROUGH;
        } else if (string2 != null && string2.length() > 0) {
            map4.put("a.message.id", string2);
            map4.put("a.message.clicked", AdobeNotificationTrackingHelper.ACTION_OPENED);
            str = "In-App Message";
        }
        if (str == null) {
            if (mapCheckForLinkClickThrough != null) {
                map2.putAll(mapCheckForLinkClickThrough);
                return;
            }
            return;
        }
        HashMap map5 = new HashMap();
        for (Map.Entry<? extends String, ? extends Object> entry : map4.entrySet()) {
            if (entry.getValue() instanceof String) {
                map5.put(entry.getKey(), (String) entry.getValue());
            }
        }
        if (mapCheckForLinkClickThrough != null) {
            for (Map.Entry<String, Object> entry2 : mapCheckForLinkClickThrough.entrySet()) {
                if (entry2.getValue() instanceof String) {
                    map5.put(entry2.getKey(), (String) entry2.getValue());
                }
            }
        }
        MobileServicesExtension.trackInternalAction(str, map5);
        map3.putAll(map4);
    }

    private static Map<String, Object> getAdobeDeepLinkQueryParameters(Uri uri, String str) {
        String strDecode;
        String strDecode2;
        HashMap map = null;
        if (uri == null) {
            return null;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery != null && encodedQuery.length() > 0 && encodedQuery.contains("a.deeplink.id=")) {
            map = new HashMap();
            for (String str2 : encodedQuery.split("&")) {
                if (str2 != null && str2.length() > 0) {
                    String[] strArrSplit = str2.split("=", 2);
                    if (strArrSplit.length != 1 && (strArrSplit.length != 2 || !strArrSplit[1].isEmpty())) {
                        try {
                            strDecode = URLDecoder.decode(strArrSplit[0], Key.STRING_CHARSET_NAME);
                        } catch (UnsupportedEncodingException unused) {
                            strDecode = strArrSplit[0];
                        }
                        try {
                            strDecode2 = URLDecoder.decode(strArrSplit[1], Key.STRING_CHARSET_NAME);
                        } catch (UnsupportedEncodingException unused2) {
                            strDecode2 = strArrSplit[1];
                        }
                        if (strDecode.startsWith("ctx")) {
                            map.put(strDecode.substring("ctx".length()), strDecode2);
                        } else if (strDecode.startsWith("adb")) {
                            map.put("a.acquisition.custom.".concat(strDecode.substring("adb".length())), strDecode2);
                        } else {
                            map.put(strDecode, strDecode2);
                        }
                    } else {
                        LegacyStaticMethods.logWarningFormat("Deep Link - Skipping an invalid variable on the URI query (%s).", strArrSplit[0]);
                    }
                }
            }
        }
        return map;
    }

    protected static class ReferrerTimeoutTask extends TimerTask {
        Map<String, Object> contextDataToTrack;

        ReferrerTimeoutTask(Map<String, Object> map) {
            this.contextDataToTrack = map == null ? new HashMap() : new HashMap(map);
        }

        void receiveData(Map<String, Object> map) {
            if (map != null) {
                this.contextDataToTrack.putAll(map);
            }
            Map<String, Object> map2 = this.contextDataToTrack;
            MobileServicesExtension.collectAcquisitionData(map2, map2);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LegacyReferrerHandler.setReferrerProcessed(true);
            LegacyStaticMethods.logDebugFormat("%s - Referrer timeout has expired without referrer data", "Mobile Services");
            receiveData(null);
        }
    }
}
