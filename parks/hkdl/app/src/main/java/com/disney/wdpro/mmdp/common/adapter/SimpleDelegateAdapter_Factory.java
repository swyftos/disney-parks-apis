package com.disney.wdpro.mmdp.common.adapter;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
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
