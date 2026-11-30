package com.disney.wdpro.apcommerce.ui.adapters;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AffiliationButtonItem;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationButtonAdapter extends ButtonAdapter<AffiliationButtonViewHolder, AffiliationButtonItem> {
    private final PassesResourceManager passesResourceManager;

    public AffiliationButtonAdapter(int i, int i2, ButtonAdapter.ButtonAdapterListener buttonAdapterListener, PassesResourceManager passesResourceManager) {
        super(i, i2, buttonAdapterListener);
        this.passesResourceManager = passesResourceManager;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter
    public AffiliationButtonViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new AffiliationButtonViewHolder(viewGroup, this.layoutId, this.buttonAdapterListener, this.buttonId);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter
    public void onBindViewHolder(AffiliationButtonViewHolder affiliationButtonViewHolder, AffiliationButtonItem affiliationButtonItem) {
        super.onBindViewHolder(affiliationButtonViewHolder, affiliationButtonItem);
        String affiliationId = affiliationButtonItem.getAffiliationId();
        String affiliation = y.b(affiliationId) ? null : this.passesResourceManager.getAffiliation(affiliationId, PassesResourceConstants.AffiliationConstants.NAME);
        TextView textView = affiliationButtonViewHolder.affiliationTextView;
        if (y.b(affiliation)) {
            affiliation = affiliationButtonItem.getAffiliationText();
        }
        textView.setText(affiliation);
    }
}
