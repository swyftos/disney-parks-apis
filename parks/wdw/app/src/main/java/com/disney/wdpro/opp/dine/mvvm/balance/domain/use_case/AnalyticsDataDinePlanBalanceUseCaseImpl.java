package com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/AnalyticsDataDinePlanBalanceUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/AnalyticsDataDinePlanBalanceUseCase;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;)V", "trackActionDinePlanFaq", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackStateDinePlanBalance", "trackActionBack", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsDataDinePlanBalanceUseCaseImpl implements AnalyticsDataDinePlanBalanceUseCase {
    public static final int $stable = 8;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppSession oppSession;

    @Inject
    public AnalyticsDataDinePlanBalanceUseCaseImpl(@NotNull OppSession oppSession, @NotNull OppAnalyticsHelper oppAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        this.oppSession = oppSession;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCase
    public void trackActionBack() {
        this.oppAnalyticsHelper.trackActionBack("OPPDinePlan");
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCase
    public void trackActionDinePlanFaq() {
        this.oppAnalyticsHelper.trackActionDinePlanFaq();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCase
    public void trackStateDinePlanBalance() {
        this.oppAnalyticsHelper.trackStateDinePlanBalance(this.oppSession);
    }
}
