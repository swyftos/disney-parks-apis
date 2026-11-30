package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOfferModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOfferModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ArrivalWindowErrorModelsResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "expiredOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;)V", "getNewOfferModel", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "getExpiredOfferModel", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindowErrorModelsResult {
    public static final int $stable = 0;

    @Nullable
    private final MobileOrderRecommendArrivalWindowExpiredOfferModel expiredOfferModel;

    @Nullable
    private final MobileOrderRecommendArrivalWindowNewOfferModel newOfferModel;

    /* JADX WARN: Multi-variable type inference failed */
    public ArrivalWindowErrorModelsResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ArrivalWindowErrorModelsResult copy$default(ArrivalWindowErrorModelsResult arrivalWindowErrorModelsResult, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, int i, Object obj) {
        if ((i & 1) != 0) {
            mobileOrderRecommendArrivalWindowNewOfferModel = arrivalWindowErrorModelsResult.newOfferModel;
        }
        if ((i & 2) != 0) {
            mobileOrderRecommendArrivalWindowExpiredOfferModel = arrivalWindowErrorModelsResult.expiredOfferModel;
        }
        return arrivalWindowErrorModelsResult.copy(mobileOrderRecommendArrivalWindowNewOfferModel, mobileOrderRecommendArrivalWindowExpiredOfferModel);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MobileOrderRecommendArrivalWindowNewOfferModel getNewOfferModel() {
        return this.newOfferModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileOrderRecommendArrivalWindowExpiredOfferModel getExpiredOfferModel() {
        return this.expiredOfferModel;
    }

    @NotNull
    public final ArrivalWindowErrorModelsResult copy(@Nullable MobileOrderRecommendArrivalWindowNewOfferModel newOfferModel, @Nullable MobileOrderRecommendArrivalWindowExpiredOfferModel expiredOfferModel) {
        return new ArrivalWindowErrorModelsResult(newOfferModel, expiredOfferModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalWindowErrorModelsResult)) {
            return false;
        }
        ArrivalWindowErrorModelsResult arrivalWindowErrorModelsResult = (ArrivalWindowErrorModelsResult) other;
        return Intrinsics.areEqual(this.newOfferModel, arrivalWindowErrorModelsResult.newOfferModel) && Intrinsics.areEqual(this.expiredOfferModel, arrivalWindowErrorModelsResult.expiredOfferModel);
    }

    @Nullable
    public final MobileOrderRecommendArrivalWindowExpiredOfferModel getExpiredOfferModel() {
        return this.expiredOfferModel;
    }

    @Nullable
    public final MobileOrderRecommendArrivalWindowNewOfferModel getNewOfferModel() {
        return this.newOfferModel;
    }

    public int hashCode() {
        MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel = this.newOfferModel;
        int iHashCode = (mobileOrderRecommendArrivalWindowNewOfferModel == null ? 0 : mobileOrderRecommendArrivalWindowNewOfferModel.hashCode()) * 31;
        MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel = this.expiredOfferModel;
        return iHashCode + (mobileOrderRecommendArrivalWindowExpiredOfferModel != null ? mobileOrderRecommendArrivalWindowExpiredOfferModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArrivalWindowErrorModelsResult(newOfferModel=" + this.newOfferModel + ", expiredOfferModel=" + this.expiredOfferModel + ")";
    }

    public ArrivalWindowErrorModelsResult(@Nullable MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, @Nullable MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel) {
        this.newOfferModel = mobileOrderRecommendArrivalWindowNewOfferModel;
        this.expiredOfferModel = mobileOrderRecommendArrivalWindowExpiredOfferModel;
    }

    public /* synthetic */ ArrivalWindowErrorModelsResult(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mobileOrderRecommendArrivalWindowNewOfferModel, (i & 2) != 0 ? null : mobileOrderRecommendArrivalWindowExpiredOfferModel);
    }
}
