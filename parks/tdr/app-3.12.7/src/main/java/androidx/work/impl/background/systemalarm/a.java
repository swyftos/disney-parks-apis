package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import p030c2.l;
import p043d2.i;
import p134k2.g;
import p134k2.h;

/* JADX INFO: compiled from: Alarms.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22329a = l.f("Alarms");

    public static void a(Context context, i iVar, String str) {
        h hVarA = iVar.t().A();
        g gVarA = hVarA.a(str);
        if (gVarA != null) {
            b(context, str, gVarA.f47015b);
            l.c().a(f22329a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            hVarA.d(str);
        }
    }

    private static void b(Context context, String str, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        l.c().a(f22329a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i10)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void c(Context context, i iVar, String str, long j10) {
        WorkDatabase workDatabaseT = iVar.t();
        h hVarA = workDatabaseT.A();
        g gVarA = hVarA.a(str);
        if (gVarA != null) {
            b(context, str, gVarA.f47015b);
            d(context, str, gVarA.f47015b, j10);
        } else {
            int iB = new p148l2.c(workDatabaseT).b();
            hVarA.b(new g(str, iB));
            d(context, str, iB, j10);
        }
    }

    private static void d(Context context, String str, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j10, service);
        }
    }
}
