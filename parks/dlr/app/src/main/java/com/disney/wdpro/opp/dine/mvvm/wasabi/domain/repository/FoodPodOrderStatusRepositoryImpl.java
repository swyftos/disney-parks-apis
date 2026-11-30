package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository;

import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.MutateOrderStatusApi;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.MutateOrderStatusResponse;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.MutateOrderTargetStatus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodOrderStatusRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodOrderStatusRepository;", "api", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/MutateOrderStatusApi;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/MutateOrderStatusApi;)V", "mutateOrderStatus", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderStatusResponse;", WasabiAnalyticsHelper.KEY_ORDER_ID, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "targetStatus", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderTargetStatus;", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderTargetStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FoodPodOrderStatusRepositoryImpl implements FoodPodOrderStatusRepository {
    public static final int $stable = 8;

    @NotNull
    private final MutateOrderStatusApi api;

    @Inject
    public FoodPodOrderStatusRepositoryImpl(@NotNull MutateOrderStatusApi mutateOrderStatusApi) {
        Intrinsics.checkNotNullParameter(mutateOrderStatusApi, "api");
        this.api = mutateOrderStatusApi;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodOrderStatusRepository
    @Nullable
    public Object mutateOrderStatus(@NotNull String str, @NotNull MutateOrderTargetStatus mutateOrderTargetStatus, @NotNull Continuation<? super OppResponse<MutateOrderStatusResponse>> continuation) {
        return this.api.mutateOrderStatus(str, mutateOrderTargetStatus, continuation);
    }
}
