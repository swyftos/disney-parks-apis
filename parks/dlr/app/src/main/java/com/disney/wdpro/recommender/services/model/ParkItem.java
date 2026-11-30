package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JD\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ParkItem;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.GUEST_IDS, "", RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, "<init>", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getStartTime", "getEndTime", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/ParkItem;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ParkItem {

    @Nullable
    private final String endTime;

    @Nullable
    private final String[] guestIds;

    @Nullable
    private final String parkId;

    @Nullable
    private final String startTime;

    public ParkItem() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ParkItem copy$default(ParkItem parkItem, String str, String[] strArr, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parkItem.parkId;
        }
        if ((i & 2) != 0) {
            strArr = parkItem.guestIds;
        }
        if ((i & 4) != 0) {
            str2 = parkItem.startTime;
        }
        if ((i & 8) != 0) {
            str3 = parkItem.endTime;
        }
        return parkItem.copy(str, strArr, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final ParkItem copy(@Nullable String parkId, @Nullable String[] guestIds, @Nullable String startTime, @Nullable String endTime) {
        return new ParkItem(parkId, guestIds, startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkItem)) {
            return false;
        }
        ParkItem parkItem = (ParkItem) other;
        return Intrinsics.areEqual(this.parkId, parkItem.parkId) && Intrinsics.areEqual(this.guestIds, parkItem.guestIds) && Intrinsics.areEqual(this.startTime, parkItem.startTime) && Intrinsics.areEqual(this.endTime, parkItem.endTime);
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        String str = this.parkId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String[] strArr = this.guestIds;
        int iHashCode2 = (iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String str2 = this.startTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endTime;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkItem(parkId=" + this.parkId + ", guestIds=" + Arrays.toString(this.guestIds) + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }

    public ParkItem(@Nullable String str, @Nullable String[] strArr, @Nullable String str2, @Nullable String str3) {
        this.parkId = str;
        this.guestIds = strArr;
        this.startTime = str2;
        this.endTime = str3;
    }

    public /* synthetic */ ParkItem(String str, String[] strArr, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : strArr, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
