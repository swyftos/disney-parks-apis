package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013Jf\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0004\u0010\u0013R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001e\u0010\u0013¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3EAExperience;", "Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "facilityId", "", "isMustDo", "", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "productId", "nextAvailableReturnTime", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "pricePerPerson", "", "hideEABookingTime", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;[Lcom/disney/wdpro/recommender/services/model/Conflict;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Ljava/lang/Float;Ljava/lang/Boolean;)V", "getFacilityId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "[Lcom/disney/wdpro/recommender/services/model/Conflict;", "getProductId", "getNextAvailableReturnTime", "()Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "getPricePerPerson", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHideEABookingTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;[Lcom/disney/wdpro/recommender/services/model/Conflict;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Ljava/lang/Float;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/V3EAExperience;", "equals", "other", "", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3EAExperience implements IEAExperience {

    @Nullable
    private final Conflict[] conflicts;

    @NotNull
    private final String facilityId;

    @Nullable
    private final Boolean hideEABookingTime;

    @Nullable
    private final Boolean isMustDo;

    @Nullable
    private final DateTimeRange nextAvailableReturnTime;

    @Nullable
    private final Float pricePerPerson;

    @Nullable
    private final String productId;

    public V3EAExperience(@NotNull String str, @Nullable Boolean bool, @Nullable Conflict[] conflictArr, @Nullable String str2, @Nullable DateTimeRange dateTimeRange, @Nullable Float f, @Nullable Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        this.facilityId = str;
        this.isMustDo = bool;
        this.conflicts = conflictArr;
        this.productId = str2;
        this.nextAvailableReturnTime = dateTimeRange;
        this.pricePerPerson = f;
        this.hideEABookingTime = bool2;
    }

    public static /* synthetic */ V3EAExperience copy$default(V3EAExperience v3EAExperience, String str, Boolean bool, Conflict[] conflictArr, String str2, DateTimeRange dateTimeRange, Float f, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3EAExperience.facilityId;
        }
        if ((i & 2) != 0) {
            bool = v3EAExperience.isMustDo;
        }
        if ((i & 4) != 0) {
            conflictArr = v3EAExperience.conflicts;
        }
        if ((i & 8) != 0) {
            str2 = v3EAExperience.productId;
        }
        if ((i & 16) != 0) {
            dateTimeRange = v3EAExperience.nextAvailableReturnTime;
        }
        if ((i & 32) != 0) {
            f = v3EAExperience.pricePerPerson;
        }
        if ((i & 64) != 0) {
            bool2 = v3EAExperience.hideEABookingTime;
        }
        Float f2 = f;
        Boolean bool3 = bool2;
        DateTimeRange dateTimeRange2 = dateTimeRange;
        Conflict[] conflictArr2 = conflictArr;
        return v3EAExperience.copy(str, bool, conflictArr2, str2, dateTimeRange2, f2, bool3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsMustDo() {
        return this.isMustDo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DateTimeRange getNextAvailableReturnTime() {
        return this.nextAvailableReturnTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getPricePerPerson() {
        return this.pricePerPerson;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getHideEABookingTime() {
        return this.hideEABookingTime;
    }

    @NotNull
    public final V3EAExperience copy(@NotNull String facilityId, @Nullable Boolean isMustDo, @Nullable Conflict[] conflicts, @Nullable String productId, @Nullable DateTimeRange nextAvailableReturnTime, @Nullable Float pricePerPerson, @Nullable Boolean hideEABookingTime) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new V3EAExperience(facilityId, isMustDo, conflicts, productId, nextAvailableReturnTime, pricePerPerson, hideEABookingTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3EAExperience)) {
            return false;
        }
        V3EAExperience v3EAExperience = (V3EAExperience) other;
        return Intrinsics.areEqual(this.facilityId, v3EAExperience.facilityId) && Intrinsics.areEqual(this.isMustDo, v3EAExperience.isMustDo) && Intrinsics.areEqual(this.conflicts, v3EAExperience.conflicts) && Intrinsics.areEqual(this.productId, v3EAExperience.productId) && Intrinsics.areEqual(this.nextAvailableReturnTime, v3EAExperience.nextAvailableReturnTime) && Intrinsics.areEqual(this.pricePerPerson, v3EAExperience.pricePerPerson) && Intrinsics.areEqual(this.hideEABookingTime, v3EAExperience.hideEABookingTime);
    }

    @Override // com.disney.wdpro.recommender.services.model.IEAExperience
    @Nullable
    public Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Override // com.disney.wdpro.recommender.services.model.IEAExperience
    @NotNull
    public String getFacilityId() {
        return this.facilityId;
    }

    @Override // com.disney.wdpro.recommender.services.model.IEAExperience
    @Nullable
    public Boolean getHideEABookingTime() {
        return this.hideEABookingTime;
    }

    @Override // com.disney.wdpro.recommender.services.model.IEAExperience
    @Nullable
    public DateTimeRange getNextAvailableReturnTime() {
        return this.nextAvailableReturnTime;
    }

    @Override // com.disney.wdpro.recommender.services.model.IEAExperience
    @Nullable
    public Float getPricePerPerson() {
        return this.pricePerPerson;
    }

    @Override // com.disney.wdpro.recommender.services.model.IEAExperience
    @Nullable
    public String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int iHashCode = this.facilityId.hashCode() * 31;
        Boolean bool = this.isMustDo;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Conflict[] conflictArr = this.conflicts;
        int iHashCode3 = (iHashCode2 + (conflictArr == null ? 0 : Arrays.hashCode(conflictArr))) * 31;
        String str = this.productId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        DateTimeRange dateTimeRange = this.nextAvailableReturnTime;
        int iHashCode5 = (iHashCode4 + (dateTimeRange == null ? 0 : dateTimeRange.hashCode())) * 31;
        Float f = this.pricePerPerson;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool2 = this.hideEABookingTime;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public String toString() {
        return "V3EAExperience(facilityId=" + this.facilityId + ", isMustDo=" + this.isMustDo + ", conflicts=" + Arrays.toString(this.conflicts) + ", productId=" + this.productId + ", nextAvailableReturnTime=" + this.nextAvailableReturnTime + ", pricePerPerson=" + this.pricePerPerson + ", hideEABookingTime=" + this.hideEABookingTime + ")";
    }

    public /* synthetic */ V3EAExperience(String str, Boolean bool, Conflict[] conflictArr, String str2, DateTimeRange dateTimeRange, Float f, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : conflictArr, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : dateTimeRange, (i & 32) != 0 ? null : f, (i & 64) != 0 ? null : bool2);
    }
}
