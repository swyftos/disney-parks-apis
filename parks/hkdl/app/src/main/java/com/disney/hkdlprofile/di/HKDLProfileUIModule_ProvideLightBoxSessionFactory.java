package com.disney.hkdlprofile.di;

import com.disney.hkdlprofile.lightbox.LightBoxSession;
import com.disney.wdpro.commons.monitor.v;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvideLightBoxSessionFactory implements e<LightBoxSession> {
    private final HKDLProfileUIModule module;
    private final j<v> reachabilityMonitorProvider;

    private HKDLProfileUIModule_ProvideLightBoxSessionFactory(HKDLProfileUIModule hKDLProfileUIModule, j<v> jVar) {
        this.module = hKDLProfileUIModule;
        this.reachabilityMonitorProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvideLightBoxSessionFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<v> jVar) {
        return new HKDLProfileUIModule_ProvideLightBoxSessionFactory(hKDLProfileUIModule, jVar);
    }

    public static LightBoxSession provideLightBoxSession(HKDLProfileUIModule hKDLProfileUIModule, v vVar) {
        return (LightBoxSession) i.e(hKDLProfileUIModule.provideLightBoxSession(vVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LightBoxSession m30get() {
        return provideLightBoxSession(this.module, (v) this.reachabilityMonitorProvider.get());
    }
}
