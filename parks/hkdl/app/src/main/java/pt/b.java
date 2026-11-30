package pt;

import android.content.Context;
import androidx.collection.m1;
import bp.l;
import com.disney.wdpro.commons.x;
import cu.k;
import cu.n;
import cu.p;
import iu.p2;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import ls.f2;
import ls.n2;
import os.h;
import qt.i0;
import u80.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b extends com.disney.wdpro.commons.adapter.b implements e.a {
    private final Context context;
    private final so.a disneyLocale;

    @Inject
    l glueTextUtil;
    private final x time;
    private i0.b todayCalendarEvent;
    private p2 viewModel;

    @Inject
    public b(@Named("todayParkHoursAdapter") Map<Integer, com.disney.wdpro.commons.adapter.c> map, Context context, x xVar, so.a aVar) {
        this.delegateAdapters = new m1<>();
        for (Map.Entry<Integer, com.disney.wdpro.commons.adapter.c> entry : map.entrySet()) {
            this.delegateAdapters.m(entry.getKey().intValue(), entry.getValue());
        }
        this.context = context;
        this.time = xVar;
        this.disneyLocale = aVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void I(List<cu.a> list, String str) {
        if (list.isEmpty()) {
            return;
        }
        this.items.add(new cu.l.a().g(str).f(list.size()).e(f2.snowball_alert_orange).d());
        this.items.addAll(list);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void J() {
        this.items.add(new cu.l.a().g(this.time.c(this.glueTextUtil.c(this.context.getString(n2.cb_today_tab_date_format)), Locale.getDefault()).format(this.time.h().getTime())).d());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void K(String str, List<n> list) {
        if (list.isEmpty()) {
            return;
        }
        this.items.add(new cu.l.a().g(str).f(list.size()).d());
        this.items.addAll(list);
    }

    private void L(int i) {
        M(i, n2.cb_empty_string);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void M(int i, int i2) {
        this.items.add(new p.a().e(i).d(i2).c());
    }

    private void N() {
        I(this.todayCalendarEvent.c(), this.glueTextUtil.c(this.context.getString(n2.cb_closed_for_private_event)));
    }

    private void O() {
        I(this.todayCalendarEvent.d(), this.glueTextUtil.c(this.context.getString(n2.cb_closed_for_refurbishment)));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void Q(boolean z) {
        List<n> listA = this.todayCalendarEvent.a();
        List<n> listB = this.todayCalendarEvent.b();
        List<n> listE = this.todayCalendarEvent.e();
        if (listB.isEmpty() && listE.isEmpty() && listA.isEmpty()) {
            L(z ? n2.cb_finder_list_filter_results_empty_tile : n2.cb_today_no_more_events);
        } else {
            K(this.glueTextUtil.c(this.context.getString(n2.cb_today_fireworks_spectaculars_header_section)), listA);
            K(this.glueTextUtil.c(this.context.getString(n2.cb_today_parades_header_section)), listB);
            K(this.glueTextUtil.c(this.context.getString(n2.cb_today_shows_header_section)), listE);
        }
        O();
        N();
        this.items.add(new k());
        notifyDataSetChanged();
    }

    public boolean H(int i) {
        return i == 16001;
    }

    public void P() {
        this.items.clear();
    }

    public void R() {
        M(n2.cb_today_error_title, n2.cb_today_error_subtilte);
    }

    public void S(i0.b bVar, boolean z) {
        this.todayCalendarEvent = bVar;
        J();
        Q(z);
    }

    public void T(p2 p2Var) {
        this.viewModel = p2Var;
        for (int i = 0; i < this.delegateAdapters.p(); i++) {
            com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) this.delegateAdapters.r(i);
            if (cVar instanceof h) {
                ((h) cVar).h(p2Var);
            }
        }
    }
}
