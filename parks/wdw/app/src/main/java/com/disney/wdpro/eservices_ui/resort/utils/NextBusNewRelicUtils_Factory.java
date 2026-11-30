package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class NextBusNewRelicUtils_Factory implements e<NextBusNewRelicUtils> {
    private final j<o> crashHelperProvider;

    private NextBusNewRelicUtils_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static NextBusNewRelicUtils_Factory create(j<o> jVar) {
        return new NextBusNewRelicUtils_Factory(jVar);
    }

    public static NextBusNewRelicUtils newInstance(o oVar) {
        return new NextBusNewRelicUtils(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NextBusNewRelicUtils m399get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
