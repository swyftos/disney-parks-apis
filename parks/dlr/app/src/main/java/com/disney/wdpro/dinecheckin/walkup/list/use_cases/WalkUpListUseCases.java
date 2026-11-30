package com.disney.wdpro.dinecheckin.walkup.list.use_cases;

import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/WalkUpListUseCases;", "", "getWalkUpWaitTimeTextUseCase", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "splitWalkUpLocationsByGeofenceUseCase", "Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase;", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase;)V", "getGetWalkUpWaitTimeTextUseCase", "()Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "getSplitWalkUpLocationsByGeofenceUseCase", "()Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalkUpListUseCases {
    public static final int $stable = 8;

    @NotNull
    private final GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase;

    @NotNull
    private final SplitWalkUpLocationsByGeofenceUseCase splitWalkUpLocationsByGeofenceUseCase;

    public WalkUpListUseCases(@NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase, @NotNull SplitWalkUpLocationsByGeofenceUseCase splitWalkUpLocationsByGeofenceUseCase) {
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        Intrinsics.checkNotNullParameter(splitWalkUpLocationsByGeofenceUseCase, "splitWalkUpLocationsByGeofenceUseCase");
        this.getWalkUpWaitTimeTextUseCase = getWalkUpWaitTimeTextUseCase;
        this.splitWalkUpLocationsByGeofenceUseCase = splitWalkUpLocationsByGeofenceUseCase;
    }

    public static /* synthetic */ WalkUpListUseCases copy$default(WalkUpListUseCases walkUpListUseCases, GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase, SplitWalkUpLocationsByGeofenceUseCase splitWalkUpLocationsByGeofenceUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            getWalkUpWaitTimeTextUseCase = walkUpListUseCases.getWalkUpWaitTimeTextUseCase;
        }
        if ((i & 2) != 0) {
            splitWalkUpLocationsByGeofenceUseCase = walkUpListUseCases.splitWalkUpLocationsByGeofenceUseCase;
        }
        return walkUpListUseCases.copy(getWalkUpWaitTimeTextUseCase, splitWalkUpLocationsByGeofenceUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetWalkUpWaitTimeTextUseCase getGetWalkUpWaitTimeTextUseCase() {
        return this.getWalkUpWaitTimeTextUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SplitWalkUpLocationsByGeofenceUseCase getSplitWalkUpLocationsByGeofenceUseCase() {
        return this.splitWalkUpLocationsByGeofenceUseCase;
    }

    @NotNull
    public final WalkUpListUseCases copy(@NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase, @NotNull SplitWalkUpLocationsByGeofenceUseCase splitWalkUpLocationsByGeofenceUseCase) {
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        Intrinsics.checkNotNullParameter(splitWalkUpLocationsByGeofenceUseCase, "splitWalkUpLocationsByGeofenceUseCase");
        return new WalkUpListUseCases(getWalkUpWaitTimeTextUseCase, splitWalkUpLocationsByGeofenceUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalkUpListUseCases)) {
            return false;
        }
        WalkUpListUseCases walkUpListUseCases = (WalkUpListUseCases) other;
        return Intrinsics.areEqual(this.getWalkUpWaitTimeTextUseCase, walkUpListUseCases.getWalkUpWaitTimeTextUseCase) && Intrinsics.areEqual(this.splitWalkUpLocationsByGeofenceUseCase, walkUpListUseCases.splitWalkUpLocationsByGeofenceUseCase);
    }

    @NotNull
    public final GetWalkUpWaitTimeTextUseCase getGetWalkUpWaitTimeTextUseCase() {
        return this.getWalkUpWaitTimeTextUseCase;
    }

    @NotNull
    public final SplitWalkUpLocationsByGeofenceUseCase getSplitWalkUpLocationsByGeofenceUseCase() {
        return this.splitWalkUpLocationsByGeofenceUseCase;
    }

    public int hashCode() {
        return (this.getWalkUpWaitTimeTextUseCase.hashCode() * 31) + this.splitWalkUpLocationsByGeofenceUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "WalkUpListUseCases(getWalkUpWaitTimeTextUseCase=" + this.getWalkUpWaitTimeTextUseCase + ", splitWalkUpLocationsByGeofenceUseCase=" + this.splitWalkUpLocationsByGeofenceUseCase + ")";
    }
}
