package com.disney.wdpro.scanner.zxing.client.camera;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AutoFocusManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.camera.AutoFocusManager$AutoFocusTask", f = "AutoFocusManager.kt", i = {0}, l = {97}, m = "doInBackground", n = {"this"}, s = {"L$0"})
final class AutoFocusManager$AutoFocusTask$doInBackground$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoFocusManager.AutoFocusTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoFocusManager$AutoFocusTask$doInBackground$1(AutoFocusManager.AutoFocusTask autoFocusTask, Continuation<? super AutoFocusManager$AutoFocusTask$doInBackground$1> continuation) {
        super(continuation);
        this.this$0 = autoFocusTask;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doInBackground((Continuation) this);
    }
}
