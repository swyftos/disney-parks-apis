package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo;", "", "status", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo$Status;", "appendNextAvailableTime", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo$Status;Ljava/lang/Boolean;)V", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo$Status;", "getAppendNextAvailableTime", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo$Status;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo;", "equals", "other", "hashCode", "", "toString", "", "Status", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductStatusInfo {

    @Nullable
    private final Boolean appendNextAvailableTime;

    @Nullable
    private final Status status;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo$Status;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABLE_ROPE_DROPPED", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        AVAILABLE_ROPE_DROPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public ProductStatusInfo(@Nullable Status status, @Nullable Boolean bool) {
        this.status = status;
        this.appendNextAvailableTime = bool;
    }

    public static /* synthetic */ ProductStatusInfo copy$default(ProductStatusInfo productStatusInfo, Status status, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            status = productStatusInfo.status;
        }
        if ((i & 2) != 0) {
            bool = productStatusInfo.appendNextAvailableTime;
        }
        return productStatusInfo.copy(status, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAppendNextAvailableTime() {
        return this.appendNextAvailableTime;
    }

    @NotNull
    public final ProductStatusInfo copy(@Nullable Status status, @Nullable Boolean appendNextAvailableTime) {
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
        return this.status == productStatusInfo.status && Intrinsics.areEqual(this.appendNextAvailableTime, productStatusInfo.appendNextAvailableTime);
    }

    @Nullable
    public final Boolean getAppendNextAvailableTime() {
        return this.appendNextAvailableTime;
    }

    @Nullable
    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        Status status = this.status;
        int iHashCode = (status == null ? 0 : status.hashCode()) * 31;
        Boolean bool = this.appendNextAvailableTime;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductStatusInfo(status=" + this.status + ", appendNextAvailableTime=" + this.appendNextAvailableTime + ")";
    }
}
