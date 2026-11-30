package com.disney.wdpro.facilityui;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class y1 implements tk0.e<com.disney.wdpro.facilityui.fragments.maplist.adapters.l> {
    private final tk0.j<Map<Integer, com.disney.wdpro.facilityui.fragments.maplist.adapters.n<?, ?>>> adaptersProvider;
    private final x1 module;

    public static com.disney.wdpro.facilityui.fragments.maplist.adapters.l b(x1 x1Var, Map<Integer, com.disney.wdpro.facilityui.fragments.maplist.adapters.n<?, ?>> map) {
        return (com.disney.wdpro.facilityui.fragments.maplist.adapters.l) tk0.i.e(x1Var.a(map));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.maplist.adapters.l get() {
        return b(this.module, (Map) this.adaptersProvider.get());
    }
}
