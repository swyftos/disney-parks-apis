package org.altbeacon.beacon.service;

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
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.startup.StartupBroadcastReceiver;
import pn0.c;
import sn0.e;
import un0.f;
import un0.g;
import un0.n;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class BeaconService extends Service {
    private org.altbeacon.beacon.service.a b;
    private pn0.b c;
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
                StartRMData startRMDataA = StartRMData.a(message.getData());
                if (startRMDataA == null) {
                    if (message.what != 7) {
                        e.d("BeaconService", "Received unknown message from other process : " + message.what, new Object[0]);
                        return;
                    }
                    e.d("BeaconService", "Received settings update", new Object[0]);
                    n nVarC = n.c(message.getData());
                    if (nVarC != null) {
                        nVarC.a(beaconService);
                        return;
                    } else {
                        e.h("BeaconService", "Settings data missing", new Object[0]);
                        return;
                    }
                }
                int i = message.what;
                if (i == 2) {
                    e.d("BeaconService", "start ranging received", new Object[0]);
                    beaconService.h(startRMDataA.e(), new un0.a(startRMDataA.d()));
                    beaconService.e(startRMDataA.f(), startRMDataA.c(), startRMDataA.b());
                    return;
                }
                if (i == 3) {
                    e.d("BeaconService", "stop ranging received", new Object[0]);
                    beaconService.j(startRMDataA.e());
                    beaconService.e(startRMDataA.f(), startRMDataA.c(), startRMDataA.b());
                    return;
                }
                if (i == 4) {
                    e.d("BeaconService", "start monitoring received", new Object[0]);
                    beaconService.g(startRMDataA.e(), new un0.a(startRMDataA.d()));
                    beaconService.e(startRMDataA.f(), startRMDataA.c(), startRMDataA.b());
                } else if (i == 5) {
                    e.d("BeaconService", "stop monitoring received", new Object[0]);
                    beaconService.i(startRMDataA.e());
                    beaconService.e(startRMDataA.f(), startRMDataA.c(), startRMDataA.b());
                } else if (i != 6) {
                    super.handleMessage(message);
                } else {
                    e.d("BeaconService", "set scan intervals received", new Object[0]);
                    beaconService.e(startRMDataA.f(), startRMDataA.c(), startRMDataA.b());
                }
            }
        }
    }

    private void a() {
        if (this.c == null) {
            pn0.b bVarA = pn0.b.a(this);
            this.c = bVarA;
            bVarA.b();
        }
    }

    private String b(String str) {
        Bundle bundle;
        try {
            ServiceInfo serviceInfo = getPackageManager().getServiceInfo(new ComponentName(this, (Class<?>) BeaconService.class), 128);
            if (serviceInfo == null || (bundle = ((PackageItemInfo) serviceInfo).metaData) == null || bundle.get(str) == null) {
                return null;
            }
            return ((PackageItemInfo) serviceInfo).metaData.get(str).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private PendingIntent c() {
        return PendingIntent.getBroadcast(getApplicationContext(), 1, new Intent(getApplicationContext(), (Class<?>) StartupBroadcastReceiver.class), 1140850688);
    }

    private void f() {
        c cVarD = c.D(getApplicationContext());
        Notification notificationB = cVarD.B();
        int iC = cVarD.C();
        if (notificationB != null) {
            startForeground(iC, notificationB);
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

    public void g(Region region, un0.a aVar) {
        e.a("BeaconService", "startMonitoring called", new Object[0]);
        this.b.k().c(region, aVar);
        e.a("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.b.k().l()));
        if (this.b.i() != null) {
            this.b.i().w();
        }
    }

    public void h(Region region, un0.a aVar) {
        synchronized (this.b.l()) {
            try {
                if (this.b.l().containsKey(region)) {
                    e.d("BeaconService", "Already ranging that region -- will replace existing region.", new Object[0]);
                    this.b.l().remove(region);
                }
                this.b.l().put(region, new g(aVar));
                e.a("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.b.l().size()));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.b.i() != null) {
            this.b.i().w();
        }
    }

    public void i(Region region) {
        e.a("BeaconService", "stopMonitoring called", new Object[0]);
        this.b.k().o(region);
        e.a("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.b.k().l()));
        if (this.b.k().l() == 0 && this.b.l().size() == 0 && this.b.i() != null) {
            this.b.i().y();
        }
    }

    public void j(Region region) {
        int size;
        synchronized (this.b.l()) {
            this.b.l().remove(region);
            size = this.b.l().size();
            e.a("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.b.l().size()));
        }
        if (size == 0 && this.b.k().l() == 0 && this.b.i() != null) {
            this.b.i().y();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        e.d("BeaconService", "binding", new Object[0]);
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
        this.b.u(f.e(this));
        this.b.v(new HashMap());
        this.b.s(new HashSet());
        this.b.t(new un0.c());
        c cVarD = c.D(getApplicationContext());
        cVarD.k0(true);
        if (cVarD.V()) {
            e.d("BeaconService", "beaconService version %s is starting up on the main process", "2.19.5");
            a();
        } else {
            e.d("BeaconService", "beaconService version %s is starting up on a separate process", "2.19.5");
            yn0.c cVar = new yn0.c(this);
            e.d("BeaconService", "beaconService PID is " + cVar.b() + " with process name " + cVar.c(), new Object[0]);
        }
        String strB = b("longScanForcingEnabled");
        if (strB != null && strB.equals("true")) {
            e.d("BeaconService", "longScanForcingEnabled to keep scans going on Android N for > 30 minutes", new Object[0]);
            if (this.b.i() != null) {
                this.b.i().t(true);
            }
        }
        this.b.r();
        Beacon.w(new rn0.e(this, c.y()));
        try {
            this.b.w((List) Class.forName("org.altbeacon.beacon.SimulatedScanData").getField("beacons").get(null));
        } catch (ClassNotFoundException unused) {
            e.a("BeaconService", "No org.altbeacon.beacon.SimulatedScanData class exists.", new Object[0]);
        } catch (Exception e) {
            e.c(e, "BeaconService", "Cannot get simulated Scan data.  Make sure your org.altbeacon.beacon.SimulatedScanData class defines a field with the signature 'public static List<Beacon> beacons'", new Object[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        e.b("BeaconService", "onDestroy()", new Object[0]);
        pn0.b bVar = this.c;
        if (bVar != null) {
            bVar.c();
        }
        e.d("BeaconService", "onDestroy called.  stopping scanning", new Object[0]);
        this.a.removeCallbacksAndMessages(null);
        if (this.b.i() != null) {
            this.b.i().y();
            this.b.i().i();
        }
        this.b.k().u();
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
        e.d("BeaconService", str, new Object[0]);
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        e.a("BeaconService", "task removed", new Object[0]);
        String str = Build.VERSION.RELEASE;
        if (str.contains("4.4.1") || str.contains("4.4.2") || str.contains("4.4.3")) {
            ((AlarmManager) getApplicationContext().getSystemService("alarm")).set(0, System.currentTimeMillis() + 1000, c());
            e.a("BeaconService", "Setting a wakeup alarm to go off due to Android 4.4.2 service restarting bug.", new Object[0]);
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        e.d("BeaconService", "unbinding so destroying self", new Object[0]);
        stopForeground(true);
        stopSelf();
        return false;
    }
}
