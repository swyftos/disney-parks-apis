package com.disney.wdpro.ma.detail.services.models;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/EntitlementGuest;", "", "xid", "", "entitlementId", "canModify", "", "canCancel", "usesRemaining", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getXid", "()Ljava/lang/String;", "getEntitlementId", "getCanModify", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanCancel", "getUsesRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/detail/services/models/EntitlementGuest;", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "toString", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class EntitlementGuest {

    @Nullable
    private final Boolean canCancel;

    @Nullable
    private final Boolean canModify;

    @Nullable
    private final String entitlementId;

    @Nullable
    private final Integer usesRemaining;

    @Nullable
    private final String xid;

    public EntitlementGuest(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num) {
        this.xid = str;
        this.entitlementId = str2;
        this.canModify = bool;
        this.canCancel = bool2;
        this.usesRemaining = num;
    }

    public static /* synthetic */ EntitlementGuest copy$default(EntitlementGuest entitlementGuest, String str, String str2, Boolean bool, Boolean bool2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entitlementGuest.xid;
        }
        if ((i & 2) != 0) {
            str2 = entitlementGuest.entitlementId;
        }
        if ((i & 4) != 0) {
            bool = entitlementGuest.canModify;
        }
        if ((i & 8) != 0) {
            bool2 = entitlementGuest.canCancel;
        }
        if ((i & 16) != 0) {
            num = entitlementGuest.usesRemaining;
        }
        Integer num2 = num;
        Boolean bool3 = bool;
        return entitlementGuest.copy(str, str2, bool3, bool2, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getXid() {
        return this.xid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getCanCancel() {
        return this.canCancel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    @NotNull
    public final EntitlementGuest copy(@Nullable String xid, @Nullable String entitlementId, @Nullable Boolean canModify, @Nullable Boolean canCancel, @Nullable Integer usesRemaining) {
        return new EntitlementGuest(xid, entitlementId, canModify, canCancel, usesRemaining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntitlementGuest)) {
            return false;
        }
        EntitlementGuest entitlementGuest = (EntitlementGuest) other;
        return Intrinsics.areEqual(this.xid, entitlementGuest.xid) && Intrinsics.areEqual(this.entitlementId, entitlementGuest.entitlementId) && Intrinsics.areEqual(this.canModify, entitlementGuest.canModify) && Intrinsics.areEqual(this.canCancel, entitlementGuest.canCancel) && Intrinsics.areEqual(this.usesRemaining, entitlementGuest.usesRemaining);
    }

    @Nullable
    public final Boolean getCanCancel() {
        return this.canCancel;
    }

    @Nullable
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    @Nullable
    public final String getXid() {
        return this.xid;
    }

    public int hashCode() {
        String str = this.xid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.entitlementId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.canModify;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canCancel;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.usesRemaining;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EntitlementGuest(xid=" + this.xid + ", entitlementId=" + this.entitlementId + ", canModify=" + this.canModify + ", canCancel=" + this.canCancel + ", usesRemaining=" + this.usesRemaining + ")";
    }
}
