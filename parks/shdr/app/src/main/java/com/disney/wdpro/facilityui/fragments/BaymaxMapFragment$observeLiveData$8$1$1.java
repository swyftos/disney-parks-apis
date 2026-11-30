package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facilityui.model.PinStackDialogData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.facilityui.fragments.BaymaxMapFragment$observeLiveData$8$1$1", f = "BaymaxMapFragment.kt", l = {}, m = "invokeSuspend")
final class BaymaxMapFragment$observeLiveData$8$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PinStackDialogData $it;
    int label;
    final /* synthetic */ BaymaxMapFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaymaxMapFragment$observeLiveData$8$1$1(BaymaxMapFragment baymaxMapFragment, PinStackDialogData pinStackDialogData, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baymaxMapFragment;
        this.$it = pinStackDialogData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaymaxMapFragment$observeLiveData$8$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaymaxMapFragment$observeLiveData$8$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NavigationExecutor navigationExecutor = this.this$0.navigator;
        if (navigationExecutor != null) {
            this.this$0.showNewMapBottomDetailDialog(this.$it, true, navigationExecutor);
        }
        return Unit.INSTANCE;
    }
}
