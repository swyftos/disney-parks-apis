package com.disney.wdpro.support.calendar.internal;

import j70.m;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class g {
    private final HashMap<h, List<x70.e>> categoryStyles;
    private final x70.e dateRange;
    private final h dayHeaderStyle;
    private final h defaultDateStyle;
    private final h disabledDateStyle;
    private final Locale locale;
    private final h notVisibleDateStyle;
    private final h todayDateStyle;

    public static class a {
        private x70.e dateRange;
        private Locale locale;
        h todayDateStyle;
        final HashMap<h, List<x70.e>> categoryStyles = new HashMap<>();
        h defaultDateStyle = new h.a().v(m.CalendarDisabledDate).t(false).z(false).u(false).r();
        h dayHeaderStyle = new h.a().v(m.CalendarDayHeader).t(false).z(false).u(false).w(true).r();
        h notVisibleDateStyle = new h.a().v(m.CalendarDisabledDate).D(false).t(false).z(false).u(false).r();
        h disabledDateStyle = new h.a().v(m.CalendarDisabledDate).z(false).u(false).r();

        public g c() {
            return new g(this);
        }

        public a d(List<x70.e> list, h hVar) {
            this.categoryStyles.put(hVar, list);
            return this;
        }

        public a e(x70.e eVar) {
            this.dateRange = eVar;
            return this;
        }

        public a f(h hVar) {
            this.defaultDateStyle = hVar;
            return this;
        }

        public a g(h hVar) {
            this.disabledDateStyle = hVar;
            return this;
        }

        public a h(Locale locale) {
            this.locale = locale;
            return this;
        }
    }

    public h a() {
        return this.dayHeaderStyle;
    }

    public Locale b() {
        return this.locale;
    }

    public h c(j jVar, Calendar calendar) {
        h hVar;
        if (jVar.i(calendar) || jVar.h(calendar)) {
            return this.notVisibleDateStyle;
        }
        if (jVar.g(calendar) || !t70.c.d(this.dateRange, calendar)) {
            return this.disabledDateStyle;
        }
        if (jVar.j(calendar) && (hVar = this.todayDateStyle) != null) {
            return hVar;
        }
        for (h hVar2 : this.categoryStyles.keySet()) {
            Iterator<x70.e> it = this.categoryStyles.get(hVar2).iterator();
            while (it.hasNext()) {
                if (t70.c.d(it.next(), calendar)) {
                    return hVar2;
                }
            }
        }
        return this.defaultDateStyle;
    }

    public h d(Calendar calendar) {
        return c(new j(calendar), calendar);
    }

    public void e(h hVar, List<x70.e> list) {
        this.categoryStyles.put(hVar, list);
    }

    private g(a aVar) {
        this.defaultDateStyle = aVar.defaultDateStyle;
        this.dayHeaderStyle = aVar.dayHeaderStyle;
        this.notVisibleDateStyle = aVar.notVisibleDateStyle;
        this.disabledDateStyle = aVar.disabledDateStyle;
        this.todayDateStyle = aVar.todayDateStyle;
        this.categoryStyles = aVar.categoryStyles;
        this.locale = aVar.locale;
        this.dateRange = aVar.dateRange;
    }
}
