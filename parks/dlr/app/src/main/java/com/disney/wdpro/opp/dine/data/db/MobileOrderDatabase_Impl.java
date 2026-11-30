package com.disney.wdpro.opp.dine.data.db;

import androidx.room.m0;
import androidx.room.r;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao_Impl;
import i9.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import m9.c;
import m9.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/data/db/MobileOrderDatabase_Impl;", "Lcom/disney/wdpro/opp/dine/data/db/MobileOrderDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Li9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Li9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lkotlin/Lazy;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "_homeScreenDao", "Lkotlin/Lazy;", "getHomeScreenDao", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "homeScreenDao", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDatabase_Impl extends MobileOrderDatabase {
    public static final int $stable = 8;

    @NotNull
    private final Lazy<HomeScreenDao> _homeScreenDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.data.db.a
        public final Object invoke() {
            return MobileOrderDatabase_Impl._homeScreenDao$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeScreenDao_Impl _homeScreenDao$lambda$0(MobileOrderDatabase_Impl mobileOrderDatabase_Impl) {
        return new HomeScreenDao_Impl(mobileOrderDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(false, new String[]{MobileOrderTablesKt.ARRIVAL_WINDOWS_TABLE});
    }

    @NotNull
    public List<b> createAutoMigrations(@NotNull Map<KClass<? extends i9.a>, ? extends i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @NotNull
    protected r createInvalidationTracker() {
        return new r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{MobileOrderTablesKt.ARRIVAL_WINDOWS_TABLE});
    }

    @Override // com.disney.wdpro.opp.dine.data.db.MobileOrderDatabase
    @NotNull
    public HomeScreenDao getHomeScreenDao() {
        return (HomeScreenDao) this._homeScreenDao.getValue();
    }

    @NotNull
    public Set<KClass<? extends i9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(HomeScreenDao.class), HomeScreenDao_Impl.Companion.getRequiredConverters());
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m1005createOpenDelegate() {
        return new m0() { // from class: com.disney.wdpro.opp.dine.data.db.MobileOrderDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(2, "91f60f4cbf7206dfe999d8aca6191437", "3a1458bd76c08008830b7fb2f4de9ecc");
            }

            public void createAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `mobile_order_arrival_windows` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `locationId` TEXT NOT NULL, `arrivalWindows` TEXT NOT NULL, `type` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, `media` TEXT)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                q9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '91f60f4cbf7206dfe999d8aca6191437')");
            }

            public void dropAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "DROP TABLE IF EXISTS `mobile_order_arrival_windows`");
            }

            public void onCreate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onOpen(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            public void onPostMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onPreMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                c.a(connection);
            }

            public m0.a onValidateSchema(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(OrionDeepLinkConstants.ID_KEY, new t.a(OrionDeepLinkConstants.ID_KEY, "INTEGER", true, 1, (String) null, 1));
                linkedHashMap.put(ServicesConstants.URL_PARAM_LOCATION_ID, new t.a(ServicesConstants.URL_PARAM_LOCATION_ID, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("arrivalWindows", new t.a("arrivalWindows", "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put(ServicesConstants.TYPE, new t.a(ServicesConstants.TYPE, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("updatedAt", new t.a("updatedAt", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put("media", new t.a("media", "TEXT", false, 0, (String) null, 1));
                t tVar = new t(MobileOrderTablesKt.ARRIVAL_WINDOWS_TABLE, linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                t tVarA = t.e.a(connection, MobileOrderTablesKt.ARRIVAL_WINDOWS_TABLE);
                if (tVar.equals(tVarA)) {
                    return new m0.a(true, (String) null);
                }
                return new m0.a(false, "mobile_order_arrival_windows(com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindows).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
        };
    }
}
