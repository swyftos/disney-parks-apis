package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ParkDate;", "", "day", "", "parks", "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;)V", "getDay", "()Ljava/lang/String;", "getParks", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/ParkDate;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ParkDate {

    @NotNull
    private final String day;

    @NotNull
    private final String[] parks;

    public ParkDate(@NotNull String str, @NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "day");
        Intrinsics.checkNotNullParameter(strArr, "parks");
        this.day = str;
        this.parks = strArr;
    }

    public static /* synthetic */ ParkDate copy$default(ParkDate parkDate, String str, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parkDate.day;
        }
        if ((i & 2) != 0) {
            strArr = parkDate.parks;
        }
        return parkDate.copy(str, strArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDay() {
        return this.day;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getParks() {
        return this.parks;
    }

    @NotNull
    public final ParkDate copy(@NotNull String day, @NotNull String[] parks) {
        Intrinsics.checkNotNullParameter(day, "day");
        Intrinsics.checkNotNullParameter(parks, "parks");
        return new ParkDate(day, parks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkDate)) {
            return false;
        }
        ParkDate parkDate = (ParkDate) other;
        return Intrinsics.areEqual(this.day, parkDate.day) && Intrinsics.areEqual(this.parks, parkDate.parks);
    }

    @NotNull
    public final String getDay() {
        return this.day;
    }

    @NotNull
    public final String[] getParks() {
        return this.parks;
    }

    public int hashCode() {
        return (this.day.hashCode() * 31) + Arrays.hashCode(this.parks);
    }

    @NotNull
    public String toString() {
        return "ParkDate(day=" + this.day + ", parks=" + Arrays.toString(this.parks) + ")";
    }
}
