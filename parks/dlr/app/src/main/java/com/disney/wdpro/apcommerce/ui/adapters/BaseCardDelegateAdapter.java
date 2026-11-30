package com.disney.wdpro.apcommerce.ui.adapters;

import android.net.Uri;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.viewholders.BaseCardItemViewHolder;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class BaseCardDelegateAdapter<VH extends BaseCardItemViewHolder, T extends AnnualPassItem> implements com.disney.wdpro.commons.adapter.c<VH, T> {
    protected AnnualPassCardListener annualPassCardListener;
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    protected int layoutId;
    protected PassesResourceManager passesResourceManager;
    protected RemoteConfiguration remoteConfiguration;

    public interface AnnualPassCardListener {
        void onBackCardFlipped(int i);

        void onCardPositionClicked(int i);

        void onFrontCardFlipped(int i);

        void onLinkClicked(Uri uri);
    }

    protected BaseCardDelegateAdapter(int i, AnnualPassCardListener annualPassCardListener, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        this.layoutId = i;
        this.annualPassCardListener = annualPassCardListener;
        this.passesResourceManager = passesResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // 
    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new BaseCardItemViewHolder(viewGroup, this.layoutId, this.annualPassCardListener);
    }

    @Override // 
    public void onBindViewHolder(VH vh, T t) {
        vh.frontCardView.bindCard(t, this.annualPassCardListener, this.passesResourceManager);
        vh.backCardView.bindCard(t, this.annualPassCardListener, this.passesResourceManager);
    }
}
