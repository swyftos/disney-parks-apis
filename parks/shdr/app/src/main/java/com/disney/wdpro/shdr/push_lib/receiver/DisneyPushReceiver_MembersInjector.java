package com.disney.wdpro.shdr.push_lib.receiver;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DisneyPushReceiver_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public DisneyPushReceiver_MembersInjector(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    public static MembersInjector create(Provider<AnalyticsHelper> provider) {
        return new DisneyPushReceiver_MembersInjector(provider);
    }

    public static void injectAnalyticsHelper(DisneyPushReceiver disneyPushReceiver, AnalyticsHelper analyticsHelper) {
        disneyPushReceiver.analyticsHelper = analyticsHelper;
    }

    public void injectMembers(DisneyPushReceiver disneyPushReceiver) {
        injectAnalyticsHelper(disneyPushReceiver, this.analyticsHelperProvider.get());
    }
}
