package com.disney.wdpro.facility.model;

import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityFacetGroup implements Serializable {
    private static final long serialVersionUID = 1;
    private String facetCategory;
    private List<FacilityFacet> facetList;
    private String legend;

    public static final class Builder {
        private String facetCategory;
        private List<FacilityFacet> facetList;
        private String legend;

        public FacilityFacetGroup build() {
            return new FacilityFacetGroup(this);
        }

        public Builder facetCategory(String str) {
            this.facetCategory = str;
            return this;
        }

        public Builder facetList(List<FacilityFacet> list) {
            this.facetList = list;
            return this;
        }

        public Builder legend(String str) {
            this.legend = str;
            return this;
        }
    }

    private FacilityFacetGroup(Builder builder) {
        this.facetList = Lists.newArrayList();
        this.facetCategory = builder.facetCategory;
        this.legend = builder.legend;
        this.facetList = builder.facetList;
    }

    public String getFacetCategory() {
        return this.facetCategory;
    }

    public List<FacilityFacet> getFacetList() {
        return this.facetList;
    }

    public String getLegend() {
        return this.legend;
    }
}
