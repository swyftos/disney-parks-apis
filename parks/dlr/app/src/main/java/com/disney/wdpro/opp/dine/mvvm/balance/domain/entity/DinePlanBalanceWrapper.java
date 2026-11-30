package com.disney.wdpro.opp.dine.mvvm.balance.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/entity/DinePlanBalanceWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "items", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;", "lastUpdateDate", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lastUpdateTime", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "getLastUpdateDate", "()Ljava/lang/String;", "getLastUpdateTime", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanBalanceWrapper {
    public static final int $stable = 8;

    @NotNull
    private final List<DinePlanBalanceRecyclerModel> items;

    @NotNull
    private final String lastUpdateDate;

    @NotNull
    private final String lastUpdateTime;

    public DinePlanBalanceWrapper(@NotNull List<DinePlanBalanceRecyclerModel> list, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(str, "lastUpdateDate");
        Intrinsics.checkNotNullParameter(str2, "lastUpdateTime");
        this.items = list;
        this.lastUpdateDate = str;
        this.lastUpdateTime = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DinePlanBalanceWrapper copy$default(DinePlanBalanceWrapper dinePlanBalanceWrapper, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dinePlanBalanceWrapper.items;
        }
        if ((i & 2) != 0) {
            str = dinePlanBalanceWrapper.lastUpdateDate;
        }
        if ((i & 4) != 0) {
            str2 = dinePlanBalanceWrapper.lastUpdateTime;
        }
        return dinePlanBalanceWrapper.copy(list, str, str2);
    }

    @NotNull
    public final List<DinePlanBalanceRecyclerModel> component1() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastUpdateDate() {
        return this.lastUpdateDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    @NotNull
    public final DinePlanBalanceWrapper copy(@NotNull List<DinePlanBalanceRecyclerModel> items, @NotNull String lastUpdateDate, @NotNull String lastUpdateTime) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(lastUpdateDate, "lastUpdateDate");
        Intrinsics.checkNotNullParameter(lastUpdateTime, "lastUpdateTime");
        return new DinePlanBalanceWrapper(items, lastUpdateDate, lastUpdateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlanBalanceWrapper)) {
            return false;
        }
        DinePlanBalanceWrapper dinePlanBalanceWrapper = (DinePlanBalanceWrapper) other;
        return Intrinsics.areEqual(this.items, dinePlanBalanceWrapper.items) && Intrinsics.areEqual(this.lastUpdateDate, dinePlanBalanceWrapper.lastUpdateDate) && Intrinsics.areEqual(this.lastUpdateTime, dinePlanBalanceWrapper.lastUpdateTime);
    }

    @NotNull
    public final List<DinePlanBalanceRecyclerModel> getItems() {
        return this.items;
    }

    @NotNull
    public final String getLastUpdateDate() {
        return this.lastUpdateDate;
    }

    @NotNull
    public final String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public int hashCode() {
        return (((this.items.hashCode() * 31) + this.lastUpdateDate.hashCode()) * 31) + this.lastUpdateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanBalanceWrapper(items=" + this.items + ", lastUpdateDate=" + this.lastUpdateDate + ", lastUpdateTime=" + this.lastUpdateTime + ")";
    }
}
