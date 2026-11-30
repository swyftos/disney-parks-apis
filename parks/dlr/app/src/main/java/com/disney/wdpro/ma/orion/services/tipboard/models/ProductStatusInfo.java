package com.disney.wdpro.ma.orion.services.tipboard.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ProductStatusInfo;", "", "status", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ProductStatusInfo$Status;", "appendNextAvailableTime", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/ProductStatusInfo$Status;Z)V", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ProductStatusInfo$Status;", "getAppendNextAvailableTime", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Status", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductStatusInfo {
    private final boolean appendNextAvailableTime;

    @NotNull
    private final Status status;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ProductStatusInfo$Status;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABLE_ROPE_DROPPED", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        AVAILABLE_ROPE_DROPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public ProductStatusInfo(@NotNull Status status, boolean z) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.appendNextAvailableTime = z;
    }

    public static /* synthetic */ ProductStatusInfo copy$default(ProductStatusInfo productStatusInfo, Status status, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            status = productStatusInfo.status;
        }
        if ((i & 2) != 0) {
            z = productStatusInfo.appendNextAvailableTime;
        }
        return productStatusInfo.copy(status, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAppendNextAvailableTime() {
        return this.appendNextAvailableTime;
    }

    @NotNull
    public final ProductStatusInfo copy(@NotNull Status status, boolean appendNextAvailableTime) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ProductStatusInfo(status, appendNextAvailableTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductStatusInfo)) {
            return false;
        }
        ProductStatusInfo productStatusInfo = (ProductStatusInfo) other;
        return this.status == productStatusInfo.status && this.appendNextAvailableTime == productStatusInfo.appendNextAvailableTime;
    }

    public final boolean getAppendNextAvailableTime() {
        return this.appendNextAvailableTime;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + Boolean.hashCode(this.appendNextAvailableTime);
    }

    @NotNull
    public String toString() {
        return "ProductStatusInfo(status=" + this.status + ", appendNextAvailableTime=" + this.appendNextAvailableTime + ")";
    }
}
