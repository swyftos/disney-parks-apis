package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureSource$buildCardItem$1$shouldShowBanner$1", f = "DashSecureSource.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
final class DashSecureSource$buildCardItem$1$shouldShowBanner$1 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ DashSecureSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DashSecureSource$buildCardItem$1$shouldShowBanner$1(DashSecureSource dashSecureSource, Continuation<? super DashSecureSource$buildCardItem$1$shouldShowBanner$1> continuation) {
        super(2, continuation);
        this.this$0 = dashSecureSource;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DashSecureSource$buildCardItem$1$shouldShowBanner$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        g50.a aVar = this.this$0.premierBannerApi;
        this.label = 1;
        Object objA = aVar.a(this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
