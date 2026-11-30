package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaChartAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaChartDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaModule_ProvideSeatingAreaChartDAFactory implements e<c<?, ?>> {
    private final j<SeatingAreaChartAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<SeatingAreaChartDA> delegateAdapterProvider;
    private final SeatingAreaModule module;

    private SeatingAreaModule_ProvideSeatingAreaChartDAFactory(SeatingAreaModule seatingAreaModule, j<SeatingAreaChartDA> jVar, j<SeatingAreaChartAccessibilityDA> jVar2) {
        this.module = seatingAreaModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static SeatingAreaModule_ProvideSeatingAreaChartDAFactory create(SeatingAreaModule seatingAreaModule, j<SeatingAreaChartDA> jVar, j<SeatingAreaChartAccessibilityDA> jVar2) {
        return new SeatingAreaModule_ProvideSeatingAreaChartDAFactory(seatingAreaModule, jVar, jVar2);
    }

    public static c<?, ?> provideSeatingAreaChartDA(SeatingAreaModule seatingAreaModule, SeatingAreaChartDA seatingAreaChartDA, SeatingAreaChartAccessibilityDA seatingAreaChartAccessibilityDA) {
        return (c) i.e(seatingAreaModule.provideSeatingAreaChartDA(seatingAreaChartDA, seatingAreaChartAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m187get() {
        return provideSeatingAreaChartDA(this.module, (SeatingAreaChartDA) this.delegateAdapterProvider.get(), (SeatingAreaChartAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
