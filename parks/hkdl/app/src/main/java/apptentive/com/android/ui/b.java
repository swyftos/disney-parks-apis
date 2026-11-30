package apptentive.com.android.ui;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.c0;
import androidx.core.view.k1;
import androidx.core.view.q0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lapptentive/com/android/ui/b;", "Landroidx/appcompat/app/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "root", "applyWindowInsets", "(Landroid/view/View;)V", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public abstract class b extends androidx.appcompat.app.d implements TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 applyWindowInsets$lambda$0(View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(k1Var, "insets");
        boolean zU = k1Var.u(k1.r.d());
        i4.e eVarG = k1Var.g(k1.r.i());
        Intrinsics.checkNotNullExpressionValue(eVarG, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        i4.e eVarG2 = k1Var.g(k1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG2, "insets.getInsets(WindowInsetsCompat.Type.ime())");
        view.setPadding(eVarG.a, eVarG.b, eVarG.c, zU ? eVarG2.d : eVarG.d);
        return k1.b;
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public final void applyWindowInsets(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        q0.y0(root, new c0() { // from class: apptentive.com.android.ui.a
            public final k1 b(View view, k1 k1Var) {
                return b.applyWindowInsets$lambda$0(view, k1Var);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("ApptentiveActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ApptentiveActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ApptentiveActivity#onCreate", (ArrayList) null);
        }
        o.e(this);
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        TraceMachine.exitMethod();
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
