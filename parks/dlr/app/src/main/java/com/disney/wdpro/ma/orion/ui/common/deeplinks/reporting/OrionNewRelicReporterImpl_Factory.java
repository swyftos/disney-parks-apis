package com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionNewRelicReporterImpl_Factory implements e<OrionNewRelicReporterImpl> {
    private final j<o> crashHelperProvider;

    private OrionNewRelicReporterImpl_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static OrionNewRelicReporterImpl_Factory create(j<o> jVar) {
        return new OrionNewRelicReporterImpl_Factory(jVar);
    }

    public static OrionNewRelicReporterImpl newInstance(o oVar) {
        return new OrionNewRelicReporterImpl(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionNewRelicReporterImpl m52get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
