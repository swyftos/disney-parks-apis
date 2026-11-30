package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.IssuePickupMaterialApi;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.IssuePickupMaterialApiImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.MutateOrderStatusApi;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.MutateOrderStatusApiImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.RemoteAutoVendedSettings;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodOrderStatusRepository;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodOrderStatusRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodPickupQrRepository;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodPickupQrRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunner;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunnerImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001eH\u0007J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020&H\u0007¨\u0006'"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/di/WasabiFoodPodOrderDetailModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideIssuePickupMaterialApi", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/IssuePickupMaterialApi;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/IssuePickupMaterialApiImpl;", "provideMutateOrderStatusApi", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/MutateOrderStatusApi;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/MutateOrderStatusApiImpl;", "provideFoodPodPickupQrRepository", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodPickupQrRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodPickupQrRepositoryImpl;", "provideFoodPodOrderStatusRepository", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodOrderStatusRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodOrderStatusRepositoryImpl;", "provideFetchFoodPodPickupQrUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCaseImpl;", "provideCancelBeingPreparedFoodPodOrderUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCaseImpl;", "provideCancelBeingPreparedFoodPodOrderRunner", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderRunner;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderRunnerImpl;", "provideWasabiFoodPodEventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorderImpl;", "provideRemoteAutoVendedSettings", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "provideAdaptiveBackoffExecutor", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/AdaptiveBackoffExecutor;", "settings", "provideWasabiFoodPodRecordEventUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCaseImpl;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiFoodPodOrderDetailModule {
    public static final int $stable = 0;

    @NotNull
    public final AdaptiveBackoffExecutor provideAdaptiveBackoffExecutor(@NotNull RemoteAutoVendedSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new AdaptiveBackoffExecutor(settings, null, null, 6, null);
    }

    @NotNull
    public final CancelBeingPreparedFoodPodOrderRunner provideCancelBeingPreparedFoodPodOrderRunner(@NotNull CancelBeingPreparedFoodPodOrderRunnerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CancelBeingPreparedFoodPodOrderUseCase provideCancelBeingPreparedFoodPodOrderUseCase(@NotNull CancelBeingPreparedFoodPodOrderUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FetchFoodPodPickupQrUseCase provideFetchFoodPodPickupQrUseCase(@NotNull FetchFoodPodPickupQrUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FoodPodOrderStatusRepository provideFoodPodOrderStatusRepository(@NotNull FoodPodOrderStatusRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FoodPodPickupQrRepository provideFoodPodPickupQrRepository(@NotNull FoodPodPickupQrRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final IssuePickupMaterialApi provideIssuePickupMaterialApi(@NotNull IssuePickupMaterialApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MutateOrderStatusApi provideMutateOrderStatusApi(@NotNull MutateOrderStatusApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final RemoteAutoVendedSettings provideRemoteAutoVendedSettings(@NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        return mobileOrderLiveConfigurations.getAutoVendedSettings();
    }

    @NotNull
    public final WasabiFoodPodEventRecorder provideWasabiFoodPodEventRecorder(@NotNull WasabiFoodPodEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final WasabiFoodPodRecordEventUseCase provideWasabiFoodPodRecordEventUseCase(@NotNull WasabiFoodPodRecordEventUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
