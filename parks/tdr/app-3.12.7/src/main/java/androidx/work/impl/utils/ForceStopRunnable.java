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
import p030c2.l;
import p030c2.u;
import p043d2.f;
import p043d2.h;
import p043d2.i;
import p069f2.c;
import p106i0.a;
import p134k2.n;
import p134k2.p;
import p134k2.q;
import p148l2.g;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f22398d = l.f("ForceStopRunnable");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f22399e = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f22401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22402c = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f22403a = l.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            l.c().g(f22403a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, i iVar) {
        this.f22400a = context.getApplicationContext();
        this.f22401b = iVar;
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, a.b() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f22399e;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = c.i(this.f22400a, this.f22401b);
        WorkDatabase workDatabaseT = this.f22401b.t();
        q qVarD = workDatabaseT.D();
        n nVarC = workDatabaseT.C();
        workDatabaseT.c();
        try {
            List<p> listN = qVarD.n();
            boolean z10 = (listN == null || listN.isEmpty()) ? false : true;
            if (z10) {
                for (p pVar : listN) {
                    qVarD.c(u.a.ENQUEUED, pVar.f47037a);
                    qVarD.j(pVar.f47037a, -1L);
                }
            }
            nVarC.a();
            workDatabaseT.t();
            workDatabaseT.g();
            return z10 || zI;
        } catch (Throwable th) {
            workDatabaseT.g();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            l.c().a(f22398d, "Rescheduling Workers.", new Throwable[0]);
            this.f22401b.x();
            this.f22401b.q().c(false);
        } else if (e()) {
            l.c().a(f22398d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f22401b.x();
        } else if (zA) {
            l.c().a(f22398d, "Found unfinished work, scheduling it.", new Throwable[0]);
            f.b(this.f22401b.n(), this.f22401b.t(), this.f22401b.s());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    public boolean e() {
        try {
            PendingIntent pendingIntentD = d(this.f22400a, a.b() ? 570425344 : 536870912);
            if (pendingIntentD != null) {
                pendingIntentD.cancel();
            }
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f22400a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                for (int i10 = 0; i10 < historicalProcessExitReasons.size(); i10++) {
                    if (historicalProcessExitReasons.get(i10).getReason() == 10) {
                        return true;
                    }
                }
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e10) {
            l.c().h(f22398d, "Ignoring exception", e10);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a aVarN = this.f22401b.n();
        if (TextUtils.isEmpty(aVarN.c())) {
            l.c().a(f22398d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zB = g.b(this.f22400a, aVarN);
        l.c().a(f22398d, String.format("Is default app process = %s", Boolean.valueOf(zB)), new Throwable[0]);
        return zB;
    }

    boolean h() {
        return this.f22401b.q().a();
    }

    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!f()) {
                this.f22401b.w();
                return;
            }
            while (true) {
                h.e(this.f22400a);
                l.c().a(f22398d, "Performing cleanup operations.", new Throwable[0]);
                try {
                    b();
                    this.f22401b.w();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e10) {
                    int i10 = this.f22402c + 1;
                    this.f22402c = i10;
                    if (i10 >= 3) {
                        l.c().b(f22398d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                        this.f22401b.n().d();
                        throw illegalStateException;
                    }
                    l.c().a(f22398d, String.format("Retrying after %s", Long.valueOf(((long) i10) * 300)), e10);
                    i(((long) this.f22402c) * 300);
                }
            }
        } catch (Throwable th) {
            this.f22401b.w();
            throw th;
        }
    }
}
