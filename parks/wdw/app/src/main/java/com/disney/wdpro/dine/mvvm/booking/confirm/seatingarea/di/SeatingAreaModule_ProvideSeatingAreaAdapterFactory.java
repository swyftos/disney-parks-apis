package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaAdapter;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SeatingAreaModule_ProvideSeatingAreaAdapterFactory implements e<SeatingAreaAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final SeatingAreaModule module;

    private SeatingAreaModule_ProvideSeatingAreaAdapterFactory(SeatingAreaModule seatingAreaModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = seatingAreaModule;
        this.mapProvider = jVar;
    }

    public static SeatingAreaModule_ProvideSeatingAreaAdapterFactory create(SeatingAreaModule seatingAreaModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new SeatingAreaModule_ProvideSeatingAreaAdapterFactory(seatingAreaModule, jVar);
    }

    public static SeatingAreaAdapter provideSeatingAreaAdapter(SeatingAreaModule seatingAreaModule, Map<Integer, c<?, ?>> map) {
        return (SeatingAreaAdapter) i.e(seatingAreaModule.provideSeatingAreaAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaAdapter m230get() {
        return provideSeatingAreaAdapter(this.module, (Map) this.mapProvider.get());
    }
}
