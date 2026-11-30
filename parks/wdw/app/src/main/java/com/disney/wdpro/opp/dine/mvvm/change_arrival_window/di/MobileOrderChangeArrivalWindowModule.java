package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCase;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.MobileOrderChangeArrivalWindowsUseCases;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCase;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\fH\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/di/MobileOrderChangeArrivalWindowModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideMobileOrderOrderDetailEventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;", "impl", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorderImpl;", "provideGetArrivalWindowsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCaseImpl;", "provideUpdateArrivalWindowsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCaseImpl;", "provideChangeArrivalWindowsUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/MobileOrderChangeArrivalWindowsUseCases;", "getArrivalWindowsByFacilityUseCase", "updateArrivalWindowsUseCase", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderChangeArrivalWindowModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderChangeArrivalWindowsUseCases provideChangeArrivalWindowsUseCases(@NotNull GetArrivalWindowsByFacilityUseCase getArrivalWindowsByFacilityUseCase, @NotNull UpdateArrivalWindowsUseCase updateArrivalWindowsUseCase) {
        Intrinsics.checkNotNullParameter(getArrivalWindowsByFacilityUseCase, "getArrivalWindowsByFacilityUseCase");
        Intrinsics.checkNotNullParameter(updateArrivalWindowsUseCase, "updateArrivalWindowsUseCase");
        return new MobileOrderChangeArrivalWindowsUseCases(getArrivalWindowsByFacilityUseCase, updateArrivalWindowsUseCase);
    }

    @NotNull
    public final GetArrivalWindowsByFacilityUseCase provideGetArrivalWindowsUseCase(@NotNull GetArrivalWindowsByFacilityUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderOrderDetailEventRecorder provideMobileOrderOrderDetailEventRecorder(@NotNull MobileOrderOrderDetailEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final UpdateArrivalWindowsUseCase provideUpdateArrivalWindowsUseCase(@NotNull UpdateArrivalWindowsUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
