package org.altbeacon.beacon.service;

import Jb.d;
import Lb.f;
import Lb.g;
import Lb.i;
import Lb.p;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.e;
import org.altbeacon.beacon.startup.StartupBroadcastReceiver;

/* JADX INFO: compiled from: ScanHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
class a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f49749l = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f49750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BeaconManager f49751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Mb.b f49752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f49753d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f49759j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<e, g> f49754e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Mb.e f49755f = new Mb.e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Lb.c f49756g = new Lb.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Set<BeaconParser> f49757h = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<org.altbeacon.beacon.c> f49758i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Mb.a f49760k = new C0464a();

    /* JADX INFO: renamed from: org.altbeacon.beacon.service.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ScanHelper.java */
    class C0464a implements Mb.a {
        C0464a() {
        }

        @Override // Mb.a
        @TargetApi(11)
        public void a(BluetoothDevice bluetoothDevice, int i10, byte[] bArr, long j10) {
            a.this.q(bluetoothDevice, i10, bArr, j10);
        }

        @Override // Mb.a
        @SuppressLint({"WrongThread"})
        public void b() {
            BeaconManager.w();
            if (d.e()) {
                d.a(a.f49749l, "Beacon simulator not enabled", new Object[0]);
            }
            a.this.f49755f.a();
            a.this.f49753d.w();
            a.this.p();
        }
    }

    /* JADX INFO: compiled from: ScanHelper.java */
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f49762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        BluetoothDevice f49763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        byte[] f49764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f49765d;

        b(BluetoothDevice bluetoothDevice, int i10, byte[] bArr, long j10) {
            this.f49763b = bluetoothDevice;
            this.f49762a = i10;
            this.f49764c = bArr;
            this.f49765d = j10;
        }
    }

    a(Context context) {
        d.a(f49749l, "new ScanHelper", new Object[0]);
        this.f49759j = context;
        this.f49751b = BeaconManager.E(context);
    }

    private ExecutorService j() {
        if (this.f49750a == null) {
            this.f49750a = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1);
        }
        return this.f49750a;
    }

    private List<e> n(org.altbeacon.beacon.c cVar, Collection<e> collection) {
        ArrayList arrayList = new ArrayList();
        for (e eVar : collection) {
            if (eVar != null) {
                if (eVar.f(cVar)) {
                    arrayList.add(eVar);
                } else {
                    d.a(f49749l, "This region (%s) does not match beacon: %s", eVar, cVar);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(org.altbeacon.beacon.c cVar) {
        if (p.c().d()) {
            p.c().e(cVar);
        }
        if (d.e()) {
            d.a(f49749l, "beacon detected : %s", cVar.toString());
        }
        org.altbeacon.beacon.c cVarB = this.f49756g.b(cVar);
        if (cVarB == null) {
            if (d.e()) {
                d.a(f49749l, "not processing detections for GATT extra data beacon", new Object[0]);
                return;
            }
            return;
        }
        this.f49753d.v(cVarB);
        d.a(f49749l, "looking for ranging region matches for this beacon", new Object[0]);
        synchronized (this.f49754e) {
            try {
                for (e eVar : n(cVarB, this.f49754e.keySet())) {
                    d.a(f49749l, "matches ranging region: %s", eVar);
                    g gVar = this.f49754e.get(eVar);
                    if (gVar != null) {
                        gVar.a(cVarB);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        synchronized (this.f49754e) {
            try {
                for (e eVar : this.f49754e.keySet()) {
                    g gVar = this.f49754e.get(eVar);
                    d.a(f49749l, "Calling ranging callback", new Object[0]);
                    gVar.c().a(this.f49759j, "rangingData", new i(gVar.b(), eVar).d());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void A() {
        ExecutorService executorService = this.f49750a;
        if (executorService != null) {
            executorService.shutdown();
            try {
                if (!this.f49750a.awaitTermination(10L, TimeUnit.MILLISECONDS)) {
                    d.b(f49749l, "Can't stop beacon parsing thread.", new Object[0]);
                }
            } catch (InterruptedException unused) {
                d.b(f49749l, "Interrupted waiting to stop beacon parsing thread.", new Object[0]);
            }
            this.f49750a = null;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        A();
    }

    void h(boolean z10, Pb.b bVar) {
        this.f49752c = Mb.b.g(this.f49759j, 1100L, 0L, z10, this.f49760k, bVar);
    }

    Mb.b i() {
        return this.f49752c;
    }

    f k() {
        return this.f49753d;
    }

    Map<e, g> l() {
        return this.f49754e;
    }

    PendingIntent m() {
        Intent intent = new Intent(this.f49759j, (Class<?>) StartupBroadcastReceiver.class);
        intent.putExtra("o-scan", true);
        return PendingIntent.getBroadcast(this.f49759j, 0, intent, 201326592);
    }

    @TargetApi(11)
    void q(BluetoothDevice bluetoothDevice, int i10, byte[] bArr, long j10) {
        this.f49751b.I();
        try {
            new c(null).executeOnExecutor(j(), new b(bluetoothDevice, i10, bArr, j10));
        } catch (OutOfMemoryError unused) {
            d.f(f49749l, "Ignoring scan result because we cannot start a thread to keep up.", new Object[0]);
        } catch (RejectedExecutionException unused2) {
            d.f(f49749l, "Ignoring scan result because we cannot keep up.", new Object[0]);
        }
    }

    void r() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f49751b.v());
        boolean z10 = true;
        for (BeaconParser beaconParser : this.f49751b.v()) {
            if (beaconParser.i().size() > 0) {
                hashSet.addAll(beaconParser.i());
                z10 = false;
            }
        }
        this.f49757h = hashSet;
        this.f49756g = new Lb.c(z10);
    }

    void s(Set<BeaconParser> set) {
        this.f49757h = set;
    }

    void t(Lb.c cVar) {
        this.f49756g = cVar;
    }

    void u(f fVar) {
        this.f49753d = fVar;
    }

    void v(Map<e, g> map) {
        d.a(f49749l, "rangeRegionState updated with %d regions", Integer.valueOf(map.size()));
        synchronized (this.f49754e) {
            this.f49754e.clear();
            this.f49754e.putAll(map);
        }
    }

    void w(List<org.altbeacon.beacon.c> list) {
        this.f49758i = list;
    }

    void x(Set<BeaconParser> set) {
        y(set, null);
    }

    void y(Set<BeaconParser> set, List<e> list) {
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
        List<ScanFilter> listC = new Mb.g().c(new ArrayList(set), list);
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.f49759j.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                d.f(f49749l, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                d.f(f49749l, "Failed to start background scan on Android O: BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner == null) {
                d.b(f49749l, "Failed to start background scan on Android O: scanner is null", new Object[0]);
                return;
            }
            int iStartScan = bluetoothLeScanner.startScan(listC, scanSettingsBuild, m());
            if (iStartScan == 0) {
                d.a(f49749l, "Started passive beacon scan", new Object[0]);
                return;
            }
            d.b(f49749l, "Failed to start background scan on Android O.  Code: " + iStartScan, new Object[0]);
        } catch (NullPointerException e10) {
            d.b(f49749l, "NullPointerException starting Android O background scanner", e10);
        } catch (SecurityException unused) {
            d.b(f49749l, "SecurityException making Android O background scanner", new Object[0]);
        } catch (RuntimeException e11) {
            d.b(f49749l, "Unexpected runtime exception starting Android O background scanner", e11);
        }
    }

    void z() {
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.f49759j.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                d.f(f49749l, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                d.f(f49749l, "BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(m());
            }
        } catch (NullPointerException e10) {
            d.b(f49749l, "NullPointerException stopping Android O background scanner", e10);
        } catch (SecurityException unused) {
            d.b(f49749l, "SecurityException stopping Android O background scanner", new Object[0]);
        } catch (RuntimeException e11) {
            d.b(f49749l, "Unexpected runtime exception stopping Android O background scanner", e11);
        }
    }

    /* JADX INFO: compiled from: ScanHelper.java */
    private class c extends AsyncTask<b, Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lb.b f49767a = Lb.b.a();

        c(Mb.f fVar) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(b... bVarArr) {
            b bVar = bVarArr[0];
            Iterator it = a.this.f49757h.iterator();
            org.altbeacon.beacon.c cVarG = null;
            while (it.hasNext() && (cVarG = ((BeaconParser) it.next()).g(bVar.f49764c, bVar.f49762a, bVar.f49763b, bVar.f49765d)) == null) {
            }
            if (cVarG != null) {
                if (d.e()) {
                    d.a(a.f49749l, "Beacon packet detected for: " + cVarG + " with rssi " + cVarG.A(), new Object[0]);
                }
                this.f49767a.c();
                if (a.this.f49752c != null && !a.this.f49752c.m() && !a.this.f49755f.b(bVar.f49763b.getAddress(), bVar.f49764c)) {
                    d.d(a.f49749l, "Non-distinct packets detected in a single scan.  Restarting scans unecessary.", new Object[0]);
                    a.this.f49752c.s(true);
                }
                a.this.o(cVarG);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r10) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onProgressUpdate(Void... voidArr) {
        }
    }
}
