package com.disney.wdpro.fnb.commons.hybrid.presentation;

import com.disney.wdpro.analytics.k;
import com.squareup.otto.StickyEventBus;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements im0.b<e> {
    private final j<k> analyticsHelperProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<g>> viewModelFactoryProvider;

    public static void a(e eVar, k kVar) {
        eVar.analyticsHelper = kVar;
    }

    public static void b(e eVar, com.disney.wdpro.fnb.commons.k<g> kVar) {
        eVar.viewModelFactory = kVar;
    }
}
