package androidx.p000work.impl;

import androidx.coroutines.f;
import androidx.coroutines.f0;
import androidx.coroutines.o0;
import com.baidu.platform.comapi.map.MapBundleKey;
import f9.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k9.c;
import k9.d;
import na.b;
import na.b0;
import na.c0;
import na.e;
import na.g;
import na.h;
import na.j;
import na.k;
import na.o;
import na.p;
import na.r;
import na.s;
import na.v;
import na.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile v b;
    private volatile b c;
    private volatile b0 d;
    private volatile j e;
    private volatile o f;
    private volatile r g;
    private volatile e h;

    class a extends o0.b {
        a(int i) {
            super(i);
        }

        @Override // androidx.room.o0.b
        public void createAllTables(c cVar) {
            cVar.G0("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.G0("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            cVar.G0("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            cVar.G0("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            cVar.G0("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            cVar.G0("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            cVar.G0("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.G0("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            cVar.G0("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.G0("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.G0("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            cVar.G0("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            cVar.G0("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            cVar.G0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            cVar.G0("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
        }

        @Override // androidx.room.o0.b
        public void dropAllTables(c cVar) {
            cVar.G0("DROP TABLE IF EXISTS `Dependency`");
            cVar.G0("DROP TABLE IF EXISTS `WorkSpec`");
            cVar.G0("DROP TABLE IF EXISTS `WorkTag`");
            cVar.G0("DROP TABLE IF EXISTS `SystemIdInfo`");
            cVar.G0("DROP TABLE IF EXISTS `WorkName`");
            cVar.G0("DROP TABLE IF EXISTS `WorkProgress`");
            cVar.G0("DROP TABLE IF EXISTS `Preference`");
            List list = ((f0) WorkDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((f0.b) it.next()).d(cVar);
                }
            }
        }

        @Override // androidx.room.o0.b
        public void onCreate(c cVar) {
            List list = ((f0) WorkDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((f0.b) it.next()).b(cVar);
                }
            }
        }

        @Override // androidx.room.o0.b
        public void onOpen(c cVar) {
            ((f0) WorkDatabase_Impl.this).mDatabase = cVar;
            cVar.G0("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(cVar);
            List list = ((f0) WorkDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((f0.b) it.next()).f(cVar);
                }
            }
        }

        @Override // androidx.room.o0.b
        public void onPostMigrate(c cVar) {
        }

        @Override // androidx.room.o0.b
        public void onPreMigrate(c cVar) {
            f9.c.b(cVar);
        }

        @Override // androidx.room.o0.b
        public o0.c onValidateSchema(c cVar) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new t.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new t.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new t.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new t.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new t.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new t.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            t tVar = new t("Dependency", map, hashSet, hashSet2);
            t tVarA = t.a(cVar, "Dependency");
            if (!tVar.equals(tVarA)) {
                return new o0.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
            HashMap map2 = new HashMap(32);
            map2.put("id", new t.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new t.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new t.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new t.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            map2.put("input", new t.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new t.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new t.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new t.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new t.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new t.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new t.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new t.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("last_enqueue_time", new t.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            map2.put("minimum_retention_duration", new t.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new t.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new t.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new t.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("period_count", new t.a("period_count", "INTEGER", true, 0, "0", 1));
            map2.put("generation", new t.a("generation", "INTEGER", true, 0, "0", 1));
            map2.put("next_schedule_time_override", new t.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            map2.put("next_schedule_time_override_generation", new t.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            map2.put("stop_reason", new t.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            map2.put("trace_tag", new t.a("trace_tag", "TEXT", false, 0, null, 1));
            map2.put("required_network_type", new t.a("required_network_type", "INTEGER", true, 0, null, 1));
            map2.put("required_network_request", new t.a("required_network_request", "BLOB", true, 0, "x''", 1));
            map2.put("requires_charging", new t.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new t.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new t.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new t.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new t.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new t.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new t.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new t.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new t.d("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            t tVar2 = new t("WorkSpec", map2, hashSet3, hashSet4);
            t tVarA2 = t.a(cVar, "WorkSpec");
            if (!tVar2.equals(tVarA2)) {
                return new o0.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new t.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new t.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new t.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new t.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            t tVar3 = new t("WorkTag", map3, hashSet5, hashSet6);
            t tVarA3 = t.a(cVar, "WorkTag");
            if (!tVar3.equals(tVarA3)) {
                return new o0.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + tVar3 + "\n Found:\n" + tVarA3);
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new t.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("generation", new t.a("generation", "INTEGER", true, 2, "0", 1));
            map4.put("system_id", new t.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new t.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            t tVar4 = new t("SystemIdInfo", map4, hashSet7, new HashSet(0));
            t tVarA4 = t.a(cVar, "SystemIdInfo");
            if (!tVar4.equals(tVarA4)) {
                return new o0.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + tVar4 + "\n Found:\n" + tVarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, new t.a(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new t.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new t.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new t.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            t tVar5 = new t("WorkName", map5, hashSet8, hashSet9);
            t tVarA5 = t.a(cVar, "WorkName");
            if (!tVar5.equals(tVarA5)) {
                return new o0.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + tVar5 + "\n Found:\n" + tVarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new t.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new t.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new t.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            t tVar6 = new t("WorkProgress", map6, hashSet10, new HashSet(0));
            t tVarA6 = t.a(cVar, "WorkProgress");
            if (!tVar6.equals(tVarA6)) {
                return new o0.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + tVar6 + "\n Found:\n" + tVarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new t.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new t.a("long_value", "INTEGER", false, 0, null, 1));
            t tVar7 = new t("Preference", map7, new HashSet(0), new HashSet(0));
            t tVarA7 = t.a(cVar, "Preference");
            if (tVar7.equals(tVarA7)) {
                return new o0.c(true, null);
            }
            return new o0.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + tVar7 + "\n Found:\n" + tVarA7);
        }
    }

    @Override // androidx.coroutines.f0
    public void clearAllTables() {
        super.assertNotMainThread();
        c writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G0("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.G0("DELETE FROM `Dependency`");
            writableDatabase.G0("DELETE FROM `WorkSpec`");
            writableDatabase.G0("DELETE FROM `WorkTag`");
            writableDatabase.G0("DELETE FROM `SystemIdInfo`");
            writableDatabase.G0("DELETE FROM `WorkName`");
            writableDatabase.G0("DELETE FROM `WorkProgress`");
            writableDatabase.G0("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.T1("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.h()) {
                writableDatabase.G0("VACUUM");
            }
        }
    }

    @Override // androidx.coroutines.f0
    protected androidx.coroutines.r createInvalidationTracker() {
        return new androidx.coroutines.r(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.coroutines.f0
    protected d createOpenHelper(f fVar) {
        return fVar.sqliteOpenHelperFactory.a(d.b.a(fVar.context).d(fVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String).c(new o0(fVar, new a(23), "86254750241babac4b8d52996a675549", "1cbd3130fa23b59692c061c594c16cc0")).b());
    }

    @Override // androidx.p000work.impl.WorkDatabase
    public b e() {
        b bVar;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new na.c(this);
                }
                bVar = this.c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    @Override // androidx.p000work.impl.WorkDatabase
    public e f() {
        e eVar;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            try {
                if (this.h == null) {
                    this.h = new na.f(this);
                }
                eVar = this.h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    @Override // androidx.p000work.impl.WorkDatabase
    public j g() {
        j jVar;
        if (this.e != null) {
            return this.e;
        }
        synchronized (this) {
            try {
                if (this.e == null) {
                    this.e = new k(this);
                }
                jVar = this.e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jVar;
    }

    @Override // androidx.coroutines.f0
    public List<b9.b> getAutoMigrations(Map<Class<? extends b9.a>, b9.a> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        arrayList.add(new c());
        arrayList.add(new d());
        arrayList.add(new e());
        arrayList.add(new f());
        arrayList.add(new g());
        arrayList.add(new h());
        arrayList.add(new i());
        return arrayList;
    }

    @Override // androidx.coroutines.f0
    public Set<Class<? extends b9.a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.coroutines.f0
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(v.class, y.K());
        map.put(b.class, na.c.e());
        map.put(b0.class, c0.e());
        map.put(j.class, k.h());
        map.put(o.class, p.c());
        map.put(r.class, s.b());
        map.put(e.class, na.f.c());
        map.put(g.class, h.a());
        return map;
    }

    @Override // androidx.p000work.impl.WorkDatabase
    public o h() {
        o oVar;
        if (this.f != null) {
            return this.f;
        }
        synchronized (this) {
            try {
                if (this.f == null) {
                    this.f = new p(this);
                }
                oVar = this.f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oVar;
    }

    @Override // androidx.p000work.impl.WorkDatabase
    public r i() {
        r rVar;
        if (this.g != null) {
            return this.g;
        }
        synchronized (this) {
            try {
                if (this.g == null) {
                    this.g = new s(this);
                }
                rVar = this.g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rVar;
    }

    @Override // androidx.p000work.impl.WorkDatabase
    public v j() {
        v vVar;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = new y(this);
                }
                vVar = this.b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vVar;
    }

    @Override // androidx.p000work.impl.WorkDatabase
    public b0 k() {
        b0 b0Var;
        if (this.d != null) {
            return this.d;
        }
        synchronized (this) {
            try {
                if (this.d == null) {
                    this.d = new c0(this);
                }
                b0Var = this.d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return b0Var;
    }
}
