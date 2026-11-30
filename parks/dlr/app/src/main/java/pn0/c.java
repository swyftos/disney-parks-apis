package pn0;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.ServiceStartNotAllowedException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.ArrayList;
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
import java.util.concurrent.CopyOnWriteArraySet;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.service.BeaconService;
import org.altbeacon.beacon.service.StartRMData;
import un0.l;
import un0.n;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class c {
    protected static volatile c C = null;
    private static boolean D = false;
    private static boolean E = false;
    private static long G = 10000;
    protected static String H = "https://s3.amazonaws.com/android-beacon-library/android-distance.json";
    private final Context a;
    private final List<org.altbeacon.beacon.b> j;
    private static final Object F = new Object();
    protected static Class I = l.class;
    private final ConcurrentMap<g, d> b = new ConcurrentHashMap();
    private Messenger c = null;
    protected final Set<i> d = new CopyOnWriteArraySet();
    protected i e = null;
    protected final Set<h> f = new CopyOnWriteArraySet();
    private final Set<Region> g = new CopyOnWriteArraySet();
    private final Set<Region> h = new HashSet();
    private final Set<Region> i = new HashSet();
    private boolean k = true;
    private boolean l = false;
    private boolean m = true;
    private boolean n = false;
    private Boolean o = null;
    private boolean p = false;
    private boolean q = false;
    private Notification r = null;
    private int s = -1;
    private Handler t = new Handler(Looper.getMainLooper());
    private boolean u = false;
    private long v = 1100;
    private long w = 0;
    private long x = 10000;
    private long y = 300000;
    private HashMap<Region, j> z = new HashMap<>();
    private pn0.a A = null;
    tn0.b B = null;

    class a implements yn0.b {
        a() {
        }

        @Override // yn0.b
        public void a() {
            sn0.e.a("BeaconManager", "API Beacon parsers changed", new Object[0]);
            c.this.j();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.u = false;
            try {
                sn0.e.a("BeaconManager", "API Performing settings sync to running service.", new Object[0]);
                c.this.i(7, null);
            } catch (RemoteException e) {
                sn0.e.b("BeaconManager", "Failed to sync settings to service", e);
            }
        }
    }

    /* JADX INFO: renamed from: pn0.c$c, reason: collision with other inner class name */
    private class ServiceConnectionC0007c implements ServiceConnection {
        /* synthetic */ ServiceConnectionC0007c(c cVar, a aVar) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            sn0.e.a("BeaconManager", "we have a connection to the service now", new Object[0]);
            if (c.this.o == null) {
                c.this.o = Boolean.FALSE;
            }
            c.this.c = new Messenger(iBinder);
            c.this.j();
            synchronized (c.this.b) {
                try {
                    for (Map.Entry entry : c.this.b.entrySet()) {
                        if (!((d) entry.getValue()).a) {
                            ((g) entry.getKey()).b();
                            ((d) entry.getValue()).a = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            sn0.e.b("BeaconManager", "onServiceDisconnected", new Object[0]);
            c.this.c = null;
        }

        private ServiceConnectionC0007c() {
        }
    }

    private class d {
        public boolean a = false;
        public ServiceConnectionC0007c b;

        public d() {
            this.b = new ServiceConnectionC0007c(c.this, null);
        }
    }

    public class e extends RuntimeException {
        public e() {
            super("The BeaconService is not properly declared in AndroidManifest.xml.  If using Eclipse, please verify that your project.properties has manifestmerger.enabled=true");
        }
    }

    protected c(Context context) {
        this.a = context.getApplicationContext();
        o();
        if (!E) {
            u0();
        }
        yn0.a aVar = new yn0.a();
        aVar.e(new a());
        this.j = aVar;
        aVar.add(new org.altbeacon.beacon.a());
        l0();
    }

    public static c D(Context context) {
        c cVar;
        c cVar2 = C;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (F) {
            try {
                cVar = C;
                if (cVar == null) {
                    cVar = new c(context);
                    C = cVar;
                    sn0.e.a("BeaconManager", "API BeaconManager constructed ", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public static long K() {
        return G;
    }

    public static Class M() {
        return I;
    }

    private long N() {
        return this.l ? this.x : this.v;
    }

    public static boolean Q() {
        return D;
    }

    private boolean T() {
        if (this.a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            return true;
        }
        sn0.e.h("BeaconManager", "This device does not support bluetooth LE.", new Object[0]);
        return false;
    }

    private boolean U() {
        v();
        return T();
    }

    public static void b0(boolean z) {
        sn0.e.a("BeaconManager", "API setAndroidLScanningDisabled " + z, new Object[0]);
        D = z;
        c cVar = C;
        if (cVar != null) {
            cVar.j();
        }
    }

    public static void g0(boolean z) {
        if (z) {
            sn0.e.f(sn0.g.c());
            sn0.e.g(true);
        } else {
            sn0.e.f(sn0.g.a());
            sn0.e.g(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(18)
    public void i(int i, Region region) throws RemoteException {
        if (!R()) {
            sn0.e.h("BeaconManager", "The BeaconManager is not bound to the service.  Call beaconManager.bind(BeaconConsumer consumer) and wait for a callback to onBeaconServiceConnect()", new Object[0]);
            return;
        }
        if (this.p || this.q) {
            org.altbeacon.beacon.service.b.g().a(this.a, this);
            return;
        }
        Message messageObtain = Message.obtain(null, i, 0, 0);
        if (i == 6) {
            messageObtain.setData(new StartRMData(N(), w(), this.l).g());
        } else if (i == 7) {
            messageObtain.setData(new n().b(this.a).d());
        } else {
            messageObtain.setData(new StartRMData(region, n(), N(), w(), this.l).g());
        }
        this.c.send(messageObtain);
    }

    public static void j0(long j) {
        sn0.e.a("BeaconManager", "API setRegionExitPeriod " + j, new Object[0]);
        G = j;
        c cVar = C;
        if (cVar != null) {
            cVar.j();
        }
    }

    private void k() {
        pn0.a aVar;
        if (F().size() == 0 && I().size() == 0 && (aVar = this.A) != null) {
            s0(aVar);
            this.A = null;
            this.h.clear();
            this.i.clear();
        }
    }

    private void l0() {
        this.p = true;
    }

    private String n() {
        String packageName = this.a.getPackageName();
        sn0.e.a("BeaconManager", "callback packageName: %s", packageName);
        return packageName;
    }

    private boolean p() {
        if (!Y() || V()) {
            return false;
        }
        sn0.e.h("BeaconManager", "Ranging/Monitoring may not be controlled from a separate BeaconScanner process.  To remove this warning, please wrap this call in: if (beaconManager.isMainProcess())", new Object[0]);
        return true;
    }

    private void u0() {
        List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent(this.a, (Class<?>) BeaconService.class), 65536);
        if (listQueryIntentServices != null && listQueryIntentServices.isEmpty()) {
            throw new e();
        }
    }

    public static wn0.a v() {
        return null;
    }

    private long w() {
        return this.l ? this.y : this.w;
    }

    public static String y() {
        return H;
    }

    public long A() {
        return this.v;
    }

    public Notification B() {
        return this.r;
    }

    public int C() {
        return this.s;
    }

    public un0.d E() {
        return null;
    }

    public Collection<Region> F() {
        return un0.f.e(this.a).d();
    }

    public Set<h> G() {
        return Collections.unmodifiableSet(this.f);
    }

    public vn0.f H() {
        return null;
    }

    public Collection<Region> I() {
        return Collections.unmodifiableSet(this.g);
    }

    public Set<i> J() {
        return Collections.unmodifiableSet(this.d);
    }

    public j L(Region region) {
        j jVar = this.z.get(region);
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j();
        this.z.put(region, jVar2);
        return jVar2;
    }

    public boolean O() {
        return this.p;
    }

    public void P() {
        boolean z;
        if (!this.q) {
            z = false;
        } else if (R()) {
            z = true;
        } else {
            this.q = false;
            z = false;
        }
        if (z) {
            sn0.e.d("BeaconManager", "unbinding all consumers for stategy failover", new Object[0]);
            ArrayList arrayList = new ArrayList(this.b.keySet());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                s0((g) it.next());
            }
            sn0.e.d("BeaconManager", "binding all consumers for strategy failover", new Object[0]);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                m((g) it2.next());
            }
            sn0.e.d("BeaconManager", "Done with failover", new Object[0]);
        }
    }

    public boolean R() {
        boolean z;
        synchronized (this.b) {
            try {
                z = !this.b.isEmpty() && (this.p || this.q || this.c != null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean S() {
        return this.m;
    }

    public boolean V() {
        return this.n;
    }

    public boolean W() {
        return this.k;
    }

    public boolean X(Region region) {
        return this.z.get(region) != null;
    }

    public boolean Y() {
        Boolean bool = this.o;
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    public void Z(Region region) {
        if (p()) {
            return;
        }
        un0.j jVarT = un0.f.e(this.a).t(region);
        int i = (jVarT == null || !jVarT.c()) ? 0 : 1;
        Iterator<h> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().didDetermineStateForRegion(i, region);
        }
    }

    public void a0() {
        if (q()) {
            P();
        }
    }

    public void c0(long j) {
        sn0.e.a("BeaconManager", "API setBackgroundBetweenScanPeriod " + j, new Object[0]);
        this.y = j;
        if (j < 900000) {
            sn0.e.h("BeaconManager", "Setting a short backgroundBetweenScanPeriod has no effect on Android 8+, which is limited to scanning every ~15 minutes", new Object[0]);
        }
    }

    @Deprecated
    public void d0(boolean z) {
        sn0.e.a("BeaconManager", "API setBackgroundMode " + z, new Object[0]);
        e0(z);
    }

    public void e0(boolean z) {
        sn0.e.a("BeaconManager", "API setBackgroundModeIternal " + z, new Object[0]);
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        this.m = false;
        if (z != this.l) {
            if (!z) {
                E();
            }
            this.l = z;
            try {
                t0();
            } catch (RemoteException unused) {
                sn0.e.b("BeaconManager", "Cannot contact service to set scan periods", new Object[0]);
            }
        }
    }

    public void f0(long j) {
        sn0.e.a("BeaconManager", "API setBackgroundScanPeriod " + j, new Object[0]);
        this.x = j;
    }

    public void g(h hVar) {
        sn0.e.a("BeaconManager", "API addMonitorNotifier " + hVar, new Object[0]);
        if (p() || hVar == null) {
            return;
        }
        this.f.add(hVar);
    }

    public void h(i iVar) {
        sn0.e.a("BeaconManager", "API addRangeNotifier " + iVar, new Object[0]);
        if (iVar != null) {
            this.d.add(iVar);
        }
    }

    public void h0(long j) {
        sn0.e.a("BeaconManager", "API setForegroundBetweenScanPeriod " + j, new Object[0]);
        this.w = j;
    }

    public void i0(long j) {
        sn0.e.a("BeaconManager", "API setForegroundScanPeriod " + j, new Object[0]);
        this.v = j;
    }

    public void j() {
        sn0.e.a("BeaconManager", "API applySettings", new Object[0]);
        if (p()) {
            return;
        }
        if (R()) {
            q0();
        } else {
            sn0.e.a("BeaconManager", "Not synchronizing settings to service, as it has not started up yet", new Object[0]);
        }
    }

    public void k0(boolean z) {
        sn0.e.a("BeaconManager", "API setScannerInSameProcess " + z, new Object[0]);
        this.o = Boolean.valueOf(z);
    }

    @Deprecated
    public void l(pn0.a aVar) {
        sn0.e.a("BeaconManager", "API bind", new Object[0]);
        m(aVar);
    }

    public void m(g gVar) {
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        synchronized (this.b) {
            try {
                d dVar = new d();
                d dVarPutIfAbsent = this.b.putIfAbsent(gVar, dVar);
                boolean z = this.q;
                if (z || dVarPutIfAbsent == null) {
                    if (z) {
                        sn0.e.a("BeaconManager", "Need to rebind for switch to foreground service", gVar);
                        this.q = false;
                    } else {
                        sn0.e.a("BeaconManager", "This consumer is not bound.  Binding now: %s", gVar);
                    }
                    if (this.p) {
                        sn0.e.a("BeaconManager", "Not starting beacon scanning service. Using scheduled jobs", new Object[0]);
                        gVar.b();
                    } else {
                        sn0.e.a("BeaconManager", "Binding to service", new Object[0]);
                        Intent intent = new Intent(gVar.getApplicationContext(), (Class<?>) BeaconService.class);
                        if (B() != null) {
                            if (!R() || this.q) {
                                sn0.e.d("BeaconManager", "Attempting to starting foreground beacon scanning service.", new Object[0]);
                                try {
                                    this.a.startForegroundService(intent);
                                    if (this.q) {
                                        sn0.e.d("BeaconManager", "Successfully switched to foreground service from fallback", new Object[0]);
                                        this.q = false;
                                        org.altbeacon.beacon.service.b.g().c(this.a);
                                    } else {
                                        sn0.e.d("BeaconManager", "successfully started foreground beacon scanning service.", new Object[0]);
                                    }
                                } catch (ServiceStartNotAllowedException unused) {
                                    sn0.e.h("BeaconManager", "Foreground service blocked by ServiceStartNotAllowedException.  Falling back to job scheduler", new Object[0]);
                                    this.q = true;
                                    q0();
                                    return;
                                }
                            } else {
                                sn0.e.d("BeaconManager", "Not starting foreground beacon scanning service.  A consumer is already bound, so it should be started", new Object[0]);
                            }
                        }
                        gVar.c(intent, dVar.b, 1);
                    }
                    sn0.e.a("BeaconManager", "consumer count is now: %s", Integer.valueOf(this.b.size()));
                } else {
                    sn0.e.a("BeaconManager", "This consumer is already bound", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @TargetApi(18)
    @Deprecated
    public void m0(Region region) throws RemoteException {
        sn0.e.a("BeaconManager", "API startMonitoringBeaconsInRegion " + region, new Object[0]);
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        if (p()) {
            return;
        }
        if (!Y()) {
            un0.f.e(this.a).c(region, new un0.a(n()));
        }
        i(4, region);
        if (Y()) {
            un0.f.e(this.a).a(region);
        }
        Z(region);
    }

    @TargetApi(18)
    @Deprecated
    public void n0(Region region) throws RemoteException {
        sn0.e.a("BeaconManager", "API startRangingBeaconsInRegion " + region, new Object[0]);
        sn0.e.a("BeaconManager", "startRangingBeaconsInRegion", new Object[0]);
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
        } else {
            if (p()) {
                return;
            }
            this.g.remove(region);
            this.g.add(region);
            i(2, region);
        }
    }

    protected void o() {
        yn0.c cVar = new yn0.c(this.a);
        String strC = cVar.c();
        String strA = cVar.a();
        int iB = cVar.b();
        this.n = cVar.d();
        sn0.e.d("BeaconManager", "BeaconManager started up on pid " + iB + " named '" + strC + "' for application package '" + strA + "'.  isMainProcess=" + this.n, new Object[0]);
    }

    @TargetApi(18)
    @Deprecated
    public void o0(Region region) throws RemoteException {
        sn0.e.a("BeaconManager", "API stopMonitoringBeaconsInRegion " + region, new Object[0]);
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        if (p()) {
            return;
        }
        if (!Y()) {
            un0.f.e(this.a).o(region);
        }
        i(5, region);
        if (Y()) {
            un0.f.e(this.a).n(region);
        }
        k();
    }

    @TargetApi(18)
    @Deprecated
    public void p0(Region region) throws RemoteException {
        sn0.e.a("BeaconManager", "API stopRangingBeacons " + region, new Object[0]);
        sn0.e.a("BeaconManager", "stopRangingBeaconsInRegion", new Object[0]);
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
        } else {
            if (p()) {
                return;
            }
            this.g.remove(region);
            i(3, region);
        }
    }

    public boolean q() {
        return this.q;
    }

    protected synchronized void q0() {
        if (!this.p && !this.q) {
            if (!R()) {
                sn0.e.a("BeaconManager", "No settings sync to running service -- service not bound", new Object[0]);
                return;
            }
            if (this.u) {
                sn0.e.a("BeaconManager", "Already scheduled settings sync to running service.", new Object[0]);
            } else {
                this.u = true;
                sn0.e.a("BeaconManager", "API Scheduling settings sync to running service.", new Object[0]);
                this.t.postDelayed(new b(), 100L);
            }
            return;
        }
        org.altbeacon.beacon.service.b.g().a(this.a, this);
    }

    public long r() {
        return this.y;
    }

    @Deprecated
    public void r0(pn0.a aVar) {
        sn0.e.a("BeaconManager", "API unbind", new Object[0]);
        s0(aVar);
    }

    public boolean s() {
        return this.l;
    }

    public void s0(g gVar) {
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        synchronized (this.b) {
            try {
                if (this.b.containsKey(gVar)) {
                    sn0.e.a("BeaconManager", "Unbinding", new Object[0]);
                    if (this.p || this.q) {
                        sn0.e.a("BeaconManager", "Not unbinding from scanning service as we are using scan jobs.", new Object[0]);
                    } else {
                        gVar.a(this.b.get(gVar).b);
                    }
                    sn0.e.a("BeaconManager", "Before unbind, consumer count is " + this.b.size(), new Object[0]);
                    this.b.remove(gVar);
                    sn0.e.a("BeaconManager", "After unbind, consumer count is " + this.b.size(), new Object[0]);
                    if (this.b.size() == 0) {
                        this.c = null;
                        if (this.p || this.q) {
                            sn0.e.d("BeaconManager", "Cancelling scheduled jobs after unbind of last consumer.", new Object[0]);
                            org.altbeacon.beacon.service.b.g().c(this.a);
                        }
                    }
                } else {
                    sn0.e.a("BeaconManager", "This consumer is not bound to: %s", gVar);
                    sn0.e.a("BeaconManager", "Bound consumers: ", new Object[0]);
                    Iterator<Map.Entry<g, d>> it = this.b.entrySet().iterator();
                    while (it.hasNext()) {
                        sn0.e.a("BeaconManager", String.valueOf(it.next().getValue()), new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long t() {
        return this.x;
    }

    @TargetApi(18)
    public void t0() throws RemoteException {
        sn0.e.a("BeaconManager", "API updateScanPeriods", new Object[0]);
        if (!U()) {
            sn0.e.h("BeaconManager", "Method invocation will be ignored.", new Object[0]);
            return;
        }
        if (p()) {
            return;
        }
        sn0.e.a("BeaconManager", "updating background flag to %s", Boolean.valueOf(this.l));
        sn0.e.a("BeaconManager", "updating scan periods to %s, %s", Long.valueOf(N()), Long.valueOf(w()));
        if (R()) {
            i(6, null);
        }
    }

    public List<org.altbeacon.beacon.b> u() {
        return this.j;
    }

    protected i x() {
        return this.e;
    }

    public long z() {
        return this.w;
    }
}
