package com.disney.wdpro.base_sales_ui_lib.fragments;

import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Instrumented
public abstract class BasePartyMixFragment extends Fragment implements PartyMixActions, TraceFieldInterface {
    public Trace _nr_trace;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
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
