package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.MutateOrderStatusResponse;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.MutateOrderTargetStatus;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodOrderStatusRepository;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096B¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodOrderStatusRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodOrderStatusRepository;)V", "invoke", "Lkotlin/Result;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_ID, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCancelBeingPreparedFoodPodOrderUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelBeingPreparedFoodPodOrderUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCaseImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public final class CancelBeingPreparedFoodPodOrderUseCaseImpl implements CancelBeingPreparedFoodPodOrderUseCase {
    public static final int $stable = 8;

    @NotNull
    private final FoodPodOrderStatusRepository repository;

    @Inject
    public CancelBeingPreparedFoodPodOrderUseCaseImpl(@NotNull FoodPodOrderStatusRepository foodPodOrderStatusRepository) {
        Intrinsics.checkNotNullParameter(foodPodOrderStatusRepository, "repository");
        this.repository = foodPodOrderStatusRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderUseCase
    @Nullable
    /* JADX INFO: renamed from: invoke-gIAlu-s */
    public Object mo345invokegIAlus(@NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        CancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1 cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1;
        if (continuation instanceof CancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1) {
            cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1 = (CancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1) continuation;
            int i = cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1 = new CancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1 = new CancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1(this, continuation);
        }
        Object objMutateOrderStatus = cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objMutateOrderStatus);
            if (StringsKt.isBlank(str)) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new IllegalArgumentException("orderId must not be blank")));
            }
            FoodPodOrderStatusRepository foodPodOrderStatusRepository = this.repository;
            MutateOrderTargetStatus mutateOrderTargetStatus = MutateOrderTargetStatus.CANCELED;
            cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1.label = 1;
            objMutateOrderStatus = foodPodOrderStatusRepository.mutateOrderStatus(str, mutateOrderTargetStatus, cancelBeingPreparedFoodPodOrderUseCaseImpl$invoke$1);
            if (objMutateOrderStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objMutateOrderStatus);
        }
        OppResponse oppResponse = (OppResponse) objMutateOrderStatus;
        IOException error = oppResponse.getError();
        if (error != null) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(error));
        }
        Exception failureException = oppResponse.getFailureException();
        if (failureException != null) {
            Result.Companion companion3 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(failureException));
        }
        MutateOrderStatusResponse mutateOrderStatusResponse = (MutateOrderStatusResponse) oppResponse.getPayload();
        if (mutateOrderStatusResponse == null || !StringsKt.equals(mutateOrderStatusResponse.getStatus(), MutateOrderTargetStatus.CANCELED.getApiValue(), true)) {
            Result.Companion companion4 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("Unexpected MOO mutate-order response")));
        }
        Result.Companion companion5 = Result.Companion;
        return Result.constructor-impl(Unit.INSTANCE);
    }
}
