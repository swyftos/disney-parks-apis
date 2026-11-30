package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.RelatedProduct;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class UpgradeItem implements g, Comparable<UpgradeItem> {
    private String description;
    private GeneralDynamicDescription generalDynamicDescription;
    private boolean isFlex;
    private List<PricePerCountItem> pricePerCountItems;
    private String relationshipKey;
    private boolean selected;
    private String subDescription;
    private BigDecimal tax;
    private String title;
    private String trackName;
    private BigDecimal upgradePrice;

    public static class Builder {
        private String description;
        private GeneralDynamicDescription generalDynamicDescription;
        private boolean isFlex;
        private List<PricePerCountItem> pricePerCountItems;
        private String relationshipKey;
        private BigDecimal tax;
        private String title;
        private String trackName;
        private BigDecimal upgradePrice;

        public Builder(RelatedProduct relatedProduct) {
            buildUpgradeItem(relatedProduct);
        }

        private void buildUpgradeItem(RelatedProduct relatedProduct) {
            this.relationshipKey = relatedProduct.getRelationshipKey();
            this.title = relatedProduct.getTitle();
            this.description = relatedProduct.getDescription();
            this.isFlex = relatedProduct.isFlex();
            this.generalDynamicDescription = relatedProduct.getGeneralDynamicDescription();
            this.trackName = relatedProduct.getTrackName();
        }

        public UpgradeItem build() {
            return new UpgradeItem(this);
        }

        public void setPricePerCountItems(List<PricePerCountItem> list) {
            this.pricePerCountItems = list;
        }

        public void setTax(BigDecimal bigDecimal) {
            this.tax = bigDecimal;
        }

        public void setUpgradePrice(BigDecimal bigDecimal) {
            this.upgradePrice = bigDecimal;
        }
    }

    public UpgradeItem(Builder builder) {
        this.relationshipKey = builder.relationshipKey;
        this.title = builder.title;
        this.description = builder.description;
        this.pricePerCountItems = builder.pricePerCountItems;
        this.tax = builder.tax;
        this.upgradePrice = builder.upgradePrice;
        this.isFlex = builder.isFlex;
        this.generalDynamicDescription = builder.generalDynamicDescription;
        this.trackName = builder.trackName;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFormattedPrice() {
        return NumberFormat.getCurrencyInstance().format(this.upgradePrice);
    }

    public GeneralDynamicDescription getGeneralDynamicDescription() {
        return this.generalDynamicDescription;
    }

    public BigDecimal getPrice() {
        return this.upgradePrice;
    }

    public List<PricePerCountItem> getPricePerCountItems() {
        return this.pricePerCountItems;
    }

    public String getRelationshipKey() {
        return this.relationshipKey;
    }

    public String getSubDescription() {
        return this.subDescription;
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackName() {
        return this.trackName;
    }

    public int getViewType() {
        return RecyclerViewConstants.UPGRADE_YOUR_TICKET_ITEM;
    }

    public boolean hasLink() {
        return this.generalDynamicDescription != null;
    }

    public boolean isFlex() {
        return this.isFlex;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setPrice(BigDecimal bigDecimal) {
        this.upgradePrice = bigDecimal;
    }

    public void setPricePerCountItems(List<PricePerCountItem> list) {
        this.pricePerCountItems = list;
    }

    public void setRelationshipKey(String str) {
        this.relationshipKey = str;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setSubDescription(String str) {
        this.subDescription = str;
    }

    public void setTax(BigDecimal bigDecimal) {
        this.tax = bigDecimal;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(UpgradeItem upgradeItem) {
        if (upgradeItem.getPrice() == null) {
            return 1;
        }
        return this.upgradePrice.compareTo(upgradeItem.getPrice());
    }
}
