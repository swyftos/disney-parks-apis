package com.disney.wdpro.mmdp.learnmore.adapter;

import com.disney.wdpro.commons.adapter.c;
import java.util.Map;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class LearnMoreAdapter_Factory implements e<LearnMoreAdapter> {
    private final j<Map<Integer, c<?, ?>>> delegateAdapterMapProvider;

    private LearnMoreAdapter_Factory(j<Map<Integer, c<?, ?>>> jVar) {
        this.delegateAdapterMapProvider = jVar;
    }

    public static LearnMoreAdapter_Factory create(j<Map<Integer, c<?, ?>>> jVar) {
        return new LearnMoreAdapter_Factory(jVar);
    }

    public static LearnMoreAdapter newInstance(Map<Integer, c<?, ?>> map) {
        return new LearnMoreAdapter(map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LearnMoreAdapter m206get() {
        return newInstance((Map) this.delegateAdapterMapProvider.get());
    }
}
