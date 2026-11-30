package com.disney.wdpro.sag.bag.adapter;

import com.disney.wdpro.commons.adapter.c;
import java.util.Map;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MyBagRecyclerAdapter_Factory implements e<MyBagRecyclerAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;

    private MyBagRecyclerAdapter_Factory(j<Map<Integer, c<?, ?>>> jVar) {
        this.mapProvider = jVar;
    }

    public static MyBagRecyclerAdapter_Factory create(j<Map<Integer, c<?, ?>>> jVar) {
        return new MyBagRecyclerAdapter_Factory(jVar);
    }

    public static MyBagRecyclerAdapter newInstance(Map<Integer, c<?, ?>> map) {
        return new MyBagRecyclerAdapter(map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyBagRecyclerAdapter m21get() {
        return newInstance((Map) this.mapProvider.get());
    }
}
