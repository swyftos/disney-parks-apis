package com.disney.wdpro.glimmer.widget;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.glimmer.di.GlimmerNavigationEntriesProvider;
import com.disney.wdpro.glimmer.manager.CocosJSManager;
import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class GlimmerEntryView_MembersInjector implements MembersInjector {
    public static void injectAcpUtils(GlimmerEntryView glimmerEntryView, ACPUtils aCPUtils) {
        glimmerEntryView.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(GlimmerEntryView glimmerEntryView, AnalyticsHelper analyticsHelper) {
        glimmerEntryView.analyticsHelper = analyticsHelper;
    }

    public static void injectAuthenticationManager(GlimmerEntryView glimmerEntryView, AuthenticationManager authenticationManager) {
        glimmerEntryView.authenticationManager = authenticationManager;
    }

    public static void injectCocosJSManager(GlimmerEntryView glimmerEntryView, CocosJSManager cocosJSManager) {
        glimmerEntryView.cocosJSManager = cocosJSManager;
    }

    public static void injectGlimmerService(GlimmerEntryView glimmerEntryView, GlimmerService glimmerService) {
        glimmerEntryView.glimmerService = glimmerService;
    }

    public static void injectNavigationEntriesProvider(GlimmerEntryView glimmerEntryView, GlimmerNavigationEntriesProvider glimmerNavigationEntriesProvider) {
        glimmerEntryView.navigationEntriesProvider = glimmerNavigationEntriesProvider;
    }
}
