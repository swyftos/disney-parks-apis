package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class q implements com.disney.wdpro.commons.adapter.c<a, com.disney.wdpro.facilityui.model.parkhours.l> {
    private final Context context;

    public class a extends RecyclerView.g0 {
        private final TextView headerText;

        a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.today_item_header, viewGroup, false));
            ((RecyclerView.g0) this).itemView.setPadding(q.this.context.getResources().getDimensionPixelSize(g2.park_hours_margin_left), ((RecyclerView.g0) this).itemView.getPaddingTop(), ((RecyclerView.g0) this).itemView.getPaddingRight(), ((RecyclerView.g0) this).itemView.getPaddingBottom());
            this.headerText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_item_header);
        }
    }

    @Inject
    public q(Context context) {
        this.context = context;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, com.disney.wdpro.facilityui.model.parkhours.l lVar) {
        aVar.headerText.setText(lVar.c());
        aVar.headerText.setTextColor(androidx.core.content.a.getColor(((RecyclerView.g0) aVar).itemView.getContext(), lVar.b()));
        ((RecyclerView.g0) aVar).itemView.setContentDescription(lVar.a(this.context));
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
