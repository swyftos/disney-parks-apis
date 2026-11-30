package com.disney.wdpro.mstemplate.ui.cutsame;

import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog;
import java.util.List;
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
@DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1$event$1$1$1", f = "CutCompileActivity.kt", l = {}, m = "invokeSuspend")
final class CutCompileActivity$verifyImages$1$1$event$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<String> $savedPaths;
    int label;
    final /* synthetic */ CutCompileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CutCompileActivity$verifyImages$1$1$event$1$1$1(CutCompileActivity cutCompileActivity, List<String> list, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cutCompileActivity;
        this.$savedPaths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CutCompileActivity$verifyImages$1$1$event$1$1$1(this.this$0, this.$savedPaths, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CutCompileActivity$verifyImages$1$1$event$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TrafficControlAlertDialog.Companion companion = TrafficControlAlertDialog.INSTANCE;
        final CutCompileActivity cutCompileActivity = this.this$0;
        final List<String> list = this.$savedPaths;
        companion.show(cutCompileActivity, new TrafficControlAlertDialog.OnActionListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1$event$1$1$1.1
            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onLater() {
            }

            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onRefresh() {
                cutCompileActivity.verifyImages(list);
                EditorController.INSTANCE.resumeCompiling();
            }
        });
        return Unit.INSTANCE;
    }
}
