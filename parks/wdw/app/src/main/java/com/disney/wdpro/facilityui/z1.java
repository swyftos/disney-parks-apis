package com.disney.wdpro.facilityui;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 implements jm0.e<com.disney.wdpro.facilityui.fragments.maplist.adapters.l> {
    private final jm0.j<Map<Integer, com.disney.wdpro.facilityui.fragments.maplist.adapters.n<?, ?>>> adaptersProvider;
    private final y1 module;

    public static com.disney.wdpro.facilityui.fragments.maplist.adapters.l b(y1 y1Var, Map<Integer, com.disney.wdpro.facilityui.fragments.maplist.adapters.n<?, ?>> map) {
        return (com.disney.wdpro.facilityui.fragments.maplist.adapters.l) jm0.i.e(y1Var.a(map));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.maplist.adapters.l get() {
        return b(this.module, (Map) this.adaptersProvider.get());
    }
}
