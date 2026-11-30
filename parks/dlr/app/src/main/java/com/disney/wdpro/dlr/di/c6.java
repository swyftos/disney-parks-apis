package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;
import com.disney.wdpro.dine.service.manager.searchcalendar.DineSearchCalendarDaysAndResort;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c6 implements tk0.e<DineSearchCalendarManager> {
    private final tk0.j<DineSearchCalendarDaysAndResort> implProvider;
    private final y5 module;

    private c6(y5 y5Var, tk0.j<DineSearchCalendarDaysAndResort> jVar) {
        this.module = y5Var;
        this.implProvider = jVar;
    }

    public static c6 a(y5 y5Var, tk0.j<DineSearchCalendarDaysAndResort> jVar) {
        return new c6(y5Var, jVar);
    }

    public static DineSearchCalendarManager c(y5 y5Var, DineSearchCalendarDaysAndResort dineSearchCalendarDaysAndResort) {
        return (DineSearchCalendarManager) tk0.i.e(y5Var.d(dineSearchCalendarDaysAndResort));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineSearchCalendarManager get() {
        return c(this.module, (DineSearchCalendarDaysAndResort) this.implProvider.get());
    }
}
