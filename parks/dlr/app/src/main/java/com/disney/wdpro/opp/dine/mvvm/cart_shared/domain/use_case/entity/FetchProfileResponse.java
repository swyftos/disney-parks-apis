package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity;

import com.disney.wdpro.opp.dine.mvvm.core.error.MobileOrderErrorBannerBuilder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/FetchProfileResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "success", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorBannerBuilder", "Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder;", "error", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(ZLcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder;Ljava/lang/Throwable;)V", "getSuccess", "()Z", "getErrorBannerBuilder", "()Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder;", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FetchProfileResponse {
    public static final int $stable = 8;

    @Nullable
    private final Throwable error;

    @Nullable
    private final MobileOrderErrorBannerBuilder.Builder errorBannerBuilder;
    private final boolean success;

    public FetchProfileResponse(boolean z, @Nullable MobileOrderErrorBannerBuilder.Builder builder, @Nullable Throwable th) {
        this.success = z;
        this.errorBannerBuilder = builder;
        this.error = th;
    }

    public static /* synthetic */ FetchProfileResponse copy$default(FetchProfileResponse fetchProfileResponse, boolean z, MobileOrderErrorBannerBuilder.Builder builder, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fetchProfileResponse.success;
        }
        if ((i & 2) != 0) {
            builder = fetchProfileResponse.errorBannerBuilder;
        }
        if ((i & 4) != 0) {
            th = fetchProfileResponse.error;
        }
        return fetchProfileResponse.copy(z, builder, th);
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
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    public final FetchProfileResponse copy(boolean success, @Nullable MobileOrderErrorBannerBuilder.Builder errorBannerBuilder, @Nullable Throwable error) {
        return new FetchProfileResponse(success, errorBannerBuilder, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchProfileResponse)) {
            return false;
        }
        FetchProfileResponse fetchProfileResponse = (FetchProfileResponse) other;
        return this.success == fetchProfileResponse.success && Intrinsics.areEqual(this.errorBannerBuilder, fetchProfileResponse.errorBannerBuilder) && Intrinsics.areEqual(this.error, fetchProfileResponse.error);
    }

    @Nullable
    public final Throwable getError() {
        return this.error;
    }

    @Nullable
    public final MobileOrderErrorBannerBuilder.Builder getErrorBannerBuilder() {
        return this.errorBannerBuilder;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        MobileOrderErrorBannerBuilder.Builder builder = this.errorBannerBuilder;
        int iHashCode2 = (iHashCode + (builder == null ? 0 : builder.hashCode())) * 31;
        Throwable th = this.error;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FetchProfileResponse(success=" + this.success + ", errorBannerBuilder=" + this.errorBannerBuilder + ", error=" + this.error + ")";
    }
}
