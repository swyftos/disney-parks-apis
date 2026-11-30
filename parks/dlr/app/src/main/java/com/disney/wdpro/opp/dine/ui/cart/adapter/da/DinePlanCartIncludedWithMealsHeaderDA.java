package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanCartIncludedWithMealsHeaderDA extends f<Model> {
    public static final int VIEW_TYPE = 2020;

    public static class Model extends com.disney.wdpro.fnb.commons.adapter.b {
        private final int totalItemsAccessibility;

        public Model(int i) {
            this.totalItemsAccessibility = i;
        }

        public int getTotalItemsAccessibility() {
            return this.totalItemsAccessibility;
        }

        public int getViewType() {
            return 2020;
        }
    }

    public DinePlanCartIncludedWithMealsHeaderDA(Integer num) {
        super(num.intValue());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }
}
