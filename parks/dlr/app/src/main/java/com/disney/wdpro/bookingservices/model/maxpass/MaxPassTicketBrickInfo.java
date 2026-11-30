package com.disney.wdpro.bookingservices.model.maxpass;

import com.disney.wdpro.bookingservices.model.Price;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassTicketBrickInfo;", "Ljava/io/Serializable;", "validDate", "Ljava/util/Date;", "productTypeName", "", "parkName", "perItemSubTotal", "Lcom/disney/wdpro/bookingservices/model/Price;", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Price;)V", "getValidDate", "()Ljava/util/Date;", "getProductTypeName", "()Ljava/lang/String;", "getParkName", "getPerItemSubTotal", "()Lcom/disney/wdpro/bookingservices/model/Price;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MaxPassTicketBrickInfo implements Serializable {

    @NotNull
    private final String parkName;

    @NotNull
    private final Price perItemSubTotal;

    @NotNull
    private final String productTypeName;

    @NotNull
    private final Date validDate;

    public MaxPassTicketBrickInfo(@NotNull Date date, @NotNull String str, @NotNull String str2, @NotNull Price price) {
        Intrinsics.checkNotNullParameter(date, "validDate");
        Intrinsics.checkNotNullParameter(str, "productTypeName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(price, "perItemSubTotal");
        this.validDate = date;
        this.productTypeName = str;
        this.parkName = str2;
        this.perItemSubTotal = price;
    }

    public static /* synthetic */ MaxPassTicketBrickInfo copy$default(MaxPassTicketBrickInfo maxPassTicketBrickInfo, Date date, String str, String str2, Price price, int i, Object obj) {
        if ((i & 1) != 0) {
            date = maxPassTicketBrickInfo.validDate;
        }
        if ((i & 2) != 0) {
            str = maxPassTicketBrickInfo.productTypeName;
        }
        if ((i & 4) != 0) {
            str2 = maxPassTicketBrickInfo.parkName;
        }
        if ((i & 8) != 0) {
            price = maxPassTicketBrickInfo.perItemSubTotal;
        }
        return maxPassTicketBrickInfo.copy(date, str, str2, price);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getValidDate() {
        return this.validDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductTypeName() {
        return this.productTypeName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Price getPerItemSubTotal() {
        return this.perItemSubTotal;
    }

    @NotNull
    public final MaxPassTicketBrickInfo copy(@NotNull Date validDate, @NotNull String productTypeName, @NotNull String parkName, @NotNull Price perItemSubTotal) {
        Intrinsics.checkNotNullParameter(validDate, "validDate");
        Intrinsics.checkNotNullParameter(productTypeName, "productTypeName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(perItemSubTotal, "perItemSubTotal");
        return new MaxPassTicketBrickInfo(validDate, productTypeName, parkName, perItemSubTotal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaxPassTicketBrickInfo)) {
            return false;
        }
        MaxPassTicketBrickInfo maxPassTicketBrickInfo = (MaxPassTicketBrickInfo) other;
        return Intrinsics.areEqual(this.validDate, maxPassTicketBrickInfo.validDate) && Intrinsics.areEqual(this.productTypeName, maxPassTicketBrickInfo.productTypeName) && Intrinsics.areEqual(this.parkName, maxPassTicketBrickInfo.parkName) && Intrinsics.areEqual(this.perItemSubTotal, maxPassTicketBrickInfo.perItemSubTotal);
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final Price getPerItemSubTotal() {
        return this.perItemSubTotal;
    }

    @NotNull
    public final String getProductTypeName() {
        return this.productTypeName;
    }

    @NotNull
    public final Date getValidDate() {
        return this.validDate;
    }

    public int hashCode() {
        return (((((this.validDate.hashCode() * 31) + this.productTypeName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.perItemSubTotal.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaxPassTicketBrickInfo(validDate=" + this.validDate + ", productTypeName=" + this.productTypeName + ", parkName=" + this.parkName + ", perItemSubTotal=" + this.perItemSubTotal + ")";
    }
}
