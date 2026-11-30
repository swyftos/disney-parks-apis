package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class LoaderDA extends f<com.disney.wdpro.fnb.commons.adapter.b> {
    public static final com.disney.wdpro.fnb.commons.adapter.b ITEM = new com.disney.wdpro.fnb.commons.adapter.b() { // from class: com.disney.wdpro.opp.dine.ui.cart.adapter.da.LoaderDA.1
        public int getViewType() {
            return 2040;
        }
    };
    public static final int VIEW_TYPE = 2040;

    public LoaderDA() {
        super(R.layout.opp_dine_loader);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public LoaderDA(boolean z) {
        super(z ? R.layout.opp_dine_full_screen_centered_loader : R.layout.opp_dine_loader);
    }
}
