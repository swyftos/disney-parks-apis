package androidx.p000work.impl.utils;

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
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.p000work.a0;
import androidx.p000work.c;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.impl.a;
import androidx.p000work.s0;
import java.util.List;
import java.util.concurrent.TimeUnit;
import pa.f;
import po0.i0;
import po0.o0;
import t4.p;
import ua.r;
import ua.u;
import ua.v;
import x4.b;
import x4.i;
import x4.w;
import x4.x;

/* JADX INFO: loaded from: classes13.dex */
public class ForceStopRunnable implements Runnable {
    private static final String e = a0.i("ForceStopRunnable");
    private static final long f = TimeUnit.DAYS.toMillis(3650);
    private final Context a;
    private final o0 b;
    private final w c;
    private int d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        private static final String a = a0.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            a0.e().j(a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, o0 o0Var) {
        this.a = context.getApplicationContext();
        this.b = o0Var;
        this.c = o0Var.x();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, c(context), i);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = f.i(this.a, this.b.B());
        WorkDatabase workDatabaseB = this.b.B();
        v vVarJ = workDatabaseB.j();
        r rVarI = workDatabaseB.i();
        workDatabaseB.beginTransaction();
        try {
            List<u> listC = vVarJ.C();
            boolean z = (listC == null || listC.isEmpty()) ? false : true;
            if (z) {
                for (u uVar : listC) {
                    vVarJ.j(s0.c.ENQUEUED, uVar.id);
                    vVarJ.setStopReason(uVar.id, -512);
                    vVarJ.x(uVar.id, -1L);
                }
            }
            rVarI.deleteAll();
            workDatabaseB.setTransactionSuccessful();
            workDatabaseB.endTransaction();
            return z || zI;
        } catch (Throwable th2) {
            workDatabaseB.endTransaction();
            throw th2;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            a0.e().a(e, "Rescheduling Workers.");
            this.b.E();
            this.b.x().e(false);
        } else if (e()) {
            a0.e().a(e, "Application was force-stopped, rescheduling.");
            this.b.E();
            this.c.d(this.b.u().getClock().currentTimeMillis());
        } else if (zA) {
            a0.e().a(e, "Found unfinished work, scheduling it.");
            a.f(this.b.u(), this.b.B(), this.b.z());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    public boolean e() {
        try {
            int i = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentD = d(this.a, i >= 31 ? 570425344 : 536870912);
            if (i >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jA = this.c.a();
                    for (int i2 = 0; i2 < historicalProcessExitReasons.size(); i2++) {
                        ApplicationExitInfo applicationExitInfoA = i.a(historicalProcessExitReasons.get(i2));
                        if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jA) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e2) {
            a0.e().l(e, "Ignoring exception", e2);
            return true;
        }
    }

    public boolean f() {
        c cVarU = this.b.u();
        if (TextUtils.isEmpty(cVarU.getDefaultProcessName())) {
            a0.e().a(e, "The default process name was not specified.");
            return true;
        }
        boolean zB = x.b(this.a, cVarU);
        a0.e().a(e, "Is default app process = " + zB);
        return zB;
    }

    public boolean h() {
        return this.b.x().b();
    }

    public void i(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (f()) {
                while (true) {
                    try {
                        i0.d(this.a);
                        a0.e().a(e, "Performing cleanup operations.");
                        try {
                            b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e2) {
                            int i = this.d + 1;
                            this.d = i;
                            if (i >= 3) {
                                String str = p.a(this.a) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                a0 a0VarE = a0.e();
                                String str2 = e;
                                a0VarE.d(str2, str, e2);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e2);
                                b<Throwable> bVarE = this.b.u().e();
                                if (bVarE == null) {
                                    throw illegalStateException;
                                }
                                a0.e().b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                bVarE.accept(illegalStateException);
                                break;
                            }
                            a0.e().b(e, "Retrying after " + (((long) i) * 300), e2);
                            i(((long) this.d) * 300);
                        }
                    } catch (SQLiteException e3) {
                        a0.e().c(e, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e3);
                        b<Throwable> bVarE2 = this.b.u().e();
                        if (bVarE2 == null) {
                            throw illegalStateException2;
                        }
                        bVarE2.accept(illegalStateException2);
                    }
                }
            }
            this.b.D();
        } catch (Throwable th2) {
            this.b.D();
            throw th2;
        }
    }
}
