package com.disney.wdpro.ma.orion.ui.before_we_get_started;

import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterActivity$onCreate$1$1$1", f = "OrionPamBWGSRouterActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionPamBWGSRouterActivity$onCreate$1$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ v4<OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState> $uiState$delegate;
    int label;
    final /* synthetic */ OrionPamBWGSRouterActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OrionPamBWGSRouterActivity$onCreate$1$1$1(OrionPamBWGSRouterActivity orionPamBWGSRouterActivity, v4<? extends OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState> v4Var, Continuation<? super OrionPamBWGSRouterActivity$onCreate$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = orionPamBWGSRouterActivity;
        this.$uiState$delegate = v4Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionPamBWGSRouterActivity$onCreate$1$1$1(this.this$0, this.$uiState$delegate, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (Intrinsics.areEqual(OrionPamBWGSRouterActivity.onCreate$lambda$0$0(this.$uiState$delegate), OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState.Loading.INSTANCE)) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.this$0.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay, null, null, null, false, 15, null);
            }
        } else {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = this.this$0.loaderOverlay;
            if (orionVistaLoaderOverlay2 != null) {
                orionVistaLoaderOverlay2.dismiss(false);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
