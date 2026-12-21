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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@TargetApi(18)
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BluetoothAdapter f8852a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f8860i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final Context f8863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f8864m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected long f8867p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final Handler f8869r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final HandlerThread f8870s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final Pb.b f8871t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final Mb.a f8872u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f8873v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8853b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8854c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f8855d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f8856e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f8857f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8858g = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f8861j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8862k = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8865n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private BroadcastReceiver f8866o = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Handler f8868q = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f8874w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f8875x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PendingIntent f8876y = null;

    /* JADX INFO: compiled from: CycledLeScanner.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Jb.d.a("CycledLeScanner", "Quitting scan thread", new Object[0]);
            b.this.f8870s.quit();
        }
    }

    /* JADX INFO: renamed from: Mb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CycledLeScanner.java */
    class RunnableC0085b implements Runnable {
        RunnableC0085b() {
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

    protected b(Context context, long j10, long j11, boolean z10, Mb.a aVar, Pb.b bVar) {
        this.f8873v = false;
        this.f8864m = j10;
        this.f8867p = j11;
        this.f8863l = context;
        this.f8872u = aVar;
        this.f8871t = bVar;
        this.f8873v = z10;
        HandlerThread handlerThread = new HandlerThread("CycledLeScannerThread");
        this.f8870s = handlerThread;
        handlerThread.start();
        this.f8869r = new Handler(handlerThread.getLooper());
    }

    private boolean d() {
        return e("android.permission.ACCESS_COARSE_LOCATION") || e("android.permission.ACCESS_FINE_LOCATION");
    }

    private boolean e(String str) {
        return this.f8863l.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public static b g(Context context, long j10, long j11, boolean z10, Mb.a aVar, Pb.b bVar) {
        Jb.d.d("CycledLeScanner", "Using Android O scanner", new Object[0]);
        return new Mb.c(context, j10, j11, z10, aVar, bVar);
    }

    private void k() {
        Jb.d.a("CycledLeScanner", "Done with scan cycle", new Object[0]);
        try {
            this.f8872u.b();
            if (this.f8859h) {
                if (l() != null) {
                    if (l().isEnabled()) {
                        if (this.f8875x && this.f8867p == 0 && !p()) {
                            Jb.d.a("CycledLeScanner", "Not stopping scanning.  Device capable of multiple indistinct detections per scan.", new Object[0]);
                            this.f8865n = true;
                        } else {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.f8867p + this.f8864m >= 6000 || jElapsedRealtime - this.f8853b >= 6000) {
                                try {
                                    Jb.d.a("CycledLeScanner", "stopping bluetooth le scan", new Object[0]);
                                    j();
                                    this.f8865n = false;
                                } catch (Exception e10) {
                                    Jb.d.g(e10, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
                                }
                            } else {
                                Jb.d.a("CycledLeScanner", "Not stopping scan because this is Android N and we keep scanning for a minimum of 6 seconds at a time. We will stop in " + (6000 - (jElapsedRealtime - this.f8853b)) + " millisconds.", new Object[0]);
                                this.f8865n = true;
                            }
                        }
                        this.f8854c = SystemClock.elapsedRealtime();
                    } else {
                        Jb.d.a("CycledLeScanner", "Bluetooth is disabled.  Cannot scan for beacons.", new Object[0]);
                        this.f8874w = true;
                    }
                }
                this.f8855d = n();
                if (this.f8862k) {
                    q(Boolean.TRUE);
                }
            }
            if (this.f8862k) {
                return;
            }
            Jb.d.a("CycledLeScanner", "Scanning disabled. ", new Object[0]);
            this.f8861j = false;
            c();
        } catch (SecurityException unused) {
            Jb.d.f("CycledLeScanner", "SecurityException working accessing bluetooth.", new Object[0]);
        }
    }

    private long n() {
        long j10 = this.f8867p;
        if (j10 == 0) {
            return SystemClock.elapsedRealtime();
        }
        long jElapsedRealtime = j10 - (SystemClock.elapsedRealtime() % (this.f8864m + j10));
        Jb.d.a("CycledLeScanner", "Normalizing between scan period from %s to %s", Long.valueOf(this.f8867p), Long.valueOf(jElapsedRealtime));
        return SystemClock.elapsedRealtime() + jElapsedRealtime;
    }

    private boolean p() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + this.f8867p + this.f8864m;
        long j10 = this.f8857f;
        if (j10 > 0 && jElapsedRealtime - j10 > 1800000) {
            Jb.d.a("CycledLeScanner", "The next scan cycle would go over the Android N max duration.", new Object[0]);
            if (this.f8858g) {
                Jb.d.a("CycledLeScanner", "Stopping scan to prevent Android N scan timeout.", new Object[0]);
                return true;
            }
            Jb.d.f("CycledLeScanner", "Allowing a long running scan to be stopped by the OS.  To prevent this, set longScanForcingEnabled in the AndroidBeaconLibrary.", new Object[0]);
        }
        return false;
    }

    protected void b() {
        if (this.f8866o == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_BACKGROUND");
            intentFilter.addAction("android.intent.action.USER_FOREGROUND");
            c cVar = new c();
            this.f8866o = cVar;
            this.f8863l.registerReceiver(cVar, intentFilter);
        }
    }

    protected void c() {
        Jb.d.a("CycledLeScanner", "cancel wakeup alarm: %s", this.f8876y);
        ((AlarmManager) this.f8863l.getSystemService("alarm")).set(2, Long.MAX_VALUE, o());
        Jb.d.a("CycledLeScanner", "Set a wakeup alarm to go off in %s ms: %s", Long.valueOf(Long.MAX_VALUE - SystemClock.elapsedRealtime()), o());
    }

    protected void f() {
        BroadcastReceiver broadcastReceiver = this.f8866o;
        if (broadcastReceiver != null) {
            try {
                this.f8863l.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.f8866o = null;
        }
    }

    protected abstract boolean h();

    public void i() {
        Jb.d.a("CycledLeScanner", "Destroying", new Object[0]);
        this.f8868q.removeCallbacksAndMessages(null);
        this.f8869r.post(new a());
        f();
    }

    protected abstract void j();

    protected BluetoothAdapter l() {
        try {
            if (this.f8852a == null) {
                BluetoothAdapter adapter = ((BluetoothManager) this.f8863l.getApplicationContext().getSystemService("bluetooth")).getAdapter();
                this.f8852a = adapter;
                if (adapter == null) {
                    Jb.d.f("CycledLeScanner", "Failed to construct a BluetoothAdapter", new Object[0]);
                }
            }
        } catch (SecurityException unused) {
            Jb.d.b("CycledLeScanner", "Cannot consruct bluetooth adapter.  Security Exception", new Object[0]);
        }
        return this.f8852a;
    }

    public boolean m() {
        return this.f8875x;
    }

    protected PendingIntent o() {
        if (this.f8876y == null) {
            Intent intent = new Intent(this.f8863l, (Class<?>) StartupBroadcastReceiver.class);
            intent.putExtra("wakeup", true);
            this.f8876y = PendingIntent.getBroadcast(this.f8863l, 0, intent, 201326592);
        }
        return this.f8876y;
    }

    protected void q(Boolean bool) {
        try {
            this.f8861j = true;
            if (l() == null) {
                Jb.d.b("CycledLeScanner", "No Bluetooth adapter.  beaconService cannot scan.", new Object[0]);
            }
            if (!this.f8862k || !bool.booleanValue()) {
                Jb.d.a("CycledLeScanner", "disabling scan", new Object[0]);
                this.f8859h = false;
                this.f8861j = false;
                z();
                this.f8857f = 0L;
                this.f8854c = SystemClock.elapsedRealtime();
                this.f8868q.removeCallbacksAndMessages(null);
                k();
                return;
            }
            if (h()) {
                return;
            }
            Jb.d.a("CycledLeScanner", "starting a new scan cycle", new Object[0]);
            if (!this.f8859h || this.f8860i || this.f8874w) {
                this.f8859h = true;
                this.f8860i = false;
                try {
                    if (l() != null) {
                        if (l().isEnabled()) {
                            if (this.f8862k) {
                                if (this.f8874w) {
                                    this.f8874w = false;
                                    Jb.d.a("CycledLeScanner", "restarting a bluetooth le scan", new Object[0]);
                                } else {
                                    Jb.d.a("CycledLeScanner", "starting a new bluetooth le scan", new Object[0]);
                                }
                                try {
                                    if (d()) {
                                        this.f8857f = SystemClock.elapsedRealtime();
                                        x();
                                    }
                                } catch (Exception e10) {
                                    Jb.d.c(e10, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
                                }
                            } else {
                                Jb.d.a("CycledLeScanner", "Scanning unnecessary - no monitoring or ranging active.", new Object[0]);
                            }
                            this.f8853b = SystemClock.elapsedRealtime();
                        } else {
                            Jb.d.a("CycledLeScanner", "Bluetooth is disabled.  Cannot scan for beacons.", new Object[0]);
                        }
                    }
                } catch (Exception e11) {
                    Jb.d.c(e11, "CycledLeScanner", "Exception starting Bluetooth scan.  Perhaps Bluetooth is disabled or unavailable?", new Object[0]);
                }
            } else {
                Jb.d.a("CycledLeScanner", "We are already scanning and have been for " + (SystemClock.elapsedRealtime() - this.f8857f) + " millis", new Object[0]);
            }
            this.f8856e = SystemClock.elapsedRealtime() + this.f8864m;
            r();
            Jb.d.a("CycledLeScanner", "Scan started", new Object[0]);
        } catch (SecurityException unused) {
            Jb.d.f("CycledLeScanner", "SecurityException working accessing bluetooth.", new Object[0]);
        }
    }

    protected void r() {
        long jElapsedRealtime = this.f8856e - SystemClock.elapsedRealtime();
        if (!this.f8862k || jElapsedRealtime <= 0) {
            k();
            return;
        }
        Jb.d.a("CycledLeScanner", "Waiting to stop scan cycle for another %s milliseconds", Long.valueOf(jElapsedRealtime));
        if (this.f8873v) {
            v();
        }
        Handler handler = this.f8868q;
        RunnableC0085b runnableC0085b = new RunnableC0085b();
        if (jElapsedRealtime > 1000) {
            jElapsedRealtime = 1000;
        }
        handler.postDelayed(runnableC0085b, jElapsedRealtime);
    }

    public void s(boolean z10) {
        this.f8875x = z10;
    }

    public void t(boolean z10) {
        this.f8858g = z10;
    }

    public void u(long j10, long j11, boolean z10) {
        Jb.d.a("CycledLeScanner", "Set scan periods called with %s, %s Background mode must have changed.", Long.valueOf(j10), Long.valueOf(j11));
        if (this.f8873v != z10) {
            this.f8874w = true;
        }
        this.f8873v = z10;
        this.f8864m = j10;
        this.f8867p = j11;
        if (z10) {
            Jb.d.a("CycledLeScanner", "We are in the background.  Setting wakeup alarm", new Object[0]);
            v();
        } else {
            Jb.d.a("CycledLeScanner", "We are not in the background.  Cancelling wakeup alarm", new Object[0]);
            c();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j12 = this.f8855d;
        if (j12 > jElapsedRealtime) {
            long j13 = this.f8854c + j11;
            if (j13 < j12) {
                this.f8855d = j13;
                Jb.d.d("CycledLeScanner", "Adjusted nextScanStartTime to be %s", new Date((this.f8855d - SystemClock.elapsedRealtime()) + System.currentTimeMillis()));
            }
        }
        long j14 = this.f8856e;
        if (j14 > jElapsedRealtime) {
            long j15 = this.f8853b + j10;
            if (j15 < j14) {
                this.f8856e = j15;
                Jb.d.d("CycledLeScanner", "Adjusted scanStopTime to be %s", Long.valueOf(j15));
            }
        }
    }

    protected void v() {
        long j10 = this.f8867p;
        if (300000 >= j10) {
            j10 = 300000;
        }
        long j11 = this.f8864m;
        if (j10 < j11) {
            j10 = j11;
        }
        ((AlarmManager) this.f8863l.getSystemService("alarm")).set(2, SystemClock.elapsedRealtime() + j10, o());
        Jb.d.a("CycledLeScanner", "Set a wakeup alarm to go off in %s ms: %s", Long.valueOf(j10), o());
        b();
    }

    public void w() {
        Jb.d.a("CycledLeScanner", "start called", new Object[0]);
        this.f8862k = true;
        if (this.f8861j) {
            Jb.d.a("CycledLeScanner", "scanning already started", new Object[0]);
        } else {
            q(Boolean.TRUE);
        }
    }

    protected abstract void x();

    public void y() {
        Jb.d.a("CycledLeScanner", "stop called", new Object[0]);
        this.f8862k = false;
        if (!this.f8861j) {
            Jb.d.a("CycledLeScanner", "scanning already stopped", new Object[0]);
            return;
        }
        q(Boolean.FALSE);
        if (this.f8865n) {
            Jb.d.a("CycledLeScanner", "Stopping scanning previously left on.", new Object[0]);
            this.f8865n = false;
            try {
                Jb.d.a("CycledLeScanner", "stopping bluetooth le scan", new Object[0]);
                j();
            } catch (Exception e10) {
                Jb.d.g(e10, "CycledLeScanner", "Internal Android exception scanning for beacons", new Object[0]);
            }
        }
    }

    protected abstract void z();
}
