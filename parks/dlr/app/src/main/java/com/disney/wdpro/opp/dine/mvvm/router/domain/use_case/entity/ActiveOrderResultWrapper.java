package com.disney.wdpro.opp.dine.mvvm.router.domain.use_case.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/entity/ActiveOrderResultWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hasActiveOrder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "error", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(ZLjava/lang/Throwable;)V", "getHasActiveOrder", "()Z", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ActiveOrderResultWrapper {
    public static final int $stable = 8;

    @Nullable
    private final Throwable error;
    private final boolean hasActiveOrder;

    public ActiveOrderResultWrapper(boolean z, @Nullable Throwable th) {
        this.hasActiveOrder = z;
        this.error = th;
    }

    public static /* synthetic */ ActiveOrderResultWrapper copy$default(ActiveOrderResultWrapper activeOrderResultWrapper, boolean z, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            z = activeOrderResultWrapper.hasActiveOrder;
        }
        if ((i & 2) != 0) {
            th = activeOrderResultWrapper.error;
        }
        return activeOrderResultWrapper.copy(z, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasActiveOrder() {
        return this.hasActiveOrder;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    public final ActiveOrderResultWrapper copy(boolean hasActiveOrder, @Nullable Throwable error) {
        return new ActiveOrderResultWrapper(hasActiveOrder, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveOrderResultWrapper)) {
            return false;
        }
        ActiveOrderResultWrapper activeOrderResultWrapper = (ActiveOrderResultWrapper) other;
        return this.hasActiveOrder == activeOrderResultWrapper.hasActiveOrder && Intrinsics.areEqual(this.error, activeOrderResultWrapper.error);
    }

    @Nullable
    public final Throwable getError() {
        return this.error;
    }

    public final boolean getHasActiveOrder() {
        return this.hasActiveOrder;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.hasActiveOrder) * 31;
        Throwable th = this.error;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    @NotNull
    public String toString() {
        return "ActiveOrderResultWrapper(hasActiveOrder=" + this.hasActiveOrder + ", error=" + this.error + ")";
    }
}
