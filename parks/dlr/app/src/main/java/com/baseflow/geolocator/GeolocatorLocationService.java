package com.baseflow.geolocator;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.PowerManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.EventChannel;
import xe.o;
import xe.q;
import xe.r;
import xe.w;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class GeolocatorLocationService extends Service {
    private o i;
    private final String a = "GeolocatorLocationService:Wakelock";
    private final String b = "GeolocatorLocationService:WifiLock";
    private final a c = new a(this);
    private boolean d = false;
    private int e = 0;
    private int f = 0;
    private Activity g = null;
    private xe.k h = null;
    private PowerManager.WakeLock j = null;
    private WifiManager.WifiLock k = null;
    private xe.b l = null;

    class a extends Binder {
        private final GeolocatorLocationService a;

        a(GeolocatorLocationService geolocatorLocationService) {
            this.a = geolocatorLocationService;
        }

        public GeolocatorLocationService a() {
            return this.a;
        }
    }

    private int i() {
        return 4;
    }

    @SuppressLint({"WakelockTimeout"})
    private void j(xe.d dVar) {
        WifiManager wifiManager;
        PowerManager powerManager;
        k();
        if (dVar.f() && (powerManager = (PowerManager) getApplicationContext().getSystemService("power")) != null) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
            this.j = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            this.j.acquire();
        }
        if (!dVar.g() || (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) == null) {
            return;
        }
        WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(i(), "GeolocatorLocationService:WifiLock");
        this.k = wifiLockCreateWifiLock;
        wifiLockCreateWifiLock.setReferenceCounted(false);
        this.k.acquire();
    }

    private void k() {
        PowerManager.WakeLock wakeLock = this.j;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.j.release();
            this.j = null;
        }
        WifiManager.WifiLock wifiLock = this.k;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.k.release();
        this.k = null;
    }

    public boolean c(boolean z) {
        if (z) {
            return this.f == 1;
        }
        return this.e == 0;
    }

    public void d(xe.d dVar) {
        xe.b bVar = this.l;
        if (bVar != null) {
            bVar.f(dVar, this.d);
            j(dVar);
        }
    }

    public void e() {
        if (this.d) {
            LogInstrumentation.d("FlutterGeolocator", "Stop service in foreground.");
            stopForeground(1);
            k();
            this.d = false;
            this.l = null;
        }
    }

    public void f(xe.d dVar) {
        if (this.l != null) {
            LogInstrumentation.d("FlutterGeolocator", "Service already in foreground mode.");
            d(dVar);
        } else {
            LogInstrumentation.d("FlutterGeolocator", "Start service in foreground mode.");
            xe.b bVar = new xe.b(getApplicationContext(), "geolocator_channel_01", 75415, dVar);
            this.l = bVar;
            bVar.d(dVar.b());
            startForeground(75415, this.l.a());
            this.d = true;
        }
        j(dVar);
    }

    public void g() {
        this.e++;
        LogInstrumentation.d("FlutterGeolocator", "Flutter engine connected. Connected engine count " + this.e);
    }

    public void h() {
        this.e--;
        LogInstrumentation.d("FlutterGeolocator", "Flutter engine disconnected. Connected engine count " + this.e);
    }

    public void l(Activity activity) {
        this.g = activity;
    }

    public void m(xe.k kVar) {
        this.h = kVar;
    }

    public void n(boolean z, r rVar, final EventChannel.EventSink eventSink) {
        this.f++;
        xe.k kVar = this.h;
        if (kVar != null) {
            o oVarA = kVar.a(getApplicationContext(), Boolean.TRUE.equals(Boolean.valueOf(z)), rVar);
            this.i = oVarA;
            this.h.f(oVarA, this.g, new w() { // from class: ve.a
                @Override // xe.w
                public final void a(Location location) {
                    eventSink.success(q.b(location));
                }
            }, new we.a() { // from class: ve.b
                @Override // we.a
                public final void a(we.b bVar) {
                    eventSink.error(bVar.toString(), bVar.toDescription(), (Object) null);
                }
            });
        }
    }

    public void o() {
        xe.k kVar;
        this.f--;
        LogInstrumentation.d("FlutterGeolocator", "Stopping location service.");
        o oVar = this.i;
        if (oVar == null || (kVar = this.h) == null) {
            return;
        }
        kVar.g(oVar);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LogInstrumentation.d("FlutterGeolocator", "Binding to location service.");
        return this.c;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        LogInstrumentation.d("FlutterGeolocator", "Creating service.");
    }

    @Override // android.app.Service
    public void onDestroy() {
        LogInstrumentation.d("FlutterGeolocator", "Destroying location service.");
        o();
        e();
        this.h = null;
        this.l = null;
        LogInstrumentation.d("FlutterGeolocator", "Destroyed location service.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        LogInstrumentation.d("FlutterGeolocator", "Unbinding from location service.");
        return super.onUnbind(intent);
    }
}
