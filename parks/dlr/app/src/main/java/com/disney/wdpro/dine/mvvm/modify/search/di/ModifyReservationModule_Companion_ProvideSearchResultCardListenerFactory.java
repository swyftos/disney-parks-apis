package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_Companion_ProvideSearchResultCardListenerFactory implements e<SearchResultCardDA.ActionListener> {
    private final j<k<ModifyReservationViewModel>> factoryProvider;
    private final j<ModifyReservationFragment> fragmentProvider;

    private ModifyReservationModule_Companion_ProvideSearchResultCardListenerFactory(j<ModifyReservationFragment> jVar, j<k<ModifyReservationViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ModifyReservationModule_Companion_ProvideSearchResultCardListenerFactory create(j<ModifyReservationFragment> jVar, j<k<ModifyReservationViewModel>> jVar2) {
        return new ModifyReservationModule_Companion_ProvideSearchResultCardListenerFactory(jVar, jVar2);
    }

    public static SearchResultCardDA.ActionListener provideSearchResultCardListener(ModifyReservationFragment modifyReservationFragment, k<ModifyReservationViewModel> kVar) {
        return (SearchResultCardDA.ActionListener) i.e(ModifyReservationModule.INSTANCE.provideSearchResultCardListener(modifyReservationFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SearchResultCardDA.ActionListener m355get() {
        return provideSearchResultCardListener((ModifyReservationFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
