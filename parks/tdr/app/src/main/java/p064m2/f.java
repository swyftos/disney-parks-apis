package p064m2;

import T1.b;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p059l2.d;

/* JADX INFO: compiled from: PreferenceUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkDatabase f18250a;

    public f(WorkDatabase workDatabase) {
        this.f18250a = workDatabase;
    }

    public static void b(Context context, b bVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j5 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j6 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            bVar.beginTransaction();
            try {
                bVar.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j5)});
                bVar.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j6)});
                sharedPreferences.edit().clear().apply();
                bVar.C();
            } finally {
                bVar.K();
            }
        }
    }

    public boolean a() {
        Long lB = this.f18250a.z().b("reschedule_needed");
        return lB != null && lB.longValue() == 1;
    }

    public void c(boolean z4) {
        this.f18250a.z().a(new d("reschedule_needed", z4));
    }
}
