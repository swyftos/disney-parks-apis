package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PastVoyageItemEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001(BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JW\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/PastVoyageItemEntity;", "", AnalyticsConstants.EVENT_ID, "", "confirmationNumber", "", AnalyticsConstants.START_DATE_REASON, AnalyticsConstants.END_DATE_REASON, "stateroom", OnBoardMetricsAnalyticsConstants.SHIP, "Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "selected", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;Z)V", "getId", "()I", "getConfirmationNumber", "()Ljava/lang/String;", "getStartDate", "getEndDate", "getStateroom", "getShip", "()Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "getSelected", "()Z", "toPastVoyageItem", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final /* data */ class PastVoyageItemEntity {
    private final String confirmationNumber;
    private final String endDate;
    private final int id;
    private final boolean selected;
    private final ResShip ship;
    private final String startDate;
    private final String stateroom;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ PastVoyageItemEntity copy$default(PastVoyageItemEntity pastVoyageItemEntity, int i, String str, String str2, String str3, String str4, ResShip resShip, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pastVoyageItemEntity.id;
        }
        if ((i2 & 2) != 0) {
            str = pastVoyageItemEntity.confirmationNumber;
        }
        if ((i2 & 4) != 0) {
            str2 = pastVoyageItemEntity.startDate;
        }
        if ((i2 & 8) != 0) {
            str3 = pastVoyageItemEntity.endDate;
        }
        if ((i2 & 16) != 0) {
            str4 = pastVoyageItemEntity.stateroom;
        }
        if ((i2 & 32) != 0) {
            resShip = pastVoyageItemEntity.ship;
        }
        if ((i2 & 64) != 0) {
            z = pastVoyageItemEntity.selected;
        }
        ResShip resShip2 = resShip;
        boolean z2 = z;
        String str5 = str4;
        String str6 = str2;
        return pastVoyageItemEntity.copy(i, str, str6, str3, str5, resShip2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStateroom() {
        return this.stateroom;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ResShip getShip() {
        return this.ship;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final PastVoyageItemEntity copy(int id, String confirmationNumber, String startDate, String endDate, String stateroom, ResShip ship, boolean selected) {
        Intrinsics.checkNotNullParameter(ship, OnBoardMetricsAnalyticsConstants.SHIP);
        return new PastVoyageItemEntity(id, confirmationNumber, startDate, endDate, stateroom, ship, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PastVoyageItemEntity)) {
            return false;
        }
        PastVoyageItemEntity pastVoyageItemEntity = (PastVoyageItemEntity) other;
        return this.id == pastVoyageItemEntity.id && Intrinsics.areEqual(this.confirmationNumber, pastVoyageItemEntity.confirmationNumber) && Intrinsics.areEqual(this.startDate, pastVoyageItemEntity.startDate) && Intrinsics.areEqual(this.endDate, pastVoyageItemEntity.endDate) && Intrinsics.areEqual(this.stateroom, pastVoyageItemEntity.stateroom) && Intrinsics.areEqual(this.ship, pastVoyageItemEntity.ship) && this.selected == pastVoyageItemEntity.selected;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.confirmationNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.startDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDate;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stateroom;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.ship.hashCode()) * 31) + Boolean.hashCode(this.selected);
    }

    public String toString() {
        return "PastVoyageItemEntity(id=" + this.id + ", confirmationNumber=" + this.confirmationNumber + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", stateroom=" + this.stateroom + ", ship=" + this.ship + ", selected=" + this.selected + ")";
    }

    public PastVoyageItemEntity(int i, String str, String str2, String str3, String str4, ResShip resShip, boolean z) {
        Intrinsics.checkNotNullParameter(resShip, OnBoardMetricsAnalyticsConstants.SHIP);
        this.id = i;
        this.confirmationNumber = str;
        this.startDate = str2;
        this.endDate = str3;
        this.stateroom = str4;
        this.ship = resShip;
        this.selected = z;
    }

    public /* synthetic */ PastVoyageItemEntity(int i, String str, String str2, String str3, String str4, ResShip resShip, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, str4, resShip, (i2 & 64) != 0 ? false : z);
    }

    public final int getId() {
        return this.id;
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

    public final boolean getSelected() {
        return this.selected;
    }

    public final PastVoyageItem toPastVoyageItem() {
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, this), PastVoyageItem.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (PastVoyageItem) objFromJson;
    }

    /* JADX INFO: compiled from: PastVoyageItemEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/PastVoyageItemEntity$Companion;", "", "<init>", "()V", "fromPastVoyageItem", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/PastVoyageItemEntity;", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PastVoyageItemEntity fromPastVoyageItem(PastVoyageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Gson gson = new Gson();
            Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, item), PastVoyageItemEntity.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (PastVoyageItemEntity) objFromJson;
        }
    }
}
