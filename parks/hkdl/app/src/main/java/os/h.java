package os;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.common.collect.v0;
import com.squareup.picasso.v;
import iu.p2;
import java.util.Iterator;
import java.util.List;
import ls.h2;
import ls.j2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class h implements com.disney.wdpro.commons.adapter.c<a, com.disney.wdpro.commons.adapter.g> {
    private final qm.j analyticsHelper;
    private final Context context;
    private p2 viewModel;

    public class a extends RecyclerView.f0 implements View.OnClickListener {
        private String facilityId;
        private final TextView hoursTextView;
        private final CircleImageView imageView;
        private boolean isRefurb;
        private final TextView subTitle;
        private final TextView title;
        private String type;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(h.this.e(), viewGroup, false));
            this.imageView = ((RecyclerView.f0) this).itemView.findViewById(j2.event_image);
            this.title = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.event_title);
            this.subTitle = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.event_subtitle);
            this.hoursTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.event_hours);
            ((RecyclerView.f0) this).itemView.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.viewModel.h0(this.facilityId);
            h.this.analyticsHelper.e("TodayEventDetails", v0.k("link.category", "TimesGuide"), v0.k("entity.type", this.type), v0.k("page.detailname", this.title.getText().toString()), v0.k("location", this.subTitle.getText().toString()), v0.k("onesourceid", this.facilityId.split(";")[0]), v0.k("refurb", this.isRefurb ? HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR : HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR));
        }
    }

    public h(Context context, qm.j jVar) {
        this.context = context;
        this.analyticsHelper = jVar;
    }

    public abstract int e();

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, com.disney.wdpro.commons.adapter.g gVar) {
        cu.f fVar = (cu.f) gVar;
        aVar.facilityId = fVar.b().getId();
        aVar.type = fVar.e();
        aVar.title.setText(fVar.b().getName());
        aVar.isRefurb = fVar instanceof cu.a;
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
        if (fVar instanceof cu.n) {
            List<Schedule> listO = this.viewModel.O(aVar.facilityId, ((cu.n) fVar).g());
            if (!listO.isEmpty()) {
                Iterator<Schedule> it = listO.iterator();
                while (it.hasNext()) {
                    if (it.next().getType() == Schedule.ScheduleType.SPECIAL_TICKETING_EVENT) {
                        aVar.hoursTextView.setVisibility(0);
                        aVar.hoursTextView.setText(bp.m.a(this.context.getText(n2.park_hours_schedule_special_ticketed_event).toString()));
                    }
                }
            }
        }
        v.h().l(fVar.b().getListImageUrl()).o(h2.icon_attractions_blue_bg).i(aVar.imageView);
        ((RecyclerView.f0) aVar).itemView.setContentDescription(fVar.a(this.context));
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    public void h(p2 p2Var) {
        this.viewModel = p2Var;
    }
}
