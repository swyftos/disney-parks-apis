package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public final class NoAgeGroupAddonItem implements g {
    private final String addOnId;
    private final String description;
    private boolean eligible;
    private GeneralDynamicDescription generalDynamicDescription;
    private final String id;
    private final String name;
    private final ProductPricing pricing;
    private boolean requestAccessibilityFocus;
    private boolean selected;
    private final String title;
    private final String trackName;

    public static class Builder {
        private String addOnId;
        private String description;
        private boolean eligible;
        private GeneralDynamicDescription generalDynamicDescription;
        private String id;
        private String name;
        private ProductPricing pricing;
        private boolean selected;
        private String title;
        private String trackName;

        public Builder(String str, String str2, String str3, ProductPricing productPricing) {
            this.id = str;
            this.title = str2;
            this.description = str3;
            this.pricing = productPricing;
        }

        public NoAgeGroupAddonItem build() {
            return new NoAgeGroupAddonItem(this);
        }

        public Builder isSelected() {
            this.selected = true;
            return this;
        }

        public Builder setAddOnId(String str) {
            this.addOnId = str;
            return this;
        }

        public Builder setEligible(boolean z) {
            this.eligible = z;
            return this;
        }

        public Builder setGeneralDynamicDescription(GeneralDynamicDescription generalDynamicDescription) {
            this.generalDynamicDescription = generalDynamicDescription;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setTrackName(String str) {
            this.trackName = str;
            return this;
        }
    }

    public String getAddOnId() {
        return this.addOnId;
    }

    public String getDescription() {
        return this.description;
    }

    public GeneralDynamicDescription getGeneralDynamicDescription() {
        return this.generalDynamicDescription;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public ProductPricing getPricing() {
        return this.pricing;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackName() {
        return this.trackName;
    }

    public int getViewType() {
        return RecyclerViewConstants.NO_AGE_GROUP_ADD_ON_ITEM;
    }

    public boolean isEligible() {
        return this.eligible;
    }

    public boolean isRequestAccessibilityFocus() {
        return this.requestAccessibilityFocus;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setEligible(boolean z) {
        this.eligible = z;
    }

    public void setRequestAccessibilityFocus(boolean z) {
        this.requestAccessibilityFocus = z;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    private NoAgeGroupAddonItem(Builder builder) {
        this.requestAccessibilityFocus = false;
        this.id = builder.id;
        this.title = builder.title;
        this.description = builder.description;
        this.pricing = builder.pricing;
        this.selected = builder.selected;
        this.generalDynamicDescription = builder.generalDynamicDescription;
        this.trackName = builder.trackName;
        this.name = builder.name;
        this.eligible = builder.eligible;
        this.addOnId = builder.addOnId;
    }
}
