package com.urbanairship.iam.legacy;

import android.content.Context;
import android.content.res.Resources;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.UALog;
import com.urbanairship.automation.AdditionalAudienceCheckOverrides;
import com.urbanairship.automation.AutomationAudience;
import com.urbanairship.automation.AutomationCompoundAudience;
import com.urbanairship.automation.AutomationDelay;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.AutomationTrigger;
import com.urbanairship.automation.engine.AutomationEngineInterface;
import com.urbanairship.iam.InAppMessage;
import com.urbanairship.iam.content.Banner;
import com.urbanairship.iam.content.InAppMessageDisplayContent;
import com.urbanairship.iam.info.InAppMessageButtonInfo;
import com.urbanairship.iam.info.InAppMessageButtonLayoutType;
import com.urbanairship.iam.info.InAppMessageColor;
import com.urbanairship.iam.info.InAppMessageTextInfo;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.messagecenter.MessageCenter;
import com.urbanairship.push.PushManager;
import com.urbanairship.push.notifications.NotificationActionButton;
import com.urbanairship.push.notifications.NotificationActionButtonGroup;
import com.urbanairship.util.Clock;
import expo.modules.interfaces.permissions.PermissionsResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 82\u00020\u0001:\u00018BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\u0012\u0010.\u001a\u0004\u0018\u00010\u00172\u0006\u0010/\u001a\u00020\u0016H\u0002J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0082@¢\u0006\u0002\u00104J\u0016\u00105\u001a\u0002012\u0006\u00106\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u00107R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0015j\u0004\u0018\u0001`\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010#\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0018\u00010\u0015j\u0004\u0018\u0001`%X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015j\u0004\u0018\u0001`)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/urbanairship/iam/legacy/LegacyInAppMessaging;", "Lcom/urbanairship/iam/legacy/LegacyInAppMessagingInterface;", "context", "Landroid/content/Context;", "pushManager", "Lcom/urbanairship/push/PushManager;", "updates", "Lkotlinx/coroutines/flow/Flow;", "Lcom/urbanairship/iam/legacy/LegacyInAppMessageUpdate;", "preferenceDataStore", "Lcom/urbanairship/PreferenceDataStore;", "automationEngine", "Lcom/urbanairship/automation/engine/AutomationEngineInterface;", "legacyAnalytics", "Lcom/urbanairship/iam/legacy/LegacyAnalytics;", "clock", "Lcom/urbanairship/util/Clock;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Landroid/content/Context;Lcom/urbanairship/push/PushManager;Lkotlinx/coroutines/flow/Flow;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/automation/engine/AutomationEngineInterface;Lcom/urbanairship/iam/legacy/LegacyAnalytics;Lcom/urbanairship/util/Clock;Lkotlinx/coroutines/CoroutineDispatcher;)V", "customMessageConverter", "Lkotlin/Function1;", "Lcom/urbanairship/iam/legacy/LegacyInAppMessage;", "Lcom/urbanairship/automation/AutomationSchedule;", "Lcom/urbanairship/iam/legacy/MessageConvertor;", "getCustomMessageConverter", "()Lkotlin/jvm/functions/Function1;", "setCustomMessageConverter", "(Lkotlin/jvm/functions/Function1;)V", "displayAsapEnabled", "", "getDisplayAsapEnabled", "()Z", "setDisplayAsapEnabled", "(Z)V", "messageExtender", "Lcom/urbanairship/iam/InAppMessage;", "Lcom/urbanairship/iam/legacy/MessageExtender;", "getMessageExtender", "setMessageExtender", "scheduleExtender", "Lcom/urbanairship/iam/legacy/ScheduleExtender;", "getScheduleExtender", "setScheduleExtender", PermissionsResponse.SCOPE_KEY, "Lkotlinx/coroutines/CoroutineScope;", "createSchedule", "legacyInAppMessage", "processDirectOpen", "", "sendId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processNewMessage", MessageCenter.MESSAGE_DATA_SCHEME, "(Lcom/urbanairship/iam/legacy/LegacyInAppMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyInAppMessaging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyInAppMessaging.kt\ncom/urbanairship/iam/legacy/LegacyInAppMessaging\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1549#2:213\n1620#2,3:214\n*S KotlinDebug\n*F\n+ 1 LegacyInAppMessaging.kt\ncom/urbanairship/iam/legacy/LegacyInAppMessaging\n*L\n138#1:213\n138#1:214,3\n*E\n"})
public final class LegacyInAppMessaging implements LegacyInAppMessagingInterface {
    public static final float DEFAULT_BORDER_RADIUS_DP = 2.0f;
    public static final long DEFAULT_EXPIRY_MS = 2592000000L;
    public static final int DEFAULT_PRIMARY_COLOR = -1;
    public static final int DEFAULT_SECONDARY_COLOR = -16777216;
    public static final long MIN_DURATION_MS = 1000;
    private final AutomationEngineInterface automationEngine;
    private final Clock clock;
    private final Context context;
    private Function1 customMessageConverter;
    private boolean displayAsapEnabled;
    private final LegacyAnalytics legacyAnalytics;
    private Function1 messageExtender;
    private final PreferenceDataStore preferenceDataStore;
    private final PushManager pushManager;
    private Function1 scheduleExtender;
    private final CoroutineScope scope;
    private final Flow updates;

    /* JADX INFO: renamed from: com.urbanairship.iam.legacy.LegacyInAppMessaging$processDirectOpen$1, reason: invalid class name and case insensitive filesystem */
    static final class C04801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C04801(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return LegacyInAppMessaging.this.processDirectOpen(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.iam.legacy.LegacyInAppMessaging$processNewMessage$1, reason: invalid class name and case insensitive filesystem */
    static final class C04811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C04811(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return LegacyInAppMessaging.this.processNewMessage(null, this);
        }
    }

    public LegacyInAppMessaging(@NotNull Context context, @NotNull PushManager pushManager, @NotNull Flow<? extends LegacyInAppMessageUpdate> updates, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AutomationEngineInterface automationEngine, @NotNull LegacyAnalytics legacyAnalytics, @NotNull Clock clock, @NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushManager, "pushManager");
        Intrinsics.checkNotNullParameter(updates, "updates");
        Intrinsics.checkNotNullParameter(preferenceDataStore, "preferenceDataStore");
        Intrinsics.checkNotNullParameter(automationEngine, "automationEngine");
        Intrinsics.checkNotNullParameter(legacyAnalytics, "legacyAnalytics");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.context = context;
        this.pushManager = pushManager;
        this.updates = updates;
        this.preferenceDataStore = preferenceDataStore;
        this.automationEngine = automationEngine;
        this.legacyAnalytics = legacyAnalytics;
        this.clock = clock;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(dispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.scope = CoroutineScope;
        this.displayAsapEnabled = true;
        BuildersKt.launch$default(CoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LegacyInAppMessaging(Context context, PushManager pushManager, Flow flow, PreferenceDataStore preferenceDataStore, AutomationEngineInterface automationEngineInterface, LegacyAnalytics legacyAnalytics, Clock clock, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Clock clock2;
        Flow flowUpdates = (i & 4) != 0 ? LegacyInAppMessageUpdate.INSTANCE.updates(pushManager) : flow;
        if ((i & 64) != 0) {
            Clock DEFAULT_CLOCK = Clock.DEFAULT_CLOCK;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_CLOCK, "DEFAULT_CLOCK");
            clock2 = DEFAULT_CLOCK;
        } else {
            clock2 = clock;
        }
        this(context, pushManager, flowUpdates, preferenceDataStore, automationEngineInterface, legacyAnalytics, clock2, (i & 128) != 0 ? Dispatchers.getMain().getImmediate() : coroutineDispatcher);
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    @Nullable
    public Function1<LegacyInAppMessage, AutomationSchedule> getCustomMessageConverter() {
        return this.customMessageConverter;
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    public void setCustomMessageConverter(@Nullable Function1<? super LegacyInAppMessage, AutomationSchedule> function1) {
        this.customMessageConverter = function1;
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    @Nullable
    public Function1<InAppMessage, InAppMessage> getMessageExtender() {
        return this.messageExtender;
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    public void setMessageExtender(@Nullable Function1<? super InAppMessage, InAppMessage> function1) {
        this.messageExtender = function1;
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    @Nullable
    public Function1<AutomationSchedule, AutomationSchedule> getScheduleExtender() {
        return this.scheduleExtender;
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    public void setScheduleExtender(@Nullable Function1<? super AutomationSchedule, AutomationSchedule> function1) {
        this.scheduleExtender = function1;
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    public boolean getDisplayAsapEnabled() {
        return this.displayAsapEnabled;
    }

    @Override // com.urbanairship.iam.legacy.LegacyInAppMessagingInterface
    public void setDisplayAsapEnabled(boolean z) {
        this.displayAsapEnabled = z;
    }

    /* JADX INFO: renamed from: com.urbanairship.iam.legacy.LegacyInAppMessaging$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LegacyInAppMessaging.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = LegacyInAppMessaging.this.updates;
                final LegacyInAppMessaging legacyInAppMessaging = LegacyInAppMessaging.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.iam.legacy.LegacyInAppMessaging.1.1
                    public final Object emit(LegacyInAppMessageUpdate legacyInAppMessageUpdate, Continuation continuation) {
                        if (legacyInAppMessageUpdate instanceof LegacyInAppMessageUpdate.DirectOpen) {
                            Object objProcessDirectOpen = legacyInAppMessaging.processDirectOpen(((LegacyInAppMessageUpdate.DirectOpen) legacyInAppMessageUpdate).getSendId(), continuation);
                            return objProcessDirectOpen == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessDirectOpen : Unit.INSTANCE;
                        }
                        if (legacyInAppMessageUpdate instanceof LegacyInAppMessageUpdate.NewMessage) {
                            Object objProcessNewMessage = legacyInAppMessaging.processNewMessage(((LegacyInAppMessageUpdate.NewMessage) legacyInAppMessageUpdate).getMessage(), continuation);
                            return objProcessNewMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessNewMessage : Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processNewMessage(LegacyInAppMessage legacyInAppMessage, Continuation continuation) {
        C04811 c04811;
        AutomationSchedule automationScheduleCreateSchedule;
        String string;
        Object schedule;
        AutomationEngineInterface automationEngineInterface;
        List listListOf;
        AutomationEngineInterface automationEngineInterface2;
        List listListOf2;
        LegacyInAppMessaging legacyInAppMessaging;
        AutomationSchedule automationSchedule;
        if (continuation instanceof C04811) {
            c04811 = (C04811) continuation;
            int i = c04811.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c04811.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c04811 = new C04811(continuation);
            }
        } else {
            c04811 = new C04811(continuation);
        }
        Object obj = c04811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04811.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            automationScheduleCreateSchedule = createSchedule(legacyInAppMessage);
            if (automationScheduleCreateSchedule == null) {
                return Unit.INSTANCE;
            }
            string = this.preferenceDataStore.getString("com.urbanairship.push.iam.PENDING_MESSAGE_ID", (String) null);
            if (string != null) {
                AutomationEngineInterface automationEngineInterface3 = this.automationEngine;
                c04811.L$0 = this;
                c04811.L$1 = automationScheduleCreateSchedule;
                c04811.L$2 = string;
                c04811.label = 1;
                schedule = automationEngineInterface3.getSchedule(string, c04811);
                if (schedule == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (schedule != null) {
                    UALog.d("Pending in-app message replaced.", new Object[0]);
                    LegacyAnalytics legacyAnalytics = this.legacyAnalytics;
                    Intrinsics.checkNotNull(string);
                    legacyAnalytics.recordReplacedEvent(string, automationScheduleCreateSchedule.getIdentifier());
                }
                automationEngineInterface = this.automationEngine;
                listListOf = CollectionsKt.listOf(string);
                c04811.L$0 = this;
                c04811.L$1 = automationScheduleCreateSchedule;
                c04811.L$2 = null;
                c04811.label = 2;
                if (automationEngineInterface.cancelSchedules(listListOf, c04811) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            automationEngineInterface2 = this.automationEngine;
            listListOf2 = CollectionsKt.listOf(automationScheduleCreateSchedule);
            c04811.L$0 = this;
            c04811.L$1 = automationScheduleCreateSchedule;
            c04811.label = 3;
            if (automationEngineInterface2.upsertSchedules(listListOf2, c04811) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AutomationSchedule automationSchedule2 = automationScheduleCreateSchedule;
            legacyInAppMessaging = this;
            automationSchedule = automationSchedule2;
        } else if (i2 == 1) {
            String str = (String) c04811.L$2;
            automationScheduleCreateSchedule = (AutomationSchedule) c04811.L$1;
            LegacyInAppMessaging legacyInAppMessaging2 = (LegacyInAppMessaging) c04811.L$0;
            ResultKt.throwOnFailure(obj);
            string = str;
            this = legacyInAppMessaging2;
            schedule = obj;
            if (schedule != null) {
                UALog.d("Pending in-app message replaced.", new Object[0]);
                LegacyAnalytics legacyAnalytics2 = this.legacyAnalytics;
                Intrinsics.checkNotNull(string);
                legacyAnalytics2.recordReplacedEvent(string, automationScheduleCreateSchedule.getIdentifier());
            }
            automationEngineInterface = this.automationEngine;
            listListOf = CollectionsKt.listOf(string);
            c04811.L$0 = this;
            c04811.L$1 = automationScheduleCreateSchedule;
            c04811.L$2 = null;
            c04811.label = 2;
            if (automationEngineInterface.cancelSchedules(listListOf, c04811) == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationEngineInterface2 = this.automationEngine;
            listListOf2 = CollectionsKt.listOf(automationScheduleCreateSchedule);
            c04811.L$0 = this;
            c04811.L$1 = automationScheduleCreateSchedule;
            c04811.label = 3;
            if (automationEngineInterface2.upsertSchedules(listListOf2, c04811) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AutomationSchedule automationSchedule3 = automationScheduleCreateSchedule;
            legacyInAppMessaging = this;
            automationSchedule = automationSchedule3;
        } else if (i2 == 2) {
            AutomationSchedule automationSchedule4 = (AutomationSchedule) c04811.L$1;
            LegacyInAppMessaging legacyInAppMessaging3 = (LegacyInAppMessaging) c04811.L$0;
            ResultKt.throwOnFailure(obj);
            automationScheduleCreateSchedule = automationSchedule4;
            this = legacyInAppMessaging3;
            automationEngineInterface2 = this.automationEngine;
            listListOf2 = CollectionsKt.listOf(automationScheduleCreateSchedule);
            c04811.L$0 = this;
            c04811.L$1 = automationScheduleCreateSchedule;
            c04811.label = 3;
            if (automationEngineInterface2.upsertSchedules(listListOf2, c04811) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AutomationSchedule automationSchedule5 = automationScheduleCreateSchedule;
            legacyInAppMessaging = this;
            automationSchedule = automationSchedule5;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            automationSchedule = (AutomationSchedule) c04811.L$1;
            legacyInAppMessaging = (LegacyInAppMessaging) c04811.L$0;
            ResultKt.throwOnFailure(obj);
        }
        legacyInAppMessaging.preferenceDataStore.put("com.urbanairship.push.iam.PENDING_MESSAGE_ID", automationSchedule.getIdentifier());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processDirectOpen(String str, Continuation continuation) {
        C04801 c04801;
        if (continuation instanceof C04801) {
            c04801 = (C04801) continuation;
            int i = c04801.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c04801.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c04801 = new C04801(continuation);
            }
        } else {
            c04801 = new C04801(continuation);
        }
        Object schedule = c04801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04801.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schedule);
            if (!Intrinsics.areEqual(this.preferenceDataStore.getString("com.urbanairship.push.iam.PENDING_MESSAGE_ID", (String) null), str)) {
                return Unit.INSTANCE;
            }
            this.preferenceDataStore.remove("com.urbanairship.push.iam.PENDING_MESSAGE_ID");
            AutomationEngineInterface automationEngineInterface = this.automationEngine;
            c04801.L$0 = this;
            c04801.L$1 = str;
            c04801.label = 1;
            schedule = automationEngineInterface.getSchedule(str, c04801);
            if (schedule == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                str = (String) c04801.L$1;
                this = (LegacyInAppMessaging) c04801.L$0;
                ResultKt.throwOnFailure(schedule);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(schedule);
            }
            return Unit.INSTANCE;
        }
        if (schedule != null) {
            UALog.d("Pending in-app message cancelled.", new Object[0]);
            this.legacyAnalytics.recordDirectOpenEvent(str);
        }
        AutomationEngineInterface automationEngineInterface2 = this.automationEngine;
        List listListOf = CollectionsKt.listOf(str);
        c04801.L$0 = null;
        c04801.L$1 = null;
        c04801.label = 2;
        if (automationEngineInterface2.cancelSchedules(listListOf, c04801) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    private final AutomationSchedule createSchedule(LegacyInAppMessage legacyInAppMessage) {
        InAppMessage inAppMessageInvoke;
        AutomationTrigger automationTrigger;
        AutomationSchedule automationScheduleInvoke;
        List listEmptyList;
        String str;
        String resourceName;
        Function1<LegacyInAppMessage, AutomationSchedule> customMessageConverter = getCustomMessageConverter();
        if (customMessageConverter != null) {
            return customMessageConverter.invoke(legacyInAppMessage);
        }
        Integer primaryColor = legacyInAppMessage.getPrimaryColor();
        InAppMessageColor inAppMessageColor = new InAppMessageColor(primaryColor != null ? primaryColor.intValue() : -1);
        Integer secondaryColor = legacyInAppMessage.getSecondaryColor();
        InAppMessageColor inAppMessageColor2 = new InAppMessageColor(secondaryColor != null ? secondaryColor.intValue() : DEFAULT_SECONDARY_COLOR);
        String buttonGroupId = legacyInAppMessage.getButtonGroupId();
        List list = null;
        if (buttonGroupId != null) {
            NotificationActionButtonGroup notificationActionGroup = this.pushManager.getNotificationActionGroup(buttonGroupId);
            if (notificationActionGroup == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                List<NotificationActionButton> notificationActionButtons = notificationActionGroup.getNotificationActionButtons();
                Intrinsics.checkNotNullExpressionValue(notificationActionButtons, "getNotificationActionButtons(...)");
                List<NotificationActionButton> listTake = CollectionsKt.take(notificationActionButtons, 2);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                for (NotificationActionButton notificationActionButton : listTake) {
                    if (notificationActionButton != null) {
                        int icon = notificationActionButton.getIcon();
                        try {
                            resourceName = this.context.getResources().getResourceName(icon);
                        } catch (Resources.NotFoundException unused) {
                            UALog.d("Drawable " + icon + " no longer exists or has a new identifier.", new Object[0]);
                            resourceName = null;
                        }
                        str = resourceName;
                    } else {
                        str = null;
                    }
                    String id = notificationActionButton.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    String label = notificationActionButton.getLabel(this.context);
                    String str2 = label == null ? "" : label;
                    Intrinsics.checkNotNull(str2);
                    InAppMessageTextInfo inAppMessageTextInfo = new InAppMessageTextInfo(str2, inAppMessageColor, null, null, InAppMessageTextInfo.Alignment.CENTER, null, str, 44, null);
                    Map<String, JsonMap> buttonActionValues = legacyInAppMessage.getButtonActionValues();
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(new InAppMessageButtonInfo(id, inAppMessageTextInfo, buttonActionValues != null ? buttonActionValues.get(notificationActionButton.getId()) : null, null, inAppMessageColor2, null, 2.0f, 40, null));
                    arrayList = arrayList2;
                }
                listEmptyList = arrayList;
            }
            list = listEmptyList;
        }
        String id2 = legacyInAppMessage.getId();
        JsonMap clickActionValues = legacyInAppMessage.getClickActionValues();
        Long displayDurationMs = legacyInAppMessage.getDisplayDurationMs();
        long jCoerceAtLeast = RangesKt.coerceAtLeast(displayDurationMs != null ? displayDurationMs.longValue() : Banner.DEFAULT_DURATION_MS, 1000L);
        Banner.Placement placement = legacyInAppMessage.getPlacement();
        Banner.Template template = Banner.Template.MEDIA_LEFT;
        String alert = legacyInAppMessage.getAlert();
        InAppMessage inAppMessage = new InAppMessage(id2, new InAppMessageDisplayContent.BannerContent(new Banner(null, new InAppMessageTextInfo(alert == null ? "" : alert, inAppMessageColor2, null, null, null, null, null, 124, null), null, list, InAppMessageButtonLayoutType.SEPARATE, template, inAppMessageColor, inAppMessageColor2, 2.0f, jCoerceAtLeast, placement, clickActionValues, 5, null)), InAppMessage.Source.LEGACY_PUSH, legacyInAppMessage.getExtras(), null, null, null, null, 240, null);
        Function1<InAppMessage, InAppMessage> messageExtender = getMessageExtender();
        if (messageExtender == null || (inAppMessageInvoke = messageExtender.invoke(inAppMessage)) == null) {
            inAppMessageInvoke = inAppMessage;
        }
        if (getDisplayAsapEnabled()) {
            automationTrigger = AutomationTrigger.Companion.activeSession-WZ4Q5Ns(1);
        } else {
            automationTrigger = AutomationTrigger.Companion.foreground-WZ4Q5Ns(1);
        }
        String id3 = legacyInAppMessage.getId();
        AutomationSchedule.ScheduleData.InAppMessageData inAppMessageData = new AutomationSchedule.ScheduleData.InAppMessageData(inAppMessageInvoke);
        List listListOf = CollectionsKt.listOf(automationTrigger);
        Long expiryMs = legacyInAppMessage.getExpiryMs();
        AutomationSchedule automationSchedule = new AutomationSchedule(id3, listListOf, (String) null, (Integer) null, (UInt) null, (ULong) null, ULong.m275boximpl(ULong.m276constructorimpl(expiryMs != null ? expiryMs.longValue() : this.clock.currentTimeMillis() + DEFAULT_EXPIRY_MS)), (AutomationAudience) null, (AutomationCompoundAudience) null, (AutomationDelay) null, (ULong) null, inAppMessageData, (Boolean) null, (ULong) null, (JsonValue) null, (List) null, (String) null, (JsonValue) null, (JsonValue) null, (String) null, (String) null, 0L, (String) null, (AdditionalAudienceCheckOverrides) null, 16775100, (DefaultConstructorMarker) null);
        Function1<AutomationSchedule, AutomationSchedule> scheduleExtender = getScheduleExtender();
        return (scheduleExtender == null || (automationScheduleInvoke = scheduleExtender.invoke(automationSchedule)) == null) ? automationSchedule : automationScheduleInvoke;
    }
}
