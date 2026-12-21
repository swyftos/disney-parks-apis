package com.urbanairship.automation.engine;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import androidx.room.Upsert;
import com.urbanairship.db.SuspendingBatchedQueryHelper;
import com.urbanairship.preferencecenter.data.PreferenceCenterConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Dao
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\ba\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0097@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH§@¢\u0006\u0002\u0010\tJ\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0097@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0097@¢\u0006\u0002\u0010\tJ\u001c\u0010\u0014\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0097@¢\u0006\u0002\u0010\tJ$\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H§@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0015\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\bH§@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0097@¢\u0006\u0002\u0010\tJ$\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH§@¢\u0006\u0002\u0010\tJ \u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH§@¢\u0006\u0002\u0010\u0018J,\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001a\u001a\u00020\u00052\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0#H\u0097@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0017H§@¢\u0006\u0002\u0010'J>\u0010(\u001a\b\u0012\u0004\u0012\u00020!0\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020!0)H\u0097@¢\u0006\u0002\u0010*J\u001c\u0010+\u001a\u00020\u00032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170\bH§@¢\u0006\u0002\u0010\tJ\u001c\u0010-\u001a\u00020\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001e0\bH\u0097@¢\u0006\u0002\u0010\tJ\u001c\u0010/\u001a\u00020\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001e0\bH§@¢\u0006\u0002\u0010\t¨\u00060À\u0006\u0003"}, d2 = {"Lcom/urbanairship/automation/engine/AutomationDao;", "", "deleteSchedules", "", "group", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ids", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSchedulesBatchInternal", "deleteTrigger", "scheduleId", "triggerId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTriggers", "scheduleIds", "triggerIds", "", "(Ljava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTriggersExcluding", "deleteTriggersInternal", "getAllSchedules", "Lcom/urbanairship/automation/engine/ScheduleEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSchedule", PreferenceCenterConfig.KEY_ID, "getSchedules", "getSchedulesBatchInternal", "getTrigger", "Lcom/urbanairship/automation/engine/TriggerEntity;", "getTriggersScheduleIds", "updateSchedule", "Lcom/urbanairship/automation/engine/AutomationScheduleData;", "closure", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateScheduleInternal", "schedule", "(Lcom/urbanairship/automation/engine/ScheduleEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertSchedules", "Lkotlin/Function2;", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertSchedulesInternal", "schedules", "upsertTriggers", "triggers", "upsertTriggersInternal", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutomationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomationStore.kt\ncom/urbanairship/automation/engine/AutomationDao\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,419:1\n1603#2,9:420\n1855#2:429\n1856#2:431\n1612#2:432\n1194#2,2:433\n1222#2,4:435\n1549#2:439\n1620#2,2:440\n1622#2:443\n1#3:430\n1#3:442\n*S KotlinDebug\n*F\n+ 1 AutomationStore.kt\ncom/urbanairship/automation/engine/AutomationDao\n*L\n213#1:420,9\n213#1:429\n213#1:431\n213#1:432\n214#1:433,2\n214#1:435,4\n218#1:439\n218#1:440,2\n218#1:443\n213#1:430\n*E\n"})
public interface AutomationDao {

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$deleteTriggersExcluding$1, reason: invalid class name */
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
            return AutomationDao.deleteTriggersExcluding$suspendImpl(AutomationDao.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$updateSchedule$1, reason: invalid class name and case insensitive filesystem */
    static final class C05211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05211(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationDao.updateSchedule$suspendImpl(AutomationDao.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$upsertSchedules$1, reason: invalid class name and case insensitive filesystem */
    static final class C05221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05221(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationDao.upsertSchedules$suspendImpl(AutomationDao.this, null, null, this);
        }
    }

    @Query("DELETE FROM schedules WHERE `group` = :group")
    @Nullable
    Object deleteSchedules(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Transaction
    @Nullable
    default Object deleteSchedules(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        return deleteSchedules$suspendImpl(this, list, continuation);
    }

    @Query("DELETE FROM schedules WHERE (scheduleId IN (:ids))")
    @Nullable
    Object deleteSchedulesBatchInternal(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation);

    @Query("DELETE FROM automation_trigger_data WHERE scheduleId = :scheduleId AND triggerId = :triggerId")
    @Transaction
    @Nullable
    Object deleteTrigger(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);

    @Transaction
    @Nullable
    default Object deleteTriggers(@NotNull String str, @NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
        return deleteTriggers$suspendImpl(this, str, set, continuation);
    }

    @Transaction
    @Nullable
    default Object deleteTriggers(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        return deleteTriggers$suspendImpl(this, list, continuation);
    }

    @Transaction
    @Nullable
    default Object deleteTriggersExcluding(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        return deleteTriggersExcluding$suspendImpl(this, list, continuation);
    }

    @Query("DELETE FROM automation_trigger_data WHERE scheduleId = :scheduleIds AND triggerId IN (:triggerIds) ")
    @Nullable
    Object deleteTriggersInternal(@NotNull String str, @NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation);

    @Query("DELETE FROM automation_trigger_data WHERE scheduleId IN (:scheduleIds)")
    @Nullable
    Object deleteTriggersInternal(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT * FROM schedules")
    @Nullable
    Object getAllSchedules(@NotNull Continuation<? super List<ScheduleEntity>> continuation);

    @Query("SELECT * FROM schedules WHERE scheduleId = :id")
    @Nullable
    Object getSchedule(@NotNull String str, @NotNull Continuation<? super ScheduleEntity> continuation);

    @Query("SELECT * FROM schedules WHERE (`group` = :group)")
    @Nullable
    Object getSchedules(@NotNull String str, @NotNull Continuation<? super List<ScheduleEntity>> continuation);

    @Transaction
    @Nullable
    default Object getSchedules(@NotNull List<String> list, @NotNull Continuation<? super List<ScheduleEntity>> continuation) {
        return getSchedules$suspendImpl(this, list, continuation);
    }

    @Query("SELECT * FROM schedules WHERE (scheduleId IN (:ids))")
    @Nullable
    Object getSchedulesBatchInternal(@NotNull List<String> list, @NotNull Continuation<? super List<ScheduleEntity>> continuation);

    @Query("SELECT * FROM automation_trigger_data WHERE scheduleId = :scheduleId AND triggerId = :triggerId LIMIT 1")
    @Transaction
    @Nullable
    Object getTrigger(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super TriggerEntity> continuation);

    @Query("SELECT scheduleId FROM automation_trigger_data")
    @Nullable
    Object getTriggersScheduleIds(@NotNull Continuation<? super List<String>> continuation);

    @Transaction
    @Nullable
    default Object updateSchedule(@NotNull String str, @NotNull Function1<? super AutomationScheduleData, AutomationScheduleData> function1, @NotNull Continuation<? super AutomationScheduleData> continuation) {
        return updateSchedule$suspendImpl(this, str, function1, continuation);
    }

    @Update
    @Nullable
    Object updateScheduleInternal(@NotNull ScheduleEntity scheduleEntity, @NotNull Continuation<? super Unit> continuation);

    @Transaction
    @Nullable
    default Object upsertSchedules(@NotNull List<String> list, @NotNull Function2<? super String, ? super AutomationScheduleData, AutomationScheduleData> function2, @NotNull Continuation<? super List<AutomationScheduleData>> continuation) {
        return upsertSchedules$suspendImpl(this, list, function2, continuation);
    }

    @Insert(onConflict = 1)
    @Nullable
    Object upsertSchedulesInternal(@NotNull List<ScheduleEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Transaction
    @Nullable
    default Object upsertTriggers(@NotNull List<TriggerEntity> list, @NotNull Continuation<? super Unit> continuation) {
        return upsertTriggers$suspendImpl(this, list, continuation);
    }

    @Upsert
    @Nullable
    Object upsertTriggersInternal(@NotNull List<TriggerEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        @Transaction
        @Deprecated
        @Nullable
        public static Object upsertSchedules(@NotNull AutomationDao automationDao, @NotNull List<String> list, @NotNull Function2<? super String, ? super AutomationScheduleData, AutomationScheduleData> function2, @NotNull Continuation<? super List<AutomationScheduleData>> continuation) {
            return AutomationDao.super.upsertSchedules(list, function2, continuation);
        }

        @Transaction
        @Deprecated
        @Nullable
        public static Object getSchedules(@NotNull AutomationDao automationDao, @NotNull List<String> list, @NotNull Continuation<? super List<ScheduleEntity>> continuation) {
            return AutomationDao.super.getSchedules(list, continuation);
        }

        @Transaction
        @Deprecated
        @Nullable
        public static Object updateSchedule(@NotNull AutomationDao automationDao, @NotNull String str, @NotNull Function1<? super AutomationScheduleData, AutomationScheduleData> function1, @NotNull Continuation<? super AutomationScheduleData> continuation) {
            return AutomationDao.super.updateSchedule(str, function1, continuation);
        }

        @Transaction
        @Deprecated
        @Nullable
        public static Object deleteSchedules(@NotNull AutomationDao automationDao, @NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
            Object objDeleteSchedules = AutomationDao.super.deleteSchedules(list, continuation);
            return objDeleteSchedules == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteSchedules : Unit.INSTANCE;
        }

        @Transaction
        @Deprecated
        @Nullable
        public static Object upsertTriggers(@NotNull AutomationDao automationDao, @NotNull List<TriggerEntity> list, @NotNull Continuation<? super Unit> continuation) {
            Object objUpsertTriggers = AutomationDao.super.upsertTriggers(list, continuation);
            return objUpsertTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpsertTriggers : Unit.INSTANCE;
        }

        @Transaction
        @Deprecated
        @Nullable
        public static Object deleteTriggers(@NotNull AutomationDao automationDao, @NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
            Object objDeleteTriggers = AutomationDao.super.deleteTriggers(list, continuation);
            return objDeleteTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteTriggers : Unit.INSTANCE;
        }

        @Transaction
        @Deprecated
        @Nullable
        public static Object deleteTriggersExcluding(@NotNull AutomationDao automationDao, @NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
            Object objDeleteTriggersExcluding = AutomationDao.super.deleteTriggersExcluding(list, continuation);
            return objDeleteTriggersExcluding == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteTriggersExcluding : Unit.INSTANCE;
        }

        @Transaction
        @Deprecated
        @Nullable
        public static Object deleteTriggers(@NotNull AutomationDao automationDao, @NotNull String str, @NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
            Object objDeleteTriggers = AutomationDao.super.deleteTriggers(str, set, continuation);
            return objDeleteTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteTriggers : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Transaction
    static /* synthetic */ Object upsertSchedules$suspendImpl(AutomationDao automationDao, List<String> list, Function2<? super String, ? super AutomationScheduleData, AutomationScheduleData> function2, Continuation<? super List<AutomationScheduleData>> continuation) {
        C05221 c05221;
        if (continuation instanceof C05221) {
            c05221 = (C05221) continuation;
            int i = c05221.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05221.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05221 = automationDao.new C05221(continuation);
            }
        } else {
            c05221 = automationDao.new C05221(continuation);
        }
        Object schedules = c05221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schedules);
            c05221.L$0 = automationDao;
            c05221.L$1 = list;
            c05221.L$2 = function2;
            c05221.label = 1;
            schedules = automationDao.getSchedules(list, c05221);
            if (schedules == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list2 = (List) c05221.L$0;
                ResultKt.throwOnFailure(schedules);
                return list2;
            }
            function2 = (Function2) c05221.L$2;
            list = (List) c05221.L$1;
            automationDao = (AutomationDao) c05221.L$0;
            ResultKt.throwOnFailure(schedules);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) schedules).iterator();
        while (it.hasNext()) {
            AutomationScheduleData scheduleData = ((ScheduleEntity) it.next()).toScheduleData();
            if (scheduleData != null) {
                arrayList.add(scheduleData);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            linkedHashMap.put(((AutomationScheduleData) obj).getSchedule().getIdentifier(), obj);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            AutomationScheduleData automationScheduleDataInvoke = function2.invoke(str, linkedHashMap.get(str));
            ScheduleEntity scheduleEntityFromScheduleData = ScheduleEntity.INSTANCE.fromScheduleData(automationScheduleDataInvoke);
            arrayList2.add(automationScheduleDataInvoke);
            arrayList3.add(scheduleEntityFromScheduleData);
        }
        c05221.L$0 = arrayList2;
        c05221.L$1 = null;
        c05221.L$2 = null;
        c05221.label = 2;
        return automationDao.upsertSchedulesInternal(arrayList3, c05221) == coroutine_suspended ? coroutine_suspended : arrayList2;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$getSchedules$2, reason: invalid class name and case insensitive filesystem */
    static final class C05202 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        C05202(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05202 c05202 = AutomationDao.this.new C05202(continuation);
            c05202.L$0 = obj;
            return c05202;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List list, Continuation continuation) {
            return ((C05202) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> list = (List) this.L$0;
                AutomationDao automationDao = AutomationDao.this;
                this.label = 1;
                obj = automationDao.getSchedulesBatchInternal(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Transaction
    static /* synthetic */ Object getSchedules$suspendImpl(AutomationDao automationDao, List<String> list, Continuation<? super List<ScheduleEntity>> continuation) {
        return SuspendingBatchedQueryHelper.INSTANCE.collectBatched(list, automationDao.new C05202(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Transaction
    static /* synthetic */ Object updateSchedule$suspendImpl(AutomationDao automationDao, String str, Function1<? super AutomationScheduleData, AutomationScheduleData> function1, Continuation<? super AutomationScheduleData> continuation) {
        C05211 c05211;
        AutomationScheduleData scheduleData;
        if (continuation instanceof C05211) {
            c05211 = (C05211) continuation;
            int i = c05211.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05211.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05211 = automationDao.new C05211(continuation);
            }
        } else {
            c05211 = automationDao.new C05211(continuation);
        }
        Object schedule = c05211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05211.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schedule);
            c05211.L$0 = automationDao;
            c05211.L$1 = function1;
            c05211.label = 1;
            schedule = automationDao.getSchedule(str, c05211);
            if (schedule == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AutomationScheduleData automationScheduleData = (AutomationScheduleData) c05211.L$0;
                ResultKt.throwOnFailure(schedule);
                return automationScheduleData;
            }
            function1 = (Function1) c05211.L$1;
            automationDao = (AutomationDao) c05211.L$0;
            ResultKt.throwOnFailure(schedule);
        }
        ScheduleEntity scheduleEntity = (ScheduleEntity) schedule;
        if (scheduleEntity == null || (scheduleData = scheduleEntity.toScheduleData()) == null) {
            return null;
        }
        AutomationScheduleData automationScheduleDataInvoke = function1.invoke(scheduleData);
        ScheduleEntity scheduleEntityFromScheduleData = ScheduleEntity.INSTANCE.fromScheduleData(automationScheduleDataInvoke);
        c05211.L$0 = automationScheduleDataInvoke;
        c05211.L$1 = null;
        c05211.label = 2;
        return automationDao.updateScheduleInternal(scheduleEntityFromScheduleData, c05211) == coroutine_suspended ? coroutine_suspended : automationScheduleDataInvoke;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$deleteSchedules$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AutomationDao.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List list, Continuation continuation) {
            return ((AnonymousClass2) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> list = (List) this.L$0;
                AutomationDao automationDao = AutomationDao.this;
                this.label = 1;
                if (automationDao.deleteSchedulesBatchInternal(list, this) == coroutine_suspended) {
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

    @Transaction
    static /* synthetic */ Object deleteSchedules$suspendImpl(AutomationDao automationDao, List<String> list, Continuation<? super Unit> continuation) {
        Object objRunBatched = SuspendingBatchedQueryHelper.INSTANCE.runBatched(list, automationDao.new AnonymousClass2(null), continuation);
        return objRunBatched == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunBatched : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$upsertTriggers$2, reason: invalid class name and case insensitive filesystem */
    static final class C05232 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        C05232(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05232 c05232 = AutomationDao.this.new C05232(continuation);
            c05232.L$0 = obj;
            return c05232;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List list, Continuation continuation) {
            return ((C05232) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<TriggerEntity> list = (List) this.L$0;
                AutomationDao automationDao = AutomationDao.this;
                this.label = 1;
                if (automationDao.upsertTriggersInternal(list, this) == coroutine_suspended) {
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

    @Transaction
    static /* synthetic */ Object upsertTriggers$suspendImpl(AutomationDao automationDao, List<TriggerEntity> list, Continuation<? super Unit> continuation) {
        Object objRunBatched = SuspendingBatchedQueryHelper.INSTANCE.runBatched(list, automationDao.new C05232(null), continuation);
        return objRunBatched == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunBatched : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$deleteTriggers$2, reason: invalid class name and case insensitive filesystem */
    static final class C05182 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        C05182(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05182 c05182 = AutomationDao.this.new C05182(continuation);
            c05182.L$0 = obj;
            return c05182;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List list, Continuation continuation) {
            return ((C05182) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> list = (List) this.L$0;
                AutomationDao automationDao = AutomationDao.this;
                this.label = 1;
                if (automationDao.deleteTriggersInternal(list, this) == coroutine_suspended) {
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

    @Transaction
    static /* synthetic */ Object deleteTriggers$suspendImpl(AutomationDao automationDao, List<String> list, Continuation<? super Unit> continuation) {
        Object objRunBatched = SuspendingBatchedQueryHelper.INSTANCE.runBatched(list, automationDao.new C05182(null), continuation);
        return objRunBatched == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunBatched : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Transaction
    static /* synthetic */ Object deleteTriggersExcluding$suspendImpl(AutomationDao automationDao, List<String> list, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = automationDao.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = automationDao.new AnonymousClass1(continuation);
        }
        Object triggersScheduleIds = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(triggersScheduleIds);
            anonymousClass1.L$0 = automationDao;
            anonymousClass1.L$1 = list;
            anonymousClass1.label = 1;
            triggersScheduleIds = automationDao.getTriggersScheduleIds(anonymousClass1);
            if (triggersScheduleIds == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                list = (List) anonymousClass1.L$1;
                automationDao = (AutomationDao) anonymousClass1.L$0;
                ResultKt.throwOnFailure(triggersScheduleIds);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(triggersScheduleIds);
            }
            return Unit.INSTANCE;
        }
        List list2 = (List) triggersScheduleIds;
        if (list2 == null) {
            return Unit.INSTANCE;
        }
        List listMinus = CollectionsKt.minus(list2, CollectionsKt.toSet(list));
        SuspendingBatchedQueryHelper suspendingBatchedQueryHelper = SuspendingBatchedQueryHelper.INSTANCE;
        C05192 c05192 = automationDao.new C05192(null);
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        if (suspendingBatchedQueryHelper.runBatched(listMinus, c05192, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$deleteTriggersExcluding$2, reason: invalid class name and case insensitive filesystem */
    static final class C05192 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        C05192(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05192 c05192 = AutomationDao.this.new C05192(continuation);
            c05192.L$0 = obj;
            return c05192;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List list, Continuation continuation) {
            return ((C05192) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> list = (List) this.L$0;
                AutomationDao automationDao = AutomationDao.this;
                this.label = 1;
                if (automationDao.deleteTriggersInternal(list, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationDao$deleteTriggers$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $scheduleIds;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Continuation continuation) {
            super(2, continuation);
            this.$scheduleIds = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = AutomationDao.this.new AnonymousClass4(this.$scheduleIds, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set set, Continuation continuation) {
            return ((AnonymousClass4) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Set<String> set = (Set) this.L$0;
                AutomationDao automationDao = AutomationDao.this;
                String str = this.$scheduleIds;
                this.label = 1;
                if (automationDao.deleteTriggersInternal(str, set, this) == coroutine_suspended) {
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

    @Transaction
    static /* synthetic */ Object deleteTriggers$suspendImpl(AutomationDao automationDao, String str, Set<String> set, Continuation<? super Unit> continuation) {
        Object objRunBatched = SuspendingBatchedQueryHelper.INSTANCE.runBatched(set, automationDao.new AnonymousClass4(str, null), continuation);
        return objRunBatched == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunBatched : Unit.INSTANCE;
    }
}
