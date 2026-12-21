package androidx.work.impl;

import android.content.Context;

/* JADX INFO: compiled from: WorkDatabaseMigrations.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static P1.a f22310a = new C0251a(1, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static P1.a f22311b = new b(3, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static P1.a f22312c = new c(4, 5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static P1.a f22313d = new d(6, 7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static P1.a f22314e = new e(7, 8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static P1.a f22315f = new f(8, 9);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static P1.a f22316g = new g(11, 12);

    /* JADX INFO: renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class C0251a extends P1.a {
        C0251a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.r("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            bVar.r("DROP TABLE IF EXISTS alarmInfo");
            bVar.r("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class b extends P1.a {
        b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class c extends P1.a {
        c(int i10, int i11) {
            super(i10, i11);
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            bVar.r("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class d extends P1.a {
        d(int i10, int i11) {
            super(i10, i11);
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class e extends P1.a {
        e(int i10, int i11) {
            super(i10, i11);
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class f extends P1.a {
        f(int i10, int i11) {
            super(i10, i11);
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class g extends P1.a {
        g(int i10, int i11) {
            super(i10, i11);
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    public static class h extends P1.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Context f22317c;

        public h(Context context, int i10, int i11) {
            super(i10, i11);
            this.f22317c = context;
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            if (this.f9706b >= 10) {
                bVar.J("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f22317c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    public static class i extends P1.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Context f22318c;

        public i(Context context) {
            super(9, 10);
            this.f22318c = context;
        }

        @Override // P1.a
        public void a(S1.b bVar) {
            bVar.r("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            p148l2.f.b(this.f22318c, bVar);
            p148l2.c.a(this.f22318c, bVar);
        }
    }
}
