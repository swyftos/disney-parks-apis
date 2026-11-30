package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderSubMenuUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSubMenuProductModelWrapperUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCase;", "getZeroMenuProductsRecyclerModelUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetZeroMenuProductsRecyclerModelUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCase;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetZeroMenuProductsRecyclerModelUseCase;)V", "getGetSubMenuProductModelWrapperUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCase;", "getGetZeroMenuProductsRecyclerModelUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetZeroMenuProductsRecyclerModelUseCase;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderSubMenuUseCases {
    public static final int $stable = 0;

    @NotNull
    private final GetSubMenuProductModelWrapperUseCase getSubMenuProductModelWrapperUseCase;

    @NotNull
    private final GetZeroMenuProductsRecyclerModelUseCase getZeroMenuProductsRecyclerModelUseCase;

    public MobileOrderSubMenuUseCases(@NotNull GetSubMenuProductModelWrapperUseCase getSubMenuProductModelWrapperUseCase, @NotNull GetZeroMenuProductsRecyclerModelUseCase getZeroMenuProductsRecyclerModelUseCase) {
        Intrinsics.checkNotNullParameter(getSubMenuProductModelWrapperUseCase, "getSubMenuProductModelWrapperUseCase");
        Intrinsics.checkNotNullParameter(getZeroMenuProductsRecyclerModelUseCase, "getZeroMenuProductsRecyclerModelUseCase");
        this.getSubMenuProductModelWrapperUseCase = getSubMenuProductModelWrapperUseCase;
        this.getZeroMenuProductsRecyclerModelUseCase = getZeroMenuProductsRecyclerModelUseCase;
    }

    public static /* synthetic */ MobileOrderSubMenuUseCases copy$default(MobileOrderSubMenuUseCases mobileOrderSubMenuUseCases, GetSubMenuProductModelWrapperUseCase getSubMenuProductModelWrapperUseCase, GetZeroMenuProductsRecyclerModelUseCase getZeroMenuProductsRecyclerModelUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            getSubMenuProductModelWrapperUseCase = mobileOrderSubMenuUseCases.getSubMenuProductModelWrapperUseCase;
        }
        if ((i & 2) != 0) {
            getZeroMenuProductsRecyclerModelUseCase = mobileOrderSubMenuUseCases.getZeroMenuProductsRecyclerModelUseCase;
        }
        return mobileOrderSubMenuUseCases.copy(getSubMenuProductModelWrapperUseCase, getZeroMenuProductsRecyclerModelUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetSubMenuProductModelWrapperUseCase getGetSubMenuProductModelWrapperUseCase() {
        return this.getSubMenuProductModelWrapperUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GetZeroMenuProductsRecyclerModelUseCase getGetZeroMenuProductsRecyclerModelUseCase() {
        return this.getZeroMenuProductsRecyclerModelUseCase;
    }

    @NotNull
    public final MobileOrderSubMenuUseCases copy(@NotNull GetSubMenuProductModelWrapperUseCase getSubMenuProductModelWrapperUseCase, @NotNull GetZeroMenuProductsRecyclerModelUseCase getZeroMenuProductsRecyclerModelUseCase) {
        Intrinsics.checkNotNullParameter(getSubMenuProductModelWrapperUseCase, "getSubMenuProductModelWrapperUseCase");
        Intrinsics.checkNotNullParameter(getZeroMenuProductsRecyclerModelUseCase, "getZeroMenuProductsRecyclerModelUseCase");
        return new MobileOrderSubMenuUseCases(getSubMenuProductModelWrapperUseCase, getZeroMenuProductsRecyclerModelUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderSubMenuUseCases)) {
            return false;
        }
        MobileOrderSubMenuUseCases mobileOrderSubMenuUseCases = (MobileOrderSubMenuUseCases) other;
        return Intrinsics.areEqual(this.getSubMenuProductModelWrapperUseCase, mobileOrderSubMenuUseCases.getSubMenuProductModelWrapperUseCase) && Intrinsics.areEqual(this.getZeroMenuProductsRecyclerModelUseCase, mobileOrderSubMenuUseCases.getZeroMenuProductsRecyclerModelUseCase);
    }

    @NotNull
    public final GetSubMenuProductModelWrapperUseCase getGetSubMenuProductModelWrapperUseCase() {
        return this.getSubMenuProductModelWrapperUseCase;
    }

    @NotNull
    public final GetZeroMenuProductsRecyclerModelUseCase getGetZeroMenuProductsRecyclerModelUseCase() {
        return this.getZeroMenuProductsRecyclerModelUseCase;
    }

    public int hashCode() {
        return (this.getSubMenuProductModelWrapperUseCase.hashCode() * 31) + this.getZeroMenuProductsRecyclerModelUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderSubMenuUseCases(getSubMenuProductModelWrapperUseCase=" + this.getSubMenuProductModelWrapperUseCase + ", getZeroMenuProductsRecyclerModelUseCase=" + this.getZeroMenuProductsRecyclerModelUseCase + ")";
    }
}
