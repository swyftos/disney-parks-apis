package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationModule_Companion_ProvideCalendarListenerFactory implements e<DisneyCalendarView.e> {
    private final j<k<ModifyReservationViewModel>> factoryProvider;
    private final j<ModifyReservationFragment> fragmentProvider;

    private ModifyReservationModule_Companion_ProvideCalendarListenerFactory(j<ModifyReservationFragment> jVar, j<k<ModifyReservationViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ModifyReservationModule_Companion_ProvideCalendarListenerFactory create(j<ModifyReservationFragment> jVar, j<k<ModifyReservationViewModel>> jVar2) {
        return new ModifyReservationModule_Companion_ProvideCalendarListenerFactory(jVar, jVar2);
    }

    public static DisneyCalendarView.e provideCalendarListener(ModifyReservationFragment modifyReservationFragment, k<ModifyReservationViewModel> kVar) {
        return (DisneyCalendarView.e) i.e(ModifyReservationModule.INSTANCE.provideCalendarListener(modifyReservationFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyCalendarView.e m421get() {
        return provideCalendarListener((ModifyReservationFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
