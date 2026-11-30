package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MessagingInboxProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.adobe.marketing.mobile.messaging.MessagingInboxProvider", f = "MessagingInboxProvider.kt", i = {0}, l = {118}, m = "fetchInbox-IoAF18A", n = {"this"}, s = {"L$0"})
final class MessagingInboxProvider$fetchInbox$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MessagingInboxProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MessagingInboxProvider$fetchInbox$1(MessagingInboxProvider messagingInboxProvider, Continuation<? super MessagingInboxProvider$fetchInbox$1> continuation) {
        super(continuation);
        this.this$0 = messagingInboxProvider;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM145fetchInboxIoAF18A = this.this$0.m145fetchInboxIoAF18A((Continuation) this);
        return objM145fetchInboxIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM145fetchInboxIoAF18A : Result.box-impl(objM145fetchInboxIoAF18A);
    }
}
