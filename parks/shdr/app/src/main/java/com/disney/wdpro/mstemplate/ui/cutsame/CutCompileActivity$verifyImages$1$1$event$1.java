package com.disney.wdpro.mstemplate.ui.cutsame;

import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.service.VideoTemplateService;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClipModel;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateUploadResponseEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1$event$1", f = "CutCompileActivity.kt", l = {317}, m = "invokeSuspend")
final class CutCompileActivity$verifyImages$1$1$event$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $$this$launch;
    final /* synthetic */ VideoTemplateClipModel $body;
    final /* synthetic */ List<String> $savedPaths;
    int label;
    final /* synthetic */ CutCompileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CutCompileActivity$verifyImages$1$1$event$1(CutCompileActivity cutCompileActivity, VideoTemplateClipModel videoTemplateClipModel, CoroutineScope coroutineScope, List<String> list, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cutCompileActivity;
        this.$body = videoTemplateClipModel;
        this.$$this$launch = coroutineScope;
        this.$savedPaths = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(CoroutineScope coroutineScope, CutCompileActivity cutCompileActivity, List list) {
        EditorController.INSTANCE.pauseCompiling();
        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(cutCompileActivity), Dispatchers.getMain(), null, new CutCompileActivity$verifyImages$1$1$event$1$1$1(cutCompileActivity, list, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CutCompileActivity$verifyImages$1$1$event$1(this.this$0, this.$body, this.$$this$launch, this.$savedPaths, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CutCompileActivity$verifyImages$1$1$event$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        VideoTemplateClipModel videoTemplateClipModel = this.$body;
        final CoroutineScope coroutineScope = this.$$this$launch;
        final List<String> list = this.$savedPaths;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1$event$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return CutCompileActivity$verifyImages$1$1$event$1.invokeSuspend$lambda$0(coroutineScope, r1, list);
            }
        };
        this.label = 1;
        Object videoTemplateUploadResponse = videoTemplateService.getVideoTemplateUploadResponse(r1, videoTemplateClipModel, function0, this);
        return videoTemplateUploadResponse == coroutine_suspended ? coroutine_suspended : videoTemplateUploadResponse;
    }
}
