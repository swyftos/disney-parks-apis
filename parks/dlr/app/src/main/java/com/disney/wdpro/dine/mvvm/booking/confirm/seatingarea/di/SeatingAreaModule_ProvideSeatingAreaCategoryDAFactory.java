package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaModule_ProvideSeatingAreaCategoryDAFactory implements e<c<?, ?>> {
    private final j<SeatingAreaCategoryAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<SeatingAreaCategoryDA> delegateAdapterProvider;
    private final SeatingAreaModule module;

    private SeatingAreaModule_ProvideSeatingAreaCategoryDAFactory(SeatingAreaModule seatingAreaModule, j<SeatingAreaCategoryDA> jVar, j<SeatingAreaCategoryAccessibilityDA> jVar2) {
        this.module = seatingAreaModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static SeatingAreaModule_ProvideSeatingAreaCategoryDAFactory create(SeatingAreaModule seatingAreaModule, j<SeatingAreaCategoryDA> jVar, j<SeatingAreaCategoryAccessibilityDA> jVar2) {
        return new SeatingAreaModule_ProvideSeatingAreaCategoryDAFactory(seatingAreaModule, jVar, jVar2);
    }

    public static c<?, ?> provideSeatingAreaCategoryDA(SeatingAreaModule seatingAreaModule, SeatingAreaCategoryDA seatingAreaCategoryDA, SeatingAreaCategoryAccessibilityDA seatingAreaCategoryAccessibilityDA) {
        return (c) i.e(seatingAreaModule.provideSeatingAreaCategoryDA(seatingAreaCategoryDA, seatingAreaCategoryAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m186get() {
        return provideSeatingAreaCategoryDA(this.module, (SeatingAreaCategoryDA) this.delegateAdapterProvider.get(), (SeatingAreaCategoryAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
