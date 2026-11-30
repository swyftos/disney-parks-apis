package com.braintreepayments.browserswitch;

import android.app.Activity;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class BrowserSwitchActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;
    BrowserSwitchClient browserSwitchClient = BrowserSwitchClient.newInstance(null);

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BrowserSwitchActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BrowserSwitchActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BrowserSwitchActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.browserSwitchClient.captureResult(getIntent(), this);
        finish();
        TraceMachine.exitMethod();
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
