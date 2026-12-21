package com.urbanairship.automation.engine;

import com.urbanairship.analytics.Analytics;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.automation.AutomationAppState;
import com.urbanairship.automation.AutomationDelay;
import com.urbanairship.automation.ExecutionWindow;
import com.urbanairship.automation.ExecutionWindowProcessor;
import com.urbanairship.util.Clock;
import com.urbanairship.util.TaskSleeper;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0015\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Lcom/urbanairship/automation/engine/AutomationDelayProcessor;", "Lcom/urbanairship/automation/engine/AutomationDelayProcessorInterface;", "analytics", "Lcom/urbanairship/analytics/Analytics;", "activityMonitor", "Lcom/urbanairship/app/ActivityMonitor;", "executionWindowProcessor", "Lcom/urbanairship/automation/ExecutionWindowProcessor;", "clock", "Lcom/urbanairship/util/Clock;", "sleeper", "Lcom/urbanairship/util/TaskSleeper;", "(Lcom/urbanairship/analytics/Analytics;Lcom/urbanairship/app/ActivityMonitor;Lcom/urbanairship/automation/ExecutionWindowProcessor;Lcom/urbanairship/util/Clock;Lcom/urbanairship/util/TaskSleeper;)V", "areConditionsMet", "", "delay", "Lcom/urbanairship/automation/AutomationDelay;", "isAppStateMatch", "isDisplayWindowMatch", "isRegionMatch", "isScreenMatch", "preprocess", "", "triggerDate", "", "(Lcom/urbanairship/automation/AutomationDelay;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "process", "remainingDelay", "Lkotlin/time/Duration;", "remainingDelay-3nIYWDw", "(Lcom/urbanairship/automation/AutomationDelay;J)J", "Companion", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AutomationDelayProcessor implements AutomationDelayProcessorInterface {
    private static final long PREPROCESS_DELAY_ALLOWANCE;
    private final ActivityMonitor activityMonitor;
    private final Analytics analytics;
    private final Clock clock;
    private final ExecutionWindowProcessor executionWindowProcessor;
    private final TaskSleeper sleeper;

    public AutomationDelayProcessor(@NotNull Analytics analytics, @NotNull ActivityMonitor activityMonitor, @NotNull ExecutionWindowProcessor executionWindowProcessor, @NotNull Clock clock, @NotNull TaskSleeper sleeper) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(activityMonitor, "activityMonitor");
        Intrinsics.checkNotNullParameter(executionWindowProcessor, "executionWindowProcessor");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sleeper, "sleeper");
        this.analytics = analytics;
        this.activityMonitor = activityMonitor;
        this.executionWindowProcessor = executionWindowProcessor;
        this.clock = clock;
        this.sleeper = sleeper;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AutomationDelayProcessor(Analytics analytics, ActivityMonitor activityMonitor, ExecutionWindowProcessor executionWindowProcessor, Clock DEFAULT_CLOCK, TaskSleeper taskSleeper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            DEFAULT_CLOCK = Clock.DEFAULT_CLOCK;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_CLOCK, "DEFAULT_CLOCK");
        }
        this(analytics, activityMonitor, executionWindowProcessor, DEFAULT_CLOCK, (i & 16) != 0 ? TaskSleeper.INSTANCE.getDefault() : taskSleeper);
    }

    static {
        Duration.Companion companion = Duration.Companion;
        PREPROCESS_DELAY_ALLOWANCE = DurationKt.toDuration(30, DurationUnit.SECONDS);
    }

    @Override // com.urbanairship.automation.engine.AutomationDelayProcessorInterface
    @Nullable
    public Object preprocess(@Nullable AutomationDelay automationDelay, long j, @NotNull Continuation<? super Unit> continuation) {
        if (automationDelay == null) {
            return Unit.INSTANCE;
        }
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(automationDelay, j, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$preprocess$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ AutomationDelay $delay;
        final /* synthetic */ long $triggerDate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AutomationDelay automationDelay, long j, Continuation continuation) {
            super(2, continuation);
            this.$delay = automationDelay;
            this.$triggerDate = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AutomationDelayProcessor.this.new AnonymousClass2(this.$delay, this.$triggerDate, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                CoroutineScopeKt.ensureActive(coroutineScope);
                long j = Duration.minus-LRDsOJo(AutomationDelayProcessor.this.m95remainingDelay3nIYWDw(this.$delay, this.$triggerDate), AutomationDelayProcessor.PREPROCESS_DELAY_ALLOWANCE);
                if (Duration.isPositive-impl(j)) {
                    TaskSleeper taskSleeper = AutomationDelayProcessor.this.sleeper;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (taskSleeper.m255sleepVtjQ1oo(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            CoroutineScopeKt.ensureActive(coroutineScope);
            ExecutionWindow executionWindow = this.$delay.getExecutionWindow();
            if (executionWindow != null) {
                ExecutionWindowProcessor executionWindowProcessor = AutomationDelayProcessor.this.executionWindowProcessor;
                this.L$0 = null;
                this.label = 2;
                if (executionWindowProcessor.process(executionWindow, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2, reason: invalid class name and case insensitive filesystem */
    static final class C05242 extends SuspendLambda implements Function2 {
        final /* synthetic */ AutomationDelay $delay;
        final /* synthetic */ long $triggerDate;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AutomationDelayProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05242(AutomationDelay automationDelay, AutomationDelayProcessor automationDelayProcessor, long j, Continuation continuation) {
            super(2, continuation);
            this.$delay = automationDelay;
            this.this$0 = automationDelayProcessor;
            this.$triggerDate = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05242 c05242 = new C05242(this.$delay, this.this$0, this.$triggerDate, continuation);
            c05242.L$0 = obj;
            return c05242;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C05242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0074  */
        /* JADX WARN: Code duplicated, block: B:29:0x0097  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00dd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:41:0x0107 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x0113  */
        /* JADX WARN: Code duplicated, block: B:46:0x012a A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e9 -> B:42:0x0108). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0105 -> B:42:0x0108). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Flow<Set<? extends String>> flow;
            Flow<String> flow2;
            Flow<Boolean> flow3;
            ExecutionWindowProcessor executionWindowProcessor;
            ExecutionWindow executionWindow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = (CoroutineScope) this.L$0;
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    AutomationDelay automationDelay = this.$delay;
                    if (automationDelay == null) {
                        return Unit.INSTANCE;
                    }
                    long jM95remainingDelay3nIYWDw = this.this$0.m95remainingDelay3nIYWDw(automationDelay, this.$triggerDate);
                    if (Duration.isPositive-impl(jM95remainingDelay3nIYWDw)) {
                        TaskSleeper taskSleeper = this.this$0.sleeper;
                        this.L$0 = coroutineScope;
                        this.label = 1;
                        if (taskSleeper.m255sleepVtjQ1oo(jM95remainingDelay3nIYWDw, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope) || this.this$0.areConditionsMet(this.$delay)) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = coroutineScope;
                    this.label = 2;
                    if (YieldKt.yield(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isAppStateMatch(this.$delay)) {
                        final StateFlow<Boolean> foregroundState = this.this$0.activityMonitor.getForegroundState();
                        final AutomationDelay automationDelay2 = this.$delay;
                        flow3 = new Flow<Boolean>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n91#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        if (((Boolean) obj).booleanValue() == (this.$delay$inlined.getAppState() == AutomationAppState.FOREGROUND)) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = foregroundState.collect(new AnonymousClass2(flowCollector, automationDelay2), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 3;
                        if (FlowKt.first(flow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isScreenMatch(this.$delay)) {
                        final StateFlow screenState = this.this$0.analytics.getScreenState();
                        final AutomationDelay automationDelay3 = this.$delay;
                        flow2 = new Flow<String>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n99#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        String str = (String) obj;
                                        List<String> screens$urbanairship_automation_release = this.$delay$inlined.getScreens$urbanairship_automation_release();
                                        if (screens$urbanairship_automation_release != null ? CollectionsKt.contains(screens$urbanairship_automation_release, str) : true) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = screenState.collect(new AnonymousClass2(flowCollector, automationDelay3), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 4;
                        if (FlowKt.first(flow2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isRegionMatch(this.$delay)) {
                        final StateFlow regionState = this.this$0.analytics.getRegionState();
                        final AutomationDelay automationDelay4 = this.$delay;
                        flow = new Flow<Set<? extends String>>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n107#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        if (CollectionsKt.contains((Set) obj, this.$delay$inlined.getRegionId())) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = regionState.collect(new AnonymousClass2(flowCollector, automationDelay4), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 5;
                        if (FlowKt.first(flow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (this.$delay.getExecutionWindow() != null) {
                        executionWindowProcessor = this.this$0.executionWindowProcessor;
                        executionWindow = this.$delay.getExecutionWindow();
                        this.L$0 = coroutineScope;
                        this.label = 6;
                        if (executionWindowProcessor.process(executionWindow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                    }
                    return Unit.INSTANCE;
                case 1:
                case 6:
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 2:
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isAppStateMatch(this.$delay)) {
                        final Flow foregroundState2 = this.this$0.activityMonitor.getForegroundState();
                        final AutomationDelay automationDelay5 = this.$delay;
                        flow3 = new Flow<Boolean>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n91#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$1$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        if (((Boolean) obj).booleanValue() == (this.$delay$inlined.getAppState() == AutomationAppState.FOREGROUND)) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = foregroundState2.collect(new AnonymousClass2(flowCollector, automationDelay5), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 3;
                        if (FlowKt.first(flow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isScreenMatch(this.$delay)) {
                        final Flow screenState2 = this.this$0.analytics.getScreenState();
                        final AutomationDelay automationDelay6 = this.$delay;
                        flow2 = new Flow<String>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n99#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        String str = (String) obj;
                                        List<String> screens$urbanairship_automation_release = this.$delay$inlined.getScreens$urbanairship_automation_release();
                                        if (screens$urbanairship_automation_release != null ? CollectionsKt.contains(screens$urbanairship_automation_release, str) : true) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = screenState2.collect(new AnonymousClass2(flowCollector, automationDelay6), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 4;
                        if (FlowKt.first(flow2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isRegionMatch(this.$delay)) {
                        final Flow regionState2 = this.this$0.analytics.getRegionState();
                        final AutomationDelay automationDelay7 = this.$delay;
                        flow = new Flow<Set<? extends String>>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n107#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        if (CollectionsKt.contains((Set) obj, this.$delay$inlined.getRegionId())) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = regionState2.collect(new AnonymousClass2(flowCollector, automationDelay7), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 5;
                        if (FlowKt.first(flow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (this.$delay.getExecutionWindow() != null) {
                        executionWindowProcessor = this.this$0.executionWindowProcessor;
                        executionWindow = this.$delay.getExecutionWindow();
                        this.L$0 = coroutineScope;
                        this.label = 6;
                        if (executionWindowProcessor.process(executionWindow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 3:
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isScreenMatch(this.$delay)) {
                        final Flow screenState3 = this.this$0.analytics.getScreenState();
                        final AutomationDelay automationDelay8 = this.$delay;
                        flow2 = new Flow<String>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n99#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$2$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        String str = (String) obj;
                                        List<String> screens$urbanairship_automation_release = this.$delay$inlined.getScreens$urbanairship_automation_release();
                                        if (screens$urbanairship_automation_release != null ? CollectionsKt.contains(screens$urbanairship_automation_release, str) : true) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = screenState3.collect(new AnonymousClass2(flowCollector, automationDelay8), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 4;
                        if (FlowKt.first(flow2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isRegionMatch(this.$delay)) {
                        final Flow regionState3 = this.this$0.analytics.getRegionState();
                        final AutomationDelay automationDelay9 = this.$delay;
                        flow = new Flow<Set<? extends String>>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n107#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        if (CollectionsKt.contains((Set) obj, this.$delay$inlined.getRegionId())) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = regionState3.collect(new AnonymousClass2(flowCollector, automationDelay9), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 5;
                        if (FlowKt.first(flow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (this.$delay.getExecutionWindow() != null) {
                        executionWindowProcessor = this.this$0.executionWindowProcessor;
                        executionWindow = this.$delay.getExecutionWindow();
                        this.L$0 = coroutineScope;
                        this.label = 6;
                        if (executionWindowProcessor.process(executionWindow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 4:
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.isRegionMatch(this.$delay)) {
                        final Flow regionState4 = this.this$0.analytics.getRegionState();
                        final AutomationDelay automationDelay10 = this.$delay;
                        flow = new Flow<Set<? extends String>>() { // from class: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3

                            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AutomationDelayProcessor.kt\ncom/urbanairship/automation/engine/AutomationDelayProcessor$process$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n107#3:220\n*E\n"})
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ AutomationDelay $delay$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.urbanairship.automation.engine.AutomationDelayProcessor$process$2$invokeSuspend$$inlined$filter$3$2", f = "AutomationDelayProcessor.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        this.result = obj;
                                        this.label |= IntCompanionObject.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, AutomationDelay automationDelay) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$delay$inlined = automationDelay;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Nullable
                                public final Object emit(Object obj, @NotNull Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        if (CollectionsKt.contains((Set) obj, this.$delay$inlined.getRegionId())) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                                Object objCollect = regionState4.collect(new AnonymousClass2(flowCollector, automationDelay10), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = coroutineScope;
                        this.label = 5;
                        if (FlowKt.first(flow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (this.$delay.getExecutionWindow() != null) {
                        executionWindowProcessor = this.this$0.executionWindowProcessor;
                        executionWindow = this.$delay.getExecutionWindow();
                        this.L$0 = coroutineScope;
                        this.label = 6;
                        if (executionWindowProcessor.process(executionWindow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 5:
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (this.$delay.getExecutionWindow() != null) {
                        executionWindowProcessor = this.this$0.executionWindowProcessor;
                        executionWindow = this.$delay.getExecutionWindow();
                        this.L$0 = coroutineScope;
                        this.label = 6;
                        if (executionWindowProcessor.process(executionWindow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        break;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationDelayProcessorInterface
    @Nullable
    public Object process(@Nullable AutomationDelay automationDelay, long j, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new C05242(automationDelay, this, j, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.urbanairship.automation.engine.AutomationDelayProcessorInterface
    public boolean areConditionsMet(@Nullable AutomationDelay delay) {
        if (delay == null) {
            return true;
        }
        return isAppStateMatch(delay) && isScreenMatch(delay) && isRegionMatch(delay) && isDisplayWindowMatch(delay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAppStateMatch(AutomationDelay delay) {
        if (delay.getAppState() == null) {
            return true;
        }
        return (delay.getAppState() == AutomationAppState.FOREGROUND) == ((Boolean) this.activityMonitor.getForegroundState().getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isScreenMatch(AutomationDelay delay) {
        List<String> screens$urbanairship_automation_release = delay.getScreens$urbanairship_automation_release();
        if (screens$urbanairship_automation_release == null || screens$urbanairship_automation_release.isEmpty()) {
            return true;
        }
        return CollectionsKt.contains(delay.getScreens$urbanairship_automation_release(), this.analytics.getScreenState().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRegionMatch(AutomationDelay delay) {
        String regionId = delay.getRegionId();
        if (regionId == null || regionId.length() == 0) {
            return true;
        }
        return ((Set) this.analytics.getRegionState().getValue()).contains(delay.getRegionId());
    }

    private final boolean isDisplayWindowMatch(AutomationDelay delay) {
        ExecutionWindow executionWindow = delay.getExecutionWindow();
        if (executionWindow == null) {
            return true;
        }
        return this.executionWindowProcessor.isActive(executionWindow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: remainingDelay-3nIYWDw, reason: not valid java name */
    public final long m95remainingDelay3nIYWDw(AutomationDelay delay, long triggerDate) {
        Long seconds = delay.getSeconds();
        if (seconds == null) {
            Duration.Companion companion = Duration.Companion;
            return DurationKt.toDuration(0, DurationUnit.SECONDS);
        }
        long jLongValue = seconds.longValue() - TimeUnit.MILLISECONDS.toSeconds(this.clock.currentTimeMillis() - triggerDate);
        Duration.Companion companion2 = Duration.Companion;
        return DurationKt.toDuration(Math.max(0L, jLongValue), DurationUnit.SECONDS);
    }
}
