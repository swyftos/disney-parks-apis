package com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog;

import ak.e7;
import ak.u0;
import ak.we;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.d;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog.DeactivationActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import dj.c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import uh.n;
import uh.o;
import wj.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/deactivationdialog/DeactivationActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class DeactivationActivity extends d implements TraceFieldInterface {
    public u0 a;
    public we b;
    public Trace c;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void X(DeactivationActivity deactivationActivity, View view) {
        Intrinsics.checkNotNullParameter(deactivationActivity, "this$0");
        we weVar = deactivationActivity.b;
        u0 u0Var = null;
        if (weVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deactivationViewModel");
            weVar = null;
        }
        dj.d dVar = weVar.a;
        dVar.h(c.CLIENT_MODE_ACTIVATION_STATE, false);
        dVar.h(c.LOCAL_LOG_VISUALIZER_MODE, false);
        dVar.h(c.DEVELOPER_MODE_ACTIVATION_STATE, false);
        dVar.h(c.LOCAL_SESSION_REPLAY_MODE, false);
        dVar.h(c.VERBOSE_LOG, false);
        dVar.j(c.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0);
        dVar.h(c.CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, false);
        dVar.h(c.DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED, false);
        u0 u0Var2 = deactivationActivity.a;
        if (u0Var2 != null) {
            u0Var = u0Var2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
        }
        b.j(u0Var.a).l().a();
        u0Var.a.stopService(new Intent(u0Var.a, (Class<?>) OverlayService.class));
        u0Var.f = 2;
        deactivationActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Y(DeactivationActivity deactivationActivity, View view) {
        Intrinsics.checkNotNullParameter(deactivationActivity, "this$0");
        deactivationActivity.finish();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(@Nullable Bundle bundle) throws NoWhenBranchMatchedException {
        TraceMachine.startTracing("DeactivationActivity");
        try {
            TraceMachine.enterMethod(this.c, "DeactivationActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DeactivationActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        we weVar = new we(application);
        Intrinsics.checkNotNullParameter(weVar, "<set-?>");
        this.b = weVar;
        cj.c cVar = e7.e;
        Application application2 = getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "application");
        u0 u0Var = e7.a.a(application2).b;
        Intrinsics.checkNotNullParameter(u0Var, "<set-?>");
        this.a = u0Var;
        setContentView(o.b);
        findViewById(n.O).setOnClickListener(new View.OnClickListener() { // from class: wh.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeactivationActivity.X(this.a, view);
            }
        });
        findViewById(n.N).setOnClickListener(new View.OnClickListener() { // from class: wh.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeactivationActivity.Y(this.a, view);
            }
        });
        setFinishOnTouchOutside(false);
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
