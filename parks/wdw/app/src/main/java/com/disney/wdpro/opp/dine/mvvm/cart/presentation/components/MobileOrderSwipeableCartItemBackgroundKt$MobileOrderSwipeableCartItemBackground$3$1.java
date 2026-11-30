package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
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

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1", f = "MobileOrderSwipeableCartItemBackground.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a0.b<Float, a0.o> $animatableModify;
    final /* synthetic */ a0.b<Float, a0.o> $animatableRemove;
    final /* synthetic */ float $modifyTarget;
    final /* synthetic */ float $removeTarget;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1$1", f = "MobileOrderSwipeableCartItemBackground.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ a0.b<Float, a0.o> $animatableModify;
        final /* synthetic */ float $modifyTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(a0.b<Float, a0.o> bVar, float f, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$animatableModify = bVar;
            this.$modifyTarget = f;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$animatableModify, this.$modifyTarget, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, a0.o> bVar = this.$animatableModify;
                Float fBoxFloat = Boxing.boxFloat(this.$modifyTarget);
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1$2", f = "MobileOrderSwipeableCartItemBackground.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ a0.b<Float, a0.o> $animatableRemove;
        final /* synthetic */ float $removeTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(a0.b<Float, a0.o> bVar, float f, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$animatableRemove = bVar;
            this.$removeTarget = f;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$animatableRemove, this.$removeTarget, continuation);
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(a0.b<Float, a0.o> bVar, float f, a0.b<Float, a0.o> bVar2, float f2, Continuation<? super MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1> continuation) {
        super(2, continuation);
        this.$animatableModify = bVar;
        this.$modifyTarget = f;
        this.$animatableRemove = bVar2;
        this.$removeTarget = f2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1 mobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(this.$animatableModify, this.$modifyTarget, this.$animatableRemove, this.$removeTarget, continuation);
        mobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1.L$0 = obj;
        return mobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1;
    }

    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(this.$animatableModify, this.$modifyTarget, null), 3, (Object) null);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(this.$animatableRemove, this.$removeTarget, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
