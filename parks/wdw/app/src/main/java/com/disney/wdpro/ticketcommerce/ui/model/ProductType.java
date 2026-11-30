package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.BlockoutDate;
import com.google.common.collect.q1;
import java.math.BigDecimal;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ProductType implements g, Comparable<ProductType> {
    private String admissionBenefits;
    private BigDecimal adultPrice;
    private String affiliationName;
    private String affiliationSubtitle;
    private String backDescription;
    private BlockoutDate blockoutDate;
    private boolean configurationScreenCard;
    private String description;
    private boolean flipped;
    private GeneralDynamicDescription generalDynamicDescription;
    private String id;
    private String image;
    private List<PricePerGroup> pricesPerGroup;
    private String ticketDaysText;
    private String title;
    private boolean variablePricing;

    public static class Builder {
        private String admissionBenefits;
        private BigDecimal adultPrice;
        private String affiliationName;
        private String affiliationSubtitle;
        private String backDescription;
        private BlockoutDate blockoutDate;
        private boolean configurationScreenCard;
        private String description;
        private boolean flipped;
        private GeneralDynamicDescription generalDynamicDescription;
        private String id;
        private String image;
        private List<PricePerGroup> pricesPerGroup = q1.i();
        private String ticketDaysText;
        private String title;
        private boolean variablePricing;

        public Builder(String str, String str2) {
            this.id = str;
            this.title = str2;
        }

        public ProductType build() {
            return new ProductType(this);
        }

        public Builder setAdmissionBenefits(String str) {
            this.admissionBenefits = str;
            return this;
        }

        public Builder setAdultPrice(BigDecimal bigDecimal) {
            this.adultPrice = bigDecimal;
            return this;
        }

        public Builder setAffiliationName(String str) {
            this.affiliationName = str;
            return this;
        }

        public Builder setAffiliationSubtitle(String str) {
            this.affiliationSubtitle = str;
            return this;
        }

        public Builder setBackDescription(String str) {
            this.backDescription = str;
            return this;
        }

        public Builder setBlockoutDate(BlockoutDate blockoutDate) {
            this.blockoutDate = blockoutDate;
            return this;
        }

        public Builder setConfigurationScreenCard(boolean z) {
            this.configurationScreenCard = z;
            return this;
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setFlipped(boolean z) {
            this.flipped = z;
            return this;
        }

        public Builder setGeneralDynamicDescription(GeneralDynamicDescription generalDynamicDescription) {
            this.generalDynamicDescription = generalDynamicDescription;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setImage(String str) {
            this.image = str;
            return this;
        }

        public Builder setPricesPerGroup(List<PricePerGroup> list) {
            this.pricesPerGroup = list;
            return this;
        }

        public Builder setTicketDaysText(String str) {
            this.ticketDaysText = str;
            return this;
        }

        public Builder setVariablePricing(boolean z) {
            this.variablePricing = z;
            return this;
        }
    }

    public ProductType(Builder builder) {
        this.id = builder.id;
        this.ticketDaysText = builder.ticketDaysText;
        this.variablePricing = builder.variablePricing;
        this.title = builder.title;
        this.description = builder.description;
        this.backDescription = builder.backDescription;
        this.image = builder.image;
        this.flipped = builder.flipped;
        this.admissionBenefits = builder.admissionBenefits;
        this.affiliationName = builder.affiliationName;
        this.affiliationSubtitle = builder.affiliationSubtitle;
        this.configurationScreenCard = builder.configurationScreenCard;
        this.pricesPerGroup = builder.pricesPerGroup;
        this.adultPrice = builder.adultPrice;
        this.blockoutDate = builder.blockoutDate;
        this.generalDynamicDescription = builder.generalDynamicDescription;
    }

    public String getAdmissionBenefits() {
        return this.admissionBenefits;
    }

    public BigDecimal getAdultPrice() {
        return this.adultPrice;
    }

    public String getAffiliationName() {
        return this.affiliationName;
    }

    public String getAffiliationSubtitle() {
        return this.affiliationSubtitle;
    }

    public String getBackDescription() {
        return this.backDescription;
    }

    public BlockoutDate getBlockoutDate() {
        return this.blockoutDate;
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

    public String getImage() {
        return this.image;
    }

    public List<PricePerGroup> getPricesPerGroup() {
        return this.pricesPerGroup;
    }

    public String getTicketDaysText() {
        return this.ticketDaysText;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean getVariablePricing() {
        return this.variablePricing;
    }

    public int getViewType() {
        return 1;
    }

    public boolean isConfigurationScreenCard() {
        return this.configurationScreenCard;
    }

    public boolean isFlipped() {
        return this.flipped;
    }

    public String setDescription(String str) {
        this.description = str;
        return str;
    }

    public void setFlipped(boolean z) {
        this.flipped = z;
    }

    @Override // java.lang.Comparable
    public int compareTo(ProductType productType) {
        if (this.adultPrice == null || productType.getAdultPrice() == null) {
            return -1;
        }
        return this.adultPrice.compareTo(productType.getAdultPrice());
    }
}
