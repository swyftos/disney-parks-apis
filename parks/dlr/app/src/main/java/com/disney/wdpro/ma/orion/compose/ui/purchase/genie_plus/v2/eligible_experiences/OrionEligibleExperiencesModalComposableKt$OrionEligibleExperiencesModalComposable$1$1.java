package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences;

import c1.g5;
import c1.h5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import n1.j4;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1", f = "OrionEligibleExperiencesModalComposable.kt", i = {}, l = {104, 105}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $modalDismissStateListener;
    final /* synthetic */ g5 $modalState;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/h5;", "it", "", "<anonymous>", "(Lc1/h5;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1$2", f = "OrionEligibleExperiencesModalComposable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<h5, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $modalDismissStateListener;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$modalDismissStateListener = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$modalDismissStateListener, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(h5 h5Var, Continuation<? super Unit> continuation) {
            return create(h5Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Function0<Unit> function0;
            h5 h5Var = (h5) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (h5Var == h5.Hidden && (function0 = this.$modalDismissStateListener) != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1(g5 g5Var, Function0<Unit> function0, Continuation<? super OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1> continuation) {
        super(2, continuation);
        this.$modalState = g5Var;
        this.$modalDismissStateListener = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1(this.$modalState, this.$modalDismissStateListener, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (zm0.k.l(r6, r1, r5) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            g5 g5Var = this.$modalState;
            this.label = 1;
            if (g5Var.p(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        final g5 g5Var2 = this.$modalState;
        zm0.i iVarP = j4.p(new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.r
            public final Object invoke() {
                return g5Var2.i();
            }
        });
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$modalDismissStateListener, null);
        this.label = 2;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
