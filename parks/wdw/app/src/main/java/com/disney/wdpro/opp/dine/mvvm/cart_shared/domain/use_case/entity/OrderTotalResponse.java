package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.error.MobileOrderErrorBannerBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/OrderTotalResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "success", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorBannerBuilder", "Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder;", "errorThrowable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(ZLcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder;Ljava/lang/Throwable;)V", "getSuccess", "()Z", "getErrorBannerBuilder", "()Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder;", "getErrorThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderTotalResponse {
    public static final int $stable = 8;

    @Nullable
    private final MobileOrderErrorBannerBuilder.Builder errorBannerBuilder;

    @Nullable
    private final Throwable errorThrowable;
    private final boolean success;

    public OrderTotalResponse(boolean z, @Nullable MobileOrderErrorBannerBuilder.Builder builder, @Nullable Throwable th) {
        this.success = z;
        this.errorBannerBuilder = builder;
        this.errorThrowable = th;
    }

    public static /* synthetic */ OrderTotalResponse copy$default(OrderTotalResponse orderTotalResponse, boolean z, MobileOrderErrorBannerBuilder.Builder builder, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orderTotalResponse.success;
        }
        if ((i & 2) != 0) {
            builder = orderTotalResponse.errorBannerBuilder;
        }
        if ((i & 4) != 0) {
            th = orderTotalResponse.errorThrowable;
        }
        return orderTotalResponse.copy(z, builder, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileOrderErrorBannerBuilder.Builder getErrorBannerBuilder() {
        return this.errorBannerBuilder;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Throwable getErrorThrowable() {
        return this.errorThrowable;
    }

    @NotNull
    public final OrderTotalResponse copy(boolean success, @Nullable MobileOrderErrorBannerBuilder.Builder errorBannerBuilder, @Nullable Throwable errorThrowable) {
        return new OrderTotalResponse(success, errorBannerBuilder, errorThrowable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderTotalResponse)) {
            return false;
        }
        OrderTotalResponse orderTotalResponse = (OrderTotalResponse) other;
        return this.success == orderTotalResponse.success && Intrinsics.areEqual(this.errorBannerBuilder, orderTotalResponse.errorBannerBuilder) && Intrinsics.areEqual(this.errorThrowable, orderTotalResponse.errorThrowable);
    }

    @Nullable
    public final MobileOrderErrorBannerBuilder.Builder getErrorBannerBuilder() {
        return this.errorBannerBuilder;
    }

    @Nullable
    public final Throwable getErrorThrowable() {
        return this.errorThrowable;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        MobileOrderErrorBannerBuilder.Builder builder = this.errorBannerBuilder;
        int iHashCode2 = (iHashCode + (builder == null ? 0 : builder.hashCode())) * 31;
        Throwable th = this.errorThrowable;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderTotalResponse(success=" + this.success + ", errorBannerBuilder=" + this.errorBannerBuilder + ", errorThrowable=" + this.errorThrowable + ")";
    }
}
