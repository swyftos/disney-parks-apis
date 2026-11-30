package com.disney.wdpro.opp.dine.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.a0;
import cl0.a;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class OppDeepLinkDispatcherActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;

    private Intent a(OppDeepLinkDispatcherData oppDeepLinkDispatcherData) {
        return oppDeepLinkDispatcherData.getShouldPrepareOrder() ? (Intent) MyOrdersActivity.H2(getApplicationContext(), oppDeepLinkDispatcherData.getOrderId(), MyOrdersActivity.a.DEEP_LINK).getTarget() : (Intent) MyOrdersActivity.G2(getApplicationContext(), oppDeepLinkDispatcherData.getOrderId(), MyOrdersActivity.a.DEEP_LINK).getTarget();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("OppDeepLinkDispatcherActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OppDeepLinkDispatcherActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OppDeepLinkDispatcherActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("EXTRA_DATA")) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Dispatcher was invoked with incorrect extra data.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        OppDeepLinkDispatcherData oppDeepLinkDispatcherData = (OppDeepLinkDispatcherData) extras.getParcelable("EXTRA_DATA");
        if (oppDeepLinkDispatcherData == null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Invalid data sent to dispatcher.");
            TraceMachine.exitMethod();
            throw illegalArgumentException2;
        }
        a.a(this);
        a(oppDeepLinkDispatcherData);
        a0.f(getApplicationContext());
        throw null;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
