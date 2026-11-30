package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ProductDTO {
    private List<FacetDTO> facets;
    private String id;
    private String maxPartySize;
    private String minPartySize;
    private Boolean prePaid;
    private List<RestaurantScheduleDTO> schedules;
    private String type;

    public String getId() {
        return this.id;
    }

    public String getType() {
        return this.type;
    }

    public String getMinPartySize() {
        return this.minPartySize;
    }

    public String getMaxPartySize() {
        return this.maxPartySize;
    }

    public List<FacetDTO> getFacets() {
        return this.facets;
    }

    public boolean isPrePaid() {
        return this.prePaid.booleanValue();
    }

    public List<RestaurantScheduleDTO> getSchedules() {
        return this.schedules;
    }
}
