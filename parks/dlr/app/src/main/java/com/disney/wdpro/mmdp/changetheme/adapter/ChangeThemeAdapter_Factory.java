package com.disney.wdpro.mmdp.changetheme.adapter;

import com.disney.wdpro.commons.adapter.c;
import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class ChangeThemeAdapter_Factory implements e<ChangeThemeAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;

    private ChangeThemeAdapter_Factory(j<Map<Integer, c<?, ?>>> jVar) {
        this.mapProvider = jVar;
    }

    public static ChangeThemeAdapter_Factory create(j<Map<Integer, c<?, ?>>> jVar) {
        return new ChangeThemeAdapter_Factory(jVar);
    }

    public static ChangeThemeAdapter newInstance(Map<Integer, c<?, ?>> map) {
        return new ChangeThemeAdapter(map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeThemeAdapter m15get() {
        return newInstance((Map) this.mapProvider.get());
    }
}
