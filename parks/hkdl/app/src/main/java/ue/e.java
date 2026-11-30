package ue;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public abstract class e extends Fragment implements f, TraceFieldInterface {
    public Trace _nr_trace;
    c a = null;
    private String b;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public void browserSwitch(int i, String str) {
        this.a.j(new g().f(i).g(Uri.parse(str)), this);
    }

    public String getReturnUrlScheme() {
        return this.b;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.b = context.getApplicationContext().getPackageName().toLowerCase().replace("_", "") + ".browserswitch";
    }

    @Override // ue.f
    public abstract void onBrowserSwitchResult(int i, j jVar, Uri uri);

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BrowserSwitchFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BrowserSwitchFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BrowserSwitchFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.a = c.i(getReturnUrlScheme());
        TraceMachine.exitMethod();
    }

    public void onResume() {
        super.onResume();
        this.a.c(this);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void browserSwitch(int i, Intent intent) {
        this.a.j(new g().e(intent).f(i), this);
    }

    public void browserSwitch(g gVar) {
        this.a.j(gVar, this);
    }
}
