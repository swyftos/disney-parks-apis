package com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.GuestPromotionsResponse;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096B¢\u0006\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;", "mobileOrderPromotionsRepository", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromotionsResponse;", "invoke-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FetchPromotionsUseCaseImpl implements FetchPromotionsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderPromotionsRepository mobileOrderPromotionsRepository;

    @Inject
    public FetchPromotionsUseCaseImpl(@NotNull MobileOrderPromotionsRepository mobileOrderPromotionsRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderPromotionsRepository, "mobileOrderPromotionsRepository");
        this.mobileOrderPromotionsRepository = mobileOrderPromotionsRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCase
    @Nullable
    /* JADX INFO: renamed from: invoke-IoAF18A */
    public Object mo288invokeIoAF18A(@NotNull Continuation<? super Result<? extends GuestPromotionsResponse>> continuation) {
        FetchPromotionsUseCaseImpl$invoke$1 fetchPromotionsUseCaseImpl$invoke$1;
        if (continuation instanceof FetchPromotionsUseCaseImpl$invoke$1) {
            fetchPromotionsUseCaseImpl$invoke$1 = (FetchPromotionsUseCaseImpl$invoke$1) continuation;
            int i = fetchPromotionsUseCaseImpl$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fetchPromotionsUseCaseImpl$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                fetchPromotionsUseCaseImpl$invoke$1 = new FetchPromotionsUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            fetchPromotionsUseCaseImpl$invoke$1 = new FetchPromotionsUseCaseImpl$invoke$1(this, continuation);
        }
        Object objFetchCurrentPromotions = fetchPromotionsUseCaseImpl$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fetchPromotionsUseCaseImpl$invoke$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFetchCurrentPromotions);
                MobileOrderPromotionsRepository mobileOrderPromotionsRepository = this.mobileOrderPromotionsRepository;
                fetchPromotionsUseCaseImpl$invoke$1.label = 1;
                objFetchCurrentPromotions = mobileOrderPromotionsRepository.fetchCurrentPromotions(fetchPromotionsUseCaseImpl$invoke$1);
                if (objFetchCurrentPromotions == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFetchCurrentPromotions);
            }
            return Result.constructor-impl((GuestPromotionsResponse) objFetchCurrentPromotions);
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
