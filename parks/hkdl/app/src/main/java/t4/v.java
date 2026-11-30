package t4;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.p000work.impl.WorkDatabase;
import k9.c;
import na.Preference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class v {
    private final WorkDatabase a;

    public v(WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void c(Context context, c cVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            cVar.beginTransaction();
            try {
                cVar.Z0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                cVar.Z0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j2)});
                sharedPreferences.edit().clear().apply();
                cVar.X0();
            } finally {
                cVar.c1();
            }
        }
    }

    public long a() {
        Long lB = this.a.f().b("last_force_stop_ms");
        if (lB != null) {
            return lB.longValue();
        }
        return 0L;
    }

    public boolean b() {
        Long lB = this.a.f().b("reschedule_needed");
        return lB != null && lB.longValue() == 1;
    }

    public void d(long j) {
        this.a.f().a(new Preference("last_force_stop_ms", Long.valueOf(j)));
    }

    public void e(boolean z) {
        this.a.f().a(new Preference("reschedule_needed", z));
    }
}
