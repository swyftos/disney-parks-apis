package com.disney.wdpro.eservices_ui.commons.config;

import androidx.room.f0;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.eservices_ui.commons.dto.DatabaseInfoEntity;
import com.disney.wdpro.eservices_ui.commons.utils.TimestampConverter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao_Impl;", "Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;", "databaseInfo", "", "insertDatabaseInfo", "(Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDatabaseInfoForTesting", "(Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;)J", "getDatabaseInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getDatabaseInfoList", "()Ljava/util/List;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfDatabaseInfoEntity", "Landroidx/room/j;", "Lcom/disney/wdpro/eservices_ui/commons/utils/TimestampConverter;", "__timestampConverter", "Lcom/disney/wdpro/eservices_ui/commons/utils/TimestampConverter;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DatabaseInfoDao_Impl extends DatabaseInfoDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final f0 __db;

    @NotNull
    private final androidx.room.j<DatabaseInfoEntity> __insertAdapterOfDatabaseInfoEntity;

    @NotNull
    private final TimestampConverter __timestampConverter;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public DatabaseInfoDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__timestampConverter = new TimestampConverter();
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseInfoEntity = new androidx.room.j<DatabaseInfoEntity>() { // from class: com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `DatabaseInfo` (`id`,`lastUpdate`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, DatabaseInfoEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.f(1, entity.getId());
                String strDateToTimestamp = DatabaseInfoDao_Impl.this.__timestampConverter.dateToTimestamp(entity.getLastUpdate());
                if (strDateToTimestamp == null) {
                    statement.h(2);
                } else {
                    statement.R0(2, strDateToTimestamp);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final DatabaseInfoEntity getDatabaseInfo$lambda$0(String str, DatabaseInfoDao_Impl databaseInfoDao_Impl, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            int iD = m9.o.d(dVarC0, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            int iD2 = m9.o.d(dVarC0, "lastUpdate");
            DatabaseInfoEntity databaseInfoEntity = null;
            String strL1 = null;
            if (dVarC0.A0()) {
                int i = (int) dVarC0.getLong(iD);
                if (!dVarC0.isNull(iD2)) {
                    strL1 = dVarC0.L1(iD2);
                }
                Date dateFromTimestamp = databaseInfoDao_Impl.__timestampConverter.fromTimestamp(strL1);
                if (dateFromTimestamp == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                }
                databaseInfoEntity = new DatabaseInfoEntity(i, dateFromTimestamp);
            }
            dVarC0.close();
            return databaseInfoEntity;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getDatabaseInfoList$lambda$0(String str, DatabaseInfoDao_Impl databaseInfoDao_Impl, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            int iD = m9.o.d(dVarC0, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            int iD2 = m9.o.d(dVarC0, "lastUpdate");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                int i = (int) dVarC0.getLong(iD);
                Date dateFromTimestamp = databaseInfoDao_Impl.__timestampConverter.fromTimestamp(dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2));
                if (dateFromTimestamp == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                }
                arrayList.add(new DatabaseInfoEntity(i, dateFromTimestamp));
            }
            dVarC0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertDatabaseInfo$lambda$0(DatabaseInfoDao_Impl databaseInfoDao_Impl, DatabaseInfoEntity databaseInfoEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return databaseInfoDao_Impl.__insertAdapterOfDatabaseInfoEntity.insertAndReturnId(bVar, databaseInfoEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertDatabaseInfoForTesting$lambda$0(DatabaseInfoDao_Impl databaseInfoDao_Impl, DatabaseInfoEntity databaseInfoEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return databaseInfoDao_Impl.__insertAdapterOfDatabaseInfoEntity.insertAndReturnId(bVar, databaseInfoEntity);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao
    @Nullable
    public Object getDatabaseInfo(@NotNull Continuation<? super DatabaseInfoEntity> continuation) {
        final String str = "SELECT * FROM DatabaseInfo LIMIT 1";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.n
            public final Object invoke(Object obj) {
                return DatabaseInfoDao_Impl.getDatabaseInfo$lambda$0(str, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao
    @NotNull
    public List<DatabaseInfoEntity> getDatabaseInfoList() {
        final String str = "SELECT * FROM DatabaseInfo";
        return (List) m9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.m
            public final Object invoke(Object obj) {
                return DatabaseInfoDao_Impl.getDatabaseInfoList$lambda$0(str, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao
    @Nullable
    public Object insertDatabaseInfo(@NotNull final DatabaseInfoEntity databaseInfoEntity, @NotNull Continuation<? super Long> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.o
            public final Object invoke(Object obj) {
                return Long.valueOf(DatabaseInfoDao_Impl.insertDatabaseInfo$lambda$0(this.a, databaseInfoEntity, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao
    public long insertDatabaseInfoForTesting(@NotNull final DatabaseInfoEntity databaseInfo) {
        Intrinsics.checkNotNullParameter(databaseInfo, "databaseInfo");
        return ((Number) m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.l
            public final Object invoke(Object obj) {
                return Long.valueOf(DatabaseInfoDao_Impl.insertDatabaseInfoForTesting$lambda$0(this.a, databaseInfo, (q9.b) obj));
            }
        })).longValue();
    }
}
