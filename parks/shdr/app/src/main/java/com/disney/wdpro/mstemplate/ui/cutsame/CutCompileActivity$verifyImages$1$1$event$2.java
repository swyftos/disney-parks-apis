package com.disney.wdpro.mstemplate.ui.cutsame;

import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.service.VideoTemplateService;
import com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateClipResponseEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1$event$2", f = "CutCompileActivity.kt", l = {336}, m = "invokeSuspend")
final class CutCompileActivity$verifyImages$1$1$event$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $$this$launch;
    final /* synthetic */ String $requestId;
    final /* synthetic */ List<String> $savedPaths;
    int label;
    final /* synthetic */ CutCompileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CutCompileActivity$verifyImages$1$1$event$2(CutCompileActivity cutCompileActivity, String str, CoroutineScope coroutineScope, List<String> list, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cutCompileActivity;
        this.$requestId = str;
        this.$$this$launch = coroutineScope;
        this.$savedPaths = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(CoroutineScope coroutineScope, final CutCompileActivity cutCompileActivity, final List list) {
        EditorController.INSTANCE.pauseCompiling();
        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        TrafficControlAlertDialog.INSTANCE.show(cutCompileActivity, new TrafficControlAlertDialog.OnActionListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1$event$2$1$1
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CutCompileActivity$verifyImages$1$1$event$2(this.this$0, this.$requestId, this.$$this$launch, this.$savedPaths, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CutCompileActivity$verifyImages$1$1$event$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        VideoTemplateService videoTemplateService = this.this$0.getVideoTemplateService();
        final ?? r1 = this.this$0;
        String str = this.$requestId;
        final CoroutineScope coroutineScope = this.$$this$launch;
        final List<String> list = this.$savedPaths;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1$event$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return CutCompileActivity$verifyImages$1$1$event$2.invokeSuspend$lambda$0(coroutineScope, r1, list);
            }
        };
        this.label = 1;
        Object videoTemplateClipCheckResponse = videoTemplateService.getVideoTemplateClipCheckResponse(r1, str, function0, this);
        return videoTemplateClipCheckResponse == coroutine_suspended ? coroutine_suspended : videoTemplateClipCheckResponse;
    }
}
