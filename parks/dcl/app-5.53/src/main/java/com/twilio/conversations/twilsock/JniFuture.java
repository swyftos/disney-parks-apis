package com.twilio.conversations.twilsock;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.twilsock.util.HandledInCppException;
import com.twilio.twilsock.util.HttpResponse;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import com.twilio.voice.EventKeys;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: JniFuture.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J%\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082 R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/twilio/conversations/twilsock/JniFuture;", "T", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "nativeId", "", "deferred", "Lkotlinx/coroutines/Deferred;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;ILkotlinx/coroutines/Deferred;)V", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "getNativeId", "()I", "getDeferred", "()Lkotlinx/coroutines/Deferred;", "cancel", "", "onHandledInCpp", "nativeNotifyCompleted", "isSuccess", "", "result", "", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJniFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JniFuture.kt\ncom/twilio/conversations/twilsock/JniFuture\n+ 2 TwilioLogger.kt\ncom/twilio/util/TwilioLogger\n*L\n1#1,84:1\n105#2,5:85\n105#2,5:90\n105#2,5:95\n*S KotlinDebug\n*F\n+ 1 JniFuture.kt\ncom/twilio/conversations/twilsock/JniFuture\n*L\n23#1:85,5\n65#1:90,5\n78#1:95,5\n*E\n"})
public final class JniFuture<T> {
    private final CoroutineScope coroutineScope;
    private final Deferred<T> deferred;
    private final int nativeId;

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeNotifyCompleted(int nativeId, boolean isSuccess, String result);

