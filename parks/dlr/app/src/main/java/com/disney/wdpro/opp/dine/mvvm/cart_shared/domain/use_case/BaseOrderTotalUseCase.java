package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotal;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity.OrderTotalResponse;
import com.disney.wdpro.opp.dine.mvvm.core.error.MobileOrderErrorBannerBuilder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H&J\u000e\u0010\b\u001a\u00020\tH\u0084@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/BaseOrderTotalUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "getRepository", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "calculateOrderTotal", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/OrderTotalResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseOrderTotalUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.BaseOrderTotalUseCase$calculateOrderTotal$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.BaseOrderTotalUseCase", f = "BaseOrderTotalUseCase.kt", i = {}, l = {18}, m = "calculateOrderTotal", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseOrderTotalUseCase.this.calculateOrderTotal(this);
        }
    }

    public BaseOrderTotalUseCase(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.copyProvider = mobileOrderCopyProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    protected final Object calculateOrderTotal(@NotNull Continuation<? super OrderTotalResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objCalculateOrderTotal = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCalculateOrderTotal);
            MobileOrderBaseCartRepository repository = getRepository();
            anonymousClass1.label = 1;
            objCalculateOrderTotal = repository.calculateOrderTotal(anonymousClass1);
            if (objCalculateOrderTotal == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCalculateOrderTotal);
        }
        Pair pair = (Pair) objCalculateOrderTotal;
        OrderTotal orderTotal = (OrderTotal) pair.getFirst();
        Exception exc = (Exception) pair.getSecond();
        return new OrderTotalResponse(orderTotal != null, orderTotal == null ? new MobileOrderErrorBannerBuilder.Builder().message(this.copyProvider.getCartDefaultErrorMessage()).title(this.copyProvider.getCartDefaultErrorTitle()) : null, exc);
    }

    @NotNull
    public abstract MobileOrderBaseCartRepository getRepository();
}
