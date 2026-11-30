package com.disney.wdpro.sag.store_list_uplift.domain.repository.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/OperatingHourEntry;", "", "type", "", RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getStartTime", "getEndTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OperatingHourEntry {
    public static final int $stable = 0;

    @NotNull
    private final String endTime;

    @NotNull
    private final String startTime;

    @NotNull
    private final String type;

    public OperatingHourEntry(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.START_TIME);
        Intrinsics.checkNotNullParameter(str3, RecommenderServiceConstants.END_TIME);
        this.type = str;
        this.startTime = str2;
        this.endTime = str3;
    }

    public static /* synthetic */ OperatingHourEntry copy$default(OperatingHourEntry operatingHourEntry, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = operatingHourEntry.type;
        }
        if ((i & 2) != 0) {
            str2 = operatingHourEntry.startTime;
        }
        if ((i & 4) != 0) {
            str3 = operatingHourEntry.endTime;
        }
        return operatingHourEntry.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final OperatingHourEntry copy(@NotNull String type, @NotNull String startTime, @NotNull String endTime) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(startTime, RecommenderServiceConstants.START_TIME);
        Intrinsics.checkNotNullParameter(endTime, RecommenderServiceConstants.END_TIME);
        return new OperatingHourEntry(type, startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OperatingHourEntry)) {
            return false;
        }
        OperatingHourEntry operatingHourEntry = (OperatingHourEntry) other;
        return Intrinsics.areEqual(this.type, operatingHourEntry.type) && Intrinsics.areEqual(this.startTime, operatingHourEntry.startTime) && Intrinsics.areEqual(this.endTime, operatingHourEntry.endTime);
    }

    @NotNull
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "OperatingHourEntry(type=" + this.type + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
