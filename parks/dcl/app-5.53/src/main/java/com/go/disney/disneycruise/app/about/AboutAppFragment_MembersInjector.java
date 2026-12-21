package com.go.disney.disneycruise.app.about;

import android.content.Intent;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.util.SequenceDetector;
import dagger.MembersInjector;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AboutAppFragment_MembersInjector implements MembersInjector<AboutAppFragment> {
    public static void injectAppConfiguration(AboutAppFragment aboutAppFragment, ParkAppConfiguration parkAppConfiguration) {
        aboutAppFragment.appConfiguration = parkAppConfiguration;
    }

    @Named("AppSettingsIntent")
    public static void injectAppSettingsIntent(AboutAppFragment aboutAppFragment, Intent intent) {
        aboutAppFragment.appSettingsIntent = intent;
    }

    @Named("AppTroubleshootingQrIntent")
    public static void injectAppTroubleshootingQrIntent(AboutAppFragment aboutAppFragment, Intent intent) {
        aboutAppFragment.appTroubleshootingQrIntent = intent;
    }

    public static void injectAdobeAnalyticsHelper(AboutAppFragment aboutAppFragment, AdobeAnalyticsHelper adobeAnalyticsHelper) {
        aboutAppFragment.adobeAnalyticsHelper = adobeAnalyticsHelper;
    }

    public static void injectFcmTokenData(AboutAppFragment aboutAppFragment, FcmTokenData fcmTokenData) {
        aboutAppFragment.fcmTokenData = fcmTokenData;
    }

    public static void injectSequenceDetector(AboutAppFragment aboutAppFragment, SequenceDetector sequenceDetector) {
        aboutAppFragment.sequenceDetector = sequenceDetector;
    }
}
