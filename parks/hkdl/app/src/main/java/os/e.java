package os;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import au.ExperienceScheduleCta;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.support.widget.PeptasiaTextView;
import iu.p2;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import ls.j2;
import ls.l2;
import ls.n2;
import ls.o2;
import qt.g0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e implements com.disney.wdpro.commons.adapter.c<a, com.disney.wdpro.commons.adapter.g> {
    private final qm.j analyticsHelper;
    private final Context context;

    @Inject
    bp.l glueTextUtil;
    private final cu.c navigationProvider;
    private final g0 parkHoursConfig;
    private p2 viewModel;

    public class a extends RecyclerView.f0 {
        private final LinearLayout extraHourItemsContainer;
        private final TextView hours;
        private final cu.c navigationProvider;
        private final Group parkHoursStatusContainer;
        private final PeptasiaTextView parkHoursStatusImage;
        private final TextView parkHoursStatusTitle;
        private final TextView parkImage;
        private final TextView title;

        public a(ViewGroup viewGroup, cu.c cVar) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours, viewGroup, false));
            this.parkImage = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_image);
            this.title = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_title);
            this.hours = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_hours);
            this.extraHourItemsContainer = (LinearLayout) ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_extra_items);
            this.parkHoursStatusContainer = ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_status_container);
            this.parkHoursStatusImage = ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_status_image);
            this.parkHoursStatusTitle = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.extra_hours_status_text);
            this.navigationProvider = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(ExperienceScheduleCta experienceScheduleCta, View view) {
            e.this.viewModel.g0(new DeepLinkNavigationEntry.b(experienceScheduleCta.getDeepLink()).build2());
            e.this.analyticsHelper.b(experienceScheduleCta.getAnalyticsAction(), experienceScheduleCta.b());
        }

        private void m(String str, TextView textView, final ExperienceScheduleCta experienceScheduleCta) {
            textView.setTextAppearance(o2.TWDCFont_Light_B2_B);
            textView.setImportantForAccessibility(1);
            v80.b.e(textView, str);
            textView.setOnClickListener(new View.OnClickListener() { // from class: os.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.l(experienceScheduleCta, view);
                }
            });
        }

        private void q(List<String> list, int i, Schedule.ScheduleType scheduleType) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(((RecyclerView.f0) this).itemView.getContext());
            if (list.isEmpty()) {
                return;
            }
            TextView textView = (TextView) layoutInflaterFrom.inflate(l2.item_park_hours_row_title, (ViewGroup) this.extraHourItemsContainer, false);
            e eVar = e.this;
            String strC = eVar.glueTextUtil.c(eVar.context.getResources().getString(i));
            textView.setText(strC);
            this.extraHourItemsContainer.addView(textView);
            ExperienceScheduleCta experienceScheduleCtaA = au.i.a(e.this.parkHoursConfig.c(), scheduleType.getType());
            for (String str : list) {
                TextView textView2 = (TextView) layoutInflaterFrom.inflate(l2.item_park_hours_row_content, (ViewGroup) this.extraHourItemsContainer, false);
                textView2.setText(str);
                if (experienceScheduleCtaA != null) {
                    m(strC, textView, experienceScheduleCtaA);
                }
                this.extraHourItemsContainer.addView(textView2);
            }
            this.extraHourItemsContainer.setVisibility(0);
        }

        void k() {
            this.extraHourItemsContainer.removeAllViews();
            this.extraHourItemsContainer.setVisibility(8);
            this.parkHoursStatusContainer.setVisibility(8);
        }

        void n(List<String> list) {
            q(list, n2.cb_park_hours_schedule_early_entry, Schedule.ScheduleType.EARLY_ENTRY);
        }

        void o(List<String> list) {
            q(list, n2.cb_park_hours_schedule_evening_entry, Schedule.ScheduleType.EVENING_ENTRY);
        }

        void p(List<String> list) {
            q(list, n2.cb_extra_magic_hours, Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        }

        void r(List<String> list) {
            q(list, n2.cb_extra_magic_morning_hours, Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
        }

        void s(List<String> list) {
            q(list, n2.cb_park_hopper_hours, Schedule.ScheduleType.PARK_HOPPING);
        }

        void t(cu.e.a aVar) {
            if (aVar.c().isEmpty()) {
                return;
            }
            this.parkHoursStatusContainer.setVisibility(0);
            if (aVar.a() == null) {
                this.parkHoursStatusImage.setVisibility(8);
            } else {
                this.parkHoursStatusImage.setVisibility(0);
                d80.a.b(this.parkHoursStatusImage, aVar.a(), (String) null, (String) null);
                this.parkHoursStatusImage.setTextColor(Color.parseColor(aVar.b()));
            }
            this.parkHoursStatusTitle.setText(aVar.c());
            this.parkHoursStatusTitle.setTextColor(Color.parseColor(aVar.d()));
        }

        void u(List<String> list) {
            q(list, n2.cb_special_ticketed_event, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        }
    }

    @Inject
    public e(Context context, cu.c cVar, qm.j jVar, y0 y0Var) {
        this.context = context;
        this.navigationProvider = cVar;
        this.analyticsHelper = jVar;
        this.parkHoursConfig = y0Var.g();
    }

    private void g(List<String> list, int i, k70.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        dVar.l(this.glueTextUtil.c(this.context.getString(i)));
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            dVar.l(it.next());
        }
    }

    private void j(cu.e eVar, View view, int i, int i2) {
        k70.d dVarL = new k70.d(this.context).l(eVar.j()).l(eVar.i());
        g(eVar.d(), n2.cb_extra_magic_morning_hours, dVarL);
        g(eVar.c(), n2.cb_extra_magic_hours, dVarL);
        g(eVar.l(), n2.cb_special_ticketed_event, dVarL);
        g(eVar.f(), n2.cb_park_hopper_hours, dVarL);
        dVarL.i(i + 1, i2);
        view.setContentDescription(dVarL.toString());
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, com.disney.wdpro.commons.adapter.g gVar) {
        cu.e eVar = (cu.e) gVar;
        aVar.k();
        aVar.title.setText(eVar.j());
        aVar.hours.setText(eVar.i());
        aVar.r(eVar.d());
        aVar.p(eVar.c());
        aVar.n(eVar.a());
        aVar.o(eVar.b());
        aVar.u(eVar.l());
        aVar.s(eVar.f());
        aVar.t(eVar.m());
        aVar.parkImage.setText(eVar.g());
        if (aVar.title.getLineCount() <= 1 && aVar.extraHourItemsContainer.getVisibility() != 0) {
            aVar.parkImage.setGravity(17);
        } else {
            aVar.parkImage.setGravity(48);
        }
        j(eVar, ((RecyclerView.f0) aVar).itemView, aVar.getAdapterPosition(), eVar.k());
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup, this.navigationProvider);
    }

    public void k(p2 p2Var) {
        this.viewModel = p2Var;
    }
}
