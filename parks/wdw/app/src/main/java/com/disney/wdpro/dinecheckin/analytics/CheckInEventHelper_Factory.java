package com.disney.wdpro.dinecheckin.analytics;

/* JADX INFO: loaded from: classes36.dex */
public final class CheckInEventHelper_Factory implements jm0.e<CheckInEventHelper> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;

    private CheckInEventHelper_Factory(jm0.j<com.disney.wdpro.analytics.o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static CheckInEventHelper_Factory create(jm0.j<com.disney.wdpro.analytics.o> jVar) {
        return new CheckInEventHelper_Factory(jVar);
    }

    public static CheckInEventHelper newInstance(com.disney.wdpro.analytics.o oVar) {
        return new CheckInEventHelper(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInEventHelper m1get() {
        return newInstance((com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
