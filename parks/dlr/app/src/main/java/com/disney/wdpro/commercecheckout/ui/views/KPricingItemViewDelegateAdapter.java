package com.disney.wdpro.commercecheckout.ui.views;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalItem;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u0011B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter$PricingModalItemViewHolder;", "Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalItem;", "Lcom/disney/wdpro/commons/adapter/a;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter$PricingModalItemViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter$PricingModalItemViewHolder;Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalItem;)V", "onBindViewHolderAccessibility", "PricingModalItemViewHolder", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingItemViewDelegateAdapter implements c<PricingModalItemViewHolder, KPricingModalItem>, com.disney.wdpro.commons.adapter.a<PricingModalItemViewHolder, KPricingModalItem> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR$\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR$\u0010\"\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR$\u0010%\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u000b\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter$PricingModalItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter;Landroid/view/ViewGroup;)V", "", "bind", "()V", "Landroid/widget/TextView;", "itemPriceChangeProductIcon", "Landroid/widget/TextView;", "getItemPriceChangeProductIcon", "()Landroid/widget/TextView;", "setItemPriceChangeProductIcon", "(Landroid/widget/TextView;)V", "itemPriceChangeProductTitle", "getItemPriceChangeProductTitle", "setItemPriceChangeProductTitle", "itemPriceChangeProductDescription", "getItemPriceChangeProductDescription", "setItemPriceChangeProductDescription", "itemPriceChangeNewPriceTitle", "getItemPriceChangeNewPriceTitle", "setItemPriceChangeNewPriceTitle", "itemPriceChangeNewPrice", "getItemPriceChangeNewPrice", "setItemPriceChangeNewPrice", "itemPriceChangeNewPriceDescription", "getItemPriceChangeNewPriceDescription", "setItemPriceChangeNewPriceDescription", "itemPriceChangeOldPriceTitle", "getItemPriceChangeOldPriceTitle", "setItemPriceChangeOldPriceTitle", "itemPriceChangeOldPrice", "getItemPriceChangeOldPrice", "setItemPriceChangeOldPrice", "itemPriceChangeOldPriceDescription", "getItemPriceChangeOldPriceDescription", "setItemPriceChangeOldPriceDescription", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PricingModalItemViewHolder extends RecyclerView.g0 {

        @Nullable
        private TextView itemPriceChangeNewPrice;

        @Nullable
        private TextView itemPriceChangeNewPriceDescription;

        @Nullable
        private TextView itemPriceChangeNewPriceTitle;

        @Nullable
        private TextView itemPriceChangeOldPrice;

        @Nullable
        private TextView itemPriceChangeOldPriceDescription;

        @Nullable
        private TextView itemPriceChangeOldPriceTitle;

        @Nullable
        private TextView itemPriceChangeProductDescription;

        @Nullable
        private TextView itemPriceChangeProductIcon;

        @Nullable
        private TextView itemPriceChangeProductTitle;
        final /* synthetic */ KPricingItemViewDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PricingModalItemViewHolder(@NotNull KPricingItemViewDelegateAdapter kPricingItemViewDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_pricing_modal_layout, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = kPricingItemViewDelegateAdapter;
        }

        public final void bind() {
            this.itemPriceChangeProductIcon = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_product_icon);
            this.itemPriceChangeProductTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_product_title);
            this.itemPriceChangeProductDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_product_description);
            this.itemPriceChangeNewPriceTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_new_price_title);
            this.itemPriceChangeNewPrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_new_price);
            this.itemPriceChangeNewPriceDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_new_price_description);
            this.itemPriceChangeOldPriceTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_old_price_title);
            this.itemPriceChangeOldPrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_old_price);
            this.itemPriceChangeOldPriceDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_price_change_old_price_description);
        }

        @Nullable
        public final TextView getItemPriceChangeNewPrice() {
            return this.itemPriceChangeNewPrice;
        }

        @Nullable
        public final TextView getItemPriceChangeNewPriceDescription() {
            return this.itemPriceChangeNewPriceDescription;
        }

        @Nullable
        public final TextView getItemPriceChangeNewPriceTitle() {
            return this.itemPriceChangeNewPriceTitle;
        }

        @Nullable
        public final TextView getItemPriceChangeOldPrice() {
            return this.itemPriceChangeOldPrice;
        }

        @Nullable
        public final TextView getItemPriceChangeOldPriceDescription() {
            return this.itemPriceChangeOldPriceDescription;
        }

        @Nullable
        public final TextView getItemPriceChangeOldPriceTitle() {
            return this.itemPriceChangeOldPriceTitle;
        }

        @Nullable
        public final TextView getItemPriceChangeProductDescription() {
            return this.itemPriceChangeProductDescription;
        }

        @Nullable
        public final TextView getItemPriceChangeProductIcon() {
            return this.itemPriceChangeProductIcon;
        }

        @Nullable
        public final TextView getItemPriceChangeProductTitle() {
            return this.itemPriceChangeProductTitle;
        }

        public final void setItemPriceChangeNewPrice(@Nullable TextView textView) {
            this.itemPriceChangeNewPrice = textView;
        }

        public final void setItemPriceChangeNewPriceDescription(@Nullable TextView textView) {
            this.itemPriceChangeNewPriceDescription = textView;
        }

        public final void setItemPriceChangeNewPriceTitle(@Nullable TextView textView) {
            this.itemPriceChangeNewPriceTitle = textView;
        }

        public final void setItemPriceChangeOldPrice(@Nullable TextView textView) {
            this.itemPriceChangeOldPrice = textView;
        }

        public final void setItemPriceChangeOldPriceDescription(@Nullable TextView textView) {
            this.itemPriceChangeOldPriceDescription = textView;
        }

        public final void setItemPriceChangeOldPriceTitle(@Nullable TextView textView) {
            this.itemPriceChangeOldPriceTitle = textView;
        }

        public final void setItemPriceChangeProductDescription(@Nullable TextView textView) {
            this.itemPriceChangeProductDescription = textView;
        }

        public final void setItemPriceChangeProductIcon(@Nullable TextView textView) {
            this.itemPriceChangeProductIcon = textView;
        }

        public final void setItemPriceChangeProductTitle(@Nullable TextView textView) {
            this.itemPriceChangeProductTitle = textView;
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@Nullable PricingModalItemViewHolder holder, @Nullable KPricingModalItem item) {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public PricingModalItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PricingModalItemViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull PricingModalItemViewHolder holder, @NotNull KPricingModalItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind();
        TextView itemPriceChangeProductIcon = holder.getItemPriceChangeProductIcon();
        if (itemPriceChangeProductIcon != null) {
            itemPriceChangeProductIcon.setText(item.getProductIcon());
        }
        TextView itemPriceChangeProductTitle = holder.getItemPriceChangeProductTitle();
        if (itemPriceChangeProductTitle != null) {
            itemPriceChangeProductTitle.setText(item.getProductTitle());
        }
        TextView itemPriceChangeProductDescription = holder.getItemPriceChangeProductDescription();
        if (itemPriceChangeProductDescription != null) {
            itemPriceChangeProductDescription.setText(item.getProductDescription());
        }
        TextView itemPriceChangeNewPriceTitle = holder.getItemPriceChangeNewPriceTitle();
        if (itemPriceChangeNewPriceTitle != null) {
            itemPriceChangeNewPriceTitle.setText(item.getNewPriceTitle());
        }
        TextView itemPriceChangeNewPrice = holder.getItemPriceChangeNewPrice();
        if (itemPriceChangeNewPrice != null) {
            itemPriceChangeNewPrice.setText(item.getNewPrice());
        }
        TextView itemPriceChangeNewPriceDescription = holder.getItemPriceChangeNewPriceDescription();
        if (itemPriceChangeNewPriceDescription != null) {
            itemPriceChangeNewPriceDescription.setText(Html.fromHtml(item.getNewPriceDescription()));
        }
        TextView itemPriceChangeOldPriceTitle = holder.getItemPriceChangeOldPriceTitle();
        if (itemPriceChangeOldPriceTitle != null) {
            itemPriceChangeOldPriceTitle.setText(item.getOldPriceTitle());
        }
        TextView itemPriceChangeOldPrice = holder.getItemPriceChangeOldPrice();
        if (itemPriceChangeOldPrice != null) {
            itemPriceChangeOldPrice.setText(item.getOldPrice());
        }
        TextView itemPriceChangeOldPriceDescription = holder.getItemPriceChangeOldPriceDescription();
        if (itemPriceChangeOldPriceDescription != null) {
            itemPriceChangeOldPriceDescription.setText(item.getOldPriceDescription());
        }
        TextView itemPriceChangeProductDescription2 = holder.getItemPriceChangeProductDescription();
        CharSequence text = itemPriceChangeProductDescription2 != null ? itemPriceChangeProductDescription2.getText() : null;
        if (text != null && text.length() != 0) {
            TextView itemPriceChangeProductDescription3 = holder.getItemPriceChangeProductDescription();
            if (itemPriceChangeProductDescription3 != null) {
                itemPriceChangeProductDescription3.setVisibility(0);
                return;
            }
            return;
        }
        TextView itemPriceChangeProductDescription4 = holder.getItemPriceChangeProductDescription();
        if (itemPriceChangeProductDescription4 != null) {
            itemPriceChangeProductDescription4.setVisibility(8);
        }
    }
}
