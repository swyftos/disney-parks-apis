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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@TargetApi(21)
public class d extends Mb.b {
    private ScanCallback A;
    private long B;
    private long C;
    private boolean D;
    private final BeaconManager E;
    private final PowerManager F;
    private BroadcastReceiver G;
    private BluetoothLeScanner z;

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
        final /* synthetic */ BluetoothLeScanner a;
        final /* synthetic */ List b;
        final /* synthetic */ ScanSettings c;
        final /* synthetic */ ScanCallback d;

        b(BluetoothLeScanner bluetoothLeScanner, List list, ScanSettings scanSettings, ScanCallback scanCallback) {
            this.a = bluetoothLeScanner;
            this.b = list;
            this.c = scanSettings;
            this.d = scanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.startScan(this.b, this.c, this.d);
            } catch (IllegalStateException unused) {
                Jb.d.f("CycledLeScannerForLollipop", "Cannot start scan. Bluetooth may be turned off.", new Object[0]);
            } catch (NullPointerException e) {
                Jb.d.c(e, "CycledLeScannerForLollipop", "Cannot start scan. Unexpected NPE.", new Object[0]);
            } catch (SecurityException e2) {
                Jb.d.b("CycledLeScannerForLollipop", "Cannot start scan.  Security Exception: " + e2.getMessage(), e2);
            }
        }
    }

    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class c implements Runnable {
        final /* synthetic */ BluetoothLeScanner a;
        final /* synthetic */ ScanCallback b;

        c(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback) {
            this.a = bluetoothLeScanner;
            this.b = scanCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Jb.d.a("CycledLeScannerForLollipop", "Stopping LE scan on scan handler", new Object[0]);
                this.a.stopScan(this.b);
            } catch (IllegalStateException unused) {
                Jb.d.f("CycledLeScannerForLollipop", "Cannot stop scan. Bluetooth may be turned off.", new Object[0]);
            } catch (NullPointerException e) {
                Jb.d.c(e, "CycledLeScannerForLollipop", "Cannot stop scan. Unexpected NPE.", new Object[0]);
            } catch (SecurityException e2) {
                Jb.d.b("CycledLeScannerForLollipop", "Cannot stop scan.  Security Exception", e2);
            }
        }
    }

    /* JADX INFO: renamed from: Mb.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CycledLeScannerForLollipop.java */
    class C0033d extends ScanCallback {
        C0033d() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            Jb.d.a("CycledLeScannerForLollipop", "got batch records", new Object[0]);
            for (ScanResult scanResult : list) {
                d.this.u.a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.getTimestampNanos() / 1000000));
            }
            if (d.this.B > 0) {
                Jb.d.a("CycledLeScannerForLollipop", "got a filtered batch scan result in the background.", new Object[0]);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            Pb.c.k().m("onScanFailed", i);
            if (i == 1) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: a BLE scan with the same settings is already started by the app", new Object[0]);
                return;
            }
            if (i == 2) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: app cannot be registered", new Object[0]);
                return;
            }
            if (i == 3) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: internal error", new Object[0]);
                return;
            }
            if (i == 4) {
                Jb.d.b("CycledLeScannerForLollipop", "Scan failed: power optimized scan feature is not supported", new Object[0]);
                return;
            }
            Jb.d.b("CycledLeScannerForLollipop", "Scan failed with unknown error (errorCode=" + i + ")", new Object[0]);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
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
            d.this.u.a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.getTimestampNanos() / 1000000));
            if (d.this.B > 0) {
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
            if (!d.this.D) {
                Jb.d.a("CycledLeScannerForLollipop", "Screen has gone off while outside the main scan cycle on Samsung.  We will do nothing.", new Object[0]);
                return;
            }
            Jb.d.a("CycledLeScannerForLollipop", "Screen has gone off while using a wildcard scan filter on Samsung.  Restarting scanner with non-empty filters.", new Object[0]);
            d.this.z();
            d.this.x();
        }
    }

    public d(Context context, long j, long j2, boolean z, Mb.a aVar, Pb.b bVar) {
        super(context, j, j2, z, aVar, bVar);
        this.B = 0L;
        this.C = 0L;
        this.D = false;
        this.G = new e();
        this.E = BeaconManager.E(this.l);
        this.F = (PowerManager) context.getSystemService("power");
    }

    private ScanCallback C() {
        if (this.A == null) {
            this.A = new C0033d();
        }
        return this.A;
    }

    private BluetoothLeScanner D() {
        try {
            if (this.z == null) {
                Jb.d.a("CycledLeScannerForLollipop", "Making new Android L scanner", new Object[0]);
                if (l() != null) {
                    this.z = l().getBluetoothLeScanner();
                }
                if (this.z == null) {
                    Jb.d.f("CycledLeScannerForLollipop", "Failed to make new Android L scanner", new Object[0]);
                }
            }
        } catch (SecurityException e2) {
            Jb.d.f("CycledLeScannerForLollipop", "SecurityException making new Android L scanner", e2);
        }
        return this.z;
    }

    private boolean E() {
        try {
            BluetoothAdapter bluetoothAdapterL = l();
            if (bluetoothAdapterL != null) {
                return bluetoothAdapterL.getState() == 12;
            }
            Jb.d.f("CycledLeScannerForLollipop", "Cannot get bluetooth adapter", new Object[0]);
            return false;
        } catch (SecurityException e2) {
            Jb.d.f("CycledLeScannerForLollipop", "SecurityException checking if bluetooth is on", e2);
        }
    }

    private void F(List<ScanFilter> list, ScanSettings scanSettings) {
        BluetoothLeScanner bluetoothLeScannerD = D();
        if (bluetoothLeScannerD == null) {
            return;
        }
        ScanCallback scanCallbackC = C();
        this.r.removeCallbacksAndMessages(null);
        this.r.post(new b(bluetoothLeScannerD, list, scanSettings, scanCallbackC));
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
        this.r.removeCallbacksAndMessages(null);
        this.r.post(new c(bluetoothLeScannerD, scanCallbackC));
    }

    @Override // Mb.b
    protected boolean h() {
        long jElapsedRealtime = this.d - SystemClock.elapsedRealtime();
        boolean z = jElapsedRealtime > 0;
        boolean z2 = this.D;
        this.D = !z;
        if (!z) {
            if (this.B > 0) {
                z();
                this.B = 0L;
            }
            return z;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - Lb.b.a().b();
        if (z2) {
            if (jElapsedRealtime2 > 10000) {
                this.B = SystemClock.elapsedRealtime();
                this.C = 0L;
                Jb.d.a("CycledLeScannerForLollipop", "This is Android L. Preparing to do a filtered scan for the background.", new Object[0]);
                if (this.p > 6000) {
                    x();
                } else {
                    Jb.d.a("CycledLeScannerForLollipop", "Suppressing scan between cycles because the between scan cycle is too short.", new Object[0]);
                }
            } else {
                Jb.d.a("CycledLeScannerForLollipop", "This is Android L, but we last saw a beacon only %s ago, so we will not keep scanning in background.", Long.valueOf(jElapsedRealtime2));
            }
        }
        if (this.B > 0 && Lb.b.a().b() > this.B) {
            if (this.C == 0) {
                this.C = Lb.b.a().b();
            }
            if (SystemClock.elapsedRealtime() - this.C >= 10000) {
                Jb.d.a("CycledLeScannerForLollipop", "We've been detecting for a bit.  Stopping Android L background scanning", new Object[0]);
                z();
                this.B = 0L;
            } else {
                Jb.d.a("CycledLeScannerForLollipop", "Delivering Android L background scanning results", new Object[0]);
                this.u.b();
            }
        }
        Jb.d.a("CycledLeScannerForLollipop", "Waiting to start full Bluetooth scan for another %s milliseconds", Long.valueOf(jElapsedRealtime));
        if (z2 && this.v) {
            v();
        }
        Handler handler = this.q;
        a aVar = new a();
        if (jElapsedRealtime > 1000) {
            jElapsedRealtime = 1000;
        }
        handler.postDelayed(aVar, jElapsedRealtime);
        return z;
    }

    @Override // Mb.b
    protected void j() {
        Jb.d.a("CycledLeScannerForLollipop", "Stopping scan", new Object[0]);
        z();
        this.i = true;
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
        if (this.D) {
            Jb.d.a("CycledLeScannerForLollipop", "starting a scan in SCAN_MODE_LOW_LATENCY", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("samsung") || this.F.isInteractive()) {
                if (str.equalsIgnoreCase("samsung")) {
                    Jb.d.a("CycledLeScannerForLollipop", "Using a wildcard scan filter on Samsung because the screen is on.  We will switch to a non-empty filter if the screen goes off", new Object[0]);
                    this.l.getApplicationContext().registerReceiver(this.G, new IntentFilter("android.intent.action.SCREEN_OFF"));
                    Jb.d.a("CycledLeScannerForLollipop", "registering SamsungScreenOffReceiver " + this.G, new Object[0]);
                } else {
                    Jb.d.a("CycledLeScannerForLollipop", "Using an empty scan filter since this is 8.1+ on Non-Samsung", new Object[0]);
                }
                listD = new g().d();
            } else {
                Jb.d.a("CycledLeScannerForLollipop", "Using a non-empty scan filter since this is Samsung 8.1+", new Object[0]);
                listD = new g().b(this.E.v());
            }
        } else {
            Jb.d.a("CycledLeScannerForLollipop", "starting filtered scan in SCAN_MODE_LOW_POWER", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
            listD = new g().b(this.E.v());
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
            this.l.getApplicationContext().unregisterReceiver(this.G);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // Mb.b
    protected void z() {
        G();
    }
}
