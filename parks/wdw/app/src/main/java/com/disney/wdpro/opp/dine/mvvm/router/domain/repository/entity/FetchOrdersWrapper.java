package com.disney.wdpro.opp.dine.mvvm.router.domain.repository.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/entity/FetchOrdersWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "orders", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/entity/ShortOrder;", "error", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/util/List;Ljava/lang/Throwable;)V", "getOrders", "()Ljava/util/List;", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FetchOrdersWrapper {
    public static final int $stable = 8;

    @Nullable
    private final Throwable error;

    @NotNull
    private final List<ShortOrder> orders;

    /* JADX WARN: Multi-variable type inference failed */
    public FetchOrdersWrapper() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FetchOrdersWrapper copy$default(FetchOrdersWrapper fetchOrdersWrapper, List list, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fetchOrdersWrapper.orders;
        }
        if ((i & 2) != 0) {
            th = fetchOrdersWrapper.error;
        }
        return fetchOrdersWrapper.copy(list, th);
    }

    @NotNull
    public final List<ShortOrder> component1() {
        return this.orders;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    public final FetchOrdersWrapper copy(@NotNull List<ShortOrder> orders, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        return new FetchOrdersWrapper(orders, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchOrdersWrapper)) {
            return false;
        }
        FetchOrdersWrapper fetchOrdersWrapper = (FetchOrdersWrapper) other;
        return Intrinsics.areEqual(this.orders, fetchOrdersWrapper.orders) && Intrinsics.areEqual(this.error, fetchOrdersWrapper.error);
    }

    @Nullable
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    public final List<ShortOrder> getOrders() {
        return this.orders;
    }

    public int hashCode() {
        int iHashCode = this.orders.hashCode() * 31;
        Throwable th = this.error;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    @NotNull
    public String toString() {
        return "FetchOrdersWrapper(orders=" + this.orders + ", error=" + this.error + ")";
    }

    public FetchOrdersWrapper(@NotNull List<ShortOrder> list, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(list, "orders");
        this.orders = list;
        this.error = th;
    }

    public /* synthetic */ FetchOrdersWrapper(List list, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : th);
    }
}
