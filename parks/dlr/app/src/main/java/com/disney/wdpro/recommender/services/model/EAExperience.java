package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0096\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0004H\u0016J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001dJZ\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010,R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/EAExperience;", "Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "Ljava/io/Serializable;", "facilityId", "", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "productId", "nextAvailableReturnTime", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "pricePerPerson", "", "hideEABookingTime", "", "<init>", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Conflict;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Ljava/lang/Float;Ljava/lang/Boolean;)V", "getFacilityId", "()Ljava/lang/String;", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "[Lcom/disney/wdpro/recommender/services/model/Conflict;", "getProductId", "getNextAvailableReturnTime", "()Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "getPricePerPerson", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHideEABookingTime", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "equals", "other", "", "hashCode", "", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Conflict;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Ljava/lang/Float;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/EAExperience;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class EAExperience implements IEAExperience, Serializable {

    @Nullable
    private final Conflict[] conflicts;

    @NotNull
    private final String facilityId;

    @Nullable
    private final Boolean hideEABookingTime;

    @Nullable
    private final DateTimeRange nextAvailableReturnTime;

    @Nullable
    private final Float pricePerPerson;

    @Nullable
    private final String productId;

    public EAExperience() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ EAExperience copy$default(EAExperience eAExperience, String str, Conflict[] conflictArr, String str2, DateTimeRange dateTimeRange, Float f, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eAExperience.facilityId;
        }
        if ((i & 2) != 0) {
            conflictArr = eAExperience.conflicts;
        }
        if ((i & 4) != 0) {
            str2 = eAExperience.productId;
        }
        if ((i & 8) != 0) {
            dateTimeRange = eAExperience.nextAvailableReturnTime;
        }
        if ((i & 16) != 0) {
            f = eAExperience.pricePerPerson;
        }
        if ((i & 32) != 0) {
            bool = eAExperience.hideEABookingTime;
        }
        Float f2 = f;
        Boolean bool2 = bool;
        return eAExperience.copy(str, conflictArr, str2, dateTimeRange, f2, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DateTimeRange getNextAvailableReturnTime() {
        return this.nextAvailableReturnTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getPricePerPerson() {
        return this.pricePerPerson;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHideEABookingTime() {
        return this.hideEABookingTime;
    }

    @NotNull
    public final EAExperience copy(@NotNull String facilityId, @Nullable Conflict[] conflicts, @Nullable String productId, @Nullable DateTimeRange nextAvailableReturnTime, @Nullable Float pricePerPerson, @Nullable Boolean hideEABookingTime) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new EAExperience(facilityId, conflicts, productId, nextAvailableReturnTime, pricePerPerson, hideEABookingTime);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof EAExperience))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.EAExperience");
            EAExperience eAExperience = (EAExperience) other;
            if (Intrinsics.areEqual(getFacilityId(), eAExperience.getFacilityId()) && Arrays.equals(getConflicts(), eAExperience.getConflicts()) && Intrinsics.areEqual(getProductId(), eAExperience.getProductId()) && Intrinsics.areEqual(getNextAvailableReturnTime(), eAExperience.getNextAvailableReturnTime()) && Intrinsics.areEqual(getPricePerPerson(), eAExperience.getPricePerPerson()) && Intrinsics.areEqual(getHideEABookingTime(), eAExperience.getHideEABookingTime())) {
                return true;
            }
        }
        return false;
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
        return o.b(new Object[]{getFacilityId(), getConflicts(), getProductId(), getNextAvailableReturnTime(), getPricePerPerson(), getHideEABookingTime()});
    }

    @NotNull
    public String toString() {
        return "{facilityId: " + getFacilityId() + ", conflicts: " + getConflicts() + ", productId: " + getProductId() + ", nextAvailableReturnTime: " + getNextAvailableReturnTime() + ", pricePerPerson: " + getPricePerPerson() + ", hideEABookingTime: " + getHideEABookingTime() + "}";
    }

    public EAExperience(@NotNull String str, @Nullable Conflict[] conflictArr, @Nullable String str2, @Nullable DateTimeRange dateTimeRange, @Nullable Float f, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        this.facilityId = str;
        this.conflicts = conflictArr;
        this.productId = str2;
        this.nextAvailableReturnTime = dateTimeRange;
        this.pricePerPerson = f;
        this.hideEABookingTime = bool;
    }

    public /* synthetic */ EAExperience(String str, Conflict[] conflictArr, String str2, DateTimeRange dateTimeRange, Float f, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : conflictArr, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : dateTimeRange, (i & 16) != 0 ? null : f, (i & 32) != 0 ? null : bool);
    }
}
