package com.urbanairship.automation.engine;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.Transaction;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.urbanairship.UALog;
import com.urbanairship.automation.engine.triggerprocessor.TriggerData;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.json.JsonException;
import com.urbanairship.preferencecenter.data.PreferenceCenterConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u001c\u0010\b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0010\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0016\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eH\u0096@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0097@¢\u0006\u0002\u0010\u000fJ \u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u001fJ,\u0010 \u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\"H\u0096@¢\u0006\u0002\u0010#J>\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u001a\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00180%H\u0096@¢\u0006\u0002\u0010&J\u001c\u0010'\u001a\u00020\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u0012\u0010\u0004\u001a\u00020\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006*"}, d2 = {"Lcom/urbanairship/automation/engine/AutomationStore;", "Landroidx/room/RoomDatabase;", "Lcom/urbanairship/automation/engine/AutomationStoreInterface;", "()V", "dao", "Lcom/urbanairship/automation/engine/AutomationDao;", "getDao$urbanairship_automation_release", "()Lcom/urbanairship/automation/engine/AutomationDao;", "deleteSchedules", "", "group", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ids", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTriggers", "scheduleID", "triggerIDs", "", "(Ljava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheduleIDs", "deleteTriggersExcluding", "getSchedule", "Lcom/urbanairship/automation/engine/AutomationScheduleData;", PreferenceCenterConfig.KEY_ID, "getSchedules", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTrigger", "Lcom/urbanairship/automation/engine/triggerprocessor/TriggerData;", "triggerID", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSchedule", "closure", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertSchedules", "Lkotlin/Function2;", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertTriggers", "triggers", "Companion", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Database(entities = {ScheduleEntity.class, TriggerEntity.class}, version = 3)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nAutomationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomationStore.kt\ncom/urbanairship/automation/engine/AutomationStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,419:1\n1603#2,9:420\n1855#2:429\n1856#2:431\n1612#2:432\n1603#2,9:433\n1855#2:442\n1856#2:444\n1612#2:445\n1603#2,9:446\n1855#2:455\n1856#2:457\n1612#2:458\n1549#2:459\n1620#2,3:460\n1#3:430\n1#3:443\n1#3:456\n*S KotlinDebug\n*F\n+ 1 AutomationStore.kt\ncom/urbanairship/automation/engine/AutomationStore\n*L\n143#1:420,9\n143#1:429\n143#1:431\n143#1:432\n147#1:433,9\n147#1:442\n147#1:444\n147#1:445\n152#1:446,9\n152#1:455\n152#1:457\n152#1:458\n189#1:459\n189#1:460,3\n143#1:430\n147#1:443\n152#1:456\n*E\n"})
public abstract class AutomationStore extends RoomDatabase implements AutomationStoreInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final AutomationStore$Companion$MIGRATION_1_2$1 MIGRATION_1_2 = new Migration() { // from class: com.urbanairship.automation.engine.AutomationStore$Companion$MIGRATION_1_2$1
        public void migrate(@NotNull SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE schedules ADD COLUMN triggerSessionId TEXT");
            db.execSQL("ALTER TABLE schedules ADD COLUMN associatedData TEXT");
        }
    };
    private static final AutomationStore$Companion$MIGRATION_2_3$1 MIGRATION_2_3 = new Migration() { // from class: com.urbanairship.automation.engine.AutomationStore$Companion$MIGRATION_2_3$1
        public void migrate(@NotNull SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("DROP TABLE automation_trigger_data");
            db.execSQL("CREATE TABLE IF NOT EXISTS automation_trigger_data (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `triggerId` TEXT NOT NULL, `scheduleId` TEXT NOT NULL, `state` TEXT NOT NULL)");
        }
    };

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationStore$getSchedule$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationStore.getSchedule$suspendImpl(AutomationStore.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationStore$getSchedules$1, reason: invalid class name and case insensitive filesystem */
    static final class C05711 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05711(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationStore.getSchedules$suspendImpl(AutomationStore.this, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationStore$getSchedules$3, reason: invalid class name */
    static final class AnonymousClass3 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationStore.getSchedules$suspendImpl(AutomationStore.this, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationStore$getSchedules$5, reason: invalid class name */
    static final class AnonymousClass5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass5(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationStore.getSchedules$suspendImpl(AutomationStore.this, (List) null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationStore$getTrigger$1, reason: invalid class name and case insensitive filesystem */
    static final class C05721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05721(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AutomationStore.getTrigger$suspendImpl(AutomationStore.this, null, null, this);
        }
    }

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Nullable
    public Object deleteSchedules(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        return deleteSchedules$suspendImpl(this, str, continuation);
    }

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Nullable
    public Object deleteSchedules(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        return deleteSchedules$suspendImpl(this, list, continuation);
    }

    @Override // com.urbanairship.automation.engine.TriggerStoreInterface
    @Nullable
    public Object deleteTriggers(@NotNull String str, @NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
        return deleteTriggers$suspendImpl(this, str, set, continuation);
    }

    @Override // com.urbanairship.automation.engine.TriggerStoreInterface
    @Nullable
    public Object deleteTriggers(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        return deleteTriggers$suspendImpl(this, list, continuation);
    }

    @Override // com.urbanairship.automation.engine.TriggerStoreInterface
    @Nullable
    public Object deleteTriggersExcluding(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        return deleteTriggersExcluding$suspendImpl(this, list, continuation);
    }

    @NotNull
    public abstract AutomationDao getDao$urbanairship_automation_release();

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Nullable
    public Object getSchedule(@NotNull String str, @NotNull Continuation<? super AutomationScheduleData> continuation) {
        return getSchedule$suspendImpl(this, str, continuation);
    }

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Nullable
    public Object getSchedules(@NotNull String str, @NotNull Continuation<? super List<AutomationScheduleData>> continuation) {
        return getSchedules$suspendImpl(this, str, continuation);
    }

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Transaction
    @Nullable
    public Object getSchedules(@NotNull List<String> list, @NotNull Continuation<? super List<AutomationScheduleData>> continuation) {
        return getSchedules$suspendImpl(this, list, continuation);
    }

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Nullable
    public Object getSchedules(@NotNull Continuation<? super List<AutomationScheduleData>> continuation) {
        return getSchedules$suspendImpl(this, continuation);
    }

    @Override // com.urbanairship.automation.engine.TriggerStoreInterface
    @Nullable
    public Object getTrigger(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super TriggerData> continuation) {
        return getTrigger$suspendImpl(this, str, str2, continuation);
    }

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Nullable
    public Object updateSchedule(@NotNull String str, @NotNull Function1<? super AutomationScheduleData, AutomationScheduleData> function1, @NotNull Continuation<? super AutomationScheduleData> continuation) {
        return updateSchedule$suspendImpl(this, str, function1, continuation);
    }

    @Override // com.urbanairship.automation.engine.ScheduleStoreInterface
    @Nullable
    public Object upsertSchedules(@NotNull List<String> list, @NotNull Function2<? super String, ? super AutomationScheduleData, AutomationScheduleData> function2, @NotNull Continuation<? super List<AutomationScheduleData>> continuation) {
        return upsertSchedules$suspendImpl(this, list, function2, continuation);
    }

    @Override // com.urbanairship.automation.engine.TriggerStoreInterface
    @Nullable
    public Object upsertTriggers(@NotNull List<TriggerData> list, @NotNull Continuation<? super Unit> continuation) {
        return upsertTriggers$suspendImpl(this, list, continuation);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u0004\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\u0010R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/automation/engine/AutomationStore$Companion;", "", "()V", "MIGRATION_1_2", "com/urbanairship/automation/engine/AutomationStore$Companion$MIGRATION_1_2$1", "Lcom/urbanairship/automation/engine/AutomationStore$Companion$MIGRATION_1_2$1;", "MIGRATION_2_3", "com/urbanairship/automation/engine/AutomationStore$Companion$MIGRATION_2_3$1", "Lcom/urbanairship/automation/engine/AutomationStore$Companion$MIGRATION_2_3$1;", "createDatabase", "Lcom/urbanairship/automation/engine/AutomationStore;", "context", "Landroid/content/Context;", "config", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "createInMemoryDatabase", "createInMemoryDatabase$urbanairship_automation_release", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final AutomationStore createDatabase(@NotNull Context context, @NotNull AirshipRuntimeConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            return (AutomationStore) Room.databaseBuilder(context, AutomationStore.class, new File(ContextCompat.getNoBackupFilesDir(context), config.getConfigOptions().appKey + "_automation_store").getAbsolutePath()).addMigrations(new Migration[]{AutomationStore.MIGRATION_1_2, AutomationStore.MIGRATION_2_3}).fallbackToDestructiveMigrationOnDowngrade().build();
        }

        @VisibleForTesting
        @NotNull
        public final AutomationStore createInMemoryDatabase$urbanairship_automation_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (AutomationStore) Room.inMemoryDatabaseBuilder(context, AutomationStore.class).allowMainThreadQueries().build();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getSchedules$suspendImpl(AutomationStore automationStore, Continuation continuation) {
        C05711 c05711;
        if (continuation instanceof C05711) {
            c05711 = (C05711) continuation;
            int i = c05711.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05711.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05711 = automationStore.new C05711(continuation);
            }
        } else {
            c05711 = automationStore.new C05711(continuation);
        }
        Object allSchedules = c05711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05711.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(allSchedules);
            AutomationDao dao$urbanairship_automation_release = automationStore.getDao$urbanairship_automation_release();
            c05711.label = 1;
            allSchedules = dao$urbanairship_automation_release.getAllSchedules(c05711);
            if (allSchedules == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(allSchedules);
        }
        List list = (List) allSchedules;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AutomationScheduleData scheduleData = ((ScheduleEntity) it.next()).toScheduleData();
            if (scheduleData != null) {
                arrayList.add(scheduleData);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getSchedules$suspendImpl(AutomationStore automationStore, String str, Continuation continuation) {
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i = anonymousClass3.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass3.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass3 = automationStore.new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = automationStore.new AnonymousClass3(continuation);
        }
        Object schedules = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass3.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schedules);
            AutomationDao dao$urbanairship_automation_release = automationStore.getDao$urbanairship_automation_release();
            anonymousClass3.label = 1;
            schedules = dao$urbanairship_automation_release.getSchedules(str, anonymousClass3);
            if (schedules == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(schedules);
        }
        List list = (List) schedules;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AutomationScheduleData scheduleData = ((ScheduleEntity) it.next()).toScheduleData();
            if (scheduleData != null) {
                arrayList.add(scheduleData);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getSchedules$suspendImpl(AutomationStore automationStore, List list, Continuation continuation) {
        AnonymousClass5 anonymousClass5;
        if (continuation instanceof AnonymousClass5) {
            anonymousClass5 = (AnonymousClass5) continuation;
            int i = anonymousClass5.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass5.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass5 = automationStore.new AnonymousClass5(continuation);
            }
        } else {
            anonymousClass5 = automationStore.new AnonymousClass5(continuation);
        }
        Object schedules = anonymousClass5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass5.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schedules);
            AutomationDao dao$urbanairship_automation_release = automationStore.getDao$urbanairship_automation_release();
            anonymousClass5.label = 1;
            schedules = dao$urbanairship_automation_release.getSchedules((List<String>) list, anonymousClass5);
            if (schedules == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
        return arrayList;
    }

    static /* synthetic */ Object updateSchedule$suspendImpl(AutomationStore automationStore, String str, Function1 function1, Continuation continuation) {
        return automationStore.getDao$urbanairship_automation_release().updateSchedule(str, function1, continuation);
    }

    static /* synthetic */ Object upsertSchedules$suspendImpl(AutomationStore automationStore, List list, Function2 function2, Continuation continuation) {
        return automationStore.getDao$urbanairship_automation_release().upsertSchedules(list, function2, continuation);
    }

    static /* synthetic */ Object deleteSchedules$suspendImpl(AutomationStore automationStore, List list, Continuation continuation) {
        Object objDeleteSchedules = automationStore.getDao$urbanairship_automation_release().deleteSchedules((List<String>) list, (Continuation<? super Unit>) continuation);
        return objDeleteSchedules == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteSchedules : Unit.INSTANCE;
    }

    static /* synthetic */ Object deleteSchedules$suspendImpl(AutomationStore automationStore, String str, Continuation continuation) {
        Object objDeleteSchedules = automationStore.getDao$urbanairship_automation_release().deleteSchedules(str, (Continuation<? super Unit>) continuation);
        return objDeleteSchedules == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteSchedules : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getSchedule$suspendImpl(AutomationStore automationStore, String str, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = automationStore.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = automationStore.new AnonymousClass1(continuation);
        }
        Object schedule = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schedule);
            AutomationDao dao$urbanairship_automation_release = automationStore.getDao$urbanairship_automation_release();
            anonymousClass1.label = 1;
            schedule = dao$urbanairship_automation_release.getSchedule(str, anonymousClass1);
            if (schedule == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(schedule);
        }
        ScheduleEntity scheduleEntity = (ScheduleEntity) schedule;
        if (scheduleEntity != null) {
            return scheduleEntity.toScheduleData();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getTrigger$suspendImpl(AutomationStore automationStore, final String str, final String str2, Continuation continuation) {
        C05721 c05721;
        if (continuation instanceof C05721) {
            c05721 = (C05721) continuation;
            int i = c05721.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05721.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05721 = automationStore.new C05721(continuation);
            }
        } else {
            c05721 = automationStore.new C05721(continuation);
        }
        Object trigger = c05721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05721.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(trigger);
                AutomationDao dao$urbanairship_automation_release = automationStore.getDao$urbanairship_automation_release();
                c05721.L$0 = str;
                c05721.L$1 = str2;
                c05721.label = 1;
                trigger = dao$urbanairship_automation_release.getTrigger(str, str2, c05721);
                if (trigger == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c05721.L$1;
                str = (String) c05721.L$0;
                ResultKt.throwOnFailure(trigger);
            }
            TriggerEntity triggerEntity = (TriggerEntity) trigger;
            if (triggerEntity != null) {
                return triggerEntity.toTriggerData();
            }
            return null;
        } catch (JsonException e) {
            UALog.w(e, new Function0() { // from class: com.urbanairship.automation.engine.AutomationStore.getTrigger.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Failed to get trigger: " + str2 + " for schedule: " + str;
                }
            });
            return null;
        }
    }

    static /* synthetic */ Object upsertTriggers$suspendImpl(AutomationStore automationStore, List list, Continuation continuation) {
        AutomationDao dao$urbanairship_automation_release = automationStore.getDao$urbanairship_automation_release();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TriggerEntity((TriggerData) it.next()));
        }
        Object objUpsertTriggers = dao$urbanairship_automation_release.upsertTriggers(arrayList, continuation);
        return objUpsertTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpsertTriggers : Unit.INSTANCE;
    }

    static /* synthetic */ Object deleteTriggersExcluding$suspendImpl(AutomationStore automationStore, List list, Continuation continuation) {
        Object objDeleteTriggersExcluding = automationStore.getDao$urbanairship_automation_release().deleteTriggersExcluding(list, continuation);
        return objDeleteTriggersExcluding == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteTriggersExcluding : Unit.INSTANCE;
    }

    static /* synthetic */ Object deleteTriggers$suspendImpl(AutomationStore automationStore, List list, Continuation continuation) {
        Object objDeleteTriggers = automationStore.getDao$urbanairship_automation_release().deleteTriggers(list, continuation);
        return objDeleteTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteTriggers : Unit.INSTANCE;
    }

    static /* synthetic */ Object deleteTriggers$suspendImpl(AutomationStore automationStore, String str, Set set, Continuation continuation) {
        Object objDeleteTriggers = automationStore.getDao$urbanairship_automation_release().deleteTriggers(str, set, continuation);
        return objDeleteTriggers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteTriggers : Unit.INSTANCE;
    }
}
