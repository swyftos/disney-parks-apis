package com.disney.wdpro.mmdp.manage.adapter;

import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class ManagePassesAdapter_Factory implements e<ManagePassesAdapter> {
    private final j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> mapProvider;

    private ManagePassesAdapter_Factory(j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> jVar) {
        this.mapProvider = jVar;
    }

    public static ManagePassesAdapter_Factory create(j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> jVar) {
        return new ManagePassesAdapter_Factory(jVar);
    }

    public static ManagePassesAdapter newInstance(Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        return new ManagePassesAdapter(map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ManagePassesAdapter m223get() {
        return newInstance((Map) this.mapProvider.get());
    }
}
