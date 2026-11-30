package com.disney.commerce.hkdlcommercelib.features.voucher;

import androidx.fragment.app.FragmentManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import java.util.List;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$8$1", f = "VoucherSelectionScreen.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.navigation.n0 $navController;
    final /* synthetic */ FragmentManager $parentFragmentManager;
    final /* synthetic */ ProductViewModel $productViewModel;
    final /* synthetic */ VoucherViewModelV2 $viewModel;
    int label;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$8$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$8$1$1", f = "VoucherSelectionScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends VoucherEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.navigation.n0 $navController;
        final /* synthetic */ FragmentManager $parentFragmentManager;
        final /* synthetic */ ProductViewModel $productViewModel;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$8$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$8$1$1$1", f = "VoucherSelectionScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @Instrumented
        static final class C00791 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<VoucherEntity> $it;
            final /* synthetic */ androidx.navigation.n0 $navController;
            final /* synthetic */ FragmentManager $parentFragmentManager;
            final /* synthetic */ ProductViewModel $productViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00791(ProductViewModel productViewModel, List<VoucherEntity> list, FragmentManager fragmentManager, androidx.navigation.n0 n0Var, Continuation<? super C00791> continuation) {
                super(2, continuation);
                this.$productViewModel = productViewModel;
                this.$it = list;
                this.$parentFragmentManager = fragmentManager;
                this.$navController = n0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00791(this.$productViewModel, this.$it, this.$parentFragmentManager, this.$navController, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProductViewModel.updateStoredDiscount$default(this.$productViewModel, this.$it, null, null, 6, null);
                this.$parentFragmentManager.J1(VoucherViewModelV2.REQUEST_KEY_VOUCHER_FRAGMENT, p4.e.a(new Pair[]{TuplesKt.to(VoucherViewModelV2.BUNDLE_KEY_IS_ROUTE_TO_APPLY_MEMBERSHIP, Boxing.boxBoolean(false))}));
                androidx.navigation.v1 v1Var = this.$navController;
                if (v1Var instanceof androidx.navigation.v1) {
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

        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.c()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00791(this.$productViewModel, list, this.$parentFragmentManager, this.$navController, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(List<VoucherEntity> list, Continuation<? super Unit> continuation) {
            return create(list, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(VoucherViewModelV2 voucherViewModelV2, ProductViewModel productViewModel, FragmentManager fragmentManager, androidx.navigation.n0 n0Var, Continuation<? super VoucherSelectionScreenKt$VoucherSelectionScreen$8$1> continuation) {
        super(2, continuation);
        this.$viewModel = voucherViewModelV2;
        this.$productViewModel = productViewModel;
        this.$parentFragmentManager = fragmentManager;
        this.$navController = n0Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(this.$viewModel, this.$productViewModel, this.$parentFragmentManager, this.$navController, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ln0.i<List<VoucherEntity>> confirmVoucherEvent = this.$viewModel.getConfirmVoucherEvent();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$productViewModel, this.$parentFragmentManager, this.$navController, null);
            this.label = 1;
            if (ln0.k.l(confirmVoucherEvent, anonymousClass1, this) == coroutine_suspended) {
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
