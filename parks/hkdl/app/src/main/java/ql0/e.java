package ql0;

import android.os.AsyncTask;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public abstract class e extends AsyncTask implements TraceFieldInterface {
    public Trace a;

    public void _nr_setTrace(Trace trace) {
        try {
            this.a = trace;
        } catch (Exception unused) {
        }
    }

    public final AsyncTask<Object, Object, Object> a(Object... objArr) {
        try {
            return AsyncTaskInstrumentation.executeOnExecutor(this, AsyncTask.THREAD_POOL_EXECUTOR, objArr);
        } catch (Exception e) {
            j.m("Caught Exception in AsyncTask: " + e.getMessage());
            return AsyncTaskInstrumentation.execute(this, objArr);
        }
    }
}
