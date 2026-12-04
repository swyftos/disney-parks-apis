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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
class a {
    private static final String l = "a";
    private ExecutorService a;
    private BeaconManager b;
    private Mb.b c;
    private f d;
    private Context j;
    private final Map<e, g> e = new HashMap();
    private Mb.e f = new Mb.e();
    private Lb.c g = new Lb.c();
    private Set<BeaconParser> h = new HashSet();
    private List<org.altbeacon.beacon.c> i = null;
    private final Mb.a k = new C0176a();

    /* JADX INFO: renamed from: org.altbeacon.beacon.service.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ScanHelper.java */
    class C0176a implements Mb.a {
        C0176a() {
        }

        @Override // Mb.a
        @TargetApi(11)
        public void a(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
            a.this.q(bluetoothDevice, i, bArr, j);
        }

        @Override // Mb.a
        @SuppressLint({"WrongThread"})
        public void b() {
            BeaconManager.w();
            if (d.e()) {
                d.a(a.l, "Beacon simulator not enabled", new Object[0]);
            }
            a.this.f.a();
            a.this.d.w();
            a.this.p();
        }
    }

    /* JADX INFO: compiled from: ScanHelper.java */
    private class b {
        final int a;
        BluetoothDevice b;
        byte[] c;
        long d;

        b(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
            this.b = bluetoothDevice;
            this.a = i;
            this.c = bArr;
            this.d = j;
        }
    }

    a(Context context) {
        d.a(l, "new ScanHelper", new Object[0]);
        this.j = context;
        this.b = BeaconManager.E(context);
    }

