package com.disney.wdpro.opp.dine.mvvm.balance.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCase;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.BuildListDinePlanBalanceUseCase;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.BuildListDinePlanBalanceUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.MobileOrderDinePlanBalanceUseCases;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\tH\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/di/MobileOrderDinePlanBalanceModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideShowDinePlanBalanceUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/BuildListDinePlanBalanceUseCase;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/BuildListDinePlanBalanceUseCaseImpl;", "provideAnalyticsDataDinePlanBalanceUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/AnalyticsDataDinePlanBalanceUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/AnalyticsDataDinePlanBalanceUseCaseImpl;", "provideMobileOrderDinePlanBalanceUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/MobileOrderDinePlanBalanceUseCases;", "buildListDinePlanBalanceUseCase", "analyticsDataDinePlanBalanceUseCase", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanBalanceModule {
    public static final int $stable = 0;

    @NotNull
    public final AnalyticsDataDinePlanBalanceUseCase provideAnalyticsDataDinePlanBalanceUseCase(@NotNull AnalyticsDataDinePlanBalanceUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderDinePlanBalanceUseCases provideMobileOrderDinePlanBalanceUseCase(@NotNull BuildListDinePlanBalanceUseCase buildListDinePlanBalanceUseCase, @NotNull AnalyticsDataDinePlanBalanceUseCase analyticsDataDinePlanBalanceUseCase) {
        Intrinsics.checkNotNullParameter(buildListDinePlanBalanceUseCase, "buildListDinePlanBalanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataDinePlanBalanceUseCase, "analyticsDataDinePlanBalanceUseCase");
        return new MobileOrderDinePlanBalanceUseCases(buildListDinePlanBalanceUseCase, analyticsDataDinePlanBalanceUseCase);
    }

    @NotNull
    public final BuildListDinePlanBalanceUseCase provideShowDinePlanBalanceUseCase(@NotNull BuildListDinePlanBalanceUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
