package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.ticketcommerce.mvp.models.RelatedProduct;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public final class OptionItem extends UpgradeItem {

    public static class Builder extends UpgradeItem.Builder {
        public Builder(RelatedProduct relatedProduct) {
            super(relatedProduct);
        }

        @Override // com.disney.wdpro.ticketcommerce.ui.model.UpgradeItem.Builder
        public OptionItem build() {
            return new OptionItem(this);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.model.UpgradeItem
    public int getViewType() {
        return RecyclerViewConstants.ADD_OPTIONS_ITEM;
    }

    private OptionItem(Builder builder) {
        super(builder);
    }
}
