package com.disney.wdpro.support.widget;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class j implements sk0.b<Loader> {
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.analytics.t> timeTrackerProvider;

    public static void a(Loader loader, com.disney.wdpro.commons.utils.l lVar) {
        loader.glueTextUtil = lVar;
    }

    public static void b(Loader loader, com.disney.wdpro.analytics.t tVar) {
        loader.timeTracker = tVar;
    }
}
