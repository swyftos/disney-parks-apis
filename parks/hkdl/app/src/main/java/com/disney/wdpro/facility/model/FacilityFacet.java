package com.disney.wdpro.facility.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.collect.j0;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public final class FacilityFacet implements Serializable {
    private static final long serialVersionUID = 4856168281679506123L;
    private final String category;
    private final String facetId;
    private final String subCategory;
    private final String urlFriendlyId;
    private final String value;

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private String category;
        private String facetId;
        private String subCategory;
        private String urlFriendlyId;
        private String value;

        public Builder() {
        }

        public FacilityFacet build() {
            return new FacilityFacet(this);
        }

        @JsonProperty("group")
        public Builder category(String str) {
            this.category = str;
            return this;
        }

        public Builder facetId(String str) {
            this.facetId = str;
            return this;
        }

        @JsonProperty("subGroup")
        public Builder subCategory(String str) {
            this.subCategory = str;
            return this;
        }

        @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID)
        public Builder urlFriendlyId(String str) {
            this.urlFriendlyId = str;
            return this;
        }

        @JsonProperty("name")
        public Builder value(String str) {
            this.value = str;
            return this;
        }

        public Builder(FacilityFacet facilityFacet) {
            this.category = facilityFacet.category;
            this.facetId = facilityFacet.facetId;
            this.urlFriendlyId = facilityFacet.urlFriendlyId;
            this.value = facilityFacet.value;
            this.subCategory = facilityFacet.subCategory;
        }
    }

    public interface VirtualFacets {
        public static final String PLAY_APP_DEEP_LINK_FACET = "playAppDeepLink";
        public static final String PLAY_APP_DEEP_LINK_FACET_GROUP = "deepLink";
    }

    public static List<FacilityFacet> filterByCategory(List<FacilityFacet> list, final String str) {
        com.google.common.base.p.s(str);
        com.google.common.base.p.s(list);
        return j0.q(com.google.common.collect.q.b(list, new com.google.common.base.q<FacilityFacet>() { // from class: com.disney.wdpro.facility.model.FacilityFacet.1
            public boolean apply(FacilityFacet facilityFacet) {
                return facilityFacet != null && str.equals(facilityFacet.getCategory());
            }
        }));
    }

    public static List<FacilityFacet> filterById(List<FacilityFacet> list, final String str) {
        com.google.common.base.p.s(str);
        com.google.common.base.p.s(list);
        return j0.q(com.google.common.collect.q.b(list, new com.google.common.base.q<FacilityFacet>() { // from class: com.disney.wdpro.facility.model.FacilityFacet.2
            public boolean apply(FacilityFacet facilityFacet) {
                return facilityFacet != null && str.equals(facilityFacet.getFacetId());
            }
        }));
    }

    public String getCategory() {
        return this.category;
    }

    public String getFacetId() {
        return this.facetId;
    }

    public String getSubCategory() {
        return this.subCategory;
    }

    public String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    public String getValue() {
        return this.value;
    }

    private FacilityFacet(Builder builder) {
        this.category = builder.category;
        this.facetId = builder.facetId;
        this.urlFriendlyId = builder.urlFriendlyId;
        this.value = builder.value;
        this.subCategory = builder.subCategory;
    }
}
