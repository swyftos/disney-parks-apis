package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.viewholders.CardItemViewHolder;
import com.disney.wdpro.apcommerce.ui.views.AnnualPassCardBackView;
import com.disney.wdpro.apcommerce.ui.views.AnnualPassCardFrontView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.accessibility.f;
import com.disney.wdpro.support.util.b;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AnnualPassAccessibilityAdapter implements a<CardItemViewHolder, AnnualPassItem> {
    private e<AnnualPassItem> accessibilityProvider;
    private PassesResourceManager passesResourceManager;

    public AnnualPassAccessibilityAdapter(e<AnnualPassItem> eVar, PassesResourceManager passesResourceManager) {
        this.accessibilityProvider = eVar;
        this.passesResourceManager = passesResourceManager;
    }

    private String getAnnualPassBackViewContentDescription(AnnualPassCardBackView annualPassCardBackView, Context context) {
        ArrayList<TextView> arrayListI = n1.i();
        arrayListI.add(annualPassCardBackView.name);
        arrayListI.add(annualPassCardBackView.admissionDays);
        arrayListI.add(annualPassCardBackView.disclaimersPolicies);
        arrayListI.add(annualPassCardBackView.paymentDescription);
        arrayListI.add(annualPassCardBackView.subtotalPrice);
        arrayListI.add(annualPassCardBackView.subtotalPriceMonth);
        arrayListI.add(annualPassCardBackView.depositView);
        arrayListI.add(annualPassCardBackView.discountPercentage);
        d dVar = new d(context);
        for (TextView textView : arrayListI) {
            if (textView != null && textView.getVisibility() == 0) {
                if (textView.getContentDescription() == null || y.b(textView.getContentDescription().toString())) {
                    dVar.m(textView.getText().toString());
                } else {
                    dVar.m(textView.getContentDescription().toString());
                }
            }
        }
        dVar.k(R.string.ap_select_label);
        return dVar.toString();
    }

    private String getAnnualPassContentDescription(AnnualPassCardFrontView annualPassCardFrontView, Context context) {
        ArrayList<TextView> arrayListI = n1.i();
        arrayListI.add(annualPassCardFrontView.name);
        arrayListI.add(annualPassCardFrontView.admissionDays);
        arrayListI.add(annualPassCardFrontView.paymentDescription);
        arrayListI.add(annualPassCardFrontView.subtotalPrice);
        arrayListI.add(annualPassCardFrontView.subtotalPriceMonth);
        arrayListI.add(annualPassCardFrontView.depositView);
        arrayListI.add(annualPassCardFrontView.discountPercentage);
        d dVar = new d(context);
        for (TextView textView : arrayListI) {
            if (textView != null && textView.getVisibility() == 0) {
                if (textView.getContentDescription() == null || y.b(textView.getContentDescription().toString())) {
                    dVar.m(textView.getText().toString());
                } else {
                    dVar.m(textView.getContentDescription().toString());
                }
            }
        }
        return dVar.toString();
    }

    public void onBindViewHolderAccessibility(CardItemViewHolder cardItemViewHolder, AnnualPassItem annualPassItem) {
        ((RecyclerView.g0) cardItemViewHolder).itemView.setImportantForAccessibility(2);
        Context context = ((RecyclerView.g0) cardItemViewHolder).itemView.getContext();
        String annualPassContentDescription = getAnnualPassContentDescription(cardItemViewHolder.frontCardView, context);
        f fVar = new f(this.accessibilityProvider, annualPassItem);
        fVar.b(context.getString(R.string.ap_commerce_change_pass_item_accessibility));
        fVar.c(annualPassContentDescription);
        b.g(cardItemViewHolder.frontCardView, fVar.a(context));
        AnnualPassCardBackView annualPassCardBackView = cardItemViewHolder.backCardView;
        b.g(annualPassCardBackView, getAnnualPassBackViewContentDescription(annualPassCardBackView, context));
        cardItemViewHolder.backCardView.setSelectButtonLayoutContentDescription(new d(context).a(R.string.ap_select_label).f(cardItemViewHolder.backCardView.name.getText().toString()).m(context.getString(R.string.accessibility_button_suffix)).toString());
        PassesResourceManager passesResourceManager = this.passesResourceManager;
        if (passesResourceManager != null) {
            cardItemViewHolder.frontCardView.getRotateView().setContentDescription(passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.MORE_DETAILS).replace("[pass]", cardItemViewHolder.frontCardView.name.getText().toString()));
        }
    }
}
