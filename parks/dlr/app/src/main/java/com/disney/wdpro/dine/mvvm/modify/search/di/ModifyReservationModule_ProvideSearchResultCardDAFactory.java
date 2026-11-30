package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_ProvideSearchResultCardDAFactory implements e<c<?, ?>> {
    private final j<SearchResultCardAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<SearchResultCardDA> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideSearchResultCardDAFactory(ModifyReservationModule modifyReservationModule, j<SearchResultCardDA> jVar, j<SearchResultCardAccessibilityDA> jVar2) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyReservationModule_ProvideSearchResultCardDAFactory create(ModifyReservationModule modifyReservationModule, j<SearchResultCardDA> jVar, j<SearchResultCardAccessibilityDA> jVar2) {
        return new ModifyReservationModule_ProvideSearchResultCardDAFactory(modifyReservationModule, jVar, jVar2);
    }

    public static c<?, ?> provideSearchResultCardDA(ModifyReservationModule modifyReservationModule, SearchResultCardDA searchResultCardDA, SearchResultCardAccessibilityDA searchResultCardAccessibilityDA) {
        return (c) i.e(modifyReservationModule.provideSearchResultCardDA(searchResultCardDA, searchResultCardAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m364get() {
        return provideSearchResultCardDA(this.module, (SearchResultCardDA) this.delegateAdapterProvider.get(), (SearchResultCardAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
