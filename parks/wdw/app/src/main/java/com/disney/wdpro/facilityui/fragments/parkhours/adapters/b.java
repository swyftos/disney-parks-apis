package com.disney.wdpro.facilityui.fragments.parkhours.adapters;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.adapters.parkhours.h;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.manager.p0;
import com.disney.wdpro.facilityui.model.parkhours.k;
import com.disney.wdpro.facilityui.model.parkhours.n;
import com.disney.wdpro.facilityui.model.parkhours.p;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.support.sticky_header.e;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes3.dex */
public class b extends com.disney.wdpro.commons.adapter.b implements e.a {
    private final Context context;
    private final com.disney.wdpro.commons.i18n.a disneyLocale;

    @Inject
    l glueTextUtil;
    private final x time;
    private p0.b todayCalendarEvent;
    private p2 viewModel;

    @Inject
    public b(@Named(com.disney.wdpro.facilityui.d.TODAY_PARK_HOURS_ADAPTER) Map<Integer, com.disney.wdpro.commons.adapter.c> map, Context context, x xVar, com.disney.wdpro.commons.i18n.a aVar) {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        for (Map.Entry<Integer, com.disney.wdpro.commons.adapter.c> entry : map.entrySet()) {
            ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(entry.getKey().intValue(), entry.getValue());
        }
        this.context = context;
        this.time = xVar;
        this.disneyLocale = aVar;
    }

    private void b0(List<com.disney.wdpro.facilityui.model.parkhours.a> list, String str) {
        if (list.isEmpty()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new com.disney.wdpro.facilityui.model.parkhours.l.a().g(str).f(list.size()).e(g2.snowball_alert_orange).d());
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
    }

    private void c0() {
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new com.disney.wdpro.facilityui.model.parkhours.l.a().g(this.time.c(this.glueTextUtil.c(this.context.getString(o2.cb_today_tab_date_format)), Locale.getDefault()).format(this.time.i().getTime())).d());
    }

    private void d0(String str, List<n> list) {
        if (list.isEmpty()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new com.disney.wdpro.facilityui.model.parkhours.l.a().g(str).f(list.size()).d());
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
    }

    private void e0(int i) {
        f0(i, o2.cb_empty_string);
    }

    private void f0(int i, int i2) {
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new p.a().e(i).d(i2).c());
    }

    private void g0() {
        b0(this.todayCalendarEvent.c(), this.glueTextUtil.c(this.context.getString(o2.cb_closed_for_private_event)));
    }

    private void h0() {
        b0(this.todayCalendarEvent.d(), this.glueTextUtil.c(this.context.getString(o2.cb_closed_for_refurbishment)));
    }

    private void j0(boolean z) {
        List<n> listA = this.todayCalendarEvent.a();
        List<n> listB = this.todayCalendarEvent.b();
        List<n> listE = this.todayCalendarEvent.e();
        if (listB.isEmpty() && listE.isEmpty() && listA.isEmpty()) {
            e0(z ? o2.cb_finder_list_filter_results_empty_tile : o2.cb_today_no_more_events);
        } else {
            d0(this.glueTextUtil.c(this.context.getString(o2.cb_today_fireworks_spectaculars_header_section)), listA);
            d0(this.glueTextUtil.c(this.context.getString(o2.cb_today_parades_header_section)), listB);
            d0(this.glueTextUtil.c(this.context.getString(o2.cb_today_shows_header_section)), listE);
        }
        h0();
        g0();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new k());
        notifyDataSetChanged();
    }

    public void i0() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
    }

    public boolean isPinnedViewType(int i) {
        return i == 16001;
    }

    public void k0() {
        f0(o2.cb_today_error_title, o2.cb_today_error_subtilte);
    }

    public void l0(p0.b bVar, boolean z) {
        this.todayCalendarEvent = bVar;
        c0();
        j0(z);
    }

    public void m0(p2 p2Var) {
        this.viewModel = p2Var;
        for (int i = 0; i < ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.p(); i++) {
            com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.r(i);
            if (cVar instanceof h) {
                ((h) cVar).f(p2Var);
            }
        }
    }
}
