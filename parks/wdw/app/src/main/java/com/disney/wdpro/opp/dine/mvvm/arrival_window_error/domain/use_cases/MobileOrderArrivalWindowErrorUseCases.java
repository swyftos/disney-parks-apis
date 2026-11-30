package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/MobileOrderArrivalWindowErrorUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initComponentsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/InitComponentsUseCase;", "buildFacilityHeaderUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorHeaderUseCaseImpl;", "buildArrivalWindowErrorModelsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorModelsUseCase;", "navigateToMenuUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/NavigateToMenuUseCase;", "thawRecommendedOfferUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ThawRecommendedOfferUseCase;", "analyticsDataProviderUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/AnalyticsDataProviderUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/InitComponentsUseCase;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorHeaderUseCaseImpl;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorModelsUseCase;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/NavigateToMenuUseCase;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ThawRecommendedOfferUseCase;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/AnalyticsDataProviderUseCase;)V", "getInitComponentsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/InitComponentsUseCase;", "getBuildFacilityHeaderUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorHeaderUseCaseImpl;", "getBuildArrivalWindowErrorModelsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorModelsUseCase;", "getNavigateToMenuUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/NavigateToMenuUseCase;", "getThawRecommendedOfferUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ThawRecommendedOfferUseCase;", "getAnalyticsDataProviderUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/AnalyticsDataProviderUseCase;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderArrivalWindowErrorUseCases {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsDataProviderUseCase analyticsDataProviderUseCase;

    @NotNull
    private final BuildArrivalWindowErrorModelsUseCase buildArrivalWindowErrorModelsUseCase;

    @NotNull
    private final BuildArrivalWindowErrorHeaderUseCaseImpl buildFacilityHeaderUseCase;

    @NotNull
    private final InitComponentsUseCase initComponentsUseCase;

    @NotNull
    private final NavigateToMenuUseCase navigateToMenuUseCase;

    @NotNull
    private final ThawRecommendedOfferUseCase thawRecommendedOfferUseCase;

    public MobileOrderArrivalWindowErrorUseCases(@NotNull InitComponentsUseCase initComponentsUseCase, @NotNull BuildArrivalWindowErrorHeaderUseCaseImpl buildArrivalWindowErrorHeaderUseCaseImpl, @NotNull BuildArrivalWindowErrorModelsUseCase buildArrivalWindowErrorModelsUseCase, @NotNull NavigateToMenuUseCase navigateToMenuUseCase, @NotNull ThawRecommendedOfferUseCase thawRecommendedOfferUseCase, @NotNull AnalyticsDataProviderUseCase analyticsDataProviderUseCase) {
        Intrinsics.checkNotNullParameter(initComponentsUseCase, "initComponentsUseCase");
        Intrinsics.checkNotNullParameter(buildArrivalWindowErrorHeaderUseCaseImpl, "buildFacilityHeaderUseCase");
        Intrinsics.checkNotNullParameter(buildArrivalWindowErrorModelsUseCase, "buildArrivalWindowErrorModelsUseCase");
        Intrinsics.checkNotNullParameter(navigateToMenuUseCase, "navigateToMenuUseCase");
        Intrinsics.checkNotNullParameter(thawRecommendedOfferUseCase, "thawRecommendedOfferUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataProviderUseCase, "analyticsDataProviderUseCase");
        this.initComponentsUseCase = initComponentsUseCase;
        this.buildFacilityHeaderUseCase = buildArrivalWindowErrorHeaderUseCaseImpl;
        this.buildArrivalWindowErrorModelsUseCase = buildArrivalWindowErrorModelsUseCase;
        this.navigateToMenuUseCase = navigateToMenuUseCase;
        this.thawRecommendedOfferUseCase = thawRecommendedOfferUseCase;
        this.analyticsDataProviderUseCase = analyticsDataProviderUseCase;
    }

    public static /* synthetic */ MobileOrderArrivalWindowErrorUseCases copy$default(MobileOrderArrivalWindowErrorUseCases mobileOrderArrivalWindowErrorUseCases, InitComponentsUseCase initComponentsUseCase, BuildArrivalWindowErrorHeaderUseCaseImpl buildArrivalWindowErrorHeaderUseCaseImpl, BuildArrivalWindowErrorModelsUseCase buildArrivalWindowErrorModelsUseCase, NavigateToMenuUseCase navigateToMenuUseCase, ThawRecommendedOfferUseCase thawRecommendedOfferUseCase, AnalyticsDataProviderUseCase analyticsDataProviderUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            initComponentsUseCase = mobileOrderArrivalWindowErrorUseCases.initComponentsUseCase;
        }
        if ((i & 2) != 0) {
            buildArrivalWindowErrorHeaderUseCaseImpl = mobileOrderArrivalWindowErrorUseCases.buildFacilityHeaderUseCase;
        }
        if ((i & 4) != 0) {
            buildArrivalWindowErrorModelsUseCase = mobileOrderArrivalWindowErrorUseCases.buildArrivalWindowErrorModelsUseCase;
        }
        if ((i & 8) != 0) {
            navigateToMenuUseCase = mobileOrderArrivalWindowErrorUseCases.navigateToMenuUseCase;
        }
        if ((i & 16) != 0) {
            thawRecommendedOfferUseCase = mobileOrderArrivalWindowErrorUseCases.thawRecommendedOfferUseCase;
        }
        if ((i & 32) != 0) {
            analyticsDataProviderUseCase = mobileOrderArrivalWindowErrorUseCases.analyticsDataProviderUseCase;
        }
        ThawRecommendedOfferUseCase thawRecommendedOfferUseCase2 = thawRecommendedOfferUseCase;
        AnalyticsDataProviderUseCase analyticsDataProviderUseCase2 = analyticsDataProviderUseCase;
        return mobileOrderArrivalWindowErrorUseCases.copy(initComponentsUseCase, buildArrivalWindowErrorHeaderUseCaseImpl, buildArrivalWindowErrorModelsUseCase, navigateToMenuUseCase, thawRecommendedOfferUseCase2, analyticsDataProviderUseCase2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InitComponentsUseCase getInitComponentsUseCase() {
        return this.initComponentsUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BuildArrivalWindowErrorHeaderUseCaseImpl getBuildFacilityHeaderUseCase() {
        return this.buildFacilityHeaderUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BuildArrivalWindowErrorModelsUseCase getBuildArrivalWindowErrorModelsUseCase() {
        return this.buildArrivalWindowErrorModelsUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NavigateToMenuUseCase getNavigateToMenuUseCase() {
        return this.navigateToMenuUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ThawRecommendedOfferUseCase getThawRecommendedOfferUseCase() {
        return this.thawRecommendedOfferUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsDataProviderUseCase getAnalyticsDataProviderUseCase() {
        return this.analyticsDataProviderUseCase;
    }

    @NotNull
    public final MobileOrderArrivalWindowErrorUseCases copy(@NotNull InitComponentsUseCase initComponentsUseCase, @NotNull BuildArrivalWindowErrorHeaderUseCaseImpl buildFacilityHeaderUseCase, @NotNull BuildArrivalWindowErrorModelsUseCase buildArrivalWindowErrorModelsUseCase, @NotNull NavigateToMenuUseCase navigateToMenuUseCase, @NotNull ThawRecommendedOfferUseCase thawRecommendedOfferUseCase, @NotNull AnalyticsDataProviderUseCase analyticsDataProviderUseCase) {
        Intrinsics.checkNotNullParameter(initComponentsUseCase, "initComponentsUseCase");
        Intrinsics.checkNotNullParameter(buildFacilityHeaderUseCase, "buildFacilityHeaderUseCase");
        Intrinsics.checkNotNullParameter(buildArrivalWindowErrorModelsUseCase, "buildArrivalWindowErrorModelsUseCase");
        Intrinsics.checkNotNullParameter(navigateToMenuUseCase, "navigateToMenuUseCase");
        Intrinsics.checkNotNullParameter(thawRecommendedOfferUseCase, "thawRecommendedOfferUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataProviderUseCase, "analyticsDataProviderUseCase");
        return new MobileOrderArrivalWindowErrorUseCases(initComponentsUseCase, buildFacilityHeaderUseCase, buildArrivalWindowErrorModelsUseCase, navigateToMenuUseCase, thawRecommendedOfferUseCase, analyticsDataProviderUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderArrivalWindowErrorUseCases)) {
            return false;
        }
        MobileOrderArrivalWindowErrorUseCases mobileOrderArrivalWindowErrorUseCases = (MobileOrderArrivalWindowErrorUseCases) other;
        return Intrinsics.areEqual(this.initComponentsUseCase, mobileOrderArrivalWindowErrorUseCases.initComponentsUseCase) && Intrinsics.areEqual(this.buildFacilityHeaderUseCase, mobileOrderArrivalWindowErrorUseCases.buildFacilityHeaderUseCase) && Intrinsics.areEqual(this.buildArrivalWindowErrorModelsUseCase, mobileOrderArrivalWindowErrorUseCases.buildArrivalWindowErrorModelsUseCase) && Intrinsics.areEqual(this.navigateToMenuUseCase, mobileOrderArrivalWindowErrorUseCases.navigateToMenuUseCase) && Intrinsics.areEqual(this.thawRecommendedOfferUseCase, mobileOrderArrivalWindowErrorUseCases.thawRecommendedOfferUseCase) && Intrinsics.areEqual(this.analyticsDataProviderUseCase, mobileOrderArrivalWindowErrorUseCases.analyticsDataProviderUseCase);
    }

    @NotNull
    public final AnalyticsDataProviderUseCase getAnalyticsDataProviderUseCase() {
        return this.analyticsDataProviderUseCase;
    }

    @NotNull
    public final BuildArrivalWindowErrorModelsUseCase getBuildArrivalWindowErrorModelsUseCase() {
        return this.buildArrivalWindowErrorModelsUseCase;
    }

    @NotNull
    public final BuildArrivalWindowErrorHeaderUseCaseImpl getBuildFacilityHeaderUseCase() {
        return this.buildFacilityHeaderUseCase;
    }

    @NotNull
    public final InitComponentsUseCase getInitComponentsUseCase() {
        return this.initComponentsUseCase;
    }

    @NotNull
    public final NavigateToMenuUseCase getNavigateToMenuUseCase() {
        return this.navigateToMenuUseCase;
    }

    @NotNull
    public final ThawRecommendedOfferUseCase getThawRecommendedOfferUseCase() {
        return this.thawRecommendedOfferUseCase;
    }

    public int hashCode() {
        return (((((((((this.initComponentsUseCase.hashCode() * 31) + this.buildFacilityHeaderUseCase.hashCode()) * 31) + this.buildArrivalWindowErrorModelsUseCase.hashCode()) * 31) + this.navigateToMenuUseCase.hashCode()) * 31) + this.thawRecommendedOfferUseCase.hashCode()) * 31) + this.analyticsDataProviderUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderArrivalWindowErrorUseCases(initComponentsUseCase=" + this.initComponentsUseCase + ", buildFacilityHeaderUseCase=" + this.buildFacilityHeaderUseCase + ", buildArrivalWindowErrorModelsUseCase=" + this.buildArrivalWindowErrorModelsUseCase + ", navigateToMenuUseCase=" + this.navigateToMenuUseCase + ", thawRecommendedOfferUseCase=" + this.thawRecommendedOfferUseCase + ", analyticsDataProviderUseCase=" + this.analyticsDataProviderUseCase + ")";
    }
}
