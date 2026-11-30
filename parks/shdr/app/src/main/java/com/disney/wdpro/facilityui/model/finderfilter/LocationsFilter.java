package com.disney.wdpro.facilityui.model.finderfilter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/LocationsFilter;", "Lcom/disney/wdpro/facilityui/model/finderfilter/LocationFilterItem;", "facilityId", "", "isDefault", "", "<init>", "(Ljava/lang/String;Z)V", "getFacilityId", "getSubCategory", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocationsFilter implements LocationFilterItem {
    private final String facilityId;
    private final boolean isDefault;

    public LocationsFilter(String facilityId, boolean z) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.facilityId = facilityId;
        this.isDefault = z;
    }

    @Override // com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem
    public String getFacilityId() {
        return this.facilityId;
    }

    @Override // com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem
    public int getSubCategory() {
        return LocationFilterItem.NO_GROUPING;
    }

    @Override // com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem
    /* JADX INFO: renamed from: isDefault, reason: from getter */
    public boolean getIsDefault() {
        return this.isDefault;
    }
}
