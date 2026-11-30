package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ContentCardUIProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", f = "ContentCardUIProvider.kt", i = {0}, l = {175}, m = "fetchContent-IoAF18A", n = {"this"}, s = {"L$0"})
final class ContentCardUIProvider$fetchContent$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ContentCardUIProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContentCardUIProvider$fetchContent$1(ContentCardUIProvider contentCardUIProvider, Continuation<? super ContentCardUIProvider$fetchContent$1> continuation) {
        super(continuation);
        this.this$0 = contentCardUIProvider;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM135fetchContentIoAF18A = this.this$0.m135fetchContentIoAF18A((Continuation) this);
        return objM135fetchContentIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM135fetchContentIoAF18A : Result.box-impl(objM135fetchContentIoAF18A);
    }
}
