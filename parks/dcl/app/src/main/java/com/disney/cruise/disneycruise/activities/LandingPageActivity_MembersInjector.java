package com.disney.cruise.disneycruise.activities;

import com.disney.cruise.disneycruise.viewmodels.LandingPageViewModel;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class LandingPageActivity_MembersInjector implements MembersInjector<LandingPageActivity> {
    public static void injectLandingPageViewModel(LandingPageActivity instance, LandingPageViewModel landingPageViewModel) {
        instance.landingPageViewModel = landingPageViewModel;
    }

    public static void injectProfileConfiguration(LandingPageActivity instance, ProfileConfiguration profileConfiguration) {
        instance.profileConfiguration = profileConfiguration;
    }

    public static void injectAtHomeAnalytics(LandingPageActivity instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }

    public static void injectAtHomeToOnboardDataSource(LandingPageActivity instance, AtHomeToOnboardDataSource atHomeToOnboardDataSource) {
        instance.atHomeToOnboardDataSource = atHomeToOnboardDataSource;
    }
}
