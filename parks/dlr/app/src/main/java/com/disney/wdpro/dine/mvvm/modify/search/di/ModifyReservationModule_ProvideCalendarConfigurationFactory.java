package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_ProvideCalendarConfigurationFactory implements e<CalendarViewBinder.Configuration> {
    private final ModifyReservationModule module;
    private final j<x> timeProvider;

    private ModifyReservationModule_ProvideCalendarConfigurationFactory(ModifyReservationModule modifyReservationModule, j<x> jVar) {
        this.module = modifyReservationModule;
        this.timeProvider = jVar;
    }

    public static ModifyReservationModule_ProvideCalendarConfigurationFactory create(ModifyReservationModule modifyReservationModule, j<x> jVar) {
        return new ModifyReservationModule_ProvideCalendarConfigurationFactory(modifyReservationModule, jVar);
    }

    public static CalendarViewBinder.Configuration provideCalendarConfiguration(ModifyReservationModule modifyReservationModule, x xVar) {
        return (CalendarViewBinder.Configuration) i.e(modifyReservationModule.provideCalendarConfiguration(xVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarViewBinder.Configuration m358get() {
        return provideCalendarConfiguration(this.module, (x) this.timeProvider.get());
    }
}
