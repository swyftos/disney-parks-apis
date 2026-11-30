package dagger.android.support;

import android.os.Bundle;
import cl0.h;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public abstract class b extends androidx.appcompat.app.d implements h, TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    cl0.f<Object> androidInjector;

    public b() {
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // cl0.h
    public cl0.b<Object> androidInjector() {
        return this.androidInjector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("DaggerAppCompatActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "DaggerAppCompatActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DaggerAppCompatActivity#onCreate", (ArrayList) null);
        }
        cl0.a.a(this);
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        TraceMachine.exitMethod();
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public b(int i) {
        super(i);
    }
}
