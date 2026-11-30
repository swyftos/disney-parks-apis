package com.disney.wdpro.tangram.config.storage;

import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DataSourceDao_Impl implements DataSourceDao {
    private final RoomDatabase __db;
    private final TangramConverters __tangramConverters = new TangramConverters();
    private final EntityInsertAdapter __insertAdapterOfDataSourceEntity = new EntityInsertAdapter() { // from class: com.disney.wdpro.tangram.config.storage.DataSourceDao_Impl.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, DataSourceEntity dataSourceEntity) {
            if (dataSourceEntity.getCode() == null) {
                sQLiteStatement.bindNull(1);
            } else {
                sQLiteStatement.bindText(1, dataSourceEntity.getCode());
            }
            String strDataSourceToStr = DataSourceDao_Impl.this.__tangramConverters.dataSourceToStr(dataSourceEntity.getDataSource());
            if (strDataSourceToStr == null) {
                sQLiteStatement.bindNull(2);
            } else {
                sQLiteStatement.bindText(2, strDataSourceToStr);
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `table_das` (`code`,`data_source`) VALUES (?,?)";
        }
    };

    public static /* synthetic */ Unit $r8$lambda$3RbZbdHhpsrttlK0plUtxKajX3Y(DataSourceDao_Impl dataSourceDao_Impl, List list, SQLiteConnection sQLiteConnection) throws Exception {
        dataSourceDao_Impl.__insertAdapterOfDataSourceEntity.insert(sQLiteConnection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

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
    /* JADX INFO: renamed from: $r8$lambda$B52QRilI1d-lf4ZhTXPYn06D6dY, reason: not valid java name */
    public static /* synthetic */ DataSourceEntity m3082$r8$lambda$B52QRilI1dlf4ZhTXPYn06D6dY(DataSourceDao_Impl dataSourceDao_Impl, String str, SQLiteConnection sQLiteConnection) {
        dataSourceDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_das where code = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.bindNull(1);
            } else {
                sQLiteStatementPrepare.bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "code");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_source");
            DataSourceEntity dataSourceEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dataSourceEntity = new DataSourceEntity(text2, dataSourceDao_Impl.__tangramConverters.strToDataSource(text));
            }
            sQLiteStatementPrepare.close();
            return dataSourceEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$IF2RuU_--MibJ53SvVhs2CY9SQI, reason: not valid java name */
    public static /* synthetic */ Unit m3083$r8$lambda$IF2RuU_MibJ53SvVhs2CY9SQI(DataSourceDao_Impl dataSourceDao_Impl, DataSourceEntity dataSourceEntity, SQLiteConnection sQLiteConnection) throws Exception {
        dataSourceDao_Impl.__insertAdapterOfDataSourceEntity.insert(sQLiteConnection, dataSourceEntity);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List $r8$lambda$h4e7D8qaRY38m08fkb8uorpc3so(DataSourceDao_Impl dataSourceDao_Impl, SQLiteConnection sQLiteConnection) {
        dataSourceDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_das");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "code");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_source");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new DataSourceEntity(text2, dataSourceDao_Impl.__tangramConverters.strToDataSource(text)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static /* synthetic */ List $r8$lambda$ob2feEoASSrkENHmFd91A47KZaI(DataSourceDao_Impl dataSourceDao_Impl, SQLiteConnection sQLiteConnection) {
        dataSourceDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_das");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "code");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_source");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new DataSourceEntity(text2, dataSourceDao_Impl.__tangramConverters.strToDataSource(text)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public DataSourceDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.tangram.config.storage.DataSourceDao
    public Flow getDataSourceEntitiesFlow() {
        return FlowUtil.createFlow(this.__db, false, new String[]{"table_das"}, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.DataSourceDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataSourceDao_Impl.$r8$lambda$h4e7D8qaRY38m08fkb8uorpc3so(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.disney.wdpro.tangram.config.storage.DataSourceDao
    public Object getDataSourceEntityById(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.DataSourceDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataSourceDao_Impl.m3082$r8$lambda$B52QRilI1dlf4ZhTXPYn06D6dY(this.f$0, str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.DataSourceDao
    public Object getDataSourceEntityList(Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.DataSourceDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataSourceDao_Impl.$r8$lambda$ob2feEoASSrkENHmFd91A47KZaI(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertEntity(final DataSourceEntity dataSourceEntity, Continuation continuation) {
        dataSourceEntity.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.DataSourceDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataSourceDao_Impl.m3083$r8$lambda$IF2RuU_MibJ53SvVhs2CY9SQI(this.f$0, dataSourceEntity, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertList(final List<? extends DataSourceEntity> list, Continuation continuation) {
        list.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.DataSourceDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataSourceDao_Impl.$r8$lambda$3RbZbdHhpsrttlK0plUtxKajX3Y(this.f$0, list, (SQLiteConnection) obj);
            }
        }, continuation);
    }
}
