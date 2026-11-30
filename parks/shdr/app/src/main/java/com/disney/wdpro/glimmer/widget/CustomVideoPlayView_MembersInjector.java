package com.disney.wdpro.glimmer.widget;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class CustomVideoPlayView_MembersInjector implements MembersInjector {
    public static void injectAcpUtils(CustomVideoPlayView customVideoPlayView, ACPUtils aCPUtils) {
        customVideoPlayView.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(CustomVideoPlayView customVideoPlayView, AnalyticsHelper analyticsHelper) {
        customVideoPlayView.analyticsHelper = analyticsHelper;
    }
}
