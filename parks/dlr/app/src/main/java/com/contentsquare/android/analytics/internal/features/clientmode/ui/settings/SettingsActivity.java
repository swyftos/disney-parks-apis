package com.contentsquare.android.analytics.internal.features.clientmode.ui.settings;

import ak.e7;
import ak.h3;
import ak.o4;
import ak.s7;
import ak.u0;
import ak.x0;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.developer.DeveloperActivationActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import g.a;
import g.c;
import h.i;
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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/SettingsActivity;", "Landroidx/appcompat/app/d;", "Landroidx/fragment/app/FragmentManager$o;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class SettingsActivity extends d implements FragmentManager.o, TraceFieldInterface {
    public static final /* synthetic */ int h = 0;
    public int a;

    @NotNull
    public final x0 b = new x0();
    public u0 c;
    public o4 d;
    public ScrollView e;

    @NotNull
    public final c<Intent> f;
    public Trace g;

    public SettingsActivity() {
        c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new i(), new a() { // from class: zh.c
            public final void a(Object obj) {
                SettingsActivity.a0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResul…)\n            }\n        }");
        this.f = cVarRegisterForActivityResult;
    }

    public static final void Z(SettingsActivity settingsActivity, View view) {
        Intrinsics.checkNotNullParameter(settingsActivity, "this$0");
        settingsActivity.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a0(SettingsActivity settingsActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(settingsActivity, "this$0");
        Intrinsics.checkNotNullParameter(activityResult, "result");
        if (activityResult.b() == -1) {
            settingsActivity.recreate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b0(SettingsActivity settingsActivity, View view) {
        Intrinsics.checkNotNullParameter(settingsActivity, "this$0");
        settingsActivity.a++;
        o4 o4Var = settingsActivity.d;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        if (o4Var.b.b(dj.c.DEVELOPER_MODE_ACTIVATION_STATE, false) || settingsActivity.a != 10) {
            return;
        }
        settingsActivity.f.a(new Intent((Context) settingsActivity, (Class<?>) DeveloperActivationActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        String string = getResources().getString(p.h, "4.40.0");
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…BuildConfig.VERSION_NAME)");
        ((TextView) findViewById(n.i)).setText(string);
        ((RelativeLayout) findViewById(n.Y)).setOnClickListener(new View.OnClickListener() { // from class: zh.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.b0(this.a, view);
            }
        });
    }

    public final void Y(Toolbar toolbar) {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.s(true);
        }
        androidx.appcompat.app.a supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.t(true);
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: zh.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.Z(this.a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public final void onBackPressed() {
        if (getSupportFragmentManager().x0() > 0) {
            getSupportFragmentManager().l1();
            return;
        }
        super/*androidx.activity.s*/.onBackPressed();
        u0 u0Var = this.c;
        if (u0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            u0Var = null;
        }
        View viewA = u0Var.b.a();
        if (viewA != null) {
            viewA.setVisibility(0);
        }
        u0Var.b.e();
        u0Var.f = 1;
    }

    @Override // androidx.fragment.app.FragmentManager.o
    public final void onBackStackChanged() {
        ScrollView scrollView = this.e;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView = null;
        }
        scrollView.scrollTo(0, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(@Nullable Bundle bundle) throws NoWhenBranchMatchedException {
        TraceMachine.startTracing("SettingsActivity");
        try {
            TraceMachine.enterMethod(this.g, "SettingsActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "SettingsActivity#onCreate", (ArrayList) null);
        }
        x0 x0Var = this.b;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        x0Var.getClass();
        Intrinsics.checkNotNullParameter(application, "application");
        o4 o4Var = new o4(application);
        Intrinsics.checkNotNullParameter(o4Var, "<set-?>");
        this.d = o4Var;
        cj.c cVar = e7.e;
        Application application2 = getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "application");
        u0 u0Var = e7.a.a(application2).b;
        Intrinsics.checkNotNullParameter(u0Var, "<set-?>");
        this.c = u0Var;
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        setContentView(o.i);
        View viewFindViewById = findViewById(n.Z);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.settings_scrollview)");
        this.e = (ScrollView) viewFindViewById;
        Toolbar toolbarFindViewById = findViewById(n.a0);
        setSupportActionBar(toolbarFindViewById);
        if (bundle == null) {
            getSupportFragmentManager().r().v(n.d, new h3()).m();
        }
        getSupportFragmentManager().m(this);
        Intrinsics.checkNotNullExpressionValue(toolbarFindViewById, "settingsToolbar");
        Y(toolbarFindViewById);
        X();
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        this.a = 0;
        u0 u0Var = this.c;
        o4 o4Var = null;
        if (u0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            u0Var = null;
        }
        s7 s7Var = u0Var.b;
        View viewFindViewById = s7Var.a().findViewById(n.W);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewA = s7Var.a();
        if (viewA != null) {
            viewA.setVisibility(8);
        }
        View viewFindViewById2 = u0Var.b.a().findViewById(n.W);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        u0Var.f = 2;
        o4 o4Var2 = this.d;
        if (o4Var2 != null) {
            o4Var = o4Var2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
        }
        if (o4Var.b.b(dj.c.CLIENT_MODE_ACTIVATION_STATE, false)) {
            return;
        }
        finish();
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
