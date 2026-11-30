package com.disney.wdpro.eservices_ui.commons.config;

import androidx.room.m0;
import androidx.room.r;
import com.disney.hkdlreservation.analytics.AnalyticsConstants;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase_Impl;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import f9.t;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001c¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase_Impl;", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Lb9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lkotlin/Lazy;", "Lpr/d;", "_resortCardDao", "Lkotlin/Lazy;", "Lpr/a;", "_contentDetailDao", "Lpr/b;", "_ctaLabelDao", "Lpr/c;", "_databaseInfoDao", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortDatabase_Impl extends ResortDatabase {
    private final Lazy<pr.d> _resortCardDao = LazyKt.lazy(new Function0() { // from class: pr.e
        public final Object invoke() {
            return ResortDatabase_Impl.l(this.a);
        }
    });
    private final Lazy<pr.a> _contentDetailDao = LazyKt.lazy(new Function0() { // from class: pr.f
        public final Object invoke() {
            return ResortDatabase_Impl.i(this.a);
        }
    });
    private final Lazy<pr.b> _ctaLabelDao = LazyKt.lazy(new Function0() { // from class: pr.g
        public final Object invoke() {
            return ResortDatabase_Impl.j(this.a);
        }
    });
    private final Lazy<pr.c> _databaseInfoDao = LazyKt.lazy(new Function0() { // from class: pr.h
        public final Object invoke() {
            return ResortDatabase_Impl.k(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/eservices_ui/commons/config/ResortDatabase_Impl$a", "Landroidx/room/m0;", "Lj9/b;", "connection", "", "createAllTables", "(Lj9/b;)V", "dropAllTables", "onCreate", "onOpen", "onPreMigrate", "onPostMigrate", "Landroidx/room/m0$a;", "onValidateSchema", "(Lj9/b;)Landroidx/room/m0$a;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends m0 {
        a() {
            super(4, "2b5b9891f97668208c68822bae12b9af", "bfae081db4cc9b803dde3aecc65c1781");
        }

        public void createAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `ResortCard` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `facilityId` INTEGER NOT NULL)");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `ContentDetail` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `title` TEXT NOT NULL, `state` TEXT NOT NULL, `description` TEXT NOT NULL, `resortCardId` INTEGER NOT NULL, FOREIGN KEY(`resortCardId`) REFERENCES `ResortCard`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_ContentDetail_resortCardId` ON `ContentDetail` (`resortCardId`)");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `CtaLabel` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `pageName` TEXT NOT NULL, `text` TEXT NOT NULL, `primary` INTEGER NOT NULL, `deepLink` TEXT NOT NULL, `analyticsTrackAction` TEXT NOT NULL, `contentDetailId` INTEGER NOT NULL, FOREIGN KEY(`contentDetailId`) REFERENCES `ContentDetail`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_CtaLabel_contentDetailId` ON `CtaLabel` (`contentDetailId`)");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseInfo` (`id` INTEGER NOT NULL, `lastUpdate` TEXT NOT NULL, PRIMARY KEY(`id`))");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            j9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '2b5b9891f97668208c68822bae12b9af')");
        }

        public void dropAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "DROP TABLE IF EXISTS `ResortCard`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `ContentDetail`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `CtaLabel`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseInfo`");
        }

        public void onCreate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onOpen(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "PRAGMA foreign_keys = ON");
            ResortDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        public void onPostMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onPreMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            f9.c.a(connection);
        }

        public m0.a onValidateSchema(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(NotificationCenterActivity.NOTIFICATION_ID, new t.a(NotificationCenterActivity.NOTIFICATION_ID, "INTEGER", false, 1, (String) null, 1));
            linkedHashMap.put("facilityId", new t.a("facilityId", "INTEGER", true, 0, (String) null, 1));
            t tVar = new t("ResortCard", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            t.b bVar = t.e;
            t tVarA = bVar.a(connection, "ResortCard");
            if (!tVar.equals(tVarA)) {
                return new m0.a(false, "ResortCard(com.disney.wdpro.eservices_ui.commons.dto.ResortCardEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(NotificationCenterActivity.NOTIFICATION_ID, new t.a(NotificationCenterActivity.NOTIFICATION_ID, "INTEGER", false, 1, (String) null, 1));
            linkedHashMap2.put("title", new t.a("title", "TEXT", true, 0, (String) null, 1));
            linkedHashMap2.put("state", new t.a("state", "TEXT", true, 0, (String) null, 1));
            linkedHashMap2.put(ResortConfigurationModel.MB_DESC_KEY, new t.a(ResortConfigurationModel.MB_DESC_KEY, "TEXT", true, 0, (String) null, 1));
            linkedHashMap2.put("resortCardId", new t.a("resortCardId", "INTEGER", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new t.c("ResortCard", "CASCADE", "NO ACTION", CollectionsKt.listOf("resortCardId"), CollectionsKt.listOf(NotificationCenterActivity.NOTIFICATION_ID)));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new t.d("index_ContentDetail_resortCardId", false, CollectionsKt.listOf("resortCardId"), CollectionsKt.listOf("ASC")));
            t tVar2 = new t("ContentDetail", linkedHashMap2, linkedHashSet, linkedHashSet2);
            t tVarA2 = bVar.a(connection, "ContentDetail");
            if (!tVar2.equals(tVarA2)) {
                return new m0.a(false, "ContentDetail(com.disney.wdpro.eservices_ui.commons.dto.ContentDetailEntity).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put(NotificationCenterActivity.NOTIFICATION_ID, new t.a(NotificationCenterActivity.NOTIFICATION_ID, "INTEGER", false, 1, (String) null, 1));
            linkedHashMap3.put(AnalyticsConstants.tag.PAGE_NAME, new t.a(AnalyticsConstants.tag.PAGE_NAME, "TEXT", true, 0, (String) null, 1));
            linkedHashMap3.put("text", new t.a("text", "TEXT", true, 0, (String) null, 1));
            linkedHashMap3.put("primary", new t.a("primary", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap3.put(FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, new t.a(FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "TEXT", true, 0, (String) null, 1));
            linkedHashMap3.put("analyticsTrackAction", new t.a("analyticsTrackAction", "TEXT", true, 0, (String) null, 1));
            linkedHashMap3.put("contentDetailId", new t.a("contentDetailId", "INTEGER", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            linkedHashSet3.add(new t.c("ContentDetail", "CASCADE", "NO ACTION", CollectionsKt.listOf("contentDetailId"), CollectionsKt.listOf(NotificationCenterActivity.NOTIFICATION_ID)));
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            linkedHashSet4.add(new t.d("index_CtaLabel_contentDetailId", false, CollectionsKt.listOf("contentDetailId"), CollectionsKt.listOf("ASC")));
            t tVar3 = new t("CtaLabel", linkedHashMap3, linkedHashSet3, linkedHashSet4);
            t tVarA3 = bVar.a(connection, "CtaLabel");
            if (!tVar3.equals(tVarA3)) {
                return new m0.a(false, "CtaLabel(com.disney.wdpro.eservices_ui.commons.dto.CtaLabelEntity).\n Expected:\n" + tVar3 + "\n Found:\n" + tVarA3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put(NotificationCenterActivity.NOTIFICATION_ID, new t.a(NotificationCenterActivity.NOTIFICATION_ID, "INTEGER", true, 1, (String) null, 1));
            linkedHashMap4.put("lastUpdate", new t.a("lastUpdate", "TEXT", true, 0, (String) null, 1));
            t tVar4 = new t("DatabaseInfo", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
            t tVarA4 = bVar.a(connection, "DatabaseInfo");
            if (tVar4.equals(tVarA4)) {
                return new m0.a(true, (String) null);
            }
            return new m0.a(false, "DatabaseInfo(com.disney.wdpro.eservices_ui.commons.dto.DatabaseInfoEntity).\n Expected:\n" + tVar4 + "\n Found:\n" + tVarA4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.eservices_ui.commons.config.a i(ResortDatabase_Impl resortDatabase_Impl) {
        return new com.disney.wdpro.eservices_ui.commons.config.a(resortDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b j(ResortDatabase_Impl resortDatabase_Impl) {
        return new b(resortDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c k(ResortDatabase_Impl resortDatabase_Impl) {
        return new c(resortDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d l(ResortDatabase_Impl resortDatabase_Impl) {
        return new d(resortDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(true, new String[]{"ResortCard", "ContentDetail", "CtaLabel", "DatabaseInfo"});
    }

    public List<b9.b> createAutoMigrations(Map<KClass<? extends b9.a>, ? extends b9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    protected r createInvalidationTracker() {
        return new r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"ResortCard", "ContentDetail", "CtaLabel", "DatabaseInfo"});
    }

    public Set<KClass<? extends b9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(pr.d.class), d.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(pr.a.class), com.disney.wdpro.eservices_ui.commons.config.a.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(pr.b.class), b.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(pr.c.class), c.INSTANCE.a());
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m249createOpenDelegate() {
        return new a();
    }
}
