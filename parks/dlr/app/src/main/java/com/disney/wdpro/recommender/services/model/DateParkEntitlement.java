package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;", "", "startDate", "", "endDate", RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, RecommenderServiceConstants.PARK_ID, "entitlementType", "Lcom/disney/wdpro/recommender/services/model/EntitlementType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/EntitlementType;)V", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getStartTime", "getEndTime", "getParkId", "getEntitlementType", "()Lcom/disney/wdpro/recommender/services/model/EntitlementType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class DateParkEntitlement {

    @Nullable
    private final String endDate;

    @Nullable
    private final String endTime;

    @Nullable
    private final EntitlementType entitlementType;

    @Nullable
    private final String parkId;

    @Nullable
    private final String startDate;

    @Nullable
    private final String startTime;

    public DateParkEntitlement() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ DateParkEntitlement copy$default(DateParkEntitlement dateParkEntitlement, String str, String str2, String str3, String str4, String str5, EntitlementType entitlementType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dateParkEntitlement.startDate;
        }
        if ((i & 2) != 0) {
            str2 = dateParkEntitlement.endDate;
        }
        if ((i & 4) != 0) {
            str3 = dateParkEntitlement.startTime;
        }
        if ((i & 8) != 0) {
            str4 = dateParkEntitlement.endTime;
        }
        if ((i & 16) != 0) {
            str5 = dateParkEntitlement.parkId;
        }
        if ((i & 32) != 0) {
            entitlementType = dateParkEntitlement.entitlementType;
        }
        String str6 = str5;
        EntitlementType entitlementType2 = entitlementType;
        return dateParkEntitlement.copy(str, str2, str3, str4, str6, entitlementType2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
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

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    @NotNull
    public final DateParkEntitlement copy(@Nullable String startDate, @Nullable String endDate, @Nullable String startTime, @Nullable String endTime, @Nullable String parkId, @Nullable EntitlementType entitlementType) {
        return new DateParkEntitlement(startDate, endDate, startTime, endTime, parkId, entitlementType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateParkEntitlement)) {
            return false;
        }
        DateParkEntitlement dateParkEntitlement = (DateParkEntitlement) other;
        return Intrinsics.areEqual(this.startDate, dateParkEntitlement.startDate) && Intrinsics.areEqual(this.endDate, dateParkEntitlement.endDate) && Intrinsics.areEqual(this.startTime, dateParkEntitlement.startTime) && Intrinsics.areEqual(this.endTime, dateParkEntitlement.endTime) && Intrinsics.areEqual(this.parkId, dateParkEntitlement.parkId) && this.entitlementType == dateParkEntitlement.entitlementType;
    }

    @Nullable
    public final String getEndDate() {
        return this.endDate;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getStartDate() {
        return this.startDate;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        String str = this.startDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.startTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.endTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.parkId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EntitlementType entitlementType = this.entitlementType;
        return iHashCode5 + (entitlementType != null ? entitlementType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DateParkEntitlement(startDate=" + this.startDate + ", endDate=" + this.endDate + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", parkId=" + this.parkId + ", entitlementType=" + this.entitlementType + ")";
    }

    public DateParkEntitlement(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable EntitlementType entitlementType) {
        this.startDate = str;
        this.endDate = str2;
        this.startTime = str3;
        this.endTime = str4;
        this.parkId = str5;
        this.entitlementType = entitlementType;
    }

    public /* synthetic */ DateParkEntitlement(String str, String str2, String str3, String str4, String str5, EntitlementType entitlementType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : entitlementType);
    }
}
