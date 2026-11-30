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
public final class StyleDao_Impl implements StyleDao {
    private final RoomDatabase __db;
    private final TangramConverters __tangramConverters = new TangramConverters();
    private final EntityInsertAdapter __insertAdapterOfStyleEntity = new EntityInsertAdapter() { // from class: com.disney.wdpro.tangram.config.storage.StyleDao_Impl.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, StyleEntity styleEntity) {
            if (styleEntity.getId() == null) {
                sQLiteStatement.bindNull(1);
            } else {
                sQLiteStatement.bindText(1, styleEntity.getId());
            }
            String strStyleSchemeToStr = StyleDao_Impl.this.__tangramConverters.styleSchemeToStr(styleEntity.getStyle());
            if (strStyleSchemeToStr == null) {
                sQLiteStatement.bindNull(2);
            } else {
                sQLiteStatement.bindText(2, strStyleSchemeToStr);
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `table_style` (`id`,`style`) VALUES (?,?)";
        }
    };

    /* JADX INFO: renamed from: $r8$lambda$HP_wK_vFETmho0ne7aT-JSRIz5g, reason: not valid java name */
    public static /* synthetic */ Unit m3088$r8$lambda$HP_wK_vFETmho0ne7aTJSRIz5g(StyleDao_Impl styleDao_Impl, List list, SQLiteConnection sQLiteConnection) throws Exception {
        styleDao_Impl.__insertAdapterOfStyleEntity.insert(sQLiteConnection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List $r8$lambda$TUNk5C5ceHbsckYP4Bh2iYr6xcI(StyleDao_Impl styleDao_Impl, SQLiteConnection sQLiteConnection) {
        styleDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_style");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "style");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new StyleEntity(text2, styleDao_Impl.__tangramConverters.strToStyleScheme(text)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$X8hVRw5zjU7yvlnyi8s6A-Tf-Pk, reason: not valid java name */
    public static /* synthetic */ List m3089$r8$lambda$X8hVRw5zjU7yvlnyi8s6ATfPk(StyleDao_Impl styleDao_Impl, SQLiteConnection sQLiteConnection) {
        styleDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_style");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "style");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                arrayList.add(new StyleEntity(text2, styleDao_Impl.__tangramConverters.strToStyleScheme(text)));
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
    /* JADX INFO: renamed from: $r8$lambda$Yqb4fIMWUXFmkjsY9NXK-rew1QM, reason: not valid java name */
    public static /* synthetic */ StyleEntity m3090$r8$lambda$Yqb4fIMWUXFmkjsY9NXKrew1QM(StyleDao_Impl styleDao_Impl, String str, SQLiteConnection sQLiteConnection) {
        styleDao_Impl.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from table_style where id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.bindNull(1);
            } else {
                sQLiteStatementPrepare.bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "style");
            StyleEntity styleEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                styleEntity = new StyleEntity(text2, styleDao_Impl.__tangramConverters.strToStyleScheme(text));
            }
            sQLiteStatementPrepare.close();
            return styleEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$eUbcnYhW4PJ2iV-fSetxPs6mwY4, reason: not valid java name */
    public static /* synthetic */ Unit m3091$r8$lambda$eUbcnYhW4PJ2iVfSetxPs6mwY4(StyleDao_Impl styleDao_Impl, StyleEntity styleEntity, SQLiteConnection sQLiteConnection) throws Exception {
        styleDao_Impl.__insertAdapterOfStyleEntity.insert(sQLiteConnection, styleEntity);
        return Unit.INSTANCE;
    }

    public StyleDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.tangram.config.storage.StyleDao
    public Flow getStyleEntitiesFlow() {
        return FlowUtil.createFlow(this.__db, false, new String[]{"table_style"}, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.StyleDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StyleDao_Impl.$r8$lambda$TUNk5C5ceHbsckYP4Bh2iYr6xcI(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.disney.wdpro.tangram.config.storage.StyleDao
    public Object getStyleEntityById(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.StyleDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StyleDao_Impl.m3090$r8$lambda$Yqb4fIMWUXFmkjsY9NXKrew1QM(this.f$0, str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.StyleDao
    public Object getStyleEntityList(Continuation continuation) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.StyleDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StyleDao_Impl.m3089$r8$lambda$X8hVRw5zjU7yvlnyi8s6ATfPk(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertEntity(final StyleEntity styleEntity, Continuation continuation) {
        styleEntity.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.StyleDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StyleDao_Impl.m3091$r8$lambda$eUbcnYhW4PJ2iVfSetxPs6mwY4(this.f$0, styleEntity, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramBaseDao
    public Object insertList(final List<? extends StyleEntity> list, Continuation continuation) {
        list.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.tangram.config.storage.StyleDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StyleDao_Impl.m3088$r8$lambda$HP_wK_vFETmho0ne7aTJSRIz5g(this.f$0, list, (SQLiteConnection) obj);
            }
        }, continuation);
    }
}
