package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p019d2.l;
import p019d2.u;
import p024e2.f;
import p024e2.h;
import p024e2.i;
import p034g2.c;
import p047j0.a;
import p059l2.n;
import p059l2.p;
import p059l2.q;
import p064m2.g;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f13046d = l.f("ForceStopRunnable");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f13047e = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f13049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13050c = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f13051a = l.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            l.c().g(f13051a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, i iVar) {
        this.f13048a = context.getApplicationContext();
        this.f13049b = iVar;
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i5) {
        return PendingIntent.getBroadcast(context, -1, c(context), i5);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, a.b() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f13047e;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = c.i(this.f13048a, this.f13049b);
        WorkDatabase workDatabaseT = this.f13049b.t();
        q qVarD = workDatabaseT.D();
        n nVarC = workDatabaseT.C();
        workDatabaseT.c();
        try {
            List<p> listO = qVarD.o();
            boolean z4 = (listO == null || listO.isEmpty()) ? false : true;
            if (z4) {
                for (p pVar : listO) {
                    qVarD.n(u.a.ENQUEUED, pVar.f18075a);
                    qVarD.i(pVar.f18075a, -1L);
                }
            }
            nVarC.a();
            workDatabaseT.t();
            workDatabaseT.g();
            return z4 || zI;
        } catch (Throwable th) {
            workDatabaseT.g();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            l.c().a(f13046d, "Rescheduling Workers.", new Throwable[0]);
            this.f13049b.x();
            this.f13049b.q().c(false);
        } else if (e()) {
            l.c().a(f13046d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f13049b.x();
        } else if (zA) {
            l.c().a(f13046d, "Found unfinished work, scheduling it.", new Throwable[0]);
            f.b(this.f13049b.n(), this.f13049b.t(), this.f13049b.s());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    public boolean e() {
        try {
            PendingIntent pendingIntentD = d(this.f13048a, a.b() ? 570425344 : 536870912);
            if (pendingIntentD != null) {
                pendingIntentD.cancel();
            }
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f13048a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                for (int i5 = 0; i5 < historicalProcessExitReasons.size(); i5++) {
                    if (historicalProcessExitReasons.get(i5).getReason() == 10) {
                        return true;
                    }
                }
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e5) {
            l.c().h(f13046d, "Ignoring exception", e5);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a aVarN = this.f13049b.n();
        if (TextUtils.isEmpty(aVarN.c())) {
            l.c().a(f13046d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zB = g.b(this.f13048a, aVarN);
        l.c().a(f13046d, String.format("Is default app process = %s", Boolean.valueOf(zB)), new Throwable[0]);
        return zB;
    }

    boolean h() {
        return this.f13049b.q().a();
    }

    public void i(long j5) {
        try {
            Thread.sleep(j5);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!f()) {
                this.f13049b.w();
                return;
            }
            while (true) {
                h.e(this.f13048a);
                l.c().a(f13046d, "Performing cleanup operations.", new Throwable[0]);
                try {
                    b();
                    this.f13049b.w();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e5) {
                    int i5 = this.f13050c + 1;
                    this.f13050c = i5;
                    if (i5 >= 3) {
                        l.c().b(f13046d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e5);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e5);
                        this.f13049b.n().d();
                        throw illegalStateException;
                    }
                    l.c().a(f13046d, String.format("Retrying after %s", Long.valueOf(((long) i5) * 300)), e5);
                    i(((long) this.f13050c) * 300);
                }
            }
        } catch (Throwable th) {
            this.f13049b.w();
            throw th;
        }
    }
}
