package com.disney.wdpro.sag.util.crash_helper;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoCrashHelper_Factory implements e<ScanAndGoCrashHelper> {
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<ScanAndGoFeatureToggles> featureTogglesProvider;
    private final j<ScanAndGoSession> sessionProvider;

    private ScanAndGoCrashHelper_Factory(j<o> jVar, j<Context> jVar2, j<ScanAndGoSession> jVar3, j<ScanAndGoFeatureToggles> jVar4) {
        this.crashHelperProvider = jVar;
        this.contextProvider = jVar2;
        this.sessionProvider = jVar3;
        this.featureTogglesProvider = jVar4;
    }

    public static ScanAndGoCrashHelper_Factory create(j<o> jVar, j<Context> jVar2, j<ScanAndGoSession> jVar3, j<ScanAndGoFeatureToggles> jVar4) {
        return new ScanAndGoCrashHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ScanAndGoCrashHelper newInstance(o oVar, Context context, ScanAndGoSession scanAndGoSession, ScanAndGoFeatureToggles scanAndGoFeatureToggles) {
        return new ScanAndGoCrashHelper(oVar, context, scanAndGoSession, scanAndGoFeatureToggles);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoCrashHelper m330get() {
        return newInstance((o) this.crashHelperProvider.get(), (Context) this.contextProvider.get(), (ScanAndGoSession) this.sessionProvider.get(), (ScanAndGoFeatureToggles) this.featureTogglesProvider.get());
    }
}
