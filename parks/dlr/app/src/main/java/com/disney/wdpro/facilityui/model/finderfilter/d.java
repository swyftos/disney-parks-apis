package com.disney.wdpro.facilityui.model.finderfilter;

import com.disney.wdpro.facility.model.CategoryFiltersOption;
import com.disney.wdpro.support.filter.w;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class d implements w {
    private final String category;
    private final CategoryFiltersOption facilityFacet;

    public d(String str, CategoryFiltersOption categoryFiltersOption) {
        this.category = str;
        this.facilityFacet = (CategoryFiltersOption) s.s(categoryFiltersOption);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            d dVar = (d) obj;
            String urlFriendlyId = this.facilityFacet.getUrlFriendlyId();
            String value = this.facilityFacet.getValue();
            String str = this.category;
            if (str != null && str.equalsIgnoreCase(dVar.category) && urlFriendlyId != null && urlFriendlyId.equalsIgnoreCase(dVar.facilityFacet.getUrlFriendlyId()) && value != null && value.equalsIgnoreCase(dVar.facilityFacet.getValue())) {
                return true;
            }
        }
        return false;
    }

    public String f2() {
        return this.facilityFacet.getFacetId();
    }

    public String getId() {
        return this.facilityFacet.getUrlFriendlyId();
    }

    public String getValue() {
        return this.facilityFacet.getValue();
    }

    public int hashCode() {
        return this.facilityFacet.hashCode();
    }
}
