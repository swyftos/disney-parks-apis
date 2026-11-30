package com.disney.wdpro.opp.dine.mvvm.router.data.api.entity;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/OrderSubmissionResult;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "confirmationNumber", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "orderNumber", "success", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getConfirmationNumber", "()Ljava/lang/String;", "getOrderNumber", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/OrderSubmissionResult;", "equals", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderSubmissionResult implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final String confirmationNumber;

    @Nullable
    private final String orderNumber;

    @Nullable
    private final Boolean success;

    public OrderSubmissionResult(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.confirmationNumber = str;
        this.orderNumber = str2;
        this.success = bool;
    }

    public static /* synthetic */ OrderSubmissionResult copy$default(OrderSubmissionResult orderSubmissionResult, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderSubmissionResult.confirmationNumber;
        }
        if ((i & 2) != 0) {
            str2 = orderSubmissionResult.orderNumber;
        }
        if ((i & 4) != 0) {
            bool = orderSubmissionResult.success;
        }
        return orderSubmissionResult.copy(str, str2, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final OrderSubmissionResult copy(@Nullable String confirmationNumber, @Nullable String orderNumber, @Nullable Boolean success) {
        return new OrderSubmissionResult(confirmationNumber, orderNumber, success);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderSubmissionResult)) {
            return false;
        }
        OrderSubmissionResult orderSubmissionResult = (OrderSubmissionResult) other;
        return Intrinsics.areEqual(this.confirmationNumber, orderSubmissionResult.confirmationNumber) && Intrinsics.areEqual(this.orderNumber, orderSubmissionResult.orderNumber) && Intrinsics.areEqual(this.success, orderSubmissionResult.success);
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @Nullable
    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        String str = this.confirmationNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.success;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderSubmissionResult(confirmationNumber=" + this.confirmationNumber + ", orderNumber=" + this.orderNumber + ", success=" + this.success + ")";
    }
}
