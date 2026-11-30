package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$loadStoredValueData$1$6", f = "PaymentCheckoutFragment.kt", i = {}, l = {982}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class PaymentCheckoutFragment$loadStoredValueData$1$6 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ StoredValueSummaryView $cardSummary;
    int label;
    final /* synthetic */ PaymentCheckoutFragment this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$loadStoredValueData$1$6$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$loadStoredValueData$1$6$1", f = "PaymentCheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ StoredValueSummaryView $cardSummary;
        int label;
        final /* synthetic */ PaymentCheckoutFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PaymentCheckoutFragment paymentCheckoutFragment, StoredValueSummaryView storedValueSummaryView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = paymentCheckoutFragment;
            this.$cardSummary = storedValueSummaryView;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$cardSummary, continuation);
        }

        public final Object invokeSuspend(Object obj) throws InterruptedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Thread.sleep(200L);
            Context context = this.this$0.getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(this.$cardSummary.getBinding().cvvInputTxt, 2);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentCheckoutFragment$loadStoredValueData$1$6(PaymentCheckoutFragment paymentCheckoutFragment, StoredValueSummaryView storedValueSummaryView, Continuation<? super PaymentCheckoutFragment$loadStoredValueData$1$6> continuation) {
        super(2, continuation);
        this.this$0 = paymentCheckoutFragment;
        this.$cardSummary = storedValueSummaryView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentCheckoutFragment$loadStoredValueData$1$6(this.this$0, this.$cardSummary, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$cardSummary, null);
            this.label = 1;
            if (kotlinx.coroutines.i.g(l0VarB, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
