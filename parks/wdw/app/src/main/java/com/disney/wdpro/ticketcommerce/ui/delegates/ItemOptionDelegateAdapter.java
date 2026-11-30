package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.views.RichTextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener;
import com.disney.wdpro.ticketcommerce.ui.model.OptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.util.TicketCustomizationUtils;
import com.disney.wdpro.ticketcommerce.util.DescriptionUtil;
import com.google.common.base.y;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ItemOptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ItemOptionViewHolder, OptionItem> {
    private DescriptionSpannableListener clickableSpanListener;
    private ItemOptionListener listener;

    public interface ItemOptionListener {
        void onDescriptionSelected(GeneralDynamicDescription generalDynamicDescription);

        void onItemOptionSelected(int i);
    }

    public class ItemOptionViewHolder extends RecyclerView.g0 {
        private final CheckBox checkBox;
        private final RichTextView description;
        private final TextView price;
        public final RelativeLayout priceLayout;
        private final LinearLayout pricePerCountLayout;
        private final TextView subDescription;

        public ItemOptionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_add_options_section, viewGroup, false));
            CheckBox checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_option_item);
            this.checkBox = checkBox;
            RichTextView richTextViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.option_item_description);
            this.description = richTextViewFindViewById;
            this.price = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.add_options_total_price);
            this.pricePerCountLayout = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.add_options_price_per_count_layout);
            this.priceLayout = (RelativeLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.add_options_price_layout);
            this.subDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.flex_option_zero_price_description);
            richTextViewFindViewById.setMovementMethod(LinkMovementMethod.getInstance());
            checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ItemOptionDelegateAdapter.ItemOptionViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition = ItemOptionViewHolder.this.getAdapterPosition();
                    if (ItemOptionDelegateAdapter.this.listener == null || adapterPosition == -1) {
                        return;
                    }
                    ItemOptionDelegateAdapter.this.listener.onItemOptionSelected(adapterPosition);
                }
            });
        }

        public CheckBox getCheckBox() {
            return this.checkBox;
        }

        public RichTextView getDescription() {
            return this.description;
        }

        public ItemOptionListener getListener() {
            return ItemOptionDelegateAdapter.this.listener;
        }

        public RelativeLayout getPriceLayout() {
            return this.priceLayout;
        }
    }

    public ItemOptionDelegateAdapter(ItemOptionListener itemOptionListener) {
        this.listener = itemOptionListener;
    }

    private void handleDescription(ItemOptionViewHolder itemOptionViewHolder, OptionItem optionItem) {
        this.clickableSpanListener = new DescriptionSpannableListener(((RecyclerView.g0) itemOptionViewHolder).itemView.getContext()) { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ItemOptionDelegateAdapter.1
            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener
            protected void onClickDescriptionLink() {
                ItemOptionDelegateAdapter.this.listener.onDescriptionSelected(getGeneralDynamicDescription());
            }
        };
        if (optionItem.getGeneralDynamicDescription() == null || y.b(optionItem.getGeneralDynamicDescription().getDescription())) {
            itemOptionViewHolder.description.setText(optionItem.getDescription());
        } else {
            itemOptionViewHolder.description.setText(DescriptionUtil.createSpannableString(optionItem.getGeneralDynamicDescription(), this.clickableSpanListener));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ItemOptionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ItemOptionViewHolder(viewGroup);
    }

    public void onBindViewHolder(ItemOptionViewHolder itemOptionViewHolder, OptionItem optionItem) {
        Context context = ((RecyclerView.g0) itemOptionViewHolder).itemView.getContext();
        handleDescription(itemOptionViewHolder, optionItem);
        itemOptionViewHolder.subDescription.setText(optionItem.getSubDescription());
        itemOptionViewHolder.subDescription.setVisibility((optionItem.getSubDescription() == null || optionItem.getSubDescription().isEmpty()) ? 8 : 0);
        itemOptionViewHolder.checkBox.setText(optionItem.getTitle());
        itemOptionViewHolder.checkBox.setChecked(optionItem.isSelected());
        itemOptionViewHolder.price.setText(TicketCustomizationUtils.buildPriceText(context, optionItem));
        itemOptionViewHolder.price.setVisibility(optionItem.getPrice() != null ? 0 : 8);
        itemOptionViewHolder.pricePerCountLayout.removeAllViews();
        if (optionItem.getPricePerCountItems() == null || optionItem.getPricePerCountItems().isEmpty()) {
            return;
        }
        Iterator<PricePerCountItem> it = optionItem.getPricePerCountItems().iterator();
        while (it.hasNext()) {
            itemOptionViewHolder.pricePerCountLayout.addView(TicketCustomizationUtils.createPartyMixPriceInfoTv(context, TicketCustomizationUtils.buildPricePerCountText(context, it.next())));
        }
    }
}
