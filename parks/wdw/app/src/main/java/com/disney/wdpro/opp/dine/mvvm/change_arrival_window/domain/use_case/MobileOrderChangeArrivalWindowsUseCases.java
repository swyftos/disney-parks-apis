package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/MobileOrderChangeArrivalWindowsUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getArrivalWindowsByFacilityUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCase;", "updateArrivalWindowsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCase;Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCase;)V", "getGetArrivalWindowsByFacilityUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCase;", "getUpdateArrivalWindowsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCase;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderChangeArrivalWindowsUseCases {
    public static final int $stable = 0;

    @NotNull
    private final GetArrivalWindowsByFacilityUseCase getArrivalWindowsByFacilityUseCase;

    @NotNull
    private final UpdateArrivalWindowsUseCase updateArrivalWindowsUseCase;

    public MobileOrderChangeArrivalWindowsUseCases(@NotNull GetArrivalWindowsByFacilityUseCase getArrivalWindowsByFacilityUseCase, @NotNull UpdateArrivalWindowsUseCase updateArrivalWindowsUseCase) {
        Intrinsics.checkNotNullParameter(getArrivalWindowsByFacilityUseCase, "getArrivalWindowsByFacilityUseCase");
        Intrinsics.checkNotNullParameter(updateArrivalWindowsUseCase, "updateArrivalWindowsUseCase");
        this.getArrivalWindowsByFacilityUseCase = getArrivalWindowsByFacilityUseCase;
        this.updateArrivalWindowsUseCase = updateArrivalWindowsUseCase;
    }

    public static /* synthetic */ MobileOrderChangeArrivalWindowsUseCases copy$default(MobileOrderChangeArrivalWindowsUseCases mobileOrderChangeArrivalWindowsUseCases, GetArrivalWindowsByFacilityUseCase getArrivalWindowsByFacilityUseCase, UpdateArrivalWindowsUseCase updateArrivalWindowsUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            getArrivalWindowsByFacilityUseCase = mobileOrderChangeArrivalWindowsUseCases.getArrivalWindowsByFacilityUseCase;
        }
        if ((i & 2) != 0) {
            updateArrivalWindowsUseCase = mobileOrderChangeArrivalWindowsUseCases.updateArrivalWindowsUseCase;
        }
        return mobileOrderChangeArrivalWindowsUseCases.copy(getArrivalWindowsByFacilityUseCase, updateArrivalWindowsUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetArrivalWindowsByFacilityUseCase getGetArrivalWindowsByFacilityUseCase() {
        return this.getArrivalWindowsByFacilityUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpdateArrivalWindowsUseCase getUpdateArrivalWindowsUseCase() {
        return this.updateArrivalWindowsUseCase;
    }

    @NotNull
    public final MobileOrderChangeArrivalWindowsUseCases copy(@NotNull GetArrivalWindowsByFacilityUseCase getArrivalWindowsByFacilityUseCase, @NotNull UpdateArrivalWindowsUseCase updateArrivalWindowsUseCase) {
        Intrinsics.checkNotNullParameter(getArrivalWindowsByFacilityUseCase, "getArrivalWindowsByFacilityUseCase");
        Intrinsics.checkNotNullParameter(updateArrivalWindowsUseCase, "updateArrivalWindowsUseCase");
        return new MobileOrderChangeArrivalWindowsUseCases(getArrivalWindowsByFacilityUseCase, updateArrivalWindowsUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderChangeArrivalWindowsUseCases)) {
            return false;
        }
        MobileOrderChangeArrivalWindowsUseCases mobileOrderChangeArrivalWindowsUseCases = (MobileOrderChangeArrivalWindowsUseCases) other;
        return Intrinsics.areEqual(this.getArrivalWindowsByFacilityUseCase, mobileOrderChangeArrivalWindowsUseCases.getArrivalWindowsByFacilityUseCase) && Intrinsics.areEqual(this.updateArrivalWindowsUseCase, mobileOrderChangeArrivalWindowsUseCases.updateArrivalWindowsUseCase);
    }

    @NotNull
    public final GetArrivalWindowsByFacilityUseCase getGetArrivalWindowsByFacilityUseCase() {
        return this.getArrivalWindowsByFacilityUseCase;
    }

    @NotNull
    public final UpdateArrivalWindowsUseCase getUpdateArrivalWindowsUseCase() {
        return this.updateArrivalWindowsUseCase;
    }

    public int hashCode() {
        return (this.getArrivalWindowsByFacilityUseCase.hashCode() * 31) + this.updateArrivalWindowsUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderChangeArrivalWindowsUseCases(getArrivalWindowsByFacilityUseCase=" + this.getArrivalWindowsByFacilityUseCase + ", updateArrivalWindowsUseCase=" + this.updateArrivalWindowsUseCase + ")";
    }
}
