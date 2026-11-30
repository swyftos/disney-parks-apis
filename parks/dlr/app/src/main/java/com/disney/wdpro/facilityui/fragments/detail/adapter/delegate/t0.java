package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import javax.inject.Inject;
import jo.PriceRangeItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class t0 implements com.disney.wdpro.commons.adapter.c<a, PriceRangeItem> {
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    public class a extends RecyclerView.g0 {
        TextView header;
        TextView subHeader;
        TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_module_three_line_facet, viewGroup, false));
            this.header = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_three_line_heading);
            this.value = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_three_line_middle);
            this.subHeader = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_three_line_sub_heading);
        }
    }

    @Inject
    public t0(Context context, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, PriceRangeItem priceRangeItem) {
        List<FacilityFacet> listG = priceRangeItem.getFinderDetailViewModel().g(ro.j.a.PRICE_RANGE);
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_facet_category_price_range_type));
        aVar.header.setText(strC);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.m(strC);
        dVar.m(com.disney.wdpro.facilityui.adapters.d.f(this.context, listG, true));
        if (listG.size() > 1) {
            String strF = com.google.common.base.l.k(" - ").f(com.google.common.collect.h1.t(listG, new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.s0
                public final Object apply(Object obj) {
                    return ((FacilityFacet) obj).getUrlFriendlyId();
                }
            }));
            if (!TextUtils.isEmpty(strF)) {
                aVar.value.setText(strF);
                aVar.subHeader.setVisibility(8);
            }
        } else {
            String[] strArrSplit = listG.get(0).getValue().split("\\(|\\)");
            if (strArrSplit.length > 0) {
                aVar.value.setText(strArrSplit[0].trim());
                aVar.subHeader.setVisibility(8);
            }
            if (strArrSplit.length > 1) {
                aVar.subHeader.setText(strArrSplit[1]);
                aVar.subHeader.setVisibility(0);
            }
        }
        ((RecyclerView.g0) aVar).itemView.setContentDescription(dVar.toString());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
