package Mb;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.ParcelUuid;
import android.os.PowerManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.altbeacon.beacon.BeaconManager;

/* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@TargetApi(21)
public class d extends Mb.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ScanCallback f8880A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f8881B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f8882C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f8883D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final BeaconManager f8884E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final PowerManager f8885F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private BroadcastReceiver f8886G;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private BluetoothLeScanner f8887z;

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BluetoothLeScanner f8889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f8890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ScanSettings f8891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ScanCallback f8892d;

        b(BluetoothLeScanner bluetoothLeScanner, List list, ScanSettings scanSettings, ScanCallback scanCallback) {
            this.f8889a = bluetoothLeScanner;
            this.f8890b = list;
            this.f8891c = scanSettings;
            this.f8892d = scanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f8889a.startScan(this.f8890b, this.f8891c, this.f8892d);
            } catch (IllegalStateException unused) {
                Jb.d.f("CycledLeScannerForLollipop", "Cannot start scan. Bluetooth may be turned off.", new Object[0]);
            } catch (NullPointerException e10) {
                Jb.d.c(e10, "CycledLeScannerForLollipop", "Cannot start scan. Unexpected NPE.", new Object[0]);
            } catch (SecurityException e11) {
                Jb.d.b("CycledLeScannerForLollipop", "Cannot start scan.  Security Exception: " + e11.getMessage(), e11);
            }
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BluetoothLeScanner f8894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ScanCallback f8895b;

        c(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback) {
            this.f8894a = bluetoothLeScanner;
            this.f8895b = scanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Jb.d.a("CycledLeScannerForLollipop", "Stopping LE scan on scan handler", new Object[0]);
                this.f8894a.stopScan(this.f8895b);
            } catch (IllegalStateException unused) {
                Jb.d.f("CycledLeScannerForLollipop", "Cannot stop scan. Bluetooth may be turned off.", new Object[0]);
            } catch (NullPointerException e10) {
                Jb.d.c(e10, "CycledLeScannerForLollipop", "Cannot stop scan. Unexpected NPE.", new Object[0]);
            } catch (SecurityException e11) {
                Jb.d.b("CycledLeScannerForLollipop", "Cannot stop scan.  Security Exception", e11);
            }
        }
    }

    /* JADX INFO: renamed from: Mb.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class C0086d extends ScanCallback {
        C0086d() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            Jb.d.a("CycledLeScannerForLollipop", "got batch records", new Object[0]);
            for (ScanResult scanResult : list) {
                d.this.f8872u.a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.getTimestampNanos() / 1000000));
            }
            if (d.this.f8881B > 0) {
                Jb.d.a("CycledLeScannerForLollipop", "got a filtered batch scan result in the background.", new Object[0]);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i10) {
            Pb.c.k().m("onScanFailed", i10);
            if (i10 == 1) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: a BLE scan with the same settings is already started by the app", new Object[0]);
                return;
            }
            if (i10 == 2) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: app cannot be registered", new Object[0]);
                return;
            }
            if (i10 == 3) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: internal error", new Object[0]);
                return;
            }
            if (i10 == 4) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: power optimized scan feature is not supported", new Object[0]);
                return;
            }
            Jb.d.b("CycledLeScannerForLollipop", "Scan failed with unknown error (errorCode=" + i10 + ")", new Object[0]);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i10, ScanResult scanResult) {
            if (Jb.d.e()) {
                Jb.d.a("CycledLeScannerForLollipop", "got record", new Object[0]);
                List<ParcelUuid> serviceUuids = scanResult.getScanRecord().getServiceUuids();
                if (serviceUuids != null) {
                    Iterator<ParcelUuid> it = serviceUuids.iterator();
                    while (it.hasNext()) {
                        Jb.d.a("CycledLeScannerForLollipop", "with service uuid: " + it.next(), new Object[0]);
                    }
                }
            }
            d.this.f8872u.a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.getTimestampNanos() / 1000000));
            if (d.this.f8881B > 0) {
                Jb.d.a("CycledLeScannerForLollipop", "got a filtered scan result in the background.", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!d.this.f8883D) {
                Jb.d.a("CycledLeScannerForLollipop", "Screen has gone off while outside the main scan cycle on Samsung.  We will do nothing.", new Object[0]);
                return;
            }
            Jb.d.a("CycledLeScannerForLollipop", "Screen has gone off while using a wildcard scan filter on Samsung.  Restarting scanner with non-empty filters.", new Object[0]);
            d.this.z();
            d.this.x();
        }
    }

    public d(Context context, long j10, long j11, boolean z10, Mb.a aVar, Pb.b bVar) {
        super(context, j10, j11, z10, aVar, bVar);
        this.f8881B = 0L;
        this.f8882C = 0L;
        this.f8883D = false;
        this.f8886G = new e();
        this.f8884E = BeaconManager.E(this.f8863l);
        this.f8885F = (PowerManager) context.getSystemService("power");
    }

    private ScanCallback C() {
        if (this.f8880A == null) {
            this.f8880A = new C0086d();
        }
        return this.f8880A;
    }

    private BluetoothLeScanner D() {
        try {
            if (this.f8887z == null) {
                Jb.d.a("CycledLeScannerForLollipop", "Making new Android L scanner", new Object[0]);
                if (l() != null) {
                    this.f8887z = l().getBluetoothLeScanner();
                }
                if (this.f8887z == null) {
                    Jb.d.f("CycledLeScannerForLollipop", "Failed to make new Android L scanner", new Object[0]);
                }
            }
        } catch (SecurityException e10) {
            Jb.d.f("CycledLeScannerForLollipop", "SecurityException making new Android L scanner", e10);
        }
        return this.f8887z;
    }

    private boolean E() {
        try {
            BluetoothAdapter bluetoothAdapterL = l();
            if (bluetoothAdapterL != null) {
                return bluetoothAdapterL.getState() == 12;
            }
            Jb.d.f("CycledLeScannerForLollipop", "Cannot get bluetooth adapter", new Object[0]);
            return false;
        } catch (SecurityException e10) {
            Jb.d.f("CycledLeScannerForLollipop", "SecurityException checking if bluetooth is on", e10);
        }
    }

    private void F(List<ScanFilter> list, ScanSettings scanSettings) {
        BluetoothLeScanner bluetoothLeScannerD = D();
        if (bluetoothLeScannerD == null) {
            return;
        }
        ScanCallback scanCallbackC = C();
        this.f8869r.removeCallbacksAndMessages(null);
        this.f8869r.post(new b(bluetoothLeScannerD, list, scanSettings, scanCallbackC));
    }

    private void G() {
        if (!E()) {
            Jb.d.a("CycledLeScannerForLollipop", "Not stopping scan because bluetooth is off", new Object[0]);
            return;
        }
        BluetoothLeScanner bluetoothLeScannerD = D();
        if (bluetoothLeScannerD == null) {
            return;
        }
        ScanCallback scanCallbackC = C();
        this.f8869r.removeCallbacksAndMessages(null);
        this.f8869r.post(new c(bluetoothLeScannerD, scanCallbackC));
    }

    @Override // Mb.b
    protected boolean h() {
        long jElapsedRealtime = this.f8855d - SystemClock.elapsedRealtime();
        boolean z10 = jElapsedRealtime > 0;
        boolean z11 = this.f8883D;
        this.f8883D = !z10;
        if (!z10) {
            if (this.f8881B > 0) {
                z();
                this.f8881B = 0L;
            }
            return z10;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - Lb.b.a().b();
        if (z11) {
            if (jElapsedRealtime2 > 10000) {
                this.f8881B = SystemClock.elapsedRealtime();
                this.f8882C = 0L;
                Jb.d.a("CycledLeScannerForLollipop", "This is Android L. Preparing to do a filtered scan for the background.", new Object[0]);
                if (this.f8867p > 6000) {
                    x();
                } else {
                    Jb.d.a("CycledLeScannerForLollipop", "Suppressing scan between cycles because the between scan cycle is too short.", new Object[0]);
                }
            } else {
                Jb.d.a("CycledLeScannerForLollipop", "This is Android L, but we last saw a beacon only %s ago, so we will not keep scanning in background.", Long.valueOf(jElapsedRealtime2));
            }
        }
        if (this.f8881B > 0 && Lb.b.a().b() > this.f8881B) {
            if (this.f8882C == 0) {
                this.f8882C = Lb.b.a().b();
            }
            if (SystemClock.elapsedRealtime() - this.f8882C >= 10000) {
                Jb.d.a("CycledLeScannerForLollipop", "We've been detecting for a bit.  Stopping Android L background scanning", new Object[0]);
                z();
                this.f8881B = 0L;
            } else {
                Jb.d.a("CycledLeScannerForLollipop", "Delivering Android L background scanning results", new Object[0]);
                this.f8872u.b();
            }
        }
        Jb.d.a("CycledLeScannerForLollipop", "Waiting to start full Bluetooth scan for another %s milliseconds", Long.valueOf(jElapsedRealtime));
        if (z11 && this.f8873v) {
            v();
        }
        Handler handler = this.f8868q;
        a aVar = new a();
        if (jElapsedRealtime > 1000) {
            jElapsedRealtime = 1000;
        }
        handler.postDelayed(aVar, jElapsedRealtime);
        return z10;
    }

    @Override // Mb.b
    protected void j() {
        Jb.d.a("CycledLeScannerForLollipop", "Stopping scan", new Object[0]);
        z();
        this.f8860i = true;
    }

    @Override // Mb.b
    protected void x() {
        ScanSettings scanSettingsBuild;
        List<ScanFilter> listD;
        if (!E()) {
            Jb.d.a("CycledLeScannerForLollipop", "Not starting scan because bluetooth is off", new Object[0]);
            return;
        }
        new ArrayList();
        if (this.f8883D) {
            Jb.d.a("CycledLeScannerForLollipop", "starting a scan in SCAN_MODE_LOW_LATENCY", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("samsung") || this.f8885F.isInteractive()) {
                if (str.equalsIgnoreCase("samsung")) {
                    Jb.d.a("CycledLeScannerForLollipop", "Using a wildcard scan filter on Samsung because the screen is on.  We will switch to a non-empty filter if the screen goes off", new Object[0]);
                    this.f8863l.getApplicationContext().registerReceiver(this.f8886G, new IntentFilter("android.intent.action.SCREEN_OFF"));
                    Jb.d.a("CycledLeScannerForLollipop", "registering SamsungScreenOffReceiver " + this.f8886G, new Object[0]);
                } else {
                    Jb.d.a("CycledLeScannerForLollipop", "Using an empty scan filter since this is 8.1+ on Non-Samsung", new Object[0]);
                }
                listD = new g().d();
            } else {
                Jb.d.a("CycledLeScannerForLollipop", "Using a non-empty scan filter since this is Samsung 8.1+", new Object[0]);
                listD = new g().b(this.f8884E.v());
            }
        } else {
            Jb.d.a("CycledLeScannerForLollipop", "starting filtered scan in SCAN_MODE_LOW_POWER", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
            listD = new g().b(this.f8884E.v());
        }
        if (scanSettingsBuild != null) {
            F(listD, scanSettingsBuild);
        }
    }

    @Override // Mb.b
    public void y() {
        super.y();
        Jb.d.a("CycledLeScannerForLollipop", "unregistering SamsungScreenOffReceiver as we stop the cycled scanner", new Object[0]);
        try {
            this.f8863l.getApplicationContext().unregisterReceiver(this.f8886G);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // Mb.b
    protected void z() {
        G();
    }
}
