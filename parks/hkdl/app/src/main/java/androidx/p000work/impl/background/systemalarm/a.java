package androidx.p000work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.p000work.a0;
import androidx.p000work.impl.WorkDatabase;
import na.SystemIdInfo;
import na.WorkGenerationalId;
import na.j;
import na.l;
import t4.k;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class a {
    private static final String a = a0.i("Alarms");

    public static void a(Context context, WorkDatabase workDatabase, WorkGenerationalId workGenerationalId) {
        j jVarG = workDatabase.g();
        SystemIdInfo systemIdInfoD = jVarG.d(workGenerationalId);
        if (systemIdInfoD != null) {
            b(context, workGenerationalId, systemIdInfoD.systemId);
            a0.e().a(a, "Removing SystemIdInfo for workSpecId (" + workGenerationalId + ")");
            jVarG.b(workGenerationalId);
        }
    }

    private static void b(Context context, WorkGenerationalId workGenerationalId, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, b.b(context, workGenerationalId), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        a0.e().a(a, "Cancelling existing alarm with (workSpecId, systemId) (" + workGenerationalId + ", " + i + ")");
        alarmManager.cancel(service);
    }

    public static void c(Context context, WorkDatabase workDatabase, WorkGenerationalId workGenerationalId, long j) {
        j jVarG = workDatabase.g();
        SystemIdInfo systemIdInfoD = jVarG.d(workGenerationalId);
        if (systemIdInfoD != null) {
            b(context, workGenerationalId, systemIdInfoD.systemId);
            d(context, workGenerationalId, systemIdInfoD.systemId, j);
        } else {
            int iC = new k(workDatabase).c();
            jVarG.a(l.a(workGenerationalId, iC));
            d(context, workGenerationalId, iC, j);
        }
    }

    private static void d(Context context, WorkGenerationalId workGenerationalId, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, b.b(context, workGenerationalId), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }
}
