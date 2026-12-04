package androidx.work.impl;

import android.content.Context;

/* JADX INFO: compiled from: WorkDatabaseMigrations.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Q1.a f12958a = new C0135a(1, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Q1.a f12959b = new b(3, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Q1.a f12960c = new c(4, 5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Q1.a f12961d = new d(6, 7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Q1.a f12962e = new e(7, 8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Q1.a f12963f = new f(8, 9);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Q1.a f12964g = new g(11, 12);

    /* JADX INFO: renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class C0135a extends Q1.a {
        C0135a(int i5, int i6) {
            super(i5, i6);
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.q("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            bVar.q("DROP TABLE IF EXISTS alarmInfo");
            bVar.q("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class b extends Q1.a {
        b(int i5, int i6) {
            super(i5, i6);
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class c extends Q1.a {
        c(int i5, int i6) {
            super(i5, i6);
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            bVar.q("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class d extends Q1.a {
        d(int i5, int i6) {
            super(i5, i6);
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class e extends Q1.a {
        e(int i5, int i6) {
            super(i5, i6);
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class f extends Q1.a {
        f(int i5, int i6) {
            super(i5, i6);
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class g extends Q1.a {
        g(int i5, int i6) {
            super(i5, i6);
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    public static class h extends Q1.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Context f12965c;

        public h(Context context, int i5, int i6) {
            super(i5, i6);
            this.f12965c = context;
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            if (this.f3767b >= 10) {
                bVar.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f12965c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    public static class i extends Q1.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Context f12966c;

        public i(Context context) {
            super(9, 10);
            this.f12966c = context;
        }

        @Override // Q1.a
        public void a(T1.b bVar) {
            bVar.q("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            p064m2.f.b(this.f12966c, bVar);
            p064m2.c.a(this.f12966c, bVar);
        }
    }
}
