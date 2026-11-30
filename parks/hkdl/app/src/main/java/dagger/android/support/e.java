package dagger.android.support;

import android.content.Context;
import androidx.fragment.app.Fragment;
import cl0.h;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public abstract class e extends Fragment implements h, TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    cl0.f<Object> androidInjector;

    public e() {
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

    public void onAttach(Context context) {
        a.b(this);
        super.onAttach(context);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public e(int i) {
        super(i);
    }
}
