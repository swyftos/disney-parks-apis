package com.disney.wdpro.glimmer.ui.main;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.glimmer.di.GlimmerNavigationEntriesProvider;
import com.disney.wdpro.glimmer.di.GlimmerProvider;
import com.disney.wdpro.glimmer.manager.CocosJSManager;
import com.disney.wdpro.glimmer.service.GlimmerEnvironment;
import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class GlimmerMainActivity_MembersInjector implements MembersInjector {
    public static void injectAcpUtils(GlimmerMainActivity glimmerMainActivity, ACPUtils aCPUtils) {
        glimmerMainActivity.acpUtils = aCPUtils;
    }

    public static void injectAcpapiClient(GlimmerMainActivity glimmerMainActivity, ACPAPIClient aCPAPIClient) {
        glimmerMainActivity.acpapiClient = aCPAPIClient;
    }

    public static void injectActionMap(GlimmerMainActivity glimmerMainActivity, HashMap map) {
        glimmerMainActivity.actionMap = map;
    }

    public static void injectAnalyticsHelper(GlimmerMainActivity glimmerMainActivity, AnalyticsHelper analyticsHelper) {
        glimmerMainActivity.analyticsHelper = analyticsHelper;
    }

    public static void injectAuthenticationManager(GlimmerMainActivity glimmerMainActivity, AuthenticationManager authenticationManager) {
        glimmerMainActivity.authenticationManager = authenticationManager;
    }

    public static void injectCocosJSManager(GlimmerMainActivity glimmerMainActivity, CocosJSManager cocosJSManager) {
        glimmerMainActivity.cocosJSManager = cocosJSManager;
    }

    public static void injectGlimmerEnvironment(GlimmerMainActivity glimmerMainActivity, GlimmerEnvironment glimmerEnvironment) {
        glimmerMainActivity.glimmerEnvironment = glimmerEnvironment;
    }

    public static void injectGlimmerProvider(GlimmerMainActivity glimmerMainActivity, GlimmerProvider glimmerProvider) {
        glimmerMainActivity.glimmerProvider = glimmerProvider;
    }

    public static void injectGlimmerService(GlimmerMainActivity glimmerMainActivity, GlimmerService glimmerService) {
        glimmerMainActivity.glimmerService = glimmerService;
    }

    public static void injectNavigationEntriesProvider(GlimmerMainActivity glimmerMainActivity, GlimmerNavigationEntriesProvider glimmerNavigationEntriesProvider) {
        glimmerMainActivity.navigationEntriesProvider = glimmerNavigationEntriesProvider;
    }
}
