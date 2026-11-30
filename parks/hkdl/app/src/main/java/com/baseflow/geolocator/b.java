package com.baseflow.geolocator;

import android.content.Context;
import android.content.IntentFilter;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import qe.t;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class b implements EventChannel.StreamHandler {
    private EventChannel a;
    private Context b;
    private t c;

    private void a() {
        t tVar;
        Context context = this.b;
        if (context == null || (tVar = this.c) == null) {
            return;
        }
        context.unregisterReceiver(tVar);
    }

    void b(Context context) {
        this.b = context;
    }

    void c(Context context, BinaryMessenger binaryMessenger) {
        if (this.a != null) {
            LogInstrumentation.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            d();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger, "flutter.baseflow.com/geolocator_service_updates_android");
        this.a = eventChannel;
        eventChannel.setStreamHandler(this);
        this.b = context;
    }

    void d() {
        if (this.a == null) {
            return;
        }
        a();
        this.a.setStreamHandler((EventChannel.StreamHandler) null);
        this.a = null;
    }

    public void onCancel(Object obj) {
        a();
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        if (this.b == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        t tVar = new t(eventSink);
        this.c = tVar;
        androidx.core.content.a.registerReceiver(this.b, tVar, intentFilter, 2);
    }
}
