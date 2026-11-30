package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
abstract class o extends Fragment implements TraceFieldInterface {
    protected final LinkedHashSet<n<Object>> a = new LinkedHashSet<>();
    public Trace b;

    o() {
    }

    boolean R(n<Object> nVar) {
        return this.a.add(nVar);
    }

    void S() {
        this.a.clear();
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this.b = trace;
        } catch (Exception unused) {
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
