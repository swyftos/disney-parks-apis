package com.lyokone.location;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class b implements FlutterPlugin, ActivityAware {
    private c a;
    private d b;
    private FlutterLocationService c;
    private ActivityPluginBinding d;
    private final ServiceConnection e = new a();

    @Instrumented
    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LogInstrumentation.d("LocationPlugin", "Service connected: " + componentName);
            if (iBinder instanceof FlutterLocationService.b) {
                b.this.e(((FlutterLocationService.b) iBinder).getA());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LogInstrumentation.d("LocationPlugin", "Service disconnected:" + componentName);
        }
    }

    private void b(ActivityPluginBinding activityPluginBinding) {
        this.d = activityPluginBinding;
        activityPluginBinding.getActivity().bindService(new Intent(activityPluginBinding.getActivity(), (Class<?>) FlutterLocationService.class), this.e, 1);
    }

    private void c() {
        d();
        this.d.getActivity().unbindService(this.e);
        this.d = null;
    }

    private void d() {
        this.b.a(null);
        this.a.j(null);
        this.a.i(null);
        FlutterLocationService flutterLocationService = this.c;
        if (flutterLocationService != null) {
            this.d.removeRequestPermissionsResultListener(flutterLocationService.h());
            this.d.removeRequestPermissionsResultListener(this.c.g());
            this.d.removeActivityResultListener(this.c.f());
            this.c.k(null);
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(FlutterLocationService flutterLocationService) {
        this.c = flutterLocationService;
        flutterLocationService.k(this.d.getActivity());
        this.d.addActivityResultListener(this.c.f());
        this.d.addRequestPermissionsResultListener(this.c.g());
        this.d.addRequestPermissionsResultListener(this.c.h());
        this.a.i(this.c.getLocation());
        this.a.j(this.c);
        this.b.a(this.c.getLocation());
    }

    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        b(activityPluginBinding);
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        c cVar = new c();
        this.a = cVar;
        cVar.k(flutterPluginBinding.getBinaryMessenger());
        d dVar = new d();
        this.b = dVar;
        dVar.b(flutterPluginBinding.getBinaryMessenger());
    }

    public void onDetachedFromActivity() {
        c();
    }

    public void onDetachedFromActivityForConfigChanges() {
        c();
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.l();
            this.a = null;
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.c();
            this.b = null;
        }
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        b(activityPluginBinding);
    }
}
