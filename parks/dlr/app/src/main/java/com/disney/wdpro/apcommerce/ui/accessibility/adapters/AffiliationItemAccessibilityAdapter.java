package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.affiliation.AffiliationItemAdapter;
import com.disney.wdpro.apcommerce.ui.model.AffiliationItem;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.accessibility.f;
import com.disney.wdpro.support.util.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationItemAccessibilityAdapter implements a<AffiliationItemAdapter.AffiliationViewHolder, AffiliationItem> {
    private e<AffiliationItem> accessibilityProvider;

    public AffiliationItemAccessibilityAdapter(e<AffiliationItem> eVar) {
        this.accessibilityProvider = eVar;
    }

    public void onBindViewHolderAccessibility(AffiliationItemAdapter.AffiliationViewHolder affiliationViewHolder, AffiliationItem affiliationItem) {
        ((RecyclerView.g0) affiliationViewHolder).itemView.setImportantForAccessibility(1);
        affiliationViewHolder.radioButton.setImportantForAccessibility(2);
        Context context = ((RecyclerView.g0) affiliationViewHolder).itemView.getContext();
        if (b.r(context).t()) {
            d dVar = new d(context);
            dVar.f(affiliationViewHolder.title.getText().toString());
            if (affiliationViewHolder.description.getVisibility() == 0) {
                dVar.m(affiliationViewHolder.description.getText().toString());
            }
            dVar.a(affiliationViewHolder.radioButton.isChecked() ? R.string.ap_commerce_affiliation_screen_radio_button_selected : R.string.ap_commerce_affiliation_screen_radio_button_unselected);
            f fVar = new f(this.accessibilityProvider, affiliationItem);
            fVar.b(dVar.toString());
            b.g(((RecyclerView.g0) affiliationViewHolder).itemView, fVar.a(context));
        }
    }
}
