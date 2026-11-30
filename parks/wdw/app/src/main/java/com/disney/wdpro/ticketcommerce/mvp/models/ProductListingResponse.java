package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ProductListingResponse {
    private List<AffiliationProductRelationship> affiliationProductRelationshipList;
    private CMSContent cms;
    private boolean contentMissing;
    private Map<String, Map<String, List<MobileDescription>>> mobileDescriptions;
    private Map<String, MobilePolicy> mobilePolicyMap;
    private List<ThemeParkData> themeParkData;

    public static final class Builder {
        private List<AffiliationProductRelationship> affiliationProductRelationshipList;
        private CMSContent cms;
        private boolean contentMissing;
        private Map<String, Map<String, List<MobileDescription>>> mobileDescriptions;
        private Map<String, MobilePolicy> mobilePolicyMap;
        private List<ThemeParkData> themeParkData;

        public ProductListingResponse build() {
            return new ProductListingResponse(this);
        }

        public Builder withAffiliationProductRelationshipList(List<AffiliationProductRelationship> list) {
            this.affiliationProductRelationshipList = list;
            return this;
        }

        public Builder withCms(CMSContent cMSContent) {
            this.cms = cMSContent;
            return this;
        }

        public Builder withContentMissing(boolean z) {
            this.contentMissing = z;
            return this;
        }

        public Builder withMobileDescriptions(Map<String, Map<String, List<MobileDescription>>> map) {
            this.mobileDescriptions = map;
            return this;
        }

        public Builder withMobilePolicyMap(Map<String, MobilePolicy> map) {
            this.mobilePolicyMap = map;
            return this;
        }

        public Builder withThemeParkData(List<ThemeParkData> list) {
            this.themeParkData = list;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public List<AffiliationProductRelationship> getAffiliationProductRelationshipList() {
        return this.affiliationProductRelationshipList;
    }

    public CMSContent getCms() {
        return this.cms;
    }

    public Map<String, Map<String, List<MobileDescription>>> getMobileDescriptions() {
        return this.mobileDescriptions;
    }

    public Map<String, MobilePolicy> getMobilePolicyMap() {
        return this.mobilePolicyMap;
    }

    public List<ThemeParkData> getThemeParkData() {
        return this.themeParkData;
    }

    public boolean isContentMissing() {
        return this.contentMissing;
    }

    private ProductListingResponse(Builder builder) {
        this.mobilePolicyMap = builder.mobilePolicyMap;
        this.mobileDescriptions = builder.mobileDescriptions;
        this.contentMissing = builder.contentMissing;
        this.affiliationProductRelationshipList = builder.affiliationProductRelationshipList;
        this.cms = builder.cms;
        this.themeParkData = builder.themeParkData;
    }
}
