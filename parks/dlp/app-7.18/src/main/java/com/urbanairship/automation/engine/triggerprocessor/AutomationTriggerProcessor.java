package com.urbanairship.automation.engine.triggerprocessor;

import com.urbanairship.UALog;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.AutomationTrigger;
import com.urbanairship.automation.engine.AutomationEvent;
import com.urbanairship.automation.engine.AutomationScheduleData;
import com.urbanairship.automation.engine.AutomationScheduleState;
import com.urbanairship.automation.engine.TriggerStoreInterface;
import com.urbanairship.automation.engine.TriggerableState;
import com.urbanairship.deferred.DeferredApiClient;
import com.urbanairship.util.Clock;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0015\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000fH\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u001dJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001fJ&\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0082@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+J\u001c\u0010,\u001a\u00020\u00162\f\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u000fH\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u000bJ\u0010\u00101\u001a\u00020\u00162\u0006\u0010)\u001a\u00020*H\u0002J \u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010&H\u0082@¢\u0006\u0002\u00104J\u001e\u00105\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u000e2\u0006\u00106\u001a\u000207H\u0086@¢\u0006\u0002\u00108J\u001c\u00109\u001a\u00020\u00162\f\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u000fH\u0086@¢\u0006\u0002\u0010\u001aR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/urbanairship/automation/engine/triggerprocessor/AutomationTriggerProcessor;", "", "store", "Lcom/urbanairship/automation/engine/TriggerStoreInterface;", "clock", "Lcom/urbanairship/util/Clock;", "(Lcom/urbanairship/automation/engine/TriggerStoreInterface;Lcom/urbanairship/util/Clock;)V", "appSessionState", "Lcom/urbanairship/automation/engine/TriggerableState;", "isPausedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "preparedTriggers", "", "", "", "Lcom/urbanairship/automation/engine/triggerprocessor/PreparedTrigger;", "scheduleGroups", "triggerResultsFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/urbanairship/automation/engine/triggerprocessor/TriggerResult;", "cancel", "", "group", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheduleIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emit", "result", "(Lcom/urbanairship/automation/engine/triggerprocessor/TriggerResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTriggerResults", "Lkotlinx/coroutines/flow/Flow;", "makePreparedTrigger", "schedule", "Lcom/urbanairship/automation/AutomationSchedule;", DeferredApiClient.KEY_TRIGGER_CONTEXT, "Lcom/urbanairship/automation/AutomationTrigger;", ThomasState.TYPE, "Lcom/urbanairship/automation/engine/triggerprocessor/TriggerExecutionType;", "(Lcom/urbanairship/automation/AutomationSchedule;Lcom/urbanairship/automation/AutomationTrigger;Lcom/urbanairship/automation/engine/triggerprocessor/TriggerExecutionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processEvent", "event", "Lcom/urbanairship/automation/engine/AutomationEvent;", "(Lcom/urbanairship/automation/engine/AutomationEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreSchedules", "datas", "Lcom/urbanairship/automation/engine/AutomationScheduleData;", "setPaused", "paused", "trackStateChange", "updateActiveTriggers", "scheduleId", "(Ljava/lang/String;Lcom/urbanairship/automation/engine/triggerprocessor/TriggerExecutionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateScheduleState", "state", "Lcom/urbanairship/automation/engine/AutomationScheduleState;", "(Ljava/lang/String;Lcom/urbanairship/automation/engine/AutomationScheduleState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSchedules", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutomationTriggerProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomationTriggerProcessor.kt\ncom/urbanairship/automation/engine/triggerprocessor/AutomationTriggerProcessor\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,247:1\n226#2,5:248\n1855#3:253\n1855#3:254\n1856#3:256\n1856#3:257\n1549#3:258\n1620#3,3:259\n1549#3:262\n1620#3,3:263\n288#3,2:266\n288#3,2:268\n1549#3:270\n1620#3,3:271\n1549#3:274\n1620#3,3:275\n1855#3,2:278\n1855#3,2:291\n1855#3,2:293\n1603#3,9:295\n1855#3:304\n1856#3:306\n1612#3:307\n1549#3:308\n1620#3,3:309\n1#4:255\n1#4:305\n526#5:280\n511#5,6:281\n125#6:287\n152#6,3:288\n*S KotlinDebug\n*F\n+ 1 AutomationTriggerProcessor.kt\ncom/urbanairship/automation/engine/triggerprocessor/AutomationTriggerProcessor\n*L\n32#1:248,5\n47#1:253\n48#1:254\n48#1:256\n47#1:257\n56#1:258\n56#1:259,3\n69#1:262\n69#1:263,3\n87#1:266,2\n108#1:268,2\n127#1:270\n127#1:271,3\n128#1:274\n128#1:275,3\n144#1:278,2\n181#1:291,2\n185#1:293,2\n195#1:295,9\n195#1:304\n195#1:306\n195#1:307\n204#1:308\n204#1:309,3\n195#1:305\n153#1:280\n153#1:281,6\n153#1:287\n153#1:288,3\n*E\n"})
public final class AutomationTriggerProcessor {
    private TriggerableState appSessionState;
    private final Clock clock;
    private final MutableStateFlow isPausedFlow;
    private Map preparedTriggers;
    private Map scheduleGroups;
    private final TriggerStoreInterface store;
    private final MutableSharedFlow triggerResultsFlow;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AutomationScheduleState.values().length];
            try {
                iArr[AutomationScheduleState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AutomationScheduleState.TRIGGERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AutomationScheduleState.PREPARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AutomationScheduleState.EXECUTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AutomationScheduleState.PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AutomationScheduleState.FINISHED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$makePreparedTrigger$1, reason: invalid class name */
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationTriggerProcessor.this.makePreparedTrigger(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$processEvent$1, reason: invalid class name and case insensitive filesystem */
    static final class C05831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05831(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationTriggerProcessor.this.processEvent(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$restoreSchedules$1, reason: invalid class name and case insensitive filesystem */
    static final class C05841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05841(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationTriggerProcessor.this.restoreSchedules(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$updateActiveTriggers$1, reason: invalid class name and case insensitive filesystem */
    static final class C05851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05851(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationTriggerProcessor.this.updateActiveTriggers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$updateSchedules$1, reason: invalid class name and case insensitive filesystem */
    static final class C05861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C05861(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationTriggerProcessor.this.updateSchedules(null, this);
        }
    }

    public AutomationTriggerProcessor(@NotNull TriggerStoreInterface store, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.store = store;
        this.clock = clock;
        this.triggerResultsFlow = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this.isPausedFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.preparedTriggers = new LinkedHashMap();
        this.scheduleGroups = new LinkedHashMap();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AutomationTriggerProcessor(TriggerStoreInterface triggerStoreInterface, Clock DEFAULT_CLOCK, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            DEFAULT_CLOCK = Clock.DEFAULT_CLOCK;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_CLOCK, "DEFAULT_CLOCK");
        }
        this(triggerStoreInterface, DEFAULT_CLOCK);
    }

    public final void setPaused(boolean paused) {
        Object value;
        MutableStateFlow mutableStateFlow = this.isPausedFlow;
        do {
            value = mutableStateFlow.getValue();
            ((Boolean) value).booleanValue();
        } while (!mutableStateFlow.compareAndSet(value, Boolean.valueOf(paused)));
    }

    @NotNull
    public final Flow<TriggerResult> getTriggerResults() {
        return this.triggerResultsFlow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object processEvent(@NotNull AutomationEvent automationEvent, @NotNull Continuation<? super Unit> continuation) {
        C05831 c05831;
        List arrayList;
        AutomationTriggerProcessor automationTriggerProcessor;
        Iterator it;
        if (continuation instanceof C05831) {
            c05831 = (C05831) continuation;
            int i = c05831.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05831.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05831 = new C05831(continuation);
            }
        } else {
            c05831 = new C05831(continuation);
        }
        Object obj = c05831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05831.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                trackStateChange(automationEvent);
                if (((Boolean) this.isPausedFlow.getValue()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                arrayList = new ArrayList();
                Iterator it2 = this.preparedTriggers.values().iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((List) it2.next()).iterator();
                    while (it3.hasNext()) {
                        PreparedTrigger.EventProcessResult eventProcessResultProcess$urbanairship_automation_release = ((PreparedTrigger) it3.next()).process$urbanairship_automation_release(automationEvent);
                        if (eventProcessResultProcess$urbanairship_automation_release != null) {
                            Boxing.boxBoolean(arrayList.add(eventProcessResultProcess$urbanairship_automation_release));
                        }
                    }
                }
                automationTriggerProcessor = this;
                it = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$processEvent$$inlined$compareBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((PreparedTrigger.EventProcessResult) t).getPriority()), Integer.valueOf(((PreparedTrigger.EventProcessResult) t2).getPriority()));
                    }
                }).iterator();
            } else {
                if (i2 == 1) {
                    it = (Iterator) c05831.L$2;
                    List list = (List) c05831.L$1;
                    AutomationTriggerProcessor automationTriggerProcessor2 = (AutomationTriggerProcessor) c05831.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayList = list;
                    automationTriggerProcessor = automationTriggerProcessor2;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    List list2 = (List) c05831.L$0;
                    ResultKt.throwOnFailure(obj);
                    this = list2;
                }
                return Unit.INSTANCE;
            }
            while (it.hasNext()) {
                TriggerResult triggerResult = ((PreparedTrigger.EventProcessResult) it.next()).getTriggerResult();
                if (triggerResult != null) {
                    c05831.L$0 = automationTriggerProcessor;
                    c05831.L$1 = arrayList;
                    c05831.L$2 = it;
                    c05831.label = 1;
                    if (automationTriggerProcessor.emit(triggerResult, c05831) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((PreparedTrigger.EventProcessResult) it4.next()).getTriggerData());
            }
            TriggerStoreInterface triggerStoreInterface = automationTriggerProcessor.store;
            c05831.L$0 = arrayList2;
            c05831.L$1 = null;
            c05831.L$2 = null;
            c05831.label = 2;
            Object objUpsertTriggers = triggerStoreInterface.upsertTriggers(arrayList2, c05831);
            this = objUpsertTriggers;
            if (objUpsertTriggers == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (Exception e) {
            UALog.e("Error trying to insert triggers " + this + " with error : " + e.getMessage(), new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object restoreSchedules(@NotNull List<AutomationScheduleData> list, @NotNull Continuation<? super Unit> continuation) {
        C05841 c05841;
        if (continuation instanceof C05841) {
            c05841 = (C05841) continuation;
            int i = c05841.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05841.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05841 = new C05841(continuation);
            }
        } else {
            c05841 = new C05841(continuation);
        }
        Object obj = c05841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05841.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c05841.L$0 = this;
            c05841.L$1 = list;
            c05841.label = 1;
            if (updateSchedules(list, c05841) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                list = (List) c05841.L$1;
                this = (AutomationTriggerProcessor) c05841.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AutomationScheduleData) it.next()).getSchedule().getIdentifier());
        }
        TriggerStoreInterface triggerStoreInterface = this.store;
        c05841.L$0 = null;
        c05841.L$1 = null;
        c05841.label = 2;
        if (triggerStoreInterface.deleteTriggersExcluding(arrayList, c05841) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x029e  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:122:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x010e  */
    /* JADX WARN: Code duplicated, block: B:39:0x011e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0143  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x0158  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0187  */
    /* JADX WARN: Code duplicated, block: B:60:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x019c  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x0223 A[LOOP:4: B:83:0x021d->B:85:0x0223, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x024c A[LOOP:5: B:87:0x0246->B:89:0x024c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x026c A[Catch: Exception -> 0x029b, TRY_LEAVE, TryCatch #0 {Exception -> 0x029b, blocks: (B:91:0x0262, B:93:0x026c), top: B:114:0x0262 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x028a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x028b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x02e1 -> B:111:0x02e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:93:0x026c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object updateSchedules(@org.jetbrains.annotations.NotNull java.util.List<com.urbanairship.automation.engine.AutomationScheduleData> r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor.updateSchedules(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object cancel(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Map map = this.scheduleGroups;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        Object objCancel = cancel(arrayList, continuation);
        return objCancel == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCancel : Unit.INSTANCE;
    }

    private final void trackStateChange(AutomationEvent event) {
        if (event instanceof AutomationEvent.StateChanged) {
            this.appSessionState = ((AutomationEvent.StateChanged) event).getState();
        }
    }

    @Nullable
    public final Object updateScheduleState(@NotNull String str, @NotNull AutomationScheduleState automationScheduleState, @NotNull Continuation<? super Unit> continuation) {
        switch (WhenMappings.$EnumSwitchMapping$0[automationScheduleState.ordinal()]) {
            case 1:
                Object objUpdateActiveTriggers = updateActiveTriggers(str, TriggerExecutionType.EXECUTION, continuation);
                return objUpdateActiveTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateActiveTriggers : Unit.INSTANCE;
            case 2:
            case 3:
                Object objUpdateActiveTriggers2 = updateActiveTriggers(str, TriggerExecutionType.DELAY_CANCELLATION, continuation);
                return objUpdateActiveTriggers2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateActiveTriggers2 : Unit.INSTANCE;
            case 4:
            case 5:
            case 6:
                Object objUpdateActiveTriggers3 = updateActiveTriggers(str, null, continuation);
                return objUpdateActiveTriggers3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateActiveTriggers3 : Unit.INSTANCE;
            default:
                return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object updateActiveTriggers(String str, TriggerExecutionType triggerExecutionType, Continuation continuation) {
        C05851 c05851;
        List arrayList;
        AutomationTriggerProcessor automationTriggerProcessor;
        Iterator it;
        if (continuation instanceof C05851) {
            c05851 = (C05851) continuation;
            int i = c05851.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05851.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05851 = new C05851(continuation);
            }
        } else {
            c05851 = new C05851(continuation);
        }
        Object obj = c05851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05851.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<PreparedTrigger> list = (List) this.preparedTriggers.get(str);
            if (list == null) {
                return Unit.INSTANCE;
            }
            if (triggerExecutionType == null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((PreparedTrigger) it2.next()).disable$urbanairship_automation_release();
                }
                return Unit.INSTANCE;
            }
            for (PreparedTrigger preparedTrigger : list) {
                if (preparedTrigger.getExecutionType() == triggerExecutionType) {
                    preparedTrigger.activate$urbanairship_automation_release();
                } else {
                    preparedTrigger.disable$urbanairship_automation_release();
                }
            }
            TriggerableState triggerableState = this.appSessionState;
            if (triggerableState == null) {
                return Unit.INSTANCE;
            }
            arrayList = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                PreparedTrigger.EventProcessResult eventProcessResultProcess$urbanairship_automation_release = ((PreparedTrigger) it3.next()).process$urbanairship_automation_release(new AutomationEvent.StateChanged(triggerableState));
                if (eventProcessResultProcess$urbanairship_automation_release != null) {
                    arrayList.add(eventProcessResultProcess$urbanairship_automation_release);
                }
            }
            automationTriggerProcessor = this;
            it = arrayList.iterator();
        } else {
            if (i2 == 1) {
                it = (Iterator) c05851.L$2;
                List list2 = (List) c05851.L$1;
                AutomationTriggerProcessor automationTriggerProcessor2 = (AutomationTriggerProcessor) c05851.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = list2;
                automationTriggerProcessor = automationTriggerProcessor2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        while (it.hasNext()) {
            TriggerResult triggerResult = ((PreparedTrigger.EventProcessResult) it.next()).getTriggerResult();
            if (triggerResult != null) {
                c05851.L$0 = automationTriggerProcessor;
                c05851.L$1 = arrayList;
                c05851.L$2 = it;
                c05851.label = 1;
                if (automationTriggerProcessor.emit(triggerResult, c05851) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        TriggerStoreInterface triggerStoreInterface = automationTriggerProcessor.store;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((PreparedTrigger.EventProcessResult) it4.next()).getTriggerData());
        }
        c05851.L$0 = null;
        c05851.L$1 = null;
        c05851.L$2 = null;
        c05851.label = 2;
        if (triggerStoreInterface.upsertTriggers(arrayList2, c05851) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emit(TriggerResult triggerResult, Continuation continuation) {
        if (((Boolean) this.isPausedFlow.getValue()).booleanValue()) {
            return Unit.INSTANCE;
        }
        Object objEmit = this.triggerResultsFlow.emit(triggerResult, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object makePreparedTrigger(AutomationSchedule automationSchedule, AutomationTrigger automationTrigger, TriggerExecutionType triggerExecutionType, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        final AutomationSchedule automationSchedule2;
        final AutomationTrigger automationTrigger2;
        TriggerExecutionType triggerExecutionType2;
        AutomationSchedule automationSchedule3;
        AutomationTrigger automationTrigger3;
        TriggerData triggerData;
        AutomationTrigger automationTrigger4;
        Integer priority;
        int iIntValue;
        AutomationTriggerProcessor automationTriggerProcessor = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = automationTriggerProcessor.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = automationTriggerProcessor.new AnonymousClass1(continuation);
        }
        Object trigger = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(trigger);
            try {
                TriggerStoreInterface triggerStoreInterface = automationTriggerProcessor.store;
                String identifier = automationSchedule.getIdentifier();
                String id = automationTrigger.getId();
                anonymousClass1.L$0 = automationTriggerProcessor;
                automationSchedule2 = automationSchedule;
                try {
                    anonymousClass1.L$1 = automationSchedule2;
                    automationTrigger2 = automationTrigger;
                    try {
                        anonymousClass1.L$2 = automationTrigger2;
                        triggerExecutionType2 = triggerExecutionType;
                        try {
                            anonymousClass1.L$3 = triggerExecutionType2;
                            anonymousClass1.label = 1;
                            trigger = triggerStoreInterface.getTrigger(identifier, id, anonymousClass1);
                            if (trigger == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            automationSchedule3 = automationSchedule2;
                            automationTrigger3 = automationTrigger2;
                        } catch (Exception e) {
                            e = e;
                            UALog.e(e, new Function0() { // from class: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$makePreparedTrigger$triggerData$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final String invoke() {
                                    return "Failed to get trigger for schedule " + automationSchedule2.getIdentifier() + " trigger " + automationTrigger2.getId();
                                }
                            });
                            triggerData = null;
                            automationSchedule3 = automationSchedule2;
                            automationTrigger4 = automationTrigger2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        triggerExecutionType2 = triggerExecutionType;
                        UALog.e(e, new Function0() { // from class: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$makePreparedTrigger$triggerData$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                return "Failed to get trigger for schedule " + automationSchedule2.getIdentifier() + " trigger " + automationTrigger2.getId();
                            }
                        });
                        triggerData = null;
                        automationSchedule3 = automationSchedule2;
                        automationTrigger4 = automationTrigger2;
                        if (triggerData == null) {
                            triggerData = new TriggerData(automationSchedule3.getIdentifier(), automationTrigger4.getId(), 0.0d, null, null, 28, null);
                        }
                        TriggerData triggerData2 = triggerData;
                        String identifier2 = automationSchedule3.getIdentifier();
                        ULong startDate = automationSchedule3.getStartDate();
                        ULong endDate = automationSchedule3.getEndDate();
                        priority = automationSchedule3.getPriority();
                        if (priority != null) {
                            iIntValue = priority.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        return new PreparedTrigger(identifier2, triggerExecutionType2, triggerData2, automationTrigger4, false, startDate, endDate, iIntValue, automationTriggerProcessor.clock, 16, null);
                    }
                } catch (Exception e3) {
                    e = e3;
                    automationTrigger2 = automationTrigger;
                    triggerExecutionType2 = triggerExecutionType;
                    UALog.e(e, new Function0() { // from class: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$makePreparedTrigger$triggerData$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Failed to get trigger for schedule " + automationSchedule2.getIdentifier() + " trigger " + automationTrigger2.getId();
                        }
                    });
                    triggerData = null;
                    automationSchedule3 = automationSchedule2;
                    automationTrigger4 = automationTrigger2;
                    if (triggerData == null) {
                        triggerData = new TriggerData(automationSchedule3.getIdentifier(), automationTrigger4.getId(), 0.0d, null, null, 28, null);
                    }
                    TriggerData triggerData3 = triggerData;
                    String identifier3 = automationSchedule3.getIdentifier();
                    ULong startDate2 = automationSchedule3.getStartDate();
                    ULong endDate2 = automationSchedule3.getEndDate();
                    priority = automationSchedule3.getPriority();
                    if (priority != null) {
                        iIntValue = priority.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    return new PreparedTrigger(identifier3, triggerExecutionType2, triggerData3, automationTrigger4, false, startDate2, endDate2, iIntValue, automationTriggerProcessor.clock, 16, null);
                }
            } catch (Exception e4) {
                e = e4;
                automationSchedule2 = automationSchedule;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TriggerExecutionType triggerExecutionType3 = (TriggerExecutionType) anonymousClass1.L$3;
            automationTrigger3 = (AutomationTrigger) anonymousClass1.L$2;
            automationSchedule3 = (AutomationSchedule) anonymousClass1.L$1;
            AutomationTriggerProcessor automationTriggerProcessor2 = (AutomationTriggerProcessor) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(trigger);
                triggerExecutionType2 = triggerExecutionType3;
                automationTriggerProcessor = automationTriggerProcessor2;
            } catch (Exception e5) {
                e = e5;
                triggerExecutionType2 = triggerExecutionType3;
                automationTriggerProcessor = automationTriggerProcessor2;
                automationTrigger2 = automationTrigger3;
                automationSchedule2 = automationSchedule3;
                UALog.e(e, new Function0() { // from class: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$makePreparedTrigger$triggerData$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Failed to get trigger for schedule " + automationSchedule2.getIdentifier() + " trigger " + automationTrigger2.getId();
                    }
                });
                triggerData = null;
                automationSchedule3 = automationSchedule2;
                automationTrigger4 = automationTrigger2;
                if (triggerData == null) {
                    triggerData = new TriggerData(automationSchedule3.getIdentifier(), automationTrigger4.getId(), 0.0d, null, null, 28, null);
                }
                TriggerData triggerData4 = triggerData;
                String identifier4 = automationSchedule3.getIdentifier();
                ULong startDate3 = automationSchedule3.getStartDate();
                ULong endDate3 = automationSchedule3.getEndDate();
                priority = automationSchedule3.getPriority();
                if (priority != null) {
                    iIntValue = priority.intValue();
                } else {
                    iIntValue = 0;
                }
                return new PreparedTrigger(identifier4, triggerExecutionType2, triggerData4, automationTrigger4, false, startDate3, endDate3, iIntValue, automationTriggerProcessor.clock, 16, null);
            }
        }
        try {
            triggerData = (TriggerData) trigger;
            automationTrigger4 = automationTrigger3;
        } catch (Exception e6) {
            e = e6;
            automationTrigger2 = automationTrigger3;
            automationSchedule2 = automationSchedule3;
            UALog.e(e, new Function0() { // from class: com.urbanairship.automation.engine.triggerprocessor.AutomationTriggerProcessor$makePreparedTrigger$triggerData$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get trigger for schedule " + automationSchedule2.getIdentifier() + " trigger " + automationTrigger2.getId();
                }
            });
            triggerData = null;
            automationSchedule3 = automationSchedule2;
            automationTrigger4 = automationTrigger2;
        }
        if (triggerData == null) {
            triggerData = new TriggerData(automationSchedule3.getIdentifier(), automationTrigger4.getId(), 0.0d, null, null, 28, null);
        }
        TriggerData triggerData5 = triggerData;
        String identifier5 = automationSchedule3.getIdentifier();
        ULong startDate4 = automationSchedule3.getStartDate();
        ULong endDate4 = automationSchedule3.getEndDate();
        priority = automationSchedule3.getPriority();
        if (priority != null) {
            iIntValue = priority.intValue();
        } else {
            iIntValue = 0;
        }
        return new PreparedTrigger(identifier5, triggerExecutionType2, triggerData5, automationTrigger4, false, startDate4, endDate4, iIntValue, automationTriggerProcessor.clock, 16, null);
    }

    @Nullable
    public final Object cancel(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        for (String str : list) {
            this.preparedTriggers.remove(str);
            this.scheduleGroups.remove(str);
        }
        Object objDeleteTriggers = this.store.deleteTriggers(list, continuation);
        return objDeleteTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteTriggers : Unit.INSTANCE;
    }
}
