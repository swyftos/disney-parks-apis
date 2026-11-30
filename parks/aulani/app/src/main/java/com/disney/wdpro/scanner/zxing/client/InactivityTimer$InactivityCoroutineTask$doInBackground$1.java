package com.disney.wdpro.scanner.zxing.client;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: InactivityTimer.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.InactivityTimer$InactivityCoroutineTask", f = "InactivityTimer.kt", i = {0}, l = {57}, m = "doInBackground", n = {"this"}, s = {"L$0"})
final class InactivityTimer$InactivityCoroutineTask$doInBackground$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InactivityTimer.InactivityCoroutineTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InactivityTimer$InactivityCoroutineTask$doInBackground$1(InactivityTimer.InactivityCoroutineTask inactivityCoroutineTask, Continuation<? super InactivityTimer$InactivityCoroutineTask$doInBackground$1> continuation) {
        super(continuation);
        this.this$0 = inactivityCoroutineTask;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doInBackground((Continuation) this);
    }
}
