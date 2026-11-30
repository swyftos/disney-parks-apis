package com.disney.wdpro.dlr.beacon;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c implements sk0.b<a> {
    private final j<k> analyticsHelperProvider;
    private final j<n> parkAppConfigurationProvider;

    public static void a(a aVar, k kVar) {
        aVar.analyticsHelper = kVar;
    }

    public static void b(a aVar, n nVar) {
        aVar.parkAppConfiguration = nVar;
    }
}
