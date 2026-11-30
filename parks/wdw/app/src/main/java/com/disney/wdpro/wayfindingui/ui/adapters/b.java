package com.disney.wdpro.wayfindingui.ui.adapters;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.adapters.d;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.event.g;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.manager.m;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.squareup.picasso.Picasso;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import r90.f;
import r90.h;

/* JADX INFO: loaded from: classes30.dex */
public class b extends RecyclerView.h<RecyclerView.g0> {
    private Context context;
    private final u facilityLocationRule;
    private v facilityStatusRule;
    private m facilityTypeContainer;
    private final l glueTextUtil;
    private final c suggestionListener;
    private x time;
    private i waitTimesEvent;
    private int lastPosition = 0;
    private int locationSource = 1;
    private final List<a> items = q1.i();

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.ui.adapters.b$b, reason: collision with other inner class name */
    private class ViewOnClickListenerC0008b extends RecyclerView.g0 implements View.OnClickListener {
        CircleImageView imageView;
        TextView park;
        TextView status;
        TextView time;
        TextView title;

        public ViewOnClickListenerC0008b(View view) {
            super(view);
            this.imageView = view.findViewById(f.facility_image);
            this.title = (TextView) view.findViewById(f.facility_title);
            this.park = (TextView) view.findViewById(f.facility_park);
            this.status = (TextView) view.findViewById(f.facility_status);
            this.time = (TextView) view.findViewById(f.facility_time);
            view.setOnClickListener(this);
        }

        private void c(a aVar, int i) {
            if (!aVar.isCurrentLocation) {
                b.this.suggestionListener.l(aVar.facilityId, i);
            } else {
                b.this.n0(false);
                b.this.suggestionListener.N(com.disney.wdpro.wayfindingui.dataModels.a.e(b.this.context, b.this.glueTextUtil), i);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            if (adapterPosition != -1) {
                c((a) b.this.items.get(adapterPosition), adapterPosition);
            }
        }
    }

    public interface c {
        void N(Facility facility, int i);

        boolean W();

        void l(String str, int i);
    }

    public b(Context context, c cVar, x xVar, v vVar, u uVar, m mVar, l lVar) {
        this.context = context;
        this.time = xVar;
        this.facilityStatusRule = vVar;
        this.facilityTypeContainer = mVar;
        this.facilityLocationRule = uVar;
        this.glueTextUtil = lVar;
        this.suggestionListener = cVar;
        f0();
    }

    private void addItems(List<a> list) {
        this.items.addAll(list);
    }

    private void f0() {
        if (this.suggestionListener.W()) {
            if (this.items.isEmpty() || !this.items.get(0).isCurrentLocation) {
                this.items.add(0, new a(com.disney.wdpro.wayfindingui.dataModels.a.e(this.context, this.glueTextUtil), null, true));
            }
        }
    }

    private void i0() {
        this.items.clear();
    }

    private List<a> j0(com.disney.wdpro.wayfindingui.manager.c.C0003c c0003c, boolean z) {
        ArrayList arrayListI = q1.i();
        for (Facility facility : c0003c.a()) {
            arrayListI.add(new a(facility, c0003c.b(facility.getId()), false, z));
        }
        return arrayListI;
    }

    private void k0() {
        this.items.isEmpty();
        notifyDataSetChanged();
        this.lastPosition = 0;
    }

    private void l0() {
        if (this.items.isEmpty() || !this.items.get(0).isCurrentLocation) {
            return;
        }
        this.items.remove(0);
    }

    private void m0(View view, int i) {
        if (i > this.lastPosition) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.fade_in);
            animationLoadAnimation.setDuration(750L);
            view.startAnimation(animationLoadAnimation);
            this.lastPosition = i;
        }
    }

    public void g0(com.disney.wdpro.wayfindingui.manager.c.C0003c c0003c, boolean z, boolean z2) {
        i0();
        if (z && this.suggestionListener.W()) {
            f0();
        }
        this.waitTimesEvent = c0003c.d();
        addItems(j0(c0003c, z2));
        k0();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public void h0(boolean z) {
        i0();
        n0(z);
    }

    public void n0(boolean z) {
        if (z) {
            f0();
        } else {
            l0();
        }
        k0();
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        a aVar = this.items.get(i);
        ViewOnClickListenerC0008b viewOnClickListenerC0008b = (ViewOnClickListenerC0008b) g0Var;
        viewOnClickListenerC0008b.title.setText(aVar.facilityName);
        g gVar = new g(aVar.schedules);
        gp.v vVar = new gp.v(aVar.facility, aVar.facility.getFacets(), this.facilityTypeContainer.d(aVar.facility));
        CharSequence charSequenceF = this.facilityStatusRule.f(vVar, this.waitTimesEvent, gVar);
        CharSequence charSequenceG = this.facilityStatusRule.g(vVar, this.waitTimesEvent, gVar);
        d.r(viewOnClickListenerC0008b.park, this.facilityLocationRule.c(vVar, this.locationSource));
        d.r(viewOnClickListenerC0008b.time, charSequenceG);
        d.r(viewOnClickListenerC0008b.status, charSequenceF);
        if (y.b(aVar.imageUrl)) {
            Picasso.get().load(aVar.placeHolderImage).into(viewOnClickListenerC0008b.imageView);
        } else {
            Picasso.get().load(aVar.imageUrl).placeholder(aVar.placeHolderImage).into(viewOnClickListenerC0008b.imageView);
        }
        m0(g0Var.itemView, i);
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewOnClickListenerC0008b(LayoutInflater.from(viewGroup.getContext()).inflate(h.item_location, viewGroup, false));
    }

    public void onViewDetachedFromWindow(RecyclerView.g0 g0Var) {
        g0Var.itemView.clearAnimation();
        super.onViewDetachedFromWindow(g0Var);
    }

    public static class a implements Serializable {
        private final Facility facility;
        private String facilityId;
        private final String facilityName;
        private String imageUrl;
        private final boolean isCurrentLocation;
        private String locationName;
        private final int placeHolderImage;
        private final List<Schedule> schedules;

        public a(Facility facility, List<Schedule> list, boolean z) {
            this.facility = facility;
            this.facilityName = facility.getName();
            this.isCurrentLocation = z;
            this.placeHolderImage = !z ? r90.d.icon_attractions_blue_bg : r90.d.list_current_location_thumb;
            this.schedules = list;
            if (z) {
                return;
            }
            this.locationName = facility.getLocations().getDetailsFromList();
            this.imageUrl = facility.getListImageUrl();
            this.facilityId = facility.getId();
        }

        public a(Facility facility, List<Schedule> list, boolean z, boolean z2) {
            this.facility = facility;
            this.facilityName = facility.getName();
            this.isCurrentLocation = z;
            this.placeHolderImage = !z ? r90.d.icon_attractions_blue_bg : r90.d.list_current_location_thumb;
            this.schedules = list;
            if (z) {
                return;
            }
            this.locationName = facility.getLocations().getDetailsFromList();
            this.imageUrl = facility.getListImageUrl();
            this.facilityId = facility.getId();
        }
    }
}
