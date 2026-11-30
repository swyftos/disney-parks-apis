package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonDeserialize(builder = Builder.class)
public final class FacilityFacet implements Serializable {
    private static final long serialVersionUID = 4856168281679506123L;
    private final String category;
    private final String facetId;
    private final String subCategory;
    private final String urlFriendlyId;
    private final String value;

    public interface VirtualFacets {
        public static final String PLAY_APP_DEEP_LINK_FACET = "playAppDeepLink";
        public static final String PLAY_APP_DEEP_LINK_FACET_GROUP = "deepLink";
    }

    private FacilityFacet(Builder builder) {
        this.category = builder.category;
        this.facetId = builder.facetId;
        this.urlFriendlyId = builder.urlFriendlyId;
        this.value = builder.value;
        this.subCategory = builder.subCategory;
    }

    public static List<FacilityFacet> filterByCategory(List<FacilityFacet> list, final String str) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(list);
        return ImmutableList.copyOf(Collections2.filter(list, new Predicate<FacilityFacet>() { // from class: com.disney.wdpro.facility.model.FacilityFacet.1
            public boolean apply(FacilityFacet facilityFacet) {
                return facilityFacet != null && str.equals(facilityFacet.getCategory());
            }
        }));
    }

    public static List<FacilityFacet> filterById(List<FacilityFacet> list, final String str) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(list);
        return ImmutableList.copyOf(Collections2.filter(list, new Predicate<FacilityFacet>() { // from class: com.disney.wdpro.facility.model.FacilityFacet.2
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

    public String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    public String getValue() {
        return this.value;
    }

    public String getSubCategory() {
        return this.subCategory;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private String category;
        private String facetId;
        private String subCategory;
        private String urlFriendlyId;
        private String value;

        public Builder() {
        }

        public Builder(FacilityFacet facilityFacet) {
            this.category = facilityFacet.category;
            this.facetId = facilityFacet.facetId;
            this.urlFriendlyId = facilityFacet.urlFriendlyId;
            this.value = facilityFacet.value;
            this.subCategory = facilityFacet.subCategory;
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

        @JsonProperty("id")
        public Builder urlFriendlyId(String str) {
            this.urlFriendlyId = str;
            return this;
        }

        @JsonProperty("name")
        public Builder value(String str) {
            this.value = str;
            return this;
        }

        @JsonProperty("subGroup")
        public Builder subCategory(String str) {
            this.subCategory = str;
            return this;
        }

        public FacilityFacet build() {
            return new FacilityFacet(this);
        }
    }
}
