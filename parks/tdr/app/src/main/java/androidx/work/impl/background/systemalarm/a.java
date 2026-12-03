package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import p019d2.l;
import p024e2.i;
import p059l2.g;
import p059l2.h;

/* JADX INFO: compiled from: Alarms.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f12977a = l.f("Alarms");

    public static void a(Context context, i iVar, String str) {
        h hVarA = iVar.t().A();
        g gVarA = hVarA.a(str);
        if (gVarA != null) {
            b(context, str, gVarA.f18053b);
            l.c().a(f12977a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            hVarA.d(str);
        }
    }

    private static void b(Context context, String str, int i5) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i5, b.b(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        l.c().a(f12977a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i5)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void c(Context context, i iVar, String str, long j5) {
        WorkDatabase workDatabaseT = iVar.t();
        h hVarA = workDatabaseT.A();
        g gVarA = hVarA.a(str);
        if (gVarA != null) {
            b(context, str, gVarA.f18053b);
            d(context, str, gVarA.f18053b, j5);
        } else {
            int iB = new p064m2.c(workDatabaseT).b();
            hVarA.c(new g(str, iB));
            d(context, str, iB, j5);
        }
    }

    private static void d(Context context, String str, int i5, long j5) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i5, b.b(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j5, service);
        }
    }
}
