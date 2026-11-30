package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.manager.h0;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.support.widget.PeptasiaTextView;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import ro.ExperienceScheduleCta;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class e implements com.disney.wdpro.commons.adapter.c<a, com.disney.wdpro.commons.adapter.g> {
    private static final int STANDARD_EVENT_TITLE_LENGTH = 1;
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final Context context;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private final com.disney.wdpro.facilityui.model.parkhours.c navigationProvider;
    private final h0 parkHoursConfig;
    private p2 viewModel;

    public class a extends RecyclerView.g0 {
        private final LinearLayout extraHourItemsContainer;
        private final TextView hours;
        private final com.disney.wdpro.facilityui.model.parkhours.c navigationProvider;
        private final Group parkHoursStatusContainer;
        private final PeptasiaTextView parkHoursStatusImage;
        private final TextView parkHoursStatusTitle;
        private final TextView parkImage;
        private final TextView title;

        public a(ViewGroup viewGroup, com.disney.wdpro.facilityui.model.parkhours.c cVar) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours, viewGroup, false));
            this.parkImage = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_image);
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_title);
            this.hours = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_hours);
            this.extraHourItemsContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_extra_items);
            this.parkHoursStatusContainer = ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_status_container);
            this.parkHoursStatusImage = ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_status_image);
            this.parkHoursStatusTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.extra_hours_status_text);
            this.navigationProvider = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(ExperienceScheduleCta experienceScheduleCta, View view) {
            e.this.viewModel.U(new DeepLinkNavigationEntry.b(experienceScheduleCta.getDeepLink()).k());
            e.this.analyticsHelper.b(experienceScheduleCta.getAnalyticsAction(), experienceScheduleCta.b());
        }

        private void j(String str, TextView textView, final ExperienceScheduleCta experienceScheduleCta) {
            textView.setTextAppearance(o2.TWDCFont_Light_B2_B);
            textView.setImportantForAccessibility(1);
            com.disney.wdpro.support.util.b.g(textView, str);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.parkhours.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.i(experienceScheduleCta, view);
                }
            });
        }

        private void n(List<String> list, int i, Schedule.ScheduleType scheduleType) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext());
            if (list.isEmpty()) {
                return;
            }
            TextView textView = (TextView) layoutInflaterFrom.inflate(l2.item_park_hours_row_title, (ViewGroup) this.extraHourItemsContainer, false);
            e eVar = e.this;
            String strC = eVar.glueTextUtil.c(eVar.context.getResources().getString(i));
            textView.setText(strC);
            this.extraHourItemsContainer.addView(textView);
            ExperienceScheduleCta experienceScheduleCtaA = ro.i.a(e.this.parkHoursConfig.c(), scheduleType.getType());
            for (String str : list) {
                TextView textView2 = (TextView) layoutInflaterFrom.inflate(l2.item_park_hours_row_content, (ViewGroup) this.extraHourItemsContainer, false);
                textView2.setText(str);
                if (experienceScheduleCtaA != null) {
                    j(strC, textView, experienceScheduleCtaA);
                }
                this.extraHourItemsContainer.addView(textView2);
            }
            this.extraHourItemsContainer.setVisibility(0);
        }

        void h() {
            this.extraHourItemsContainer.removeAllViews();
            this.extraHourItemsContainer.setVisibility(8);
            this.parkHoursStatusContainer.setVisibility(8);
        }

        void k(List<String> list) {
            n(list, n2.cb_park_hours_schedule_early_entry, Schedule.ScheduleType.EARLY_ENTRY);
        }

        void l(List<String> list) {
            n(list, n2.cb_park_hours_schedule_evening_entry, Schedule.ScheduleType.EVENING_ENTRY);
        }

        void m(List<String> list) {
            n(list, n2.cb_extra_magic_hours, Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        }

        void o(List<String> list) {
            n(list, n2.cb_extra_magic_morning_hours, Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
        }

        void p(List<String> list) {
            n(list, n2.cb_park_hopper_hours, Schedule.ScheduleType.PARK_HOPPING);
        }

        void q(com.disney.wdpro.facilityui.model.parkhours.e.a aVar) {
            if (aVar.c().isEmpty()) {
                return;
            }
            this.parkHoursStatusContainer.setVisibility(0);
            if (aVar.a() == null) {
                this.parkHoursStatusImage.setVisibility(8);
            } else {
                this.parkHoursStatusImage.setVisibility(0);
                com.disney.wdpro.support.extensions.a.b(this.parkHoursStatusImage, aVar.a(), (String) null, (String) null);
                this.parkHoursStatusImage.setTextColor(Color.parseColor(aVar.b()));
            }
            this.parkHoursStatusTitle.setText(aVar.c());
            this.parkHoursStatusTitle.setTextColor(Color.parseColor(aVar.d()));
        }

        void r(List<String> list) {
            n(list, n2.cb_special_ticketed_event, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        }
    }

    @Inject
    public e(Context context, com.disney.wdpro.facilityui.model.parkhours.c cVar, com.disney.wdpro.analytics.k kVar, y0 y0Var) {
        this.context = context;
        this.navigationProvider = cVar;
        this.analyticsHelper = kVar;
        this.parkHoursConfig = y0Var.getParkHoursConfig();
    }

    private void f(List<String> list, int i, com.disney.wdpro.support.accessibility.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        dVar.m(this.glueTextUtil.c(this.context.getString(i)));
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            dVar.m(it.next());
        }
    }

    private void i(com.disney.wdpro.facilityui.model.parkhours.e eVar, View view, int i, int i2) {
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(this.context).m(eVar.j()).m(eVar.i());
        f(eVar.d(), n2.cb_extra_magic_morning_hours, dVarM);
        f(eVar.c(), n2.cb_extra_magic_hours, dVarM);
        f(eVar.l(), n2.cb_special_ticketed_event, dVarM);
        f(eVar.f(), n2.cb_park_hopper_hours, dVarM);
        dVarM.j(i + 1, i2);
        view.setContentDescription(dVarM.toString());
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, com.disney.wdpro.commons.adapter.g gVar) {
        com.disney.wdpro.facilityui.model.parkhours.e eVar = (com.disney.wdpro.facilityui.model.parkhours.e) gVar;
        aVar.h();
        aVar.title.setText(eVar.j());
        aVar.hours.setText(eVar.i());
        aVar.o(eVar.d());
        aVar.m(eVar.c());
        aVar.k(eVar.a());
        aVar.l(eVar.b());
        aVar.r(eVar.l());
        aVar.p(eVar.f());
        aVar.q(eVar.m());
        aVar.parkImage.setText(eVar.g());
        if (aVar.title.getLineCount() <= 1 && aVar.extraHourItemsContainer.getVisibility() != 0) {
            aVar.parkImage.setGravity(17);
        } else {
            aVar.parkImage.setGravity(48);
        }
        i(eVar, ((RecyclerView.g0) aVar).itemView, aVar.getAdapterPosition(), eVar.k());
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup, this.navigationProvider);
    }

    public void j(p2 p2Var) {
        this.viewModel = p2Var;
    }
}
