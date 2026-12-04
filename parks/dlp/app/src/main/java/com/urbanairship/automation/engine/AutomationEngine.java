package com.urbanairship.automation.engine;

import androidx.annotation.RestrictTo;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.contentsquare.android.api.Currencies;
import com.urbanairship.AirshipDispatchers;
import com.urbanairship.UALog;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import com.urbanairship.automation.AutomationDelay;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.AutomationScheduleKt;
import com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor;
import com.urbanairship.automation.engine.triggerprocessor.TriggerExecutionType;
import com.urbanairship.automation.engine.triggerprocessor.TriggerResult;
import com.urbanairship.automation.storage.AutomationStoreMigrator;
import com.urbanairship.automation.utils.ScheduleConditionsChangedNotifier;
import com.urbanairship.deferred.DeferredTriggerContext;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.TaskSleeper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 l2\u00020\u0001:\u0003lmnBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\u001e\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0083@¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u000200H\u0082@¢\u0006\u0002\u00101J\u0016\u00102\u001a\u0002002\u0006\u00103\u001a\u000204H\u0096@¢\u0006\u0002\u00105J\u001c\u00102\u001a\u0002002\f\u00106\u001a\b\u0012\u0004\u0012\u00020407H\u0096@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u0002002\u0006\u0010:\u001a\u00020;H\u0096@¢\u0006\u0002\u0010<J\u0018\u0010=\u001a\u00020>2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u0016\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010AJ\u0018\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010D\u001a\u000204H\u0096@¢\u0006\u0002\u00105J\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020C07H\u0096@¢\u0006\u0002\u00101J\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020C072\u0006\u00103\u001a\u000204H\u0096@¢\u0006\u0002\u00105J\"\u0010F\u001a\u0002002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u000204H\u0002ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\r\u0010\u0019\u001a\u00020\u001bH\u0001¢\u0006\u0002\bLJ\r\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0002\bMJ\r\u0010N\u001a\u00020\u001bH\u0001¢\u0006\u0002\bOJ\u0018\u0010P\u001a\u0004\u0018\u00010\u001f2\u0006\u0010*\u001a\u00020+H\u0082@¢\u0006\u0002\u0010QJ\u0016\u0010R\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020+H\u0082@¢\u0006\u0002\u0010QJ\u000e\u0010S\u001a\u000200H\u0082@¢\u0006\u0002\u00101J\u0016\u0010T\u001a\u0002002\u0006\u0010U\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010AJ\u0016\u0010V\u001a\u0002002\u0006\u0010W\u001a\u00020XH\u0082@¢\u0006\u0002\u0010YJ\u0016\u0010Z\u001a\u0002002\u0006\u0010[\u001a\u000204H\u0082@¢\u0006\u0002\u00105J\u000e\u0010\\\u001a\u000200H\u0082@¢\u0006\u0002\u00101J\u0010\u0010]\u001a\u0002002\u0006\u0010^\u001a\u00020\u001bH\u0016J\u0010\u0010_\u001a\u0002002\u0006\u0010^\u001a\u00020\u001bH\u0016J\b\u0010`\u001a\u000200H\u0016J\u0016\u0010a\u001a\u0002002\u0006\u0010[\u001a\u000204H\u0082@¢\u0006\u0002\u00105J\u0006\u0010b\u001a\u000200J\u001c\u0010c\u001a\u0002002\f\u00106\u001a\b\u0012\u0004\u0012\u00020407H\u0096@¢\u0006\u0002\u00108J,\u0010d\u001a\u0004\u0018\u00010+2\u0006\u0010D\u001a\u0002042\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0fH\u0082@¢\u0006\u0002\u0010gJ\u001c\u0010h\u001a\u0002002\f\u0010i\u001a\b\u0012\u0004\u0012\u00020C07H\u0096@¢\u0006\u0002\u00108J\u0016\u0010j\u001a\u0002002\u0006\u0010U\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010AJ\u000e\u0010k\u001a\u000200H\u0082@¢\u0006\u0002\u00101R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006o"}, d2 = {"Lcom/urbanairship/automation/engine/AutomationEngine;", "Lcom/urbanairship/automation/engine/AutomationEngineInterface;", "store", "Lcom/urbanairship/automation/engine/ScheduleStoreInterface;", "executor", "Lcom/urbanairship/automation/engine/AutomationExecutorInterface;", "preparer", "Lcom/urbanairship/automation/engine/AutomationPreparer;", "scheduleConditionsChangedNotifier", "Lcom/urbanairship/automation/utils/ScheduleConditionsChangedNotifier;", "eventsFeed", "Lcom/urbanairship/automation/engine/AutomationEventFeed;", "triggerProcessor", "Lcom/urbanairship/automation/engine/triggerprocessor/AutomationTriggerProcessor;", "delayProcessor", "Lcom/urbanairship/automation/engine/AutomationDelayProcessorInterface;", "clock", "Lcom/urbanairship/util/Clock;", "sleeper", "Lcom/urbanairship/util/TaskSleeper;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "automationStoreMigrator", "Lcom/urbanairship/automation/storage/AutomationStoreMigrator;", "(Lcom/urbanairship/automation/engine/ScheduleStoreInterface;Lcom/urbanairship/automation/engine/AutomationExecutorInterface;Lcom/urbanairship/automation/engine/AutomationPreparer;Lcom/urbanairship/automation/utils/ScheduleConditionsChangedNotifier;Lcom/urbanairship/automation/engine/AutomationEventFeed;Lcom/urbanairship/automation/engine/triggerprocessor/AutomationTriggerProcessor;Lcom/urbanairship/automation/engine/AutomationDelayProcessorInterface;Lcom/urbanairship/util/Clock;Lcom/urbanairship/util/TaskSleeper;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/urbanairship/automation/storage/AutomationStoreMigrator;)V", "isExecutionPaused", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isPaused", "pendingExecution", "", "Lcom/urbanairship/automation/engine/AutomationEngine$PreparedData;", "preprocessingDelayJobs", "", "Lkotlinx/coroutines/Job;", "restoreState", "Lcom/urbanairship/automation/engine/AutomationEngine$ScheduleRestoreState;", Action.SCOPE_ATTRIBUTE, "Lkotlinx/coroutines/CoroutineScope;", "supervisorJob", "Lkotlinx/coroutines/CompletableJob;", "attemptExecute", "data", "Lcom/urbanairship/automation/engine/AutomationScheduleData;", "preparedSchedule", "Lcom/urbanairship/automation/engine/PreparedSchedule;", "(Lcom/urbanairship/automation/engine/AutomationScheduleData;Lcom/urbanairship/automation/engine/PreparedSchedule;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPreprocessDelayJobs", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelSchedules", "group", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "identifiers", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelSchedulesWith", LiveUpdateRequest.TYPE, "Lcom/urbanairship/automation/AutomationSchedule$ScheduleType;", "(Lcom/urbanairship/automation/AutomationSchedule$ScheduleType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkReady", "Lcom/urbanairship/automation/engine/ScheduleReadyResult;", "checkStillValid", "prepared", "(Lcom/urbanairship/automation/engine/AutomationEngine$PreparedData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSchedule", "Lcom/urbanairship/automation/AutomationSchedule;", "identifier", "getSchedules", "handleInterval", "interval", "Lkotlin/time/Duration;", "scheduleID", "handleInterval-VtjQ1oo", "(JLjava/lang/String;)V", "isExecutionPaused$urbanairship_automation_release", "isPaused$urbanairship_automation_release", "isStarted", "isStarted$urbanairship_automation_release", "prepareSchedule", "(Lcom/urbanairship/automation/engine/AutomationScheduleData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preprocessDelay", "processNextPendingExecution", "processPrepared", "preparedData", "processTriggerResult", "result", "Lcom/urbanairship/automation/engine/triggerprocessor/TriggerResult;", "(Lcom/urbanairship/automation/engine/triggerprocessor/TriggerResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processTriggeredSchedule", "scheduleId", "restoreSchedules", "setEnginePaused", "paused", "setExecutionPaused", "start", "startTaskToProcessTriggeredSchedule", "stop", "stopSchedules", "updateState", "updateBlock", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertSchedules", "schedules", "waitForConditions", "waitForScheduleRestore", "Companion", "PreparedData", "ScheduleRestoreState", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nAutomationEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomationEngine.kt\ncom/urbanairship/automation/engine/AutomationEngine\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,685:1\n226#2,5:686\n226#2,5:691\n226#2,5:714\n226#2,5:733\n1#3:696\n766#4:697\n857#4,2:698\n1855#4,2:700\n766#4:702\n857#4,2:703\n1855#4,2:705\n766#4:707\n857#4,2:708\n1549#4:710\n1620#4,3:711\n2333#4,14:719\n*S KotlinDebug\n*F\n+ 1 AutomationEngine.kt\ncom/urbanairship/automation/engine/AutomationEngine\n*L\n104#1:686,5\n109#1:691,5\n452#1:714,5\n463#1:733,5\n346#1:697\n346#1:698,2\n348#1:700,2\n370#1:702\n370#1:703,2\n371#1:705,2\n379#1:707\n379#1:708,2\n380#1:710\n380#1:711,3\n459#1:719,14\n*E\n"})
public final class AutomationEngine implements AutomationEngineInterface {
    private static final Companion Companion = new Companion(null);
    private static final List INTERRUPTIBLE_STATES = CollectionsKt.listOf(new AutomationScheduleState[]{AutomationScheduleState.EXECUTING, AutomationScheduleState.PREPARED, AutomationScheduleState.TRIGGERED});
    private final AutomationStoreMigrator automationStoreMigrator;
    private final Clock clock;
    private final AutomationDelayProcessorInterface delayProcessor;
    private final CoroutineDispatcher dispatcher;
    private final AutomationEventFeed eventsFeed;
    private final AutomationExecutorInterface executor;
    private MutableStateFlow isExecutionPaused;
    private MutableStateFlow isPaused;
    private MutableStateFlow pendingExecution;
    private final AutomationPreparer preparer;
    private List preprocessingDelayJobs;
    private MutableStateFlow restoreState;
    private final ScheduleConditionsChangedNotifier scheduleConditionsChangedNotifier;
    private final CoroutineScope scope;
    private final TaskSleeper sleeper;
    private final ScheduleStoreInterface store;
    private final CompletableJob supervisorJob;
    private final AutomationTriggerProcessor triggerProcessor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/urbanairship/automation/engine/AutomationEngine$ScheduleRestoreState;", "", "(Ljava/lang/String;I)V", "IDLE", "IN_PROGRESS", "RESTORED", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum ScheduleRestoreState {
        IDLE,
        IN_PROGRESS,
        RESTORED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ScheduleRestoreState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[TriggerExecutionType.values().length];
            try {
                iArr[TriggerExecutionType.DELAY_CANCELLATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriggerExecutionType.EXECUTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScheduleReadyResult.values().length];
            try {
                iArr2[ScheduleReadyResult.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ScheduleReadyResult.INVALIDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ScheduleReadyResult.NOT_READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ScheduleReadyResult.SKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ScheduleExecuteResult.values().length];
            try {
                iArr3[ScheduleExecuteResult.CANCEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[ScheduleExecuteResult.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ScheduleExecuteResult.RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$attemptExecute$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.attemptExecute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$checkStillValid$1, reason: invalid class name and case insensitive filesystem */
    static final class C03681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03681(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.checkStillValid(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$prepareSchedule$1, reason: invalid class name and case insensitive filesystem */
    static final class C03751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03751(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.prepareSchedule(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$processPrepared$1, reason: invalid class name and case insensitive filesystem */
    static final class C03811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03811(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.processPrepared(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$processTriggerResult$1, reason: invalid class name and case insensitive filesystem */
    static final class C03821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03821(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.processTriggerResult(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$processTriggeredSchedule$1, reason: invalid class name and case insensitive filesystem */
    static final class C03851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03851(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.processTriggeredSchedule(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$restoreSchedules$1, reason: invalid class name and case insensitive filesystem */
    static final class C03901 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03901(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.restoreSchedules(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$updateState$1, reason: invalid class name and case insensitive filesystem */
    static final class C03941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03941(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.updateState(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$waitForConditions$1, reason: invalid class name and case insensitive filesystem */
    static final class C03961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03961(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationEngine.this.waitForConditions(null, this);
        }
    }

    public AutomationEngine(@NotNull ScheduleStoreInterface scheduleStoreInterface, @NotNull AutomationExecutorInterface automationExecutorInterface, @NotNull AutomationPreparer automationPreparer, @NotNull ScheduleConditionsChangedNotifier scheduleConditionsChangedNotifier, @NotNull AutomationEventFeed automationEventFeed, @NotNull AutomationTriggerProcessor automationTriggerProcessor, @NotNull AutomationDelayProcessorInterface automationDelayProcessorInterface, @NotNull Clock clock, @NotNull TaskSleeper taskSleeper, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull AutomationStoreMigrator automationStoreMigrator) {
        Intrinsics.checkNotNullParameter(scheduleStoreInterface, "store");
        Intrinsics.checkNotNullParameter(automationExecutorInterface, "executor");
        Intrinsics.checkNotNullParameter(automationPreparer, "preparer");
        Intrinsics.checkNotNullParameter(scheduleConditionsChangedNotifier, "scheduleConditionsChangedNotifier");
        Intrinsics.checkNotNullParameter(automationEventFeed, "eventsFeed");
        Intrinsics.checkNotNullParameter(automationTriggerProcessor, "triggerProcessor");
        Intrinsics.checkNotNullParameter(automationDelayProcessorInterface, "delayProcessor");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(taskSleeper, "sleeper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(automationStoreMigrator, "automationStoreMigrator");
        this.store = scheduleStoreInterface;
        this.executor = automationExecutorInterface;
        this.preparer = automationPreparer;
        this.scheduleConditionsChangedNotifier = scheduleConditionsChangedNotifier;
        this.eventsFeed = automationEventFeed;
        this.triggerProcessor = automationTriggerProcessor;
        this.delayProcessor = automationDelayProcessorInterface;
        this.clock = clock;
        this.sleeper = taskSleeper;
        this.dispatcher = coroutineDispatcher;
        this.automationStoreMigrator = automationStoreMigrator;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.supervisorJob = completableJobSupervisorJob$default;
        this.scope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(completableJobSupervisorJob$default));
        Boolean bool = Boolean.FALSE;
        this.isPaused = StateFlowKt.MutableStateFlow(bool);
        this.isExecutionPaused = StateFlowKt.MutableStateFlow(bool);
        this.restoreState = StateFlowKt.MutableStateFlow(ScheduleRestoreState.IDLE);
        this.pendingExecution = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.preprocessingDelayJobs = new ArrayList();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AutomationEngine(ScheduleStoreInterface scheduleStoreInterface, AutomationExecutorInterface automationExecutorInterface, AutomationPreparer automationPreparer, ScheduleConditionsChangedNotifier scheduleConditionsChangedNotifier, AutomationEventFeed automationEventFeed, AutomationTriggerProcessor automationTriggerProcessor, AutomationDelayProcessorInterface automationDelayProcessorInterface, Clock clock, TaskSleeper taskSleeper, CoroutineDispatcher coroutineDispatcher, AutomationStoreMigrator automationStoreMigrator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Clock clock2;
        if ((i & 128) != 0) {
            Clock clock3 = Clock.DEFAULT_CLOCK;
            Intrinsics.checkNotNullExpressionValue(clock3, "DEFAULT_CLOCK");
            clock2 = clock3;
        } else {
            clock2 = clock;
        }
        this(scheduleStoreInterface, automationExecutorInterface, automationPreparer, scheduleConditionsChangedNotifier, automationEventFeed, automationTriggerProcessor, automationDelayProcessorInterface, clock2, (i & 256) != 0 ? TaskSleeper.Companion.getDefault() : taskSleeper, (i & Currencies.OMR) != 0 ? AirshipDispatchers.INSTANCE.newSerialDispatcher() : coroutineDispatcher, automationStoreMigrator);
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @VisibleForTesting
    public final boolean isStarted$urbanairship_automation_release() {
        return this.restoreState.getValue() != ScheduleRestoreState.IDLE;
    }

    @VisibleForTesting
    public final boolean isPaused$urbanairship_automation_release() {
        return ((Boolean) this.isPaused.getValue()).booleanValue();
    }

    @VisibleForTesting
    public final boolean isExecutionPaused$urbanairship_automation_release() {
        return ((Boolean) this.isExecutionPaused.getValue()).booleanValue();
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    public void setEnginePaused(boolean paused) {
        Object value;
        MutableStateFlow mutableStateFlow = this.isPaused;
        do {
            value = mutableStateFlow.getValue();
            ((Boolean) value).booleanValue();
        } while (!mutableStateFlow.compareAndSet(value, Boolean.valueOf(paused)));
        this.triggerProcessor.setPaused(paused);
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    public void setExecutionPaused(boolean paused) {
        Object value;
        MutableStateFlow mutableStateFlow = this.isExecutionPaused;
        do {
            value = mutableStateFlow.getValue();
            ((Boolean) value).booleanValue();
        } while (!mutableStateFlow.compareAndSet(value, Boolean.valueOf(paused)));
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    public void start() {
        this.restoreState.setValue(ScheduleRestoreState.IN_PROGRESS);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C03911(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$start$1, reason: invalid class name and case insensitive filesystem */
    static final class C03911 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        C03911(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            C03911 c03911 = AutomationEngine.this.new C03911(continuation);
            c03911.L$0 = obj;
            return c03911;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005e  */
        /* JADX WARN: Code duplicated, block: B:20:0x0061  */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope2;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope3;
                }
                AutomationEngine.this.restoreState.setValue(ScheduleRestoreState.RESTORED);
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
                CoroutineScope coroutineScope4 = coroutineScope;
                BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new C00511(AutomationEngine.this, null), 3, (Object) null);
                BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(AutomationEngine.this, null), 3, (Object) null);
                BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(AutomationEngine.this, null), 3, (Object) null);
                BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(AutomationEngine.this, null), 3, (Object) null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            AutomationStoreMigrator automationStoreMigrator = AutomationEngine.this.automationStoreMigrator;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (automationStoreMigrator.migrateData$urbanairship_automation_release(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AutomationEngine automationEngine = AutomationEngine.this;
            this.L$0 = coroutineScope;
            this.label = 2;
            if (automationEngine.restoreSchedules(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AutomationEngine.this.restoreState.setValue(ScheduleRestoreState.RESTORED);
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            CoroutineScope coroutineScope5 = coroutineScope;
            BuildersKt.launch$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new C00511(AutomationEngine.this, null), 3, (Object) null);
            BuildersKt.launch$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(AutomationEngine.this, null), 3, (Object) null);
            BuildersKt.launch$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(AutomationEngine.this, null), 3, (Object) null);
            BuildersKt.launch$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(AutomationEngine.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$start$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00511 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AutomationEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00511(AutomationEngine automationEngine, Continuation continuation) {
                super(2, continuation);
                this.this$0 = automationEngine;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                C00511 c00511 = new C00511(this.this$0, continuation);
                c00511.L$0 = obj;
                return c00511;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Flow<TriggerResult> triggerResults = this.this$0.triggerProcessor.getTriggerResults();
                    final AutomationEngine automationEngine = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.automation.engine.AutomationEngine.start.1.1.1
                        public final Object emit(TriggerResult triggerResult, Continuation continuation) {
                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                                Object objProcessTriggerResult = automationEngine.processTriggerResult(triggerResult, continuation);
                                return objProcessTriggerResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessTriggerResult : Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (triggerResults.collect(flowCollector, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$start$1$2, reason: invalid class name */
        static final class AnonymousClass2 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AutomationEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(AutomationEngine automationEngine, Continuation continuation) {
                super(2, continuation);
                this.this$0 = automationEngine;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Flow<AutomationEvent> feed$urbanairship_automation_release = this.this$0.eventsFeed.getFeed$urbanairship_automation_release();
                    final AutomationEngine automationEngine = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.automation.engine.AutomationEngine.start.1.2.1
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final Object emit(AutomationEvent automationEvent, Continuation continuation) throws NoWhenBranchMatchedException {
                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                                Object objProcessEvent = automationEngine.triggerProcessor.processEvent(automationEvent, continuation);
                                return objProcessEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessEvent : Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (feed$urbanairship_automation_release.collect(flowCollector, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$start$1$3, reason: invalid class name */
        static final class AnonymousClass3 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AutomationEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(AutomationEngine automationEngine, Continuation continuation) {
                super(2, continuation);
                this.this$0 = automationEngine;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$start$1$3$1, reason: invalid class name and collision with other inner class name */
            static final class C00541 extends SuspendLambda implements Function3 {
                /* synthetic */ boolean Z$0;
                /* synthetic */ boolean Z$1;
                int label;

                C00541(Continuation continuation) {
                    super(3, continuation);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
                }

                public final Object invoke(boolean z, boolean z2, Continuation continuation) {
                    C00541 c00541 = new C00541(continuation);
                    c00541.Z$0 = z;
                    c00541.Z$1 = z2;
                    return c00541.invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.Z$0 || this.Z$1);
                }
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(this.this$0.isPaused, this.this$0.isExecutionPaused, new C00541(null)));
                    final AutomationEngine automationEngine = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.automation.engine.AutomationEngine.start.1.3.2
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), continuation);
                        }

                        public final Object emit(boolean z, Continuation continuation) {
                            if (CoroutineScopeKt.isActive(coroutineScope) && !z) {
                                automationEngine.scheduleConditionsChangedNotifier.notifyChanged$urbanairship_automation_release();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$start$1$4, reason: invalid class name */
        static final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AutomationEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(AutomationEngine automationEngine, Continuation continuation) {
                super(2, continuation);
                this.this$0 = automationEngine;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = this.this$0.pendingExecution;
                    final AutomationEngine automationEngine = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.automation.engine.AutomationEngine.start.1.4.1
                        public final Object emit(final Set set, Continuation continuation) {
                            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.start.1.4.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public final String invoke() {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("Processing pending execution queue update ");
                                    Set set2 = set;
                                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                                    Iterator it = set2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((PreparedData) it.next()).getScheduleId());
                                    }
                                    sb.append(arrayList);
                                    return sb.toString();
                                }
                            }, 1, (Object) null);
                            Object objProcessNextPendingExecution = automationEngine.processNextPendingExecution(continuation);
                            return objProcessNextPendingExecution == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessNextPendingExecution : Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }
    }

    public final void stop() {
        this.restoreState.setValue(ScheduleRestoreState.IDLE);
        JobKt.cancelChildren$default(this.supervisorJob, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$cancelPreprocessDelayJobs$2, reason: invalid class name and case insensitive filesystem */
    static final class C03602 extends SuspendLambda implements Function2 {
        int label;

        C03602(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03602(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CollectionsKt.removeAll(AutomationEngine.this.preprocessingDelayJobs, new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine.cancelPreprocessDelayJobs.2.1
                    public final Boolean invoke(Job job) {
                        Intrinsics.checkNotNullParameter(job, "it");
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        return Boolean.TRUE;
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cancelPreprocessDelayJobs(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new C03602(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$preprocessDelay$2, reason: invalid class name and case insensitive filesystem */
    static final class C03782 extends SuspendLambda implements Function2 {
        final /* synthetic */ AutomationScheduleData $data;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AutomationEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03782(AutomationScheduleData automationScheduleData, AutomationEngine automationEngine, Continuation continuation) {
            super(2, continuation);
            this.$data = automationScheduleData;
            this.this$0 = automationEngine;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            C03782 c03782 = new C03782(this.$data, this.this$0, continuation);
            c03782.L$0 = obj;
            return c03782;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Deferred deferred;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                AutomationDelay delay = this.$data.getSchedule().getDelay();
                if (delay == null) {
                    return Boxing.boxBoolean(true);
                }
                String identifier = this.$data.getSchedule().getIdentifier();
                TriggeringInfo triggerInfo = this.$data.getTriggerInfo();
                Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AutomationEngine$preprocessDelay$2$job$1(this.this$0, delay, triggerInfo != null ? triggerInfo.getDate() : this.$data.getScheduleStateChangeDate(), identifier, null), 3, (Object) null);
                this.this$0.preprocessingDelayJobs.add(deferredAsync$default);
                this.L$0 = deferredAsync$default;
                this.label = 1;
                if (deferredAsync$default.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred = deferredAsync$default;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deferred = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.preprocessingDelayJobs.remove(deferred);
            return Boxing.boxBoolean(deferred.isCompleted());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object preprocessDelay(AutomationScheduleData automationScheduleData, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new C03782(automationScheduleData, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$waitForScheduleRestore$2, reason: invalid class name and case insensitive filesystem */
    static final class C03992 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        C03992(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            C03992 c03992 = new C03992(continuation);
            c03992.L$0 = obj;
            return c03992;
        }

        public final Object invoke(ScheduleRestoreState scheduleRestoreState, Continuation continuation) {
            return create(scheduleRestoreState, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((ScheduleRestoreState) this.L$0) == ScheduleRestoreState.RESTORED);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object waitForScheduleRestore(Continuation continuation) {
        Object objFirst = FlowKt.first(this.restoreState, new C03992(null), continuation);
        return objFirst == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$stopSchedules$2, reason: invalid class name and case insensitive filesystem */
    static final class C03932 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $identifiers;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03932(List list, Continuation continuation) {
            super(2, continuation);
            this.$identifiers = list;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03932(this.$identifiers, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005b  */
        /* JADX WARN: Code duplicated, block: B:23:0x0081 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0074 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:? A[LOOP:0: B:16:0x0055->B:29:?, LOOP_END, SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            final long jCurrentTimeMillis;
            Iterator it;
            AutomationEngine automationEngine;
            String str;
            AutomationEngine automationEngine2;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AutomationEngine automationEngine3 = AutomationEngine.this;
                this.label = 1;
                if (automationEngine3.waitForScheduleRestore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    jCurrentTimeMillis = this.J$0;
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    while (it.hasNext()) {
                        str = (String) it.next();
                        automationEngine2 = AutomationEngine.this;
                        function1 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine.stopSchedules.2.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData) {
                                Intrinsics.checkNotNullParameter(automationScheduleData, "data");
                                automationScheduleData.setSchedule$urbanairship_automation_release(AutomationSchedule.copyWith-trFcsSw$urbanairship_automation_release$default(automationScheduleData.getSchedule(), (String) null, ULong.box-impl(ULong.constructor-impl(jCurrentTimeMillis)), (JsonValue) null, 5, (Object) null));
                                return automationScheduleData.finished$urbanairship_automation_release(jCurrentTimeMillis);
                            }
                        };
                        this.L$0 = it;
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 2;
                        if (automationEngine2.updateState(str, function1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    automationEngine = AutomationEngine.this;
                    this.L$0 = null;
                    this.label = 3;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final List list = this.$identifiers;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.stopSchedules.2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final String invoke() {
                    return "Stopping schedules " + list;
                }
            }, 1, (Object) null);
            jCurrentTimeMillis = AutomationEngine.this.clock.currentTimeMillis();
            it = this.$identifiers.iterator();
            while (it.hasNext()) {
                str = (String) it.next();
                automationEngine2 = AutomationEngine.this;
                function1 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine.stopSchedules.2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData) {
                        Intrinsics.checkNotNullParameter(automationScheduleData, "data");
                        automationScheduleData.setSchedule$urbanairship_automation_release(AutomationSchedule.copyWith-trFcsSw$urbanairship_automation_release$default(automationScheduleData.getSchedule(), (String) null, ULong.box-impl(ULong.constructor-impl(jCurrentTimeMillis)), (JsonValue) null, 5, (Object) null));
                        return automationScheduleData.finished$urbanairship_automation_release(jCurrentTimeMillis);
                    }
                };
                this.L$0 = it;
                this.J$0 = jCurrentTimeMillis;
                this.label = 2;
                if (automationEngine2.updateState(str, function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            automationEngine = AutomationEngine.this;
            this.L$0 = null;
            this.label = 3;
            if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object stopSchedules(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new C03932(list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$upsertSchedules$2, reason: invalid class name and case insensitive filesystem */
    static final class C03952 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $schedules;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03952(List list, Continuation continuation) {
            super(2, continuation);
            this.$schedules = list;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03952(this.$schedules, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00b2 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            AutomationTriggerProcessor automationTriggerProcessor;
            AutomationEngine automationEngine;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AutomationEngine automationEngine2 = AutomationEngine.this;
                this.label = 1;
                if (automationEngine2.waitForScheduleRestore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
                    this.label = 3;
                    if (automationTriggerProcessor.updateSchedules((List) obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationEngine = AutomationEngine.this;
                    this.label = 4;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    automationEngine = AutomationEngine.this;
                    this.label = 4;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            List list = this.$schedules;
            final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj2 : list) {
                linkedHashMap.put(((AutomationSchedule) obj2).getIdentifier(), obj2);
            }
            final Set setKeySet = linkedHashMap.keySet();
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.upsertSchedules.2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final String invoke() {
                    return "Updating schedules " + setKeySet;
                }
            }, 1, (Object) null);
            ScheduleStoreInterface scheduleStoreInterface = AutomationEngine.this.store;
            List<String> list2 = CollectionsKt.toList(linkedHashMap.keySet());
            final AutomationEngine automationEngine3 = AutomationEngine.this;
            Function2<? super String, ? super AutomationScheduleData, AutomationScheduleData> function2 = new Function2() { // from class: com.urbanairship.automation.engine.AutomationEngine$upsertSchedules$2$updatedSchedules$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final AutomationScheduleData invoke(String str, AutomationScheduleData automationScheduleData) {
                    Intrinsics.checkNotNullParameter(str, "identifier");
                    Object obj3 = linkedHashMap.get(str);
                    if (obj3 != null) {
                        return AutomationScheduleKt.updateOrCreate((AutomationSchedule) obj3, automationScheduleData, automationEngine3.clock.currentTimeMillis()).updateState$urbanairship_automation_release(automationEngine3.clock.currentTimeMillis());
                    }
                    throw new IllegalArgumentException("Required value was null.");
                }
            };
            this.label = 2;
            obj = scheduleStoreInterface.upsertSchedules(list2, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
            this.label = 3;
            if (automationTriggerProcessor.updateSchedules((List) obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationEngine = AutomationEngine.this;
            this.label = 4;
            if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object upsertSchedules(@NotNull List<AutomationSchedule> list, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new C03952(list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$cancelSchedules$2, reason: invalid class name and case insensitive filesystem */
    static final class C03612 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $identifiers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03612(List list, Continuation continuation) {
            super(2, continuation);
            this.$identifiers = list;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03612(this.$identifiers, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0066 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0071 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            AutomationTriggerProcessor automationTriggerProcessor;
            List<String> list;
            AutomationEngine automationEngine;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AutomationEngine automationEngine2 = AutomationEngine.this;
                this.label = 1;
                if (automationEngine2.waitForScheduleRestore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
                    list = this.$identifiers;
                    this.label = 3;
                    if (automationTriggerProcessor.cancel(list, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationEngine = AutomationEngine.this;
                    this.label = 4;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    automationEngine = AutomationEngine.this;
                    this.label = 4;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final List list2 = this.$identifiers;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.cancelSchedules.2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final String invoke() {
                    return "Cancelling schedules " + list2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
                }
            }, 1, (Object) null);
            ScheduleStoreInterface scheduleStoreInterface = AutomationEngine.this.store;
            List<String> list3 = this.$identifiers;
            this.label = 2;
            if (scheduleStoreInterface.deleteSchedules(list3, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
            list = this.$identifiers;
            this.label = 3;
            if (automationTriggerProcessor.cancel(list, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationEngine = AutomationEngine.this;
            this.label = 4;
            if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object cancelSchedules(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new C03612(list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$cancelSchedules$4, reason: invalid class name and case insensitive filesystem */
    static final class C03624 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $group;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03624(String str, Continuation continuation) {
            super(2, continuation);
            this.$group = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03624(this.$group, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0066 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0071 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            AutomationTriggerProcessor automationTriggerProcessor;
            String str;
            AutomationEngine automationEngine;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AutomationEngine automationEngine2 = AutomationEngine.this;
                this.label = 1;
                if (automationEngine2.waitForScheduleRestore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
                    str = this.$group;
                    this.label = 3;
                    if (automationTriggerProcessor.cancel(str, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationEngine = AutomationEngine.this;
                    this.label = 4;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    automationEngine = AutomationEngine.this;
                    this.label = 4;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final String str2 = this.$group;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.cancelSchedules.4.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final String invoke() {
                    return "Cancelling schedules with group " + str2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
                }
            }, 1, (Object) null);
            ScheduleStoreInterface scheduleStoreInterface = AutomationEngine.this.store;
            String str3 = this.$group;
            this.label = 2;
            if (scheduleStoreInterface.deleteSchedules(str3, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
            str = this.$group;
            this.label = 3;
            if (automationTriggerProcessor.cancel(str, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationEngine = AutomationEngine.this;
            this.label = 4;
            if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object cancelSchedules(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new C03624(str, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$cancelSchedulesWith$2, reason: invalid class name and case insensitive filesystem */
    static final class C03632 extends SuspendLambda implements Function2 {
        final /* synthetic */ AutomationSchedule.ScheduleType $type;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03632(AutomationSchedule.ScheduleType scheduleType, Continuation continuation) {
            super(2, continuation);
            this.$type = scheduleType;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03632(this.$type, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:25:0x0071  */
        /* JADX WARN: Code duplicated, block: B:27:0x007f  */
        /* JADX WARN: Code duplicated, block: B:29:0x0083  */
        /* JADX WARN: Code duplicated, block: B:30:0x0085  */
        /* JADX WARN: Code duplicated, block: B:31:0x008a  */
        /* JADX WARN: Code duplicated, block: B:33:0x008e  */
        /* JADX WARN: Code duplicated, block: B:36:0x0093  */
        /* JADX WARN: Code duplicated, block: B:37:0x0098  */
        /* JADX WARN: Code duplicated, block: B:39:0x009c  */
        /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:49:0x00c1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:53:0x00d3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:0x00de A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x00ab A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x00a7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x006b A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            AutomationSchedule.ScheduleType scheduleType;
            ArrayList arrayList;
            ScheduleStoreInterface scheduleStoreInterface;
            List<String> list;
            AutomationSchedule.ScheduleData data;
            String identifier;
            AutomationTriggerProcessor automationTriggerProcessor;
            AutomationEngine automationEngine;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AutomationEngine automationEngine2 = AutomationEngine.this;
                this.label = 1;
                if (automationEngine2.waitForScheduleRestore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    scheduleType = this.$type;
                    arrayList = new ArrayList();
                    for (AutomationSchedule automationSchedule : (Iterable) obj) {
                        data = automationSchedule.getData();
                        if (data instanceof AutomationSchedule.ScheduleData.Actions) {
                            if (scheduleType != AutomationSchedule.ScheduleType.ACTIONS) {
                                identifier = null;
                            } else {
                                identifier = automationSchedule.getIdentifier();
                            }
                        } else if (data instanceof AutomationSchedule.ScheduleData.Deferred) {
                            if (scheduleType != AutomationSchedule.ScheduleType.DEFERRED) {
                                identifier = null;
                            } else {
                                identifier = automationSchedule.getIdentifier();
                            }
                        } else if (data instanceof AutomationSchedule.ScheduleData.InAppMessageData) {
                            if (scheduleType != AutomationSchedule.ScheduleType.IN_APP_MESSAGE) {
                                identifier = null;
                            } else {
                                identifier = automationSchedule.getIdentifier();
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (identifier != null) {
                            arrayList.add(identifier);
                        }
                    }
                    scheduleStoreInterface = AutomationEngine.this.store;
                    this.L$0 = arrayList;
                    this.label = 3;
                    if (scheduleStoreInterface.deleteSchedules((List<String>) arrayList, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = arrayList;
                    automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
                    this.L$0 = null;
                    this.label = 4;
                    if (automationTriggerProcessor.cancel(list, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationEngine = AutomationEngine.this;
                    this.label = 5;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
                    this.L$0 = null;
                    this.label = 4;
                    if (automationTriggerProcessor.cancel(list, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationEngine = AutomationEngine.this;
                    this.label = 5;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 4) {
                    ResultKt.throwOnFailure(obj);
                    automationEngine = AutomationEngine.this;
                    this.label = 5;
                    if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final AutomationSchedule.ScheduleType scheduleType2 = this.$type;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.cancelSchedulesWith.2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final String invoke() {
                    return "Cancelling schedules with type " + scheduleType2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
                }
            }, 1, (Object) null);
            AutomationEngine automationEngine3 = AutomationEngine.this;
            this.label = 2;
            obj = automationEngine3.getSchedules(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            scheduleType = this.$type;
            arrayList = new ArrayList();
            while (r11.hasNext()) {
                data = automationSchedule.getData();
                if (data instanceof AutomationSchedule.ScheduleData.Actions) {
                    if (scheduleType != AutomationSchedule.ScheduleType.ACTIONS) {
                        identifier = null;
                    } else {
                        identifier = automationSchedule.getIdentifier();
                    }
                } else if (data instanceof AutomationSchedule.ScheduleData.Deferred) {
                    if (scheduleType != AutomationSchedule.ScheduleType.DEFERRED) {
                        identifier = null;
                    } else {
                        identifier = automationSchedule.getIdentifier();
                    }
                } else if (data instanceof AutomationSchedule.ScheduleData.InAppMessageData) {
                    if (scheduleType != AutomationSchedule.ScheduleType.IN_APP_MESSAGE) {
                        identifier = null;
                    } else {
                        identifier = automationSchedule.getIdentifier();
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (identifier != null) {
                    arrayList.add(identifier);
                }
            }
            scheduleStoreInterface = AutomationEngine.this.store;
            this.L$0 = arrayList;
            this.label = 3;
            if (scheduleStoreInterface.deleteSchedules((List<String>) arrayList, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            automationTriggerProcessor = AutomationEngine.this.triggerProcessor;
            this.L$0 = null;
            this.label = 4;
            if (automationTriggerProcessor.cancel(list, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationEngine = AutomationEngine.this;
            this.label = 5;
            if (automationEngine.cancelPreprocessDelayJobs(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object cancelSchedulesWith(@NotNull AutomationSchedule.ScheduleType scheduleType, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new C03632(scheduleType, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$getSchedules$2, reason: invalid class name and case insensitive filesystem */
    static final class C03732 extends SuspendLambda implements Function2 {
        int label;

        C03732(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03732(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScheduleStoreInterface scheduleStoreInterface = AutomationEngine.this.store;
                this.label = 1;
                obj = scheduleStoreInterface.getSchedules(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AutomationEngine automationEngine = AutomationEngine.this;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (!((AutomationScheduleData) obj2).shouldDelete$urbanairship_automation_release(automationEngine.clock.currentTimeMillis())) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AutomationScheduleData) it.next()).getSchedule());
            }
            return arrayList2;
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object getSchedules(@NotNull Continuation<? super List<AutomationSchedule>> continuation) {
        return BuildersKt.withContext(this.dispatcher, new C03732(null), continuation);
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$getSchedule$2, reason: invalid class name and case insensitive filesystem */
    static final class C03722 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $identifier;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03722(String str, Continuation continuation) {
            super(2, continuation);
            this.$identifier = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03722(this.$identifier, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScheduleStoreInterface scheduleStoreInterface = AutomationEngine.this.store;
                String str = this.$identifier;
                this.label = 1;
                obj = scheduleStoreInterface.getSchedule(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AutomationScheduleData automationScheduleData = (AutomationScheduleData) obj;
            if (automationScheduleData == null || automationScheduleData.isExpired$urbanairship_automation_release(AutomationEngine.this.clock.currentTimeMillis())) {
                return null;
            }
            return automationScheduleData.getSchedule();
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object getSchedule(@NotNull String str, @NotNull Continuation<? super AutomationSchedule> continuation) {
        return BuildersKt.withContext(this.dispatcher, new C03722(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$getSchedules$4, reason: invalid class name and case insensitive filesystem */
    static final class C03744 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $group;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03744(String str, Continuation continuation) {
            super(2, continuation);
            this.$group = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03744(this.$group, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = AutomationEngine.this.clock.currentTimeMillis();
                ScheduleStoreInterface scheduleStoreInterface = AutomationEngine.this.store;
                String str = this.$group;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = scheduleStoreInterface.getSchedules(str, (Continuation<? super List<AutomationScheduleData>>) this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (!((AutomationScheduleData) obj2).isExpired$urbanairship_automation_release(j)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AutomationScheduleData) it.next()).getSchedule());
            }
            return CollectionsKt.toList(arrayList2);
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationEngineInterface
    @Nullable
    public Object getSchedules(@NotNull String str, @NotNull Continuation<? super List<AutomationSchedule>> continuation) {
        return BuildersKt.withContext(this.dispatcher, new C03744(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object updateState(String str, Function1 function1, Continuation continuation) {
        C03941 c03941;
        if (continuation instanceof C03941) {
            c03941 = (C03941) continuation;
            int i = c03941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03941.label = i - Integer.MIN_VALUE;
            } else {
                c03941 = new C03941(continuation);
            }
        } else {
            c03941 = new C03941(continuation);
        }
        Object objUpdateSchedule = c03941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03941.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUpdateSchedule);
            ScheduleStoreInterface scheduleStoreInterface = this.store;
            c03941.L$0 = this;
            c03941.L$1 = str;
            c03941.label = 1;
            objUpdateSchedule = scheduleStoreInterface.updateSchedule(str, function1, c03941);
            if (objUpdateSchedule == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AutomationScheduleData automationScheduleData = (AutomationScheduleData) c03941.L$0;
                ResultKt.throwOnFailure(objUpdateSchedule);
                return automationScheduleData;
            }
            str = (String) c03941.L$1;
            this = (AutomationEngine) c03941.L$0;
            ResultKt.throwOnFailure(objUpdateSchedule);
        }
        AutomationScheduleData automationScheduleData2 = (AutomationScheduleData) objUpdateSchedule;
        if (automationScheduleData2 == null) {
            return null;
        }
        AutomationTriggerProcessor automationTriggerProcessor = this.triggerProcessor;
        AutomationScheduleState scheduleState = automationScheduleData2.getScheduleState();
        c03941.L$0 = automationScheduleData2;
        c03941.L$1 = null;
        c03941.label = 2;
        return automationTriggerProcessor.updateScheduleState(str, scheduleState, c03941) == coroutine_suspended ? coroutine_suspended : automationScheduleData2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf A[Catch: Exception -> 0x0039, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:15:0x0034, B:22:0x004d, B:36:0x0094, B:26:0x0060, B:42:0x00bb, B:44:0x00bf, B:29:0x006d, B:33:0x007e, B:39:0x00a5), top: B:50:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processTriggerResult(final TriggerResult triggerResult, Continuation continuation) {
        C03821 c03821;
        AutomationScheduleData automationScheduleData;
        AutomationPreparer automationPreparer;
        AutomationSchedule schedule;
        String scheduleId;
        if (continuation instanceof C03821) {
            c03821 = (C03821) continuation;
            int i = c03821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03821.label = i - Integer.MIN_VALUE;
            } else {
                c03821 = new C03821(continuation);
            }
        } else {
            c03821 = new C03821(continuation);
        }
        Object objUpdateState = c03821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03821.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objUpdateState);
                final long jCurrentTimeMillis = this.clock.currentTimeMillis();
                int i3 = WhenMappings.$EnumSwitchMapping$0[triggerResult.getTriggerExecutionType().ordinal()];
                if (i3 == 1) {
                    String scheduleId2 = triggerResult.getScheduleId();
                    Function1 function1 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$processTriggerResult$data$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData2) {
                            Intrinsics.checkNotNullParameter(automationScheduleData2, "it");
                            return automationScheduleData2.executionCancelled$urbanairship_automation_release(jCurrentTimeMillis);
                        }
                    };
                    c03821.L$0 = this;
                    c03821.L$1 = triggerResult;
                    c03821.label = 1;
                    objUpdateState = updateState(scheduleId2, function1, c03821);
                    if (objUpdateState == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationScheduleData = (AutomationScheduleData) objUpdateState;
                    if (automationScheduleData != null) {
                        automationPreparer = this.preparer;
                        schedule = automationScheduleData.getSchedule();
                        c03821.L$0 = triggerResult;
                        c03821.L$1 = null;
                        c03821.label = 2;
                        if (automationPreparer.cancelled(schedule, c03821) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (i3 == 2) {
                    String scheduleId3 = triggerResult.getScheduleId();
                    Function1 function2 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggerResult.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData2) {
                            Intrinsics.checkNotNullParameter(automationScheduleData2, "it");
                            return automationScheduleData2.triggered$urbanairship_automation_release(triggerResult.getTriggerInfo(), jCurrentTimeMillis);
                        }
                    };
                    c03821.L$0 = this;
                    c03821.L$1 = triggerResult;
                    c03821.label = 3;
                    if (updateState(scheduleId3, function2, c03821) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    scheduleId = triggerResult.getScheduleId();
                    c03821.L$0 = triggerResult;
                    c03821.L$1 = null;
                    c03821.label = 4;
                    if (this.startTaskToProcessTriggeredSchedule(scheduleId, c03821) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i2 != 1) {
                if (i2 == 2) {
                } else if (i2 == 3) {
                    triggerResult = (TriggerResult) c03821.L$1;
                    this = (AutomationEngine) c03821.L$0;
                    ResultKt.throwOnFailure(objUpdateState);
                    scheduleId = triggerResult.getScheduleId();
                    c03821.L$0 = triggerResult;
                    c03821.L$1 = null;
                    c03821.label = 4;
                    if (this.startTaskToProcessTriggeredSchedule(scheduleId, c03821) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(objUpdateState);
            } else {
                triggerResult = (TriggerResult) c03821.L$1;
                this = (AutomationEngine) c03821.L$0;
                ResultKt.throwOnFailure(objUpdateState);
                automationScheduleData = (AutomationScheduleData) objUpdateState;
                if (automationScheduleData != null) {
                    automationPreparer = this.preparer;
                    schedule = automationScheduleData.getSchedule();
                    c03821.L$0 = triggerResult;
                    c03821.L$1 = null;
                    c03821.label = 2;
                    if (automationPreparer.cancelled(schedule, c03821) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggerResult.4
                {
                    super(0);
                }

                public final String invoke() {
                    return "Failed to process trigger result " + triggerResult;
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x011a  */
    /* JADX WARN: Code duplicated, block: B:38:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x01cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01da  */
    /* JADX WARN: Code duplicated, block: B:68:0x01df  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01dd -> B:71:0x01fb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01f8 -> B:71:0x01fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object restoreSchedules(kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instruction units count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.automation.engine.AutomationEngine.restoreSchedules(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$startTaskToProcessTriggeredSchedule$2, reason: invalid class name and case insensitive filesystem */
    static final class C03922 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $scheduleId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03922(String str, Continuation continuation) {
            super(2, continuation);
            this.$scheduleId = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AutomationEngine.this.new C03922(this.$scheduleId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final String str = this.$scheduleId;
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.startTaskToProcessTriggeredSchedule.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final String invoke() {
                        return "Processing triggered schedule " + str;
                    }
                }, 1, (Object) null);
                AutomationEngine automationEngine = AutomationEngine.this;
                String str2 = this.$scheduleId;
                this.label = 1;
                if (automationEngine.processTriggeredSchedule(str2, this) == coroutine_suspended) {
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
    public final Object startTaskToProcessTriggeredSchedule(String str, Continuation continuation) {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C03922(str, null), 3, (Object) null);
        Object objYield = YieldKt.yield(continuation);
        return objYield == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYield : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:61:0x017d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0181  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0192  */
    /* JADX WARN: Code duplicated, block: B:70:0x0197  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processTriggeredSchedule(String str, Continuation continuation) throws NoWhenBranchMatchedException {
        C03851 c03851;
        AutomationEngine automationEngine;
        final String str2;
        final AutomationScheduleData automationScheduleData;
        Object objPreprocessDelay;
        final String str3;
        final AutomationScheduleData automationScheduleData2;
        AutomationEngine automationEngine2;
        AutomationEngine automationEngine3;
        AutomationPreparer automationPreparer;
        AutomationSchedule schedule;
        PreparedData preparedData;
        if (continuation instanceof C03851) {
            c03851 = (C03851) continuation;
            int i = c03851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03851.label = i - Integer.MIN_VALUE;
            } else {
                c03851 = new C03851(continuation);
            }
        } else {
            c03851 = new C03851(continuation);
        }
        Object schedule2 = c03851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c03851.label) {
            case 0:
                ResultKt.throwOnFailure(schedule2);
                if (((Boolean) this.isExecutionPaused.getValue()).booleanValue()) {
                    MutableStateFlow mutableStateFlow = this.isExecutionPaused;
                    C03862 c03862 = new C03862(null);
                    c03851.L$0 = this;
                    c03851.L$1 = str;
                    c03851.label = 1;
                    if (FlowKt.first(mutableStateFlow, c03862, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ScheduleStoreInterface scheduleStoreInterface = this.store;
                c03851.L$0 = this;
                c03851.L$1 = str;
                c03851.label = 2;
                schedule2 = scheduleStoreInterface.getSchedule(str, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str4 = str;
                automationEngine = this;
                str2 = str4;
                automationScheduleData = (AutomationScheduleData) schedule2;
                if (automationScheduleData == null) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + str2 + ", no longer in database.";
                        }
                    }, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData.isInState$urbanairship_automation_release(CollectionsKt.listOf(AutomationScheduleState.TRIGGERED))) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.4
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData + ", no longer triggered.";
                        }
                    }, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine;
                c03851.L$1 = str2;
                c03851.L$2 = automationScheduleData;
                c03851.label = 3;
                objPreprocessDelay = automationEngine.preprocessDelay(automationScheduleData, c03851);
                if (objPreprocessDelay == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AutomationEngine automationEngine4 = automationEngine;
                str3 = str2;
                automationScheduleData2 = automationScheduleData;
                schedule2 = objPreprocessDelay;
                automationEngine2 = automationEngine4;
                if (!((Boolean) schedule2).booleanValue()) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.5
                        public final String invoke() {
                            return "Preprocessing delay interrupted, retrying";
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = automationEngine2;
                    c03851.L$1 = str3;
                    c03851.L$2 = automationScheduleData2;
                    c03851.label = 4;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ScheduleStoreInterface scheduleStoreInterface2 = automationEngine2.store;
                c03851.L$0 = automationEngine2;
                c03851.L$1 = str3;
                c03851.L$2 = automationScheduleData2;
                c03851.label = 5;
                schedule2 = scheduleStoreInterface2.getSchedule(str3, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!Intrinsics.areEqual(schedule2, automationScheduleData2)) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Trigger data has changed since preprocessing, retrying " + str3;
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 6;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData2.isActive$urbanairship_automation_release(automationEngine2.clock.currentTimeMillis())) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.7
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData2 + ", no longer active.";
                        }
                    }, 1, (Object) null);
                    automationPreparer = automationEngine2.preparer;
                    schedule = automationScheduleData2.getSchedule();
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 7;
                    if (automationPreparer.cancelled(schedule, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine2;
                c03851.L$1 = null;
                c03851.L$2 = null;
                c03851.label = 8;
                schedule2 = automationEngine2.prepareSchedule(automationScheduleData2, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                automationEngine3 = automationEngine2;
                preparedData = (PreparedData) schedule2;
                if (preparedData != null) {
                    c03851.L$0 = null;
                    c03851.label = 9;
                    if (automationEngine3.processPrepared(preparedData, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                str = (String) c03851.L$1;
                this = (AutomationEngine) c03851.L$0;
                ResultKt.throwOnFailure(schedule2);
                ScheduleStoreInterface scheduleStoreInterface3 = this.store;
                c03851.L$0 = this;
                c03851.L$1 = str;
                c03851.label = 2;
                schedule2 = scheduleStoreInterface3.getSchedule(str, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str5 = str;
                automationEngine = this;
                str2 = str5;
                automationScheduleData = (AutomationScheduleData) schedule2;
                if (automationScheduleData == null) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + str2 + ", no longer in database.";
                        }
                    }, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData.isInState$urbanairship_automation_release(CollectionsKt.listOf(AutomationScheduleState.TRIGGERED))) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.4
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData + ", no longer triggered.";
                        }
                    }, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine;
                c03851.L$1 = str2;
                c03851.L$2 = automationScheduleData;
                c03851.label = 3;
                objPreprocessDelay = automationEngine.preprocessDelay(automationScheduleData, c03851);
                if (objPreprocessDelay == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AutomationEngine automationEngine5 = automationEngine;
                str3 = str2;
                automationScheduleData2 = automationScheduleData;
                schedule2 = objPreprocessDelay;
                automationEngine2 = automationEngine5;
                if (!((Boolean) schedule2).booleanValue()) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.5
                        public final String invoke() {
                            return "Preprocessing delay interrupted, retrying";
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = automationEngine2;
                    c03851.L$1 = str3;
                    c03851.L$2 = automationScheduleData2;
                    c03851.label = 4;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ScheduleStoreInterface scheduleStoreInterface4 = automationEngine2.store;
                c03851.L$0 = automationEngine2;
                c03851.L$1 = str3;
                c03851.L$2 = automationScheduleData2;
                c03851.label = 5;
                schedule2 = scheduleStoreInterface4.getSchedule(str3, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!Intrinsics.areEqual(schedule2, automationScheduleData2)) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Trigger data has changed since preprocessing, retrying " + str3;
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 6;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData2.isActive$urbanairship_automation_release(automationEngine2.clock.currentTimeMillis())) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.7
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData2 + ", no longer active.";
                        }
                    }, 1, (Object) null);
                    automationPreparer = automationEngine2.preparer;
                    schedule = automationScheduleData2.getSchedule();
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 7;
                    if (automationPreparer.cancelled(schedule, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine2;
                c03851.L$1 = null;
                c03851.L$2 = null;
                c03851.label = 8;
                schedule2 = automationEngine2.prepareSchedule(automationScheduleData2, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                automationEngine3 = automationEngine2;
                preparedData = (PreparedData) schedule2;
                if (preparedData != null) {
                    c03851.L$0 = null;
                    c03851.label = 9;
                    if (automationEngine3.processPrepared(preparedData, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 2:
                str2 = (String) c03851.L$1;
                automationEngine = (AutomationEngine) c03851.L$0;
                ResultKt.throwOnFailure(schedule2);
                automationScheduleData = (AutomationScheduleData) schedule2;
                if (automationScheduleData == null) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + str2 + ", no longer in database.";
                        }
                    }, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData.isInState$urbanairship_automation_release(CollectionsKt.listOf(AutomationScheduleState.TRIGGERED))) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.4
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData + ", no longer triggered.";
                        }
                    }, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine;
                c03851.L$1 = str2;
                c03851.L$2 = automationScheduleData;
                c03851.label = 3;
                objPreprocessDelay = automationEngine.preprocessDelay(automationScheduleData, c03851);
                if (objPreprocessDelay == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AutomationEngine automationEngine6 = automationEngine;
                str3 = str2;
                automationScheduleData2 = automationScheduleData;
                schedule2 = objPreprocessDelay;
                automationEngine2 = automationEngine6;
                if (!((Boolean) schedule2).booleanValue()) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.5
                        public final String invoke() {
                            return "Preprocessing delay interrupted, retrying";
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = automationEngine2;
                    c03851.L$1 = str3;
                    c03851.L$2 = automationScheduleData2;
                    c03851.label = 4;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ScheduleStoreInterface scheduleStoreInterface5 = automationEngine2.store;
                c03851.L$0 = automationEngine2;
                c03851.L$1 = str3;
                c03851.L$2 = automationScheduleData2;
                c03851.label = 5;
                schedule2 = scheduleStoreInterface5.getSchedule(str3, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!Intrinsics.areEqual(schedule2, automationScheduleData2)) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Trigger data has changed since preprocessing, retrying " + str3;
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 6;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData2.isActive$urbanairship_automation_release(automationEngine2.clock.currentTimeMillis())) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.7
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData2 + ", no longer active.";
                        }
                    }, 1, (Object) null);
                    automationPreparer = automationEngine2.preparer;
                    schedule = automationScheduleData2.getSchedule();
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 7;
                    if (automationPreparer.cancelled(schedule, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine2;
                c03851.L$1 = null;
                c03851.L$2 = null;
                c03851.label = 8;
                schedule2 = automationEngine2.prepareSchedule(automationScheduleData2, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                automationEngine3 = automationEngine2;
                preparedData = (PreparedData) schedule2;
                if (preparedData != null) {
                    c03851.L$0 = null;
                    c03851.label = 9;
                    if (automationEngine3.processPrepared(preparedData, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 3:
                automationScheduleData2 = (AutomationScheduleData) c03851.L$2;
                str3 = (String) c03851.L$1;
                automationEngine2 = (AutomationEngine) c03851.L$0;
                ResultKt.throwOnFailure(schedule2);
                if (!((Boolean) schedule2).booleanValue()) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.5
                        public final String invoke() {
                            return "Preprocessing delay interrupted, retrying";
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = automationEngine2;
                    c03851.L$1 = str3;
                    c03851.L$2 = automationScheduleData2;
                    c03851.label = 4;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ScheduleStoreInterface scheduleStoreInterface6 = automationEngine2.store;
                c03851.L$0 = automationEngine2;
                c03851.L$1 = str3;
                c03851.L$2 = automationScheduleData2;
                c03851.label = 5;
                schedule2 = scheduleStoreInterface6.getSchedule(str3, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!Intrinsics.areEqual(schedule2, automationScheduleData2)) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Trigger data has changed since preprocessing, retrying " + str3;
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 6;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData2.isActive$urbanairship_automation_release(automationEngine2.clock.currentTimeMillis())) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.7
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData2 + ", no longer active.";
                        }
                    }, 1, (Object) null);
                    automationPreparer = automationEngine2.preparer;
                    schedule = automationScheduleData2.getSchedule();
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 7;
                    if (automationPreparer.cancelled(schedule, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine2;
                c03851.L$1 = null;
                c03851.L$2 = null;
                c03851.label = 8;
                schedule2 = automationEngine2.prepareSchedule(automationScheduleData2, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                automationEngine3 = automationEngine2;
                preparedData = (PreparedData) schedule2;
                if (preparedData != null) {
                    c03851.L$0 = null;
                    c03851.label = 9;
                    if (automationEngine3.processPrepared(preparedData, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 4:
                automationScheduleData2 = (AutomationScheduleData) c03851.L$2;
                str3 = (String) c03851.L$1;
                automationEngine2 = (AutomationEngine) c03851.L$0;
                ResultKt.throwOnFailure(schedule2);
                ScheduleStoreInterface scheduleStoreInterface7 = automationEngine2.store;
                c03851.L$0 = automationEngine2;
                c03851.L$1 = str3;
                c03851.L$2 = automationScheduleData2;
                c03851.label = 5;
                schedule2 = scheduleStoreInterface7.getSchedule(str3, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!Intrinsics.areEqual(schedule2, automationScheduleData2)) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Trigger data has changed since preprocessing, retrying " + str3;
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 6;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData2.isActive$urbanairship_automation_release(automationEngine2.clock.currentTimeMillis())) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.7
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData2 + ", no longer active.";
                        }
                    }, 1, (Object) null);
                    automationPreparer = automationEngine2.preparer;
                    schedule = automationScheduleData2.getSchedule();
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 7;
                    if (automationPreparer.cancelled(schedule, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine2;
                c03851.L$1 = null;
                c03851.L$2 = null;
                c03851.label = 8;
                schedule2 = automationEngine2.prepareSchedule(automationScheduleData2, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                automationEngine3 = automationEngine2;
                preparedData = (PreparedData) schedule2;
                if (preparedData != null) {
                    c03851.L$0 = null;
                    c03851.label = 9;
                    if (automationEngine3.processPrepared(preparedData, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 5:
                automationScheduleData2 = (AutomationScheduleData) c03851.L$2;
                str3 = (String) c03851.L$1;
                automationEngine2 = (AutomationEngine) c03851.L$0;
                ResultKt.throwOnFailure(schedule2);
                if (!Intrinsics.areEqual(schedule2, automationScheduleData2)) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Trigger data has changed since preprocessing, retrying " + str3;
                        }
                    }, 1, (Object) null);
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 6;
                    if (automationEngine2.processTriggeredSchedule(str3, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (!automationScheduleData2.isActive$urbanairship_automation_release(automationEngine2.clock.currentTimeMillis())) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processTriggeredSchedule.7
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Aborting processing schedule " + automationScheduleData2 + ", no longer active.";
                        }
                    }, 1, (Object) null);
                    automationPreparer = automationEngine2.preparer;
                    schedule = automationScheduleData2.getSchedule();
                    c03851.L$0 = null;
                    c03851.L$1 = null;
                    c03851.L$2 = null;
                    c03851.label = 7;
                    if (automationPreparer.cancelled(schedule, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                c03851.L$0 = automationEngine2;
                c03851.L$1 = null;
                c03851.L$2 = null;
                c03851.label = 8;
                schedule2 = automationEngine2.prepareSchedule(automationScheduleData2, c03851);
                if (schedule2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                automationEngine3 = automationEngine2;
                preparedData = (PreparedData) schedule2;
                if (preparedData != null) {
                    c03851.L$0 = null;
                    c03851.label = 9;
                    if (automationEngine3.processPrepared(preparedData, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(schedule2);
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(schedule2);
                return Unit.INSTANCE;
            case 8:
                automationEngine3 = (AutomationEngine) c03851.L$0;
                ResultKt.throwOnFailure(schedule2);
                preparedData = (PreparedData) schedule2;
                if (preparedData != null) {
                    c03851.L$0 = null;
                    c03851.label = 9;
                    if (automationEngine3.processPrepared(preparedData, c03851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 9:
                ResultKt.throwOnFailure(schedule2);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$processTriggeredSchedule$2, reason: invalid class name and case insensitive filesystem */
    static final class C03862 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        C03862(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            C03862 c03862 = new C03862(continuation);
            c03862.Z$0 = ((Boolean) obj).booleanValue();
            return c03862;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        public final Object invoke(boolean z, Continuation continuation) {
            return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!this.Z$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processPrepared(PreparedData preparedData, Continuation continuation) {
        C03811 c03811;
        final AutomationEngine automationEngine;
        PreparedData preparedData2;
        MutableStateFlow mutableStateFlow;
        Object value;
        Set mutableSet;
        AutomationScheduleData automationScheduleData;
        AutomationScheduleState scheduleState;
        AutomationPreparer automationPreparer;
        AutomationSchedule schedule;
        String scheduleId;
        if (continuation instanceof C03811) {
            c03811 = (C03811) continuation;
            int i = c03811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03811.label = i - Integer.MIN_VALUE;
            } else {
                c03811 = new C03811(continuation);
            }
        } else {
            c03811 = new C03811(continuation);
        }
        Object objCheckStillValid = c03811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03811.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCheckStillValid);
            c03811.L$0 = this;
            c03811.L$1 = preparedData;
            c03811.label = 1;
            if (waitForConditions(preparedData, c03811) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                preparedData = (PreparedData) c03811.L$1;
                this = (AutomationEngine) c03811.L$0;
                ResultKt.throwOnFailure(objCheckStillValid);
            } else if (i2 == 2) {
                preparedData2 = (PreparedData) c03811.L$1;
                automationEngine = (AutomationEngine) c03811.L$0;
                ResultKt.throwOnFailure(objCheckStillValid);
                if (!((Boolean) objCheckStillValid).booleanValue()) {
                    String scheduleId2 = preparedData2.getScheduleId();
                    Function1 function1 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$processPrepared$updated$1
                        {
                            super(1);
                        }

                        public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData2) {
                            Intrinsics.checkNotNullParameter(automationScheduleData2, "it");
                            return automationScheduleData2.executionInvalidated$urbanairship_automation_release(this.this$0.clock.currentTimeMillis());
                        }
                    };
                    c03811.L$0 = automationEngine;
                    c03811.L$1 = preparedData2;
                    c03811.label = 3;
                    objCheckStillValid = automationEngine.updateState(scheduleId2, function1, c03811);
                    if (objCheckStillValid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationScheduleData = (AutomationScheduleData) objCheckStillValid;
                    if (automationScheduleData != null) {
                        scheduleState = automationScheduleData.getScheduleState();
                    } else {
                        scheduleState = null;
                    }
                    if (scheduleState == AutomationScheduleState.TRIGGERED) {
                        scheduleId = preparedData2.getScheduleId();
                        c03811.L$0 = null;
                        c03811.L$1 = null;
                        c03811.label = 4;
                        if (automationEngine.startTaskToProcessTriggeredSchedule(scheduleId, c03811) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        automationPreparer = automationEngine.preparer;
                        schedule = preparedData2.getSchedule().getSchedule();
                        c03811.L$0 = null;
                        c03811.L$1 = null;
                        c03811.label = 5;
                        if (automationPreparer.cancelled(schedule, c03811) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    mutableStateFlow = automationEngine.pendingExecution;
                    do {
                        value = mutableStateFlow.getValue();
                        mutableSet = CollectionsKt.toMutableSet((Set) value);
                        mutableSet.add(preparedData2);
                    } while (!mutableStateFlow.compareAndSet(value, mutableSet));
                    return Unit.INSTANCE;
                }
            } else if (i2 == 3) {
                preparedData2 = (PreparedData) c03811.L$1;
                automationEngine = (AutomationEngine) c03811.L$0;
                ResultKt.throwOnFailure(objCheckStillValid);
                automationScheduleData = (AutomationScheduleData) objCheckStillValid;
                if (automationScheduleData != null) {
                    scheduleState = automationScheduleData.getScheduleState();
                } else {
                    scheduleState = null;
                }
                if (scheduleState == AutomationScheduleState.TRIGGERED) {
                    scheduleId = preparedData2.getScheduleId();
                    c03811.L$0 = null;
                    c03811.L$1 = null;
                    c03811.label = 4;
                    if (automationEngine.startTaskToProcessTriggeredSchedule(scheduleId, c03811) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    automationPreparer = automationEngine.preparer;
                    schedule = preparedData2.getSchedule().getSchedule();
                    c03811.L$0 = null;
                    c03811.L$1 = null;
                    c03811.label = 5;
                    if (automationPreparer.cancelled(schedule, c03811) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 4 && i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCheckStillValid);
            }
            return Unit.INSTANCE;
        }
        c03811.L$0 = this;
        c03811.L$1 = preparedData;
        c03811.label = 2;
        objCheckStillValid = this.checkStillValid(preparedData, c03811);
        if (objCheckStillValid == coroutine_suspended) {
            return coroutine_suspended;
        }
        PreparedData preparedData3 = preparedData;
        automationEngine = this;
        preparedData2 = preparedData3;
        if (!((Boolean) objCheckStillValid).booleanValue()) {
            String scheduleId3 = preparedData2.getScheduleId();
            Function1 function2 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$processPrepared$updated$1
                {
                    super(1);
                }

                public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData2) {
                    Intrinsics.checkNotNullParameter(automationScheduleData2, "it");
                    return automationScheduleData2.executionInvalidated$urbanairship_automation_release(this.this$0.clock.currentTimeMillis());
                }
            };
            c03811.L$0 = automationEngine;
            c03811.L$1 = preparedData2;
            c03811.label = 3;
            objCheckStillValid = automationEngine.updateState(scheduleId3, function2, c03811);
            if (objCheckStillValid == coroutine_suspended) {
                return coroutine_suspended;
            }
            automationScheduleData = (AutomationScheduleData) objCheckStillValid;
            if (automationScheduleData != null) {
                scheduleState = automationScheduleData.getScheduleState();
            } else {
                scheduleState = null;
            }
            if (scheduleState == AutomationScheduleState.TRIGGERED) {
                scheduleId = preparedData2.getScheduleId();
                c03811.L$0 = null;
                c03811.L$1 = null;
                c03811.label = 4;
                if (automationEngine.startTaskToProcessTriggeredSchedule(scheduleId, c03811) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                automationPreparer = automationEngine.preparer;
                schedule = preparedData2.getSchedule().getSchedule();
                c03811.L$0 = null;
                c03811.L$1 = null;
                c03811.label = 5;
                if (automationPreparer.cancelled(schedule, c03811) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        mutableStateFlow = automationEngine.pendingExecution;
        do {
            value = mutableStateFlow.getValue();
            mutableSet = CollectionsKt.toMutableSet((Set) value);
            mutableSet.add(preparedData2);
        } while (!mutableStateFlow.compareAndSet(value, mutableSet));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object processNextPendingExecution(Continuation continuation) {
        Object next;
        Object value;
        Set mutableSet;
        Iterator it = ((Iterable) this.pendingExecution.getValue()).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int priority = ((PreparedData) next).getPriority();
                do {
                    Object next2 = it.next();
                    int priority2 = ((PreparedData) next2).getPriority();
                    if (priority > priority2) {
                        next = next2;
                        priority = priority2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        final PreparedData preparedData = (PreparedData) next;
        if (preparedData == null) {
            return Unit.INSTANCE;
        }
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processNextPendingExecution.2
            {
                super(0);
            }

            public final String invoke() {
                return "Processing next pending schedule for execution: " + preparedData.getSchedule();
            }
        }, 1, (Object) null);
        MutableStateFlow mutableStateFlow = this.pendingExecution;
        do {
            value = mutableStateFlow.getValue();
            mutableSet = CollectionsKt.toMutableSet((Set) value);
            mutableSet.remove(preparedData);
        } while (!mutableStateFlow.compareAndSet(value, mutableSet));
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boxing.boxBoolean(false));
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C03804(MutableStateFlow, this, preparedData, null), 3, (Object) null);
        Object objFirst = FlowKt.first(MutableStateFlow, new AnonymousClass5(null), continuation);
        return objFirst == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$processNextPendingExecution$4, reason: invalid class name and case insensitive filesystem */
    static final class C03804 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableStateFlow $jobRan;
        final /* synthetic */ PreparedData $next;
        int label;
        final /* synthetic */ AutomationEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03804(MutableStateFlow mutableStateFlow, AutomationEngine automationEngine, PreparedData preparedData, Continuation continuation) {
            super(2, continuation);
            this.$jobRan = mutableStateFlow;
            this.this$0 = automationEngine;
            this.$next = preparedData;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new C03804(this.$jobRan, this.this$0, this.$next, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$processNextPendingExecution$4$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableStateFlow $jobRan;
            final /* synthetic */ PreparedData $next;
            int label;
            final /* synthetic */ AutomationEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MutableStateFlow mutableStateFlow, AutomationEngine automationEngine, PreparedData preparedData, Continuation continuation) {
                super(2, continuation);
                this.$jobRan = mutableStateFlow;
                this.this$0 = automationEngine;
                this.$next = preparedData;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$jobRan, this.this$0, this.$next, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object value;
                final boolean zBooleanValue;
                MutableStateFlow mutableStateFlow;
                PreparedData preparedData;
                Object value2;
                Set mutableSet;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow2 = this.$jobRan;
                    do {
                        value = mutableStateFlow2.getValue();
                        ((Boolean) value).booleanValue();
                    } while (!mutableStateFlow2.compareAndSet(value, Boxing.boxBoolean(true)));
                    AutomationEngine automationEngine = this.this$0;
                    PreparedData preparedData2 = this.$next;
                    this.label = 1;
                    obj = automationEngine.checkStillValid(preparedData2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        final PreparedData preparedData3 = this.$next;
                        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processNextPendingExecution.4.1.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public final String invoke() {
                                return "Execution attempt finished " + preparedData3.getSchedule() + ", success: " + zBooleanValue;
                            }
                        }, 1, (Object) null);
                        if (!zBooleanValue) {
                            mutableStateFlow = this.this$0.pendingExecution;
                            preparedData = this.$next;
                            do {
                                value2 = mutableStateFlow.getValue();
                                mutableSet = CollectionsKt.toMutableSet((Set) value2);
                                mutableSet.add(preparedData);
                            } while (!mutableStateFlow.compareAndSet(value2, mutableSet));
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (!((Boolean) obj).booleanValue() || !this.this$0.delayProcessor.areConditionsMet(this.$next.getSchedule().getSchedule().getDelay())) {
                    final PreparedData preparedData4 = this.$next;
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processNextPendingExecution.4.1.2
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Schedule no loner ready for execution " + preparedData4.getSchedule();
                        }
                    }, 1, (Object) null);
                    AutomationEngine automationEngine2 = this.this$0;
                    PreparedData preparedData5 = this.$next;
                    this.label = 2;
                    if (automationEngine2.processPrepared(preparedData5, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    final PreparedData preparedData6 = this.$next;
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processNextPendingExecution.4.1.3
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Attempting to execute " + preparedData6.getSchedule();
                        }
                    }, 1, (Object) null);
                    AutomationEngine automationEngine3 = this.this$0;
                    AutomationScheduleData schedule = this.$next.getSchedule();
                    PreparedSchedule preparedSchedule = this.$next.getPreparedSchedule();
                    this.label = 3;
                    obj = automationEngine3.attemptExecute(schedule, preparedSchedule, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    final PreparedData preparedData7 = this.$next;
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.processNextPendingExecution.4.1.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Execution attempt finished " + preparedData7.getSchedule() + ", success: " + zBooleanValue;
                        }
                    }, 1, (Object) null);
                    if (!zBooleanValue) {
                        mutableStateFlow = this.this$0.pendingExecution;
                        preparedData = this.$next;
                        do {
                            value2 = mutableStateFlow.getValue();
                            mutableSet = CollectionsKt.toMutableSet((Set) value2);
                            mutableSet.add(preparedData);
                        } while (!mutableStateFlow.compareAndSet(value2, mutableSet));
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$jobRan, this.this$0, this.$next, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationEngine$processNextPendingExecution$5, reason: invalid class name */
    static final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(continuation);
            anonymousClass5.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass5;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        public final Object invoke(boolean z, Continuation continuation) {
            return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.Z$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkStillValid(final PreparedData preparedData, Continuation continuation) {
        C03681 c03681;
        if (continuation instanceof C03681) {
            c03681 = (C03681) continuation;
            int i = c03681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03681.label = i - Integer.MIN_VALUE;
            } else {
                c03681 = new C03681(continuation);
            }
        } else {
            c03681 = new C03681(continuation);
        }
        Object schedule = c03681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03681.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schedule);
            ScheduleStoreInterface scheduleStoreInterface = this.store;
            String scheduleId = preparedData.getScheduleId();
            c03681.L$0 = this;
            c03681.L$1 = preparedData;
            c03681.label = 1;
            schedule = scheduleStoreInterface.getSchedule(scheduleId, c03681);
            if (schedule == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            preparedData = (PreparedData) c03681.L$1;
            this = (AutomationEngine) c03681.L$0;
            ResultKt.throwOnFailure(schedule);
        }
        AutomationScheduleData automationScheduleData = (AutomationScheduleData) schedule;
        if (automationScheduleData == null || automationScheduleData.getScheduleState() != AutomationScheduleState.PREPARED || !Intrinsics.areEqual(automationScheduleData.getSchedule(), preparedData.getSchedule().getSchedule())) {
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.checkStillValid.2
                {
                    super(0);
                }

                public final String invoke() {
                    return "Prepared schedule no longer up to date, no longer valid " + preparedData.getSchedule();
                }
            }, 1, (Object) null);
            return Boxing.boxBoolean(false);
        }
        if (!preparedData.getSchedule().isActive$urbanairship_automation_release(this.clock.currentTimeMillis())) {
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.checkStillValid.3
                {
                    super(0);
                }

                public final String invoke() {
                    return "Prepared schedule no longer active, no longer valid " + preparedData.getSchedule();
                }
            }, 1, (Object) null);
            return Boxing.boxBoolean(false);
        }
        if (!this.executor.isValid(preparedData.getSchedule().getSchedule())) {
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.checkStillValid.4
                {
                    super(0);
                }

                public final String invoke() {
                    return "Prepared schedule no longer valid " + preparedData.getSchedule();
                }
            }, 1, (Object) null);
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object waitForConditions(final PreparedData preparedData, Continuation continuation) {
        C03961 c03961;
        if (continuation instanceof C03961) {
            c03961 = (C03961) continuation;
            int i = c03961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03961.label = i - Integer.MIN_VALUE;
            } else {
                c03961 = new C03961(continuation);
            }
        } else {
            c03961 = new C03961(continuation);
        }
        Object obj = c03961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03961.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TriggeringInfo triggerInfo = preparedData.getSchedule().getTriggerInfo();
            long date = triggerInfo != null ? triggerInfo.getDate() : preparedData.getSchedule().getScheduleStateChangeDate();
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.waitForConditions.2
                {
                    super(0);
                }

                public final String invoke() {
                    return "Waiting for delay conditions " + preparedData;
                }
            }, 1, (Object) null);
            AutomationDelayProcessorInterface automationDelayProcessorInterface = this.delayProcessor;
            AutomationDelay delay = preparedData.getSchedule().getSchedule().getDelay();
            c03961.L$0 = preparedData;
            c03961.label = 1;
            if (automationDelayProcessorInterface.process(delay, date, c03961) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            preparedData = (PreparedData) c03961.L$0;
            ResultKt.throwOnFailure(obj);
        }
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.waitForConditions.3
            {
                super(0);
            }

            public final String invoke() {
                return "Delay conditions met " + preparedData;
            }
        }, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object prepareSchedule(final AutomationScheduleData automationScheduleData, Continuation continuation) throws NoWhenBranchMatchedException {
        C03751 c03751;
        AutomationEngine automationEngine;
        SchedulePrepareResult schedulePrepareResult;
        AutomationScheduleData automationScheduleData2;
        String identifier;
        ScheduleStoreInterface scheduleStoreInterface;
        List<String> listListOf;
        if (continuation instanceof C03751) {
            c03751 = (C03751) continuation;
            int i = c03751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03751.label = i - Integer.MIN_VALUE;
            } else {
                c03751 = new C03751(continuation);
            }
        } else {
            c03751 = new C03751(continuation);
        }
        Object objPrepare = c03751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03751.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPrepare);
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.prepareSchedule.2
                {
                    super(0);
                }

                public final String invoke() {
                    return "Preparing schedule " + automationScheduleData;
                }
            }, 1, (Object) null);
            AutomationPreparer automationPreparer = this.preparer;
            AutomationSchedule schedule = automationScheduleData.getSchedule();
            TriggeringInfo triggerInfo = automationScheduleData.getTriggerInfo();
            DeferredTriggerContext context = triggerInfo != null ? triggerInfo.getContext() : null;
            String triggerSessionId = automationScheduleData.getTriggerSessionId();
            c03751.L$0 = this;
            c03751.L$1 = automationScheduleData;
            c03751.label = 1;
            objPrepare = automationPreparer.prepare(schedule, context, triggerSessionId, c03751);
            if (objPrepare == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                automationScheduleData = (AutomationScheduleData) c03751.L$1;
                this = (AutomationEngine) c03751.L$0;
                ResultKt.throwOnFailure(objPrepare);
            } else {
                if (i2 != 2) {
                    if (i2 != 3 && i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objPrepare);
                    return null;
                }
                schedulePrepareResult = (SchedulePrepareResult) c03751.L$2;
                automationScheduleData = (AutomationScheduleData) c03751.L$1;
                automationEngine = (AutomationEngine) c03751.L$0;
                ResultKt.throwOnFailure(objPrepare);
            }
            automationScheduleData2 = (AutomationScheduleData) objPrepare;
            if (automationScheduleData2 == null) {
                automationScheduleData2 = automationScheduleData;
            }
            if (Intrinsics.areEqual(schedulePrepareResult, SchedulePrepareResult.Cancel.INSTANCE)) {
                scheduleStoreInterface = automationEngine.store;
                listListOf = CollectionsKt.listOf(automationScheduleData.getSchedule().getIdentifier());
                c03751.L$0 = null;
                c03751.L$1 = null;
                c03751.L$2 = null;
                c03751.label = 3;
                if (scheduleStoreInterface.deleteSchedules(listListOf, (Continuation<? super Unit>) c03751) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
            if (schedulePrepareResult instanceof SchedulePrepareResult.Prepared) {
                return new PreparedData(automationScheduleData2, ((SchedulePrepareResult.Prepared) schedulePrepareResult).getSchedule());
            }
            if (!Intrinsics.areEqual(schedulePrepareResult, SchedulePrepareResult.Skip.INSTANCE) || Intrinsics.areEqual(schedulePrepareResult, SchedulePrepareResult.Penalize.INSTANCE)) {
                return null;
            }
            if (Intrinsics.areEqual(schedulePrepareResult, SchedulePrepareResult.Invalidate.INSTANCE)) {
                identifier = automationScheduleData.getSchedule().getIdentifier();
                c03751.L$0 = null;
                c03751.L$1 = null;
                c03751.L$2 = null;
                c03751.label = 4;
                if (automationEngine.startTaskToProcessTriggeredSchedule(identifier, c03751) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        final SchedulePrepareResult schedulePrepareResult2 = (SchedulePrepareResult) objPrepare;
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.prepareSchedule.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final String invoke() {
                return "Preparing schedule " + automationScheduleData + " result: " + schedulePrepareResult2;
            }
        }, 1, (Object) null);
        String identifier2 = automationScheduleData.getSchedule().getIdentifier();
        Function1 function1 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$prepareSchedule$updated$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData3) {
                Intrinsics.checkNotNullParameter(automationScheduleData3, "it");
                if (!automationScheduleData3.isInState$urbanairship_automation_release(CollectionsKt.listOf(AutomationScheduleState.TRIGGERED))) {
                    return automationScheduleData3;
                }
                SchedulePrepareResult schedulePrepareResult3 = schedulePrepareResult2;
                if (schedulePrepareResult3 instanceof SchedulePrepareResult.Prepared) {
                    return automationScheduleData3.prepared$urbanairship_automation_release(((SchedulePrepareResult.Prepared) schedulePrepareResult3).getSchedule().getInfo$urbanairship_automation_release(), this.clock.currentTimeMillis());
                }
                if (Intrinsics.areEqual(schedulePrepareResult3, SchedulePrepareResult.Penalize.INSTANCE)) {
                    return automationScheduleData3.prepareCancelled$urbanairship_automation_release(this.clock.currentTimeMillis(), true);
                }
                return Intrinsics.areEqual(schedulePrepareResult3, SchedulePrepareResult.Skip.INSTANCE) ? automationScheduleData3.prepareCancelled$urbanairship_automation_release(this.clock.currentTimeMillis(), false) : automationScheduleData3;
            }
        };
        c03751.L$0 = this;
        c03751.L$1 = automationScheduleData;
        c03751.L$2 = schedulePrepareResult2;
        c03751.label = 2;
        Object objUpdateState = this.updateState(identifier2, function1, c03751);
        if (objUpdateState == coroutine_suspended) {
            return coroutine_suspended;
        }
        automationEngine = this;
        schedulePrepareResult = schedulePrepareResult2;
        objPrepare = objUpdateState;
        automationScheduleData2 = (AutomationScheduleData) objPrepare;
        if (automationScheduleData2 == null) {
            automationScheduleData2 = automationScheduleData;
        }
        if (Intrinsics.areEqual(schedulePrepareResult, SchedulePrepareResult.Cancel.INSTANCE)) {
            scheduleStoreInterface = automationEngine.store;
            listListOf = CollectionsKt.listOf(automationScheduleData.getSchedule().getIdentifier());
            c03751.L$0 = null;
            c03751.L$1 = null;
            c03751.L$2 = null;
            c03751.label = 3;
            if (scheduleStoreInterface.deleteSchedules(listListOf, (Continuation<? super Unit>) c03751) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
        if (schedulePrepareResult instanceof SchedulePrepareResult.Prepared) {
            return new PreparedData(automationScheduleData2, ((SchedulePrepareResult.Prepared) schedulePrepareResult).getSchedule());
        }
        if (!Intrinsics.areEqual(schedulePrepareResult, SchedulePrepareResult.Skip.INSTANCE)) {
            return null;
        }
        if (Intrinsics.areEqual(schedulePrepareResult, SchedulePrepareResult.Invalidate.INSTANCE)) {
            identifier = automationScheduleData.getSchedule().getIdentifier();
            c03751.L$0 = null;
            c03751.L$1 = null;
            c03751.L$2 = null;
            c03751.label = 4;
            if (automationEngine.startTaskToProcessTriggeredSchedule(identifier, c03751) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:32:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0120  */
    /* JADX WARN: Code duplicated, block: B:36:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x013c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0141  */
    /* JADX WARN: Code duplicated, block: B:42:0x0147  */
    /* JADX WARN: Code duplicated, block: B:44:0x015e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x015f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0165  */
    /* JADX WARN: Code duplicated, block: B:51:0x016d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0177  */
    /* JADX WARN: Code duplicated, block: B:54:0x017c  */
    /* JADX WARN: Code duplicated, block: B:58:0x018e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0217  */
    /* JADX WARN: Code duplicated, block: B:86:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0221  */
    /* JADX WARN: Code duplicated, block: B:91:0x022f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0230  */
    /* JADX WARN: Code duplicated, block: B:94:0x0244 A[RETURN] */
    public final Object attemptExecute(AutomationScheduleData automationScheduleData, PreparedSchedule preparedSchedule, Continuation continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        String identifier;
        Object objUpdateState;
        Job jobLaunch$default;
        Object objExecute;
        AutomationScheduleData automationScheduleData2;
        AutomationScheduleState scheduleState;
        AutomationPreparer automationPreparer;
        AutomationSchedule schedule;
        AutomationPreparer automationPreparer2;
        AutomationSchedule schedule2;
        ScheduleExecuteResult scheduleExecuteResult;
        String str;
        final AutomationEngine automationEngine;
        final ScheduleExecuteResult scheduleExecuteResult2;
        int i;
        ScheduleStoreInterface scheduleStoreInterface;
        List<String> listListOf;
        String str2;
        AutomationEngine automationEngine2;
        String str3;
        AutomationEngine automationEngine3;
        AutomationTriggerProcessor automationTriggerProcessor;
        List<String> listListOf2;
        AutomationScheduleData automationScheduleData3;
        ULong uLong;
        long j;
        final AutomationEngine automationEngine4 = this;
        AutomationScheduleData automationScheduleData4 = automationScheduleData;
        final PreparedSchedule preparedSchedule2 = preparedSchedule;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = automationEngine4.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = automationEngine4.new AnonymousClass1(continuation);
        }
        Object objUpdateState2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(objUpdateState2);
                identifier = automationScheduleData.getSchedule().getIdentifier();
                int i3 = WhenMappings.$EnumSwitchMapping$1[checkReady(automationScheduleData, preparedSchedule).ordinal()];
                if (i3 == 2) {
                    Function1 function1 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$attemptExecute$updated$1
                        {
                            super(1);
                        }

                        public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData5) {
                            Intrinsics.checkNotNullParameter(automationScheduleData5, "it");
                            return automationScheduleData5.executionInvalidated$urbanairship_automation_release(this.this$0.clock.currentTimeMillis());
                        }
                    };
                    anonymousClass1.L$0 = automationEngine4;
                    anonymousClass1.L$1 = automationScheduleData4;
                    anonymousClass1.L$2 = identifier;
                    anonymousClass1.label = 1;
                    objUpdateState = automationEngine4.updateState(identifier, function1, anonymousClass1);
                    if (objUpdateState == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationScheduleData2 = (AutomationScheduleData) objUpdateState;
                    if (automationScheduleData2 != null) {
                        scheduleState = automationScheduleData2.getScheduleState();
                    } else {
                        scheduleState = null;
                    }
                    if (scheduleState == AutomationScheduleState.TRIGGERED) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 2;
                        if (automationEngine4.startTaskToProcessTriggeredSchedule(identifier, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        automationPreparer = automationEngine4.preparer;
                        schedule = automationScheduleData4.getSchedule();
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        if (automationPreparer.cancelled(schedule, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Boxing.boxBoolean(true);
                }
                if (i3 == 3) {
                    ScheduleConditionsChangedNotifier scheduleConditionsChangedNotifier = automationEngine4.scheduleConditionsChangedNotifier;
                    anonymousClass1.label = 4;
                    if (scheduleConditionsChangedNotifier.wait$urbanairship_automation_release(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Boxing.boxBoolean(false);
                }
                if (i3 == 4) {
                    Function1 function2 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine.attemptExecute.2
                        {
                            super(1);
                        }

                        public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData5) {
                            Intrinsics.checkNotNullParameter(automationScheduleData5, "it");
                            return automationScheduleData5.executionSkipped$urbanairship_automation_release(AutomationEngine.this.clock.currentTimeMillis());
                        }
                    };
                    anonymousClass1.L$0 = automationEngine4;
                    anonymousClass1.L$1 = automationScheduleData4;
                    anonymousClass1.label = 5;
                    if (automationEngine4.updateState(identifier, function2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    automationPreparer2 = automationEngine4.preparer;
                    schedule2 = automationScheduleData4.getSchedule();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 6;
                    if (automationPreparer2.cancelled(schedule2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Boxing.boxBoolean(true);
                }
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.attemptExecute.3
                    {
                        super(0);
                    }

                    public final String invoke() {
                        return "Executing schedule " + preparedSchedule2.getInfo$urbanairship_automation_release().getScheduleId$urbanairship_automation_release();
                    }
                }, 1, (Object) null);
                jobLaunch$default = BuildersKt.launch$default(automationEngine4.scope, (CoroutineContext) null, (CoroutineStart) null, new AutomationEngine$attemptExecute$updateStateJob$1(automationEngine4, preparedSchedule2, null), 3, (Object) null);
                AutomationExecutorInterface automationExecutorInterface = automationEngine4.executor;
                anonymousClass1.L$0 = automationEngine4;
                anonymousClass1.L$1 = preparedSchedule2;
                anonymousClass1.L$2 = identifier;
                anonymousClass1.L$3 = jobLaunch$default;
                anonymousClass1.label = 7;
                objExecute = automationExecutorInterface.execute(preparedSchedule2, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                scheduleExecuteResult = (ScheduleExecuteResult) objExecute;
                anonymousClass1.L$0 = automationEngine4;
                anonymousClass1.L$1 = preparedSchedule2;
                anonymousClass1.L$2 = identifier;
                anonymousClass1.L$3 = scheduleExecuteResult;
                anonymousClass1.label = 8;
                if (jobLaunch$default.join(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = identifier;
                automationEngine = automationEngine4;
                scheduleExecuteResult2 = scheduleExecuteResult;
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.attemptExecute.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final String invoke() {
                        return "Executing result " + preparedSchedule2.getInfo$urbanairship_automation_release().getScheduleId$urbanairship_automation_release() + ' ' + scheduleExecuteResult2;
                    }
                }, 1, (Object) null);
                i = WhenMappings.$EnumSwitchMapping$2[scheduleExecuteResult2.ordinal()];
                if (i == 1) {
                    scheduleStoreInterface = automationEngine.store;
                    listListOf = CollectionsKt.listOf(str);
                    anonymousClass1.L$0 = automationEngine;
                    anonymousClass1.L$1 = str;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 9;
                    if (scheduleStoreInterface.deleteSchedules(listListOf, (Continuation<? super Unit>) anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    automationEngine2 = automationEngine;
                    automationTriggerProcessor = automationEngine2.triggerProcessor;
                    listListOf2 = CollectionsKt.listOf(str2);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if (automationTriggerProcessor.cancel(listListOf2, (Continuation<? super Unit>) anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Boxing.boxBoolean(true);
                }
                if (i != 2) {
                    if (i == 3) {
                        return Boxing.boxBoolean(false);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Function1 function3 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$attemptExecute$update$1
                    {
                        super(1);
                    }

                    public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData5) {
                        Intrinsics.checkNotNullParameter(automationScheduleData5, "it");
                        return automationScheduleData5.finishedExecuting$urbanairship_automation_release(this.this$0.clock.currentTimeMillis());
                    }
                };
                anonymousClass1.L$0 = automationEngine;
                anonymousClass1.L$1 = str;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 11;
                objUpdateState2 = automationEngine.updateState(str, function3, anonymousClass1);
                if (objUpdateState2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str;
                automationEngine3 = automationEngine;
                automationScheduleData3 = (AutomationScheduleData) objUpdateState2;
                if ((automationScheduleData3 != null ? automationScheduleData3.getScheduleState() : null) == AutomationScheduleState.PAUSED) {
                    uLong = automationScheduleData3.getSchedule().getInterval-6VbMDqA();
                    if (uLong != null) {
                        j = uLong.unbox-impl();
                    } else {
                        j = 0;
                    }
                    Duration.Companion companion = Duration.Companion;
                    automationEngine3.m345handleIntervalVtjQ1oo(DurationKt.toDuration(j, DurationUnit.SECONDS), str3);
                }
                return Boxing.boxBoolean(true);
            case 1:
                String str4 = (String) anonymousClass1.L$2;
                automationScheduleData4 = (AutomationScheduleData) anonymousClass1.L$1;
                AutomationEngine automationEngine5 = (AutomationEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objUpdateState2);
                identifier = str4;
                automationEngine4 = automationEngine5;
                objUpdateState = objUpdateState2;
                automationScheduleData2 = (AutomationScheduleData) objUpdateState;
                if (automationScheduleData2 != null) {
                    scheduleState = automationScheduleData2.getScheduleState();
                } else {
                    scheduleState = null;
                }
                if (scheduleState == AutomationScheduleState.TRIGGERED) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    if (automationEngine4.startTaskToProcessTriggeredSchedule(identifier, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    automationPreparer = automationEngine4.preparer;
                    schedule = automationScheduleData4.getSchedule();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                    if (automationPreparer.cancelled(schedule, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(true);
            case 2:
            case 3:
                ResultKt.throwOnFailure(objUpdateState2);
                return Boxing.boxBoolean(true);
            case 4:
                ResultKt.throwOnFailure(objUpdateState2);
                return Boxing.boxBoolean(false);
            case 5:
                AutomationScheduleData automationScheduleData5 = (AutomationScheduleData) anonymousClass1.L$1;
                AutomationEngine automationEngine6 = (AutomationEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objUpdateState2);
                automationScheduleData4 = automationScheduleData5;
                automationEngine4 = automationEngine6;
                automationPreparer2 = automationEngine4.preparer;
                schedule2 = automationScheduleData4.getSchedule();
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 6;
                if (automationPreparer2.cancelled(schedule2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Boxing.boxBoolean(true);
            case 6:
                ResultKt.throwOnFailure(objUpdateState2);
                return Boxing.boxBoolean(true);
            case 7:
                Job job = (Job) anonymousClass1.L$3;
                String str5 = (String) anonymousClass1.L$2;
                preparedSchedule2 = (PreparedSchedule) anonymousClass1.L$1;
                AutomationEngine automationEngine7 = (AutomationEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objUpdateState2);
                jobLaunch$default = job;
                automationEngine4 = automationEngine7;
                objExecute = objUpdateState2;
                identifier = str5;
                scheduleExecuteResult = (ScheduleExecuteResult) objExecute;
                anonymousClass1.L$0 = automationEngine4;
                anonymousClass1.L$1 = preparedSchedule2;
                anonymousClass1.L$2 = identifier;
                anonymousClass1.L$3 = scheduleExecuteResult;
                anonymousClass1.label = 8;
                if (jobLaunch$default.join(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = identifier;
                automationEngine = automationEngine4;
                scheduleExecuteResult2 = scheduleExecuteResult;
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.attemptExecute.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final String invoke() {
                        return "Executing result " + preparedSchedule2.getInfo$urbanairship_automation_release().getScheduleId$urbanairship_automation_release() + ' ' + scheduleExecuteResult2;
                    }
                }, 1, (Object) null);
                i = WhenMappings.$EnumSwitchMapping$2[scheduleExecuteResult2.ordinal()];
                if (i == 1) {
                    scheduleStoreInterface = automationEngine.store;
                    listListOf = CollectionsKt.listOf(str);
                    anonymousClass1.L$0 = automationEngine;
                    anonymousClass1.L$1 = str;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 9;
                    if (scheduleStoreInterface.deleteSchedules(listListOf, (Continuation<? super Unit>) anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    automationEngine2 = automationEngine;
                    automationTriggerProcessor = automationEngine2.triggerProcessor;
                    listListOf2 = CollectionsKt.listOf(str2);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if (automationTriggerProcessor.cancel(listListOf2, (Continuation<? super Unit>) anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Boxing.boxBoolean(true);
                }
                if (i != 2) {
                    if (i == 3) {
                        return Boxing.boxBoolean(false);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Function1 function4 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$attemptExecute$update$1
                    {
                        super(1);
                    }

                    public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData6) {
                        Intrinsics.checkNotNullParameter(automationScheduleData6, "it");
                        return automationScheduleData6.finishedExecuting$urbanairship_automation_release(this.this$0.clock.currentTimeMillis());
                    }
                };
                anonymousClass1.L$0 = automationEngine;
                anonymousClass1.L$1 = str;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 11;
                objUpdateState2 = automationEngine.updateState(str, function4, anonymousClass1);
                if (objUpdateState2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str;
                automationEngine3 = automationEngine;
                automationScheduleData3 = (AutomationScheduleData) objUpdateState2;
                if ((automationScheduleData3 != null ? automationScheduleData3.getScheduleState() : null) == AutomationScheduleState.PAUSED) {
                    uLong = automationScheduleData3.getSchedule().getInterval-6VbMDqA();
                    if (uLong != null) {
                        j = uLong.unbox-impl();
                    } else {
                        j = 0;
                    }
                    Duration.Companion companion2 = Duration.Companion;
                    automationEngine3.m345handleIntervalVtjQ1oo(DurationKt.toDuration(j, DurationUnit.SECONDS), str3);
                }
                return Boxing.boxBoolean(true);
            case 8:
                scheduleExecuteResult2 = (ScheduleExecuteResult) anonymousClass1.L$3;
                str = (String) anonymousClass1.L$2;
                preparedSchedule2 = (PreparedSchedule) anonymousClass1.L$1;
                automationEngine = (AutomationEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objUpdateState2);
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.attemptExecute.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final String invoke() {
                        return "Executing result " + preparedSchedule2.getInfo$urbanairship_automation_release().getScheduleId$urbanairship_automation_release() + ' ' + scheduleExecuteResult2;
                    }
                }, 1, (Object) null);
                i = WhenMappings.$EnumSwitchMapping$2[scheduleExecuteResult2.ordinal()];
                if (i == 1) {
                    scheduleStoreInterface = automationEngine.store;
                    listListOf = CollectionsKt.listOf(str);
                    anonymousClass1.L$0 = automationEngine;
                    anonymousClass1.L$1 = str;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 9;
                    if (scheduleStoreInterface.deleteSchedules(listListOf, (Continuation<? super Unit>) anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    automationEngine2 = automationEngine;
                    automationTriggerProcessor = automationEngine2.triggerProcessor;
                    listListOf2 = CollectionsKt.listOf(str2);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if (automationTriggerProcessor.cancel(listListOf2, (Continuation<? super Unit>) anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Boxing.boxBoolean(true);
                }
                if (i != 2) {
                    if (i == 3) {
                        return Boxing.boxBoolean(false);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Function1 function5 = new Function1() { // from class: com.urbanairship.automation.engine.AutomationEngine$attemptExecute$update$1
                    {
                        super(1);
                    }

                    public final AutomationScheduleData invoke(AutomationScheduleData automationScheduleData6) {
                        Intrinsics.checkNotNullParameter(automationScheduleData6, "it");
                        return automationScheduleData6.finishedExecuting$urbanairship_automation_release(this.this$0.clock.currentTimeMillis());
                    }
                };
                anonymousClass1.L$0 = automationEngine;
                anonymousClass1.L$1 = str;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 11;
                objUpdateState2 = automationEngine.updateState(str, function5, anonymousClass1);
                if (objUpdateState2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str;
                automationEngine3 = automationEngine;
                automationScheduleData3 = (AutomationScheduleData) objUpdateState2;
                if ((automationScheduleData3 != null ? automationScheduleData3.getScheduleState() : null) == AutomationScheduleState.PAUSED) {
                    uLong = automationScheduleData3.getSchedule().getInterval-6VbMDqA();
                    if (uLong != null) {
                        j = uLong.unbox-impl();
                    } else {
                        j = 0;
                    }
                    Duration.Companion companion3 = Duration.Companion;
                    automationEngine3.m345handleIntervalVtjQ1oo(DurationKt.toDuration(j, DurationUnit.SECONDS), str3);
                }
                return Boxing.boxBoolean(true);
            case 9:
                str2 = (String) anonymousClass1.L$1;
                automationEngine2 = (AutomationEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objUpdateState2);
                automationTriggerProcessor = automationEngine2.triggerProcessor;
                listListOf2 = CollectionsKt.listOf(str2);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 10;
                if (automationTriggerProcessor.cancel(listListOf2, (Continuation<? super Unit>) anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Boxing.boxBoolean(true);
            case 10:
                ResultKt.throwOnFailure(objUpdateState2);
                return Boxing.boxBoolean(true);
            case 11:
                str3 = (String) anonymousClass1.L$1;
                automationEngine3 = (AutomationEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objUpdateState2);
                automationScheduleData3 = (AutomationScheduleData) objUpdateState2;
                if ((automationScheduleData3 != null ? automationScheduleData3.getScheduleState() : null) == AutomationScheduleState.PAUSED) {
                    uLong = automationScheduleData3.getSchedule().getInterval-6VbMDqA();
                    if (uLong != null) {
                        j = uLong.unbox-impl();
                    } else {
                        j = 0;
                    }
                    Duration.Companion companion4 = Duration.Companion;
                    automationEngine3.m345handleIntervalVtjQ1oo(DurationKt.toDuration(j, DurationUnit.SECONDS), str3);
                }
                return Boxing.boxBoolean(true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final ScheduleReadyResult checkReady(final AutomationScheduleData data, PreparedSchedule preparedSchedule) {
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.checkReady.1
            {
                super(0);
            }

            public final String invoke() {
                return "Checking if schedule is ready " + data;
            }
        }, 1, (Object) null);
        if (((Boolean) this.isExecutionPaused.getValue()).booleanValue() || ((Boolean) this.isPaused.getValue()).booleanValue()) {
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.checkReady.2
                {
                    super(0);
                }

                public final String invoke() {
                    return "Executor paused, not ready " + data;
                }
            }, 1, (Object) null);
            return ScheduleReadyResult.NOT_READY;
        }
        if (!data.isActive$urbanairship_automation_release(this.clock.currentTimeMillis())) {
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.checkReady.3
                {
                    super(0);
                }

                public final String invoke() {
                    return "Schedule no longer active, Invalidating " + data;
                }
            }, 1, (Object) null);
            return ScheduleReadyResult.INVALIDATE;
        }
        ScheduleReadyResult scheduleReadyResultIsReady = this.executor.isReady(preparedSchedule);
        if (scheduleReadyResultIsReady != ScheduleReadyResult.READY) {
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine.checkReady.4
                {
                    super(0);
                }

                public final String invoke() {
                    return "Schedule not ready " + data;
                }
            }, 1, (Object) null);
        }
        return scheduleReadyResultIsReady;
    }

    /* JADX INFO: renamed from: handleInterval-VtjQ1oo, reason: not valid java name */
    private final void m345handleIntervalVtjQ1oo(final long interval, final String scheduleID) {
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.automation.engine.AutomationEngine$handleInterval$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final String invoke() {
                return "handleInterval(interval: " + ((Object) Duration.toString-impl(interval)) + ", scheduleID: " + scheduleID + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }, 1, (Object) null);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AutomationEngine$handleInterval$2(this, interval, scheduleID, null), 3, (Object) null);
    }

    private static final class PreparedData {
        private final PreparedSchedule preparedSchedule;
        private final int priority;
        private final AutomationScheduleData schedule;
        private final String scheduleId;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreparedData)) {
                return false;
            }
            PreparedData preparedData = (PreparedData) obj;
            return Intrinsics.areEqual(this.schedule, preparedData.schedule) && Intrinsics.areEqual(this.preparedSchedule, preparedData.preparedSchedule);
        }

        public int hashCode() {
            return (this.schedule.hashCode() * 31) + this.preparedSchedule.hashCode();
        }

        public String toString() {
            return "PreparedData(schedule=" + this.schedule + ", preparedSchedule=" + this.preparedSchedule + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }

        public PreparedData(AutomationScheduleData automationScheduleData, PreparedSchedule preparedSchedule) {
            Intrinsics.checkNotNullParameter(automationScheduleData, "schedule");
            Intrinsics.checkNotNullParameter(preparedSchedule, "preparedSchedule");
            this.schedule = automationScheduleData;
            this.preparedSchedule = preparedSchedule;
            this.scheduleId = automationScheduleData.getSchedule().getIdentifier();
            Integer priority = automationScheduleData.getSchedule().getPriority();
            this.priority = priority != null ? priority.intValue() : 0;
        }

        public final AutomationScheduleData getSchedule() {
            return this.schedule;
        }

        public final PreparedSchedule getPreparedSchedule() {
            return this.preparedSchedule;
        }

        public final String getScheduleId() {
            return this.scheduleId;
        }

        public final int getPriority() {
            return this.priority;
        }
    }
}
