package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.NavigationXKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$12$1", f = "VoucherSelectionScreen.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class VoucherSelectionScreenKt$VoucherSelectionScreen$12$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $listingId;
    final /* synthetic */ androidx.navigation.n0 $navController;
    final /* synthetic */ VoucherViewModelV2 $viewModel;
    int label;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$12$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$12$1$1", f = "VoucherSelectionScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $listingId;
        final /* synthetic */ androidx.navigation.n0 $navController;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(androidx.navigation.n0 n0Var, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navController = n0Var;
            this.$listingId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$navController, this.$listingId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.navigation.n0 n0Var = this.$navController;
            VoucherFragmentV2Directions.ActionVoucherFragmentV2ToVoucherScanFragmentV2 actionVoucherFragmentV2ToVoucherScanFragmentV2 = VoucherFragmentV2Directions.actionVoucherFragmentV2ToVoucherScanFragmentV2(this.$listingId, VoucherFragmentV2.BUNDLE_VALUE_ENTRY_POINT_VOUCHER_SELECTION);
            Intrinsics.checkNotNullExpressionValue(actionVoucherFragmentV2ToVoucherScanFragmentV2, "actionVoucherFragmentV2T…oucherScanFragmentV2(...)");
            n0Var.N(actionVoucherFragmentV2ToVoucherScanFragmentV2, NavigationXKt.popUpNavAnimationNormal$default(null, 1, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(VoucherViewModelV2 voucherViewModelV2, androidx.navigation.n0 n0Var, String str, Continuation<? super VoucherSelectionScreenKt$VoucherSelectionScreen$12$1> continuation) {
        super(2, continuation);
        this.$viewModel = voucherViewModelV2;
        this.$navController = n0Var;
        this.$listingId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(this.$viewModel, this.$navController, this.$listingId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ln0.i<Unit> routeToVoucherScanScreenEvent = this.$viewModel.getRouteToVoucherScanScreenEvent();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$navController, this.$listingId, null);
            this.label = 1;
            if (ln0.k.l(routeToVoucherScanScreenEvent, anonymousClass1, this) == coroutine_suspended) {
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
