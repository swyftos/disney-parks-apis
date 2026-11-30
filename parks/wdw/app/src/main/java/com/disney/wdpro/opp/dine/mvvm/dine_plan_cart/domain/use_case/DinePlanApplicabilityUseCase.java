package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanApplicability;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DinePlanApplicabilityError;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DinePlanApplicabilityWrapper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/DinePlanApplicabilityWrapper;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanApplicabilityUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityUseCase", f = "DinePlanApplicabilityUseCase.kt", i = {}, l = {20}, m = "invoke", n = {}, s = {}, v = 1)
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
            return DinePlanApplicabilityUseCase.this.invoke(this);
        }
    }

    @Inject
    public DinePlanApplicabilityUseCase(@NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderDinePlanCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super DinePlanApplicabilityWrapper> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objMo95requestApplicabilityIoAF18A;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository = this.repository;
            anonymousClass1.label = 1;
            objMo95requestApplicabilityIoAF18A = mobileOrderDinePlanCartRepository.mo95requestApplicabilityIoAF18A(anonymousClass1);
            if (objMo95requestApplicabilityIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo95requestApplicabilityIoAF18A = ((Result) obj).unbox-impl();
        }
        if (!Result.isSuccess-impl(objMo95requestApplicabilityIoAF18A)) {
            this.repository.clearDinePlanInfo();
            return new DinePlanApplicabilityWrapper(this.repository.isCustomApplicability(), new DinePlanApplicabilityError(this.copyProvider.getCartDDPBannerErrorTitle(), this.copyProvider.getCartDDPBannerErrorMessage()), Result.exceptionOrNull-impl(objMo95requestApplicabilityIoAF18A));
        }
        MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository2 = this.repository;
        if (Result.isFailure-impl(objMo95requestApplicabilityIoAF18A)) {
            objMo95requestApplicabilityIoAF18A = null;
        }
        mobileOrderDinePlanCartRepository2.applyDinePlanApplicability((DinePlanApplicability) objMo95requestApplicabilityIoAF18A);
        return new DinePlanApplicabilityWrapper(this.repository.isCustomApplicability(), null, null, 6, null);
    }
}
