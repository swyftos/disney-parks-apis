package com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/MobileOrderDinePlanBalanceUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildListDinePlanBalanceUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/BuildListDinePlanBalanceUseCase;", "analyticsDataDinePlanBalanceUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/AnalyticsDataDinePlanBalanceUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/BuildListDinePlanBalanceUseCase;Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/AnalyticsDataDinePlanBalanceUseCase;)V", "getBuildListDinePlanBalanceUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/BuildListDinePlanBalanceUseCase;", "getAnalyticsDataDinePlanBalanceUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/AnalyticsDataDinePlanBalanceUseCase;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderDinePlanBalanceUseCases {
    public static final int $stable = 0;

    @NotNull
    private final AnalyticsDataDinePlanBalanceUseCase analyticsDataDinePlanBalanceUseCase;

    @NotNull
    private final BuildListDinePlanBalanceUseCase buildListDinePlanBalanceUseCase;

    public MobileOrderDinePlanBalanceUseCases(@NotNull BuildListDinePlanBalanceUseCase buildListDinePlanBalanceUseCase, @NotNull AnalyticsDataDinePlanBalanceUseCase analyticsDataDinePlanBalanceUseCase) {
        Intrinsics.checkNotNullParameter(buildListDinePlanBalanceUseCase, "buildListDinePlanBalanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataDinePlanBalanceUseCase, "analyticsDataDinePlanBalanceUseCase");
        this.buildListDinePlanBalanceUseCase = buildListDinePlanBalanceUseCase;
        this.analyticsDataDinePlanBalanceUseCase = analyticsDataDinePlanBalanceUseCase;
    }

    public static /* synthetic */ MobileOrderDinePlanBalanceUseCases copy$default(MobileOrderDinePlanBalanceUseCases mobileOrderDinePlanBalanceUseCases, BuildListDinePlanBalanceUseCase buildListDinePlanBalanceUseCase, AnalyticsDataDinePlanBalanceUseCase analyticsDataDinePlanBalanceUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            buildListDinePlanBalanceUseCase = mobileOrderDinePlanBalanceUseCases.buildListDinePlanBalanceUseCase;
        }
        if ((i & 2) != 0) {
            analyticsDataDinePlanBalanceUseCase = mobileOrderDinePlanBalanceUseCases.analyticsDataDinePlanBalanceUseCase;
        }
        return mobileOrderDinePlanBalanceUseCases.copy(buildListDinePlanBalanceUseCase, analyticsDataDinePlanBalanceUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BuildListDinePlanBalanceUseCase getBuildListDinePlanBalanceUseCase() {
        return this.buildListDinePlanBalanceUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnalyticsDataDinePlanBalanceUseCase getAnalyticsDataDinePlanBalanceUseCase() {
        return this.analyticsDataDinePlanBalanceUseCase;
    }

    @NotNull
    public final MobileOrderDinePlanBalanceUseCases copy(@NotNull BuildListDinePlanBalanceUseCase buildListDinePlanBalanceUseCase, @NotNull AnalyticsDataDinePlanBalanceUseCase analyticsDataDinePlanBalanceUseCase) {
        Intrinsics.checkNotNullParameter(buildListDinePlanBalanceUseCase, "buildListDinePlanBalanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataDinePlanBalanceUseCase, "analyticsDataDinePlanBalanceUseCase");
        return new MobileOrderDinePlanBalanceUseCases(buildListDinePlanBalanceUseCase, analyticsDataDinePlanBalanceUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderDinePlanBalanceUseCases)) {
            return false;
        }
        MobileOrderDinePlanBalanceUseCases mobileOrderDinePlanBalanceUseCases = (MobileOrderDinePlanBalanceUseCases) other;
        return Intrinsics.areEqual(this.buildListDinePlanBalanceUseCase, mobileOrderDinePlanBalanceUseCases.buildListDinePlanBalanceUseCase) && Intrinsics.areEqual(this.analyticsDataDinePlanBalanceUseCase, mobileOrderDinePlanBalanceUseCases.analyticsDataDinePlanBalanceUseCase);
    }

    @NotNull
    public final AnalyticsDataDinePlanBalanceUseCase getAnalyticsDataDinePlanBalanceUseCase() {
        return this.analyticsDataDinePlanBalanceUseCase;
    }

    @NotNull
    public final BuildListDinePlanBalanceUseCase getBuildListDinePlanBalanceUseCase() {
        return this.buildListDinePlanBalanceUseCase;
    }

    public int hashCode() {
        return (this.buildListDinePlanBalanceUseCase.hashCode() * 31) + this.analyticsDataDinePlanBalanceUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderDinePlanBalanceUseCases(buildListDinePlanBalanceUseCase=" + this.buildListDinePlanBalanceUseCase + ", analyticsDataDinePlanBalanceUseCase=" + this.analyticsDataDinePlanBalanceUseCase + ")";
    }
}
