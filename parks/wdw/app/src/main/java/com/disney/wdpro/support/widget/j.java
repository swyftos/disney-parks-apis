package com.disney.wdpro.support.widget;

/* JADX INFO: loaded from: classes12.dex */
public final class j implements im0.b<Loader> {
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.analytics.t> timeTrackerProvider;

    public static void a(Loader loader, com.disney.wdpro.commons.utils.l lVar) {
        loader.glueTextUtil = lVar;
    }

    public static void b(Loader loader, com.disney.wdpro.analytics.t tVar) {
        loader.timeTracker = tVar;
    }
}
