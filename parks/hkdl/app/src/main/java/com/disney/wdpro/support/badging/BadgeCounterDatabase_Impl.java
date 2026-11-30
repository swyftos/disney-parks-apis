package com.disney.wdpro.support.badging;

import androidx.room.m0;
import androidx.room.r;
import com.disney.wdpro.support.badging.BadgeCounterDatabase_Impl;
import f9.c;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import q70.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterDatabase_Impl;", "Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Lb9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lq70/b;", "e", "()Lq70/b;", "Lkotlin/Lazy;", "_badgeCounterDao", "Lkotlin/Lazy;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BadgeCounterDatabase_Impl extends BadgeCounterDatabase {
    private final Lazy<b> _badgeCounterDao = LazyKt.lazy(new Function0() { // from class: q70.f
        public final Object invoke() {
            return BadgeCounterDatabase_Impl.g(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/support/badging/BadgeCounterDatabase_Impl$a", "Landroidx/room/m0;", "Lj9/b;", "connection", "", "createAllTables", "(Lj9/b;)V", "dropAllTables", "onCreate", "onOpen", "onPreMigrate", "onPostMigrate", "Landroidx/room/m0$a;", "onValidateSchema", "(Lj9/b;)Landroidx/room/m0$a;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends m0 {
        a() {
            super(2, "ba223566121929d9cde927583c0a8d8b", "37e4907c14cbceddee2e226e0ef464ee");
        }

        public void createAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `badge_counter` (`subscriber` TEXT NOT NULL, `messages` INTEGER NOT NULL, `badgeMessageString` TEXT, PRIMARY KEY(`subscriber`))");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            j9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ba223566121929d9cde927583c0a8d8b')");
        }

        public void dropAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "DROP TABLE IF EXISTS `badge_counter`");
        }

        public void onCreate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onOpen(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            BadgeCounterDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        public void onPostMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onPreMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            c.a(connection);
        }

        public m0.a onValidateSchema(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("subscriber", new t.a("subscriber", "TEXT", true, 1, (String) null, 1));
            linkedHashMap.put("messages", new t.a("messages", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap.put("badgeMessageString", new t.a("badgeMessageString", "TEXT", false, 0, (String) null, 1));
            t tVar = new t("badge_counter", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            t tVarA = t.e.a(connection, "badge_counter");
            if (tVar.equals(tVarA)) {
                return new m0.a(true, (String) null);
            }
            return new m0.a(false, "badge_counter(com.disney.wdpro.support.badging.BadgeCounterEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.support.badging.a g(BadgeCounterDatabase_Impl badgeCounterDatabase_Impl) {
        return new com.disney.wdpro.support.badging.a(badgeCounterDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(false, new String[]{"badge_counter"});
    }

    public List<b9.b> createAutoMigrations(Map<KClass<? extends b9.a>, ? extends b9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    protected r createInvalidationTracker() {
        return new r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"badge_counter"});
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDatabase
    public b e() {
        return (b) this._badgeCounterDao.getValue();
    }

    public Set<KClass<? extends b9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(b.class), com.disney.wdpro.support.badging.a.INSTANCE.a());
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m104createOpenDelegate() {
        return new a();
    }
}
