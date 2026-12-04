package Mb;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import java.util.Date;
import org.altbeacon.beacon.startup.StartupBroadcastReceiver;

/* JADX INFO: compiled from: CycledLeScanner.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@TargetApi(18)
public abstract class b {
    private BluetoothAdapter a;
    private boolean h;
    protected boolean i;
    protected final Context l;
    private long m;
    protected long p;
    protected final Handler r;
    private final HandlerThread s;
    protected final Pb.b t;
    protected final Mb.a u;
    protected boolean v;
    private long b = 0;
    private long c = 0;
    protected long d = 0;
    private long e = 0;
    private long f = 0;
    private boolean g = false;
    private boolean j = false;
    private boolean k = false;
    private boolean n = false;
    private BroadcastReceiver o = null;
    protected final Handler q = new Handler(Looper.getMainLooper());
    protected boolean w = false;
    private volatile boolean x = false;
    private PendingIntent y = null;

    /* JADX INFO: compiled from: CycledLeScanner.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Jb.d.a("CycledLeScanner", "Quitting scan thread", new Object[0]);
            b.this.s.quit();
        }
    }

    /* JADX INFO: renamed from: Mb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CycledLeScanner.java */
    class RunnableC0032b implements Runnable {
        RunnableC0032b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.r();
        }
    }

    /* JADX INFO: compiled from: CycledLeScanner.java */
    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Jb.d.f("CycledLeScanner", "User switch detected.  Cancelling alarm to prevent potential crash.", new Object[0]);
            b.this.c();
        }
    }

    protected b(Context context, long j, long j2, boolean z, Mb.a aVar, Pb.b bVar) {
        this.v = false;
        this.m = j;
        this.p = j2;
        this.l = context;
        this.u = aVar;
        this.t = bVar;
        this.v = z;
        HandlerThread handlerThread = new HandlerThread("CycledLeScannerThread");
        this.s = handlerThread;
        handlerThread.start();
        this.r = new Handler(handlerThread.getLooper());
    }

    private boolean d() {
        return e("android.permission.ACCESS_COARSE_LOCATION") || e("android.permission.ACCESS_FINE_LOCATION");
    }

    private boolean e(String str) {
        return this.l.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public static b g(Context context, long j, long j2, boolean z, Mb.a aVar, Pb.b bVar) {
        Jb.d.d("CycledLeScanner", "Using Android O scanner", new Object[0]);
        return new Mb.c(context, j, j2, z, aVar, bVar);
    }

    private void k() {
        Jb.d.a("CycledLeScanner", "Done with scan cycle", new Object[0]);
        try {
            this.u.b();
            if (this.h) {
                if (l() != null) {
                    if (l().isEnabled()) {
                        if (this.x && this.p == 0 && !p()) {
                            Jb.d.a("CycledLeScanner", "Not stopping scanning.  Device capable of multiple indistinct detections per scan.", new Object[0]);
                            this.n = true;
                        } else {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.p + this.m >= 6000 || jElapsedRealtime - this.b >= 6000) {
                                try {
                                    Jb.d.a("CycledLeScanner", "stopping bluetooth le scan", new Object[0]);
                                    j();
                                    this.n = false;
                                } catch (Exception e) {
                                    Jb.d.g(e, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
                                }
                            } else {
                                Jb.d.a("CycledLeScanner", "Not stopping scan because this is Android N and we keep scanning for a minimum of 6 seconds at a time. We will stop in " + (6000 - (jElapsedRealtime - this.b)) + " millisconds.", new Object[0]);
                                this.n = true;
                            }
                        }
                        this.c = SystemClock.elapsedRealtime();
                    } else {
                        Jb.d.a("CycledLeScanner", "Bluetooth is disabled.  Cannot scan for beacons.", new Object[0]);
                        this.w = true;
                    }
                }
                this.d = n();
                if (this.k) {
                    q(Boolean.TRUE);
                }
            }
            if (this.k) {
                return;
            }
            Jb.d.a("CycledLeScanner", "Scanning disabled. ", new Object[0]);
            this.j = false;
            c();
        } catch (SecurityException unused) {
            Jb.d.f("CycledLeScanner", "SecurityException working accessing bluetooth.", new Object[0]);
        }
    }

    private long n() {
        long j = this.p;
        if (j == 0) {
            return SystemClock.elapsedRealtime();
        }
        long jElapsedRealtime = j - (SystemClock.elapsedRealtime() % (this.m + j));
        Jb.d.a("CycledLeScanner", "Normalizing between scan period from %s to %s", Long.valueOf(this.p), Long.valueOf(jElapsedRealtime));
        return SystemClock.elapsedRealtime() + jElapsedRealtime;
    }

    private boolean p() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + this.p + this.m;
        long j = this.f;
        if (j > 0 && jElapsedRealtime - j > 1800000) {
            Jb.d.a("CycledLeScanner", "The next scan cycle would go over the Android N max duration.", new Object[0]);
            if (this.g) {
                Jb.d.a("CycledLeScanner", "Stopping scan to prevent Android N scan timeout.", new Object[0]);
                return true;
            }
            Jb.d.f("CycledLeScanner", "Allowing a long running scan to be stopped by the OS.  To prevent this, set longScanForcingEnabled in the AndroidBeaconLibrary.", new Object[0]);
        }
        return false;
    }

    protected void b() {
        if (this.o == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_BACKGROUND");
            intentFilter.addAction("android.intent.action.USER_FOREGROUND");
            c cVar = new c();
            this.o = cVar;
            this.l.registerReceiver(cVar, intentFilter);
        }
    }

    protected void c() {
        Jb.d.a("CycledLeScanner", "cancel wakeup alarm: %s", this.y);
        ((AlarmManager) this.l.getSystemService("alarm")).set(2, Long.MAX_VALUE, o());
        Jb.d.a("CycledLeScanner", "Set a wakeup alarm to go off in %s ms: %s", Long.valueOf(Long.MAX_VALUE - SystemClock.elapsedRealtime()), o());
    }

    protected void f() {
        BroadcastReceiver broadcastReceiver = this.o;
        if (broadcastReceiver != null) {
            try {
                this.l.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.o = null;
        }
    }

    protected abstract boolean h();

    public void i() {
        Jb.d.a("CycledLeScanner", "Destroying", new Object[0]);
        this.q.removeCallbacksAndMessages(null);
        this.r.post(new a());
        f();
    }

    protected abstract void j();

    protected BluetoothAdapter l() {
        try {
            if (this.a == null) {
                BluetoothAdapter adapter = ((BluetoothManager) this.l.getApplicationContext().getSystemService("bluetooth")).getAdapter();
                this.a = adapter;
                if (adapter == null) {
                    Jb.d.f("CycledLeScanner", "Failed to construct a BluetoothAdapter", new Object[0]);
                }
            }
        } catch (SecurityException unused) {
            Jb.d.b("CycledLeScanner", "Cannot consruct bluetooth adapter.  Security Exception", new Object[0]);
        }
        return this.a;
    }

    public boolean m() {
        return this.x;
    }

    protected PendingIntent o() {
        if (this.y == null) {
            Intent intent = new Intent(this.l, (Class<?>) StartupBroadcastReceiver.class);
            intent.putExtra("wakeup", true);
            this.y = PendingIntent.getBroadcast(this.l, 0, intent, 201326592);
        }
        return this.y;
    }

    protected void q(Boolean bool) {
        try {
            this.j = true;
            if (l() == null) {
                Jb.d.b("CycledLeScanner", "No Bluetooth adapter.  beaconService cannot scan.", new Object[0]);
            }
            if (!this.k || !bool.booleanValue()) {
                Jb.d.a("CycledLeScanner", "disabling scan", new Object[0]);
                this.h = false;
                this.j = false;
                z();
                this.f = 0L;
                this.c = SystemClock.elapsedRealtime();
                this.q.removeCallbacksAndMessages(null);
                k();
                return;
            }
            if (h()) {
                return;
            }
            Jb.d.a("CycledLeScanner", "starting a new scan cycle", new Object[0]);
            if (!this.h || this.i || this.w) {
                this.h = true;
                this.i = false;
                try {
                    if (l() != null) {
                        if (l().isEnabled()) {
                            if (this.k) {
                                if (this.w) {
                                    this.w = false;
                                    Jb.d.a("CycledLeScanner", "restarting a bluetooth le scan", new Object[0]);
                                } else {
                                    Jb.d.a("CycledLeScanner", "starting a new bluetooth le scan", new Object[0]);
                                }
                                try {
                                    if (d()) {
                                        this.f = SystemClock.elapsedRealtime();
                                        x();
                                    }
                                } catch (Exception e) {
                                    Jb.d.c(e, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
                                }
                            } else {
                                Jb.d.a("CycledLeScanner", "Scanning unnecessary - no monitoring or ranging active.", new Object[0]);
                            }
                            this.b = SystemClock.elapsedRealtime();
                        } else {
                            Jb.d.a("CycledLeScanner", "Bluetooth is disabled.  Cannot scan for beacons.", new Object[0]);
                        }
                    }
                } catch (Exception e2) {
                    Jb.d.c(e2, "CycledLeScanner", "Exception starting Bluetooth scan.  Perhaps Bluetooth is disabled or unavailable?", new Object[0]);
                }
            } else {
                Jb.d.a("CycledLeScanner", "We are already scanning and have been for " + (SystemClock.elapsedRealtime() - this.f) + " millis", new Object[0]);
            }
            this.e = SystemClock.elapsedRealtime() + this.m;
            r();
            Jb.d.a("CycledLeScanner", "Scan started", new Object[0]);
        } catch (SecurityException unused) {
            Jb.d.f("CycledLeScanner", "SecurityException working accessing bluetooth.", new Object[0]);
        }
    }

    protected void r() {
        long jElapsedRealtime = this.e - SystemClock.elapsedRealtime();
        if (!this.k || jElapsedRealtime <= 0) {
            k();
            return;
        }
        Jb.d.a("CycledLeScanner", "Waiting to stop scan cycle for another %s milliseconds", Long.valueOf(jElapsedRealtime));
        if (this.v) {
            v();
        }
        Handler handler = this.q;
        RunnableC0032b runnableC0032b = new RunnableC0032b();
        if (jElapsedRealtime > 1000) {
            jElapsedRealtime = 1000;
        }
        handler.postDelayed(runnableC0032b, jElapsedRealtime);
    }

    public void s(boolean z) {
        this.x = z;
    }

    public void t(boolean z) {
        this.g = z;
    }

    public void u(long j, long j2, boolean z) {
        Jb.d.a("CycledLeScanner", "Set scan periods called with %s, %s Background mode must have changed.", Long.valueOf(j), Long.valueOf(j2));
        if (this.v != z) {
            this.w = true;
        }
        this.v = z;
        this.m = j;
        this.p = j2;
        if (z) {
            Jb.d.a("CycledLeScanner", "We are in the background.  Setting wakeup alarm", new Object[0]);
            v();
        } else {
            Jb.d.a("CycledLeScanner", "We are not in the background.  Cancelling wakeup alarm", new Object[0]);
            c();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = this.d;
        if (j3 > jElapsedRealtime) {
            long j4 = this.c + j2;
            if (j4 < j3) {
                this.d = j4;
                Jb.d.d("CycledLeScanner", "Adjusted nextScanStartTime to be %s", new Date((this.d - SystemClock.elapsedRealtime()) + System.currentTimeMillis()));
            }
        }
        long j5 = this.e;
        if (j5 > jElapsedRealtime) {
            long j6 = this.b + j;
            if (j6 < j5) {
                this.e = j6;
                Jb.d.d("CycledLeScanner", "Adjusted scanStopTime to be %s", Long.valueOf(j6));
            }
        }
    }

    protected void v() {
        long j = this.p;
        if (300000 >= j) {
            j = 300000;
        }
        long j2 = this.m;
        if (j < j2) {
            j = j2;
        }
        ((AlarmManager) this.l.getSystemService("alarm")).set(2, SystemClock.elapsedRealtime() + j, o());
        Jb.d.a("CycledLeScanner", "Set a wakeup alarm to go off in %s ms: %s", Long.valueOf(j), o());
        b();
    }

    public void w() {
        Jb.d.a("CycledLeScanner", "start called", new Object[0]);
        this.k = true;
        if (this.j) {
            Jb.d.a("CycledLeScanner", "scanning already started", new Object[0]);
        } else {
            q(Boolean.TRUE);
        }
    }

    protected abstract void x();

    public void y() {
        Jb.d.a("CycledLeScanner", "stop called", new Object[0]);
        this.k = false;
        if (!this.j) {
            Jb.d.a("CycledLeScanner", "scanning already stopped", new Object[0]);
            return;
        }
        q(Boolean.FALSE);
        if (this.n) {
            Jb.d.a("CycledLeScanner", "Stopping scanning previously left on.", new Object[0]);
            this.n = false;
            try {
                Jb.d.a("CycledLeScanner", "stopping bluetooth le scan", new Object[0]);
                j();
            } catch (Exception e) {
                Jb.d.g(e, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
            }
        }
    }

    protected abstract void z();
}
