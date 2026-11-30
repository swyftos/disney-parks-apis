package hi0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.salesforce.android.smi.database.room.AuthorizationDatabase;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import ii0.DatabaseAuthorizationToken;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kn0.h;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0003\u0014\u0018\u001c\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u0012B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f*\u00020\b2\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\f*\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\f*\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b\u000b\u0010#¨\u0006%"}, d2 = {"Lhi0/d;", "", "Landroid/content/Context;", "context", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "authDatabase", "<init>", "(Landroid/content/Context;Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;)V", "Ljava/util/logging/Logger;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "f", "(Ljava/util/logging/Logger;Ljava/lang/Exception;)V", "g", "(Ljava/util/logging/Logger;)V", "h", "a", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "hi0/d$d", "b", "Lhi0/d$d;", "migration7to8", "hi0/d$b", "c", "Lhi0/d$b;", "migration12to13", "hi0/d$c", "d", "Lhi0/d$c;", "migration13to14", "", "Lb9/b;", "[Lb9/b;", "()[Lb9/b;", "allMigrations", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AuthorizationDatabase authDatabase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final C0016d migration7to8;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final b migration12to13;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final c migration13to14;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final b9.b[] allMigrations;

    /* JADX INFO: renamed from: hi0.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lhi0/d$a;", "Lqh0/h;", "Lhi0/d;", "Landroid/content/Context;", "<init>", "()V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends h<d, Context> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final d j(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AuthorizationDatabase authorizationDatabase = null;
            return new d(context, authorizationDatabase, 2, authorizationDatabase);
        }

        private Companion() {
            super(new Function1() { // from class: hi0.c
                public final Object invoke(Object obj) {
                    return d.Companion.j((Context) obj);
                }
            }, null, null, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"hi0/d$b", "Lb9/b;", "Lk9/c;", "db", "", "migrate", "(Lk9/c;)V", "", "a", "Ljava/lang/String;", "TAG", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "b", "Ljava/util/logging/Logger;", "logger", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Instrumented
    public static final class b extends b9.b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String TAG;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Logger logger;

        b() {
            super(12, 13);
            this.TAG = "Migration12to13";
            this.logger = Logger.getLogger("Migration12to13");
        }

        public void migrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.beginTransaction();
            this.logger.log(Level.INFO, "Migration transaction begin");
            boolean z = db instanceof SQLiteDatabase;
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `_new_DatabaseOptionItem` (\n`optionId` TEXT NOT NULL,\n`title` TEXT,\n`type` TEXT NOT NULL,\n`sortId` INTEGER NOT NULL,\n`optionValue` TEXT DEFAULT NULL,\n`parentId` TEXT NOT NULL,\nPRIMARY KEY(`optionId`,`parentId`)\n)");
            } else {
                db.G0("CREATE TABLE IF NOT EXISTS `_new_DatabaseOptionItem` (\n`optionId` TEXT NOT NULL,\n`title` TEXT,\n`type` TEXT NOT NULL,\n`sortId` INTEGER NOT NULL,\n`optionValue` TEXT DEFAULT NULL,\n`parentId` TEXT NOT NULL,\nPRIMARY KEY(`optionId`,`parentId`)\n)");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `_new_DatabaseFormOptionItemCrossRef` (\n`parentSectionId` INTEGER NOT NULL,\n`parentId` TEXT NOT NULL,\nPRIMARY KEY(`parentSectionId`,`parentId`),\nFOREIGN KEY(`parentSectionId`) REFERENCES `DatabaseSelectInput`(`parentSectionId`) ON UPDATE CASCADE ON DELETE CASCADE\n)");
            } else {
                db.G0("CREATE TABLE IF NOT EXISTS `_new_DatabaseFormOptionItemCrossRef` (\n`parentSectionId` INTEGER NOT NULL,\n`parentId` TEXT NOT NULL,\nPRIMARY KEY(`parentSectionId`,`parentId`),\nFOREIGN KEY(`parentSectionId`) REFERENCES `DatabaseSelectInput`(`parentSectionId`) ON UPDATE CASCADE ON DELETE CASCADE\n)");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `DatabaseItemWithInteractionsCrossRef` (\n`itemId` INTEGER NOT NULL,\n`parentId` TEXT NOT NULL,\nPRIMARY KEY(`itemId`,`parentId`),\nFOREIGN KEY(`itemId`) REFERENCES `DatabaseItemWithInteractions`(`itemId`) ON UPDATE CASCADE ON DELETE CASCADE\n)");
            } else {
                db.G0("CREATE TABLE IF NOT EXISTS `DatabaseItemWithInteractionsCrossRef` (\n`itemId` INTEGER NOT NULL,\n`parentId` TEXT NOT NULL,\nPRIMARY KEY(`itemId`,`parentId`),\nFOREIGN KEY(`itemId`) REFERENCES `DatabaseItemWithInteractions`(`itemId`) ON UPDATE CASCADE ON DELETE CASCADE\n)");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_DatabaseItemWithInteractionsCrossRef_parentId`\nON `DatabaseItemWithInteractionsCrossRef` (`parentId`)");
            } else {
                db.G0("CREATE INDEX IF NOT EXISTS `index_DatabaseItemWithInteractionsCrossRef_parentId`\nON `DatabaseItemWithInteractionsCrossRef` (`parentId`)");
            }
            try {
                try {
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO _new_DatabaseOptionItem (optionId, title, type, sortId, optionValue, parentId)\nSELECT DatabaseOptionItem.optionId as optionId, title, type, sortId, optionValue, DatabaseOptionItemCrossRef.entryId as parentId\nFROM DatabaseOptionItem\nJOIN DatabaseOptionItemCrossRef ON DatabaseOptionItem.optionId=DatabaseOptionItemCrossRef.optionId");
                    } else {
                        db.G0("INSERT OR REPLACE INTO _new_DatabaseOptionItem (optionId, title, type, sortId, optionValue, parentId)\nSELECT DatabaseOptionItem.optionId as optionId, title, type, sortId, optionValue, DatabaseOptionItemCrossRef.entryId as parentId\nFROM DatabaseOptionItem\nJOIN DatabaseOptionItemCrossRef ON DatabaseOptionItem.optionId=DatabaseOptionItemCrossRef.optionId");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO _new_DatabaseOptionItem (optionId, title, type, sortId, optionValue, parentId)\nSELECT DatabaseOptionItem.optionId as optionId, title, type, sortId, optionValue, DatabaseFormOptionItemSelectionCrossRef.id as parentId\nFROM DatabaseOptionItem\nJOIN DatabaseFormOptionItemSelectionCrossRef ON DatabaseOptionItem.optionId=DatabaseFormOptionItemSelectionCrossRef.optionId");
                    } else {
                        db.G0("INSERT OR REPLACE INTO _new_DatabaseOptionItem (optionId, title, type, sortId, optionValue, parentId)\nSELECT DatabaseOptionItem.optionId as optionId, title, type, sortId, optionValue, DatabaseFormOptionItemSelectionCrossRef.id as parentId\nFROM DatabaseOptionItem\nJOIN DatabaseFormOptionItemSelectionCrossRef ON DatabaseOptionItem.optionId=DatabaseFormOptionItemSelectionCrossRef.optionId");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO _new_DatabaseOptionItem (optionId, title, type, sortId, optionValue, parentId)\nSELECT DatabaseOptionItem.optionId as optionId, title, type, sortId, optionValue,\n    'FormOptionItemCrossRef' || CAST(DatabaseFormOptionItemCrossRef.parentSectionId AS VARCHAR(255)) as parentId\nFROM DatabaseOptionItem\nJOIN DatabaseFormOptionItemCrossRef ON DatabaseOptionItem.optionId=DatabaseFormOptionItemCrossRef.optionId");
                    } else {
                        db.G0("INSERT OR REPLACE INTO _new_DatabaseOptionItem (optionId, title, type, sortId, optionValue, parentId)\nSELECT DatabaseOptionItem.optionId as optionId, title, type, sortId, optionValue,\n    'FormOptionItemCrossRef' || CAST(DatabaseFormOptionItemCrossRef.parentSectionId AS VARCHAR(255)) as parentId\nFROM DatabaseOptionItem\nJOIN DatabaseFormOptionItemCrossRef ON DatabaseOptionItem.optionId=DatabaseFormOptionItemCrossRef.optionId");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO _new_DatabaseFormOptionItemCrossRef (parentSectionId, parentId)\nSELECT DatabaseFormOptionItemCrossRef.parentSectionId,\n    'FormOptionItemCrossRef' || CAST(DatabaseFormOptionItemCrossRef.parentSectionId AS VARCHAR(255)) as parentId\nFROM DatabaseFormOptionItemCrossRef");
                    } else {
                        db.G0("INSERT OR REPLACE INTO _new_DatabaseFormOptionItemCrossRef (parentSectionId, parentId)\nSELECT DatabaseFormOptionItemCrossRef.parentSectionId,\n    'FormOptionItemCrossRef' || CAST(DatabaseFormOptionItemCrossRef.parentSectionId AS VARCHAR(255)) as parentId\nFROM DatabaseFormOptionItemCrossRef");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE `DatabaseOptionItem`");
                    } else {
                        db.G0("DROP TABLE `DatabaseOptionItem`");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE `_new_DatabaseOptionItem` RENAME TO `DatabaseOptionItem`");
                    } else {
                        db.G0("ALTER TABLE `_new_DatabaseOptionItem` RENAME TO `DatabaseOptionItem`");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE `DatabaseFormOptionItemCrossRef`");
                    } else {
                        db.G0("DROP TABLE `DatabaseFormOptionItemCrossRef`");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE `_new_DatabaseFormOptionItemCrossRef` RENAME TO `DatabaseFormOptionItemCrossRef`");
                    } else {
                        db.G0("ALTER TABLE `_new_DatabaseFormOptionItemCrossRef` RENAME TO `DatabaseFormOptionItemCrossRef`");
                    }
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_DatabaseFormOptionItemCrossRef_parentId`\nON `DatabaseFormOptionItemCrossRef` (`parentId`)");
                    } else {
                        db.G0("CREATE INDEX IF NOT EXISTS `index_DatabaseFormOptionItemCrossRef_parentId`\nON `DatabaseFormOptionItemCrossRef` (`parentId`)");
                    }
                    d dVar = d.this;
                    Logger logger = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger, "logger");
                    dVar.g(logger);
                    db.X0();
                    d dVar2 = d.this;
                    Logger logger2 = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger2, "logger");
                    dVar2.h(logger2);
                    db.c1();
                } catch (Exception e) {
                    d dVar3 = d.this;
                    Logger logger3 = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger3, "logger");
                    dVar3.f(logger3, e);
                    throw e;
                }
            } catch (Throwable th) {
                d dVar4 = d.this;
                Logger logger4 = this.logger;
                Intrinsics.checkNotNullExpressionValue(logger4, "logger");
                dVar4.h(logger4);
                db.c1();
                throw th;
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"hi0/d$c", "Lb9/b;", "Lk9/c;", "db", "", "migrate", "(Lk9/c;)V", "", "a", "Ljava/lang/String;", "TAG", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "b", "Ljava/util/logging/Logger;", "logger", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Instrumented
    @SourceDebugExtension({"SMAP\nMigrations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Migrations.kt\ncom/salesforce/android/smi/database/room/migration/Migrations$migration13to14$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n1869#2,2:290\n*S KotlinDebug\n*F\n+ 1 Migrations.kt\ncom/salesforce/android/smi/database/room/migration/Migrations$migration13to14$1\n*L\n246#1:290,2\n*E\n"})
    public static final class c extends b9.b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String TAG;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Logger logger;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)J"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.database.room.migration.Migrations$migration13to14$1$migrate$1$1", f = "Migrations.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Long>, Object> {
            int j;
            final /* synthetic */ d k;
            final /* synthetic */ DatabaseAuthorizationToken l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, DatabaseAuthorizationToken databaseAuthorizationToken, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = dVar;
                this.l = databaseAuthorizationToken;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, this.l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                ai0.c cVarE = this.k.authDatabase.e();
                DatabaseAuthorizationToken databaseAuthorizationToken = this.l;
                this.j = 1;
                Object objE = cVarE.e(databaseAuthorizationToken, this);
                return objE == coroutine_suspended ? coroutine_suspended : objE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Long> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.database.room.migration.Migrations$migration13to14$1$migrate$1$2", f = "Migrations.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nMigrations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Migrations.kt\ncom/salesforce/android/smi/database/room/migration/Migrations$migration13to14$1$migrate$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1#2:290\n*E\n"})
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ d k;
            final /* synthetic */ DatabaseAuthorizationToken l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d dVar, DatabaseAuthorizationToken databaseAuthorizationToken, Continuation<? super b> continuation) {
                super(2, continuation);
                this.k = dVar;
                this.l = databaseAuthorizationToken;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.k, this.l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ai0.c cVarE = this.k.authDatabase.e();
                    boolean isAuthenticated = this.l.getIsAuthenticated();
                    this.j = 1;
                    obj = cVarE.j(isAuthenticated, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                DatabaseAuthorizationToken databaseAuthorizationToken = (DatabaseAuthorizationToken) obj;
                if (databaseAuthorizationToken == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (databaseAuthorizationToken.getIsAuthenticated() != this.l.getIsAuthenticated()) {
                    throw new IllegalStateException("isAuthenticated");
                }
                if (!Intrinsics.areEqual(databaseAuthorizationToken.getJwt(), this.l.getJwt())) {
                    throw new IllegalStateException("jwt");
                }
                if (Intrinsics.areEqual(databaseAuthorizationToken.getRefreshToken(), this.l.getRefreshToken())) {
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("refreshToken");
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c() {
            super(13, 14);
            this.TAG = "Migration13to14";
            this.logger = Logger.getLogger("Migration13to14");
        }

        public void migrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.beginTransaction();
            this.logger.log(Level.INFO, "Migration transaction begin");
            try {
                try {
                    Cursor cursorT1 = db.T1("SELECT jwt, refreshToken, isAuthenticated, lastEventId FROM DatabaseAuthorizationToken");
                    int columnIndex = cursorT1.getColumnIndex("jwt");
                    int columnIndex2 = cursorT1.getColumnIndex("refreshToken");
                    int columnIndex3 = cursorT1.getColumnIndex("isAuthenticated");
                    int columnIndex4 = cursorT1.getColumnIndex("lastEventId");
                    ArrayList<DatabaseAuthorizationToken> arrayList = new ArrayList();
                    while (true) {
                        boolean z = true;
                        if (!cursorT1.moveToNext()) {
                            break;
                        }
                        String string = cursorT1.getString(columnIndex);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = cursorT1.getString(columnIndex2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        if (cursorT1.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        String string3 = cursorT1.getString(columnIndex4);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        arrayList.add(new DatabaseAuthorizationToken(string, string2, string3, z));
                    }
                    this.logger.log(Level.INFO, "Migrate existing auth tokens: " + arrayList.size());
                    d dVar = d.this;
                    for (DatabaseAuthorizationToken databaseAuthorizationToken : arrayList) {
                        Logger logger = this.logger;
                        Level level = Level.INFO;
                        logger.log(level, "Migrate auth entry start");
                        i.f((CoroutineContext) null, new a(dVar, databaseAuthorizationToken, null), 1, (Object) null);
                        i.f((CoroutineContext) null, new b(dVar, databaseAuthorizationToken, null), 1, (Object) null);
                        this.logger.log(level, "Migrate auth entry end");
                    }
                    d dVar2 = d.this;
                    Logger logger2 = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger2, "logger");
                    dVar2.g(logger2);
                    if (db instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE `DatabaseAuthorizationToken`");
                    } else {
                        db.G0("DROP TABLE `DatabaseAuthorizationToken`");
                    }
                    db.X0();
                    d dVar3 = d.this;
                    Logger logger3 = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger3, "logger");
                    dVar3.h(logger3);
                    db.c1();
                } catch (Exception e) {
                    d dVar4 = d.this;
                    Logger logger4 = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger4, "logger");
                    dVar4.f(logger4, e);
                    throw e;
                }
            } catch (Throwable th) {
                d dVar5 = d.this;
                Logger logger5 = this.logger;
                Intrinsics.checkNotNullExpressionValue(logger5, "logger");
                dVar5.h(logger5);
                db.c1();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: hi0.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"hi0/d$d", "Lb9/b;", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "current", "", "tmpJwt", "tmpRefresh", "a", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;Ljava/lang/String;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "Lk9/c;", "db", "", "migrate", "(Lk9/c;)V", "Ljava/lang/String;", "TAG", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "b", "Ljava/util/logging/Logger;", "logger", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Instrumented
    public static final class C0016d extends b9.b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String TAG;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Logger logger;

        C0016d() {
            super(7, 8);
            this.TAG = "Migration7to8";
            this.logger = Logger.getLogger("Migration7to8");
        }

        private final Auth a(Auth current, String tmpJwt, String tmpRefresh) {
            if (tmpJwt == null || tmpRefresh == null) {
                return current;
            }
            Auth jwt$default = Auth.Companion.parseJwt$default(Auth.INSTANCE, tmpJwt, tmpRefresh, null, false, false, 20, null);
            return (current == null || jwt$default.getClaims().getIssuedAt().compareTo(current.getClaims().getIssuedAt()) > 0) ? jwt$default : current;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
        /* JADX WARN: Undo finally extract visitor
        java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
        	at jadx.core.utils.Pair.hashCode(Pair.java:35)
        	at java.base/java.util.HashMap.hash(HashMap.java:338)
        	at java.base/java.util.HashMap.getNode(HashMap.java:576)
        	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
        	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
         */
        public void migrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.beginTransaction();
            boolean z = db instanceof SQLiteDatabase;
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `_new_DatabaseAuthorizationToken`\n(`jwt` TEXT NOT NULL, `refreshToken` TEXT NOT NULL, `lastEventId` TEXT NOT NULL DEFAULT '0',\n`isAuthenticated` INTEGER NOT NULL DEFAULT false, PRIMARY KEY(`isAuthenticated`))");
            } else {
                db.G0("CREATE TABLE IF NOT EXISTS `_new_DatabaseAuthorizationToken`\n(`jwt` TEXT NOT NULL, `refreshToken` TEXT NOT NULL, `lastEventId` TEXT NOT NULL DEFAULT '0',\n`isAuthenticated` INTEGER NOT NULL DEFAULT false, PRIMARY KEY(`isAuthenticated`))");
            }
            try {
                try {
                    Cursor cursorT1 = db.T1("SELECT jwt, refreshToken FROM DatabaseAuthorizationToken");
                    int columnIndex = cursorT1.getColumnIndex("jwt");
                    int columnIndex2 = cursorT1.getColumnIndex("refreshToken");
                    Auth authA = null;
                    while (cursorT1.moveToNext()) {
                        authA = a(authA, !cursorT1.isNull(columnIndex) ? cursorT1.getString(columnIndex) : null, !cursorT1.isNull(columnIndex2) ? cursorT1.getString(columnIndex2) : null);
                    }
                    if (authA != null) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("jwt", authA.getRawJwt());
                        contentValues.put("refreshToken", authA.getRefreshToken());
                        contentValues.put("lastEventId", "0");
                        contentValues.put("isAuthenticated", Boolean.FALSE);
                        db.c0("_new_DatabaseAuthorizationToken", 1, contentValues);
                    } else {
                        this.logger.log(Level.INFO, "No existing authorization tokens found");
                    }
                    d dVar = d.this;
                    Logger logger = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger, "logger");
                    dVar.g(logger);
                    if (z) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE `DatabaseAuthorizationToken`");
                    } else {
                        db.G0("DROP TABLE `DatabaseAuthorizationToken`");
                    }
                    if (z) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE `_new_DatabaseAuthorizationToken` RENAME TO `DatabaseAuthorizationToken`");
                    } else {
                        db.G0("ALTER TABLE `_new_DatabaseAuthorizationToken` RENAME TO `DatabaseAuthorizationToken`");
                    }
                } catch (Exception e) {
                    d dVar2 = d.this;
                    Logger logger2 = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger2, "logger");
                    dVar2.f(logger2, e);
                    if (z) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE `DatabaseAuthorizationToken`");
                    } else {
                        db.G0("DROP TABLE `DatabaseAuthorizationToken`");
                    }
                    if (z) {
                        SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE `_new_DatabaseAuthorizationToken` RENAME TO `DatabaseAuthorizationToken`");
                    }
                }
                d dVar3 = d.this;
                Logger logger3 = this.logger;
                Intrinsics.checkNotNullExpressionValue(logger3, "logger");
                dVar3.h(logger3);
                db.X0();
                db.c1();
            } catch (Throwable th) {
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE `DatabaseAuthorizationToken`");
                } else {
                    db.G0("DROP TABLE `DatabaseAuthorizationToken`");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE `_new_DatabaseAuthorizationToken` RENAME TO `DatabaseAuthorizationToken`");
                } else {
                    db.G0("ALTER TABLE `_new_DatabaseAuthorizationToken` RENAME TO `DatabaseAuthorizationToken`");
                }
                d dVar4 = d.this;
                Logger logger4 = this.logger;
                Intrinsics.checkNotNullExpressionValue(logger4, "logger");
                dVar4.h(logger4);
                db.X0();
                db.c1();
                throw th;
            }
        }
    }

    public d(Context context, AuthorizationDatabase authorizationDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authorizationDatabase, "authDatabase");
        this.authDatabase = authorizationDatabase;
        C0016d c0016d = new C0016d();
        this.migration7to8 = c0016d;
        b bVar = new b();
        this.migration12to13 = bVar;
        c cVar = new c();
        this.migration13to14 = cVar;
        this.allMigrations = new b9.b[]{c0016d, bVar, cVar};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Logger logger, Exception exc) {
        logger.log(Level.INFO, "Migration failure: " + exc.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Logger logger) {
        logger.log(Level.INFO, "Migration end successful");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Logger logger) {
        logger.log(Level.INFO, "Migration transaction end");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b9.b[] getAllMigrations() {
        return this.allMigrations;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d(Context context, AuthorizationDatabase authorizationDatabase, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            AuthorizationDatabase.Companion companion = AuthorizationDatabase.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            authorizationDatabase = (AuthorizationDatabase) companion.h(applicationContext);
        }
        this(context, authorizationDatabase);
    }
}
