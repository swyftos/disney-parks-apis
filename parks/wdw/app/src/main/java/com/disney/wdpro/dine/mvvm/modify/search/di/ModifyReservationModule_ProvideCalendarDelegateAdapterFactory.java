package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationModule_ProvideCalendarDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<CalendarViewBinder, CalendarViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideCalendarDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<CalendarViewBinder, CalendarViewBinder.Model>> jVar) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ModifyReservationModule_ProvideCalendarDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<CalendarViewBinder, CalendarViewBinder.Model>> jVar) {
        return new ModifyReservationModule_ProvideCalendarDelegateAdapterFactory(modifyReservationModule, jVar);
    }

    public static c<?, ?> provideCalendarDelegateAdapter(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<CalendarViewBinder, CalendarViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(modifyReservationModule.provideCalendarDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m426get() {
        return provideCalendarDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
