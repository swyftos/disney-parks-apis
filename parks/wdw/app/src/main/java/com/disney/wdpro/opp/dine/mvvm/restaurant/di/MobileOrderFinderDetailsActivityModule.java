package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FetchArrivalWindowsUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FetchArrivalWindowsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailErrorEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailErrorEventUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsUseCases;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u001dH\u0007¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/di/MobileOrderFinderDetailsActivityModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideMobileOrderFinderDetailsUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsUseCases;", "fetchArrivalWindowsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FetchArrivalWindowsUseCase;", "freezeArrivalWindowsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FreezeArrivalWindowUseCase;", "mobileOrderFinderDetailsAnalyticsUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCase;", "mobileOrderFinderDetailErrorEventUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailErrorEventUseCase;", "mobileOrderFinderDetailsRecordEventUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCase;", "provideFetchArrivalWindowsUseCase", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FetchArrivalWindowsUseCaseImpl;", "provideFreezeArrivalWindowUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FreezeArrivalWindowUseCaseImpl;", "provideMobileOrderFinderDetailsAnalyticsUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCaseImpl;", "provideMobileOrderFinderDetailErrorEventUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailErrorEventUseCaseImpl;", "provideMobileOrderFinderDetailsRecordEventUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCaseImpl;", "provideMobileOrderLocationDetailsEventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorderImpl;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderFinderDetailsActivityModule {
    public static final int $stable = 0;

    @NotNull
    public final FetchArrivalWindowsUseCase provideFetchArrivalWindowsUseCase(@NotNull FetchArrivalWindowsUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FreezeArrivalWindowUseCase provideFreezeArrivalWindowUseCase(@NotNull FreezeArrivalWindowUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderFinderDetailErrorEventUseCase provideMobileOrderFinderDetailErrorEventUseCase(@NotNull MobileOrderFinderDetailErrorEventUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderFinderDetailsAnalyticsUseCase provideMobileOrderFinderDetailsAnalyticsUseCases(@NotNull MobileOrderFinderDetailsAnalyticsUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderFinderDetailsRecordEventUseCase provideMobileOrderFinderDetailsRecordEventUseCase(@NotNull MobileOrderFinderDetailsRecordEventUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderFinderDetailsUseCases provideMobileOrderFinderDetailsUseCases(@NotNull FetchArrivalWindowsUseCase fetchArrivalWindowsUseCase, @NotNull FreezeArrivalWindowUseCase freezeArrivalWindowsUseCase, @NotNull MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCases, @NotNull MobileOrderFinderDetailErrorEventUseCase mobileOrderFinderDetailErrorEventUseCase, @NotNull MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase) {
        Intrinsics.checkNotNullParameter(fetchArrivalWindowsUseCase, "fetchArrivalWindowsUseCase");
        Intrinsics.checkNotNullParameter(freezeArrivalWindowsUseCase, "freezeArrivalWindowsUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailsAnalyticsUseCases, "mobileOrderFinderDetailsAnalyticsUseCases");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailErrorEventUseCase, "mobileOrderFinderDetailErrorEventUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailsRecordEventUseCase, "mobileOrderFinderDetailsRecordEventUseCase");
        return new MobileOrderFinderDetailsUseCases(fetchArrivalWindowsUseCase, freezeArrivalWindowsUseCase, mobileOrderFinderDetailsAnalyticsUseCases, mobileOrderFinderDetailErrorEventUseCase, mobileOrderFinderDetailsRecordEventUseCase);
    }

    @NotNull
    public final MobileOrderLocationDetailsEventRecorder provideMobileOrderLocationDetailsEventRecorder(@NotNull MobileOrderLocationDetailsEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
