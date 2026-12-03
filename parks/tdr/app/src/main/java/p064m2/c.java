package p064m2;

import T1.b;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p059l2.d;

/* JADX INFO: compiled from: IdGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkDatabase f18241a;

    public c(WorkDatabase workDatabase) {
        this.f18241a = workDatabase;
    }

    public static void a(Context context, b bVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i5 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i6 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            bVar.beginTransaction();
            try {
                bVar.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i5)});
                bVar.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i6)});
                sharedPreferences.edit().clear().apply();
                bVar.C();
            } finally {
                bVar.K();
            }
        }
    }

    private int c(String str) {
        this.f18241a.c();
        try {
            Long lB = this.f18241a.z().b(str);
            int i5 = 0;
            int iIntValue = lB != null ? lB.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i5 = iIntValue + 1;
            }
            e(str, i5);
            this.f18241a.t();
            return iIntValue;
        } finally {
            this.f18241a.g();
        }
    }

    private void e(String str, int i5) {
        this.f18241a.z().a(new d(str, i5));
    }

    public int b() {
        int iC;
        synchronized (c.class) {
            iC = c("next_alarm_manager_id");
        }
        return iC;
    }

    public int d(int i5, int i6) {
        synchronized (c.class) {
            int iC = c("next_job_scheduler_id");
            if (iC < i5 || iC > i6) {
                e("next_job_scheduler_id", i5 + 1);
            } else {
                i5 = iC;
            }
        }
        return i5;
    }
}
