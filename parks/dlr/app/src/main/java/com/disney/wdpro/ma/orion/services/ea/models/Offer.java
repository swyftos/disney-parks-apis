package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002@ABw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0012HÆ\u0003J\t\u00107\u001a\u00020\u0014HÆ\u0003J\u0098\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010#\u001a\u0004\b%\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/Offer;", "", "id", "", "date", "Ljava/time/LocalDate;", "displayDate", "startTime", "Ljava/time/LocalTime;", "displayStartTime", "endTime", "displayEndTime", "pricePer", "", "displayPricePer", "totalPrice", "displayTotalPrice", "status", "Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$Status;", "changeStatus", "Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$ChangeStatus;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$Status;Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$ChangeStatus;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getDisplayDate", "getStartTime", "()Ljava/time/LocalTime;", "getDisplayStartTime", "getEndTime", "getDisplayEndTime", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPricePer", "getTotalPrice", "getDisplayTotalPrice", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$Status;", "getChangeStatus", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$ChangeStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$Status;Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$ChangeStatus;)Lcom/disney/wdpro/ma/orion/services/ea/models/Offer;", "equals", "", "other", "hashCode", "", "toString", "Status", "ChangeStatus", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Offer {

    @NotNull
    private final ChangeStatus changeStatus;

    @NotNull
    private final LocalDate date;

    @NotNull
    private final String displayDate;

    @NotNull
    private final String displayEndTime;

    @Nullable
    private final String displayPricePer;

    @NotNull
    private final String displayStartTime;

    @Nullable
    private final String displayTotalPrice;

    @NotNull
    private final LocalTime endTime;

    @NotNull
    private final String id;

    @Nullable
    private final Float pricePer;

    @NotNull
    private final LocalTime startTime;

    @NotNull
    private final Status status;

    @Nullable
    private final Float totalPrice;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$ChangeStatus;", "", "<init>", "(Ljava/lang/String;I)V", "PARK_HOPPING", "CHANGED", "NONE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ChangeStatus {
        PARK_HOPPING,
        CHANGED,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ChangeStatus> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/Offer$Status;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "DELETED", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        ACTIVE,
        DELETED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public Offer(@NotNull String str, @NotNull LocalDate localDate, @NotNull String str2, @NotNull LocalTime localTime, @NotNull String str3, @NotNull LocalTime localTime2, @NotNull String str4, @Nullable Float f, @Nullable String str5, @Nullable Float f2, @Nullable String str6, @NotNull Status status, @NotNull ChangeStatus changeStatus) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(str2, "displayDate");
        Intrinsics.checkNotNullParameter(localTime, "startTime");
        Intrinsics.checkNotNullParameter(str3, "displayStartTime");
        Intrinsics.checkNotNullParameter(localTime2, "endTime");
        Intrinsics.checkNotNullParameter(str4, "displayEndTime");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(changeStatus, "changeStatus");
        this.id = str;
        this.date = localDate;
        this.displayDate = str2;
        this.startTime = localTime;
        this.displayStartTime = str3;
        this.endTime = localTime2;
        this.displayEndTime = str4;
        this.pricePer = f;
        this.displayPricePer = str5;
        this.totalPrice = f2;
        this.displayTotalPrice = str6;
        this.status = status;
        this.changeStatus = changeStatus;
    }

    public static /* synthetic */ Offer copy$default(Offer offer, String str, LocalDate localDate, String str2, LocalTime localTime, String str3, LocalTime localTime2, String str4, Float f, String str5, Float f2, String str6, Status status, ChangeStatus changeStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offer.id;
        }
        return offer.copy(str, (i & 2) != 0 ? offer.date : localDate, (i & 4) != 0 ? offer.displayDate : str2, (i & 8) != 0 ? offer.startTime : localTime, (i & 16) != 0 ? offer.displayStartTime : str3, (i & 32) != 0 ? offer.endTime : localTime2, (i & 64) != 0 ? offer.displayEndTime : str4, (i & 128) != 0 ? offer.pricePer : f, (i & 256) != 0 ? offer.displayPricePer : str5, (i & 512) != 0 ? offer.totalPrice : f2, (i & 1024) != 0 ? offer.displayTotalPrice : str6, (i & NewHope.SENDB_BYTES) != 0 ? offer.status : status, (i & 4096) != 0 ? offer.changeStatus : changeStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ChangeStatus getChangeStatus() {
        return this.changeStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayDate() {
        return this.displayDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final Offer copy(@NotNull String id, @NotNull LocalDate date, @NotNull String displayDate, @NotNull LocalTime startTime, @NotNull String displayStartTime, @NotNull LocalTime endTime, @NotNull String displayEndTime, @Nullable Float pricePer, @Nullable String displayPricePer, @Nullable Float totalPrice, @Nullable String displayTotalPrice, @NotNull Status status, @NotNull ChangeStatus changeStatus) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(displayDate, "displayDate");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(displayStartTime, "displayStartTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(displayEndTime, "displayEndTime");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(changeStatus, "changeStatus");
        return new Offer(id, date, displayDate, startTime, displayStartTime, endTime, displayEndTime, pricePer, displayPricePer, totalPrice, displayTotalPrice, status, changeStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) other;
        return Intrinsics.areEqual(this.id, offer.id) && Intrinsics.areEqual(this.date, offer.date) && Intrinsics.areEqual(this.displayDate, offer.displayDate) && Intrinsics.areEqual(this.startTime, offer.startTime) && Intrinsics.areEqual(this.displayStartTime, offer.displayStartTime) && Intrinsics.areEqual(this.endTime, offer.endTime) && Intrinsics.areEqual(this.displayEndTime, offer.displayEndTime) && Intrinsics.areEqual(this.pricePer, offer.pricePer) && Intrinsics.areEqual(this.displayPricePer, offer.displayPricePer) && Intrinsics.areEqual(this.totalPrice, offer.totalPrice) && Intrinsics.areEqual(this.displayTotalPrice, offer.displayTotalPrice) && this.status == offer.status && this.changeStatus == offer.changeStatus;
    }

    @NotNull
    public final ChangeStatus getChangeStatus() {
        return this.changeStatus;
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final String getDisplayDate() {
        return this.displayDate;
    }

    @NotNull
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @Nullable
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @Nullable
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.displayDate.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.displayStartTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.displayEndTime.hashCode()) * 31;
        Float f = this.pricePer;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.displayPricePer;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Float f2 = this.totalPrice;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.displayTotalPrice;
        return ((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.status.hashCode()) * 31) + this.changeStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "Offer(id=" + this.id + ", date=" + this.date + ", displayDate=" + this.displayDate + ", startTime=" + this.startTime + ", displayStartTime=" + this.displayStartTime + ", endTime=" + this.endTime + ", displayEndTime=" + this.displayEndTime + ", pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ", totalPrice=" + this.totalPrice + ", displayTotalPrice=" + this.displayTotalPrice + ", status=" + this.status + ", changeStatus=" + this.changeStatus + ")";
    }
}
