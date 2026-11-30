package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;
import com.disney.wdpro.dine.service.manager.searchcalendar.DineSearchCalendarDaysAndResort;

/* JADX INFO: loaded from: classes32.dex */
public final class c3 implements jm0.e<DineSearchCalendarManager> {
    private final jm0.j<DineSearchCalendarDaysAndResort> implProvider;
    private final w2 module;

    private c3(w2 w2Var, jm0.j<DineSearchCalendarDaysAndResort> jVar) {
        this.module = w2Var;
        this.implProvider = jVar;
    }

    public static c3 a(w2 w2Var, jm0.j<DineSearchCalendarDaysAndResort> jVar) {
        return new c3(w2Var, jVar);
    }

    public static DineSearchCalendarManager c(w2 w2Var, DineSearchCalendarDaysAndResort dineSearchCalendarDaysAndResort) {
        return (DineSearchCalendarManager) jm0.i.e(w2Var.f(dineSearchCalendarDaysAndResort));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineSearchCalendarManager get() {
        return c(this.module, (DineSearchCalendarDaysAndResort) this.implProvider.get());
    }
}
