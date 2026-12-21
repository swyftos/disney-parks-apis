package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PastVoyageItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nJ\u0016\u0010&\u001a\u00020\"2\u0006\u0010%\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003Jc\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\nHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\r\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001a¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "Ljava/io/Serializable;", "confirmationNumber", "", AnalyticsConstants.START_DATE_REASON, AnalyticsConstants.END_DATE_REASON, "stateroom", OnBoardMetricsAnalyticsConstants.SHIP, "Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "voyageHeaderItems", "", "voyageHeaderPosition", "stateRoomItems", "stateRoomPosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;IIII)V", "getConfirmationNumber", "()Ljava/lang/String;", "getStartDate", "getEndDate", "getStateroom", "getShip", "()Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "getVoyageHeaderItems", "()I", "setVoyageHeaderItems", "(I)V", "getVoyageHeaderPosition", "setVoyageHeaderPosition", "getStateRoomItems", "setStateRoomItems", "getStateRoomPosition", "setStateRoomPosition", "setVoyageHeaderValues", "", "headerItems", "headerPosition", "stateroomItems", "setStateRoomValues", "stateroomPosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PastVoyageItem implements Serializable {
    public static final int $stable = 8;
    private final String confirmationNumber;
    private final String endDate;
    private final ResShip ship;
    private final String startDate;
    private int stateRoomItems;
    private int stateRoomPosition;
    private final String stateroom;
    private int voyageHeaderItems;
    private int voyageHeaderPosition;

    public static /* synthetic */ PastVoyageItem copy$default(PastVoyageItem pastVoyageItem, String str, String str2, String str3, String str4, ResShip resShip, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = pastVoyageItem.confirmationNumber;
        }
        if ((i5 & 2) != 0) {
            str2 = pastVoyageItem.startDate;
        }
        if ((i5 & 4) != 0) {
            str3 = pastVoyageItem.endDate;
        }
        if ((i5 & 8) != 0) {
            str4 = pastVoyageItem.stateroom;
        }
        if ((i5 & 16) != 0) {
            resShip = pastVoyageItem.ship;
        }
        if ((i5 & 32) != 0) {
            i = pastVoyageItem.voyageHeaderItems;
        }
        if ((i5 & 64) != 0) {
            i2 = pastVoyageItem.voyageHeaderPosition;
        }
        if ((i5 & 128) != 0) {
            i3 = pastVoyageItem.stateRoomItems;
        }
        if ((i5 & 256) != 0) {
            i4 = pastVoyageItem.stateRoomPosition;
        }
        int i6 = i3;
        int i7 = i4;
        int i8 = i;
        int i9 = i2;
        ResShip resShip2 = resShip;
        String str5 = str3;
        return pastVoyageItem.copy(str, str2, str5, str4, resShip2, i8, i9, i6, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStateroom() {
        return this.stateroom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ResShip getShip() {
        return this.ship;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getVoyageHeaderItems() {
        return this.voyageHeaderItems;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getVoyageHeaderPosition() {
        return this.voyageHeaderPosition;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStateRoomItems() {
        return this.stateRoomItems;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getStateRoomPosition() {
        return this.stateRoomPosition;
    }

    public final PastVoyageItem copy(String confirmationNumber, String startDate, String endDate, String stateroom, ResShip ship, int voyageHeaderItems, int voyageHeaderPosition, int stateRoomItems, int stateRoomPosition) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(startDate, AnalyticsConstants.START_DATE_REASON);
        Intrinsics.checkNotNullParameter(endDate, AnalyticsConstants.END_DATE_REASON);
        Intrinsics.checkNotNullParameter(stateroom, "stateroom");
        Intrinsics.checkNotNullParameter(ship, OnBoardMetricsAnalyticsConstants.SHIP);
        return new PastVoyageItem(confirmationNumber, startDate, endDate, stateroom, ship, voyageHeaderItems, voyageHeaderPosition, stateRoomItems, stateRoomPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PastVoyageItem)) {
            return false;
        }
        PastVoyageItem pastVoyageItem = (PastVoyageItem) other;
        return Intrinsics.areEqual(this.confirmationNumber, pastVoyageItem.confirmationNumber) && Intrinsics.areEqual(this.startDate, pastVoyageItem.startDate) && Intrinsics.areEqual(this.endDate, pastVoyageItem.endDate) && Intrinsics.areEqual(this.stateroom, pastVoyageItem.stateroom) && Intrinsics.areEqual(this.ship, pastVoyageItem.ship) && this.voyageHeaderItems == pastVoyageItem.voyageHeaderItems && this.voyageHeaderPosition == pastVoyageItem.voyageHeaderPosition && this.stateRoomItems == pastVoyageItem.stateRoomItems && this.stateRoomPosition == pastVoyageItem.stateRoomPosition;
    }

    public int hashCode() {
        return (((((((((((((((this.confirmationNumber.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.stateroom.hashCode()) * 31) + this.ship.hashCode()) * 31) + Integer.hashCode(this.voyageHeaderItems)) * 31) + Integer.hashCode(this.voyageHeaderPosition)) * 31) + Integer.hashCode(this.stateRoomItems)) * 31) + Integer.hashCode(this.stateRoomPosition);
    }

    public String toString() {
        return "PastVoyageItem(confirmationNumber=" + this.confirmationNumber + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", stateroom=" + this.stateroom + ", ship=" + this.ship + ", voyageHeaderItems=" + this.voyageHeaderItems + ", voyageHeaderPosition=" + this.voyageHeaderPosition + ", stateRoomItems=" + this.stateRoomItems + ", stateRoomPosition=" + this.stateRoomPosition + ")";
    }

    public PastVoyageItem(String str, String str2, String str3, String str4, ResShip resShip, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "confirmationNumber");
        Intrinsics.checkNotNullParameter(str2, AnalyticsConstants.START_DATE_REASON);
        Intrinsics.checkNotNullParameter(str3, AnalyticsConstants.END_DATE_REASON);
        Intrinsics.checkNotNullParameter(str4, "stateroom");
        Intrinsics.checkNotNullParameter(resShip, OnBoardMetricsAnalyticsConstants.SHIP);
        this.confirmationNumber = str;
        this.startDate = str2;
        this.endDate = str3;
        this.stateroom = str4;
        this.ship = resShip;
        this.voyageHeaderItems = i;
        this.voyageHeaderPosition = i2;
        this.stateRoomItems = i3;
        this.stateRoomPosition = i4;
    }

    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getStateroom() {
        return this.stateroom;
    }

    public final ResShip getShip() {
        return this.ship;
    }

    public final int getVoyageHeaderItems() {
        return this.voyageHeaderItems;
    }

    public final void setVoyageHeaderItems(int i) {
        this.voyageHeaderItems = i;
    }

    public final int getVoyageHeaderPosition() {
        return this.voyageHeaderPosition;
    }

    public final void setVoyageHeaderPosition(int i) {
        this.voyageHeaderPosition = i;
    }

    public final int getStateRoomItems() {
        return this.stateRoomItems;
    }

    public final void setStateRoomItems(int i) {
        this.stateRoomItems = i;
    }

    public final int getStateRoomPosition() {
        return this.stateRoomPosition;
    }

    public final void setStateRoomPosition(int i) {
        this.stateRoomPosition = i;
    }

    public final void setVoyageHeaderValues(int headerItems, int headerPosition, int stateroomItems) {
        this.voyageHeaderItems = headerItems;
        this.voyageHeaderPosition = headerPosition;
        this.stateRoomItems = stateroomItems;
    }

    public final void setStateRoomValues(int stateroomItems, int stateroomPosition) {
        this.stateRoomItems = stateroomItems;
        this.stateRoomPosition = stateroomPosition;
    }
}
