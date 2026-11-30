package com.adobe.marketing.mobile;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyConfig {
    protected static final String ADB_MESSAGE_DEEPLINK_KEY = "adb_deeplink";

    protected interface AdobeDataCallback {
        void call(MobileDataEvent mobileDataEvent, Map<String, Object> map);
    }

    protected interface ConfigCallback<T> {
        void call(T t);
    }

    LegacyConfig() {
    }

    protected enum ApplicationType {
        APPLICATION_TYPE_HANDHELD(0),
        APPLICATION_TYPE_WEARABLE(1);

        private final int value;

        ApplicationType(int i) {
            this.value = i;
        }

        protected int getValue() {
            return this.value;
        }
    }

    protected enum MobileDataEvent {
        MOBILE_EVENT_LIFECYCLE(0),
        MOBILE_EVENT_ACQUISITION_INSTALL(1),
        MOBILE_EVENT_ACQUISITION_LAUNCH(2);

        private final int value;

        MobileDataEvent(int i) {
            this.value = i;
        }

        protected int getValue() {
            return this.value;
        }
    }

    protected static void setContext(Context context) {
        setContext(context, ApplicationType.APPLICATION_TYPE_HANDHELD);
    }

    protected static void setContext(Context context, ApplicationType applicationType) {
        LegacyStaticMethods.setSharedContext(context);
        setApplicationType(applicationType);
    }

    protected static String getVersion() {
        return "4.17.0-AN";
    }

    protected static ApplicationType getApplicationType() {
        return LegacyStaticMethods.getApplicationType();
    }

    protected static void setApplicationType(ApplicationType applicationType) {
        LegacyStaticMethods.setApplicationType(applicationType);
    }

    protected static Boolean getDebugLogging() {
        return Boolean.valueOf(LegacyStaticMethods.getDebugLogging());
    }

    protected static void setDebugLogging(Boolean bool) {
        LegacyStaticMethods.setDebugLogging(bool.booleanValue());
    }

    protected static void pauseCollectingLifecycleData() {
        if (LegacyStaticMethods.isWearableApp()) {
            LegacyStaticMethods.logWarningFormat("Analytics - Method pauseCollectingLifecycleData is not available for Wearable", new Object[0]);
        } else {
            LegacyMessageAlert.clearCurrentDialog();
            LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyConfig.1
                @Override // java.lang.Runnable
                public void run() {
                    LegacyAcquisition.onPauseActivity();
                }
            });
        }
    }

    protected static void collectPII(Map<String, Object> map) {
        LegacyMessages.checkForPIIRequests(map);
    }

    protected static void trackAdobeDeepLink(final Uri uri) {
        if (LegacyStaticMethods.isWearableApp()) {
            LegacyStaticMethods.logWarningFormat("Analytics - Method trackAdobeDeepLink is not available for Wearable", new Object[0]);
        } else {
            LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyConfig.2
                @Override // java.lang.Runnable
                public void run() {
                    LegacyAcquisition.processAdobeDeepLink(uri);
                }
            });
        }
    }

    protected static void overrideConfigStream(InputStream inputStream) {
        LegacyMobileConfig.setUserDefinedConfigPath(inputStream);
    }

    protected static void registerAdobeDataCallback(final AdobeDataCallback adobeDataCallback) {
        LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyConfig.3
            @Override // java.lang.Runnable
            public void run() {
                LegacyMobileConfig.getInstance().setAdobeDataCallback(adobeDataCallback);
            }
        });
    }
}
