package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖχχχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class ActivityC0596 extends Activity implements InterfaceC0559, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: ЖЖЖ0416041604160416, reason: contains not printable characters */
    private final Context f27070416041604160416;

    public ActivityC0596(Context context) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("\u0007\u0012\u0010\u0015\u0005\u0017\u0012", (char) (C0419.m1520046D046D046D() ^ 402053395), (char) (C0420.m1522046D046D() ^ 831682820)));
        this.f27070416041604160416 = context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this.f27070416041604160416;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("ϖϖϖχχχϖ");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ϖϖϖχχχϖ#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ϖϖϖχχχϖ#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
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

    @Override // p000.InterfaceC0559
    /* JADX INFO: renamed from: ЊЊЊ040AЊЊЊ */
    public void mo2151040A() throws Throwable {
        try {
            Class.forName(C0441.m1559040F040F040F("ΜΓΏΎΜΕΖΓΖΫΈ\u03a2ΆΊΉ}ͻΏΎ\u038dΌͶ͵", (char) (C0419.m1520046D046D046D() ^ 402053626), (char) (C0420.m1522046D046D() ^ 831682823))).getMethod(C0441.m1559040F040F040F("ؒBGDJFKHN؛KPMSؠPURX", (char) (C0418.m1516046D046D046D() ^ 1672317595), (char) (C0418.m1516046D046D046D() ^ 1672317501)), Class.forName(C0441.m1557040F040F040F040F("P\\Q^ZSM\u0016JUSXHPU\u000e\"MKP@RM", (char) (C0419.m1520046D046D046D() ^ 402053406), (char) (C0418.m1516046D046D046D() ^ 1672317693), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))))).invoke(null, getApplicationContext().getApplicationContext());
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
