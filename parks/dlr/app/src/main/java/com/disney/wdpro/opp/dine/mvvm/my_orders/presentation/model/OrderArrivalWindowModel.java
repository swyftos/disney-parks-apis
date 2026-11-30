package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTime", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "endTime", "arrivalWindowState", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getStartTime", "()Ljava/lang/String;", "getEndTime", "getArrivalWindowState", "()I", "isActive", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "()Z", "isExpired", "isInactive", "equals", "obj", "hashCode", "component1", "component2", "component3", "copy", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderArrivalWindowModel {
    public static final int $stable = 0;
    private final int arrivalWindowState;

    @NotNull
    private final String endTime;

    @NotNull
    private final String startTime;

    public OrderArrivalWindowModel(@NotNull String str, @NotNull String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "startTime");
        Intrinsics.checkNotNullParameter(str2, "endTime");
        this.startTime = str;
        this.endTime = str2;
        this.arrivalWindowState = i;
    }

    public static /* synthetic */ OrderArrivalWindowModel copy$default(OrderArrivalWindowModel orderArrivalWindowModel, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orderArrivalWindowModel.startTime;
        }
        if ((i2 & 2) != 0) {
            str2 = orderArrivalWindowModel.endTime;
        }
        if ((i2 & 4) != 0) {
            i = orderArrivalWindowModel.arrivalWindowState;
        }
        return orderArrivalWindowModel.copy(str, str2, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getArrivalWindowState() {
        return this.arrivalWindowState;
    }

    @NotNull
    public final OrderArrivalWindowModel copy(@NotNull String startTime, @NotNull String endTime, int arrivalWindowState) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new OrderArrivalWindowModel(startTime, endTime, arrivalWindowState);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(OrderArrivalWindowModel.class, obj.getClass())) {
            OrderArrivalWindowModel orderArrivalWindowModel = (OrderArrivalWindowModel) obj;
            if (this.arrivalWindowState == orderArrivalWindowModel.arrivalWindowState && Intrinsics.areEqual(this.startTime, orderArrivalWindowModel.startTime) && Intrinsics.areEqual(this.endTime, orderArrivalWindowModel.endTime)) {
                return true;
            }
        }
        return false;
    }

    public final int getArrivalWindowState() {
        return this.arrivalWindowState;
    }

    @NotNull
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((this.startTime.hashCode() * 35) + this.endTime.hashCode()) * 35) + this.arrivalWindowState;
    }

    public final boolean isActive() {
        return this.arrivalWindowState == 1;
    }

    public final boolean isExpired() {
        return this.arrivalWindowState == 2;
    }

    public final boolean isInactive() {
        return this.arrivalWindowState == 0;
    }

    @NotNull
    public String toString() {
        return "OrderArrivalWindowModel(startTime=" + this.startTime + ", endTime=" + this.endTime + ", arrivalWindowState=" + this.arrivalWindowState + ")";
    }
}
