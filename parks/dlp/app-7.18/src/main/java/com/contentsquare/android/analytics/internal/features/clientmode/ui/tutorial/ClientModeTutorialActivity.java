package com.contentsquare.android.analytics.internal.features.clientmode.ui.tutorial;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import ch.qos.logback.core.CoreConstants;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.contentsquare.android.R;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.internal.features.initialize.CsApplicationModule;
import com.contentsquare.android.sdk.C0186g1;
import com.contentsquare.android.sdk.C0228k3;
import com.contentsquare.android.sdk.C0285q0;
import com.contentsquare.android.sdk.K0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/tutorial/ClientModeTutorialActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0})
public final class ClientModeTutorialActivity extends AppCompatActivity {
    public static final /* synthetic */ int d = 0;
    public C0228k3 a;
    public C0285q0 b;

    @NotNull
    public final C0186g1 c = new C0186g1();

    public static final void a(ClientModeTutorialActivity clientModeTutorialActivity, View view) {
        Intrinsics.checkNotNullParameter(clientModeTutorialActivity, "this$0");
        clientModeTutorialActivity.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InstrumentationCallbacks.dispatchTouchEventCalled(this, motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        C0186g1 c0186g1 = this.c;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        if (c0186g1.a(applicationContext)) {
            a();
            return;
        }
        int i3 = R.string.contentsquare_draw_over_app_permission_msg;
        Intrinsics.checkNotNullParameter(this, CoreConstants.CONTEXT_SCOPE_VALUE);
        Toast.makeText((Context) this, i3, 0).show();
        C0228k3 c0228k3 = this.a;
        if (c0228k3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            c0228k3 = null;
        }
        CsApplicationModule.getInstance(c0228k3.a).getSdkManager().a();
        c0228k3.a.stopService(new Intent(c0228k3.a, (Class<?>) OverlayService.class));
        c0228k3.f = 2;
        finish();
    }

    @Deprecated(message = "Deprecated in Java")
    public final void onBackPressed() {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration configuration) {
        InstrumentationCallbacks.onConfigurationChangedCalled(this, configuration);
        super.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(@Nullable Bundle bundle) {
        InstrumentationCallbacks.onCreateCalled(this, bundle);
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        Logger logger = K0.e;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        C0228k3 c0228k3 = K0.a.a(application).b;
        Intrinsics.checkNotNullParameter(c0228k3, "<set-?>");
        this.a = c0228k3;
        Application application2 = getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "application");
        C0285q0 c0285q0 = new C0285q0(application2);
        Intrinsics.checkNotNullParameter(c0285q0, "<set-?>");
        this.b = c0285q0;
        setContentView(R.layout.contentsquare_activity_client_mode_tutorial);
        InstrumentationCallbacks.setOnClickListenerCalled(findViewById(R.id.ok_button), new View.OnClickListener() { // from class: com.contentsquare.android.analytics.internal.features.clientmode.ui.tutorial.ClientModeTutorialActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClientModeTutorialActivity.a(this.f$0, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        InstrumentationCallbacks.onDestroyCalled(this);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        InstrumentationCallbacks.onPauseCalled((Activity) this);
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestart() {
        InstrumentationCallbacks.onRestartCalled(this);
        super/*android.app.Activity*/.onRestart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        InstrumentationCallbacks.onResumeCalled((Activity) this);
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        InstrumentationCallbacks.onStartCalled((Activity) this);
        super.onStart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        InstrumentationCallbacks.onStopCalled((Activity) this);
        super.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        C0285q0 c0285q0 = this.b;
        C0285q0 c0285q1 = null;
        if (c0285q0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientModeTutorialViewModel");
            c0285q0 = null;
        }
        c0285q0.a.putBoolean(PreferencesKey.CLIENT_MODE_TUTORIAL, false);
        C0228k3 c0228k3 = this.a;
        if (c0228k3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            c0228k3 = null;
        }
        if (!c0228k3.a()) {
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), 2084);
            return;
        }
        C0285q0 c0285q2 = this.b;
        if (c0285q2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientModeTutorialViewModel");
            c0285q2 = null;
        }
        c0285q2.a.putBoolean(PreferencesKey.CLIENT_MODE_ACTIVATION_STATE, true);
        C0285q0 c0285q3 = this.b;
        if (c0285q3 != null) {
            c0285q1 = c0285q3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("clientModeTutorialViewModel");
        }
        c0285q1.a.putBoolean(PreferencesKey.LOCAL_LOG_VISUALIZER_MODE, true);
        finish();
    }
}
