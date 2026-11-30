package com.disney.wdpro.ma.detail.services.models;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Conflict;", "", "guestXid", "", "type", "Lcom/disney/wdpro/ma/detail/services/models/Conflict$Type;", "affectedEntitlementIds", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/detail/services/models/Conflict$Type;Ljava/util/List;)V", "getGuestXid", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/detail/services/models/Conflict$Type;", "getAffectedEntitlementIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "Type", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class Conflict {

    @Nullable
    private final List<String> affectedEntitlementIds;

    @Nullable
    private final String guestXid;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Conflict$Type;", "", "<init>", "(Ljava/lang/String;I)V", "BLOCKLIST", "NO_TICKET", "NOT_FP_ELIGIBLE_ON_DATE", "FP_LIMIT_REACHED", "PARK_HOPPER", "DAILY_LIMIT_REACHED", "INVALID_PARK_ADMISSION", "ENTITLEMENT_OVERLAP", "EXISTING_EXPERIENCE", "FP_TIER_MAX_REACHED", "EXCLUSIVE_EXPERIENCE", "RESERVATION_IN_SAME_PARK", "RESERVATION_IN_DIFFERENT_PARK", "NOT_FOUND", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public enum Type {
        BLOCKLIST,
        NO_TICKET,
        NOT_FP_ELIGIBLE_ON_DATE,
        FP_LIMIT_REACHED,
        PARK_HOPPER,
        DAILY_LIMIT_REACHED,
        INVALID_PARK_ADMISSION,
        ENTITLEMENT_OVERLAP,
        EXISTING_EXPERIENCE,
        FP_TIER_MAX_REACHED,
        EXCLUSIVE_EXPERIENCE,
        RESERVATION_IN_SAME_PARK,
        RESERVATION_IN_DIFFERENT_PARK,
        NOT_FOUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public Conflict(@Nullable String str, @Nullable Type type, @Nullable List<String> list) {
        this.guestXid = str;
        this.type = type;
        this.affectedEntitlementIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Conflict copy$default(Conflict conflict, String str, Type type, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conflict.guestXid;
        }
        if ((i & 2) != 0) {
            type = conflict.type;
        }
        if ((i & 4) != 0) {
            list = conflict.affectedEntitlementIds;
        }
        return conflict.copy(str, type, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestXid() {
        return this.guestXid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final List<String> component3() {
        return this.affectedEntitlementIds;
    }

    @NotNull
    public final Conflict copy(@Nullable String guestXid, @Nullable Type type, @Nullable List<String> affectedEntitlementIds) {
        return new Conflict(guestXid, type, affectedEntitlementIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conflict)) {
            return false;
        }
        Conflict conflict = (Conflict) other;
        return Intrinsics.areEqual(this.guestXid, conflict.guestXid) && this.type == conflict.type && Intrinsics.areEqual(this.affectedEntitlementIds, conflict.affectedEntitlementIds);
    }

    @Nullable
    public final List<String> getAffectedEntitlementIds() {
        return this.affectedEntitlementIds;
    }

    @Nullable
    public final String getGuestXid() {
        return this.guestXid;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.guestXid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        List<String> list = this.affectedEntitlementIds;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Conflict(guestXid=" + this.guestXid + ", type=" + this.type + ", affectedEntitlementIds=" + this.affectedEntitlementIds + ")";
    }
}
