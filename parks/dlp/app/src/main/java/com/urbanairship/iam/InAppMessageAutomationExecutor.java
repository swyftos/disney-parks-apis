package com.urbanairship.iam;

import android.content.Context;
import com.urbanairship.AirshipDispatchers;
import com.urbanairship.UALog;
import com.urbanairship.actions.ActionRunRequestExtender;
import com.urbanairship.actions.ActionRunnerKt;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.engine.AutomationExecutorDelegate;
import com.urbanairship.automation.engine.InterruptedBehavior;
import com.urbanairship.automation.engine.PreparedScheduleInfo;
import com.urbanairship.automation.engine.ScheduleExecuteResult;
import com.urbanairship.automation.engine.ScheduleReadyResult;
import com.urbanairship.automation.utils.ScheduleConditionsChangedNotifier;
import com.urbanairship.experiment.ExperimentResult;
import com.urbanairship.iam.actions.InAppActionRunner;
import com.urbanairship.iam.adapter.DisplayAdapter;
import com.urbanairship.iam.adapter.DisplayResult;
import com.urbanairship.iam.analytics.InAppMessageAnalyticsFactory;
import com.urbanairship.iam.analytics.InAppMessageAnalyticsInterface;
import com.urbanairship.iam.analytics.events.InAppResolutionEvent;
import com.urbanairship.iam.assets.AssetCacheManager;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import expo.modules.interfaces.permissions.PermissionsResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0006\u0010$\u001a\u00020%R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/urbanairship/iam/InAppMessageAutomationExecutor;", "Lcom/urbanairship/automation/engine/AutomationExecutorDelegate;", "Lcom/urbanairship/iam/PreparedInAppMessageData;", "context", "Landroid/content/Context;", "assetManager", "Lcom/urbanairship/iam/assets/AssetCacheManager;", "analyticsFactory", "Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsFactory;", "scheduleConditionsChangedNotifier", "Lcom/urbanairship/automation/utils/ScheduleConditionsChangedNotifier;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Landroid/content/Context;Lcom/urbanairship/iam/assets/AssetCacheManager;Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsFactory;Lcom/urbanairship/automation/utils/ScheduleConditionsChangedNotifier;Lkotlinx/coroutines/CoroutineDispatcher;)V", "value", "Lcom/urbanairship/iam/InAppMessageDisplayDelegate;", "displayDelegate", "getDisplayDelegate", "()Lcom/urbanairship/iam/InAppMessageDisplayDelegate;", "setDisplayDelegate", "(Lcom/urbanairship/iam/InAppMessageDisplayDelegate;)V", PermissionsResponse.SCOPE_KEY, "Lkotlinx/coroutines/CoroutineScope;", "execute", "Lcom/urbanairship/automation/engine/ScheduleExecuteResult;", "data", "preparedScheduleInfo", "Lcom/urbanairship/automation/engine/PreparedScheduleInfo;", "(Lcom/urbanairship/iam/PreparedInAppMessageData;Lcom/urbanairship/automation/engine/PreparedScheduleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interrupted", "Lcom/urbanairship/automation/engine/InterruptedBehavior;", "schedule", "Lcom/urbanairship/automation/AutomationSchedule;", "(Lcom/urbanairship/automation/AutomationSchedule;Lcom/urbanairship/automation/engine/PreparedScheduleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReady", "Lcom/urbanairship/automation/engine/ScheduleReadyResult;", "notifyDisplayConditionsChanged", "", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInAppMessageAutomationExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMessageAutomationExecutor.kt\ncom/urbanairship/iam/InAppMessageAutomationExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
public final class InAppMessageAutomationExecutor implements AutomationExecutorDelegate<PreparedInAppMessageData> {
    private final InAppMessageAnalyticsFactory analyticsFactory;
    private final AssetCacheManager assetManager;
    private final Context context;
    private InAppMessageDisplayDelegate displayDelegate;
    private final ScheduleConditionsChangedNotifier scheduleConditionsChangedNotifier;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.urbanairship.iam.InAppMessageAutomationExecutor$interrupted$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InAppMessageAutomationExecutor.this.interrupted(null, null, this);
        }
    }

    public InAppMessageAutomationExecutor(@NotNull Context context, @NotNull AssetCacheManager assetManager, @NotNull InAppMessageAnalyticsFactory analyticsFactory, @NotNull ScheduleConditionsChangedNotifier scheduleConditionsChangedNotifier, @NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
        Intrinsics.checkNotNullParameter(scheduleConditionsChangedNotifier, "scheduleConditionsChangedNotifier");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.context = context;
        this.assetManager = assetManager;
        this.analyticsFactory = analyticsFactory;
        this.scheduleConditionsChangedNotifier = scheduleConditionsChangedNotifier;
        this.scope = CoroutineScopeKt.CoroutineScope(dispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public /* bridge */ /* synthetic */ Object execute(Object obj, PreparedScheduleInfo preparedScheduleInfo, Continuation continuation) {
        return execute((PreparedInAppMessageData) obj, preparedScheduleInfo, (Continuation<? super ScheduleExecuteResult>) continuation);
    }

    public /* synthetic */ InAppMessageAutomationExecutor(Context context, AssetCacheManager assetCacheManager, InAppMessageAnalyticsFactory inAppMessageAnalyticsFactory, ScheduleConditionsChangedNotifier scheduleConditionsChangedNotifier, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, assetCacheManager, inAppMessageAnalyticsFactory, scheduleConditionsChangedNotifier, (i & 16) != 0 ? AirshipDispatchers.INSTANCE.getIO() : coroutineDispatcher);
    }

    @Nullable
    public final InAppMessageDisplayDelegate getDisplayDelegate() {
        InAppMessageDisplayDelegate inAppMessageDisplayDelegate;
        synchronized (this) {
            inAppMessageDisplayDelegate = this.displayDelegate;
        }
        return inAppMessageDisplayDelegate;
    }

    public final void setDisplayDelegate(@Nullable InAppMessageDisplayDelegate inAppMessageDisplayDelegate) {
        synchronized (this) {
            this.displayDelegate = inAppMessageDisplayDelegate;
            Unit unit = Unit.INSTANCE;
        }
    }

    @NotNull
    public ScheduleReadyResult isReady(@NotNull PreparedInAppMessageData data, @NotNull final PreparedScheduleInfo preparedScheduleInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(preparedScheduleInfo, "preparedScheduleInfo");
        if (!((Boolean) data.getDisplayAdapter().isReady().getValue()).booleanValue()) {
            UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.iam.InAppMessageAutomationExecutor.isReady.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Schedule " + preparedScheduleInfo.getScheduleId$urbanairship_automation_release() + " display adapter not ready";
                }
            }, 1, (Object) null);
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C04642(data, this, null), 3, (Object) null);
            return ScheduleReadyResult.NOT_READY;
        }
        if (!((Boolean) data.getDisplayCoordinator().isReady().getValue()).booleanValue()) {
            UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.iam.InAppMessageAutomationExecutor.isReady.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Schedule " + preparedScheduleInfo.getScheduleId$urbanairship_automation_release() + " display coordinator not ready";
                }
            }, 1, (Object) null);
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(data, this, null), 3, (Object) null);
            return ScheduleReadyResult.NOT_READY;
        }
        InAppMessageDisplayDelegate displayDelegate = getDisplayDelegate();
        if (!(displayDelegate != null ? displayDelegate.isMessageReadyToDisplay(data.getMessage(), preparedScheduleInfo.getScheduleId$urbanairship_automation_release()) : true)) {
            UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.iam.InAppMessageAutomationExecutor.isReady.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Schedule " + preparedScheduleInfo.getScheduleId$urbanairship_automation_release() + " InAppMessageDisplayDelegate not ready";
                }
            }, 1, (Object) null);
            return ScheduleReadyResult.NOT_READY;
        }
        return ScheduleReadyResult.READY;
    }

    /* JADX INFO: renamed from: com.urbanairship.iam.InAppMessageAutomationExecutor$isReady$2, reason: invalid class name and case insensitive filesystem */
    static final class C04642 extends SuspendLambda implements Function2 {
        final /* synthetic */ PreparedInAppMessageData $data;
        int label;
        final /* synthetic */ InAppMessageAutomationExecutor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04642(PreparedInAppMessageData preparedInAppMessageData, InAppMessageAutomationExecutor inAppMessageAutomationExecutor, Continuation continuation) {
            super(2, continuation);
            this.$data = preparedInAppMessageData;
            this.this$0 = inAppMessageAutomationExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04642(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.urbanairship.iam.InAppMessageAutomationExecutor$isReady$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
            }

            public final Object invoke(boolean z, Continuation continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsReady = this.$data.getDisplayAdapter().isReady();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (FlowKt.first(stateFlowIsReady, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.scheduleConditionsChangedNotifier.notifyChanged$urbanairship_automation_release();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.iam.InAppMessageAutomationExecutor$isReady$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ PreparedInAppMessageData $data;
        int label;
        final /* synthetic */ InAppMessageAutomationExecutor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(PreparedInAppMessageData preparedInAppMessageData, InAppMessageAutomationExecutor inAppMessageAutomationExecutor, Continuation continuation) {
            super(2, continuation);
            this.$data = preparedInAppMessageData;
            this.this$0 = inAppMessageAutomationExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.urbanairship.iam.InAppMessageAutomationExecutor$isReady$4$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
            }

            public final Object invoke(boolean z, Continuation continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsReady = this.$data.getDisplayCoordinator().isReady();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (FlowKt.first(stateFlowIsReady, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.scheduleConditionsChangedNotifier.notifyChanged$urbanairship_automation_release();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.iam.InAppMessageAutomationExecutor$execute$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ PreparedInAppMessageData $data;
        final /* synthetic */ PreparedScheduleInfo $preparedScheduleInfo;
        Object L$0;
        int label;
        final /* synthetic */ InAppMessageAutomationExecutor this$0;

        /* JADX INFO: renamed from: com.urbanairship.iam.InAppMessageAutomationExecutor$execute$2$WhenMappings */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DisplayResult.values().length];
                try {
                    iArr[DisplayResult.CANCEL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DisplayResult.FINISHED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PreparedScheduleInfo preparedScheduleInfo, PreparedInAppMessageData preparedInAppMessageData, InAppMessageAutomationExecutor inAppMessageAutomationExecutor, Continuation continuation) {
            super(2, continuation);
            this.$preparedScheduleInfo = preparedScheduleInfo;
            this.$data = preparedInAppMessageData;
            this.this$0 = inAppMessageAutomationExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$preparedScheduleInfo, this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0128  */
        /* JADX WARN: Code duplicated, block: B:45:0x013b  */
        /* JADX WARN: Code duplicated, block: B:47:0x0151 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x0152  */
        /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ScheduleExecuteResult scheduleExecuteResult;
            InAppMessageDisplayDelegate displayDelegate;
            AssetCacheManager assetCacheManager;
            String scheduleId$urbanairship_automation_release;
            ScheduleExecuteResult scheduleExecuteResult2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        scheduleExecuteResult2 = (ScheduleExecuteResult) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    return scheduleExecuteResult2;
                }
                ResultKt.throwOnFailure(obj);
                if (!this.$preparedScheduleInfo.getAdditionalAudienceCheckResult$urbanairship_automation_release()) {
                    final PreparedScheduleInfo preparedScheduleInfo = this.$preparedScheduleInfo;
                    UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.iam.InAppMessageAutomationExecutor.execute.2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Schedule " + preparedScheduleInfo.getScheduleId$urbanairship_automation_release() + " missed additional audience check.";
                        }
                    }, 1, (Object) null);
                    this.$data.getAnalytics().recordEvent(InAppResolutionEvent.INSTANCE.audienceExcluded(), null);
                    return ScheduleExecuteResult.FINISHED;
                }
                InAppMessageDisplayDelegate displayDelegate2 = this.this$0.getDisplayDelegate();
                if (displayDelegate2 != null) {
                    displayDelegate2.messageWillDisplay(this.$data.getMessage(), this.$preparedScheduleInfo.getScheduleId$urbanairship_automation_release());
                }
                this.$data.getDisplayCoordinator().messageWillDisplay(this.$data.getMessage());
                scheduleExecuteResult = ScheduleExecuteResult.FINISHED;
                ExperimentResult experimentResult$urbanairship_automation_release = this.$preparedScheduleInfo.getExperimentResult$urbanairship_automation_release();
                if (experimentResult$urbanairship_automation_release != null && experimentResult$urbanairship_automation_release.getIsMatching()) {
                    final PreparedScheduleInfo preparedScheduleInfo2 = this.$preparedScheduleInfo;
                    UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.iam.InAppMessageAutomationExecutor.execute.2.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Schedule " + preparedScheduleInfo2.getScheduleId$urbanairship_automation_release() + " part of experiment.";
                        }
                    }, 1, (Object) null);
                    this.$data.getAnalytics().recordEvent(InAppResolutionEvent.INSTANCE.control(this.$preparedScheduleInfo.getExperimentResult$urbanairship_automation_release()), null);
                } else {
                    final PreparedScheduleInfo preparedScheduleInfo3 = this.$preparedScheduleInfo;
                    UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.iam.InAppMessageAutomationExecutor.execute.2.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Displaying message " + preparedScheduleInfo3.getScheduleId$urbanairship_automation_release();
                        }
                    }, 1, (Object) null);
                    DisplayAdapter displayAdapter = this.$data.getDisplayAdapter();
                    Context context = this.this$0.context;
                    InAppMessageAnalyticsInterface analytics = this.$data.getAnalytics();
                    this.label = 1;
                    obj = displayAdapter.display(context, analytics, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$data.getDisplayCoordinator().messageFinishedDisplaying(this.$data.getMessage());
                displayDelegate = this.this$0.getDisplayDelegate();
                if (displayDelegate != null) {
                    displayDelegate.messageFinishedDisplaying(this.$data.getMessage(), this.$preparedScheduleInfo.getScheduleId$urbanairship_automation_release());
                }
                if (scheduleExecuteResult != ScheduleExecuteResult.RETRY) {
                    return scheduleExecuteResult;
                }
                assetCacheManager = this.this$0.assetManager;
                scheduleId$urbanairship_automation_release = this.$preparedScheduleInfo.getScheduleId$urbanairship_automation_release();
                this.L$0 = scheduleExecuteResult;
                this.label = 2;
                if (assetCacheManager.clearCache(scheduleId$urbanairship_automation_release, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                scheduleExecuteResult2 = scheduleExecuteResult;
                return scheduleExecuteResult2;
                int i2 = WhenMappings.$EnumSwitchMapping$0[((DisplayResult) obj).ordinal()];
                if (i2 == 1) {
                    scheduleExecuteResult = ScheduleExecuteResult.CANCEL;
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    scheduleExecuteResult = ScheduleExecuteResult.FINISHED;
                }
                JsonMap actions = this.$data.getMessage().getActions();
                if (actions != null) {
                    InAppActionRunner actionRunner = this.$data.getActionRunner();
                    Map<String, JsonValue> map = actions.getMap();
                    Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                    ActionRunnerKt.run$default(actionRunner, map, Boxing.boxInt(6), (ActionRunRequestExtender) null, 4, (Object) null);
                }
            } catch (Exception e) {
                UALog.e(e, new Function0() { // from class: com.urbanairship.iam.InAppMessageAutomationExecutor.execute.2.5
                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Failed to display message";
                    }
                });
                scheduleExecuteResult = ScheduleExecuteResult.RETRY;
            }
            this.$data.getDisplayCoordinator().messageFinishedDisplaying(this.$data.getMessage());
            displayDelegate = this.this$0.getDisplayDelegate();
            if (displayDelegate != null) {
                displayDelegate.messageFinishedDisplaying(this.$data.getMessage(), this.$preparedScheduleInfo.getScheduleId$urbanairship_automation_release());
            }
            if (scheduleExecuteResult != ScheduleExecuteResult.RETRY) {
                return scheduleExecuteResult;
            }
            assetCacheManager = this.this$0.assetManager;
            scheduleId$urbanairship_automation_release = this.$preparedScheduleInfo.getScheduleId$urbanairship_automation_release();
            this.L$0 = scheduleExecuteResult;
            this.label = 2;
            if (assetCacheManager.clearCache(scheduleId$urbanairship_automation_release, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            scheduleExecuteResult2 = scheduleExecuteResult;
            return scheduleExecuteResult2;
        }
    }

    @Nullable
    public Object execute(@NotNull PreparedInAppMessageData preparedInAppMessageData, @NotNull PreparedScheduleInfo preparedScheduleInfo, @NotNull Continuation<? super ScheduleExecuteResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new AnonymousClass2(preparedScheduleInfo, preparedInAppMessageData, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object interrupted(@NotNull AutomationSchedule automationSchedule, @NotNull PreparedScheduleInfo preparedScheduleInfo, @NotNull Continuation<? super InterruptedBehavior> continuation) {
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
        Object objMakeAnalytics = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objMakeAnalytics);
            if (automationSchedule.getData() instanceof AutomationSchedule.ScheduleData.InAppMessageData) {
                if (automationSchedule.getData().getMessage().isEmbedded$urbanairship_automation_release()) {
                    return InterruptedBehavior.RETRY;
                }
                InAppMessageAnalyticsFactory inAppMessageAnalyticsFactory = this.analyticsFactory;
                InAppMessage message = automationSchedule.getData().getMessage();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = preparedScheduleInfo;
                anonymousClass1.label = 1;
                objMakeAnalytics = inAppMessageAnalyticsFactory.makeAnalytics(message, preparedScheduleInfo, anonymousClass1);
                if (objMakeAnalytics == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return InterruptedBehavior.FINISH;
            }
        } else {
            if (i2 == 1) {
                preparedScheduleInfo = (PreparedScheduleInfo) anonymousClass1.L$1;
                this = (InAppMessageAutomationExecutor) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objMakeAnalytics);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objMakeAnalytics);
            }
            return InterruptedBehavior.FINISH;
        }
        ((InAppMessageAnalyticsInterface) objMakeAnalytics).recordEvent(InAppResolutionEvent.INSTANCE.interrupted(), null);
        AssetCacheManager assetCacheManager = this.assetManager;
        String scheduleId$urbanairship_automation_release = preparedScheduleInfo.getScheduleId$urbanairship_automation_release();
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        if (assetCacheManager.clearCache(scheduleId$urbanairship_automation_release, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return InterruptedBehavior.FINISH;
    }

    public final void notifyDisplayConditionsChanged() {
        this.scheduleConditionsChangedNotifier.notifyChanged$urbanairship_automation_release();
    }
}
