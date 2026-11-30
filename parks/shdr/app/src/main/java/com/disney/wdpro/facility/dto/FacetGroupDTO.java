package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacetGroupDTO {
    private String facetGroupKey;
    private List<FacetDTO> facets;
    private String grouping;
    private String legend;

    public String getFacetGroupKey() {
        return this.facetGroupKey;
    }

    public List<FacetDTO> getFacets() {
        return this.facets;
    }

    public String getGrouping() {
        return this.grouping;
    }

    public String getLegend() {
        return this.legend;
    }
}
