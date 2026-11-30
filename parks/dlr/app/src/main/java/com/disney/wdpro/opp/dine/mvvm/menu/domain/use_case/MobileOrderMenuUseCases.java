package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderMenuUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "menuForSpecialHourRecyclerModelMapperUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuForSpecialHourRecyclerModelMapperUseCase;", "getMenuUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerModelMapperUseCase;", "fetchMenuUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuForSpecialHourRecyclerModelMapperUseCase;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerModelMapperUseCase;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;)V", "getMenuForSpecialHourRecyclerModelMapperUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuForSpecialHourRecyclerModelMapperUseCase;", "getGetMenuUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerModelMapperUseCase;", "getFetchMenuUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderMenuUseCases {
    public static final int $stable = 0;

    @NotNull
    private final FetchMenuUseCase fetchMenuUseCase;

    @NotNull
    private final MenuRecyclerModelMapperUseCase getMenuUseCase;

    @NotNull
    private final MenuForSpecialHourRecyclerModelMapperUseCase menuForSpecialHourRecyclerModelMapperUseCase;

    public MobileOrderMenuUseCases(@NotNull MenuForSpecialHourRecyclerModelMapperUseCase menuForSpecialHourRecyclerModelMapperUseCase, @NotNull MenuRecyclerModelMapperUseCase menuRecyclerModelMapperUseCase, @NotNull FetchMenuUseCase fetchMenuUseCase) {
        Intrinsics.checkNotNullParameter(menuForSpecialHourRecyclerModelMapperUseCase, "menuForSpecialHourRecyclerModelMapperUseCase");
        Intrinsics.checkNotNullParameter(menuRecyclerModelMapperUseCase, "getMenuUseCase");
        Intrinsics.checkNotNullParameter(fetchMenuUseCase, "fetchMenuUseCase");
        this.menuForSpecialHourRecyclerModelMapperUseCase = menuForSpecialHourRecyclerModelMapperUseCase;
        this.getMenuUseCase = menuRecyclerModelMapperUseCase;
        this.fetchMenuUseCase = fetchMenuUseCase;
    }

    public static /* synthetic */ MobileOrderMenuUseCases copy$default(MobileOrderMenuUseCases mobileOrderMenuUseCases, MenuForSpecialHourRecyclerModelMapperUseCase menuForSpecialHourRecyclerModelMapperUseCase, MenuRecyclerModelMapperUseCase menuRecyclerModelMapperUseCase, FetchMenuUseCase fetchMenuUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            menuForSpecialHourRecyclerModelMapperUseCase = mobileOrderMenuUseCases.menuForSpecialHourRecyclerModelMapperUseCase;
        }
        if ((i & 2) != 0) {
            menuRecyclerModelMapperUseCase = mobileOrderMenuUseCases.getMenuUseCase;
        }
        if ((i & 4) != 0) {
            fetchMenuUseCase = mobileOrderMenuUseCases.fetchMenuUseCase;
        }
        return mobileOrderMenuUseCases.copy(menuForSpecialHourRecyclerModelMapperUseCase, menuRecyclerModelMapperUseCase, fetchMenuUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MenuForSpecialHourRecyclerModelMapperUseCase getMenuForSpecialHourRecyclerModelMapperUseCase() {
        return this.menuForSpecialHourRecyclerModelMapperUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MenuRecyclerModelMapperUseCase getGetMenuUseCase() {
        return this.getMenuUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FetchMenuUseCase getFetchMenuUseCase() {
        return this.fetchMenuUseCase;
    }

    @NotNull
    public final MobileOrderMenuUseCases copy(@NotNull MenuForSpecialHourRecyclerModelMapperUseCase menuForSpecialHourRecyclerModelMapperUseCase, @NotNull MenuRecyclerModelMapperUseCase getMenuUseCase, @NotNull FetchMenuUseCase fetchMenuUseCase) {
        Intrinsics.checkNotNullParameter(menuForSpecialHourRecyclerModelMapperUseCase, "menuForSpecialHourRecyclerModelMapperUseCase");
        Intrinsics.checkNotNullParameter(getMenuUseCase, "getMenuUseCase");
        Intrinsics.checkNotNullParameter(fetchMenuUseCase, "fetchMenuUseCase");
        return new MobileOrderMenuUseCases(menuForSpecialHourRecyclerModelMapperUseCase, getMenuUseCase, fetchMenuUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderMenuUseCases)) {
            return false;
        }
        MobileOrderMenuUseCases mobileOrderMenuUseCases = (MobileOrderMenuUseCases) other;
        return Intrinsics.areEqual(this.menuForSpecialHourRecyclerModelMapperUseCase, mobileOrderMenuUseCases.menuForSpecialHourRecyclerModelMapperUseCase) && Intrinsics.areEqual(this.getMenuUseCase, mobileOrderMenuUseCases.getMenuUseCase) && Intrinsics.areEqual(this.fetchMenuUseCase, mobileOrderMenuUseCases.fetchMenuUseCase);
    }

    @NotNull
    public final FetchMenuUseCase getFetchMenuUseCase() {
        return this.fetchMenuUseCase;
    }

    @NotNull
    public final MenuRecyclerModelMapperUseCase getGetMenuUseCase() {
        return this.getMenuUseCase;
    }

    @NotNull
    public final MenuForSpecialHourRecyclerModelMapperUseCase getMenuForSpecialHourRecyclerModelMapperUseCase() {
        return this.menuForSpecialHourRecyclerModelMapperUseCase;
    }

    public int hashCode() {
        return (((this.menuForSpecialHourRecyclerModelMapperUseCase.hashCode() * 31) + this.getMenuUseCase.hashCode()) * 31) + this.fetchMenuUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderMenuUseCases(menuForSpecialHourRecyclerModelMapperUseCase=" + this.menuForSpecialHourRecyclerModelMapperUseCase + ", getMenuUseCase=" + this.getMenuUseCase + ", fetchMenuUseCase=" + this.fetchMenuUseCase + ")";
    }
}
