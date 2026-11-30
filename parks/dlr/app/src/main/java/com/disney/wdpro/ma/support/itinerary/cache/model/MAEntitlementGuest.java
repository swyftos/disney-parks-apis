package com.disney.wdpro.ma.support.itinerary.cache.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\n\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAEntitlementGuest;", "", "guestId", "", "planId", "canModify", "", "canCancel", "usesRemaining", "", "isOwner", "bookingId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getPlanId", "getCanModify", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanCancel", "getUsesRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBookingId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAEntitlementGuest;", "equals", "other", "hashCode", "toString", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAEntitlementGuest {

    @Nullable
    private final String bookingId;

    @Nullable
    private final Boolean canCancel;

    @Nullable
    private final Boolean canModify;

    @Nullable
    private final String guestId;

    @Nullable
    private final Boolean isOwner;

    @Nullable
    private final String planId;

    @Nullable
    private final Integer usesRemaining;

    public MAEntitlementGuest(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Boolean bool3, @Nullable String str3) {
        this.guestId = str;
        this.planId = str2;
        this.canModify = bool;
        this.canCancel = bool2;
        this.usesRemaining = num;
        this.isOwner = bool3;
        this.bookingId = str3;
    }

    public static /* synthetic */ MAEntitlementGuest copy$default(MAEntitlementGuest mAEntitlementGuest, String str, String str2, Boolean bool, Boolean bool2, Integer num, Boolean bool3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAEntitlementGuest.guestId;
        }
        if ((i & 2) != 0) {
            str2 = mAEntitlementGuest.planId;
        }
        if ((i & 4) != 0) {
            bool = mAEntitlementGuest.canModify;
        }
        if ((i & 8) != 0) {
            bool2 = mAEntitlementGuest.canCancel;
        }
        if ((i & 16) != 0) {
            num = mAEntitlementGuest.usesRemaining;
        }
        if ((i & 32) != 0) {
            bool3 = mAEntitlementGuest.isOwner;
        }
        if ((i & 64) != 0) {
            str3 = mAEntitlementGuest.bookingId;
        }
        Boolean bool4 = bool3;
        String str4 = str3;
        Integer num2 = num;
        Boolean bool5 = bool;
        return mAEntitlementGuest.copy(str, str2, bool5, bool2, num2, bool4, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanId() {
        return this.planId;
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

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsOwner() {
        return this.isOwner;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    @NotNull
    public final MAEntitlementGuest copy(@Nullable String guestId, @Nullable String planId, @Nullable Boolean canModify, @Nullable Boolean canCancel, @Nullable Integer usesRemaining, @Nullable Boolean isOwner, @Nullable String bookingId) {
        return new MAEntitlementGuest(guestId, planId, canModify, canCancel, usesRemaining, isOwner, bookingId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAEntitlementGuest)) {
            return false;
        }
        MAEntitlementGuest mAEntitlementGuest = (MAEntitlementGuest) other;
        return Intrinsics.areEqual(this.guestId, mAEntitlementGuest.guestId) && Intrinsics.areEqual(this.planId, mAEntitlementGuest.planId) && Intrinsics.areEqual(this.canModify, mAEntitlementGuest.canModify) && Intrinsics.areEqual(this.canCancel, mAEntitlementGuest.canCancel) && Intrinsics.areEqual(this.usesRemaining, mAEntitlementGuest.usesRemaining) && Intrinsics.areEqual(this.isOwner, mAEntitlementGuest.isOwner) && Intrinsics.areEqual(this.bookingId, mAEntitlementGuest.bookingId);
    }

    @Nullable
    public final String getBookingId() {
        return this.bookingId;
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
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getPlanId() {
        return this.planId;
    }

    @Nullable
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    public int hashCode() {
        String str = this.guestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.planId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.canModify;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canCancel;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.usesRemaining;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.isOwner;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.bookingId;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @Nullable
    public final Boolean isOwner() {
        return this.isOwner;
    }

    @NotNull
    public String toString() {
        return "MAEntitlementGuest(guestId=" + this.guestId + ", planId=" + this.planId + ", canModify=" + this.canModify + ", canCancel=" + this.canCancel + ", usesRemaining=" + this.usesRemaining + ", isOwner=" + this.isOwner + ", bookingId=" + this.bookingId + ")";
    }
}
