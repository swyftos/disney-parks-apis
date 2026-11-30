package com.disney.wdpro.tangram.config.storage;

import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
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
public final class LoadedVersionDao_Impl implements LoadedVersionDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter __insertAdapterOfLoadedVersionEntity = new EntityInsertAdapter() { // from class: com.disney.wdpro.tangram.config.storage.LoadedVersionDao_Impl.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, LoadedVersionEntity loadedVersionEntity) {
            if (loadedVersionEntity.getRawKey() == null) {
                sQLiteStatement.bindNull(1);
            } else {
                sQLiteStatement.bindText(1, loadedVersionEntity.getRawKey());
            }
            sQLiteStatement.bindLong(2, loadedVersionEntity.getCode());
            if (loadedVersionEntity.getMd5() == null) {
                sQLiteStatement.bindNull(3);
            } else {
                sQLiteStatement.bindText(3, loadedVersionEntity.getMd5());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `table_loaded_version` (`rawKey`,`code`,`md5`) VALUES (?,?,?)";
        }
    };

    public static /* synthetic */ Integer $r8$lambda$1G1RpjGdPxhApbWDMakiKGyPBkk(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from table_loaded_version");
        try {
            sQLiteStatementPrepare.step();
            return Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static /* synthetic */ Object $r8$lambda$83r4tDmSuZPE3iADLp6higuJ88k(LoadedVersionDao_Impl loadedVersionDao_Impl, LoadedVersionEntity loadedVersionEntity, Continuation continuation) {
        loadedVersionDao_Impl.getClass();
        return LoadedVersionDao.DefaultImpls.insertOrUpdate(loadedVersionDao_Impl, loadedVersionEntity, continuation);
    }

    public static /* synthetic */ Unit $r8$lambda$QjWwVq_6l5qxlgrqhDTd2FowKKI(LoadedVersionDao_Impl loadedVersionDao_Impl, List list, SQLiteConnection sQLiteConnection) throws Exception {
        loadedVersionDao_Impl.__insertAdapterOfLoadedVersionEntity.insert(sQLiteConnection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: $r8$lambda$RYTqMdP69XOY5__-zlZUH-oNxqw, reason: not valid java name */
    public static /* synthetic */ Unit m3085$r8$lambda$RYTqMdP69XOY5__zlZUHoNxqw(LoadedVersionDao_Impl loadedVersionDao_Impl, LoadedVersionEntity loadedVersionEntity, SQLiteConnection sQLiteConnection) throws Exception {
        loadedVersionDao_Impl.__insertAdapterOfLoadedVersionEntity.insert(sQLiteConnection, loadedVersionEntity);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List $r8$lambda$SwIvlAkXoSNeyqEy_0SR5ImB1v8(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_loaded_version");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "rawKey");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "code");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "md5");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                int i = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                }
                arrayList.add(new LoadedVersionEntity(text2, i, text));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public LoadedVersionDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.tangram.config.storage.LoadedVersionDao
    public Object deletedAll(Continuation continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.LoadedVersionDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadedVersionDao_Impl.$r8$lambda$1G1RpjGdPxhApbWDMakiKGyPBkk((SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.LoadedVersionDao
    public Flow getLoadedVersionEntitiesFlow() {
        return FlowUtil.createFlow(this.__db, false, new String[]{"table_loaded_version"}, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.LoadedVersionDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadedVersionDao_Impl.$r8$lambda$SwIvlAkXoSNeyqEy_0SR5ImB1v8((SQLiteConnection) obj);
            }
        });
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertEntity(final LoadedVersionEntity loadedVersionEntity, Continuation continuation) {
        loadedVersionEntity.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.LoadedVersionDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadedVersionDao_Impl.m3085$r8$lambda$RYTqMdP69XOY5__zlZUHoNxqw(this.f$0, loadedVersionEntity, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertList(final List<? extends LoadedVersionEntity> list, Continuation continuation) {
        list.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.LoadedVersionDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadedVersionDao_Impl.$r8$lambda$QjWwVq_6l5qxlgrqhDTd2FowKKI(this.f$0, list, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.LoadedVersionDao
    public Object insertOrUpdate(final LoadedVersionEntity loadedVersionEntity, Continuation continuation) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.LoadedVersionDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadedVersionDao_Impl.$r8$lambda$83r4tDmSuZPE3iADLp6higuJ88k(this.f$0, loadedVersionEntity, (Continuation) obj);
            }
        }, continuation);
    }
}
