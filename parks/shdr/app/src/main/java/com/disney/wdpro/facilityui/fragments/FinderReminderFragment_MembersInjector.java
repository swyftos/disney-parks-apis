package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderReminderFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<FinderReminderCallManager> finderReminderCallManagerProvider;
    private final Provider<Time> timeProvider;

    public FinderReminderFragment_MembersInjector(Provider<ACPUtils> provider, Provider<Time> provider2, Provider<FinderReminderCallManager> provider3, Provider<StickyEventBus> provider4, Provider<AnalyticsHelper> provider5) {
        this.acpUtilsProvider = provider;
        this.timeProvider = provider2;
        this.finderReminderCallManagerProvider = provider3;
        this.busProvider = provider4;
        this.analyticsHelperProvider = provider5;
    }

    public static MembersInjector create(Provider<ACPUtils> provider, Provider<Time> provider2, Provider<FinderReminderCallManager> provider3, Provider<StickyEventBus> provider4, Provider<AnalyticsHelper> provider5) {
        return new FinderReminderFragment_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectAcpUtils(FinderReminderFragment finderReminderFragment, ACPUtils aCPUtils) {
        finderReminderFragment.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(FinderReminderFragment finderReminderFragment, AnalyticsHelper analyticsHelper) {
        finderReminderFragment.analyticsHelper = analyticsHelper;
    }

    public static void injectBus(FinderReminderFragment finderReminderFragment, StickyEventBus stickyEventBus) {
        finderReminderFragment.bus = stickyEventBus;
    }

    public static void injectFinderReminderCallManager(FinderReminderFragment finderReminderFragment, FinderReminderCallManager finderReminderCallManager) {
        finderReminderFragment.finderReminderCallManager = finderReminderCallManager;
    }

    public static void injectTime(FinderReminderFragment finderReminderFragment, Time time) {
        finderReminderFragment.time = time;
    }

    public void injectMembers(FinderReminderFragment finderReminderFragment) {
        injectAcpUtils(finderReminderFragment, this.acpUtilsProvider.get());
        injectTime(finderReminderFragment, this.timeProvider.get());
        injectFinderReminderCallManager(finderReminderFragment, this.finderReminderCallManagerProvider.get());
        injectBus(finderReminderFragment, this.busProvider.get());
        injectAnalyticsHelper(finderReminderFragment, this.analyticsHelperProvider.get());
    }
}
