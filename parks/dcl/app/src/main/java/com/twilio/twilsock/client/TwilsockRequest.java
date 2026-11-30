package com.twilio.twilsock.client;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.Timer;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import org.jivesoftware.smack.sasl.packet.SaslNonza;

/* JADX INFO: compiled from: TwilsockRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0000\u0018\u00002\u00020\u0001BB\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u001a\u001a\u0002H\u001b\"\b\b\u0000\u0010\u001b*\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0005JB\u0010\"\u001a\u00020\r2\u000e\b\u0006\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0$2\u000e\b\u0006\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0$2\u0014\b\u0006\u0010&\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\r0\tH\u0086\bø\u0001\u0002R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R,\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0012\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0005\b\u009920\u0001¨\u0006("}, d2 = {"Lcom/twilio/twilsock/client/TwilsockRequest;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "message", "Lcom/twilio/twilsock/client/TwilsockMessage;", "timeout", "Lkotlin/time/Duration;", "onFinished", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "request", "", "(Lkotlinx/coroutines/CoroutineScope;Lcom/twilio/twilsock/client/TwilsockMessage;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "deferredResponse", "Lkotlinx/coroutines/CompletableDeferred;", "getMessage", "()Lcom/twilio/twilsock/client/TwilsockMessage;", "getOnFinished", "()Lkotlin/jvm/functions/Function1;", "getTimeout-UwyO8pc", "()J", "J", "timer", "Lcom/twilio/util/Timer;", "awaitResponse", "T", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "complete", SaslNonza.Response.ELEMENT, "onReply", "onSuccess", "Lkotlin/Function0;", "onTimeout", "onFailure", "", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwilsockRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockRequest.kt\ncom/twilio/twilsock/client/TwilsockRequest\n+ 2 Timer.kt\ncom/twilio/util/Timer\n+ 3 TwilioLogger.kt\ncom/twilio/util/TwilioLogger\n*L\n1#1,76:1\n24#2,7:77\n105#3,5:84\n*S KotlinDebug\n*F\n+ 1 TwilsockRequest.kt\ncom/twilio/twilsock/client/TwilsockRequest\n*L\n29#1:77,7\n51#1:84,5\n*E\n"})
public final class TwilsockRequest {
    private final CompletableDeferred<TwilsockMessage> deferredResponse;
    private final TwilsockMessage message;
    private final Function1<TwilsockRequest, Unit> onFinished;
    private final long timeout;
    private final Timer timer;

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockRequest$awaitResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TwilsockRequest.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockRequest", f = "TwilsockRequest.kt", i = {}, l = {58}, m = "awaitResponse", n = {}, s = {})
    static final class C15101<T extends TwilsockMessage> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15101(Continuation<? super C15101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TwilsockRequest.this.awaitResponse(this);
        }
    }

    public /* synthetic */ TwilsockRequest(CoroutineScope coroutineScope, TwilsockMessage twilsockMessage, long j, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, twilsockMessage, j, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TwilsockRequest(CoroutineScope coroutineScope, TwilsockMessage message, long j, Function1<? super TwilsockRequest, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        this.message = message;
        this.timeout = j;
        this.onFinished = onFinished;
        this.deferredResponse = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        Timer timer = new Timer(coroutineScope);
        this.timer = timer;
        timer.cancel();
        timer.setJob(BuildersKt__Builders_commonKt.launch$default(timer.getScope(), null, null, new TwilsockRequest$special$$inlined$scheduleVtjQ1oo$1(j, timer, null, this), 3, null));
    }

    public final TwilsockMessage getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: getTimeout-UwyO8pc, reason: not valid java name and from getter */
    public final long getTimeout() {
        return this.timeout;
    }

    public /* synthetic */ TwilsockRequest(CoroutineScope coroutineScope, TwilsockMessage twilsockMessage, long j, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, twilsockMessage, j, (i & 8) != 0 ? new Function1<TwilsockRequest, Unit>() { // from class: com.twilio.twilsock.client.TwilsockRequest.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TwilsockRequest it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TwilsockRequest twilsockRequest) {
                invoke2(twilsockRequest);
                return Unit.INSTANCE;
            }
        } : function1, null);
    }

    public final Function1<TwilsockRequest, Unit> getOnFinished() {
        return this.onFinished;
    }

    public final void complete(TwilsockMessage response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.deferredResponse.isActive()) {
            this.timer.cancel();
            this.deferredResponse.complete(response);
            this.onFinished.invoke(this);
        }
    }

    public static /* synthetic */ void cancel$default(TwilsockRequest twilsockRequest, ErrorInfo errorInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            errorInfo = new ErrorInfo(ErrorReason.Cancelled, 0, 0, "TwilsockRequest has been cancelled", (String) null, 22, (DefaultConstructorMarker) null);
        }
        twilsockRequest.cancel(errorInfo);
    }

    public final void cancel(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        if (this.deferredResponse.isActive()) {
            TwilioLogger logger = TwilioLoggerKt.getLogger(this);
            if (logger.isDebugEnabled()) {
                logger.d("cancel[" + this.message.getRequestId() + "] " + errorInfo, (Throwable) null);
            }
            this.timer.cancel();
            this.deferredResponse.completeExceptionally(new TwilioException(errorInfo, null, 2, null));
            this.onFinished.invoke(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T extends TwilsockMessage> Object awaitResponse(Continuation<? super T> continuation) {
        C15101 c15101;
        if (continuation instanceof C15101) {
            c15101 = (C15101) continuation;
            int i = c15101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c15101.label = i - Integer.MIN_VALUE;
            } else {
                c15101 = new C15101(continuation);
            }
        } else {
            c15101 = new C15101(continuation);
        }
        Object objAwait = c15101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c15101.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            CompletableDeferred<TwilsockMessage> completableDeferred = this.deferredResponse;
            c15101.label = 1;
            objAwait = completableDeferred.await(c15101);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        Intrinsics.checkNotNull(objAwait, "null cannot be cast to non-null type T of com.twilio.twilsock.client.TwilsockRequest.awaitResponse");
        return (TwilsockMessage) objAwait;
    }

    public static /* synthetic */ void onReply$default(TwilsockRequest twilsockRequest, Function0 onSuccess, Function0 onTimeout, Function1 onFailure, int i, Object obj) {
        if ((i & 1) != 0) {
            onSuccess = new Function0<Unit>() { // from class: com.twilio.twilsock.client.TwilsockRequest.onReply.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            onTimeout = new Function0<Unit>() { // from class: com.twilio.twilsock.client.TwilsockRequest.onReply.2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            onFailure = new Function1<Throwable, Unit>() { // from class: com.twilio.twilsock.client.TwilsockRequest.onReply.3
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        twilsockRequest.deferredResponse.invokeOnCompletion(new AnonymousClass4(onSuccess, onTimeout, onFailure));
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockRequest$onReply$4, reason: invalid class name */
    /* JADX INFO: compiled from: TwilsockRequest.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", HexAttribute.HEX_ATTR_CAUSE, "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTwilsockRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockRequest.kt\ncom/twilio/twilsock/client/TwilsockRequest$onReply$4\n*L\n1#1,76:1\n*E\n"})
    public static final class AnonymousClass4 extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ Function1<Throwable, Unit> $onFailure;
        final /* synthetic */ Function0<Unit> $onSuccess;
        final /* synthetic */ Function0<Unit> $onTimeout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(Function0<Unit> function0, Function0<Unit> function1, Function1<? super Throwable, Unit> function2) {
            super(1);
            this.$onSuccess = function0;
            this.$onTimeout = function1;
            this.$onFailure = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            if (th == null) {
                this.$onSuccess.invoke();
            } else if ((th instanceof TwilioException) && ((TwilioException) th).getErrorInfo().getReason() == ErrorReason.Timeout) {
                this.$onTimeout.invoke();
            } else {
                this.$onFailure.invoke(th);
            }
        }
    }

    public final void onReply(Function0<Unit> onSuccess, Function0<Unit> onTimeout, Function1<? super Throwable, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.deferredResponse.invokeOnCompletion(new AnonymousClass4(onSuccess, onTimeout, onFailure));
    }
}
