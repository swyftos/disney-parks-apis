package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.manager.AnnualPassBlockoutManager;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BlockoutCalendarFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AnnualPassBlockoutManager> annualPassBlockoutManagerProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<List<ParkHoursHeader.Filter>> blockoutItemsProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<Time> timeProvider;

    public BlockoutCalendarFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<Time> provider6, Provider<AnnualPassBlockoutManager> provider7, Provider<List<ParkHoursHeader.Filter>> provider8) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.timeProvider = provider6;
        this.annualPassBlockoutManagerProvider = provider7;
        this.blockoutItemsProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<Time> provider6, Provider<AnnualPassBlockoutManager> provider7, Provider<List<ParkHoursHeader.Filter>> provider8) {
        return new BlockoutCalendarFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAnnualPassBlockoutManager(BlockoutCalendarFragment blockoutCalendarFragment, AnnualPassBlockoutManager annualPassBlockoutManager) {
        blockoutCalendarFragment.annualPassBlockoutManager = annualPassBlockoutManager;
    }

    public static void injectBlockoutItems(BlockoutCalendarFragment blockoutCalendarFragment, List<ParkHoursHeader.Filter> list) {
        blockoutCalendarFragment.blockoutItems = list;
    }

    public static void injectTime(BlockoutCalendarFragment blockoutCalendarFragment, Time time) {
        blockoutCalendarFragment.time = time;
    }

    public void injectMembers(BlockoutCalendarFragment blockoutCalendarFragment) {
        BaseFragment_MembersInjector.injectBus(blockoutCalendarFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(blockoutCalendarFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(blockoutCalendarFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(blockoutCalendarFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(blockoutCalendarFragment, this.navigationListenerProvider.get());
        injectTime(blockoutCalendarFragment, this.timeProvider.get());
        injectAnnualPassBlockoutManager(blockoutCalendarFragment, this.annualPassBlockoutManagerProvider.get());
        injectBlockoutItems(blockoutCalendarFragment, this.blockoutItemsProvider.get());
    }
}
