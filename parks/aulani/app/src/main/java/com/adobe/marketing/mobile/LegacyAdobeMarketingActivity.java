package com.adobe.marketing.mobile;

import android.app.Activity;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class LegacyAdobeMarketingActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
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

    LegacyAdobeMarketingActivity() {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("LegacyAdobeMarketingActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "LegacyAdobeMarketingActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "LegacyAdobeMarketingActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        LegacyConfig.setContext(getApplicationContext());
        MobileCore.lifecycleStart(null);
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        MobileCore.lifecyclePause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
