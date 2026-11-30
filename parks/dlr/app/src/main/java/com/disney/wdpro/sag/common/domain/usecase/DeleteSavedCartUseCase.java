package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086B¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/common/domain/usecase/DeleteSavedCartUseCase;", "", "shoppingBagRepository", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "<init>", "(Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;)V", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DeleteSavedCartUseCase {

    @NotNull
    private static final String TAG = "DeleteSavedCartUseCase";

    @NotNull
    private final ShoppingBagRepository shoppingBagRepository;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.domain.usecase.DeleteSavedCartUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.common.domain.usecase.DeleteSavedCartUseCase", f = "DeleteSavedCartUseCase.kt", i = {}, l = {21}, m = "invoke", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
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
            return DeleteSavedCartUseCase.this.invoke(this);
        }
    }

    @Inject
    public DeleteSavedCartUseCase(@NotNull ShoppingBagRepository shoppingBagRepository) {
        Intrinsics.checkNotNullParameter(shoppingBagRepository, "shoppingBagRepository");
        this.shoppingBagRepository = shoppingBagRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super Integer> continuation) {
        AnonymousClass1 anonymousClass1;
        int iIntValue;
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
        Object objDeleteCart = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objDeleteCart);
                ShoppingBagRepository shoppingBagRepository = this.shoppingBagRepository;
                anonymousClass1.label = 1;
                objDeleteCart = shoppingBagRepository.deleteCart(anonymousClass1);
                if (objDeleteCart == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objDeleteCart);
            }
            iIntValue = ((Number) objDeleteCart).intValue();
        } catch (Exception unused) {
            iIntValue = 0;
        }
        return Boxing.boxInt(iIntValue);
    }
}
