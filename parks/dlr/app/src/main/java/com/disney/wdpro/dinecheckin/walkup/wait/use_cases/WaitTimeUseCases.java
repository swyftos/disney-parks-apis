package com.disney.wdpro.dinecheckin.walkup.wait.use_cases;

import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.walkup.use_cases.AllowToJoinTheWalkUpListUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/use_cases/WaitTimeUseCases;", "", "allowToJoinTheWalkUpListUseCase", "Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;", "getWalkUpWaitTimeTextUseCase", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;)V", "getAllowToJoinTheWalkUpListUseCase", "()Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;", "getGetWalkUpWaitTimeTextUseCase", "()Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WaitTimeUseCases {
    public static final int $stable = 8;

    @NotNull
    private final AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase;

    @NotNull
    private final GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase;

    public WaitTimeUseCases(@NotNull AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase, @NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        Intrinsics.checkNotNullParameter(allowToJoinTheWalkUpListUseCase, "allowToJoinTheWalkUpListUseCase");
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        this.allowToJoinTheWalkUpListUseCase = allowToJoinTheWalkUpListUseCase;
        this.getWalkUpWaitTimeTextUseCase = getWalkUpWaitTimeTextUseCase;
    }

    public static /* synthetic */ WaitTimeUseCases copy$default(WaitTimeUseCases waitTimeUseCases, AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase, GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            allowToJoinTheWalkUpListUseCase = waitTimeUseCases.allowToJoinTheWalkUpListUseCase;
        }
        if ((i & 2) != 0) {
            getWalkUpWaitTimeTextUseCase = waitTimeUseCases.getWalkUpWaitTimeTextUseCase;
        }
        return waitTimeUseCases.copy(allowToJoinTheWalkUpListUseCase, getWalkUpWaitTimeTextUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AllowToJoinTheWalkUpListUseCase getAllowToJoinTheWalkUpListUseCase() {
        return this.allowToJoinTheWalkUpListUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GetWalkUpWaitTimeTextUseCase getGetWalkUpWaitTimeTextUseCase() {
        return this.getWalkUpWaitTimeTextUseCase;
    }

    @NotNull
    public final WaitTimeUseCases copy(@NotNull AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase, @NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        Intrinsics.checkNotNullParameter(allowToJoinTheWalkUpListUseCase, "allowToJoinTheWalkUpListUseCase");
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        return new WaitTimeUseCases(allowToJoinTheWalkUpListUseCase, getWalkUpWaitTimeTextUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitTimeUseCases)) {
            return false;
        }
        WaitTimeUseCases waitTimeUseCases = (WaitTimeUseCases) other;
        return Intrinsics.areEqual(this.allowToJoinTheWalkUpListUseCase, waitTimeUseCases.allowToJoinTheWalkUpListUseCase) && Intrinsics.areEqual(this.getWalkUpWaitTimeTextUseCase, waitTimeUseCases.getWalkUpWaitTimeTextUseCase);
    }

    @NotNull
    public final AllowToJoinTheWalkUpListUseCase getAllowToJoinTheWalkUpListUseCase() {
        return this.allowToJoinTheWalkUpListUseCase;
    }

    @NotNull
    public final GetWalkUpWaitTimeTextUseCase getGetWalkUpWaitTimeTextUseCase() {
        return this.getWalkUpWaitTimeTextUseCase;
    }

    public int hashCode() {
        return (this.allowToJoinTheWalkUpListUseCase.hashCode() * 31) + this.getWalkUpWaitTimeTextUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "WaitTimeUseCases(allowToJoinTheWalkUpListUseCase=" + this.allowToJoinTheWalkUpListUseCase + ", getWalkUpWaitTimeTextUseCase=" + this.getWalkUpWaitTimeTextUseCase + ")";
    }
}
