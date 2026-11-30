package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m231get() {
        return provideSeatingAreaCategoryDA(this.module, (SeatingAreaCategoryDA) this.delegateAdapterProvider.get(), (SeatingAreaCategoryAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
