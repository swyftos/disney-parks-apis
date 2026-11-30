package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JH\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0007\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "Ljava/io/Serializable;", "facilityId", "", "productId", "nextAvailableReturnTime", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "isMustDo", "", "hideNextAvailEABookingTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getFacilityId", "()Ljava/lang/String;", "getProductId", "getNextAvailableReturnTime", "()Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHideNextAvailEABookingTime", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "equals", "other", "", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class NextAvailEAExperience implements Serializable {

    @NotNull
    private final String facilityId;

    @Nullable
    private final Boolean hideNextAvailEABookingTime;

    @Nullable
    private final Boolean isMustDo;

    @Nullable
    private final DateTimeRange nextAvailableReturnTime;

    @Nullable
    private final String productId;

    public NextAvailEAExperience(@NotNull String str, @Nullable String str2, @Nullable DateTimeRange dateTimeRange, @Nullable Boolean bool, @Nullable Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        this.facilityId = str;
        this.productId = str2;
        this.nextAvailableReturnTime = dateTimeRange;
        this.isMustDo = bool;
        this.hideNextAvailEABookingTime = bool2;
    }

    public static /* synthetic */ NextAvailEAExperience copy$default(NextAvailEAExperience nextAvailEAExperience, String str, String str2, DateTimeRange dateTimeRange, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nextAvailEAExperience.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = nextAvailEAExperience.productId;
        }
        if ((i & 4) != 0) {
            dateTimeRange = nextAvailEAExperience.nextAvailableReturnTime;
        }
        if ((i & 8) != 0) {
            bool = nextAvailEAExperience.isMustDo;
        }
        if ((i & 16) != 0) {
            bool2 = nextAvailEAExperience.hideNextAvailEABookingTime;
        }
        Boolean bool3 = bool2;
        DateTimeRange dateTimeRange2 = dateTimeRange;
        return nextAvailEAExperience.copy(str, str2, dateTimeRange2, bool, bool3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DateTimeRange getNextAvailableReturnTime() {
        return this.nextAvailableReturnTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsMustDo() {
        return this.isMustDo;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHideNextAvailEABookingTime() {
        return this.hideNextAvailEABookingTime;
    }

    @NotNull
    public final NextAvailEAExperience copy(@NotNull String facilityId, @Nullable String productId, @Nullable DateTimeRange nextAvailableReturnTime, @Nullable Boolean isMustDo, @Nullable Boolean hideNextAvailEABookingTime) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new NextAvailEAExperience(facilityId, productId, nextAvailableReturnTime, isMustDo, hideNextAvailEABookingTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextAvailEAExperience)) {
            return false;
        }
        NextAvailEAExperience nextAvailEAExperience = (NextAvailEAExperience) other;
        return Intrinsics.areEqual(this.facilityId, nextAvailEAExperience.facilityId) && Intrinsics.areEqual(this.productId, nextAvailEAExperience.productId) && Intrinsics.areEqual(this.nextAvailableReturnTime, nextAvailEAExperience.nextAvailableReturnTime) && Intrinsics.areEqual(this.isMustDo, nextAvailEAExperience.isMustDo) && Intrinsics.areEqual(this.hideNextAvailEABookingTime, nextAvailEAExperience.hideNextAvailEABookingTime);
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final Boolean getHideNextAvailEABookingTime() {
        return this.hideNextAvailEABookingTime;
    }

    @Nullable
    public final DateTimeRange getNextAvailableReturnTime() {
        return this.nextAvailableReturnTime;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int iHashCode = this.facilityId.hashCode() * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DateTimeRange dateTimeRange = this.nextAvailableReturnTime;
        int iHashCode3 = (iHashCode2 + (dateTimeRange == null ? 0 : dateTimeRange.hashCode())) * 31;
        Boolean bool = this.isMustDo;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hideNextAvailEABookingTime;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public String toString() {
        return "NextAvailEAExperience(facilityId=" + this.facilityId + ", productId=" + this.productId + ", nextAvailableReturnTime=" + this.nextAvailableReturnTime + ", isMustDo=" + this.isMustDo + ", hideNextAvailEABookingTime=" + this.hideNextAvailEABookingTime + ")";
    }

    public /* synthetic */ NextAvailEAExperience(String str, String str2, DateTimeRange dateTimeRange, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : dateTimeRange, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : bool2);
    }
}
