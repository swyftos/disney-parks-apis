package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import androidx.fragment.app.FragmentManager;
import androidx.navigation.v1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$7$1", f = "MembershipScreen.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MembershipScreenKt$MembershipScreen$7$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.navigation.n0 $navController;
    final /* synthetic */ FragmentManager $parentFragmentManager;
    final /* synthetic */ ProductViewModel $productViewModel;
    final /* synthetic */ MembershipViewModel $viewModel;
    int label;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$7$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$7$1$1", f = "MembershipScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CardResponse, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.navigation.n0 $navController;
        final /* synthetic */ FragmentManager $parentFragmentManager;
        final /* synthetic */ ProductViewModel $productViewModel;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$7$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreenKt$MembershipScreen$7$1$1$1", f = "MembershipScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @Instrumented
        static final class C00441 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ CardResponse $it;
            final /* synthetic */ androidx.navigation.n0 $navController;
            final /* synthetic */ FragmentManager $parentFragmentManager;
            final /* synthetic */ ProductViewModel $productViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00441(ProductViewModel productViewModel, CardResponse cardResponse, FragmentManager fragmentManager, androidx.navigation.n0 n0Var, Continuation<? super C00441> continuation) {
                super(2, continuation);
                this.$productViewModel = productViewModel;
                this.$it = cardResponse;
                this.$parentFragmentManager = fragmentManager;
                this.$navController = n0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00441(this.$productViewModel, this.$it, this.$parentFragmentManager, this.$navController, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProductViewModel.updateStoredDiscount$default(this.$productViewModel, null, null, this.$it, 3, null);
                this.$parentFragmentManager.J1(MembershipViewModel.REQUEST_KEY_MEMBERSHIP_FRAGMENT, p4.e.a(new Pair[]{TuplesKt.to(MembershipViewModel.BUNDLE_KEY_IS_ROUTE_TO_APPLY_VOUCHER, Boxing.boxBoolean(false))}));
                v1 v1Var = this.$navController;
                if (v1Var instanceof v1) {
                    NavigationController.popBackStack(v1Var);
                } else {
                    v1Var.S();
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProductViewModel productViewModel, FragmentManager fragmentManager, androidx.navigation.n0 n0Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$productViewModel = productViewModel;
            this.$parentFragmentManager = fragmentManager;
            this.$navController = n0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$productViewModel, this.$parentFragmentManager, this.$navController, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CardResponse cardResponse, Continuation<? super Unit> continuation) {
            return create(cardResponse, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            CardResponse cardResponse = (CardResponse) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(g1.c()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00441(this.$productViewModel, cardResponse, this.$parentFragmentManager, this.$navController, null), 3, (Object) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipScreenKt$MembershipScreen$7$1(MembershipViewModel membershipViewModel, ProductViewModel productViewModel, FragmentManager fragmentManager, androidx.navigation.n0 n0Var, Continuation<? super MembershipScreenKt$MembershipScreen$7$1> continuation) {
        super(2, continuation);
        this.$viewModel = membershipViewModel;
        this.$productViewModel = productViewModel;
        this.$parentFragmentManager = fragmentManager;
        this.$navController = n0Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MembershipScreenKt$MembershipScreen$7$1(this.$viewModel, this.$productViewModel, this.$parentFragmentManager, this.$navController, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ln0.i<CardResponse> confirmCardEvent = this.$viewModel.getConfirmCardEvent();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$productViewModel, this.$parentFragmentManager, this.$navController, null);
            this.label = 1;
            if (ln0.k.l(confirmCardEvent, anonymousClass1, this) == coroutine_suspended) {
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
