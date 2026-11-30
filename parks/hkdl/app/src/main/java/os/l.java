package os;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.google.common.collect.v0;
import iu.p2;
import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class l implements com.disney.wdpro.commons.adapter.c<b, com.disney.wdpro.commons.adapter.g> {
    private final qm.j analyticsHelper;
    private Calendar calendar;
    private final Context context;
    private final so.a disneyLocale;

    @Inject
    bp.l glueTextUtil;
    private final x time;
    private p2 viewModel;

    public static class a implements com.disney.wdpro.commons.adapter.g {
        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 15501;
        }
    }

    public class b extends RecyclerView.f0 implements DisneyCalendarView.e {
        private final ParkHoursHeader header;
        private final RecyclerView hoursViewRecycler;

        b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.park_hours_filters, viewGroup, false));
            ParkHoursHeader parkHoursHeader = (ParkHoursHeader) ((RecyclerView.f0) this).itemView;
            this.header = parkHoursHeader;
            parkHoursHeader.b(this);
            this.hoursViewRecycler = (RecyclerView) viewGroup;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            if (l.this.calendar == null) {
                l lVar = l.this;
                lVar.calendar = lVar.time.h();
            }
            if (l.this.viewModel != null) {
                l.this.viewModel.j0(l.this.calendar);
            }
        }

        public void b() {
        }

        public boolean c(Calendar calendar, x70.c cVar) {
            if (!calendar.equals(l.this.calendar)) {
                l.this.calendar = calendar;
                l.this.viewModel.M(calendar.getTime());
                l lVar = l.this;
                this.hoursViewRecycler.announceForAccessibility(l.this.time.c(lVar.glueTextUtil.c(lVar.context.getResources().getString(n2.cb_today_tab_date_format)), l.this.disneyLocale.b()).format(calendar.getTime()));
                l.this.analyticsHelper.e("Calendar", v0.k("cal.date", l.this.time.g(calendar.getTime(), "yyyy/MM/dd")), v0.k("cal.window", String.valueOf(l.this.time.e(new Date(), calendar.getTime()))));
                h();
            }
            return true;
        }

        public void e() {
        }
    }

    @Inject
    public l(qm.j jVar, Context context, x xVar, so.a aVar) {
        this.analyticsHelper = jVar;
        this.context = context;
        this.time = xVar;
        this.disneyLocale = aVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, com.disney.wdpro.commons.adapter.g gVar) {
        p2 p2Var = this.viewModel;
        if (p2Var == null) {
            throw new IllegalStateException("ViewModel must be set.");
        }
        this.calendar = (Calendar) p2Var.a0().getValue();
        bVar.h();
        bVar.header.setCalendarDate(this.calendar);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }

    public void l(p2 p2Var) {
        this.viewModel = p2Var;
    }
}
