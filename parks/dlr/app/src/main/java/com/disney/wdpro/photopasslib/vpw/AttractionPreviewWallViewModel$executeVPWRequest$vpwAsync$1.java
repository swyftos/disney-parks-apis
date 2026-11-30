package com.disney.wdpro.photopasslib.vpw;

import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import java.util.List;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/photopasscommons/ext/m;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel$executeVPWRequest$vpwAsync$1", f = "AttractionPreviewWallViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class AttractionPreviewWallViewModel$executeVPWRequest$vpwAsync$1 extends SuspendLambda implements Function2<p0, Continuation<? super com.disney.wdpro.photopasscommons.ext.m<? extends List<? extends AttractionPreviewWall>>>, Object> {
    final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
    int label;
    final /* synthetic */ AttractionPreviewWallViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AttractionPreviewWallViewModel$executeVPWRequest$vpwAsync$1(AttractionPreviewWallViewModel attractionPreviewWallViewModel, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super AttractionPreviewWallViewModel$executeVPWRequest$vpwAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = attractionPreviewWallViewModel;
        this.$cacheAction = photoPassCacheRequestAction;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AttractionPreviewWallViewModel$executeVPWRequest$vpwAsync$1(this.this$0, this.$cacheAction, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.attractionPreviewWallManager.fetchPreviewWall(this.$cacheAction);
    }

    public final Object invoke(p0 p0Var, Continuation<? super com.disney.wdpro.photopasscommons.ext.m<? extends List<AttractionPreviewWall>>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
