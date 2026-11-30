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
public final class TabDao_Impl implements TabDao {
    private final RoomDatabase __db;
    private final TangramConverters __tangramConverters = new TangramConverters();
    private final EntityInsertAdapter __insertAdapterOfTabEntity = new EntityInsertAdapter() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, TabEntity tabEntity) {
            if (tabEntity.getId() == null) {
                sQLiteStatement.bindNull(1);
            } else {
                sQLiteStatement.bindText(1, tabEntity.getId());
            }
            String strTabBeanToStr = TabDao_Impl.this.__tangramConverters.tabBeanToStr(tabEntity.getTabBean());
            if (strTabBeanToStr == null) {
                sQLiteStatement.bindNull(2);
            } else {
                sQLiteStatement.bindText(2, strTabBeanToStr);
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `table_tab` (`id`,`tab_bean`) VALUES (?,?)";
        }
    };

    /* JADX INFO: renamed from: $r8$lambda$J6GPnnBPNPneZ-Cf-0QX4vcWSXQ, reason: not valid java name */
    public static /* synthetic */ List m3093$r8$lambda$J6GPnnBPNPneZCf0QX4vcWSXQ(TabDao_Impl tabDao_Impl, SQLiteConnection sQLiteConnection) {
        tabDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_tab");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tab_bean");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new TabEntity(text2, tabDao_Impl.__tangramConverters.strToTabBean(text)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static /* synthetic */ Unit $r8$lambda$OAQBRB2vbvziQEk_ohzNsatOhnk(TabDao_Impl tabDao_Impl, List list, SQLiteConnection sQLiteConnection) throws Exception {
        tabDao_Impl.__insertAdapterOfTabEntity.insert(sQLiteConnection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List $r8$lambda$T9FcaXljtd96LRFilTA82la5YXM(TabDao_Impl tabDao_Impl, SQLiteConnection sQLiteConnection) {
        tabDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_tab");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tab_bean");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new TabEntity(text2, tabDao_Impl.__tangramConverters.strToTabBean(text)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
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
    public static /* synthetic */ TabEntity $r8$lambda$Ten8SvrDdt3JyGhh6BtvCvvOsWs(TabDao_Impl tabDao_Impl, String str, SQLiteConnection sQLiteConnection) {
        tabDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_tab where id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.bindNull(1);
            } else {
                sQLiteStatementPrepare.bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tab_bean");
            TabEntity tabEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                tabEntity = new TabEntity(text2, tabDao_Impl.__tangramConverters.strToTabBean(text));
            }
            sQLiteStatementPrepare.close();
            return tabEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$UKH4_TEkjT-R3FyGiljnuwep5p0, reason: not valid java name */
    public static /* synthetic */ Integer m3094$r8$lambda$UKH4_TEkjTR3FyGiljnuwep5p0(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from table_tab");
        try {
            sQLiteStatementPrepare.step();
            return Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$bKnmO0lH0EhpUd_xtpPwZoB9K-E, reason: not valid java name */
    public static /* synthetic */ Object m3095$r8$lambda$bKnmO0lH0EhpUd_xtpPwZoB9KE(TabDao_Impl tabDao_Impl, TabEntity tabEntity, Continuation continuation) {
        tabDao_Impl.getClass();
        return TabDao.DefaultImpls.insertOrUpdateTab(tabDao_Impl, tabEntity, continuation);
    }

    public static /* synthetic */ Unit $r8$lambda$lSLLFkNsOWlEcmBQZKD02vXdB1Q(TabDao_Impl tabDao_Impl, TabEntity tabEntity, SQLiteConnection sQLiteConnection) throws Exception {
        tabDao_Impl.__insertAdapterOfTabEntity.insert(sQLiteConnection, tabEntity);
        return Unit.INSTANCE;
    }

    public TabDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.tangram.config.storage.TabDao
    public Object deletedAll(Continuation continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabDao_Impl.m3094$r8$lambda$UKH4_TEkjTR3FyGiljnuwep5p0((SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TabDao
    public Flow getTabEntitiesFlow() {
        return FlowUtil.createFlow(this.__db, false, new String[]{"table_tab"}, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabDao_Impl.m3093$r8$lambda$J6GPnnBPNPneZCf0QX4vcWSXQ(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.disney.wdpro.tangram.config.storage.TabDao
    public Object getTabEntityById(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabDao_Impl.$r8$lambda$Ten8SvrDdt3JyGhh6BtvCvvOsWs(this.f$0, str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TabDao
    public Object getTabEntityList(Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabDao_Impl.$r8$lambda$T9FcaXljtd96LRFilTA82la5YXM(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertEntity(final TabEntity tabEntity, Continuation continuation) {
        tabEntity.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabDao_Impl.$r8$lambda$lSLLFkNsOWlEcmBQZKD02vXdB1Q(this.f$0, tabEntity, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertList(final List<? extends TabEntity> list, Continuation continuation) {
        list.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabDao_Impl.$r8$lambda$OAQBRB2vbvziQEk_ohzNsatOhnk(this.f$0, list, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TabDao
    public Object insertOrUpdateTab(final TabEntity tabEntity, Continuation continuation) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.TabDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabDao_Impl.m3095$r8$lambda$bKnmO0lH0EhpUd_xtpPwZoB9KE(this.f$0, tabEntity, (Continuation) obj);
            }
        }, continuation);
    }
}