    private ExecutorService j() {
        if (this.a == null) {
            this.a = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1);
        }
        return this.a;
    }

    private List<e> n(org.altbeacon.beacon.c cVar, Collection<e> collection) {
        ArrayList arrayList = new ArrayList();
        for (e eVar : collection) {
            if (eVar != null) {
                if (eVar.f(cVar)) {
                    arrayList.add(eVar);
                } else {
                    d.a(l, "This region (%s) does not match beacon: %s", eVar, cVar);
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
            d.a(l, "beacon detected : %s", cVar.toString());
        }
        org.altbeacon.beacon.c cVarB = this.g.b(cVar);
        if (cVarB == null) {
            if (d.e()) {
                d.a(l, "not processing detections for GATT extra data beacon", new Object[0]);
                return;
            }
            return;
        }
        this.d.v(cVarB);
        d.a(l, "looking for ranging region matches for this beacon", new Object[0]);
        synchronized (this.e) {
            try {
                for (e eVar : n(cVarB, this.e.keySet())) {
                    d.a(l, "matches ranging region: %s", eVar);
                    g gVar = this.e.get(eVar);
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
        synchronized (this.e) {
            try {
                for (e eVar : this.e.keySet()) {
                    g gVar = this.e.get(eVar);
                    d.a(l, "Calling ranging callback", new Object[0]);
                    gVar.c().a(this.j, "rangingData", new i(gVar.b(), eVar).d());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void A() {
        ExecutorService executorService = this.a;
        if (executorService != null) {
            executorService.shutdown();
            try {
                if (!this.a.awaitTermination(10L, TimeUnit.MILLISECONDS)) {
                    d.b(l, "Can't stop beacon parsing thread.", new Object[0]);
                }
            } catch (InterruptedException unused) {
                d.b(l, "Interrupted waiting to stop beacon parsing thread.", new Object[0]);
            }
            this.a = null;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        A();
    }

    void h(boolean z, Pb.b bVar) {
        this.c = Mb.b.g(this.j, 1100L, 0L, z, this.k, bVar);
    }

    Mb.b i() {
        return this.c;
    }

    f k() {
        return this.d;
    }

    Map<e, g> l() {
        return this.e;
    }

    PendingIntent m() {
        Intent intent = new Intent(this.j, (Class<?>) StartupBroadcastReceiver.class);
        intent.putExtra("o-scan", true);
        return PendingIntent.getBroadcast(this.j, 0, intent, 201326592);
    }

    @TargetApi(11)
    void q(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
        this.b.I();
        try {
            new c(null).executeOnExecutor(j(), new b(bluetoothDevice, i, bArr, j));
        } catch (OutOfMemoryError unused) {
            d.f(l, "Ignoring scan result because we cannot start a thread to keep up.", new Object[0]);
        } catch (RejectedExecutionException unused2) {
            d.f(l, "Ignoring scan result because we cannot keep up.", new Object[0]);
        }
    }

    void r() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.b.v());
        boolean z = true;
        for (BeaconParser beaconParser : this.b.v()) {
            if (beaconParser.i().size() > 0) {
                hashSet.addAll(beaconParser.i());
                z = false;
            }
        }
        this.h = hashSet;
        this.g = new Lb.c(z);
    }

    void s(Set<BeaconParser> set) {
        this.h = set;
    }

    void t(Lb.c cVar) {
        this.g = cVar;
    }

    void u(f fVar) {
        this.d = fVar;
    }

    void v(Map<e, g> map) {
        d.a(l, "rangeRegionState updated with %d regions", Integer.valueOf(map.size()));
        synchronized (this.e) {
            this.e.clear();
            this.e.putAll(map);
        }
    }

    void w(List<org.altbeacon.beacon.c> list) {
        this.i = list;
    }

    void x(Set<BeaconParser> set) {
        y(set, null);
    }

    void y(Set<BeaconParser> set, List<e> list) {
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
        List<ScanFilter> listC = new Mb.g().c(new ArrayList(set), list);
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.j.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                d.f(l, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                d.f(l, "Failed to start background scan on Android O: BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner == null) {
                d.b(l, "Failed to start background scan on Android O: scanner is null", new Object[0]);
                return;
            }
            int iStartScan = bluetoothLeScanner.startScan(listC, scanSettingsBuild, m());
            if (iStartScan == 0) {
                d.a(l, "Started passive beacon scan", new Object[0]);
                return;
            }
            d.b(l, "Failed to start background scan on Android O.  Code: " + iStartScan, new Object[0]);
        } catch (NullPointerException e) {
            d.b(l, "NullPointerException starting Android O background scanner", e);
        } catch (SecurityException unused) {
            d.b(l, "SecurityException making Android O background scanner", new Object[0]);
        } catch (RuntimeException e2) {
            d.b(l, "Unexpected runtime exception starting Android O background scanner", e2);
        }
    }

    void z() {
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.j.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                d.f(l, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                d.f(l, "BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(m());
            }
        } catch (NullPointerException e) {
            d.b(l, "NullPointerException stopping Android O background scanner", e);
        } catch (SecurityException unused) {
            d.b(l, "SecurityException stopping Android O background scanner", new Object[0]);
        } catch (RuntimeException e2) {
            d.b(l, "Unexpected runtime exception stopping Android O background scanner", e2);
        }
    }

    /* JADX INFO: compiled from: ScanHelper.java */
    private class c extends AsyncTask<b, Void, Void> {
        final Lb.b a = Lb.b.a();

        c(Mb.f fVar) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(b... bVarArr) {
            b bVar = bVarArr[0];
            Iterator it = a.this.h.iterator();
            org.altbeacon.beacon.c cVarG = null;
            while (it.hasNext() && (cVarG = ((BeaconParser) it.next()).g(bVar.c, bVar.a, bVar.b, bVar.d)) == null) {
            }
            if (cVarG != null) {
                if (d.e()) {
                    d.a(a.l, "Beacon packet detected for: " + cVarG + " with rssi " + cVarG.B(), new Object[0]);
                }
                this.a.c();
                if (a.this.c != null && !a.this.c.m() && !a.this.f.b(bVar.b.getAddress(), bVar.c)) {
                    d.d(a.l, "Non-distinct packets detected in a single scan.  Restarting scans unecessary.", new Object[0]);
                    a.this.c.s(true);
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
        public void onPostExecute(Void r1) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onProgressUpdate(Void... voidArr) {
        }
    }
}
