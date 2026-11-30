package com.lyokone.location;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
class d implements EventChannel.StreamHandler {
    private a a;
    private EventChannel b;

    d() {
    }

    void a(a aVar) {
        this.a = aVar;
    }

    void b(BinaryMessenger binaryMessenger) {
        if (this.b != null) {
            Log.wtf("StreamHandlerImpl", "Setting a method call handler before the last was disposed.");
            c();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger, "lyokone/locationstream");
        this.b = eventChannel;
        eventChannel.setStreamHandler(this);
    }

    void c() {
        EventChannel eventChannel = this.b;
        if (eventChannel == null) {
            LogInstrumentation.d("StreamHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
        } else {
            eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
            this.b = null;
        }
    }

    public void onCancel(Object obj) {
        a aVar = this.a;
        aVar.b.removeLocationUpdates(aVar.f);
        this.a.m = null;
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        a aVar = this.a;
        aVar.m = eventSink;
        if (aVar.a == null) {
            eventSink.error("NO_ACTIVITY", (String) null, (Object) null);
        } else if (aVar.h()) {
            this.a.r();
        } else {
            this.a.m();
        }
    }
}
