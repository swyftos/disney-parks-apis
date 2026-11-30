package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_ProvidesModifyReservationAdapterFactory implements e<com.disney.wdpro.commons.adapter.e<g>> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvidesModifyReservationAdapterFactory(ModifyReservationModule modifyReservationModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = modifyReservationModule;
        this.mapProvider = jVar;
    }

    public static ModifyReservationModule_ProvidesModifyReservationAdapterFactory create(ModifyReservationModule modifyReservationModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new ModifyReservationModule_ProvidesModifyReservationAdapterFactory(modifyReservationModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.e<g> providesModifyReservationAdapter(ModifyReservationModule modifyReservationModule, Map<Integer, c<?, ?>> map) {
        return (com.disney.wdpro.commons.adapter.e) i.e(modifyReservationModule.providesModifyReservationAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.e<g> m370get() {
        return providesModifyReservationAdapter(this.module, (Map) this.mapProvider.get());
    }
}
