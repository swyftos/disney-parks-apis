package com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.contentsquare.android.R;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.internal.features.initialize.CsApplicationModule;
import com.contentsquare.android.sdk.C0228k3;
import com.contentsquare.android.sdk.K0;
import com.contentsquare.android.sdk.W0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/deactivationdialog/DeactivationActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0})
public final class DeactivationActivity extends AppCompatActivity {
    public C0228k3 a;
    public W0 b;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(DeactivationActivity deactivationActivity, View view) {
        Intrinsics.checkNotNullParameter(deactivationActivity, "this$0");
        W0 w0 = deactivationActivity.b;
        C0228k3 c0228k3 = null;
        if (w0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deactivationViewModel");
            w0 = null;
        }
        PreferencesStore preferencesStore = w0.a;
        preferencesStore.putBoolean(PreferencesKey.CLIENT_MODE_ACTIVATION_STATE, false);
        preferencesStore.putBoolean(PreferencesKey.LOCAL_LOG_VISUALIZER_MODE, false);
        preferencesStore.putBoolean(PreferencesKey.DEVELOPER_MODE_ACTIVATION_STATE, false);
        preferencesStore.putBoolean(PreferencesKey.LOCAL_SESSION_REPLAY_MODE, false);
        preferencesStore.putBoolean(PreferencesKey.VERBOSE_LOG, false);
        preferencesStore.putInt(PreferencesKey.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0);
        preferencesStore.putBoolean(PreferencesKey.CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, false);
        preferencesStore.putBoolean(PreferencesKey.DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED, false);
        C0228k3 c0228k4 = deactivationActivity.a;
        if (c0228k4 != null) {
            c0228k3 = c0228k4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
        }
        CsApplicationModule.getInstance(c0228k3.a).getSdkManager().a();
        c0228k3.a.stopService(new Intent(c0228k3.a, (Class<?>) OverlayService.class));
        c0228k3.f = 2;
        deactivationActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(DeactivationActivity deactivationActivity, View view) {
        Intrinsics.checkNotNullParameter(deactivationActivity, "this$0");
        deactivationActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InstrumentationCallbacks.dispatchTouchEventCalled(this, motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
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
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        W0 w0 = new W0(application);
        Intrinsics.checkNotNullParameter(w0, "<set-?>");
        this.b = w0;
        Logger logger = K0.e;
        Application application2 = getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "application");
        C0228k3 c0228k3 = K0.a.a(application2).b;
        Intrinsics.checkNotNullParameter(c0228k3, "<set-?>");
        this.a = c0228k3;
        setContentView(R.layout.contentsquare_client_mode_deactivation);
        InstrumentationCallbacks.setOnClickListenerCalled(findViewById(R.id.deactivation_window_disable_button), new View.OnClickListener() { // from class: com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog.DeactivationActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeactivationActivity.a(this.f$0, view);
            }
        });
        InstrumentationCallbacks.setOnClickListenerCalled(findViewById(R.id.deactivation_window_cancel_button), new View.OnClickListener() { // from class: com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog.DeactivationActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeactivationActivity.b(this.f$0, view);
            }
        });
        setFinishOnTouchOutside(false);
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
}
