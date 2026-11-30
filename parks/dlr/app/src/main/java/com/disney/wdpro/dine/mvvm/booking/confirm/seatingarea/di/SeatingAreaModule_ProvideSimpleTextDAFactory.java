package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaModule_ProvideSimpleTextDAFactory implements e<c<?, ?>> {
    private final j<SimpleTextAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<SimpleTextDelegateAdapter> delegateAdapterProvider;
    private final SeatingAreaModule module;

    private SeatingAreaModule_ProvideSimpleTextDAFactory(SeatingAreaModule seatingAreaModule, j<SimpleTextDelegateAdapter> jVar, j<SimpleTextAccessibilityDA> jVar2) {
        this.module = seatingAreaModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static SeatingAreaModule_ProvideSimpleTextDAFactory create(SeatingAreaModule seatingAreaModule, j<SimpleTextDelegateAdapter> jVar, j<SimpleTextAccessibilityDA> jVar2) {
        return new SeatingAreaModule_ProvideSimpleTextDAFactory(seatingAreaModule, jVar, jVar2);
    }

    public static c<?, ?> provideSimpleTextDA(SeatingAreaModule seatingAreaModule, SimpleTextDelegateAdapter simpleTextDelegateAdapter, SimpleTextAccessibilityDA simpleTextAccessibilityDA) {
        return (c) i.e(seatingAreaModule.provideSimpleTextDA(simpleTextDelegateAdapter, simpleTextAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m189get() {
        return provideSimpleTextDA(this.module, (SimpleTextDelegateAdapter) this.delegateAdapterProvider.get(), (SimpleTextAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
