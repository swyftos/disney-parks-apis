package com.disney.wdpro.facilityui.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/model/SearchFinderItem;", "Lcom/disney/wdpro/facilityui/model/FacilityFinderItem;", "facilityFinderItem", "searchFacilityInfo", "Lcom/disney/wdpro/facilityui/model/SearchFacilityInfo;", "<init>", "(Lcom/disney/wdpro/facilityui/model/FacilityFinderItem;Lcom/disney/wdpro/facilityui/model/SearchFacilityInfo;)V", "searchInfo", "getSearchInfo", "()Lcom/disney/wdpro/facilityui/model/SearchFacilityInfo;", "facilityFinderItemInfo", "getFacilityFinderItemInfo", "()Lcom/disney/wdpro/facilityui/model/FacilityFinderItem;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchFinderItem extends FacilityFinderItem {
    private final FacilityFinderItem facilityFinderItemInfo;
    private final SearchFacilityInfo searchInfo;

    public SearchFinderItem(FacilityFinderItem facilityFinderItem, SearchFacilityInfo searchFacilityInfo) {
        super(facilityFinderItem != null ? facilityFinderItem.getFacility() : null, facilityFinderItem != null ? facilityFinderItem.getFacilityType() : null, facilityFinderItem != null ? facilityFinderItem.getRelatedFacilities() : null, Boolean.valueOf(facilityFinderItem == null));
        this.searchInfo = searchFacilityInfo;
        this.facilityFinderItemInfo = facilityFinderItem;
    }

    public final FacilityFinderItem getFacilityFinderItemInfo() {
        return this.facilityFinderItemInfo;
    }

    public final SearchFacilityInfo getSearchInfo() {
        return this.searchInfo;
    }
}
