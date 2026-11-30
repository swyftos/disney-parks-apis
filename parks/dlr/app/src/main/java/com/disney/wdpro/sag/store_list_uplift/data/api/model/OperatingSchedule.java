package com.disney.wdpro.sag.store_list_uplift.data.api.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/OperatingSchedule;", "", RecommenderServiceConstants.DATE, "", "type", "operatingHours", "", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/OperatingHours;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/lang/String;", "getType", "getOperatingHours", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OperatingSchedule {
    public static final int $stable = 8;

    @NotNull
    private final String date;

    @NotNull
    private final List<OperatingHours> operatingHours;

    @NotNull
    private final String type;

    public OperatingSchedule(@NotNull String str, @NotNull String str2, @NotNull List<OperatingHours> list) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(list, "operatingHours");
        this.date = str;
        this.type = str2;
        this.operatingHours = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OperatingSchedule copy$default(OperatingSchedule operatingSchedule, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = operatingSchedule.date;
        }
        if ((i & 2) != 0) {
            str2 = operatingSchedule.type;
        }
        if ((i & 4) != 0) {
            list = operatingSchedule.operatingHours;
        }
        return operatingSchedule.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<OperatingHours> component3() {
        return this.operatingHours;
    }

    @NotNull
    public final OperatingSchedule copy(@NotNull String date, @NotNull String type, @NotNull List<OperatingHours> operatingHours) {
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(operatingHours, "operatingHours");
        return new OperatingSchedule(date, type, operatingHours);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OperatingSchedule)) {
            return false;
        }
        OperatingSchedule operatingSchedule = (OperatingSchedule) other;
        return Intrinsics.areEqual(this.date, operatingSchedule.date) && Intrinsics.areEqual(this.type, operatingSchedule.type) && Intrinsics.areEqual(this.operatingHours, operatingSchedule.operatingHours);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final List<OperatingHours> getOperatingHours() {
        return this.operatingHours;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + this.type.hashCode()) * 31) + this.operatingHours.hashCode();
    }

    @NotNull
    public String toString() {
        return "OperatingSchedule(date=" + this.date + ", type=" + this.type + ", operatingHours=" + this.operatingHours + ")";
    }
}
