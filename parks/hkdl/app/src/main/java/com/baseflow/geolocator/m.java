package com.baseflow.geolocator;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import java.util.Map;
import qe.o;
import qe.q;
import qe.r;
import qe.w;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
class m implements EventChannel.StreamHandler {
    private final re.b a;
    private EventChannel b;
    private Context c;
    private Activity d;
    private GeolocatorLocationService e;
    private qe.k f;
    private o g;

    public m(re.b bVar, qe.k kVar) {
        this.a = bVar;
        this.f = kVar;
    }

    private void c(boolean z) {
        qe.k kVar;
        LogInstrumentation.e("FlutterGeolocator", "Geolocator position updates stopped");
        GeolocatorLocationService geolocatorLocationService = this.e;
        if (geolocatorLocationService == null || !geolocatorLocationService.c(z)) {
            LogInstrumentation.e("FlutterGeolocator", "There is still another flutter engine connected, not stopping location service");
        } else {
            this.e.o();
            this.e.e();
        }
        o oVar = this.g;
        if (oVar == null || (kVar = this.f) == null) {
            return;
        }
        kVar.g(oVar);
        this.g = null;
    }

    public void d(Activity activity) {
        if (activity == null && this.g != null && this.b != null) {
            g();
        }
        this.d = activity;
    }

    public void e(GeolocatorLocationService geolocatorLocationService) {
        this.e = geolocatorLocationService;
    }

    void f(Context context, BinaryMessenger binaryMessenger) {
        if (this.b != null) {
            LogInstrumentation.w("FlutterGeolocator", "Setting a event call handler before the last was disposed.");
            g();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger, "flutter.baseflow.com/geolocator_updates_android");
        this.b = eventChannel;
        eventChannel.setStreamHandler(this);
        this.c = context;
    }

    void g() {
        if (this.b == null) {
            LogInstrumentation.d("FlutterGeolocator", "Tried to stop listening when no MethodChannel had been initialized.");
            return;
        }
        c(false);
        this.b.setStreamHandler((EventChannel.StreamHandler) null);
        this.b = null;
    }

    public void onCancel(Object obj) {
        c(true);
    }

    public void onListen(Object obj, final EventChannel.EventSink eventSink) {
        try {
            if (!this.a.e(this.c)) {
                pe.b bVar = pe.b.permissionDenied;
                eventSink.error(bVar.toString(), bVar.toDescription(), (Object) null);
                return;
            }
            if (this.e == null) {
                LogInstrumentation.e("FlutterGeolocator", "Location background service has not started correctly");
                return;
            }
            Map map = (Map) obj;
            boolean zBooleanValue = (map == null || map.get("forceLocationManager") == null) ? false : ((Boolean) map.get("forceLocationManager")).booleanValue();
            r rVarE = r.e(map);
            qe.d dVarI = map != null ? qe.d.i((Map) map.get("foregroundNotificationConfig")) : null;
            if (dVarI != null) {
                LogInstrumentation.e("FlutterGeolocator", "Geolocator position updates started using Android foreground service");
                this.e.n(zBooleanValue, rVarE, eventSink);
                this.e.f(dVarI);
            } else {
                LogInstrumentation.e("FlutterGeolocator", "Geolocator position updates started");
                o oVarA = this.f.a(this.c, Boolean.TRUE.equals(Boolean.valueOf(zBooleanValue)), rVarE);
                this.g = oVarA;
                this.f.f(oVarA, this.d, new w() { // from class: com.baseflow.geolocator.k
                    @Override // qe.w
                    public final void a(Location location) {
                        eventSink.success(q.b(location));
                    }
                }, new pe.a() { // from class: com.baseflow.geolocator.l
                    @Override // pe.a
                    public final void a(pe.b bVar2) {
                        eventSink.error(bVar2.toString(), bVar2.toDescription(), (Object) null);
                    }
                });
            }
        } catch (pe.c unused) {
            pe.b bVar2 = pe.b.permissionDefinitionsNotFound;
            eventSink.error(bVar2.toString(), bVar2.toDescription(), (Object) null);
        }
    }
}
