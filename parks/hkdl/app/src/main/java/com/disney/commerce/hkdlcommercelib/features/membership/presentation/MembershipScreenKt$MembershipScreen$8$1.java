package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import com.couchbase.lite.internal.core.C4Constants;
import k1.m1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$8$1", f = "MembershipScreen.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MembershipScreenKt$MembershipScreen$8$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ m1 $selectedTabIndex$delegate;
    final /* synthetic */ MembershipViewModel $viewModel;
    int label;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$8$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$8$1$1", f = "MembershipScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ m1 $selectedTabIndex$delegate;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(m1 m1Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectedTabIndex$delegate = m1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectedTabIndex$delegate, continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$selectedTabIndex$delegate.g(i);
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipScreenKt$MembershipScreen$8$1(MembershipViewModel membershipViewModel, m1 m1Var, Continuation<? super MembershipScreenKt$MembershipScreen$8$1> continuation) {
        super(2, continuation);
        this.$viewModel = membershipViewModel;
        this.$selectedTabIndex$delegate = m1Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MembershipScreenKt$MembershipScreen$8$1(this.$viewModel, this.$selectedTabIndex$delegate, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ln0.i<Integer> scrollPageEvent = this.$viewModel.getScrollPageEvent();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectedTabIndex$delegate, null);
            this.label = 1;
            if (ln0.k.l(scrollPageEvent, anonymousClass1, this) == coroutine_suspended) {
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
