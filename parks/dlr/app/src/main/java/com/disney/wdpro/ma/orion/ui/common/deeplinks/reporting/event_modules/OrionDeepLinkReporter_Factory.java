package com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.OrionNewRelicReporter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeepLinkReporter_Factory implements e<OrionDeepLinkReporter> {
    private final j<OrionNewRelicReporter> reporterProvider;

    private OrionDeepLinkReporter_Factory(j<OrionNewRelicReporter> jVar) {
        this.reporterProvider = jVar;
    }

    public static OrionDeepLinkReporter_Factory create(j<OrionNewRelicReporter> jVar) {
        return new OrionDeepLinkReporter_Factory(jVar);
    }

    public static OrionDeepLinkReporter newInstance(OrionNewRelicReporter orionNewRelicReporter) {
        return new OrionDeepLinkReporter(orionNewRelicReporter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeepLinkReporter m53get() {
        return newInstance((OrionNewRelicReporter) this.reporterProvider.get());
    }
}
