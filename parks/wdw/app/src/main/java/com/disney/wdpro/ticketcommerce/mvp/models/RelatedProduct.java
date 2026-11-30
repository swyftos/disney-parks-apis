package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import java.util.Date;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public final class RelatedProduct {
    private String description;
    private GeneralDynamicDescription generalDynamicDescription;
    private List<ImportantDetails> importantDetailsList;
    private boolean isFlex;
    private EnumMap<AgeGroup, ProductPricing> pricePerAgeGroup;
    private Map<String, String> productInstanceMap;
    private String productName;
    private RelationshipBookingType relationshipBookingType;
    private String relationshipKey;
    private RelationshipViewType relationshipViewType;
    private String sku;
    private boolean specialOffer;
    private String title;
    private String trackName;
    private Date validityEndDate;
    private Date validityStartDate;

    public static class Builder {
        private String description;
        private GeneralDynamicDescription generalDynamicDescription;
        private List<ImportantDetails> importantDetailsList;
        private boolean isFlex;
        private EnumMap<AgeGroup, ProductPricing> pricePerAgeGroup;
        private Map<String, String> productInstanceMap;
        private String productName;
        private RelationshipBookingType relationshipBookingType;
        private String relationshipKey;
        private RelationshipViewType relationshipViewType;
        private String sku;
        private boolean specialOffer;
        private String title;
        private String trackName;
        private Date validityEndDate;
        private Date validityStartDate;

        public Builder(String str, String str2, String str3, RelationshipBookingType relationshipBookingType, RelationshipViewType relationshipViewType, Map<String, String> map, Date date, Date date2, String str4, boolean z) {
            this.relationshipKey = str;
            this.sku = str4;
            this.title = str2;
            this.productName = str3;
            this.validityStartDate = date != null ? new Date(date.getTime()) : null;
            this.relationshipBookingType = relationshipBookingType;
            this.relationshipViewType = relationshipViewType;
            this.productInstanceMap = map;
            this.validityEndDate = date2 != null ? new Date(date2.getTime()) : null;
            this.specialOffer = z;
        }

        public RelatedProduct build() {
            return new RelatedProduct(this);
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setFlex(boolean z) {
            this.isFlex = z;
            return this;
        }

        public Builder setGeneralDynamicDescription(GeneralDynamicDescription generalDynamicDescription) {
            this.generalDynamicDescription = generalDynamicDescription;
            return this;
        }

        public Builder setImportantDetailsList(List<ImportantDetails> list) {
            this.importantDetailsList = list;
            return this;
        }

        public Builder setPricePerAgeGroup(EnumMap<AgeGroup, ProductPricing> enumMap) {
            this.pricePerAgeGroup = enumMap;
            return this;
        }

        public Builder setTrackName(String str) {
            this.trackName = str;
            return this;
        }
    }

    public String getDescription() {
        return this.description;
    }

    public GeneralDynamicDescription getGeneralDynamicDescription() {
        return this.generalDynamicDescription;
    }

    public List<ImportantDetails> getImportantDetailsList() {
        return this.importantDetailsList;
    }

    public EnumMap<AgeGroup, ProductPricing> getPricePerAgeGroup() {
        return this.pricePerAgeGroup;
    }

    public Map<String, String> getProductInstanceMap() {
        return this.productInstanceMap;
    }

    public String getProductName() {
        return this.productName;
    }

    public RelationshipBookingType getRelationshipBookingType() {
        return this.relationshipBookingType;
    }

    public String getRelationshipKey() {
        return this.relationshipKey;
    }

    public RelationshipViewType getRelationshipViewType() {
        return this.relationshipViewType;
    }

    public String getSku() {
        return this.sku;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackName() {
        return this.trackName;
    }

    public Date getValidityEndDate() {
        Date date = this.validityEndDate;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public Date getValidityStartDate() {
        Date date = this.validityStartDate;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public boolean isFlex() {
        return this.isFlex;
    }

    public boolean isSpecialOffer() {
        return this.specialOffer;
    }

    private RelatedProduct(Builder builder) {
        this.relationshipKey = builder.relationshipKey;
        this.title = builder.title;
        this.productName = builder.productName;
        this.description = builder.description;
        this.sku = builder.sku;
        this.validityStartDate = builder.validityStartDate;
        this.relationshipBookingType = builder.relationshipBookingType;
        this.relationshipViewType = builder.relationshipViewType;
        this.productInstanceMap = builder.productInstanceMap;
        this.pricePerAgeGroup = builder.pricePerAgeGroup;
        this.validityEndDate = builder.validityEndDate;
        this.isFlex = builder.isFlex;
        this.specialOffer = builder.specialOffer;
        this.importantDetailsList = builder.importantDetailsList;
        this.generalDynamicDescription = builder.generalDynamicDescription;
        this.trackName = builder.trackName;
    }
}
