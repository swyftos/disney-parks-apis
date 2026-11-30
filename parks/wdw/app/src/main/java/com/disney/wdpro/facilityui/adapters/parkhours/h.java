package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.activities.ParkHoursActivity;
import com.disney.wdpro.facilityui.i2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.common.collect.t1;
import com.squareup.picasso.Picasso;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements com.disney.wdpro.commons.adapter.c<a, com.disney.wdpro.commons.adapter.g> {
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final Context context;
    private p2 viewModel;

    public class a extends RecyclerView.g0 implements View.OnClickListener {
        private String facilityId;
        private final TextView hoursTextView;
        private final CircleImageView imageView;
        private boolean isRefurb;
        private final TextView subTitle;
        private final TextView title;
        private String type;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(h.this.c(), viewGroup, false));
            this.imageView = ((RecyclerView.g0) this).itemView.findViewById(k2.event_image);
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.event_title);
            this.subTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.event_subtitle);
            this.hoursTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.event_hours);
            ((RecyclerView.g0) this).itemView.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.viewModel.U(this.facilityId);
            h.this.analyticsHelper.e(ParkHoursActivity.TODAY_EVENT_DETAILS, new Map.Entry[]{t1.m(OlciAnalyticsUtils.LINK_CATEGORY_KEY, ParkHoursActivity.TIMES_GUIDE), t1.m("entity.type", this.type), t1.m(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, this.title.getText().toString()), t1.m("location", this.subTitle.getText().toString()), t1.m(OlciAnalyticsUtils.ONE_SOURCE_ID_KEY, this.facilityId.split(";")[0]), t1.m("refurb", this.isRefurb ? "1" : "0")});
        }
    }

    public h(Context context, com.disney.wdpro.analytics.k kVar) {
        this.context = context;
        this.analyticsHelper = kVar;
    }

    public abstract int c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, com.disney.wdpro.commons.adapter.g gVar) {
        com.disney.wdpro.facilityui.model.parkhours.f fVar = (com.disney.wdpro.facilityui.model.parkhours.f) gVar;
        aVar.facilityId = fVar.b().getId();
        aVar.type = fVar.e();
        aVar.title.setText(fVar.b().getName());
        aVar.isRefurb = fVar instanceof com.disney.wdpro.facilityui.model.parkhours.a;
        String list = fVar.b().getLocations().getList();
        if (TextUtils.isEmpty(list)) {
            aVar.subTitle.setVisibility(8);
        } else {
            aVar.subTitle.setVisibility(0);
            aVar.subTitle.setText(list);
        }
        String strC = fVar.c();
        if (TextUtils.isEmpty(strC)) {
            aVar.hoursTextView.setVisibility(8);
        } else {
            aVar.hoursTextView.setVisibility(0);
            aVar.hoursTextView.setText(strC);
        }
        if (fVar instanceof com.disney.wdpro.facilityui.model.parkhours.n) {
            List<Schedule> listB = this.viewModel.B(aVar.facilityId, ((com.disney.wdpro.facilityui.model.parkhours.n) fVar).g());
            if (!listB.isEmpty()) {
                Iterator<Schedule> it = listB.iterator();
                while (it.hasNext()) {
                    if (it.next().getType() == Schedule.ScheduleType.SPECIAL_TICKETING_EVENT) {
                        aVar.hoursTextView.setVisibility(0);
                        aVar.hoursTextView.setText(com.disney.wdpro.commons.utils.m.a(this.context.getText(o2.park_hours_schedule_special_ticketed_event).toString()));
                    }
                }
            }
        }
        Picasso.get().load(fVar.b().getListImageUrl()).placeholder(i2.icon_attractions_blue_bg).into(aVar.imageView);
        ((RecyclerView.g0) aVar).itemView.setContentDescription(fVar.a(this.context));
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    public void f(p2 p2Var) {
        this.viewModel = p2Var;
    }
}
