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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class c {
    private static final String m = "c";
    private static c n;
    private BluetoothAdapter a;
    private Handler b = new Handler(Looper.getMainLooper());
    private int c = 0;
    private Boolean d = null;
    private Boolean e = null;
    private boolean f = false;
    private boolean g = false;
    private int h = 0;
    private long i = 0;
    private boolean j = false;
    private Context k = null;
    private BroadcastReceiver l = new a();

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Jb.d.a(c.m, "Broadcast notification received.", new Object[0]);
            String action = intent.getAction();
            if (action != null) {
                if (action.equalsIgnoreCase("onScanFailed")) {
                    if (intent.getIntExtra("errorCode", -1) == 2) {
                        c.this.p("scan failed", "Power cycling bluetooth");
                        Jb.d.a(c.m, "Detected a SCAN_FAILED_APPLICATION_REGISTRATION_FAILED.  We need to cycle bluetooth to recover", new Object[0]);
                        if (c.this.i()) {
                            return;
                        }
                        c.this.p("scan failed", "Cannot power cycle bluetooth again");
                        return;
                    }
                    return;
                }
                if (!action.equalsIgnoreCase("onStartFailed")) {
                    Jb.d.a(c.m, "Unknown event.", new Object[0]);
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
        final /* synthetic */ BluetoothLeScanner a;

        b(BluetoothLeScanner bluetoothLeScanner) {
            this.a = bluetoothLeScanner;
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            super.onScanFailed(i);
            Jb.d.a(c.m, "Sending onScanFailed event", new Object[0]);
            c.this.m("onScanFailed", i);
            if (i != 2) {
                Jb.d.d(c.m, "Scan test failed in a way we do not consider a failure", new Object[0]);
                c.this.e = Boolean.TRUE;
            } else {
                Jb.d.f(c.m, "Scan test failed in a way we consider a failure", new Object[0]);
                c.this.p("scan failed", "bluetooth not ok");
                c.this.e = Boolean.FALSE;
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            super.onScanResult(i, scanResult);
            c.this.e = Boolean.TRUE;
            Jb.d.d(c.m, "Scan test succeeded", new Object[0]);
            try {
                this.a.stopScan(this);
            } catch (IllegalStateException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: Pb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BluetoothMedic.java */
    class C0040c extends AdvertiseCallback {
        final /* synthetic */ BluetoothLeAdvertiser a;

        C0040c(BluetoothLeAdvertiser bluetoothLeAdvertiser) {
            this.a = bluetoothLeAdvertiser;
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int i) {
            super.onStartFailure(i);
            Jb.d.a(c.m, "Sending onStartFailure event", new Object[0]);
            c.this.m("onStartFailed", i);
            if (i == 4) {
                c.this.d = Boolean.FALSE;
                Jb.d.f(c.m, "Transmitter test failed in a way we consider a test failure", new Object[0]);
            } else {
                c.this.d = Boolean.TRUE;
                Jb.d.d(c.m, "Transmitter test failed, but not in a way we consider a test failure", new Object[0]);
            }
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings advertiseSettings) {
            super.onStartSuccess(advertiseSettings);
            Jb.d.d(c.m, "Transmitter test succeeded", new Object[0]);
            this.a.stopAdvertising(this);
            c.this.d = Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: BluetoothMedic.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Jb.d.a(c.m, "Turning Bluetooth back on.", new Object[0]);
            if (c.this.a != null) {
                c.this.a.enable();
            }
        }
    }

    private c() {
    }

    private void g(Context context, String str) {
        NotificationChannel notificationChannel = new NotificationChannel(str, "Errors", 3);
        notificationChannel.setDescription("Scan errors");
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        this.g = true;
    }

    private void h() {
        String str = m;
        Jb.d.a(str, "Power cycling bluetooth", new Object[0]);
        Jb.d.a(str, "Turning Bluetooth off.", new Object[0]);
        BluetoothAdapter bluetoothAdapter = this.a;
        if (bluetoothAdapter == null) {
            Jb.d.f(str, "Cannot cycle bluetooth.  Manager is null.", new Object[0]);
        } else {
            bluetoothAdapter.disable();
            this.b.postDelayed(new d(), 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
        if (jCurrentTimeMillis >= 60000) {
            this.i = System.currentTimeMillis();
            Jb.d.a(m, "Power cycling bluetooth", new Object[0]);
            h();
            return true;
        }
        Jb.d.a(m, "Not cycling bluetooth because we just did so " + jCurrentTimeMillis + " milliseconds ago.", new Object[0]);
        return false;
    }

    private BluetoothLeAdvertiser j(BluetoothAdapter bluetoothAdapter) {
        try {
            return bluetoothAdapter.getBluetoothLeAdvertiser();
        } catch (Exception e) {
            Jb.d.f(m, "Cannot get bluetoothLeAdvertiser", e);
            return null;
        }
    }

    public static c k() {
        if (n == null) {
            n = new c();
        }
        return n;
    }

    private void l(Context context) {
        if (this.a == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
            if (bluetoothManager == null) {
                throw new NullPointerException("Cannot get BluetoothManager");
            }
            this.a = bluetoothManager.getAdapter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2) {
        Context context = this.k;
        if (context == null) {
            Jb.d.b(m, "congtext is unexpectedly null", new Object[0]);
            return;
        }
        l(context);
        if (this.f) {
            if (!this.g) {
                g(context, "err");
            }
            k.e eVarK = new k.e(context, "err").l("BluetoothMedic: " + str).A(this.h).F(new long[]{200, 100, 200}).k(str2);
            TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(context);
            taskStackBuilderCreate.addNextIntent(new Intent("NoOperation"));
            eVarK.j(taskStackBuilderCreate.getPendingIntent(0, 201326592));
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.notify(1, eVarK.c());
            }
        }
    }

    public void m(String str, int i) {
        if (this.j) {
            if (str.equalsIgnoreCase("onScanFailed")) {
                if (i == 2) {
                    Jb.d.d(m, "Detected a SCAN_FAILED_APPLICATION_REGISTRATION_FAILED.  We need to cycle bluetooth to recover", new Object[0]);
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
                Jb.d.a(m, "Unknown event.", new Object[0]);
                return;
            }
            if (i == 4) {
                Jb.d.d(m, "advertising failed: Expected failure.  Power cycling.", new Object[0]);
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
        this.e = null;
        String str = m;
        Jb.d.d(str, "Starting scan test", new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.a;
        if (bluetoothAdapter != null) {
            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            b bVar = new b(bluetoothLeScanner);
            if (bluetoothLeScanner != null) {
                try {
                    bluetoothLeScanner.startScan(bVar);
                    while (this.e == null) {
                        Jb.d.a(m, "Waiting for scan test to complete...", new Object[0]);
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        if (System.currentTimeMillis() - jCurrentTimeMillis > 5000) {
                            Jb.d.a(m, "Timeout running scan test", new Object[0]);
                            break;
                        }
                    }
                    bluetoothLeScanner.stopScan(bVar);
                } catch (IllegalStateException unused2) {
                    Jb.d.a(m, "Bluetooth is off.  Cannot run scan test.", new Object[0]);
                } catch (NullPointerException e) {
                    Jb.d.b(m, "NullPointerException. Cannot run scan test.", e);
                }
            } else {
                Jb.d.a(str, "Cannot get scanner", new Object[0]);
            }
        }
        Jb.d.a(m, "scan test complete", new Object[0]);
        Boolean bool = this.e;
        return bool == null || bool.booleanValue();
    }

    public boolean o(Context context) {
        l(context);
        this.d = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.a;
        if (bluetoothAdapter != null) {
            BluetoothLeAdvertiser bluetoothLeAdvertiserJ = j(bluetoothAdapter);
            if (bluetoothLeAdvertiserJ != null) {
                AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(0).build();
                AdvertiseData advertiseDataBuild = new AdvertiseData.Builder().addManufacturerData(0, new byte[]{0}).build();
                Jb.d.d(m, "Starting transmitter test", new Object[0]);
                bluetoothLeAdvertiserJ.startAdvertising(advertiseSettingsBuild, advertiseDataBuild, new C0040c(bluetoothLeAdvertiserJ));
            } else {
                Jb.d.a(m, "Cannot get advertiser", new Object[0]);
            }
            while (this.d == null) {
                Jb.d.a(m, "Waiting for transmitter test to complete...", new Object[0]);
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > 5000) {
                    Jb.d.a(m, "Timeout running transmitter test", new Object[0]);
                    break;
                }
            }
        }
        Jb.d.a(m, "transmitter test complete", new Object[0]);
        Boolean bool = this.d;
        return bool != null && bool.booleanValue();
    }
}
