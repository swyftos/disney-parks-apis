package com.go.disney.disneycruise.app;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclFragment_MembersInjector implements MembersInjector<DclFragment> {
    public static void injectBannerHelper(DclFragment dclFragment, BannerHelper bannerHelper) {
        dclFragment.bannerHelper = bannerHelper;
    }

    public static void injectNavigationListener(DclFragment dclFragment, Navigator.NavigationListener navigationListener) {
        dclFragment.navigationListener = navigationListener;
    }

    public static void injectVoyageShipData(DclFragment dclFragment, VoyageShipData voyageShipData) {
        dclFragment.voyageShipData = voyageShipData;
    }

    public static void injectGuestData(DclFragment dclFragment, GuestData guestData) {
        dclFragment.guestData = guestData;
    }

    public static void injectAppMetricsHelper(DclFragment dclFragment, AppMetricsHelper appMetricsHelper) {
        dclFragment.appMetricsHelper = appMetricsHelper;
    }
}
