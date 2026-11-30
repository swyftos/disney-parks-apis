package com.disney.wdpro.opp.dine.review.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class PromotionsLoaderDA extends com.disney.wdpro.commons.adapter.f<com.disney.wdpro.fnb.commons.adapter.b> {
    public static final com.disney.wdpro.fnb.commons.adapter.b ITEM = new com.disney.wdpro.fnb.commons.adapter.b() { // from class: com.disney.wdpro.opp.dine.review.adapter.PromotionsLoaderDA.1
        public int getViewType() {
            return PromotionsLoaderDA.VIEW_TYPE;
        }
    };
    public static final int VIEW_TYPE = 4002;

    public PromotionsLoaderDA() {
        super(R.layout.opp_dine_review_promos_loader);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }
}
