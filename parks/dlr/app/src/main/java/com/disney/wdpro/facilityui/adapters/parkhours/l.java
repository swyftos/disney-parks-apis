package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.google.common.collect.q1;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class l implements com.disney.wdpro.commons.adapter.c<b, com.disney.wdpro.commons.adapter.g> {
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private Calendar calendar;
    private final Context context;
    private final com.disney.wdpro.commons.i18n.a disneyLocale;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private final x time;
    private p2 viewModel;

    public static class a implements com.disney.wdpro.commons.adapter.g {
        public int getViewType() {
            return 15501;
        }
    }

    public class b extends RecyclerView.g0 implements DisneyCalendarView.e {
        private final ParkHoursHeader header;
        private final RecyclerView hoursViewRecycler;

        b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.park_hours_filters, viewGroup, false));
            ParkHoursHeader parkHoursHeader = (ParkHoursHeader) ((RecyclerView.g0) this).itemView;
            this.header = parkHoursHeader;
            parkHoursHeader.b(this);
            this.hoursViewRecycler = (RecyclerView) viewGroup;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            if (l.this.calendar == null) {
                l lVar = l.this;
                lVar.calendar = lVar.time.i();
            }
            if (l.this.viewModel != null) {
                l.this.viewModel.X(l.this.calendar);
            }
        }

        public boolean onDateSelected(Calendar calendar, n70.c cVar) {
            if (!calendar.equals(l.this.calendar)) {
                l.this.calendar = calendar;
                l.this.viewModel.z(calendar.getTime());
                l lVar = l.this;
                this.hoursViewRecycler.announceForAccessibility(l.this.time.c(lVar.glueTextUtil.c(lVar.context.getResources().getString(n2.cb_today_tab_date_format)), l.this.disneyLocale.b()).format(calendar.getTime()));
                l.this.analyticsHelper.e("Calendar", new Map.Entry[]{q1.m("cal.date", l.this.time.h(calendar.getTime(), "yyyy/MM/dd")), q1.m("cal.window", String.valueOf(l.this.time.f(new Date(), calendar.getTime())))});
                e();
            }
            return true;
        }

        public void onNonSelectableDateTapped() {
        }

        public void onSelectionCleared() {
        }
    }

    @Inject
    public l(com.disney.wdpro.analytics.k kVar, Context context, x xVar, com.disney.wdpro.commons.i18n.a aVar) {
        this.analyticsHelper = kVar;
        this.context = context;
        this.time = xVar;
        this.disneyLocale = aVar;
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, com.disney.wdpro.commons.adapter.g gVar) {
        p2 p2Var = this.viewModel;
        if (p2Var == null) {
            throw new IllegalStateException("ViewModel must be set.");
        }
        this.calendar = (Calendar) p2Var.N().getValue();
        bVar.e();
        bVar.header.setCalendarDate(this.calendar);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }

    public void k(p2 p2Var) {
        this.viewModel = p2Var;
    }
}
