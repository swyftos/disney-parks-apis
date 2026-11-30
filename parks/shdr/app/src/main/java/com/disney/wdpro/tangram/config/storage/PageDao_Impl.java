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
public final class PageDao_Impl implements PageDao {
    private final RoomDatabase __db;
    private final TangramConverters __tangramConverters = new TangramConverters();
    private final EntityInsertAdapter __insertAdapterOfPageEntity = new EntityInsertAdapter() { // from class: com.disney.wdpro.tangram.config.storage.PageDao_Impl.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, PageEntity pageEntity) {
            if (pageEntity.getId() == null) {
                sQLiteStatement.bindNull(1);
            } else {
                sQLiteStatement.bindText(1, pageEntity.getId());
            }
            String strPageBeanToStr = PageDao_Impl.this.__tangramConverters.pageBeanToStr(pageEntity.getPageBean());
            if (strPageBeanToStr == null) {
                sQLiteStatement.bindNull(2);
            } else {
                sQLiteStatement.bindText(2, strPageBeanToStr);
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `table_page` (`id`,`page_bean`) VALUES (?,?)";
        }
    };

    public static /* synthetic */ Unit $r8$lambda$QqsxliDYaEXO6xIEWWPJaYF1aF0(PageDao_Impl pageDao_Impl, PageEntity pageEntity, SQLiteConnection sQLiteConnection) throws Exception {
        pageDao_Impl.__insertAdapterOfPageEntity.insert(sQLiteConnection, pageEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: $r8$lambda$W2KheEQTpnBVlBE-EAslZjzmK3Y, reason: not valid java name */
    public static /* synthetic */ Unit m3086$r8$lambda$W2KheEQTpnBVlBEEAslZjzmK3Y(PageDao_Impl pageDao_Impl, List list, SQLiteConnection sQLiteConnection) throws Exception {
        pageDao_Impl.__insertAdapterOfPageEntity.insert(sQLiteConnection, (Iterable<Object>) list);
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
    public static /* synthetic */ PageEntity $r8$lambda$WJggX_Gx1KFReyNsrvAcwiLJ_Z4(PageDao_Impl pageDao_Impl, String str, SQLiteConnection sQLiteConnection) {
        pageDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_page where id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.bindNull(1);
            } else {
                sQLiteStatementPrepare.bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "page_bean");
            PageEntity pageEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                pageEntity = new PageEntity(text2, pageDao_Impl.__tangramConverters.strToPageBean(text));
            }
            sQLiteStatementPrepare.close();
            return pageEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List $r8$lambda$bjzI8seCNRwHuFUB5vtzZgfBmE8(PageDao_Impl pageDao_Impl, SQLiteConnection sQLiteConnection) {
        pageDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_page");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "page_bean");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new PageEntity(text2, pageDao_Impl.__tangramConverters.strToPageBean(text)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static /* synthetic */ List $r8$lambda$nPBINItWJjn6s32Pynu_d2XY2eM(PageDao_Impl pageDao_Impl, SQLiteConnection sQLiteConnection) {
        pageDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_page");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "page_bean");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new PageEntity(text2, pageDao_Impl.__tangramConverters.strToPageBean(text)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public PageDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.tangram.config.storage.PageDao
    public Flow getPageEntitiesFlow() {
        return FlowUtil.createFlow(this.__db, false, new String[]{"table_page"}, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.PageDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDao_Impl.$r8$lambda$nPBINItWJjn6s32Pynu_d2XY2eM(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.disney.wdpro.tangram.config.storage.PageDao
    public Object getPageEntityById(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.PageDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDao_Impl.$r8$lambda$WJggX_Gx1KFReyNsrvAcwiLJ_Z4(this.f$0, str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.PageDao
    public Object getPageEntityList(Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.PageDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDao_Impl.$r8$lambda$bjzI8seCNRwHuFUB5vtzZgfBmE8(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertEntity(final PageEntity pageEntity, Continuation continuation) {
        pageEntity.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.PageDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDao_Impl.$r8$lambda$QqsxliDYaEXO6xIEWWPJaYF1aF0(this.f$0, pageEntity, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertList(final List<? extends PageEntity> list, Continuation continuation) {
        list.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.PageDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDao_Impl.m3086$r8$lambda$W2KheEQTpnBVlBEEAslZjzmK3Y(this.f$0, list, (SQLiteConnection) obj);
            }
        }, continuation);
    }
}
