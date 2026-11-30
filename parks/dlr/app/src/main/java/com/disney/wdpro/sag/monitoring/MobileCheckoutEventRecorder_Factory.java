package com.disney.wdpro.sag.monitoring;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import gq.c;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MobileCheckoutEventRecorder_Factory implements e<MobileCheckoutEventRecorder> {
    private final j<o> crashHelperProvider;
    private final j<ScanAndGoFeatureToggles> scanAndGoFeatureTogglesProvider;
    private final j<c> secretConfigWrapperProvider;

    private MobileCheckoutEventRecorder_Factory(j<o> jVar, j<ScanAndGoFeatureToggles> jVar2, j<c> jVar3) {
        this.crashHelperProvider = jVar;
        this.scanAndGoFeatureTogglesProvider = jVar2;
        this.secretConfigWrapperProvider = jVar3;
    }

    public static MobileCheckoutEventRecorder_Factory create(j<o> jVar, j<ScanAndGoFeatureToggles> jVar2, j<c> jVar3) {
        return new MobileCheckoutEventRecorder_Factory(jVar, jVar2, jVar3);
    }

    public static MobileCheckoutEventRecorder newInstance(o oVar, ScanAndGoFeatureToggles scanAndGoFeatureToggles, c cVar) {
        return new MobileCheckoutEventRecorder(oVar, scanAndGoFeatureToggles, cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutEventRecorder m253get() {
        return newInstance((o) this.crashHelperProvider.get(), (ScanAndGoFeatureToggles) this.scanAndGoFeatureTogglesProvider.get(), (c) this.secretConfigWrapperProvider.get());
    }
}
