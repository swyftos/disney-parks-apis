package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import android.util.DisplayMetrics;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.WasabiQRDensity;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.FoodPodOrderDetailInlineQrComposeKt$FoodPodOrderDetailInlineQrPanel$1$1", f = "FoodPodOrderDetailInlineQrCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class FoodPodOrderDetailInlineQrComposeKt$FoodPodOrderDetailInlineQrPanel$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DisplayMetrics $displayMetrics;
    final /* synthetic */ Function2<Float, Double, Unit> $onScreenMetrics;
    final /* synthetic */ float $screenWidthDp;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FoodPodOrderDetailInlineQrComposeKt$FoodPodOrderDetailInlineQrPanel$1$1(Function2<? super Float, ? super Double, Unit> function2, float f, DisplayMetrics displayMetrics, Continuation<? super FoodPodOrderDetailInlineQrComposeKt$FoodPodOrderDetailInlineQrPanel$1$1> continuation) {
        super(2, continuation);
        this.$onScreenMetrics = function2;
        this.$screenWidthDp = f;
        this.$displayMetrics = displayMetrics;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FoodPodOrderDetailInlineQrComposeKt$FoodPodOrderDetailInlineQrPanel$1$1(this.$onScreenMetrics, this.$screenWidthDp, this.$displayMetrics, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function2<Float, Double, Unit> function2 = this.$onScreenMetrics;
        Float fBoxFloat = Boxing.boxFloat(this.$screenWidthDp);
        WasabiQRDensity wasabiQRDensity = WasabiQRDensity.INSTANCE;
        DisplayMetrics displayMetrics = this.$displayMetrics;
        Intrinsics.checkNotNull(displayMetrics);
        function2.invoke(fBoxFloat, Boxing.boxDouble(wasabiQRDensity.milPerPoint(displayMetrics)));
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
