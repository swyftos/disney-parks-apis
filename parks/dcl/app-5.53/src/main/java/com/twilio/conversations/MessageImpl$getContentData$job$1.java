package com.twilio.conversations;

import com.twilio.conversations.content.ContentData;
import com.twilio.conversations.internal.CallbackListenerForwarder;
import com.twilio.util.ErrorReason;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLoggerKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MessageImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.conversations.MessageImpl$getContentData$job$1", f = "MessageImpl.kt", i = {0, 1}, l = {93, 95}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nMessageImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageImpl.kt\ncom/twilio/conversations/MessageImpl$getContentData$job$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
final class MessageImpl$getContentData$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CallbackListenerForwarder<ContentData> $listenerForwarder;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MessageImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MessageImpl$getContentData$job$1(CallbackListenerForwarder<ContentData> callbackListenerForwarder, MessageImpl messageImpl, Continuation<? super MessageImpl$getContentData$job$1> continuation) {
        super(2, continuation);
        this.$listenerForwarder = callbackListenerForwarder;
        this.this$0 = messageImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MessageImpl$getContentData$job$1 messageImpl$getContentData$job$1 = new MessageImpl$getContentData$job$1(this.$listenerForwarder, this.this$0, continuation);
        messageImpl$getContentData$job$1.L$0 = obj;
        return messageImpl$getContentData$job$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        ?? r1;
        ?? r5;
        CallbackListenerForwarder<ContentData> callbackListenerForwarder;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = this.label;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r2 = coroutineScope;
                } else {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    callbackListenerForwarder = (CallbackListenerForwarder) this.L$1;
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r5 = coroutineScope2;
                }
                TwilioException twilioException = (TwilioException) obj;
                TwilioLoggerKt.getLogger(r5).e("Error downloadJsonMedia", twilioException);
                callbackListenerForwarder.onError(twilioException.getErrorInfo());
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
            MessageImpl messageImpl = this.this$0;
            Result.Companion companion = Result.Companion;
            this.L$0 = coroutineScope3;
            this.label = 1;
            obj = messageImpl.downloadContentData(this);
            r2 = coroutineScope3;
            if (obj == coroutine_suspended) {
            }
            return coroutine_suspended;
            obj2 = Result.constructor-impl((ContentData) obj);
            r1 = r2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            r1 = r2;
        }
        CallbackListenerForwarder<ContentData> callbackListenerForwarder2 = this.$listenerForwarder;
        Throwable th2 = Result.exceptionOrNull-impl(obj2);
        if (th2 != null) {
            ErrorReason errorReason = ErrorReason.ContentMediaDownloadError;
            this.L$0 = r1;
            this.L$1 = callbackListenerForwarder2;
            this.label = 2;
            obj = InternalUtilsKt.toTwilioException(th2, errorReason, this);
            if (obj != coroutine_suspended) {
                r5 = r1;
                callbackListenerForwarder = callbackListenerForwarder2;
                TwilioException twilioException2 = (TwilioException) obj;
                TwilioLoggerKt.getLogger(r5).e("Error downloadJsonMedia", twilioException2);
                callbackListenerForwarder.onError(twilioException2.getErrorInfo());
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        this.$listenerForwarder.onSuccess((ContentData) obj2);
        return Unit.INSTANCE;
    }
}
