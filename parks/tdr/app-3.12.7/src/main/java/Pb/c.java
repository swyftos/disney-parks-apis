package Pb;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.TaskStackBuilder;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.k;
import java.util.List;

/* JADX INFO: compiled from: BluetoothMedic.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f9969m = "c";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static c f9970n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BluetoothAdapter f9971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f9972b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9973c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f9974d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f9975e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9976f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9977g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9978h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f9979i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9980j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f9981k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BroadcastReceiver f9982l = new a();

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Jb.d.a(c.f9969m, "Broadcast notification received.", new Object[0]);
            String action = intent.getAction();
            if (action != null) {
                if (action.equalsIgnoreCase("onScanFailed")) {
                    if (intent.getIntExtra("errorCode", -1) == 2) {
                        c.this.p("scan failed", "Power cycling bluetooth");
                        Jb.d.a(c.f9969m, "Detected a SCAN_FAILED_APPLICATION_REGISTRATION_FAILED.  We need to cycle bluetooth to recover", new Object[0]);
                        if (c.this.i()) {
                            return;
                        }
                        c.this.p("scan failed", "Cannot power cycle bluetooth again");
                        return;
                    }
                    return;
                }
                if (!action.equalsIgnoreCase("onStartFailed")) {
                    Jb.d.a(c.f9969m, "Unknown event.", new Object[0]);
                } else if (intent.getIntExtra("errorCode", -1) == 4) {
                    c.this.p("advertising failed", "Expected failure.  Power cycling.");
                    if (c.this.i()) {
                        return;
                    }
                    c.this.p("advertising failed", "Cannot power cycle bluetooth again");
                }
            }
        }
    }

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class b extends ScanCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BluetoothLeScanner f9984a;

        b(BluetoothLeScanner bluetoothLeScanner) {
            this.f9984a = bluetoothLeScanner;
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i10) {
            super.onScanFailed(i10);
            Jb.d.a(c.f9969m, "Sending onScanFailed event", new Object[0]);
            c.this.m("onScanFailed", i10);
            if (i10 != 2) {
                Jb.d.d(c.f9969m, "Scan test failed in a way we do not consider a failure", new Object[0]);
                c.this.f9975e = Boolean.TRUE;
            } else {
                Jb.d.f(c.f9969m, "Scan test failed in a way we consider a failure", new Object[0]);
                c.this.p("scan failed", "bluetooth not ok");
                c.this.f9975e = Boolean.FALSE;
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i10, ScanResult scanResult) {
            super.onScanResult(i10, scanResult);
            c.this.f9975e = Boolean.TRUE;
            Jb.d.d(c.f9969m, "Scan test succeeded", new Object[0]);
            try {
                this.f9984a.stopScan(this);
            } catch (IllegalStateException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: Pb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BluetoothMedic.java */
    class C0106c extends AdvertiseCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BluetoothLeAdvertiser f9986a;

        C0106c(BluetoothLeAdvertiser bluetoothLeAdvertiser) {
            this.f9986a = bluetoothLeAdvertiser;
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int i10) {
            super.onStartFailure(i10);
            Jb.d.a(c.f9969m, "Sending onStartFailure event", new Object[0]);
            c.this.m("onStartFailed", i10);
            if (i10 == 4) {
                c.this.f9974d = Boolean.FALSE;
                Jb.d.f(c.f9969m, "Transmitter test failed in a way we consider a test failure", new Object[0]);
            } else {
                c.this.f9974d = Boolean.TRUE;
                Jb.d.d(c.f9969m, "Transmitter test failed, but not in a way we consider a test failure", new Object[0]);
            }
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings advertiseSettings) {
            super.onStartSuccess(advertiseSettings);
            Jb.d.d(c.f9969m, "Transmitter test succeeded", new Object[0]);
            this.f9986a.stopAdvertising(this);
            c.this.f9974d = Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Jb.d.a(c.f9969m, "Turning Bluetooth back on.", new Object[0]);
            if (c.this.f9971a != null) {
                c.this.f9971a.enable();
            }
        }
    }

    private c() {
    }

    private void g(Context context, String str) {
        NotificationChannel notificationChannel = new NotificationChannel(str, "Errors", 3);
        notificationChannel.setDescription("Scan errors");
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        this.f9977g = true;
    }

    private void h() {
        String str = f9969m;
        Jb.d.a(str, "Power cycling bluetooth", new Object[0]);
        Jb.d.a(str, "Turning Bluetooth off.", new Object[0]);
        BluetoothAdapter bluetoothAdapter = this.f9971a;
        if (bluetoothAdapter == null) {
            Jb.d.f(str, "Cannot cycle bluetooth.  Manager is null.", new Object[0]);
        } else {
            bluetoothAdapter.disable();
            this.f9972b.postDelayed(new d(), 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9979i;
        if (jCurrentTimeMillis >= 60000) {
            this.f9979i = System.currentTimeMillis();
            Jb.d.a(f9969m, "Power cycling bluetooth", new Object[0]);
            h();
            return true;
        }
        Jb.d.a(f9969m, "Not cycling bluetooth because we just did so " + jCurrentTimeMillis + " milliseconds ago.", new Object[0]);
        return false;
    }

    private BluetoothLeAdvertiser j(BluetoothAdapter bluetoothAdapter) {
        try {
            return bluetoothAdapter.getBluetoothLeAdvertiser();
        } catch (Exception e10) {
            Jb.d.f(f9969m, "Cannot get bluetoothLeAdvertiser", e10);
            return null;
        }
    }

    public static c k() {
        if (f9970n == null) {
            f9970n = new c();
        }
        return f9970n;
    }

    private void l(Context context) {
        if (this.f9971a == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
            if (bluetoothManager == null) {
                throw new NullPointerException("Cannot get BluetoothManager");
            }
            this.f9971a = bluetoothManager.getAdapter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2) {
        Context context = this.f9981k;
        if (context == null) {
            Jb.d.b(f9969m, "congtext is unexpectedly null", new Object[0]);
            return;
        }
        l(context);
        if (this.f9976f) {
            if (!this.f9977g) {
                g(context, "err");
            }
            k.e eVarK = new k.e(context, "err").l("BluetoothMedic: " + str).A(this.f9978h).F(new long[]{200, 100, 200}).k(str2);
            TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(context);
            taskStackBuilderCreate.addNextIntent(new Intent("NoOperation"));
            eVarK.j(taskStackBuilderCreate.getPendingIntent(0, 201326592));
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.notify(1, eVarK.c());
            }
        }
    }

    public void m(String str, int i10) {
        if (this.f9980j) {
            if (str.equalsIgnoreCase("onScanFailed")) {
                if (i10 == 2) {
                    Jb.d.d(f9969m, "Detected a SCAN_FAILED_APPLICATION_REGISTRATION_FAILED.  We need to cycle bluetooth to recover", new Object[0]);
                    p("scan failed", "Power cycling bluetooth");
                    if (i()) {
                        return;
                    }
                    p("scan failed", "Cannot power cycle bluetooth again");
                    return;
                }
                return;
            }
            if (!str.equalsIgnoreCase("onStartFailed")) {
                Jb.d.a(f9969m, "Unknown event.", new Object[0]);
                return;
            }
            if (i10 == 4) {
                Jb.d.d(f9969m, "advertising failed: Expected failure.  Power cycling.", new Object[0]);
                p("advertising failed", "Expected failure.  Power cycling.");
                if (i()) {
                    return;
                }
                p("advertising failed", "Cannot power cycle bluetooth again");
            }
        }
    }

    public boolean n(Context context) {
        l(context);
        this.f9975e = null;
        String str = f9969m;
        Jb.d.d(str, "Starting scan test", new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.f9971a;
        if (bluetoothAdapter != null) {
            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            b bVar = new b(bluetoothLeScanner);
            if (bluetoothLeScanner != null) {
                try {
                    bluetoothLeScanner.startScan(bVar);
                    while (this.f9975e == null) {
                        Jb.d.a(f9969m, "Waiting for scan test to complete...", new Object[0]);
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        if (System.currentTimeMillis() - jCurrentTimeMillis > 5000) {
                            Jb.d.a(f9969m, "Timeout running scan test", new Object[0]);
                            break;
                        }
                    }
                    bluetoothLeScanner.stopScan(bVar);
                } catch (IllegalStateException unused2) {
                    Jb.d.a(f9969m, "Bluetooth is off.  Cannot run scan test.", new Object[0]);
                } catch (NullPointerException e10) {
                    Jb.d.b(f9969m, "NullPointerException. Cannot run scan test.", e10);
                }
            } else {
                Jb.d.a(str, "Cannot get scanner", new Object[0]);
            }
        }
        Jb.d.a(f9969m, "scan test complete", new Object[0]);
        Boolean bool = this.f9975e;
        return bool == null || bool.booleanValue();
    }

    public boolean o(Context context) {
        l(context);
        this.f9974d = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.f9971a;
        if (bluetoothAdapter != null) {
            BluetoothLeAdvertiser bluetoothLeAdvertiserJ = j(bluetoothAdapter);
            if (bluetoothLeAdvertiserJ != null) {
                AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(0).build();
                AdvertiseData advertiseDataBuild = new AdvertiseData.Builder().addManufacturerData(0, new byte[]{0}).build();
                Jb.d.d(f9969m, "Starting transmitter test", new Object[0]);
                bluetoothLeAdvertiserJ.startAdvertising(advertiseSettingsBuild, advertiseDataBuild, new C0106c(bluetoothLeAdvertiserJ));
            } else {
                Jb.d.a(f9969m, "Cannot get advertiser", new Object[0]);
            }
            while (this.f9974d == null) {
                Jb.d.a(f9969m, "Waiting for transmitter test to complete...", new Object[0]);
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > 5000) {
                    Jb.d.a(f9969m, "Timeout running transmitter test", new Object[0]);
                    break;
                }
            }
        }
        Jb.d.a(f9969m, "transmitter test complete", new Object[0]);
        Boolean bool = this.f9974d;
        return bool != null && bool.booleanValue();
    }
}
