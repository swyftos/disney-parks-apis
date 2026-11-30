package com.baseflow.geolocator;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import xe.n;
import xe.o;
import xe.q;
import xe.r;
import xe.w;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
class j implements MethodChannel.MethodCallHandler {
    private final ye.b a;
    private final xe.k b;
    private final xe.m c;
    final Map<String, o> d = new HashMap();
    private Context e;
    private Activity f;
    private MethodChannel g;

    j(ye.b bVar, xe.k kVar, xe.m mVar) {
        this.a = bVar;
        this.b = kVar;
        this.c = mVar;
    }

    public static /* synthetic */ void b(j jVar, boolean[] zArr, o oVar, String str, MethodChannel.Result result, Location location) {
        jVar.getClass();
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        jVar.b.g(oVar);
        jVar.d.remove(str);
        result.success(q.b(location));
    }

    public static /* synthetic */ void c(j jVar, boolean[] zArr, o oVar, String str, MethodChannel.Result result, we.b bVar) {
        jVar.getClass();
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        jVar.b.g(oVar);
        jVar.d.remove(str);
        result.error(bVar.toString(), bVar.toDescription(), (Object) null);
    }

    private void h(final MethodChannel.Result result, Context context) {
        n nVarB = this.c.b(context, new we.a() { // from class: com.baseflow.geolocator.e
            @Override // we.a
            public final void a(we.b bVar) {
                result.error(bVar.toString(), bVar.toDescription(), (Object) null);
            }
        });
        if (nVarB != null) {
            result.success(Integer.valueOf(nVarB.ordinal()));
        }
    }

    private void i(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) ((Map) methodCall.arguments).get("requestId");
        o oVar = this.d.get(str);
        if (oVar != null) {
            oVar.f();
        }
        this.d.remove(str);
        result.success((Object) null);
    }

    private void j(MethodChannel.Result result) {
        try {
            result.success(Integer.valueOf(this.a.a(this.e).toInt()));
        } catch (we.c unused) {
            we.b bVar = we.b.permissionDefinitionsNotFound;
            result.error(bVar.toString(), bVar.toDescription(), (Object) null);
        }
    }

    private void k(MethodCall methodCall, final MethodChannel.Result result) {
        try {
            if (!this.a.e(this.e)) {
                we.b bVar = we.b.permissionDenied;
                result.error(bVar.toString(), bVar.toDescription(), (Object) null);
                return;
            }
            Map map = (Map) methodCall.arguments;
            boolean zBooleanValue = map.get("forceLocationManager") != null ? ((Boolean) map.get("forceLocationManager")).booleanValue() : false;
            r rVarE = r.e(map);
            final String str = (String) map.get("requestId");
            final boolean[] zArr = {false};
            final o oVarA = this.b.a(this.e, zBooleanValue, rVarE);
            this.d.put(str, oVarA);
            this.b.f(oVarA, this.f, new w() { // from class: com.baseflow.geolocator.c
                @Override // xe.w
                public final void a(Location location) {
                    j.b(this.a, zArr, oVarA, str, result, location);
                }
            }, new we.a() { // from class: com.baseflow.geolocator.d
                @Override // we.a
                public final void a(we.b bVar2) {
                    j.c(this.a, zArr, oVarA, str, result, bVar2);
                }
            });
        } catch (we.c unused) {
            we.b bVar2 = we.b.permissionDefinitionsNotFound;
            result.error(bVar2.toString(), bVar2.toDescription(), (Object) null);
        }
    }

    private void l(MethodCall methodCall, final MethodChannel.Result result) {
        try {
            if (this.a.e(this.e)) {
                Boolean bool = (Boolean) methodCall.argument("forceLocationManager");
                this.b.c(this.e, bool != null && bool.booleanValue(), new w() { // from class: com.baseflow.geolocator.h
                    @Override // xe.w
                    public final void a(Location location) {
                        result.success(q.b(location));
                    }
                }, new we.a() { // from class: com.baseflow.geolocator.i
                    @Override // we.a
                    public final void a(we.b bVar) {
                        result.error(bVar.toString(), bVar.toDescription(), (Object) null);
                    }
                });
            } else {
                we.b bVar = we.b.permissionDenied;
                result.error(bVar.toString(), bVar.toDescription(), (Object) null);
            }
        } catch (we.c unused) {
            we.b bVar2 = we.b.permissionDefinitionsNotFound;
            result.error(bVar2.toString(), bVar2.toDescription(), (Object) null);
        }
    }

    private void m(MethodChannel.Result result) {
        this.b.e(this.e, new xe.c(result));
    }

    private void n(final MethodChannel.Result result) {
        try {
            this.a.g(this.f, new ye.c() { // from class: com.baseflow.geolocator.f
                @Override // ye.c
                public final void a(ye.a aVar) {
                    result.success(Integer.valueOf(aVar.toInt()));
                }
            }, new we.a() { // from class: com.baseflow.geolocator.g
                @Override // we.a
                public final void a(we.b bVar) {
                    result.error(bVar.toString(), bVar.toDescription(), (Object) null);
                }
            });
        } catch (we.c unused) {
            we.b bVar = we.b.permissionDefinitionsNotFound;
            result.error(bVar.toString(), bVar.toDescription(), (Object) null);
        }
    }

    void o(Activity activity) {
        this.f = activity;
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "getCurrentPosition":
                k(methodCall, result);
                break;
            case "getLastKnownPosition":
                l(methodCall, result);
                break;
            case "openLocationSettings":
                result.success(Boolean.valueOf(ze.a.b(this.e)));
                break;
            case "openAppSettings":
                result.success(Boolean.valueOf(ze.a.a(this.e)));
                break;
            case "isLocationServiceEnabled":
                m(result);
                break;
            case "checkPermission":
                j(result);
                break;
            case "requestPermission":
                n(result);
                break;
            case "getLocationAccuracy":
                h(result, this.e);
                break;
            case "cancelGetCurrentPosition":
                i(methodCall, result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    void p(Context context, BinaryMessenger binaryMessenger) {
        if (this.g != null) {
            LogInstrumentation.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            q();
        }
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "flutter.baseflow.com/geolocator_android");
        this.g = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.e = context;
    }

    void q() {
        MethodChannel methodChannel = this.g;
        if (methodChannel == null) {
            LogInstrumentation.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
        } else {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            this.g = null;
        }
    }
}
