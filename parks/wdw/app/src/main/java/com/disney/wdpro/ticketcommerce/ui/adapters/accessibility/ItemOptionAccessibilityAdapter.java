package com.disney.wdpro.ticketcommerce.ui.adapters.accessibility;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.accessibility.f;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.ItemOptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.OptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.UpgradeItem;
import com.disney.wdpro.ticketcommerce.ui.util.TicketCustomizationUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;

/* JADX INFO: loaded from: classes28.dex */
public class ItemOptionAccessibilityAdapter implements com.disney.wdpro.commons.adapter.a<ItemOptionDelegateAdapter.ItemOptionViewHolder, OptionItem> {
    private e<UpgradeItem> accessibilityProvider;

    public ItemOptionAccessibilityAdapter(e<UpgradeItem> eVar) {
        this.accessibilityProvider = eVar;
    }

    public void onBindViewHolderAccessibility(final ItemOptionDelegateAdapter.ItemOptionViewHolder itemOptionViewHolder, final OptionItem optionItem) {
        Context context = ((RecyclerView.g0) itemOptionViewHolder).itemView.getContext();
        Resources resources = ((RecyclerView.g0) itemOptionViewHolder).itemView.getResources();
        d dVar = new d(context);
        dVar.m(optionItem.getTitle());
        dVar.m(optionItem.getFormattedPrice());
        itemOptionViewHolder.getCheckBox().setContentDescription(dVar.toString());
        b.u(context).m(itemOptionViewHolder.getCheckBox(), new f(this.accessibilityProvider, optionItem));
        d dVar2 = new d(context);
        if (optionItem.getPricePerCountItems() != null && !optionItem.getPricePerCountItems().isEmpty()) {
            if (TicketCustomizationUtils.areAgeGroupsSamePrice(optionItem)) {
                dVar2.m(optionItem.getFormattedPrice());
                dVar2.m(TicketCommerceAccessibilityUtils.getTotalPriceTextForSamePriceAccessibility(resources, optionItem.getPricePerCountItems().get(0).getFormattedPrice(), optionItem.getTitle()));
            } else {
                for (PricePerCountItem pricePerCountItem : optionItem.getPricePerCountItems()) {
                    dVar2.m(TicketCommerceAccessibilityUtils.getAddOptionItemPricePerAgeGroupForAccessibility(resources, pricePerCountItem.getCount(), pricePerCountItem.getAgeGroupText(), pricePerCountItem.getFormattedPrice()));
                }
                dVar2.m(TicketCommerceAccessibilityUtils.getTotalPriceTextForDifferentPriceAccessibility(resources, optionItem.getFormattedPrice(), optionItem.getTitle()));
            }
        }
        itemOptionViewHolder.getPriceLayout().setContentDescription(dVar2.toString());
        if (b.u(context).w()) {
            if (optionItem.hasLink()) {
                itemOptionViewHolder.getDescription().setClickable(true);
                itemOptionViewHolder.getDescription().setContentDescription(context.getString(R.string.accessibility_link_format, optionItem.getGeneralDynamicDescription().getDescription()));
                itemOptionViewHolder.getDescription().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.accessibility.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        itemOptionViewHolder.getListener().onDescriptionSelected(optionItem.getGeneralDynamicDescription());
                    }
                });
            }
            itemOptionViewHolder.getCheckBox().setFocusable(true);
            itemOptionViewHolder.getCheckBox().setFocusableInTouchMode(true);
        }
    }
}
