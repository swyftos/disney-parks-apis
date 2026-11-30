package com.disney.wdpro.apcommerce.ui.adapters;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.viewholders.BaseCardItemViewHolder;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SimpleCardDelegateAdapter<VH extends BaseCardItemViewHolder, T extends AnnualPassItem> extends BaseCardDelegateAdapter<VH, T> {
    public SimpleCardDelegateAdapter(int i, BaseCardDelegateAdapter.AnnualPassCardListener annualPassCardListener, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        super(i, annualPassCardListener, passesResourceManager, remoteConfiguration, aVar);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter
    public void onBindViewHolder(VH vh, T t) {
        super.onBindViewHolder(vh, t);
        Context context = vh.getContext();
        vh.frontCardView.setRotationViewDrawable(androidx.core.content.a.getDrawable(context, R.drawable.ic_det_info_blue));
        vh.frontCardView.setCardBackgroundColor(androidx.core.content.a.getColor(context, R.color.panel_gray));
        vh.frontCardView.setTextColor(androidx.core.content.a.getColor(context, R.color.dark_blue));
        vh.frontCardView.setLayoutColor(androidx.core.content.a.getColor(context, R.color.white));
        vh.backCardView.setCardBackgroundColor(androidx.core.content.a.getColor(context, R.color.panel_gray));
        vh.backCardView.setSelectButtonLayoutVisibility(8);
    }
}
