package com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/MobileOrderPromotionsUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchPromotionsUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;)V", "getFetchPromotionsUseCases", "()Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;", "component1", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderPromotionsUseCases {
    public static final int $stable = 8;

    @NotNull
    private final FetchPromotionsUseCase fetchPromotionsUseCases;

    public MobileOrderPromotionsUseCases(@NotNull FetchPromotionsUseCase fetchPromotionsUseCase) {
        Intrinsics.checkNotNullParameter(fetchPromotionsUseCase, "fetchPromotionsUseCases");
        this.fetchPromotionsUseCases = fetchPromotionsUseCase;
    }

    public static /* synthetic */ MobileOrderPromotionsUseCases copy$default(MobileOrderPromotionsUseCases mobileOrderPromotionsUseCases, FetchPromotionsUseCase fetchPromotionsUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            fetchPromotionsUseCase = mobileOrderPromotionsUseCases.fetchPromotionsUseCases;
        }
        return mobileOrderPromotionsUseCases.copy(fetchPromotionsUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FetchPromotionsUseCase getFetchPromotionsUseCases() {
        return this.fetchPromotionsUseCases;
    }

    @NotNull
    public final MobileOrderPromotionsUseCases copy(@NotNull FetchPromotionsUseCase fetchPromotionsUseCases) {
        Intrinsics.checkNotNullParameter(fetchPromotionsUseCases, "fetchPromotionsUseCases");
        return new MobileOrderPromotionsUseCases(fetchPromotionsUseCases);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MobileOrderPromotionsUseCases) && Intrinsics.areEqual(this.fetchPromotionsUseCases, ((MobileOrderPromotionsUseCases) other).fetchPromotionsUseCases);
    }

    @NotNull
    public final FetchPromotionsUseCase getFetchPromotionsUseCases() {
        return this.fetchPromotionsUseCases;
    }

    public int hashCode() {
        return this.fetchPromotionsUseCases.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderPromotionsUseCases(fetchPromotionsUseCases=" + this.fetchPromotionsUseCases + ")";
    }
}
