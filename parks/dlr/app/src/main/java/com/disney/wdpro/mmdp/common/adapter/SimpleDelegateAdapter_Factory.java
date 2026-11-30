package com.disney.wdpro.mmdp.common.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class SimpleDelegateAdapter_Factory implements e<SimpleDelegateAdapter> {
    private final j<Integer> layoutProvider;

    private SimpleDelegateAdapter_Factory(j<Integer> jVar) {
        this.layoutProvider = jVar;
    }

    public static SimpleDelegateAdapter_Factory create(j<Integer> jVar) {
        return new SimpleDelegateAdapter_Factory(jVar);
    }

    public static SimpleDelegateAdapter newInstance(int i) {
        return new SimpleDelegateAdapter(i);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleDelegateAdapter m50get() {
        return newInstance(((Integer) this.layoutProvider.get()).intValue());
    }
}
