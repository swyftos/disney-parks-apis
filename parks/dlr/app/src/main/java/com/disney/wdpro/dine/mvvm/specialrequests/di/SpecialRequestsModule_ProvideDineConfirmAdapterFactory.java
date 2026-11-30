package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestsAdapter;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsModule_ProvideDineConfirmAdapterFactory implements e<SpecialRequestsAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final SpecialRequestsModule module;

    private SpecialRequestsModule_ProvideDineConfirmAdapterFactory(SpecialRequestsModule specialRequestsModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = specialRequestsModule;
        this.mapProvider = jVar;
    }

    public static SpecialRequestsModule_ProvideDineConfirmAdapterFactory create(SpecialRequestsModule specialRequestsModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new SpecialRequestsModule_ProvideDineConfirmAdapterFactory(specialRequestsModule, jVar);
    }

    public static SpecialRequestsAdapter provideDineConfirmAdapter(SpecialRequestsModule specialRequestsModule, Map<Integer, c<?, ?>> map) {
        return (SpecialRequestsAdapter) i.e(specialRequestsModule.provideDineConfirmAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestsAdapter m460get() {
        return provideDineConfirmAdapter(this.module, (Map) this.mapProvider.get());
    }
}
