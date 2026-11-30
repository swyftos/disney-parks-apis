package com.go.disney.disneycruise.app;

import androidx.work.WorkManager;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.LaunchTimeMeter;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class DclBaseSplashActivity_MembersInjector implements MembersInjector<DclBaseSplashActivity> {
    public static void injectGtmConfig(DclBaseSplashActivity dclBaseSplashActivity, GtmConfig gtmConfig) {
        dclBaseSplashActivity.gtmConfig = gtmConfig;
    }

    public static void injectGpsConnectionHelper(DclBaseSplashActivity dclBaseSplashActivity, GpsConnectionHelper gpsConnectionHelper) {
        dclBaseSplashActivity.gpsConnectionHelper = gpsConnectionHelper;
    }

    public static void injectAdobeAnalyticsHelper(DclBaseSplashActivity dclBaseSplashActivity, AdobeAnalyticsHelper adobeAnalyticsHelper) {
        dclBaseSplashActivity.adobeAnalyticsHelper = adobeAnalyticsHelper;
    }

    public static void injectAppMetricsHelper(DclBaseSplashActivity dclBaseSplashActivity, AppMetricsHelper appMetricsHelper) {
        dclBaseSplashActivity.appMetricsHelper = appMetricsHelper;
    }

    public static void injectWorkManager(DclBaseSplashActivity dclBaseSplashActivity, WorkManager workManager) {
        dclBaseSplashActivity.workManager = workManager;
    }

    public static void injectLaunchTimeMeter(DclBaseSplashActivity dclBaseSplashActivity, LaunchTimeMeter launchTimeMeter) {
        dclBaseSplashActivity.launchTimeMeter = launchTimeMeter;
    }

    public static void injectNetworkConnectionHelper(DclBaseSplashActivity dclBaseSplashActivity, NetworkConnectionHelper networkConnectionHelper) {
        dclBaseSplashActivity.networkConnectionHelper = networkConnectionHelper;
    }
}