    /* JADX WARN: Multi-variable type inference failed */
    public JniFuture(CoroutineScope coroutineScope, int i, Deferred<? extends T> deferred) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(deferred, "deferred");
        this.coroutineScope = coroutineScope;
        this.nativeId = i;
        this.deferred = deferred;
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isDebugEnabled()) {
            logger.d("init: " + i, (Throwable) null);
        }
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this, null), 3, (Object) null);
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final int getNativeId() {
        return this.nativeId;
    }

    public final Deferred<T> getDeferred() {
        return this.deferred;
    }

    /* JADX INFO: renamed from: com.twilio.conversations.twilsock.JniFuture$2, reason: invalid class name */
    /* JADX INFO: compiled from: JniFuture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.twilsock.JniFuture$2", f = "JniFuture.kt", i = {0, 1}, l = {26, 57}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nJniFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JniFuture.kt\ncom/twilio/conversations/twilsock/JniFuture$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TwilioLogger.kt\ncom/twilio/util/TwilioLogger\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 5 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n*L\n1#1,84:1\n1#2:85\n105#3,5:86\n105#3,5:95\n105#3,5:100\n28#4,4:91\n113#5:105\n*S KotlinDebug\n*F\n+ 1 JniFuture.kt\ncom/twilio/conversations/twilsock/JniFuture$2\n*L\n28#1:86,5\n54#1:95,5\n58#1:100,5\n32#1:91,4\n59#1:105\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ JniFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JniFuture<T> jniFuture, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = jniFuture;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x0111  */
        /* JADX WARN: Instruction removed from duplicated block: B:43:0x0111, please report this as an issue */
        public final Object invokeSuspend(Object obj) {
            final Object obj2;
            JniFuture<T> jniFuture;
            CoroutineScope coroutineScope;
            ErrorInfo errorInfo;
            TwilioLogger logger;
            CoroutineScope coroutineScope2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    JniFuture<T> jniFuture2 = this.this$0;
                    Result.Companion companion = Result.Companion;
                    Deferred<T> deferred = jniFuture2.getDeferred();
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jniFuture = (JniFuture) this.L$2;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                errorInfo = ((TwilioException) obj).getErrorInfo();
                logger = TwilioLoggerKt.getLogger(coroutineScope);
                if (logger.isDebugEnabled()) {
                    logger.d("JniFuture onFailure: " + errorInfo, (Throwable) null);
                }
                int nativeId = jniFuture.getNativeId();
                Json.Default r1 = Json.Default;
                r1.getSerializersModule();
                jniFuture.nativeNotifyCompleted(nativeId, false, r1.encodeToString(ErrorInfo.INSTANCE.serializer(), errorInfo));
                return Unit.INSTANCE;
                obj2 = Result.constructor-impl(obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            JniFuture<T> jniFuture3 = this.this$0;
            if (Result.isSuccess-impl(obj2)) {
                TwilioLogger logger2 = TwilioLoggerKt.getLogger(coroutineScope2);
                if (logger2.isDebugEnabled()) {
                    logger2.d("JniFuture onSuccess: " + obj2, (Throwable) null);
                }
                if (obj2 instanceof HttpResponse) {
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    HttpResponse httpResponse = (HttpResponse) obj2;
                    JsonElementBuildersKt.put(jsonObjectBuilder, AnalyticsAttribute.STATUS_CODE_ATTRIBUTE, Boxing.boxInt(httpResponse.getStatusCode()));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "status", httpResponse.getStatus());
                    JsonElementBuildersKt.put(jsonObjectBuilder, EventKeys.PAYLOAD, httpResponse.getPayload());
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "headers", new Function1() { // from class: com.twilio.conversations.twilsock.JniFuture$2$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj3) {
                            return JniFuture.AnonymousClass2.invokeSuspend$lambda$6$lambda$5$lambda$4(obj2, (JsonObjectBuilder) obj3);
                        }
                    });
                    jniFuture3.nativeNotifyCompleted(jniFuture3.getNativeId(), true, jsonObjectBuilder.build().toString());
                } else {
                    JniFuture.nativeNotifyCompleted$default(jniFuture3, jniFuture3.getNativeId(), true, null, 4, null);
                }
            }
            jniFuture = this.this$0;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                if (th2 instanceof HandledInCppException) {
                    TwilioLogger logger3 = TwilioLoggerKt.getLogger(coroutineScope2);
                    if (logger3.isDebugEnabled()) {
                        logger3.d("Request handled successfully on CPP level", (Throwable) null);
                    }
                } else {
                    ErrorReason errorReason = ErrorReason.Unknown;
                    this.L$0 = coroutineScope2;
                    this.L$1 = obj2;
                    this.L$2 = jniFuture;
                    this.label = 2;
                    obj = InternalUtilsKt.toTwilioException(th2, errorReason, this);
                    if (obj != coroutine_suspended) {
                        coroutineScope = coroutineScope2;
                        errorInfo = ((TwilioException) obj).getErrorInfo();
                        logger = TwilioLoggerKt.getLogger(coroutineScope);
                        if (logger.isDebugEnabled()) {
                            logger.d("JniFuture onFailure: " + errorInfo, (Throwable) null);
                        }
                        int nativeId2 = jniFuture.getNativeId();
                        Json.Default r2 = Json.Default;
                        r2.getSerializersModule();
                        jniFuture.nativeNotifyCompleted(nativeId2, false, r2.encodeToString(ErrorInfo.INSTANCE.serializer(), errorInfo));
                    }
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$6$lambda$5$lambda$4(Object obj, JsonObjectBuilder jsonObjectBuilder) {
            HttpResponse httpResponse = (HttpResponse) obj;
            Set<String> set = httpResponse.getHeaders().get("Retry-After");
            if (set == null) {
                set = httpResponse.getHeaders().get("retry-after");
            }
            if (set != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "Retry-After", (String) CollectionsKt.first(set));
            }
            Set<String> set2 = httpResponse.getHeaders().get("Location");
            if (set2 == null) {
                set2 = httpResponse.getHeaders().get("location");
            }
            if (set2 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "Location", (String) CollectionsKt.first(set2));
            }
            return Unit.INSTANCE;
        }
    }

    public final void cancel() {
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isDebugEnabled()) {
            logger.d("cancel: " + this.nativeId, (Throwable) null);
        }
        Job.DefaultImpls.cancel$default(this.deferred, (CancellationException) null, 1, (Object) null);
    }

    public final void onHandledInCpp() {
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isDebugEnabled()) {
            logger.d("onHandledInCpp: " + this.nativeId, (Throwable) null);
        }
        this.deferred.cancel(new HandledInCppException());
    }

    static /* synthetic */ void nativeNotifyCompleted$default(JniFuture jniFuture, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        jniFuture.nativeNotifyCompleted(i, z, str);
    }
}
