package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.content.res.Resources;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.views.RichTextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.UpgradeItem;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.disney.wdpro.ticketcommerce.ui.util.TicketCustomizationUtils;
import com.disney.wdpro.ticketcommerce.util.DescriptionUtil;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;
import com.google.common.base.y;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ItemUpgradeDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ItemUpgradeViewHolder, UpgradeItem>, com.disney.wdpro.commons.adapter.a<ItemUpgradeViewHolder, UpgradeItem> {
    private com.disney.wdpro.support.accessibility.e<UpgradeItem> accessibilityProvider;
    private DescriptionSpannableListener clickableSpanListener;
    private ItemUpgradeListener listener;

    public interface ItemUpgradeListener {
        void onDescriptionSelected(GeneralDynamicDescription generalDynamicDescription);

        void onItemUpgradeSelected(int i);
    }

    public class ItemUpgradeViewHolder extends RecyclerView.g0 {
        private RichTextView description;
        private TextView price;
        private LinearLayout pricePerCountLayout;
        private RadioButton radioButton;
        private RelativeLayout upgradeItemPriceLayout;

        public ItemUpgradeViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_upgrade_your_ticket, viewGroup, false));
            this.radioButton = (RadioButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.radio_button_upgrade_item);
            this.description = ((RecyclerView.g0) this).itemView.findViewById(R.id.upgrade_item_description);
            this.price = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.upgrade_total_price);
            this.pricePerCountLayout = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.upgrade_price_per_count_layout);
            this.upgradeItemPriceLayout = (RelativeLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.upgrade_item_price_layout);
            this.description.setMovementMethod(LinkMovementMethod.getInstance());
            this.radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ItemUpgradeDelegateAdapter.ItemUpgradeViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition = ItemUpgradeViewHolder.this.getAdapterPosition();
                    if (ItemUpgradeDelegateAdapter.this.listener == null || adapterPosition == -1) {
                        return;
                    }
                    ItemUpgradeDelegateAdapter.this.listener.onItemUpgradeSelected(adapterPosition);
                }
            });
        }
    }

    public ItemUpgradeDelegateAdapter(ItemUpgradeListener itemUpgradeListener, com.disney.wdpro.support.accessibility.e<UpgradeItem> eVar) {
        this.listener = itemUpgradeListener;
        this.accessibilityProvider = eVar;
    }

    private void handleDescription(ItemUpgradeViewHolder itemUpgradeViewHolder, UpgradeItem upgradeItem) {
        this.clickableSpanListener = new DescriptionSpannableListener(((RecyclerView.g0) itemUpgradeViewHolder).itemView.getContext()) { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ItemUpgradeDelegateAdapter.1
            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener
            protected void onClickDescriptionLink() {
                ItemUpgradeDelegateAdapter.this.listener.onDescriptionSelected(getGeneralDynamicDescription());
            }
        };
        if (upgradeItem.getGeneralDynamicDescription() == null || y.b(upgradeItem.getGeneralDynamicDescription().getDescription())) {
            itemUpgradeViewHolder.description.setText(upgradeItem.getDescription());
        } else {
            itemUpgradeViewHolder.description.setText(DescriptionUtil.createSpannableString(upgradeItem.getGeneralDynamicDescription(), this.clickableSpanListener));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolderAccessibility$0(UpgradeItem upgradeItem, View view) {
        this.listener.onDescriptionSelected(upgradeItem.getGeneralDynamicDescription());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ItemUpgradeViewHolder itemUpgradeViewHolder, final UpgradeItem upgradeItem) {
        Context context = ((RecyclerView.g0) itemUpgradeViewHolder).itemView.getContext();
        if (!com.disney.wdpro.support.util.b.u(context).w()) {
            itemUpgradeViewHolder.description.setClickable(false);
            return;
        }
        Resources resources = ((RecyclerView.g0) itemUpgradeViewHolder).itemView.getResources();
        com.disney.wdpro.support.accessibility.f fVar = new com.disney.wdpro.support.accessibility.f(this.accessibilityProvider, upgradeItem);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.m(itemUpgradeViewHolder.radioButton.getText().toString()).m(fVar.a(context));
        itemUpgradeViewHolder.radioButton.setContentDescription(dVar.toString());
        if (upgradeItem.hasLink()) {
            itemUpgradeViewHolder.description.setContentDescription(context.getString(R.string.accessibility_link_format, itemUpgradeViewHolder.description.getText().toString()));
        }
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(context);
        if (itemUpgradeViewHolder.price.getVisibility() == 0) {
            dVar2.m(TicketCommerceAccessibilityUtils.getUpgradeItemPriceForAccessibility(resources, itemUpgradeViewHolder.price.getText().toString()));
            int childCount = itemUpgradeViewHolder.pricePerCountLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                PricePerCountItem pricePerCountItem = upgradeItem.getPricePerCountItems().get(i);
                if (TicketCustomizationUtils.areAgeGroupsSamePrice(upgradeItem)) {
                    dVar2.m(TicketCommerceAccessibilityUtils.getUpgradeItemPricePerTicketForAccessibility(resources, pricePerCountItem.getFormattedPrice(), upgradeItem.getTitle()));
                } else {
                    dVar2.m(TicketCommerceAccessibilityUtils.getUpgradeItemPircePerAgeGroupForAccessibility(resources, pricePerCountItem.getCount(), pricePerCountItem.getAgeGroupText(), pricePerCountItem.getFormattedPrice(), upgradeItem.getTitle()));
                }
            }
        }
        itemUpgradeViewHolder.upgradeItemPriceLayout.setContentDescription(dVar2.toString());
        itemUpgradeViewHolder.description.setClickable(true);
        itemUpgradeViewHolder.description.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onBindViewHolderAccessibility$0(upgradeItem, view);
            }
        });
    }

    public ItemUpgradeViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ItemUpgradeViewHolder(viewGroup);
    }

    public void onBindViewHolder(ItemUpgradeViewHolder itemUpgradeViewHolder, UpgradeItem upgradeItem) {
        Context context = ((RecyclerView.g0) itemUpgradeViewHolder).itemView.getContext();
        handleDescription(itemUpgradeViewHolder, upgradeItem);
        itemUpgradeViewHolder.radioButton.setText(TextUtils.createSpannedFromHtml(upgradeItem.getTitle()));
        itemUpgradeViewHolder.radioButton.setChecked(upgradeItem.isSelected());
        itemUpgradeViewHolder.price.setText(TicketCustomizationUtils.buildPriceText(context, upgradeItem));
        itemUpgradeViewHolder.price.setVisibility(upgradeItem.getPrice() != null ? 0 : 8);
        itemUpgradeViewHolder.pricePerCountLayout.removeAllViews();
        if (upgradeItem.getPricePerCountItems() != null && !upgradeItem.getPricePerCountItems().isEmpty()) {
            if (TicketCustomizationUtils.areAgeGroupsSamePrice(upgradeItem)) {
                itemUpgradeViewHolder.pricePerCountLayout.addView(TicketCustomizationUtils.createPartyMixPriceInfoTv(context, TicketCustomizationUtils.buildPricePerCountTextForSamePrice(context, upgradeItem.getPricePerCountItems().get(0))));
            } else {
                Iterator<PricePerCountItem> it = upgradeItem.getPricePerCountItems().iterator();
                while (it.hasNext()) {
                    itemUpgradeViewHolder.pricePerCountLayout.addView(TicketCustomizationUtils.createPartyMixPriceInfoTv(context, TicketCustomizationUtils.buildPricePerCountText(context, it.next())));
                }
            }
        }
        itemUpgradeViewHolder.upgradeItemPriceLayout.setVisibility((upgradeItem.getPrice() == null && upgradeItem.getPricePerCountItems() == null) ? 8 : 0);
    }
}
