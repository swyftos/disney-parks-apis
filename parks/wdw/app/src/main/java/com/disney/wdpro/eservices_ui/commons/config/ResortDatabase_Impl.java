package com.disney.wdpro.eservices_ui.commons.config;

import androidx.room.m0;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase_Impl;", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Li9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Li9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao;", "resortCardDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao;", "Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao;", "contentDetailDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao;", "Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao;", "ctaLabelDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao;", "Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao;", "databaseInfoDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao;", "Lkotlin/Lazy;", "_resortCardDao", "Lkotlin/Lazy;", "_contentDetailDao", "_ctaLabelDao", "_databaseInfoDao", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortDatabase_Impl extends ResortDatabase {

    @NotNull
    private final Lazy<ResortCardDao> _resortCardDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.eservices_ui.commons.config.z
        public final Object invoke() {
            return ResortDatabase_Impl._resortCardDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<ContentDetailDao> _contentDetailDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.eservices_ui.commons.config.a0
        public final Object invoke() {
            return ResortDatabase_Impl._contentDetailDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<CtaLabelDao> _ctaLabelDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.eservices_ui.commons.config.b0
        public final Object invoke() {
            return ResortDatabase_Impl._ctaLabelDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<DatabaseInfoDao> _databaseInfoDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.eservices_ui.commons.config.c0
        public final Object invoke() {
            return ResortDatabase_Impl._databaseInfoDao$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentDetailDao_Impl _contentDetailDao$lambda$0(ResortDatabase_Impl resortDatabase_Impl) {
        return new ContentDetailDao_Impl(resortDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CtaLabelDao_Impl _ctaLabelDao$lambda$0(ResortDatabase_Impl resortDatabase_Impl) {
        return new CtaLabelDao_Impl(resortDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseInfoDao_Impl _databaseInfoDao$lambda$0(ResortDatabase_Impl resortDatabase_Impl) {
        return new DatabaseInfoDao_Impl(resortDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResortCardDao_Impl _resortCardDao$lambda$0(ResortDatabase_Impl resortDatabase_Impl) {
        return new ResortCardDao_Impl(resortDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(true, new String[]{"ResortCard", "ContentDetail", "CtaLabel", "DatabaseInfo"});
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortDatabase
    @NotNull
    public ContentDetailDao contentDetailDao() {
        return (ContentDetailDao) this._contentDetailDao.getValue();
    }

    @NotNull
    public List<i9.b> createAutoMigrations(@NotNull Map<KClass<? extends i9.a>, ? extends i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @NotNull
    protected androidx.room.r createInvalidationTracker() {
        return new androidx.room.r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"ResortCard", "ContentDetail", "CtaLabel", "DatabaseInfo"});
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortDatabase
    @NotNull
    public CtaLabelDao ctaLabelDao() {
        return (CtaLabelDao) this._ctaLabelDao.getValue();
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortDatabase
    @NotNull
    public DatabaseInfoDao databaseInfoDao() {
        return (DatabaseInfoDao) this._databaseInfoDao.getValue();
    }

    @NotNull
    public Set<KClass<? extends i9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ResortCardDao.class), ResortCardDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ContentDetailDao.class), ContentDetailDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(CtaLabelDao.class), CtaLabelDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(DatabaseInfoDao.class), DatabaseInfoDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortDatabase
    @NotNull
    public ResortCardDao resortCardDao() {
        return (ResortCardDao) this._resortCardDao.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m284createOpenDelegate() {
        return new m0() { // from class: com.disney.wdpro.eservices_ui.commons.config.ResortDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(4, "2b5b9891f97668208c68822bae12b9af", "bfae081db4cc9b803dde3aecc65c1781");
            }

            public void createAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `ResortCard` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `facilityId` INTEGER NOT NULL)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `ContentDetail` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `title` TEXT NOT NULL, `state` TEXT NOT NULL, `description` TEXT NOT NULL, `resortCardId` INTEGER NOT NULL, FOREIGN KEY(`resortCardId`) REFERENCES `ResortCard`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_ContentDetail_resortCardId` ON `ContentDetail` (`resortCardId`)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `CtaLabel` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `pageName` TEXT NOT NULL, `text` TEXT NOT NULL, `primary` INTEGER NOT NULL, `deepLink` TEXT NOT NULL, `analyticsTrackAction` TEXT NOT NULL, `contentDetailId` INTEGER NOT NULL, FOREIGN KEY(`contentDetailId`) REFERENCES `ContentDetail`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_CtaLabel_contentDetailId` ON `CtaLabel` (`contentDetailId`)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseInfo` (`id` INTEGER NOT NULL, `lastUpdate` TEXT NOT NULL, PRIMARY KEY(`id`))");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                q9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '2b5b9891f97668208c68822bae12b9af')");
            }

            public void dropAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "DROP TABLE IF EXISTS `ResortCard`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `ContentDetail`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `CtaLabel`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseInfo`");
            }

            public void onCreate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onOpen(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "PRAGMA foreign_keys = ON");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            public void onPostMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onPreMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                m9.c.b(connection);
            }

            public m0.a onValidateSchema(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, new m9.t.a(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "INTEGER", false, 1, (String) null, 1));
                linkedHashMap.put("facilityId", new m9.t.a("facilityId", "INTEGER", true, 0, (String) null, 1));
                m9.t tVar = new m9.t("ResortCard", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                m9.t.b bVar = m9.t.e;
                m9.t tVarA = bVar.a(connection, "ResortCard");
                if (!tVar.equals(tVarA)) {
                    return new m0.a(false, "ResortCard(com.disney.wdpro.eservices_ui.commons.dto.ResortCardEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, new m9.t.a(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "INTEGER", false, 1, (String) null, 1));
                linkedHashMap2.put("title", new m9.t.a("title", "TEXT", true, 0, (String) null, 1));
                linkedHashMap2.put("state", new m9.t.a("state", "TEXT", true, 0, (String) null, 1));
                linkedHashMap2.put(ResortConfigurationModel.MB_DESC_KEY, new m9.t.a(ResortConfigurationModel.MB_DESC_KEY, "TEXT", true, 0, (String) null, 1));
                linkedHashMap2.put("resortCardId", new m9.t.a("resortCardId", "INTEGER", true, 0, (String) null, 1));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(new m9.t.c("ResortCard", "CASCADE", "NO ACTION", CollectionsKt.listOf("resortCardId"), CollectionsKt.listOf(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID)));
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new m9.t.d("index_ContentDetail_resortCardId", false, CollectionsKt.listOf("resortCardId"), CollectionsKt.listOf("ASC")));
                m9.t tVar2 = new m9.t("ContentDetail", linkedHashMap2, linkedHashSet, linkedHashSet2);
                m9.t tVarA2 = bVar.a(connection, "ContentDetail");
                if (!tVar2.equals(tVarA2)) {
                    return new m0.a(false, "ContentDetail(com.disney.wdpro.eservices_ui.commons.dto.ContentDetailEntity).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, new m9.t.a(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "INTEGER", false, 1, (String) null, 1));
                linkedHashMap3.put("pageName", new m9.t.a("pageName", "TEXT", true, 0, (String) null, 1));
                linkedHashMap3.put("text", new m9.t.a("text", "TEXT", true, 0, (String) null, 1));
                linkedHashMap3.put("primary", new m9.t.a("primary", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap3.put("deepLink", new m9.t.a("deepLink", "TEXT", true, 0, (String) null, 1));
                linkedHashMap3.put("analyticsTrackAction", new m9.t.a("analyticsTrackAction", "TEXT", true, 0, (String) null, 1));
                linkedHashMap3.put("contentDetailId", new m9.t.a("contentDetailId", "INTEGER", true, 0, (String) null, 1));
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                linkedHashSet3.add(new m9.t.c("ContentDetail", "CASCADE", "NO ACTION", CollectionsKt.listOf("contentDetailId"), CollectionsKt.listOf(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID)));
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                linkedHashSet4.add(new m9.t.d("index_CtaLabel_contentDetailId", false, CollectionsKt.listOf("contentDetailId"), CollectionsKt.listOf("ASC")));
                m9.t tVar3 = new m9.t("CtaLabel", linkedHashMap3, linkedHashSet3, linkedHashSet4);
                m9.t tVarA3 = bVar.a(connection, "CtaLabel");
                if (!tVar3.equals(tVarA3)) {
                    return new m0.a(false, "CtaLabel(com.disney.wdpro.eservices_ui.commons.dto.CtaLabelEntity).\n Expected:\n" + tVar3 + "\n Found:\n" + tVarA3);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, new m9.t.a(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "INTEGER", true, 1, (String) null, 1));
                linkedHashMap4.put("lastUpdate", new m9.t.a("lastUpdate", "TEXT", true, 0, (String) null, 1));
                m9.t tVar4 = new m9.t("DatabaseInfo", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                m9.t tVarA4 = bVar.a(connection, "DatabaseInfo");
                if (tVar4.equals(tVarA4)) {
                    return new m0.a(true, (String) null);
                }
                return new m0.a(false, "DatabaseInfo(com.disney.wdpro.eservices_ui.commons.dto.DatabaseInfoEntity).\n Expected:\n" + tVar4 + "\n Found:\n" + tVarA4);
            }
        };
    }
}
