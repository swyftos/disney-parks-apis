package androidx.work.impl;

import T1.c;
import androidx.room.d;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import p059l2.b;
import p059l2.e;
import p059l2.f;
import p059l2.h;
import p059l2.i;
import p059l2.k;
import p059l2.l;
import p059l2.n;
import p059l2.o;
import p059l2.q;
import p059l2.r;
import p059l2.t;
import p059l2.u;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile q f12950m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile b f12951n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile t f12952o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile h f12953p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile k f12954q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile n f12955r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile e f12956s;

    @Override // androidx.work.impl.WorkDatabase
    public h A() {
        h hVar;
        if (this.f12953p != null) {
            return this.f12953p;
        }
        synchronized (this) {
            try {
                if (this.f12953p == null) {
                    this.f12953p = new i(this);
                }
                hVar = this.f12953p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public k B() {
        k kVar;
        if (this.f12954q != null) {
            return this.f12954q;
        }
        synchronized (this) {
            try {
                if (this.f12954q == null) {
                    this.f12954q = new l(this);
                }
                kVar = this.f12954q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public n C() {
        n nVar;
        if (this.f12955r != null) {
            return this.f12955r;
        }
        synchronized (this) {
            try {
                if (this.f12955r == null) {
                    this.f12955r = new o(this);
                }
                nVar = this.f12955r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public q D() {
        q qVar;
        if (this.f12950m != null) {
            return this.f12950m;
        }
        synchronized (this) {
            try {
                if (this.f12950m == null) {
                    this.f12950m = new r(this);
                }
                qVar = this.f12950m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public t E() {
        t tVar;
        if (this.f12952o != null) {
            return this.f12952o;
        }
        synchronized (this) {
            try {
                if (this.f12952o == null) {
                    this.f12952o = new u(this);
                }
                tVar = this.f12952o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    @Override // androidx.room.f
    protected d e() {
        return new d(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.f
    protected c f(androidx.room.a aVar) {
        return aVar.f12562a.a(c.b.a(aVar.f12563b).c(aVar.f12564c).b(new androidx.room.h(aVar, new a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6")).a());
    }

    @Override // androidx.work.impl.WorkDatabase
    public b v() {
        b bVar;
        if (this.f12951n != null) {
            return this.f12951n;
        }
        synchronized (this) {
            try {
                if (this.f12951n == null) {
                    this.f12951n = new p059l2.c(this);
                }
                bVar = this.f12951n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public e z() {
        e eVar;
        if (this.f12956s != null) {
            return this.f12956s;
        }
        synchronized (this) {
            try {
                if (this.f12956s == null) {
                    this.f12956s = new f(this);
                }
                eVar = this.f12956s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    class a extends androidx.room.h.a {
        a(int i5) {
            super(i5);
        }

        @Override // androidx.room.h.a
        public void a(T1.b bVar) {
            bVar.q("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.q("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            bVar.q("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            bVar.q("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            bVar.q("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            bVar.q("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            bVar.q("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.q("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            bVar.q("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.q("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.q("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            bVar.q("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.q("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            bVar.q("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.q("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.h.a
        public void b(T1.b bVar) {
            bVar.q("DROP TABLE IF EXISTS `Dependency`");
            bVar.q("DROP TABLE IF EXISTS `WorkSpec`");
            bVar.q("DROP TABLE IF EXISTS `WorkTag`");
            bVar.q("DROP TABLE IF EXISTS `SystemIdInfo`");
            bVar.q("DROP TABLE IF EXISTS `WorkName`");
            bVar.q("DROP TABLE IF EXISTS `WorkProgress`");
            bVar.q("DROP TABLE IF EXISTS `Preference`");
            if (((androidx.room.f) WorkDatabase_Impl.this).f12612h != null) {
                int size = ((androidx.room.f) WorkDatabase_Impl.this).f12612h.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((androidx.room.f.b) ((androidx.room.f) WorkDatabase_Impl.this).f12612h.get(i5)).b(bVar);
                }
            }
        }

        @Override // androidx.room.h.a
        protected void c(T1.b bVar) {
            if (((androidx.room.f) WorkDatabase_Impl.this).f12612h != null) {
                int size = ((androidx.room.f) WorkDatabase_Impl.this).f12612h.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((androidx.room.f.b) ((androidx.room.f) WorkDatabase_Impl.this).f12612h.get(i5)).a(bVar);
                }
            }
        }

        @Override // androidx.room.h.a
        public void d(T1.b bVar) {
            ((androidx.room.f) WorkDatabase_Impl.this).f12605a = bVar;
            bVar.q("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.o(bVar);
            if (((androidx.room.f) WorkDatabase_Impl.this).f12612h != null) {
                int size = ((androidx.room.f) WorkDatabase_Impl.this).f12612h.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((androidx.room.f.b) ((androidx.room.f) WorkDatabase_Impl.this).f12612h.get(i5)).c(bVar);
                }
            }
        }

        @Override // androidx.room.h.a
        public void f(T1.b bVar) {
            R1.c.a(bVar);
        }

        @Override // androidx.room.h.a
        protected androidx.room.h.b g(T1.b bVar) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new R1.f.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new R1.f.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new R1.f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new R1.f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new R1.f.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new R1.f.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            R1.f fVar = new R1.f("Dependency", map, hashSet, hashSet2);
            R1.f fVarA = R1.f.a(bVar, "Dependency");
            if (!fVar.equals(fVarA)) {
                return new androidx.room.h.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + fVar + "\n Found:\n" + fVarA);
            }
            HashMap map2 = new HashMap(25);
            map2.put("id", new R1.f.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new R1.f.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new R1.f.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new R1.f.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new R1.f.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new R1.f.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new R1.f.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new R1.f.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new R1.f.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new R1.f.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new R1.f.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new R1.f.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("period_start_time", new R1.f.a("period_start_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new R1.f.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new R1.f.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new R1.f.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new R1.f.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("required_network_type", new R1.f.a("required_network_type", "INTEGER", false, 0, null, 1));
            map2.put("requires_charging", new R1.f.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new R1.f.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new R1.f.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new R1.f.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new R1.f.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new R1.f.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new R1.f.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new R1.f.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new R1.f.d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            R1.f fVar2 = new R1.f("WorkSpec", map2, hashSet3, hashSet4);
            R1.f fVarA2 = R1.f.a(bVar, "WorkSpec");
            if (!fVar2.equals(fVarA2)) {
                return new androidx.room.h.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new R1.f.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new R1.f.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new R1.f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new R1.f.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            R1.f fVar3 = new R1.f("WorkTag", map3, hashSet5, hashSet6);
            R1.f fVarA3 = R1.f.a(bVar, "WorkTag");
            if (!fVar3.equals(fVarA3)) {
                return new androidx.room.h.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + fVar3 + "\n Found:\n" + fVarA3);
            }
            HashMap map4 = new HashMap(2);
            map4.put("work_spec_id", new R1.f.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("system_id", new R1.f.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new R1.f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            R1.f fVar4 = new R1.f("SystemIdInfo", map4, hashSet7, new HashSet(0));
            R1.f fVarA4 = R1.f.a(bVar, "SystemIdInfo");
            if (!fVar4.equals(fVarA4)) {
                return new androidx.room.h.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + fVar4 + "\n Found:\n" + fVarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new R1.f.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new R1.f.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new R1.f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new R1.f.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            R1.f fVar5 = new R1.f("WorkName", map5, hashSet8, hashSet9);
            R1.f fVarA5 = R1.f.a(bVar, "WorkName");
            if (!fVar5.equals(fVarA5)) {
                return new androidx.room.h.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + fVar5 + "\n Found:\n" + fVarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new R1.f.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new R1.f.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new R1.f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            R1.f fVar6 = new R1.f("WorkProgress", map6, hashSet10, new HashSet(0));
            R1.f fVarA6 = R1.f.a(bVar, "WorkProgress");
            if (!fVar6.equals(fVarA6)) {
                return new androidx.room.h.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + fVar6 + "\n Found:\n" + fVarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new R1.f.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new R1.f.a("long_value", "INTEGER", false, 0, null, 1));
            R1.f fVar7 = new R1.f("Preference", map7, new HashSet(0), new HashSet(0));
            R1.f fVarA7 = R1.f.a(bVar, "Preference");
            if (fVar7.equals(fVarA7)) {
                return new androidx.room.h.b(true, null);
            }
            return new androidx.room.h.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + fVar7 + "\n Found:\n" + fVarA7);
        }

        @Override // androidx.room.h.a
        public void e(T1.b bVar) {
        }
    }
}
