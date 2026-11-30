package com.disney.wdpro.wayfindingui.maps.provider.google;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.facilityui.maps.r;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class e implements jm0.e<c> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<l> locationMonitorProvider;
    private final j<r> mapConfigurationProvider;
    private final j<fp.a> tileProvider;
    private final j<com.disney.wdpro.wayfindingui.manager.b> wayfindingConfigProvider;

    public static c b(r rVar, fp.a aVar, k kVar, Context context, com.disney.wdpro.wayfindingui.manager.b bVar) {
        return new c(rVar, aVar, kVar, context, bVar);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c get() {
        c cVarB = b((r) this.mapConfigurationProvider.get(), (fp.a) this.tileProvider.get(), (k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.wayfindingui.manager.b) this.wayfindingConfigProvider.get());
        f.a(cVarB, (l) this.locationMonitorProvider.get());
        return cVarB;
    }
}
