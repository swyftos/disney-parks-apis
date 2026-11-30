package com.disney.wdpro.ma.orion.services.models;

import java.time.LocalDate;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00010BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003Jc\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/Offer;", "", "id", "", "date", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "pricePer", "", "totalPrice", "displayPricePer", "displayTotalPrice", "status", "Lcom/disney/wdpro/ma/orion/services/models/Offer$Status;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;FFLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/Offer$Status;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getPricePer", "()F", "getTotalPrice", "getDisplayPricePer", "getDisplayTotalPrice", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/models/Offer$Status;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Status", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Offer {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final String displayPricePer;

    @NotNull
    private final String displayTotalPrice;

    @NotNull
    private final LocalTime endTime;

    @NotNull
    private final String id;
    private final float pricePer;

    @NotNull
    private final LocalTime startTime;

    @NotNull
    private final Status status;
    private final float totalPrice;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/Offer$Status;", "", "<init>", "(Ljava/lang/String;I)V", "CHANGED", "PARK_HOPPING", "NONE", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public Offer(@NotNull String str, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, float f, float f2, @NotNull String str2, @NotNull String str3, @NotNull Status status) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(localTime, "startTime");
        Intrinsics.checkNotNullParameter(localTime2, "endTime");
        Intrinsics.checkNotNullParameter(str2, "displayPricePer");
        Intrinsics.checkNotNullParameter(str3, "displayTotalPrice");
        Intrinsics.checkNotNullParameter(status, "status");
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

    public static /* synthetic */ Offer copy$default(Offer offer, String str, LocalDate localDate, LocalTime localTime, LocalTime localTime2, float f, float f2, String str2, String str3, Status status, int i, Object obj) {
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
        float f3 = f2;
        String str5 = str2;
        float f4 = f;
        LocalTime localTime3 = localTime;
        return offer.copy(str, localDate, localTime3, localTime2, f4, f3, str5, str4, status2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final Offer copy(@NotNull String id, @NotNull LocalDate date, @NotNull LocalTime startTime, @NotNull LocalTime endTime, float pricePer, float totalPrice, @NotNull String displayPricePer, @NotNull String displayTotalPrice, @NotNull Status status) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(displayPricePer, "displayPricePer");
        Intrinsics.checkNotNullParameter(displayTotalPrice, "displayTotalPrice");
        Intrinsics.checkNotNullParameter(status, "status");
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
        return Intrinsics.areEqual(this.id, offer.id) && Intrinsics.areEqual(this.date, offer.date) && Intrinsics.areEqual(this.startTime, offer.startTime) && Intrinsics.areEqual(this.endTime, offer.endTime) && Float.compare(this.pricePer, offer.pricePer) == 0 && Float.compare(this.totalPrice, offer.totalPrice) == 0 && Intrinsics.areEqual(this.displayPricePer, offer.displayPricePer) && Intrinsics.areEqual(this.displayTotalPrice, offer.displayTotalPrice) && this.status == offer.status;
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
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

    public final float getPricePer() {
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

    public final float getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + Float.hashCode(this.pricePer)) * 31) + Float.hashCode(this.totalPrice)) * 31) + this.displayPricePer.hashCode()) * 31) + this.displayTotalPrice.hashCode()) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "Offer(id=" + this.id + ", date=" + this.date + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", pricePer=" + this.pricePer + ", totalPrice=" + this.totalPrice + ", displayPricePer=" + this.displayPricePer + ", displayTotalPrice=" + this.displayTotalPrice + ", status=" + this.status + ")";
    }
}
