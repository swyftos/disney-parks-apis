package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class j0 implements com.disney.wdpro.commons.adapter.c<a, yo.t> {
    protected final gp.j.a categoryType;
    protected final Context context;

    public class a extends RecyclerView.g0 {
        public TextView header;
        public TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.finderitem_row_facet, viewGroup, false));
            this.header = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finderitem_row_facet_header);
            this.value = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finderitem_row_facet_value);
        }
    }

    @Inject
    public j0(Context context, gp.j.a aVar) {
        this.categoryType = aVar;
        this.context = context;
    }

    @Override // 
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, yo.t tVar) {
        aVar.header.setText(tVar.b(this.categoryType));
        List<FacilityFacet> listA = tVar.a(this.categoryType);
        if (listA != null) {
            aVar.value.setText(com.disney.wdpro.facilityui.adapters.d.p(com.google.common.collect.k1.t(listA, new h0())));
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
