package com.disney.wdpro.sag.bag.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
@DebugMetadata(c = "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1", f = "MobileCheckoutSwipeableBagItemBackground.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a0.b<Float, a0.o> $animatableRemove;
    final /* synthetic */ float $removeTarget;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1$1", f = "MobileCheckoutSwipeableBagItemBackground.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ a0.b<Float, a0.o> $animatableRemove;
        final /* synthetic */ float $removeTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(a0.b<Float, a0.o> bVar, float f, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$animatableRemove = bVar;
            this.$removeTarget = f;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$animatableRemove, this.$removeTarget, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, a0.o> bVar = this.$animatableRemove;
                Float fBoxFloat = Boxing.boxFloat(this.$removeTarget);
                this.label = 1;
                if (a0.b.g(bVar, fBoxFloat, (a0.k) null, (Object) null, (Function1) null, this, 14, (Object) null) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1(a0.b<Float, a0.o> bVar, float f, Continuation<? super MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1> continuation) {
        super(2, continuation);
        this.$animatableRemove = bVar;
        this.$removeTarget = f;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1 mobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1 = new MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1(this.$animatableRemove, this.$removeTarget, continuation);
        mobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1.L$0 = obj;
        return mobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1;
    }

    public final Object invokeSuspend(Object obj) {
        p0 p0Var = (p0) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(this.$animatableRemove, this.$removeTarget, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
