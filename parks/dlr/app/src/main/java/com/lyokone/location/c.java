package com.lyokone.location;

import android.graphics.Color;
import android.util.Log;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import ue0.NotificationOptions;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class c implements MethodChannel.MethodCallHandler {
    private a a;
    private FlutterLocationService b;
    private MethodChannel c;

    c() {
    }

    private void a(MethodCall methodCall, MethodChannel.Result result) {
        Boolean bool = (Boolean) methodCall.argument("enable");
        FlutterLocationService flutterLocationService = this.b;
        if (flutterLocationService == null || bool == null) {
            result.success(0);
            return;
        }
        if (flutterLocationService.b()) {
            if (bool.booleanValue()) {
                this.b.d();
                result.success(1);
                return;
            } else {
                this.b.c();
                result.success(0);
                return;
            }
        }
        if (bool.booleanValue()) {
            this.b.l(result);
            this.b.j();
        } else {
            this.b.c();
            result.success(0);
        }
    }

    private void b(MethodChannel.Result result) {
        FlutterLocationService flutterLocationService = this.b;
        if (flutterLocationService != null) {
            result.success(Integer.valueOf(flutterLocationService.getIsForeground() ? 1 : 0));
        } else {
            result.success(0);
        }
    }

    private void c(MethodCall methodCall, MethodChannel.Result result) {
        try {
            String str = (String) methodCall.argument("channelName");
            if (str == null) {
                str = "Location background service";
            }
            String str2 = str;
            String str3 = (String) methodCall.argument("title");
            if (str3 == null) {
                str3 = "Location background service running";
            }
            String str4 = str3;
            String str5 = (String) methodCall.argument("iconName");
            if (str5 == null) {
                str5 = "navigation_empty_icon";
            }
            String str6 = str5;
            String str7 = (String) methodCall.argument("subtitle");
            String str8 = (String) methodCall.argument(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Boolean bool = (Boolean) methodCall.argument("onTapBringToFront");
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            String str9 = (String) methodCall.argument("color");
            result.success(this.b.a(new NotificationOptions(str2, str4, str6, str7, str8, str9 != null ? Integer.valueOf(Color.parseColor(str9)) : null, bool.booleanValue())));
        } catch (Exception e) {
            result.error("CHANGE_NOTIFICATION_OPTIONS_ERROR", "An unexpected error happened during notification options change:" + e.getMessage(), (Object) null);
        }
    }

    private void d(MethodCall methodCall, MethodChannel.Result result) {
        try {
            Integer num = this.a.r.get(((Integer) methodCall.argument("accuracy")).intValue());
            Long l = new Long(((Integer) methodCall.argument("interval")).intValue());
            this.a.g(num, l, Long.valueOf(l.longValue() / 2), new Float(((Double) methodCall.argument("distanceFilter")).doubleValue()));
            result.success(1);
        } catch (Exception e) {
            result.error("CHANGE_SETTINGS_ERROR", "An unexcepted error happened during location settings change:" + e.getMessage(), (Object) null);
        }
    }

    private void e(MethodChannel.Result result) {
        a aVar = this.a;
        aVar.p = result;
        if (aVar.h()) {
            this.a.r();
        } else {
            this.a.m();
        }
    }

    private void f(MethodChannel.Result result) {
        if (this.a.h()) {
            result.success(1);
        } else {
            result.success(0);
        }
    }

    private void g(MethodChannel.Result result) {
        a aVar = this.a;
        aVar.n = result;
        aVar.m();
    }

    private void h(MethodChannel.Result result) {
        try {
            result.success(Integer.valueOf(this.a.i() ? 1 : 0));
        } catch (Exception unused) {
            result.error("SERVICE_STATUS_ERROR", "Location service status couldn't be determined", (Object) null);
        }
    }

    void i(a aVar) {
        this.a = aVar;
    }

    void j(FlutterLocationService flutterLocationService) {
        this.b = flutterLocationService;
    }

    void k(BinaryMessenger binaryMessenger) {
        if (this.c != null) {
            Log.wtf("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            l();
        }
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "lyokone/location");
        this.c = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    void l() {
        MethodChannel methodChannel = this.c;
        if (methodChannel == null) {
            LogInstrumentation.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
        } else {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            this.c = null;
        }
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "isBackgroundModeEnabled":
                b(result);
                break;
            case "enableBackgroundMode":
                a(methodCall, result);
                break;
            case "getLocation":
                e(result);
                break;
            case "requestService":
                this.a.n(result);
                break;
            case "hasPermission":
                f(result);
                break;
            case "changeNotificationOptions":
                c(methodCall, result);
                break;
            case "serviceEnabled":
                h(result);
                break;
            case "requestPermission":
                g(result);
                break;
            case "changeSettings":
                d(methodCall, result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
