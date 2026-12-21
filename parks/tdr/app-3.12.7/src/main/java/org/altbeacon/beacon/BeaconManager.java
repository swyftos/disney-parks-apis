package org.altbeacon.beacon;

import Gb.f;
import Gb.g;
import Lb.j;
import Lb.l;
import Lb.n;
import Lb.o;
import android.annotation.TargetApi;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.altbeacon.beacon.service.BeaconService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class BeaconManager {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static boolean f49634A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static boolean f49635B = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static long f49637D = 10000;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected static String f49638E = "https://s3.amazonaws.com/android-beacon-library/android-distance.json";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected static volatile BeaconManager f49640z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f49641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Gb.d, c> f49642b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Messenger f49643c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set<f> f49644d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected f f49645e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final Set<Gb.e> f49646f = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<e> f49647g = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set<e> f49648h = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set<e> f49649i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<BeaconParser> f49650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f49651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f49652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f49653m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f49654n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Boolean f49655o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f49656p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Notification f49657q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f49658r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f49659s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f49660t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f49661u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f49662v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HashMap<e, g> f49663w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Gb.a f49664x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Kb.a f49665y;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Object f49636C = new Object();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    protected static Class f49639F = l.class;

    public class ServiceNotDeclaredException extends RuntimeException {
        public ServiceNotDeclaredException() {
            super("The BeaconService is not properly declared in AndroidManifest.xml.  If using Eclipse, please verify that your project.properties has manifestmerger.enabled=true");
        }
    }

    class a implements Gb.a {
        a() {
        }

        @Override // Gb.d
        public void a(ServiceConnection serviceConnection) {
            BeaconManager.this.f49641a.unbindService(serviceConnection);
        }

        @Override // Gb.d
        public void b() {
            if (!BeaconManager.this.T()) {
                Jb.d.f("BeaconManager", "Method invocation will be ignored -- no BLE.", new Object[0]);
                return;
            }
            synchronized (BeaconManager.this.f49648h) {
                Iterator it = BeaconManager.this.f49648h.iterator();
                while (it.hasNext()) {
                    try {
                        BeaconManager.this.i0((e) it.next());
                    } catch (RemoteException e10) {
                        Jb.d.b("BeaconManager", "Failed to start ranging", e10);
                    }
                }
                BeaconManager.this.f49648h.clear();
            }
            synchronized (BeaconManager.this.f49649i) {
                Iterator it2 = BeaconManager.this.f49649i.iterator();
                while (it2.hasNext()) {
                    try {
                        BeaconManager.this.g0((e) it2.next());
                    } catch (RemoteException e11) {
                        Jb.d.b("BeaconManager", "Failed to start monitoring", e11);
                    }
                }
                BeaconManager.this.f49649i.clear();
            }
        }

        @Override // Gb.d
        public Context c() {
            return BeaconManager.this.f49641a;
        }

        @Override // Gb.d
        public boolean d(Intent intent, ServiceConnection serviceConnection, int i10) {
            return BeaconManager.this.f49641a.bindService(intent, serviceConnection, i10);
        }
    }

    private class b implements ServiceConnection {
        /* synthetic */ b(BeaconManager beaconManager, a aVar) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Jb.d.a("BeaconManager", "we have a connection to the service now", new Object[0]);
            if (BeaconManager.this.f49655o == null) {
                BeaconManager.this.f49655o = Boolean.FALSE;
            }
            BeaconManager.this.f49643c = new Messenger(iBinder);
            BeaconManager.this.k();
            synchronized (BeaconManager.this.f49642b) {
                try {
                    for (Map.Entry entry : BeaconManager.this.f49642b.entrySet()) {
                        if (!((c) entry.getValue()).f49669a) {
                            ((Gb.d) entry.getKey()).b();
                            ((c) entry.getValue()).f49669a = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Jb.d.b("BeaconManager", "onServiceDisconnected", new Object[0]);
            BeaconManager.this.f49643c = null;
        }

        private b() {
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f49669a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f49670b;

        public c() {
            this.f49670b = new b(BeaconManager.this, null);
        }
    }

    protected BeaconManager(Context context) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f49650j = copyOnWriteArrayList;
        this.f49651k = true;
        this.f49652l = false;
        this.f49653m = true;
        this.f49654n = false;
        this.f49655o = null;
        this.f49656p = false;
        this.f49657q = null;
        this.f49658r = -1;
        this.f49659s = 1100L;
        this.f49660t = 0L;
        this.f49661u = 10000L;
        this.f49662v = 300000L;
        this.f49663w = new HashMap<>();
        this.f49664x = null;
        this.f49665y = null;
        this.f49641a = context.getApplicationContext();
        p();
        if (!f49635B) {
            o0();
        }
        copyOnWriteArrayList.add(new org.altbeacon.beacon.b());
        f0();
    }

    public static BeaconManager E(Context context) {
        BeaconManager beaconManager;
        BeaconManager beaconManager2 = f49640z;
        if (beaconManager2 != null) {
            return beaconManager2;
        }
        synchronized (f49636C) {
            try {
                beaconManager = f49640z;
                if (beaconManager == null) {
                    beaconManager = new BeaconManager(context);
                    f49640z = beaconManager;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return beaconManager;
    }

    public static long L() {
        return f49637D;
    }

    public static Class N() {
        return f49639F;
    }

    private long O() {
        return this.f49652l ? this.f49661u : this.f49659s;
    }

    public static boolean Q() {
        return f49634A;
    }

    private boolean S() {
        if (this.f49641a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            return true;
        }
        Jb.d.f("BeaconManager", "This device does not support bluetooth LE.", new Object[0]);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean T() {
        w();
        return S();
    }

    public static void a0(boolean z10) {
        f49634A = z10;
        BeaconManager beaconManager = f49640z;
        if (beaconManager != null) {
            beaconManager.k();
        }
    }

    public static void d0(long j10) {
        f49637D = j10;
        BeaconManager beaconManager = f49640z;
        if (beaconManager != null) {
            beaconManager.k();
        }
    }

    private void f0() {
        this.f49656p = true;
    }

    @TargetApi(18)
    private void j(int i10, e eVar) throws RemoteException {
        if (!R()) {
            Jb.d.f("BeaconManager", "The BeaconManager is not bound to the service.  Call beaconManager.bind(BeaconConsumer consumer) and wait for a callback to onBeaconServiceConnect()", new Object[0]);
            return;
        }
        if (this.f49656p) {
            org.altbeacon.beacon.service.b.g().a(this.f49641a, this);
            return;
        }
        Message messageObtain = Message.obtain(null, i10, 0, 0);
        if (i10 == 6) {
            messageObtain.setData(new o(O(), x(), this.f49652l).h());
        } else if (i10 == 7) {
            messageObtain.setData(new n().b(this.f49641a).d());
        } else {
            messageObtain.setData(new o(eVar, o(), O(), x(), this.f49652l).h());
        }
        this.f49643c.send(messageObtain);
    }

    private synchronized void l() {
        try {
            if (this.f49664x == null) {
                this.f49664x = new a();
            }
            n(this.f49664x);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void m() {
        Gb.a aVar;
        if (G().size() == 0 && J().size() == 0 && (aVar = this.f49664x) != null) {
            m0(aVar);
            this.f49664x = null;
            this.f49648h.clear();
            this.f49649i.clear();
        }
    }

    private String o() {
        String packageName = this.f49641a.getPackageName();
        Jb.d.a("BeaconManager", "callback packageName: %s", packageName);
        return packageName;
    }

    private void o0() {
        List<ResolveInfo> listQueryIntentServices = this.f49641a.getPackageManager().queryIntentServices(new Intent(this.f49641a, (Class<?>) BeaconService.class), 65536);
        if (listQueryIntentServices != null && listQueryIntentServices.isEmpty()) {
            throw new ServiceNotDeclaredException();
        }
    }

    private boolean q() {
        if (!X() || U()) {
            return false;
        }
        Jb.d.f("BeaconManager", "Ranging/Monitoring may not be controlled from a separate BeaconScanner process.  To remove this warning, please wrap this call in: if (beaconManager.isMainProcess())", new Object[0]);
        return true;
    }

    private void r() {
        if (this.f49665y == null) {
            this.f49665y = new Kb.a(this.f49641a);
        }
    }

    public static Nb.a w() {
        return null;
    }

    private long x() {
        return this.f49652l ? this.f49662v : this.f49660t;
    }

    public static String z() {
        return f49638E;
    }

    public long A() {
        return this.f49660t;
    }

    public long B() {
        return this.f49659s;
    }

    public Notification C() {
        return this.f49657q;
    }

    public int D() {
        return this.f49658r;
    }

    public Lb.d F() {
        return null;
    }

    public Collection<e> G() {
        return Lb.f.d(this.f49641a).i();
    }

    public Set<Gb.e> H() {
        return Collections.unmodifiableSet(this.f49646f);
    }

    public Mb.f I() {
        return null;
    }

    public Collection<e> J() {
        return Collections.unmodifiableSet(this.f49647g);
    }

    public Set<f> K() {
        return Collections.unmodifiableSet(this.f49644d);
    }

    public g M(e eVar) {
        g gVar = this.f49663w.get(eVar);
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g();
        this.f49663w.put(eVar, gVar2);
        return gVar2;
    }

    public boolean P() {
        return this.f49656p;
    }

    public boolean R() {
        boolean z10;
        synchronized (this.f49642b) {
            try {
                z10 = !this.f49642b.isEmpty() && (this.f49656p || this.f49643c != null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public boolean U() {
        return this.f49654n;
    }

    public boolean V() {
        return this.f49651k;
    }

    public boolean W(e eVar) {
        return this.f49663w.get(eVar) != null;
    }

    public boolean X() {
        Boolean bool = this.f49655o;
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    public void Y() {
        this.f49644d.clear();
    }

    public void Z(e eVar) {
        if (q()) {
            return;
        }
        j jVarR = Lb.f.d(this.f49641a).r(eVar);
        int i10 = (jVarR == null || !jVarR.b()) ? 0 : 1;
        Iterator<Gb.e> it = this.f49646f.iterator();
        while (it.hasNext()) {
            it.next().c(i10, eVar);
        }
    }

    @Deprecated
    public void b0(boolean z10) {
        c0(z10);
    }

    public void c0(boolean z10) {
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        this.f49653m = false;
        if (z10 != this.f49652l) {
            if (!z10) {
                F();
            }
            this.f49652l = z10;
            try {
                n0();
            } catch (RemoteException unused) {
                Jb.d.b("BeaconManager", "Cannot contact service to set scan periods", new Object[0]);
            }
        }
    }

    public void e0(boolean z10) {
        this.f49655o = Boolean.valueOf(z10);
    }

    @TargetApi(18)
    @Deprecated
    public void g0(e eVar) throws RemoteException {
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        if (q()) {
            return;
        }
        if (!X()) {
            Lb.f.d(this.f49641a).c(eVar, new Lb.a(o()));
        }
        j(4, eVar);
        if (X()) {
            Lb.f.d(this.f49641a).a(eVar);
        }
        Z(eVar);
    }

    @TargetApi(18)
    public void h0(e eVar) {
        Jb.d.a("BeaconManager", "startRanging", new Object[0]);
        r();
        if (R()) {
            try {
                i0(eVar);
                return;
            } catch (RemoteException e10) {
                Jb.d.b("BeaconManager", "Failed to start ranging", e10);
                return;
            }
        }
        synchronized (this.f49648h) {
            this.f49648h.remove(eVar);
            this.f49648h.add(eVar);
        }
        l();
    }

    public void i(f fVar) {
        if (fVar != null) {
            this.f49644d.add(fVar);
        }
    }

    @TargetApi(18)
    @Deprecated
    public void i0(e eVar) throws RemoteException {
        Jb.d.a("BeaconManager", "startRangingBeaconsInRegion", new Object[0]);
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
        } else {
            if (q()) {
                return;
            }
            this.f49647g.remove(eVar);
            this.f49647g.add(eVar);
            j(2, eVar);
        }
    }

    @TargetApi(18)
    public void j0(e eVar) {
        Jb.d.a("BeaconManager", "stopRangingBeacons", new Object[0]);
        r();
        if (R()) {
            try {
                k0(eVar);
            } catch (RemoteException e10) {
                Jb.d.b("BeaconManager", "Cannot stop ranging", e10);
            }
        } else {
            synchronized (this.f49649i) {
                this.f49648h.remove(eVar);
            }
        }
        m();
    }

    public void k() {
        if (q()) {
            return;
        }
        if (!R()) {
            Jb.d.a("BeaconManager", "Not synchronizing settings to service, as it has not started up yet", new Object[0]);
        } else if (!X()) {
            Jb.d.a("BeaconManager", "Not synchronizing settings to service, as it is in the same process", new Object[0]);
        } else {
            Jb.d.a("BeaconManager", "Synchronizing settings to service", new Object[0]);
            l0();
        }
    }

    @TargetApi(18)
    @Deprecated
    public void k0(e eVar) throws RemoteException {
        Jb.d.a("BeaconManager", "stopRangingBeaconsInRegion", new Object[0]);
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
        } else {
            if (q()) {
                return;
            }
            this.f49647g.remove(eVar);
            j(3, eVar);
        }
    }

    protected void l0() {
        if (this.f49656p) {
            org.altbeacon.beacon.service.b.g().a(this.f49641a, this);
            return;
        }
        try {
            j(7, null);
        } catch (RemoteException e10) {
            Jb.d.b("BeaconManager", "Failed to sync settings to service", e10);
        }
    }

    public void m0(Gb.d dVar) {
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        synchronized (this.f49642b) {
            try {
                if (this.f49642b.containsKey(dVar)) {
                    Jb.d.a("BeaconManager", "Unbinding", new Object[0]);
                    if (this.f49656p) {
                        Jb.d.a("BeaconManager", "Not unbinding from scanning service as we are using scan jobs.", new Object[0]);
                    } else {
                        dVar.a(this.f49642b.get(dVar).f49670b);
                    }
                    Jb.d.a("BeaconManager", "Before unbind, consumer count is " + this.f49642b.size(), new Object[0]);
                    this.f49642b.remove(dVar);
                    Jb.d.a("BeaconManager", "After unbind, consumer count is " + this.f49642b.size(), new Object[0]);
                    if (this.f49642b.size() == 0) {
                        this.f49643c = null;
                        if (this.f49656p) {
                            Jb.d.d("BeaconManager", "Cancelling scheduled jobs after unbind of last consumer.", new Object[0]);
                            org.altbeacon.beacon.service.b.g().c(this.f49641a);
                        }
                    }
                } else {
                    Jb.d.a("BeaconManager", "This consumer is not bound to: %s", dVar);
                    Jb.d.a("BeaconManager", "Bound consumers: ", new Object[0]);
                    Iterator<Map.Entry<Gb.d, c>> it = this.f49642b.entrySet().iterator();
                    while (it.hasNext()) {
                        Jb.d.a("BeaconManager", String.valueOf(it.next().getValue()), new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(Gb.d dVar) {
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        synchronized (this.f49642b) {
            try {
                c cVar = new c();
                if (this.f49642b.putIfAbsent(dVar, cVar) != null) {
                    Jb.d.a("BeaconManager", "This consumer is already bound", new Object[0]);
                } else {
                    Jb.d.a("BeaconManager", "This consumer is not bound.  Binding now: %s", dVar);
                    if (this.f49656p) {
                        Jb.d.a("BeaconManager", "Not starting beacon scanning service. Using scheduled jobs", new Object[0]);
                        dVar.b();
                    } else {
                        Jb.d.a("BeaconManager", "Binding to service", new Object[0]);
                        Intent intent = new Intent(dVar.c(), (Class<?>) BeaconService.class);
                        if (C() != null) {
                            if (R()) {
                                Jb.d.d("BeaconManager", "Not starting foreground beacon scanning service.  A consumer is already bound, so it should be started", new Object[0]);
                            } else {
                                Jb.d.d("BeaconManager", "Starting foreground beacon scanning service.", new Object[0]);
                                this.f49641a.startForegroundService(intent);
                            }
                        }
                        dVar.d(intent, cVar.f49670b, 1);
                    }
                    Jb.d.a("BeaconManager", "consumer count is now: %s", Integer.valueOf(this.f49642b.size()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @TargetApi(18)
    public void n0() throws RemoteException {
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        if (q()) {
            return;
        }
        Jb.d.a("BeaconManager", "updating background flag to %s", Boolean.valueOf(this.f49652l));
        Jb.d.a("BeaconManager", "updating scan period to %s, %s", Long.valueOf(O()), Long.valueOf(x()));
        if (R()) {
            j(6, null);
        }
    }

    protected void p() {
        Ob.a aVar = new Ob.a(this.f49641a);
        String strC = aVar.c();
        String strA = aVar.a();
        int iB = aVar.b();
        this.f49654n = aVar.d();
        Jb.d.d("BeaconManager", "BeaconManager started up on pid " + iB + " named '" + strC + "' for application package '" + strA + "'.  isMainProcess=" + this.f49654n, new Object[0]);
    }

    public long s() {
        return this.f49662v;
    }

    public boolean t() {
        return this.f49652l;
    }

    public long u() {
        return this.f49661u;
    }

    public List<BeaconParser> v() {
        return this.f49650j;
    }

    protected f y() {
        return this.f49645e;
    }
}
