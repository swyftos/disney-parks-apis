package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.CustomItemPicker;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes28.dex */
public class ItemPickerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ItemPickerViewHolder, PartyMixItem>, com.disney.wdpro.commons.adapter.a<ItemPickerViewHolder, PartyMixItem> {
    private ItemPickerViewHolder holder;
    private ItemPickerListener listener;
    private Locale locale;

    public interface ItemPickerListener {
        void onItemPickerValueChanged(int i, int i2);
    }

    public class ItemPickerViewHolder extends RecyclerView.g0 {
        private CustomItemPicker customItemPicker;

        public ItemPickerViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_party_picker, viewGroup, false));
            CustomItemPicker customItemPickerFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.item_picker);
            this.customItemPicker = customItemPickerFindViewById;
            customItemPickerFindViewById.v();
            this.customItemPicker.j(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ItemPickerDelegateAdapter.ItemPickerViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition = ItemPickerViewHolder.this.getAdapterPosition();
                    if (ItemPickerDelegateAdapter.this.listener == null || adapterPosition == -1) {
                        return;
                    }
                    ItemPickerDelegateAdapter.this.listener.onItemPickerValueChanged(adapterPosition, ItemPickerViewHolder.this.customItemPicker.getValue());
                }
            });
        }
    }

    public ItemPickerDelegateAdapter(ItemPickerListener itemPickerListener, Locale locale) {
        this.listener = itemPickerListener;
        this.locale = locale;
    }

    private String getItemCopyForAccessibility(Resources resources) {
        return resources.getString(R.string.accessibility_item_for_copy, resources.getString(R.string.ticket_sales_configure_tickets_party_mix_accessibility));
    }

    private String getItemPrice(ItemPickerViewHolder itemPickerViewHolder, PartyMixItem partyMixItem) {
        return ((RecyclerView.g0) itemPickerViewHolder).itemView.getContext().getString(R.string.ticket_sales_configure_tickets_commerce_party_mix_price_per_ticket, PriceUtils.formatCurrency(partyMixItem.getVisualPrice(), this.locale));
    }

    public boolean isPlusSignFocusedForItemPicker() {
        ItemPickerViewHolder itemPickerViewHolder = this.holder;
        if (itemPickerViewHolder == null || ((RecyclerView.g0) itemPickerViewHolder).itemView.findViewById(R.id.plus_button) == null) {
            return false;
        }
        return ((RecyclerView.g0) this.holder).itemView.findViewById(R.id.plus_button).isAccessibilityFocused();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ItemPickerViewHolder itemPickerViewHolder, PartyMixItem partyMixItem) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) itemPickerViewHolder).itemView.getContext());
        dVar.f(getItemCopyForAccessibility(((RecyclerView.g0) itemPickerViewHolder).itemView.getContext().getResources()));
        dVar.f(TicketCommerceAccessibilityUtils.getAgeGroupForAccessibility(((RecyclerView.g0) itemPickerViewHolder).itemView.getContext().getResources(), partyMixItem.getAgeGroupText()));
        dVar.m(getItemPrice(itemPickerViewHolder, partyMixItem));
        itemPickerViewHolder.customItemPicker.setItemContentDescription(dVar.toString());
        itemPickerViewHolder.customItemPicker.setPluralsRes(R.plurals.accessibility_tickets_for_picker);
        itemPickerViewHolder.customItemPicker.w();
    }

    public ItemPickerViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ItemPickerViewHolder(viewGroup);
    }

    public void onBindViewHolder(ItemPickerViewHolder itemPickerViewHolder, PartyMixItem partyMixItem) {
        itemPickerViewHolder.customItemPicker.m(partyMixItem.getValue());
        itemPickerViewHolder.customItemPicker.setItemName(partyMixItem.getAgeGroupText());
        itemPickerViewHolder.customItemPicker.t(getItemPrice(itemPickerViewHolder, partyMixItem));
        itemPickerViewHolder.customItemPicker.setMaxItemNumber(partyMixItem.getMaxItemQuantity());
        itemPickerViewHolder.customItemPicker.w();
        if (partyMixItem.getValue() <= partyMixItem.getMaxItemQuantity()) {
            itemPickerViewHolder.customItemPicker.setPlusButtonEnabled(partyMixItem.isEnabled());
        }
        itemPickerViewHolder.customItemPicker.setMinusButtonEnabled(partyMixItem.getValue() > 0);
        this.holder = itemPickerViewHolder;
    }
}
