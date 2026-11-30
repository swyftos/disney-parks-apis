package com.braintreepayments.browserswitch;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public abstract class BrowserSwitchFragment extends Fragment implements BrowserSwitchListener, TraceFieldInterface {
    public Trace _nr_trace;
    BrowserSwitchClient browserSwitchClient = null;
    private String returnUrlScheme;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public void browserSwitch(int i, String str) {
        this.browserSwitchClient.start(new BrowserSwitchOptions().requestCode(i).url(Uri.parse(str)), this);
    }

    public String getReturnUrlScheme() {
        return this.returnUrlScheme;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.returnUrlScheme = context.getApplicationContext().getPackageName().toLowerCase().replace("_", ResidentOffersDataFactory.EMPTY_STRING) + ".browserswitch";
    }

    @Override // com.braintreepayments.browserswitch.BrowserSwitchListener
    public abstract void onBrowserSwitchResult(int i, BrowserSwitchResult browserSwitchResult, Uri uri);

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BrowserSwitchFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BrowserSwitchFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BrowserSwitchFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.browserSwitchClient = BrowserSwitchClient.newInstance(getReturnUrlScheme());
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.browserSwitchClient.deliverResult(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public void browserSwitch(int i, Intent intent) {
        this.browserSwitchClient.start(new BrowserSwitchOptions().intent(intent).requestCode(i), this);
    }

    public void browserSwitch(BrowserSwitchOptions browserSwitchOptions) {
        this.browserSwitchClient.start(browserSwitchOptions, this);
    }
}
