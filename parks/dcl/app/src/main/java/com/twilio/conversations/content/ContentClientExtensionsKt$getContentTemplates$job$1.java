package com.twilio.conversations.content;

import com.twilio.conversations.internal.CallbackListenerForwarder;
import com.twilio.util.ErrorReason;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLoggerKt;
import java.util.List;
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

/* JADX INFO: compiled from: ContentClientExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.conversations.content.ContentClientExtensionsKt$getContentTemplates$job$1", f = "ContentClientExtensions.kt", i = {0, 1}, l = {24, 26}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nContentClientExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentClientExtensions.kt\ncom/twilio/conversations/content/ContentClientExtensionsKt$getContentTemplates$job$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
final class ContentClientExtensionsKt$getContentTemplates$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CallbackListenerForwarder<List<ContentTemplate>> $listenerForwarder;
    final /* synthetic */ ContentClient $this_getContentTemplates;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContentClientExtensionsKt$getContentTemplates$job$1(CallbackListenerForwarder<List<ContentTemplate>> callbackListenerForwarder, ContentClient contentClient, Continuation<? super ContentClientExtensionsKt$getContentTemplates$job$1> continuation) {
        super(2, continuation);
        this.$listenerForwarder = callbackListenerForwarder;
        this.$this_getContentTemplates = contentClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContentClientExtensionsKt$getContentTemplates$job$1 contentClientExtensionsKt$getContentTemplates$job$1 = new ContentClientExtensionsKt$getContentTemplates$job$1(this.$listenerForwarder, this.$this_getContentTemplates, continuation);
        contentClientExtensionsKt$getContentTemplates$job$1.L$0 = obj;
        return contentClientExtensionsKt$getContentTemplates$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContentClientExtensionsKt$getContentTemplates$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM7411constructorimpl;
        ?? r1;
        ?? r5;
        CallbackListenerForwarder<List<ContentTemplate>> callbackListenerForwarder;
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
                TwilioLoggerKt.getLogger(r5).e("Error fetching content templates", twilioException);
                callbackListenerForwarder.onError(twilioException.getErrorInfo());
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
            ContentClient contentClient = this.$this_getContentTemplates;
            Result.Companion companion = Result.INSTANCE;
            this.L$0 = coroutineScope3;
            this.label = 1;
            obj = contentClient.getContentTemplates(this);
            r2 = coroutineScope3;
            if (obj == coroutine_suspended) {
            }
            return coroutine_suspended;
            objM7411constructorimpl = Result.m7411constructorimpl((List) obj);
            r1 = r2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            r1 = r2;
        }
        CallbackListenerForwarder<List<ContentTemplate>> callbackListenerForwarder2 = this.$listenerForwarder;
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl != null) {
            ErrorReason errorReason = ErrorReason.ContentTemplatesFetchError;
            this.L$0 = r1;
            this.L$1 = callbackListenerForwarder2;
            this.label = 2;
            obj = InternalUtilsKt.toTwilioException(thM7414exceptionOrNullimpl, errorReason, this);
            if (obj != coroutine_suspended) {
                r5 = r1;
                callbackListenerForwarder = callbackListenerForwarder2;
                TwilioException twilioException2 = (TwilioException) obj;
                TwilioLoggerKt.getLogger(r5).e("Error fetching content templates", twilioException2);
                callbackListenerForwarder.onError(twilioException2.getErrorInfo());
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        this.$listenerForwarder.onSuccess((List) objM7411constructorimpl);
        return Unit.INSTANCE;
    }
}
