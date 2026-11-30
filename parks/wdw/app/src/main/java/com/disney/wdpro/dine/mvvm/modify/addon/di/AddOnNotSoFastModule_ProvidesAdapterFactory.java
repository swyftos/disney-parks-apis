package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnNotSoFastModule_ProvidesAdapterFactory implements e<com.disney.wdpro.commons.adapter.e<g>> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvidesAdapterFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = addOnNotSoFastModule;
        this.mapProvider = jVar;
    }

    public static AddOnNotSoFastModule_ProvidesAdapterFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new AddOnNotSoFastModule_ProvidesAdapterFactory(addOnNotSoFastModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.e<g> providesAdapter(AddOnNotSoFastModule addOnNotSoFastModule, Map<Integer, c<?, ?>> map) {
        return (com.disney.wdpro.commons.adapter.e) i.e(addOnNotSoFastModule.providesAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.e<g> m364get() {
        return providesAdapter(this.module, (Map) this.mapProvider.get());
    }
}
