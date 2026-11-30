package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.base.Function;
import com.google.common.base.Predicates;
import com.google.common.collect.FluentIterable;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonDeserialize(builder = Builder.class)
public class Category implements Serializable {
    private List<String> commonFacilities;
    private List<Facility.FacilityDataType> entityTypes;
    private String id;
    private List<String> listFacilities;
    private List<String> mapFacilities;
    private String urlFriendlyId;

    private Category(Builder builder) {
        this.id = builder.id;
        this.listFacilities = builder.listFacilities;
        this.mapFacilities = builder.mapFacilities;
        this.commonFacilities = builder.commonFacilities;
        this.entityTypes = builder.entityTypes;
        this.urlFriendlyId = builder.urlFriendlyId;
    }

    public String getId() {
        return this.id;
    }

    public List<String> getListFacilities() {
        return this.listFacilities;
    }

    public List<String> getMapFacilities() {
        return this.mapFacilities;
    }

    public List<String> getCommonFacilities() {
        return this.commonFacilities;
    }

    public List<Facility.FacilityDataType> getEntityTypes() {
        return this.entityTypes;
    }

    public String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private List<String> commonFacilities;
        private List<Facility.FacilityDataType> entityTypes;
        private String id;
        private List<String> listFacilities;
        private List<String> mapFacilities;
        private String urlFriendlyId;

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder listFacilities(List<String> list) {
            this.listFacilities = list;
            return this;
        }

        public Builder mapFacilities(List<String> list) {
            this.mapFacilities = list;
            return this;
        }

        public Builder commonFacilities(List<String> list) {
            this.commonFacilities = list;
            return this;
        }

        @JsonProperty("entityTypes")
        public Builder entityTypes(List<String> list) {
            if (list != null) {
                this.entityTypes = FluentIterable.from(list).filter(Predicates.notNull()).transform(new Function() { // from class: com.disney.wdpro.facility.model.Category$Builder$$ExternalSyntheticLambda0
                    public final Object apply(Object obj) {
                        return Facility.FacilityDataType.findByType((String) obj);
                    }
                }).toList();
            }
            return this;
        }

        public Builder urlFriendlyId(String str) {
            this.urlFriendlyId = str;
            return this;
        }

        public Category build() {
            return new Category(this);
        }
    }
}
