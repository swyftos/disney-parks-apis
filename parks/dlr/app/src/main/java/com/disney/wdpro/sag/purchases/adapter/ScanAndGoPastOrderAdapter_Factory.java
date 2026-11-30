package com.disney.wdpro.sag.purchases.adapter;

import com.disney.wdpro.commons.adapter.c;
import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoPastOrderAdapter_Factory implements e<ScanAndGoPastOrderAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;

    private ScanAndGoPastOrderAdapter_Factory(j<Map<Integer, c<?, ?>>> jVar) {
        this.mapProvider = jVar;
    }

    public static ScanAndGoPastOrderAdapter_Factory create(j<Map<Integer, c<?, ?>>> jVar) {
        return new ScanAndGoPastOrderAdapter_Factory(jVar);
    }

    public static ScanAndGoPastOrderAdapter newInstance(Map<Integer, c<?, ?>> map) {
        return new ScanAndGoPastOrderAdapter(map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoPastOrderAdapter m274get() {
        return newInstance((Map) this.mapProvider.get());
    }
}
