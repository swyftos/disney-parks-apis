package com.disney.wdpro.apcommerce.ui.adapters;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationButtonViewHolder extends ButtonAdapter.ButtonViewHolder {
    public TextView affiliationTextView;

    public AffiliationButtonViewHolder(ViewGroup viewGroup, int i, ButtonAdapter.ButtonAdapterListener buttonAdapterListener, int i2) {
        super(viewGroup, i, buttonAdapterListener, i2);
        this.affiliationTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_affiliation_title);
    }
}
