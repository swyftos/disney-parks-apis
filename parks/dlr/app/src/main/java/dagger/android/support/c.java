package dagger.android.support;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import dagger.android.f;
import dagger.android.h;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class c extends Fragment implements h, TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    f<Object> androidInjector;

    public c() {
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // dagger.android.h
    public dagger.android.b<Object> androidInjector() {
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

    public c(int i) {
        super(i);
    }
}
