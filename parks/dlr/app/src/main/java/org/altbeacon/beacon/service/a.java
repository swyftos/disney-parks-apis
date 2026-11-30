package org.altbeacon.beacon.service;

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
import com.disney.wdpro.eservices_ui.key.mvp.model.ResortKeyModel;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.startup.StartupBroadcastReceiver;
import un0.f;
import un0.g;
import un0.i;
import un0.o;
import vn0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
class a {
    private static final String l = "a";
    private ExecutorService a;
    private pn0.c b;
    private vn0.b c;
    private f d;
    private Context j;
    private final Map<Region, g> e = new HashMap();
    private e f = new e();
    private un0.c g = new un0.c();
    private Set<org.altbeacon.beacon.b> h = new HashSet();
    private List<Beacon> i = null;
    private final vn0.a k = new C0006a();

    /* JADX INFO: renamed from: org.altbeacon.beacon.service.a$a, reason: collision with other inner class name */
    class C0006a implements vn0.a {
        C0006a() {
        }

        @Override // vn0.a
        @SuppressLint({"WrongThread"})
        public void a() {
            pn0.c.v();
            if (sn0.e.e()) {
                sn0.e.a(a.l, "Beacon simulator not enabled", new Object[0]);
            }
            a.this.f.a();
            a.this.d.y();
            a.this.p();
        }

        @Override // vn0.a
        @TargetApi(ResortKeyModel.STATE_OPT_IN)
        public void b(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
            a.this.q(bluetoothDevice, i, bArr, j);
        }
    }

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

    private class c implements Runnable {
        un0.b a = un0.b.a();
        b b;

        c(vn0.f fVar, b bVar) {
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (sn0.e.e()) {
                sn0.e.a(a.l, "Processing packet", new Object[0]);
            }
            if (a.this.h.size() > 0) {
                sn0.e.a(a.l, "Decoding beacon. First parser layout: " + ((org.altbeacon.beacon.b) a.this.h.iterator().next()).n(), new Object[0]);
            } else {
                sn0.e.h(a.l, "API No beacon parsers registered when decoding beacon", new Object[0]);
            }
            Beacon beaconG = null;
            for (org.altbeacon.beacon.b bVar : a.this.h) {
                b bVar2 = this.b;
                beaconG = bVar.g(bVar2.c, bVar2.a, bVar2.b, bVar2.d);
                if (beaconG != null) {
                    break;
                }
            }
            if (beaconG != null) {
                if (sn0.e.e()) {
                    sn0.e.a(a.l, "Beacon packet detected for: " + beaconG + " with rssi " + beaconG.p(), new Object[0]);
                }
                this.a.c();
                if (a.this.c != null && !a.this.c.m() && !a.this.f.b(this.b.b.getAddress(), this.b.c)) {
                    sn0.e.d(a.l, "Non-distinct packets detected in a single scan.  Restarting scans unecessary.", new Object[0]);
                    a.this.c.s(true);
                }
                a.this.o(beaconG);
            }
        }
    }

    a(Context context) {
        sn0.e.a(l, "new ScanHelper", new Object[0]);
        this.j = context;
        this.b = pn0.c.D(context);
    }

