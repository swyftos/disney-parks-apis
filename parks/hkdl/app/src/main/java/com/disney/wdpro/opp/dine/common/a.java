package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.p;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import ux.e;
import ux.f;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public abstract class a extends Fragment implements e, TraceFieldInterface {
    public Trace _nr_trace;
    protected f activityActions;
    private ux.c presenter;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.common.a$a, reason: collision with other inner class name */
    public interface InterfaceC0011a {
        f F0();
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.activityActions = getActivity().F0();
        this.presenter.h();
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        p.z(context instanceof InterfaceC0011a, "activity must implement " + InterfaceC0011a.class.getName());
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("OPPBaseFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OPPBaseFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OPPBaseFragment#onCreate", (ArrayList) null);
        }
        ux.c cVarP2 = p2();
        this.presenter = cVarP2;
        cVarP2.l(this);
        super.onCreate(bundle);
        if (bundle != null) {
            this.presenter.i(bundle);
        }
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OPPBaseFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OPPBaseFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(q2(), viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroy() {
        super.onDestroy();
        this.presenter.onDestroy();
    }

    public void onPause() {
        super.onPause();
        this.presenter.onPause();
    }

    public void onResume() {
        super.onResume();
        this.presenter.onResume();
        RecyclerView recyclerViewS2 = s2();
        if (recyclerViewS2 == null || !v00.b.g(getContext())) {
            return;
        }
        v00.b.i(recyclerViewS2);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.presenter.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        this.presenter.onStart();
    }

    public void onStop() {
        super.onStop();
        this.presenter.onStop();
    }

    protected abstract ux.c p2();

    protected abstract int q2();

    protected ux.c r2() {
        return this.presenter;
    }

    protected RecyclerView s2() {
        return null;
    }
}
