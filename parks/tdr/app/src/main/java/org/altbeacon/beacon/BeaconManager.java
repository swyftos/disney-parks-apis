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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class BeaconManager {
    private static boolean A = false;
    private static boolean B = false;
    private static long D = 10000;
    protected static String E = "https://s3.amazonaws.com/android-beacon-library/android-distance.json";
    protected static volatile BeaconManager z;
    private final Context a;
    private final ConcurrentMap<Gb.d, c> b = new ConcurrentHashMap();
    private Messenger c = null;
    protected final Set<f> d = new CopyOnWriteArraySet();
    protected f e = null;
    protected final Set<Gb.e> f = new CopyOnWriteArraySet();
    private final Set<e> g = new CopyOnWriteArraySet();
    private final Set<e> h = new HashSet();
    private final Set<e> i = new HashSet();
    private final List<BeaconParser> j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private Boolean o;
    private boolean p;
    private Notification q;
    private int r;
    private long s;
    private long t;
    private long u;
    private long v;
    private HashMap<e, g> w;
    private Gb.a x;
    Kb.a y;
    private static final Object C = new Object();
    protected static Class F = l.class;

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
            BeaconManager.this.a.unbindService(serviceConnection);
        }

        @Override // Gb.d
        public void b() {
            if (!BeaconManager.this.T()) {
                Jb.d.f("BeaconManager", "Method invocation will be ignored -- no BLE.", new Object[0]);
                return;
            }
            synchronized (BeaconManager.this.h) {
                Iterator it = BeaconManager.this.h.iterator();
                while (it.hasNext()) {
                    try {
                        BeaconManager.this.i0((e) it.next());
                    } catch (RemoteException e) {
                        Jb.d.b("BeaconManager", "Failed to start ranging", e);
                    }
                }
                BeaconManager.this.h.clear();
            }
            synchronized (BeaconManager.this.i) {
                Iterator it2 = BeaconManager.this.i.iterator();
                while (it2.hasNext()) {
                    try {
                        BeaconManager.this.g0((e) it2.next());
                    } catch (RemoteException e2) {
                        Jb.d.b("BeaconManager", "Failed to start monitoring", e2);
                    }
                }
                BeaconManager.this.i.clear();
            }
        }

        @Override // Gb.d
        public Context c() {
            return BeaconManager.this.a;
        }

        @Override // Gb.d
        public boolean d(Intent intent, ServiceConnection serviceConnection, int i) {
            return BeaconManager.this.a.bindService(intent, serviceConnection, i);
        }
    }

    private class b implements ServiceConnection {
        /* synthetic */ b(BeaconManager beaconManager, a aVar) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Jb.d.a("BeaconManager", "we have a connection to the service now", new Object[0]);
            if (BeaconManager.this.o == null) {
                BeaconManager.this.o = Boolean.FALSE;
            }
            BeaconManager.this.c = new Messenger(iBinder);
            BeaconManager.this.k();
            synchronized (BeaconManager.this.b) {
                try {
                    for (Map.Entry entry : BeaconManager.this.b.entrySet()) {
                        if (!((c) entry.getValue()).a) {
                            ((Gb.d) entry.getKey()).b();
                            ((c) entry.getValue()).a = true;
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
            BeaconManager.this.c = null;
        }

        private b() {
        }
    }

    private class c {
        public boolean a = false;
        public b b;

        public c() {
            this.b = new b(BeaconManager.this, null);
        }
    }

    protected BeaconManager(Context context) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.j = copyOnWriteArrayList;
        this.k = true;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = null;
        this.p = false;
        this.q = null;
        this.r = -1;
        this.s = 1100L;
        this.t = 0L;
        this.u = 10000L;
        this.v = 300000L;
        this.w = new HashMap<>();
        this.x = null;
        this.y = null;
        this.a = context.getApplicationContext();
        p();
        if (!B) {
            o0();
        }
        copyOnWriteArrayList.add(new org.altbeacon.beacon.b());
        f0();
    }

    public static BeaconManager E(Context context) {
        BeaconManager beaconManager;
        BeaconManager beaconManager2 = z;
        if (beaconManager2 != null) {
            return beaconManager2;
        }
        synchronized (C) {
            try {
                beaconManager = z;
                if (beaconManager == null) {
                    beaconManager = new BeaconManager(context);
                    z = beaconManager;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return beaconManager;
    }

    public static long L() {
        return D;
    }

    public static Class N() {
        return F;
    }

    private long O() {
        return this.l ? this.u : this.s;
    }

    public static boolean Q() {
        return A;
    }

    private boolean S() {
        if (this.a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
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

    public static void a0(boolean z2) {
        A = z2;
        BeaconManager beaconManager = z;
        if (beaconManager != null) {
            beaconManager.k();
        }
    }

    public static void d0(long j) {
        D = j;
        BeaconManager beaconManager = z;
        if (beaconManager != null) {
            beaconManager.k();
        }
    }

    private void f0() {
        this.p = true;
    }

    @TargetApi(18)
    private void j(int i, e eVar) throws RemoteException {
        if (!R()) {
            Jb.d.f("BeaconManager", "The BeaconManager is not bound to the service.  Call beaconManager.bind(BeaconConsumer consumer) and wait for a callback to onBeaconServiceConnect()", new Object[0]);
            return;
        }
        if (this.p) {
            org.altbeacon.beacon.service.b.g().a(this.a, this);
            return;
        }
        Message messageObtain = Message.obtain(null, i, 0, 0);
        if (i == 6) {
            messageObtain.setData(new o(O(), x(), this.l).h());
        } else if (i == 7) {
            messageObtain.setData(new n().b(this.a).d());
        } else {
            messageObtain.setData(new o(eVar, o(), O(), x(), this.l).h());
        }
        this.c.send(messageObtain);
    }

    private synchronized void l() {
        try {
            if (this.x == null) {
                this.x = new a();
            }
            n(this.x);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void m() {
        Gb.a aVar;
        if (G().size() == 0 && J().size() == 0 && (aVar = this.x) != null) {
            m0(aVar);
            this.x = null;
            this.h.clear();
            this.i.clear();
        }
    }

    private String o() {
        String packageName = this.a.getPackageName();
        Jb.d.a("BeaconManager", "callback packageName: %s", packageName);
        return packageName;
    }

    private void o0() {
        List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent(this.a, (Class<?>) BeaconService.class), 65536);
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
        if (this.y == null) {
            this.y = new Kb.a(this.a);
        }
    }

    public static Nb.a w() {
        return null;
    }

    private long x() {
        return this.l ? this.v : this.t;
    }

    public static String z() {
        return E;
    }

    public long A() {
        return this.t;
    }

    public long B() {
        return this.s;
    }

    public Notification C() {
        return this.q;
    }

    public int D() {
        return this.r;
    }

    public Lb.d F() {
        return null;
    }

    public Collection<e> G() {
        return Lb.f.d(this.a).i();
    }

    public Set<Gb.e> H() {
        return Collections.unmodifiableSet(this.f);
    }

    public Mb.f I() {
        return null;
    }

    public Collection<e> J() {
        return Collections.unmodifiableSet(this.g);
    }

    public Set<f> K() {
        return Collections.unmodifiableSet(this.d);
    }

    public g M(e eVar) {
        g gVar = this.w.get(eVar);
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g();
        this.w.put(eVar, gVar2);
        return gVar2;
    }

    public boolean P() {
        return this.p;
    }

    public boolean R() {
        boolean z2;
        synchronized (this.b) {
            try {
                z2 = !this.b.isEmpty() && (this.p || this.c != null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public boolean U() {
        return this.n;
    }

    public boolean V() {
        return this.k;
    }

    public boolean W(e eVar) {
        return this.w.get(eVar) != null;
    }

    public boolean X() {
        Boolean bool = this.o;
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    public void Y() {
        this.d.clear();
    }

    public void Z(e eVar) {
        if (q()) {
            return;
        }
        j jVarR = Lb.f.d(this.a).r(eVar);
        int i = (jVarR == null || !jVarR.b()) ? 0 : 1;
        Iterator<Gb.e> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().c(i, eVar);
        }
    }

    @Deprecated
    public void b0(boolean z2) {
        c0(z2);
    }

    public void c0(boolean z2) {
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        this.m = false;
        if (z2 != this.l) {
            if (!z2) {
                F();
            }
            this.l = z2;
            try {
                n0();
            } catch (RemoteException unused) {
                Jb.d.b("BeaconManager", "Cannot contact service to set scan periods", new Object[0]);
            }
        }
    }

    public void e0(boolean z2) {
        this.o = Boolean.valueOf(z2);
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
            Lb.f.d(this.a).c(eVar, new Lb.a(o()));
        }
        j(4, eVar);
        if (X()) {
            Lb.f.d(this.a).a(eVar);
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
            } catch (RemoteException e) {
                Jb.d.b("BeaconManager", "Failed to start ranging", e);
                return;
            }
        }
        synchronized (this.h) {
            this.h.remove(eVar);
            this.h.add(eVar);
        }
        l();
    }

    public void i(f fVar) {
        if (fVar != null) {
            this.d.add(fVar);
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
            this.g.remove(eVar);
            this.g.add(eVar);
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
            } catch (RemoteException e) {
                Jb.d.b("BeaconManager", "Cannot stop ranging", e);
            }
        } else {
            synchronized (this.i) {
                this.h.remove(eVar);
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
            this.g.remove(eVar);
            j(3, eVar);
        }
    }

    protected void l0() {
        if (this.p) {
            org.altbeacon.beacon.service.b.g().a(this.a, this);
            return;
        }
        try {
            j(7, null);
        } catch (RemoteException e) {
            Jb.d.b("BeaconManager", "Failed to sync settings to service", e);
        }
    }

    public void m0(Gb.d dVar) {
        if (!T()) {
            Jb.d.f("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        synchronized (this.b) {
            try {
                if (this.b.containsKey(dVar)) {
                    Jb.d.a("BeaconManager", "Unbinding", new Object[0]);
                    if (this.p) {
                        Jb.d.a("BeaconManager", "Not unbinding from scanning service as we are using scan jobs.", new Object[0]);
                    } else {
                        dVar.a(this.b.get(dVar).b);
                    }
                    Jb.d.a("BeaconManager", "Before unbind, consumer count is " + this.b.size(), new Object[0]);
                    this.b.remove(dVar);
                    Jb.d.a("BeaconManager", "After unbind, consumer count is " + this.b.size(), new Object[0]);
                    if (this.b.size() == 0) {
                        this.c = null;
                        if (this.p) {
                            Jb.d.d("BeaconManager", "Cancelling scheduled jobs after unbind of last consumer.", new Object[0]);
                            org.altbeacon.beacon.service.b.g().c(this.a);
                        }
                    }
                } else {
                    Jb.d.a("BeaconManager", "This consumer is not bound to: %s", dVar);
                    Jb.d.a("BeaconManager", "Bound consumers: ", new Object[0]);
                    Iterator<Map.Entry<Gb.d, c>> it = this.b.entrySet().iterator();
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
        synchronized (this.b) {
            try {
                c cVar = new c();
                if (this.b.putIfAbsent(dVar, cVar) != null) {
                    Jb.d.a("BeaconManager", "This consumer is already bound", new Object[0]);
                } else {
                    Jb.d.a("BeaconManager", "This consumer is not bound.  Binding now: %s", dVar);
                    if (this.p) {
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
                                this.a.startForegroundService(intent);
                            }
                        }
                        dVar.d(intent, cVar.b, 1);
                    }
                    Jb.d.a("BeaconManager", "consumer count is now: %s", Integer.valueOf(this.b.size()));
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
        Jb.d.a("BeaconManager", "updating background flag to %s", Boolean.valueOf(this.l));
        Jb.d.a("BeaconManager", "updating scan period to %s, %s", Long.valueOf(O()), Long.valueOf(x()));
        if (R()) {
            j(6, null);
        }
    }

    protected void p() {
        Ob.a aVar = new Ob.a(this.a);
        String strC = aVar.c();
        String strA = aVar.a();
        int iB = aVar.b();
        this.n = aVar.d();
        Jb.d.d("BeaconManager", "BeaconManager started up on pid " + iB + " named '" + strC + "' for application package '" + strA + "'.  isMainProcess=" + this.n, new Object[0]);
    }

    public long s() {
        return this.v;
    }

    public boolean t() {
        return this.l;
    }

    public long u() {
        return this.u;
    }

    public List<BeaconParser> v() {
        return this.j;
    }

    protected f y() {
        return this.e;
    }
}
