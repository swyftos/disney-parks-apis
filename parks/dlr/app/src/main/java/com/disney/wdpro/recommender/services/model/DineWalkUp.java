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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/DineWalkUp;", "Ljava/io/Serializable;", "offerId", "", "forecastWaitTime", "", "reservationCreationDateTime", "reservationStatus", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getOfferId", "()Ljava/lang/String;", "getForecastWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReservationCreationDateTime", "getReservationStatus", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/DineWalkUp;", "equals", "", "other", "", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class DineWalkUp implements Serializable {

    @Nullable
    private final Integer forecastWaitTime;

    @Nullable
    private final String offerId;

    @Nullable
    private final String reservationCreationDateTime;

    @Nullable
    private final String reservationStatus;

    public DineWalkUp() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DineWalkUp copy$default(DineWalkUp dineWalkUp, String str, Integer num, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dineWalkUp.offerId;
        }
        if ((i & 2) != 0) {
            num = dineWalkUp.forecastWaitTime;
        }
        if ((i & 4) != 0) {
            str2 = dineWalkUp.reservationCreationDateTime;
        }
        if ((i & 8) != 0) {
            str3 = dineWalkUp.reservationStatus;
        }
        return dineWalkUp.copy(str, num, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getForecastWaitTime() {
        return this.forecastWaitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReservationCreationDateTime() {
        return this.reservationCreationDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReservationStatus() {
        return this.reservationStatus;
    }

    @NotNull
    public final DineWalkUp copy(@Nullable String offerId, @Nullable Integer forecastWaitTime, @Nullable String reservationCreationDateTime, @Nullable String reservationStatus) {
        return new DineWalkUp(offerId, forecastWaitTime, reservationCreationDateTime, reservationStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineWalkUp)) {
            return false;
        }
        DineWalkUp dineWalkUp = (DineWalkUp) other;
        return Intrinsics.areEqual(this.offerId, dineWalkUp.offerId) && Intrinsics.areEqual(this.forecastWaitTime, dineWalkUp.forecastWaitTime) && Intrinsics.areEqual(this.reservationCreationDateTime, dineWalkUp.reservationCreationDateTime) && Intrinsics.areEqual(this.reservationStatus, dineWalkUp.reservationStatus);
    }

    @Nullable
    public final Integer getForecastWaitTime() {
        return this.forecastWaitTime;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final String getReservationCreationDateTime() {
        return this.reservationCreationDateTime;
    }

    @Nullable
    public final String getReservationStatus() {
        return this.reservationStatus;
    }

    public int hashCode() {
        String str = this.offerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.forecastWaitTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.reservationCreationDateTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reservationStatus;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineWalkUp(offerId=" + this.offerId + ", forecastWaitTime=" + this.forecastWaitTime + ", reservationCreationDateTime=" + this.reservationCreationDateTime + ", reservationStatus=" + this.reservationStatus + ")";
    }

    public DineWalkUp(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3) {
        this.offerId = str;
        this.forecastWaitTime = num;
        this.reservationCreationDateTime = str2;
        this.reservationStatus = str3;
    }

    public /* synthetic */ DineWalkUp(String str, Integer num, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
