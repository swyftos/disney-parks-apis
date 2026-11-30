package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnModule_ProvideAddOnSelectionAdapterFactory implements e<com.disney.wdpro.commons.adapter.e<g>> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnSelectionAdapterFactory(AddOnModule addOnModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = addOnModule;
        this.mapProvider = jVar;
    }

    public static AddOnModule_ProvideAddOnSelectionAdapterFactory create(AddOnModule addOnModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new AddOnModule_ProvideAddOnSelectionAdapterFactory(addOnModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.e<g> provideAddOnSelectionAdapter(AddOnModule addOnModule, Map<Integer, c<?, ?>> map) {
        return (com.disney.wdpro.commons.adapter.e) i.e(addOnModule.provideAddOnSelectionAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.e<g> m159get() {
        return provideAddOnSelectionAdapter(this.module, (Map) this.mapProvider.get());
    }
}
