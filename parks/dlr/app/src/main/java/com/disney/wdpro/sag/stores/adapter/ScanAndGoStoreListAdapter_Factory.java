package com.disney.wdpro.sag.stores.adapter;

import com.disney.wdpro.commons.adapter.c;
import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoStoreListAdapter_Factory implements e<ScanAndGoStoreListAdapter> {
    private final j<Map<Integer, c<?, ?>>> adapterMapProvider;

    private ScanAndGoStoreListAdapter_Factory(j<Map<Integer, c<?, ?>>> jVar) {
        this.adapterMapProvider = jVar;
    }

    public static ScanAndGoStoreListAdapter_Factory create(j<Map<Integer, c<?, ?>>> jVar) {
        return new ScanAndGoStoreListAdapter_Factory(jVar);
    }

    public static ScanAndGoStoreListAdapter newInstance(Map<Integer, c<?, ?>> map) {
        return new ScanAndGoStoreListAdapter(map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoStoreListAdapter m315get() {
        return newInstance((Map) this.adapterMapProvider.get());
    }
}
