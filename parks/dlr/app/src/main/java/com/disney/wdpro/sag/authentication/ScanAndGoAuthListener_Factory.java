package com.disney.wdpro.sag.authentication;

import com.disney.wdpro.sag.ScanAndGoSession;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoAuthListener_Factory implements e<ScanAndGoAuthListener> {
    private final j<ScanAndGoSession> sessionProvider;

    private ScanAndGoAuthListener_Factory(j<ScanAndGoSession> jVar) {
        this.sessionProvider = jVar;
    }

    public static ScanAndGoAuthListener_Factory create(j<ScanAndGoSession> jVar) {
        return new ScanAndGoAuthListener_Factory(jVar);
    }

    public static ScanAndGoAuthListener newInstance(ScanAndGoSession scanAndGoSession) {
        return new ScanAndGoAuthListener(scanAndGoSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoAuthListener m106get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get());
    }
}
