package com.disney.wdpro.ma.orion.services.ea.models.response;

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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002@AB\u0089\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0014HÆ\u0003Jª\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010#\u001a\u0004\b%\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;", "", "id", "", "date", "Ljava/time/LocalDate;", "displayDate", "startTime", "Ljava/time/LocalTime;", "displayStartTime", "endTime", "displayEndTime", "pricePer", "", "displayPricePer", "totalPrice", "displayTotalPrice", "status", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$Status;", "changeStatus", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$ChangeStatus;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$Status;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$ChangeStatus;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getDisplayDate", "getStartTime", "()Ljava/time/LocalTime;", "getDisplayStartTime", "getEndTime", "getDisplayEndTime", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPricePer", "getTotalPrice", "getDisplayTotalPrice", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$Status;", "getChangeStatus", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$ChangeStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$Status;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$ChangeStatus;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;", "equals", "", "other", "hashCode", "", "toString", "Status", "ChangeStatus", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Offer {

    @Nullable
    private final ChangeStatus changeStatus;

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String displayDate;

    @Nullable
    private final String displayEndTime;

    @Nullable
    private final String displayPricePer;

    @Nullable
    private final String displayStartTime;

    @Nullable
    private final String displayTotalPrice;

    @Nullable
    private final LocalTime endTime;

    @Nullable
    private final String id;

    @Nullable
    private final Float pricePer;

    @Nullable
    private final LocalTime startTime;

    @Nullable
    private final Status status;

    @Nullable
    private final Float totalPrice;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$ChangeStatus;", "", "<init>", "(Ljava/lang/String;I)V", "PARK_HOPPING", "CHANGED", "NONE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer$Status;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "DELETED", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        ACTIVE,
        DELETED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public Offer(@Nullable String str, @Nullable LocalDate localDate, @Nullable String str2, @Nullable LocalTime localTime, @Nullable String str3, @Nullable LocalTime localTime2, @Nullable String str4, @Nullable Float f, @Nullable String str5, @Nullable Float f2, @Nullable String str6, @Nullable Status status, @Nullable ChangeStatus changeStatus) {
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

    @Nullable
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

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ChangeStatus getChangeStatus() {
        return this.changeStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayDate() {
        return this.displayDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @Nullable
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
    public final Offer copy(@Nullable String id, @Nullable LocalDate date, @Nullable String displayDate, @Nullable LocalTime startTime, @Nullable String displayStartTime, @Nullable LocalTime endTime, @Nullable String displayEndTime, @Nullable Float pricePer, @Nullable String displayPricePer, @Nullable Float totalPrice, @Nullable String displayTotalPrice, @Nullable Status status, @Nullable ChangeStatus changeStatus) {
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

    @Nullable
    public final ChangeStatus getChangeStatus() {
        return this.changeStatus;
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getDisplayDate() {
        return this.displayDate;
    }

    @Nullable
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @Nullable
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @Nullable
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @Nullable
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @Nullable
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDate localDate = this.date;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        String str2 = this.displayDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalTime localTime = this.startTime;
        int iHashCode4 = (iHashCode3 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str3 = this.displayStartTime;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        int iHashCode6 = (iHashCode5 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        String str4 = this.displayEndTime;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.pricePer;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        String str5 = this.displayPricePer;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Float f2 = this.totalPrice;
        int iHashCode10 = (iHashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str6 = this.displayTotalPrice;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Status status = this.status;
        int iHashCode12 = (iHashCode11 + (status == null ? 0 : status.hashCode())) * 31;
        ChangeStatus changeStatus = this.changeStatus;
        return iHashCode12 + (changeStatus != null ? changeStatus.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Offer(id=" + this.id + ", date=" + this.date + ", displayDate=" + this.displayDate + ", startTime=" + this.startTime + ", displayStartTime=" + this.displayStartTime + ", endTime=" + this.endTime + ", displayEndTime=" + this.displayEndTime + ", pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ", totalPrice=" + this.totalPrice + ", displayTotalPrice=" + this.displayTotalPrice + ", status=" + this.status + ", changeStatus=" + this.changeStatus + ")";
    }
}
