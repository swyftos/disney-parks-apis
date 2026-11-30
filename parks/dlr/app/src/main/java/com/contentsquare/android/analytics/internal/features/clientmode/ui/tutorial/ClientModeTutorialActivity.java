package com.contentsquare.android.analytics.internal.features.clientmode.ui.tutorial;

import ak.cl;
import ak.e7;
import ak.em;
import ak.u0;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.d;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.tutorial.ClientModeTutorialActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import dj.c;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uh.n;
import uh.o;
import uh.p;
import wj.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/tutorial/ClientModeTutorialActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class ClientModeTutorialActivity extends d implements TraceFieldInterface {
    public static final /* synthetic */ int e = 0;
    public u0 a;
    public em b;

    @NotNull
    public final cl c = new cl();
    public Trace d;

    public static final void Y(ClientModeTutorialActivity clientModeTutorialActivity, View view) {
        Intrinsics.checkNotNullParameter(clientModeTutorialActivity, "this$0");
        clientModeTutorialActivity.X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        em emVar = this.b;
        em emVar2 = null;
        if (emVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientModeTutorialViewModel");
            emVar = null;
        }
        emVar.a.h(c.CLIENT_MODE_TUTORIAL, false);
        u0 u0Var = this.a;
        if (u0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            u0Var = null;
        }
        if (!u0Var.a()) {
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), 2084);
            return;
        }
        em emVar3 = this.b;
        if (emVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientModeTutorialViewModel");
            emVar3 = null;
        }
        emVar3.a.h(c.CLIENT_MODE_ACTIVATION_STATE, true);
        em emVar4 = this.b;
        if (emVar4 != null) {
            emVar2 = emVar4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("clientModeTutorialViewModel");
        }
        emVar2.a.h(c.LOCAL_LOG_VISUALIZER_MODE, true);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super/*androidx.fragment.app.r*/.onActivityResult(i, i2, intent);
        cl clVar = this.c;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        if (clVar.a(applicationContext)) {
            X();
            return;
        }
        int i3 = p.a;
        Intrinsics.checkNotNullParameter(this, "context");
        Toast.makeText((Context) this, i3, 0).show();
        u0 u0Var = this.a;
        if (u0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            u0Var = null;
        }
        b.j(u0Var.a).l().a();
        u0Var.a.stopService(new Intent(u0Var.a, (Class<?>) OverlayService.class));
        u0Var.f = 2;
        finish();
    }

    @Deprecated(message = "Deprecated in Java")
    public final void onBackPressed() {
        super/*androidx.activity.s*/.onBackPressed();
        X();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(@Nullable Bundle bundle) throws NoWhenBranchMatchedException {
        TraceMachine.startTracing("ClientModeTutorialActivity");
        try {
            TraceMachine.enterMethod(this.d, "ClientModeTutorialActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ClientModeTutorialActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        cj.c cVar = e7.e;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        u0 u0Var = e7.a.a(application).b;
        Intrinsics.checkNotNullParameter(u0Var, "<set-?>");
        this.a = u0Var;
        Application application2 = getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "application");
        em emVar = new em(application2);
        Intrinsics.checkNotNullParameter(emVar, "<set-?>");
        this.b = emVar;
        setContentView(o.a);
        findViewById(n.U).setOnClickListener(new View.OnClickListener() { // from class: bi.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClientModeTutorialActivity.Y(this.a, view);
            }
        });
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
