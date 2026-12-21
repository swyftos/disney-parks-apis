package com.go.disney.disneycruise.di;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.GuestFlowAnalytics;
import com.go.disney.disneycruise.analytics.GuestFlowAnalyticsImpl;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModel;
import com.go.disney.disneycruise.util.AtHomeUrlsProvider;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class ApplicationModule {
    private final Intent appSettingsIntent;
    private final Intent appTroubleshootingQrIntent;
    private final Application application;
    private final ParkAppConfiguration applicationConfiguration;
    private final AtHomeUrlsProvider atHomeUrlsProvider;
    private final Intent connectToShipNetworkIntent;
    private final Fragment helpFragment;
    private final Intent landingPageIntent;
    private final Intent onboardIntent;
    private final Fragment privacyFragment;

    public ApplicationModule(Application application, ParkAppConfiguration parkAppConfiguration, Intent intent, AtHomeUrlsProvider atHomeUrlsProvider, Intent intent2, Fragment fragment, Fragment fragment2, Intent intent3, Intent intent4, Intent intent5) {
        this.application = application;
        this.applicationConfiguration = parkAppConfiguration;
        this.appSettingsIntent = intent;
        this.atHomeUrlsProvider = atHomeUrlsProvider;
        this.appTroubleshootingQrIntent = intent2;
        this.privacyFragment = fragment;
        this.helpFragment = fragment2;
        this.landingPageIntent = intent3;
        this.onboardIntent = intent4;
        this.connectToShipNetworkIntent = intent5;
    }

    @Provides
    public Application provideApplication() {
        return this.application;
    }

    @Provides
    public Context provideApplicationContext() {
        return this.application.getApplicationContext();
    }

    @Provides
    public ParkAppConfiguration provideApplicationConfiguration() {
        return this.applicationConfiguration;
    }

    @Provides
    public GuestFlowAnalytics provideAdobeNewRelicAnalytics() {
        return new GuestFlowAnalyticsImpl(new NewRelicAnalyticsHelper(this.applicationConfiguration));
    }

    @Provides
    @Named("AppSettingsIntent")
    public Intent provideAppSettingsIntent() {
        return this.appSettingsIntent;
    }

    @Provides
    public AtHomeUrlsProvider provideAtHomeUrlsProvider() {
        return this.atHomeUrlsProvider;
    }

    @Provides
    @Named("AppTroubleshootingQrIntent")
    public Intent provideAppTroubleshootingQrIntent() {
        return this.appTroubleshootingQrIntent;
    }

    @Provides
    @Named("LandingPageIntent")
    public Intent provideLandingPageIntent() {
        return this.landingPageIntent;
    }

    @Provides
    @Named("OnboardExperienceIntent")
    public Intent provideOnboardIntent() {
        return this.onboardIntent;
    }

    @Provides
    @Named("ShipConnectToNetworkIntent")
    public Intent provideConnectToShipNetworkIntent() {
        return this.connectToShipNetworkIntent;
    }

    @Provides
    @Named("PrivacyFragment")
    public Fragment providePrivacyFragment() {
        return this.privacyFragment;
    }

    @Provides
    @Named("HelpFragment")
    public Fragment provideHelpFragment() {
        return this.helpFragment;
    }

    @Provides
    @Named(AtHomeExploreHomeViewModel.PREF_NAV_ITEMS)
    SharedPreferences provideSharedPreferences(Context context) {
        return context.getSharedPreferences(AtHomeExploreHomeViewModel.PREF_NAV_ITEMS, 0);
    }
}
