package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityItemOptionGroup;", C4Constants.LogDomain.DEFAULT, "itemOptionGroupId", C4Constants.LogDomain.DEFAULT, "itemOptions", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityItemOption;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getItemOptionGroupId", "()Ljava/lang/String;", "getItemOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AvailabilityItemOptionGroup {
    public static final int $stable = 8;
    private final String itemOptionGroupId;
    private final List<AvailabilityItemOption> itemOptions;

    public AvailabilityItemOptionGroup(String str, List<AvailabilityItemOption> list) {
        Intrinsics.checkNotNullParameter(str, "itemOptionGroupId");
        Intrinsics.checkNotNullParameter(list, "itemOptions");
        this.itemOptionGroupId = str;
        this.itemOptions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailabilityItemOptionGroup copy$default(AvailabilityItemOptionGroup availabilityItemOptionGroup, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = availabilityItemOptionGroup.itemOptionGroupId;
        }
        if ((i & 2) != 0) {
            list = availabilityItemOptionGroup.itemOptions;
        }
        return availabilityItemOptionGroup.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemOptionGroupId() {
        return this.itemOptionGroupId;
    }

    public final List<AvailabilityItemOption> component2() {
        return this.itemOptions;
    }

    public final AvailabilityItemOptionGroup copy(String itemOptionGroupId, List<AvailabilityItemOption> itemOptions) {
        Intrinsics.checkNotNullParameter(itemOptionGroupId, "itemOptionGroupId");
        Intrinsics.checkNotNullParameter(itemOptions, "itemOptions");
        return new AvailabilityItemOptionGroup(itemOptionGroupId, itemOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityItemOptionGroup)) {
            return false;
        }
        AvailabilityItemOptionGroup availabilityItemOptionGroup = (AvailabilityItemOptionGroup) other;
        return Intrinsics.areEqual(this.itemOptionGroupId, availabilityItemOptionGroup.itemOptionGroupId) && Intrinsics.areEqual(this.itemOptions, availabilityItemOptionGroup.itemOptions);
    }

    public final String getItemOptionGroupId() {
        return this.itemOptionGroupId;
    }

    public final List<AvailabilityItemOption> getItemOptions() {
        return this.itemOptions;
    }

    public int hashCode() {
        return (this.itemOptionGroupId.hashCode() * 31) + this.itemOptions.hashCode();
    }

    public String toString() {
        return "AvailabilityItemOptionGroup(itemOptionGroupId=" + this.itemOptionGroupId + ", itemOptions=" + this.itemOptions + ")";
    }
}
