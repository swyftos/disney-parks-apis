package com.twilio.twilsock.commands;

import com.newrelic.agent.android.util.Constants;
import com.twilio.twilsock.client.Twilsock;
import com.twilio.twilsock.util.HttpResponse;
import com.twilio.twilsock.util.MultiMap;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.RetrierConfig;
import com.twilio.util.RetrierKt;
import com.twilio.util.Timer;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import io.ktor.http.HttpStatusCode;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: BaseCommand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\"B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0013\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u001bH¤@¢\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010\u001dJ\u0006\u0010!\u001a\u00020\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"Lcom/twilio/twilsock/commands/BaseCommand;", "T", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "config", "Lcom/twilio/twilsock/commands/CommandsConfig;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/twilio/twilsock/commands/CommandsConfig;)V", "deferredResult", "Lkotlinx/coroutines/CompletableDeferred;", "<set-?>", "", "isCancelled", "()Z", "isExecuted", "job", "Lkotlinx/coroutines/Job;", "timer", "Lcom/twilio/util/Timer;", "awaitResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "execute", "twilsock", "Lcom/twilio/twilsock/client/Twilsock;", "makeRequest", "(Lcom/twilio/twilsock/client/Twilsock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRetrierAttempt", "Lkotlin/Result;", "onRetrierAttempt-gIAlu-s", "startTimer", "Companion", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCommand.kt\ncom/twilio/twilsock/commands/BaseCommand\n+ 2 TwilioLogger.kt\ncom/twilio/util/TwilioLogger\n+ 3 Timer.kt\ncom/twilio/util/Timer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n*L\n1#1,159:1\n105#2,5:160\n24#3,7:165\n1#4:172\n49#5:173\n*S KotlinDebug\n*F\n+ 1 BaseCommand.kt\ncom/twilio/twilsock/commands/BaseCommand\n*L\n62#1:160,5\n63#1:165,7\n107#1:173\n*E\n"})
public abstract class BaseCommand<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CommandsConfig config;
    private final CoroutineScope coroutineScope;
    private final CompletableDeferred<T> deferredResult;
    private boolean isCancelled;
    private boolean isExecuted;
    private Job job;
    private final Timer timer;

    /* JADX INFO: compiled from: BaseCommand.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorReason.values().length];
            try {
                iArr[ErrorReason.CannotParse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorReason.CommandPermanentError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    protected static final MultiMap<String, String> generateHeaders() {
        return INSTANCE.generateHeaders();
    }

    @JvmStatic
    protected static final MultiMap<String, String> putRevision(MultiMap<String, String> multiMap, String str) {
        return INSTANCE.putRevision(multiMap, str);
    }

    @JvmStatic
    /* JADX INFO: renamed from: putTtl-HG0u8IE, reason: not valid java name */
    protected static final void m2336putTtlHG0u8IE(JsonObjectBuilder jsonObjectBuilder, long j) {
        INSTANCE.m2337putTtlHG0u8IE(jsonObjectBuilder, j);
    }

    protected abstract Object makeRequest(Twilsock twilsock, Continuation<? super T> continuation);

    public BaseCommand(CoroutineScope coroutineScope, CommandsConfig commandsConfig) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(commandsConfig, "config");
        this.coroutineScope = coroutineScope;
        this.config = commandsConfig;
        this.timer = new Timer(coroutineScope);
        this.deferredResult = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: isCancelled, reason: from getter */
    public final boolean getIsCancelled() {
        return this.isCancelled;
    }

    public final void startTimer() {
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isDebugEnabled()) {
            logger.d("startTimer commandTimeout: " + ((Object) Duration.toString-impl(this.config.m2343getCommandTimeoutUwyO8pc())), (Throwable) null);
        }
        Timer timer = this.timer;
        long jM2343getCommandTimeoutUwyO8pc = this.config.m2343getCommandTimeoutUwyO8pc();
        timer.cancel();
        timer.setJob(BuildersKt.launch$default(timer.getScope(), (CoroutineContext) null, (CoroutineStart) null, new BaseCommand$startTimer$$inlined$scheduleVtjQ1oo$1(jM2343getCommandTimeoutUwyO8pc, timer, null, this), 3, (Object) null));
    }

    public final void execute(Twilsock twilsock) {
        Intrinsics.checkNotNullParameter(twilsock, "twilsock");
        if (this.isExecuted) {
            throw new IllegalStateException("Check failed.");
        }
        this.isExecuted = true;
        if (this.isCancelled) {
            return;
        }
        this.job = BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this, twilsock, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.commands.BaseCommand$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseCommand.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.commands.BaseCommand$execute$1", f = "BaseCommand.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCommand.kt\ncom/twilio/twilsock/commands/BaseCommand$execute$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Twilsock $twilsock;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseCommand<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseCommand<T> baseCommand, Twilsock twilsock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = baseCommand;
            this.$twilsock = twilsock;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$twilsock, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseCommand<T> baseCommand = this.this$0;
                    Twilsock twilsock = this.$twilsock;
                    Result.Companion companion = Result.Companion;
                    RetrierConfig retrierConfig = ((BaseCommand) baseCommand).config.getRetrierConfig();
                    BaseCommand$execute$1$1$1 baseCommand$execute$1$1$1 = new BaseCommand$execute$1$1$1(baseCommand, twilsock);
                    this.label = 1;
                    if (RetrierKt.retry(retrierConfig, baseCommand$execute$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            BaseCommand<T> baseCommand2 = this.this$0;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                ((BaseCommand) baseCommand2).deferredResult.completeExceptionally(th2);
            }
            ((BaseCommand) this.this$0).timer.cancel();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static final <T> Object invokeSuspend$retrierAttempt(BaseCommand<T> baseCommand, Twilsock twilsock, Continuation<? super Result<Unit>> continuation) throws Throwable {
            BaseCommand$execute$1$retrierAttempt$1 baseCommand$execute$1$retrierAttempt$1;
            if (continuation instanceof BaseCommand$execute$1$retrierAttempt$1) {
                baseCommand$execute$1$retrierAttempt$1 = (BaseCommand$execute$1$retrierAttempt$1) continuation;
                int i = baseCommand$execute$1$retrierAttempt$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    baseCommand$execute$1$retrierAttempt$1.label = i - Integer.MIN_VALUE;
                } else {
                    baseCommand$execute$1$retrierAttempt$1 = new BaseCommand$execute$1$retrierAttempt$1(continuation);
                }
            } else {
                baseCommand$execute$1$retrierAttempt$1 = new BaseCommand$execute$1$retrierAttempt$1(continuation);
            }
            Object obj = baseCommand$execute$1$retrierAttempt$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = baseCommand$execute$1$retrierAttempt$1.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return ((Result) obj).unbox-impl();
            }
            ResultKt.throwOnFailure(obj);
            baseCommand$execute$1$retrierAttempt$1.label = 1;
            Object objM2335onRetrierAttemptgIAlus = baseCommand.m2335onRetrierAttemptgIAlus(twilsock, baseCommand$execute$1$retrierAttempt$1);
            return objM2335onRetrierAttemptgIAlus == coroutine_suspended ? coroutine_suspended : objM2335onRetrierAttemptgIAlus;
        }
    }

    public final Object awaitResult(Continuation<? super T> continuation) {
        return this.deferredResult.await(continuation);
    }

    public static /* synthetic */ void cancel$default(BaseCommand baseCommand, ErrorInfo errorInfo, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if ((i & 1) != 0) {
            errorInfo = new ErrorInfo(ErrorReason.Cancelled, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null);
        }
        baseCommand.cancel(errorInfo);
    }

    public final void cancel(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        this.isCancelled = true;
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timer.cancel();
        this.deferredResult.completeExceptionally(new TwilioException(errorInfo, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: onRetrierAttempt-gIAlu-s, reason: not valid java name */
    public final Object m2335onRetrierAttemptgIAlus(Twilsock twilsock, Continuation<? super Result<Unit>> continuation) throws Throwable {
        BaseCommand$onRetrierAttempt$1 baseCommand$onRetrierAttempt$1;
        Object obj;
        Throwable th;
        int i;
        if (continuation instanceof BaseCommand$onRetrierAttempt$1) {
            baseCommand$onRetrierAttempt$1 = (BaseCommand$onRetrierAttempt$1) continuation;
            int i2 = baseCommand$onRetrierAttempt$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                baseCommand$onRetrierAttempt$1.label = i2 - Integer.MIN_VALUE;
            } else {
                baseCommand$onRetrierAttempt$1 = new BaseCommand$onRetrierAttempt$1(this, continuation);
            }
        } else {
            baseCommand$onRetrierAttempt$1 = new BaseCommand$onRetrierAttempt$1(this, continuation);
        }
        Object objMakeRequest = baseCommand$onRetrierAttempt$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = baseCommand$onRetrierAttempt$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objMakeRequest);
                Result.Companion companion = Result.Companion;
                baseCommand$onRetrierAttempt$1.L$0 = this;
                baseCommand$onRetrierAttempt$1.label = 1;
                objMakeRequest = makeRequest(twilsock, baseCommand$onRetrierAttempt$1);
                if (objMakeRequest == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                this = (BaseCommand) baseCommand$onRetrierAttempt$1.L$0;
                ResultKt.throwOnFailure(objMakeRequest);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) baseCommand$onRetrierAttempt$1.L$0;
                ResultKt.throwOnFailure(objMakeRequest);
            }
            i = WhenMappings.$EnumSwitchMapping$0[((TwilioException) objMakeRequest).getErrorInfo().getReason().ordinal()];
            if (i != 1 || i == 2) {
                throw th;
            }
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
            obj = Result.constructor-impl(objMakeRequest);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            ErrorReason errorReason = ErrorReason.Unknown;
            baseCommand$onRetrierAttempt$1.L$0 = th3;
            baseCommand$onRetrierAttempt$1.label = 2;
            Object twilioException = InternalUtilsKt.toTwilioException(th3, errorReason, baseCommand$onRetrierAttempt$1);
            if (twilioException != coroutine_suspended) {
                objMakeRequest = twilioException;
                th = th3;
                i = WhenMappings.$EnumSwitchMapping$0[((TwilioException) objMakeRequest).getErrorInfo().getReason().ordinal()];
                if (i != 1) {
                    throw th;
                }
                throw th;
            }
            return coroutine_suspended;
        }
        this.deferredResult.complete(obj);
        return Result.constructor-impl(Unit.INSTANCE);
    }

    /* JADX INFO: compiled from: BaseCommand.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0005J\u0014\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0004J\u001a\u0010\u000b\u001a\u0002H\f\"\u0006\b\u0001\u0010\f\u0018\u0001*\u00020\bH\u0085H¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u0005H\u0005J\u001e\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0005ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Lcom/twilio/twilsock/commands/BaseCommand$Companion;", "", "()V", "generateHeaders", "Lcom/twilio/twilsock/util/MultiMap;", "", "parseError", "Lcom/twilio/util/ErrorInfo;", "Lcom/twilio/twilsock/util/HttpResponse;", "reason", "Lcom/twilio/util/ErrorReason;", "parseResponse", "T", "(Lcom/twilio/twilsock/util/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putRevision", "revision", "putTtl", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "ttl", "Lkotlin/time/Duration;", "putTtl-HG0u8IE", "(Lkotlinx/serialization/json/JsonObjectBuilder;J)V", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCommand.kt\ncom/twilio/twilsock/commands/BaseCommand$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n*L\n1#1,159:1\n1#2:160\n96#3:161\n96#3:170\n103#4,8:162\n*S KotlinDebug\n*F\n+ 1 BaseCommand.kt\ncom/twilio/twilsock/commands/BaseCommand$Companion\n*L\n141#1:161\n153#1:170\n141#1:162,8\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        protected final MultiMap<String, String> generateHeaders() {
            MultiMap<String, String> multiMap = new MultiMap<>();
            multiMap.set("Twilio-Request-Id", InternalUtilsKt.generateSID("RQ"));
            multiMap.set(Constants.Network.CONTENT_TYPE_HEADER, "application/json; charset=utf-8");
            return multiMap;
        }

        @JvmStatic
        /* JADX INFO: renamed from: putTtl-HG0u8IE, reason: not valid java name */
        protected final void m2337putTtlHG0u8IE(JsonObjectBuilder jsonObjectBuilder, long j) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$putTtl");
            JsonElementBuildersKt.put(jsonObjectBuilder, "ttl", Long.valueOf(!Duration.equals-impl0(j, Duration.Companion.getINFINITE-UwyO8pc()) ? Duration.getInWholeSeconds-impl(j) : 0L));
        }

        @JvmStatic
        protected final MultiMap<String, String> putRevision(MultiMap<String, String> multiMap, String str) {
            Intrinsics.checkNotNullParameter(multiMap, "<this>");
            Intrinsics.checkNotNullParameter(str, "revision");
            multiMap.set("If-Match", str);
            return multiMap;
        }

        @JvmStatic
        protected final /* synthetic */ <T> Object parseResponse(HttpResponse httpResponse, Continuation<? super T> continuation) throws Throwable {
            Object obj;
            HttpStatusCode.Companion companion = HttpStatusCode.Companion;
            HttpStatusCode httpStatusCodeFromValue = companion.fromValue(httpResponse.getStatusCode());
            if (Intrinsics.areEqual(httpStatusCodeFromValue, companion.getOK()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion.getCreated()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion.getNoContent())) {
                Intrinsics.reifiedOperationMarker(4, "T");
                if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Object.class), Reflection.getOrCreateKotlinClass(Unit.class))) {
                    Unit unit = Unit.INSTANCE;
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return unit;
                }
                try {
                    Result.Companion companion2 = Result.Companion;
                    Json json = InternalUtilsKt.getJson();
                    String payload = httpResponse.getPayload();
                    SerializersModule serializersModule = json.getSerializersModule();
                    Intrinsics.reifiedOperationMarker(6, "T");
                    MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                    obj = Result.constructor-impl(json.decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), payload));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                ErrorReason errorReason = ErrorReason.CannotParse;
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 == null) {
                    return obj;
                }
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                Object twilioException = InternalUtilsKt.toTwilioException(th2, errorReason, null);
                InlineMarker.mark(1);
                Unit unit2 = Unit.INSTANCE;
                throw ((Throwable) twilioException);
            }
            if (Intrinsics.areEqual(httpStatusCodeFromValue, companion.getServiceUnavailable()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion.getGatewayTimeout()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion.getBadGateway()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion.getTooManyRequests())) {
                throw new TwilioException(parseError(httpResponse, ErrorReason.CommandRecoverableError), null, 2, null);
            }
            throw new TwilioException(parseError(httpResponse, ErrorReason.CommandPermanentError), null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final ErrorInfo parseError(HttpResponse httpResponse, ErrorReason errorReason) {
            Object errorInfo;
            Intrinsics.checkNotNullParameter(httpResponse, "<this>");
            Intrinsics.checkNotNullParameter(errorReason, "reason");
            try {
                Result.Companion companion = Result.Companion;
                Json json = InternalUtilsKt.getJson();
                String payload = httpResponse.getPayload();
                json.getSerializersModule();
                errorInfo = Result.constructor-impl((ErrorInfo) json.decodeFromString(ErrorInfo.INSTANCE.serializer(), payload));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                errorInfo = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(errorInfo) != null) {
                errorInfo = new ErrorInfo((ErrorReason) null, httpResponse.getStatusCode(), 0, httpResponse.getStatus(), (String) null, 21, (DefaultConstructorMarker) null);
            }
            return ErrorInfo.copy$default((ErrorInfo) errorInfo, errorReason, 0, 0, null, null, 30, null);
        }
    }
}
