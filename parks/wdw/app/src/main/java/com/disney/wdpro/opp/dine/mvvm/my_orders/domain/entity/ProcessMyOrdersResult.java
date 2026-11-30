package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrdersGroupByStatusRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/entity/ProcessMyOrdersResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "groupUpcomingOrders", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel;", "groupPastOrders", "sizeUpcomingOrders", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sizePastOrders", "activeOrdersAnalyticsLocations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel;IILjava/util/List;)V", "getGroupUpcomingOrders", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel;", "getGroupPastOrders", "getSizeUpcomingOrders", "()I", "getSizePastOrders", "getActiveOrdersAnalyticsLocations", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProcessMyOrdersResult {
    public static final int $stable = 8;

    @NotNull
    private final List<String> activeOrdersAnalyticsLocations;

    @NotNull
    private final MyOrdersGroupByStatusRecyclerModel groupPastOrders;

    @NotNull
    private final MyOrdersGroupByStatusRecyclerModel groupUpcomingOrders;
    private final int sizePastOrders;
    private final int sizeUpcomingOrders;

    public ProcessMyOrdersResult(@NotNull MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel, @NotNull MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel2, int i, int i2, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(myOrdersGroupByStatusRecyclerModel, "groupUpcomingOrders");
        Intrinsics.checkNotNullParameter(myOrdersGroupByStatusRecyclerModel2, "groupPastOrders");
        Intrinsics.checkNotNullParameter(list, "activeOrdersAnalyticsLocations");
        this.groupUpcomingOrders = myOrdersGroupByStatusRecyclerModel;
        this.groupPastOrders = myOrdersGroupByStatusRecyclerModel2;
        this.sizeUpcomingOrders = i;
        this.sizePastOrders = i2;
        this.activeOrdersAnalyticsLocations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProcessMyOrdersResult copy$default(ProcessMyOrdersResult processMyOrdersResult, MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel, MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel2, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            myOrdersGroupByStatusRecyclerModel = processMyOrdersResult.groupUpcomingOrders;
        }
        if ((i3 & 2) != 0) {
            myOrdersGroupByStatusRecyclerModel2 = processMyOrdersResult.groupPastOrders;
        }
        if ((i3 & 4) != 0) {
            i = processMyOrdersResult.sizeUpcomingOrders;
        }
        if ((i3 & 8) != 0) {
            i2 = processMyOrdersResult.sizePastOrders;
        }
        if ((i3 & 16) != 0) {
            list = processMyOrdersResult.activeOrdersAnalyticsLocations;
        }
        List list2 = list;
        int i4 = i;
        return processMyOrdersResult.copy(myOrdersGroupByStatusRecyclerModel, myOrdersGroupByStatusRecyclerModel2, i4, i2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MyOrdersGroupByStatusRecyclerModel getGroupUpcomingOrders() {
        return this.groupUpcomingOrders;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MyOrdersGroupByStatusRecyclerModel getGroupPastOrders() {
        return this.groupPastOrders;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSizeUpcomingOrders() {
        return this.sizeUpcomingOrders;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSizePastOrders() {
        return this.sizePastOrders;
    }

    @NotNull
    public final List<String> component5() {
        return this.activeOrdersAnalyticsLocations;
    }

    @NotNull
    public final ProcessMyOrdersResult copy(@NotNull MyOrdersGroupByStatusRecyclerModel groupUpcomingOrders, @NotNull MyOrdersGroupByStatusRecyclerModel groupPastOrders, int sizeUpcomingOrders, int sizePastOrders, @NotNull List<String> activeOrdersAnalyticsLocations) {
        Intrinsics.checkNotNullParameter(groupUpcomingOrders, "groupUpcomingOrders");
        Intrinsics.checkNotNullParameter(groupPastOrders, "groupPastOrders");
        Intrinsics.checkNotNullParameter(activeOrdersAnalyticsLocations, "activeOrdersAnalyticsLocations");
        return new ProcessMyOrdersResult(groupUpcomingOrders, groupPastOrders, sizeUpcomingOrders, sizePastOrders, activeOrdersAnalyticsLocations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessMyOrdersResult)) {
            return false;
        }
        ProcessMyOrdersResult processMyOrdersResult = (ProcessMyOrdersResult) other;
        return Intrinsics.areEqual(this.groupUpcomingOrders, processMyOrdersResult.groupUpcomingOrders) && Intrinsics.areEqual(this.groupPastOrders, processMyOrdersResult.groupPastOrders) && this.sizeUpcomingOrders == processMyOrdersResult.sizeUpcomingOrders && this.sizePastOrders == processMyOrdersResult.sizePastOrders && Intrinsics.areEqual(this.activeOrdersAnalyticsLocations, processMyOrdersResult.activeOrdersAnalyticsLocations);
    }

    @NotNull
    public final List<String> getActiveOrdersAnalyticsLocations() {
        return this.activeOrdersAnalyticsLocations;
    }

    @NotNull
    public final MyOrdersGroupByStatusRecyclerModel getGroupPastOrders() {
        return this.groupPastOrders;
    }

    @NotNull
    public final MyOrdersGroupByStatusRecyclerModel getGroupUpcomingOrders() {
        return this.groupUpcomingOrders;
    }

    public final int getSizePastOrders() {
        return this.sizePastOrders;
    }

    public final int getSizeUpcomingOrders() {
        return this.sizeUpcomingOrders;
    }

    public int hashCode() {
        return (((((((this.groupUpcomingOrders.hashCode() * 31) + this.groupPastOrders.hashCode()) * 31) + Integer.hashCode(this.sizeUpcomingOrders)) * 31) + Integer.hashCode(this.sizePastOrders)) * 31) + this.activeOrdersAnalyticsLocations.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProcessMyOrdersResult(groupUpcomingOrders=" + this.groupUpcomingOrders + ", groupPastOrders=" + this.groupPastOrders + ", sizeUpcomingOrders=" + this.sizeUpcomingOrders + ", sizePastOrders=" + this.sizePastOrders + ", activeOrdersAnalyticsLocations=" + this.activeOrdersAnalyticsLocations + ")";
    }
}