    private ExecutorService j() {
        ExecutorService executorService = this.a;
        if (executorService != null && executorService.isShutdown()) {
            sn0.e.h(l, "ThreadPoolExecutor unexpectedly shut down", new Object[0]);
        }
        if (this.a == null) {
            sn0.e.a(l, "ThreadPoolExecutor created", new Object[0]);
            this.a = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1);
        }
        return this.a;
    }

    private List<Region> n(Beacon beacon, Collection<Region> collection) {
        ArrayList arrayList = new ArrayList();
        for (Region region : collection) {
            if (region != null) {
                if (region.g(beacon)) {
                    arrayList.add(region);
                } else {
                    sn0.e.a(l, "This region (%s) does not match beacon: %s", region, beacon);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(Beacon beacon) {
        if (o.c().d()) {
            o.c().e(beacon);
        }
        if (sn0.e.e()) {
            sn0.e.a(l, "beacon detected : %s", beacon.toString());
        }
        Beacon beaconB = this.g.b(beacon);
        if (beaconB == null) {
            if (sn0.e.e()) {
                sn0.e.a(l, "not processing detections for GATT extra data beacon", new Object[0]);
                return;
            }
            return;
        }
        this.d.x(beaconB);
        sn0.e.a(l, "looking for ranging region matches for this beacon", new Object[0]);
        synchronized (this.e) {
            try {
                for (Region region : n(beaconB, this.e.keySet())) {
                    sn0.e.a(l, "matches ranging region: %s", region);
                    g gVar = this.e.get(region);
                    if (gVar != null) {
                        gVar.a(beaconB);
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
                for (Region region : this.e.keySet()) {
                    g gVar = this.e.get(region);
                    sn0.e.a(l, "Calling ranging callback", new Object[0]);
                    gVar.c().a(this.j, "rangingData", new i(gVar.b(), region).d());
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
                    sn0.e.b(l, "Can't stop beacon parsing thread.", new Object[0]);
                }
            } catch (InterruptedException unused) {
                sn0.e.b(l, "Interrupted waiting to stop beacon parsing thread.", new Object[0]);
            }
            this.a = null;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        A();
    }

    void h(boolean z, zn0.b bVar) {
        this.c = vn0.b.g(this.j, 1100L, 0L, z, this.k, bVar);
    }

    vn0.b i() {
        return this.c;
    }

    f k() {
        return this.d;
    }

    Map<Region, g> l() {
        return this.e;
    }

    @SuppressLint({"WrongConstant"})
    PendingIntent m() {
        Intent intent = new Intent(this.j, (Class<?>) StartupBroadcastReceiver.class);
        intent.putExtra("o-scan", true);
        return PendingIntent.getBroadcast(this.j, 0, intent, 167772160);
    }

    @TargetApi(ResortKeyModel.STATE_OPT_IN)
    void q(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
        this.b.H();
        try {
            j().execute(new c(null, new b(bluetoothDevice, i, bArr, j)));
        } catch (OutOfMemoryError unused) {
            sn0.e.h(l, "Ignoring scan result because we cannot start a thread to keep up.", new Object[0]);
        } catch (RejectedExecutionException unused2) {
            sn0.e.h(l, "Ignoring scan result because we cannot keep up.", new Object[0]);
        }
    }

    void r() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.b.u());
        boolean z = true;
        for (org.altbeacon.beacon.b bVar : this.b.u()) {
            if (bVar.j().size() > 0) {
                hashSet.addAll(bVar.j());
                z = false;
            }
        }
        this.h = hashSet;
        this.g = new un0.c(z);
    }

    void s(Set<org.altbeacon.beacon.b> set) {
        String str = l;
        LogInstrumentation.d(str, "BeaconParsers set to  count: " + set.size());
        if (set.size() > 0) {
            LogInstrumentation.d(str, "First parser layout: " + set.iterator().next().n());
        }
        this.h = set;
    }

    void t(un0.c cVar) {
        this.g = cVar;
    }

    void u(f fVar) {
        this.d = fVar;
    }

    void v(Map<Region, g> map) {
        sn0.e.a(l, "rangeRegionState updated with %d regions", Integer.valueOf(map.size()));
        synchronized (this.e) {
            this.e.clear();
            this.e.putAll(map);
        }
    }

    void w(List<Beacon> list) {
        this.i = list;
    }

    void x(Set<org.altbeacon.beacon.b> set) {
        y(set, null);
    }

    void y(Set<org.altbeacon.beacon.b> set, List<Region> list) {
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
        List<ScanFilter> listC = new vn0.g().c(new ArrayList(set), list);
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.j.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                sn0.e.h(l, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                sn0.e.h(l, "Failed to start background scan on Android O: BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner == null) {
                sn0.e.b(l, "Failed to start background scan on Android O: scanner is null", new Object[0]);
                return;
            }
            int iStartScan = bluetoothLeScanner.startScan(listC, scanSettingsBuild, m());
            if (iStartScan == 0) {
                sn0.e.a(l, "Started passive beacon scan", new Object[0]);
                return;
            }
            sn0.e.b(l, "Failed to start background scan on Android O.  Code: " + iStartScan, new Object[0]);
        } catch (NullPointerException e) {
            sn0.e.b(l, "NullPointerException starting Android O background scanner", e);
        } catch (SecurityException unused) {
            sn0.e.b(l, "SecurityException making Android O background scanner", new Object[0]);
        } catch (RuntimeException e2) {
            sn0.e.b(l, "Unexpected runtime exception starting Android O background scanner", e2);
        }
    }

    void z() {
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.j.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                sn0.e.h(l, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                sn0.e.h(l, "BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(m());
            }
        } catch (NullPointerException e) {
            sn0.e.b(l, "NullPointerException stopping Android O background scanner", e);
        } catch (SecurityException unused) {
            sn0.e.b(l, "SecurityException stopping Android O background scanner", new Object[0]);
        } catch (RuntimeException e2) {
            sn0.e.b(l, "Unexpected runtime exception stopping Android O background scanner", e2);
        }
    }
}
