package com.disney.wdpro.secommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.ui.model.SpecialEventPartyMixItem;
import com.disney.wdpro.support.widget.CustomItemPicker;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class ItemPickerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ItemPickerViewHolder, SpecialEventPartyMixItem>, com.disney.wdpro.commons.adapter.a<ItemPickerViewHolder, SpecialEventPartyMixItem> {
    private ItemPickerListener listener;

    public interface ItemPickerListener {
        void onItemPickerValueChanged(int i, int i2);
    }

    public class ItemPickerViewHolder extends RecyclerView.g0 {
        private CustomItemPicker customItemPicker;

        public ItemPickerViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.se_item_party_picker, viewGroup, false));
            CustomItemPicker customItemPickerFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.item_picker);
            this.customItemPicker = customItemPickerFindViewById;
            customItemPickerFindViewById.v();
            this.customItemPicker.setPluralsRes(R.plurals.special_event_ticket_selected);
            this.customItemPicker.j(new View.OnClickListener() { // from class: com.disney.wdpro.secommerce.ui.delegates.ItemPickerDelegateAdapter.ItemPickerViewHolder.1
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

        public String setAgeGroupName(SpecialEventPartyMixItem specialEventPartyMixItem, boolean z) {
            String ageGroupText = specialEventPartyMixItem.getAgeGroupText();
            ageGroupText.getClass();
            switch (ageGroupText) {
                case "allAges":
                    return specialEventPartyMixItem.getAllAgesLabelString();
                case "adult":
                    return specialEventPartyMixItem.getAdultLabelString();
                case "child":
                    return z ? specialEventPartyMixItem.getChildLabelAccessibilityString() : specialEventPartyMixItem.getChildLabelString();
                default:
                    throw new RuntimeException("Cannot determine age group text!");
            }
        }
    }

    public ItemPickerDelegateAdapter(ItemPickerListener itemPickerListener) {
        this.listener = itemPickerListener;
    }

    private void disableTextSwitcherAnimation(TextSwitcher textSwitcher) {
        textSwitcher.setInAnimation(null);
        textSwitcher.setOutAnimation(null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ItemPickerViewHolder itemPickerViewHolder, SpecialEventPartyMixItem specialEventPartyMixItem) {
        itemPickerViewHolder.customItemPicker.w();
    }

    public ItemPickerViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ItemPickerViewHolder(viewGroup);
    }

    public void onBindViewHolder(ItemPickerViewHolder itemPickerViewHolder, SpecialEventPartyMixItem specialEventPartyMixItem) {
        disableTextSwitcherAnimation((TextSwitcher) itemPickerViewHolder.customItemPicker.findViewById(R.id.content_text_view));
        itemPickerViewHolder.customItemPicker.m(specialEventPartyMixItem.getValue());
        itemPickerViewHolder.customItemPicker.setItemName(itemPickerViewHolder.setAgeGroupName(specialEventPartyMixItem, false));
        itemPickerViewHolder.customItemPicker.setItemContentDescription(itemPickerViewHolder.setAgeGroupName(specialEventPartyMixItem, true));
        itemPickerViewHolder.customItemPicker.setMaxItemNumber(specialEventPartyMixItem.getMaxItemQuantity());
        itemPickerViewHolder.customItemPicker.w();
        if (specialEventPartyMixItem.getValue() <= specialEventPartyMixItem.getMaxItemQuantity()) {
            itemPickerViewHolder.customItemPicker.setPlusButtonEnabled(specialEventPartyMixItem.isEnabled());
        }
        itemPickerViewHolder.customItemPicker.setMinusButtonEnabled(specialEventPartyMixItem.getValue() > 0);
    }
}
