package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ContentCardUIProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", f = "ContentCardUIProvider.kt", i = {0}, l = {CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS}, m = "getPropositionsForSurface-IoAF18A", n = {"this"}, s = {"L$0"})
final class ContentCardUIProvider$getPropositionsForSurface$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ContentCardUIProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContentCardUIProvider$getPropositionsForSurface$1(ContentCardUIProvider contentCardUIProvider, Continuation<? super ContentCardUIProvider$getPropositionsForSurface$1> continuation) {
        super(continuation);
        this.this$0 = contentCardUIProvider;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM137getPropositionsForSurfaceIoAF18A = this.this$0.m137getPropositionsForSurfaceIoAF18A((Continuation) this);
        return objM137getPropositionsForSurfaceIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM137getPropositionsForSurfaceIoAF18A : Result.box-impl(objM137getPropositionsForSurfaceIoAF18A);
    }
}
