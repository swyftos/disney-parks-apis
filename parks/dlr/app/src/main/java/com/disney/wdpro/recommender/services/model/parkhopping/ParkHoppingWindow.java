package com.disney.wdpro.recommender.services.model.parkhopping;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/parkhopping/ParkHoppingWindow;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.START_DATE_TIME, RecommenderServiceConstants.END_DATE_TIME, "defaultIndicatorStartDateTime", "minimumPlanningWindow", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getParkId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getDefaultIndicatorStartDateTime", "getMinimumPlanningWindow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/parkhopping/ParkHoppingWindow;", "equals", "", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ParkHoppingWindow {

    @Nullable
    private final String defaultIndicatorStartDateTime;

    @Nullable
    private final String endDateTime;

    @Nullable
    private final Integer minimumPlanningWindow;

    @Nullable
    private final String parkId;

    @Nullable
    private final String startDateTime;

    public ParkHoppingWindow(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num) {
        this.parkId = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.defaultIndicatorStartDateTime = str4;
        this.minimumPlanningWindow = num;
    }

    public static /* synthetic */ ParkHoppingWindow copy$default(ParkHoppingWindow parkHoppingWindow, String str, String str2, String str3, String str4, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parkHoppingWindow.parkId;
        }
        if ((i & 2) != 0) {
            str2 = parkHoppingWindow.startDateTime;
        }
        if ((i & 4) != 0) {
            str3 = parkHoppingWindow.endDateTime;
        }
        if ((i & 8) != 0) {
            str4 = parkHoppingWindow.defaultIndicatorStartDateTime;
        }
        if ((i & 16) != 0) {
            num = parkHoppingWindow.minimumPlanningWindow;
        }
        Integer num2 = num;
        String str5 = str3;
        return parkHoppingWindow.copy(str, str2, str5, str4, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDefaultIndicatorStartDateTime() {
        return this.defaultIndicatorStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMinimumPlanningWindow() {
        return this.minimumPlanningWindow;
    }

    @NotNull
    public final ParkHoppingWindow copy(@Nullable String parkId, @Nullable String startDateTime, @Nullable String endDateTime, @Nullable String defaultIndicatorStartDateTime, @Nullable Integer minimumPlanningWindow) {
        return new ParkHoppingWindow(parkId, startDateTime, endDateTime, defaultIndicatorStartDateTime, minimumPlanningWindow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkHoppingWindow)) {
            return false;
        }
        ParkHoppingWindow parkHoppingWindow = (ParkHoppingWindow) other;
        return Intrinsics.areEqual(this.parkId, parkHoppingWindow.parkId) && Intrinsics.areEqual(this.startDateTime, parkHoppingWindow.startDateTime) && Intrinsics.areEqual(this.endDateTime, parkHoppingWindow.endDateTime) && Intrinsics.areEqual(this.defaultIndicatorStartDateTime, parkHoppingWindow.defaultIndicatorStartDateTime) && Intrinsics.areEqual(this.minimumPlanningWindow, parkHoppingWindow.minimumPlanningWindow);
    }

    @Nullable
    public final String getDefaultIndicatorStartDateTime() {
        return this.defaultIndicatorStartDateTime;
    }

    @Nullable
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final Integer getMinimumPlanningWindow() {
        return this.minimumPlanningWindow;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        String str = this.parkId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startDateTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDateTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.defaultIndicatorStartDateTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.minimumPlanningWindow;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkHoppingWindow(parkId=" + this.parkId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", defaultIndicatorStartDateTime=" + this.defaultIndicatorStartDateTime + ", minimumPlanningWindow=" + this.minimumPlanningWindow + ")";
    }
}
