package com.disney.wdpro.ma.orion.services.models.response;

import java.time.LocalDate;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00012Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jz\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/Offer;", "", "id", "", "date", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "pricePer", "", "totalPrice", "displayPricePer", "displayTotalPrice", "status", "Lcom/disney/wdpro/ma/orion/services/models/response/Offer$Status;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/response/Offer$Status;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTotalPrice", "getDisplayPricePer", "getDisplayTotalPrice", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/models/response/Offer$Status;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/response/Offer$Status;)Lcom/disney/wdpro/ma/orion/services/models/response/Offer;", "equals", "", "other", "hashCode", "", "toString", "Status", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Offer {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String displayPricePer;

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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/Offer$Status;", "", "<init>", "(Ljava/lang/String;I)V", "CHANGED", "PARK_HOPPING", "NONE", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        CHANGED,
        PARK_HOPPING,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public Offer(@Nullable String str, @Nullable LocalDate localDate, @Nullable LocalTime localTime, @Nullable LocalTime localTime2, @Nullable Float f, @Nullable Float f2, @Nullable String str2, @Nullable String str3, @Nullable Status status) {
        this.id = str;
        this.date = localDate;
        this.startTime = localTime;
        this.endTime = localTime2;
        this.pricePer = f;
        this.totalPrice = f2;
        this.displayPricePer = str2;
        this.displayTotalPrice = str3;
        this.status = status;
    }

    public static /* synthetic */ Offer copy$default(Offer offer, String str, LocalDate localDate, LocalTime localTime, LocalTime localTime2, Float f, Float f2, String str2, String str3, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offer.id;
        }
        if ((i & 2) != 0) {
            localDate = offer.date;
        }
        if ((i & 4) != 0) {
            localTime = offer.startTime;
        }
        if ((i & 8) != 0) {
            localTime2 = offer.endTime;
        }
        if ((i & 16) != 0) {
            f = offer.pricePer;
        }
        if ((i & 32) != 0) {
            f2 = offer.totalPrice;
        }
        if ((i & 64) != 0) {
            str2 = offer.displayPricePer;
        }
        if ((i & 128) != 0) {
            str3 = offer.displayTotalPrice;
        }
        if ((i & 256) != 0) {
            status = offer.status;
        }
        String str4 = str3;
        Status status2 = status;
        Float f3 = f2;
        String str5 = str2;
        Float f4 = f;
        LocalTime localTime3 = localTime;
        return offer.copy(str, localDate, localTime3, localTime2, f4, f3, str5, str4, status2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final Offer copy(@Nullable String id, @Nullable LocalDate date, @Nullable LocalTime startTime, @Nullable LocalTime endTime, @Nullable Float pricePer, @Nullable Float totalPrice, @Nullable String displayPricePer, @Nullable String displayTotalPrice, @Nullable Status status) {
        return new Offer(id, date, startTime, endTime, pricePer, totalPrice, displayPricePer, displayTotalPrice, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) other;
        return Intrinsics.areEqual(this.id, offer.id) && Intrinsics.areEqual(this.date, offer.date) && Intrinsics.areEqual(this.startTime, offer.startTime) && Intrinsics.areEqual(this.endTime, offer.endTime) && Intrinsics.areEqual(this.pricePer, offer.pricePer) && Intrinsics.areEqual(this.totalPrice, offer.totalPrice) && Intrinsics.areEqual(this.displayPricePer, offer.displayPricePer) && Intrinsics.areEqual(this.displayTotalPrice, offer.displayTotalPrice) && this.status == offer.status;
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getDisplayPricePer() {
        return this.displayPricePer;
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
        LocalTime localTime = this.startTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        int iHashCode4 = (iHashCode3 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        Float f = this.pricePer;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.totalPrice;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.displayPricePer;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayTotalPrice;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Status status = this.status;
        return iHashCode8 + (status != null ? status.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Offer(id=" + this.id + ", date=" + this.date + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", pricePer=" + this.pricePer + ", totalPrice=" + this.totalPrice + ", displayPricePer=" + this.displayPricePer + ", displayTotalPrice=" + this.displayTotalPrice + ", status=" + this.status + ")";
    }
}
