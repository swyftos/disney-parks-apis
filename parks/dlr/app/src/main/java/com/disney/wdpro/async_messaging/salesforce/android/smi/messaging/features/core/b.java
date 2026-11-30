package com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class b implements e<a> {
    private final j<com.disney.wdpro.commons.utils.e> commonsLocationUtilsProvider;
    private final j<com.disney.wdpro.async_messaging.salesforce.b> hiddenProvider;

    private b(j<com.disney.wdpro.async_messaging.salesforce.b> jVar, j<com.disney.wdpro.commons.utils.e> jVar2) {
        this.hiddenProvider = jVar;
        this.commonsLocationUtilsProvider = jVar2;
    }

    public static b a(j<com.disney.wdpro.async_messaging.salesforce.b> jVar, j<com.disney.wdpro.commons.utils.e> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(com.disney.wdpro.async_messaging.salesforce.b bVar, com.disney.wdpro.commons.utils.e eVar) {
        return new a(bVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.async_messaging.salesforce.b) this.hiddenProvider.get(), (com.disney.wdpro.commons.utils.e) this.commonsLocationUtilsProvider.get());
    }
}
