package org.altbeacon.beacon.service;

import Jb.d;
import Lb.c;
import Lb.f;
import Lb.g;
import Lb.n;
import Lb.o;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.e;
import org.altbeacon.beacon.startup.StartupBroadcastReceiver;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class BeaconService extends Service {
    private org.altbeacon.beacon.service.a b;
    private Gb.b c;
    private final Handler a = new Handler();
    final Messenger d = new Messenger(new a(this));

    static class a extends Handler {
        private final WeakReference<BeaconService> a;

        a(BeaconService beaconService) {
            super(Looper.getMainLooper());
            this.a = new WeakReference<>(beaconService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BeaconService beaconService = this.a.get();
            if (beaconService != null) {
                o oVarA = o.a(message.getData());
                if (oVarA == null) {
                    if (message.what != 7) {
                        d.d("BeaconService", "Received unknown message from other process : " + message.what, new Object[0]);
                        return;
                    }
                    d.d("BeaconService", "Received settings update from other process", new Object[0]);
                    n nVarC = n.c(message.getData());
                    if (nVarC != null) {
                        nVarC.a(beaconService);
                        return;
                    } else {
                        d.f("BeaconService", "Settings data missing", new Object[0]);
                        return;
                    }
                }
                int i = message.what;
                if (i == 2) {
                    d.d("BeaconService", "start ranging received", new Object[0]);
                    beaconService.h(oVarA.e(), new Lb.a(oVarA.d()));
                    beaconService.e(oVarA.f(), oVarA.c(), oVarA.b());
                    return;
                }
                if (i == 3) {
                    d.d("BeaconService", "stop ranging received", new Object[0]);
                    beaconService.j(oVarA.e());
                    beaconService.e(oVarA.f(), oVarA.c(), oVarA.b());
                    return;
                }
                if (i == 4) {
                    d.d("BeaconService", "start monitoring received", new Object[0]);
                    beaconService.g(oVarA.e(), new Lb.a(oVarA.d()));
                    beaconService.e(oVarA.f(), oVarA.c(), oVarA.b());
                } else if (i == 5) {
                    d.d("BeaconService", "stop monitoring received", new Object[0]);
                    beaconService.i(oVarA.e());
                    beaconService.e(oVarA.f(), oVarA.c(), oVarA.b());
                } else if (i != 6) {
                    super.handleMessage(message);
                } else {
                    d.d("BeaconService", "set scan intervals received", new Object[0]);
                    beaconService.e(oVarA.f(), oVarA.c(), oVarA.b());
                }
            }
        }
    }

    private void a() {
        if (this.c == null) {
            Gb.b bVarA = Gb.b.a(this);
            this.c = bVarA;
            bVarA.b();
        }
    }

    private String b(String str) {
        Bundle bundle;
        try {
            ServiceInfo serviceInfo = getPackageManager().getServiceInfo(new ComponentName(this, (Class<?>) BeaconService.class), 128);
            if (serviceInfo == null || (bundle = ((PackageItemInfo) serviceInfo).metaData) == null) {
                return null;
            }
            return bundle.get(str).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private PendingIntent c() {
        return PendingIntent.getBroadcast(getApplicationContext(), 1, new Intent(getApplicationContext(), (Class<?>) StartupBroadcastReceiver.class), 1140850688);
    }

    private void f() {
        BeaconManager beaconManagerE = BeaconManager.E(getApplicationContext());
        Notification notificationC = beaconManagerE.C();
        int iD = beaconManagerE.D();
        if (notificationC != null) {
            startForeground(iD, notificationC);
        }
    }

    public void d() {
        this.b.r();
    }

    public void e(long j, long j2, boolean z) {
        if (this.b.i() != null) {
            this.b.i().u(j, j2, z);
        }
    }

    public void g(e eVar, Lb.a aVar) {
        d.a("BeaconService", "startMonitoring called", new Object[0]);
        this.b.k().c(eVar, aVar);
        d.a("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.b.k().j()));
        if (this.b.i() != null) {
            this.b.i().w();
        }
    }

    public void h(e eVar, Lb.a aVar) {
        synchronized (this.b.l()) {
            try {
                if (this.b.l().containsKey(eVar)) {
                    d.d("BeaconService", "Already ranging that region -- will replace existing region.", new Object[0]);
                    this.b.l().remove(eVar);
                }
                this.b.l().put(eVar, new g(aVar));
                d.a("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.b.l().size()));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.b.i() != null) {
            this.b.i().w();
        }
    }

    public void i(e eVar) {
        d.a("BeaconService", "stopMonitoring called", new Object[0]);
        this.b.k().m(eVar);
        d.a("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.b.k().j()));
        if (this.b.k().j() == 0 && this.b.l().size() == 0 && this.b.i() != null) {
            this.b.i().y();
        }
    }

    public void j(e eVar) {
        int size;
        synchronized (this.b.l()) {
            this.b.l().remove(eVar);
            size = this.b.l().size();
            d.a("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.b.l().size()));
        }
        if (size == 0 && this.b.k().j() == 0 && this.b.i() != null) {
            this.b.i().y();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        d.d("BeaconService", "binding", new Object[0]);
        return this.d.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        f();
        org.altbeacon.beacon.service.a aVar = new org.altbeacon.beacon.service.a(this);
        this.b = aVar;
        if (aVar.i() == null) {
            this.b.h(false, null);
        }
        this.b.u(f.d(this));
        this.b.v(new HashMap());
        this.b.s(new HashSet());
        this.b.t(new c());
        BeaconManager beaconManagerE = BeaconManager.E(getApplicationContext());
        beaconManagerE.e0(true);
        if (beaconManagerE.U()) {
            d.d("BeaconService", "beaconService version %s is starting up on the main process", "2.19");
            a();
        } else {
            d.d("BeaconService", "beaconService version %s is starting up on a separate process", "2.19");
            Ob.a aVar2 = new Ob.a(this);
            d.d("BeaconService", "beaconService PID is " + aVar2.b() + " with process name " + aVar2.c(), new Object[0]);
        }
        String strB = b("longScanForcingEnabled");
        if (strB != null && strB.equals("true")) {
            d.d("BeaconService", "longScanForcingEnabled to keep scans going on Android N for > 30 minutes", new Object[0]);
            if (this.b.i() != null) {
                this.b.i().t(true);
            }
        }
        this.b.r();
        org.altbeacon.beacon.c.M(new Ib.e(this, BeaconManager.z()));
        try {
            this.b.w((List) Class.forName("org.altbeacon.beacon.SimulatedScanData").getField("beacons").get(null));
        } catch (ClassNotFoundException unused) {
            d.a("BeaconService", "No org.altbeacon.beacon.SimulatedScanData class exists.", new Object[0]);
        } catch (Exception e) {
            d.c(e, "BeaconService", "Cannot get simulated Scan data.  Make sure your org.altbeacon.beacon.SimulatedScanData class defines a field with the signature 'public static List<Beacon> beacons'", new Object[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        d.b("BeaconService", "onDestroy()", new Object[0]);
        Gb.b bVar = this.c;
        if (bVar != null) {
            bVar.c();
        }
        d.d("BeaconService", "onDestroy called.  stopping scanning", new Object[0]);
        this.a.removeCallbacksAndMessages(null);
        if (this.b.i() != null) {
            this.b.i().y();
            this.b.i().i();
        }
        this.b.k().s();
        this.b.A();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String str;
        if (intent == null) {
            str = "starting with null intent";
        } else {
            str = "starting with intent " + intent.toString();
        }
        d.d("BeaconService", str, new Object[0]);
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        d.a("BeaconService", "task removed", new Object[0]);
        String str = Build.VERSION.RELEASE;
        if (str.contains("4.4.1") || str.contains("4.4.2") || str.contains("4.4.3")) {
            ((AlarmManager) getApplicationContext().getSystemService("alarm")).set(0, System.currentTimeMillis() + 1000, c());
            d.a("BeaconService", "Setting a wakeup alarm to go off due to Android 4.4.2 service restarting bug.", new Object[0]);
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d.d("BeaconService", "unbinding so destroying self", new Object[0]);
        stopForeground(true);
        stopSelf();
        return false;
    }
}
