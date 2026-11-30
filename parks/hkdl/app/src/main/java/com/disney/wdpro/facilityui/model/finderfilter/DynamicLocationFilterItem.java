package com.disney.wdpro.facilityui.model.finderfilter;

import e80.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.model.finderfilter.c, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\tJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/c;", "Le80/s;", "", "filterId", "filterValue", "subGroup", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getValue", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DynamicLocationFilterItem implements s {
    private final String filterId;
    private final String filterValue;
    private final String subGroup;

    public DynamicLocationFilterItem(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "filterId");
        Intrinsics.checkNotNullParameter(str2, "filterValue");
        Intrinsics.checkNotNullParameter(str3, "subGroup");
        this.filterId = str;
        this.filterValue = str2;
        this.subGroup = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSubGroup() {
        return this.subGroup;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicLocationFilterItem)) {
            return false;
        }
        DynamicLocationFilterItem dynamicLocationFilterItem = (DynamicLocationFilterItem) other;
        return Intrinsics.areEqual(this.filterId, dynamicLocationFilterItem.filterId) && Intrinsics.areEqual(this.filterValue, dynamicLocationFilterItem.filterValue) && Intrinsics.areEqual(this.subGroup, dynamicLocationFilterItem.subGroup);
    }

    /* JADX INFO: renamed from: getId, reason: from getter */
    public String getFilterId() {
        return this.filterId;
    }

    /* JADX INFO: renamed from: getValue, reason: from getter */
    public String getFilterValue() {
        return this.filterValue;
    }

    public int hashCode() {
        return (((this.filterId.hashCode() * 31) + this.filterValue.hashCode()) * 31) + this.subGroup.hashCode();
    }

    public String toString() {
        return "DynamicLocationFilterItem(filterId=" + this.filterId + ", filterValue=" + this.filterValue + ", subGroup=" + this.subGroup + ")";
    }
}
