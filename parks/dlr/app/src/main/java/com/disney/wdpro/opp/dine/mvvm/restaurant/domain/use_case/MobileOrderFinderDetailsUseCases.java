package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchArrivalWindowsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FetchArrivalWindowsUseCase;", "freezeArrivalWindowUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FreezeArrivalWindowUseCase;", "mobileOrderFinderDetailsAnalyticsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCase;", "mobileOrderFinderDetailErrorEventUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailErrorEventUseCase;", "mobileOrderFinderDetailsRecordEventUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FetchArrivalWindowsUseCase;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FreezeArrivalWindowUseCase;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCase;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailErrorEventUseCase;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCase;)V", "getFetchArrivalWindowsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FetchArrivalWindowsUseCase;", "getFreezeArrivalWindowUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FreezeArrivalWindowUseCase;", "getMobileOrderFinderDetailsAnalyticsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCase;", "getMobileOrderFinderDetailErrorEventUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailErrorEventUseCase;", "getMobileOrderFinderDetailsRecordEventUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCase;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderFinderDetailsUseCases {
    public static final int $stable = 0;

    @NotNull
    private final FetchArrivalWindowsUseCase fetchArrivalWindowsUseCase;

    @NotNull
    private final FreezeArrivalWindowUseCase freezeArrivalWindowUseCase;

    @NotNull
    private final MobileOrderFinderDetailErrorEventUseCase mobileOrderFinderDetailErrorEventUseCase;

    @NotNull
    private final MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase;

    @NotNull
    private final MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase;

    public MobileOrderFinderDetailsUseCases(@NotNull FetchArrivalWindowsUseCase fetchArrivalWindowsUseCase, @NotNull FreezeArrivalWindowUseCase freezeArrivalWindowUseCase, @NotNull MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase, @NotNull MobileOrderFinderDetailErrorEventUseCase mobileOrderFinderDetailErrorEventUseCase, @NotNull MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase) {
        Intrinsics.checkNotNullParameter(fetchArrivalWindowsUseCase, "fetchArrivalWindowsUseCase");
        Intrinsics.checkNotNullParameter(freezeArrivalWindowUseCase, "freezeArrivalWindowUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailsAnalyticsUseCase, "mobileOrderFinderDetailsAnalyticsUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailErrorEventUseCase, "mobileOrderFinderDetailErrorEventUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailsRecordEventUseCase, "mobileOrderFinderDetailsRecordEventUseCase");
        this.fetchArrivalWindowsUseCase = fetchArrivalWindowsUseCase;
        this.freezeArrivalWindowUseCase = freezeArrivalWindowUseCase;
        this.mobileOrderFinderDetailsAnalyticsUseCase = mobileOrderFinderDetailsAnalyticsUseCase;
        this.mobileOrderFinderDetailErrorEventUseCase = mobileOrderFinderDetailErrorEventUseCase;
        this.mobileOrderFinderDetailsRecordEventUseCase = mobileOrderFinderDetailsRecordEventUseCase;
    }

    public static /* synthetic */ MobileOrderFinderDetailsUseCases copy$default(MobileOrderFinderDetailsUseCases mobileOrderFinderDetailsUseCases, FetchArrivalWindowsUseCase fetchArrivalWindowsUseCase, FreezeArrivalWindowUseCase freezeArrivalWindowUseCase, MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase, MobileOrderFinderDetailErrorEventUseCase mobileOrderFinderDetailErrorEventUseCase, MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            fetchArrivalWindowsUseCase = mobileOrderFinderDetailsUseCases.fetchArrivalWindowsUseCase;
        }
        if ((i & 2) != 0) {
            freezeArrivalWindowUseCase = mobileOrderFinderDetailsUseCases.freezeArrivalWindowUseCase;
        }
        if ((i & 4) != 0) {
            mobileOrderFinderDetailsAnalyticsUseCase = mobileOrderFinderDetailsUseCases.mobileOrderFinderDetailsAnalyticsUseCase;
        }
        if ((i & 8) != 0) {
            mobileOrderFinderDetailErrorEventUseCase = mobileOrderFinderDetailsUseCases.mobileOrderFinderDetailErrorEventUseCase;
        }
        if ((i & 16) != 0) {
            mobileOrderFinderDetailsRecordEventUseCase = mobileOrderFinderDetailsUseCases.mobileOrderFinderDetailsRecordEventUseCase;
        }
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase2 = mobileOrderFinderDetailsRecordEventUseCase;
        MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase2 = mobileOrderFinderDetailsAnalyticsUseCase;
        return mobileOrderFinderDetailsUseCases.copy(fetchArrivalWindowsUseCase, freezeArrivalWindowUseCase, mobileOrderFinderDetailsAnalyticsUseCase2, mobileOrderFinderDetailErrorEventUseCase, mobileOrderFinderDetailsRecordEventUseCase2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FetchArrivalWindowsUseCase getFetchArrivalWindowsUseCase() {
        return this.fetchArrivalWindowsUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FreezeArrivalWindowUseCase getFreezeArrivalWindowUseCase() {
        return this.freezeArrivalWindowUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MobileOrderFinderDetailsAnalyticsUseCase getMobileOrderFinderDetailsAnalyticsUseCase() {
        return this.mobileOrderFinderDetailsAnalyticsUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MobileOrderFinderDetailErrorEventUseCase getMobileOrderFinderDetailErrorEventUseCase() {
        return this.mobileOrderFinderDetailErrorEventUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MobileOrderFinderDetailsRecordEventUseCase getMobileOrderFinderDetailsRecordEventUseCase() {
        return this.mobileOrderFinderDetailsRecordEventUseCase;
    }

    @NotNull
    public final MobileOrderFinderDetailsUseCases copy(@NotNull FetchArrivalWindowsUseCase fetchArrivalWindowsUseCase, @NotNull FreezeArrivalWindowUseCase freezeArrivalWindowUseCase, @NotNull MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase, @NotNull MobileOrderFinderDetailErrorEventUseCase mobileOrderFinderDetailErrorEventUseCase, @NotNull MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase) {
        Intrinsics.checkNotNullParameter(fetchArrivalWindowsUseCase, "fetchArrivalWindowsUseCase");
        Intrinsics.checkNotNullParameter(freezeArrivalWindowUseCase, "freezeArrivalWindowUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailsAnalyticsUseCase, "mobileOrderFinderDetailsAnalyticsUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailErrorEventUseCase, "mobileOrderFinderDetailErrorEventUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailsRecordEventUseCase, "mobileOrderFinderDetailsRecordEventUseCase");
        return new MobileOrderFinderDetailsUseCases(fetchArrivalWindowsUseCase, freezeArrivalWindowUseCase, mobileOrderFinderDetailsAnalyticsUseCase, mobileOrderFinderDetailErrorEventUseCase, mobileOrderFinderDetailsRecordEventUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderFinderDetailsUseCases)) {
            return false;
        }
        MobileOrderFinderDetailsUseCases mobileOrderFinderDetailsUseCases = (MobileOrderFinderDetailsUseCases) other;
        return Intrinsics.areEqual(this.fetchArrivalWindowsUseCase, mobileOrderFinderDetailsUseCases.fetchArrivalWindowsUseCase) && Intrinsics.areEqual(this.freezeArrivalWindowUseCase, mobileOrderFinderDetailsUseCases.freezeArrivalWindowUseCase) && Intrinsics.areEqual(this.mobileOrderFinderDetailsAnalyticsUseCase, mobileOrderFinderDetailsUseCases.mobileOrderFinderDetailsAnalyticsUseCase) && Intrinsics.areEqual(this.mobileOrderFinderDetailErrorEventUseCase, mobileOrderFinderDetailsUseCases.mobileOrderFinderDetailErrorEventUseCase) && Intrinsics.areEqual(this.mobileOrderFinderDetailsRecordEventUseCase, mobileOrderFinderDetailsUseCases.mobileOrderFinderDetailsRecordEventUseCase);
    }

    @NotNull
    public final FetchArrivalWindowsUseCase getFetchArrivalWindowsUseCase() {
        return this.fetchArrivalWindowsUseCase;
    }

    @NotNull
    public final FreezeArrivalWindowUseCase getFreezeArrivalWindowUseCase() {
        return this.freezeArrivalWindowUseCase;
    }

    @NotNull
    public final MobileOrderFinderDetailErrorEventUseCase getMobileOrderFinderDetailErrorEventUseCase() {
        return this.mobileOrderFinderDetailErrorEventUseCase;
    }

    @NotNull
    public final MobileOrderFinderDetailsAnalyticsUseCase getMobileOrderFinderDetailsAnalyticsUseCase() {
        return this.mobileOrderFinderDetailsAnalyticsUseCase;
    }

    @NotNull
    public final MobileOrderFinderDetailsRecordEventUseCase getMobileOrderFinderDetailsRecordEventUseCase() {
        return this.mobileOrderFinderDetailsRecordEventUseCase;
    }

    public int hashCode() {
        return (((((((this.fetchArrivalWindowsUseCase.hashCode() * 31) + this.freezeArrivalWindowUseCase.hashCode()) * 31) + this.mobileOrderFinderDetailsAnalyticsUseCase.hashCode()) * 31) + this.mobileOrderFinderDetailErrorEventUseCase.hashCode()) * 31) + this.mobileOrderFinderDetailsRecordEventUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderFinderDetailsUseCases(fetchArrivalWindowsUseCase=" + this.fetchArrivalWindowsUseCase + ", freezeArrivalWindowUseCase=" + this.freezeArrivalWindowUseCase + ", mobileOrderFinderDetailsAnalyticsUseCase=" + this.mobileOrderFinderDetailsAnalyticsUseCase + ", mobileOrderFinderDetailErrorEventUseCase=" + this.mobileOrderFinderDetailErrorEventUseCase + ", mobileOrderFinderDetailsRecordEventUseCase=" + this.mobileOrderFinderDetailsRecordEventUseCase + ")";
    }
}
