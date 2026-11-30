package com.disney.wdpro.support.calendar.internal;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
class i {
    private final HashMap<k, List<n70.e>> categoryStyles;
    private final n70.e dateRange;
    private final k dayHeaderStyle;
    private final k defaultDateStyle;
    private final k disabledDateStyle;
    private final Locale locale;
    private final k notVisibleDateStyle;
    private final k todayDateStyle;

    public static class a {
        private n70.e dateRange;
        private Locale locale;
        k todayDateStyle;
        final HashMap<k, List<n70.e>> categoryStyles = new HashMap<>();
        k defaultDateStyle = new k.a().v(h70.m.CalendarDisabledDate).t(false).z(false).u(false).r();
        k dayHeaderStyle = new k.a().v(h70.m.CalendarDayHeader).t(false).z(false).u(false).w(true).r();
        k notVisibleDateStyle = new k.a().v(h70.m.CalendarDisabledDate).D(false).t(false).z(false).u(false).r();
        k disabledDateStyle = new k.a().v(h70.m.CalendarDisabledDate).z(false).u(false).r();

        public i c() {
            return new i(this);
        }

        public a d(List<n70.e> list, k kVar) {
            this.categoryStyles.put(kVar, list);
            return this;
        }

        public a e(n70.e eVar) {
            this.dateRange = eVar;
            return this;
        }

        public a f(k kVar) {
            this.defaultDateStyle = kVar;
            return this;
        }

        public a g(k kVar) {
            this.disabledDateStyle = kVar;
            return this;
        }

        public a h(Locale locale) {
            this.locale = locale;
            return this;
        }
    }

    public k a() {
        return this.dayHeaderStyle;
    }

    public Locale b() {
        return this.locale;
    }

    public k c(s sVar, Calendar calendar) {
        k kVar;
        if (sVar.i(calendar) || sVar.h(calendar)) {
            return this.notVisibleDateStyle;
        }
        if (sVar.g(calendar) || !com.disney.wdpro.support.calendar.d.d(this.dateRange, calendar)) {
            return this.disabledDateStyle;
        }
        if (sVar.j(calendar) && (kVar = this.todayDateStyle) != null) {
            return kVar;
        }
        for (k kVar2 : this.categoryStyles.keySet()) {
            Iterator<n70.e> it = this.categoryStyles.get(kVar2).iterator();
            while (it.hasNext()) {
                if (com.disney.wdpro.support.calendar.d.d(it.next(), calendar)) {
                    return kVar2;
                }
            }
        }
        return this.defaultDateStyle;
    }

    public k d(Calendar calendar) {
        return c(new s(calendar), calendar);
    }

    public void e(k kVar, List<n70.e> list) {
        this.categoryStyles.put(kVar, list);
    }

    private i(a aVar) {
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
