package com.disney.wdpro.photopasslib.vpw;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/photopasscommons/ext/m;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel$executeSubmitRequest$submitPhotoSelections$1", f = "AttractionPreviewWallPhotoSelectorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class AttractionPreviewWallPhotoSelectorViewModel$executeSubmitRequest$submitPhotoSelections$1 extends SuspendLambda implements Function2<p0, Continuation<? super com.disney.wdpro.photopasscommons.ext.m<? extends Boolean>>, Object> {
    final /* synthetic */ AttractionPreviewWall $attractionPreviewWall;
    int label;
    final /* synthetic */ AttractionPreviewWallPhotoSelectorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AttractionPreviewWallPhotoSelectorViewModel$executeSubmitRequest$submitPhotoSelections$1(AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel, AttractionPreviewWall attractionPreviewWall, Continuation<? super AttractionPreviewWallPhotoSelectorViewModel$executeSubmitRequest$submitPhotoSelections$1> continuation) {
        super(2, continuation);
        this.this$0 = attractionPreviewWallPhotoSelectorViewModel;
        this.$attractionPreviewWall = attractionPreviewWall;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AttractionPreviewWallPhotoSelectorViewModel$executeSubmitRequest$submitPhotoSelections$1(this.this$0, this.$attractionPreviewWall, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.attractionPreviewWallManager.submitGuestPhotoSelections(this.$attractionPreviewWall);
    }

    public final Object invoke(p0 p0Var, Continuation<? super com.disney.wdpro.photopasscommons.ext.m<Boolean>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
