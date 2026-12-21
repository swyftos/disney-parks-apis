package com.contentsquare.android.analytics.internal.features.deeplink;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.tutorial.ClientModeTutorialActivity;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.internal.features.initialize.CsRuntimeModule;
import com.contentsquare.android.sdk.C0361y0;
import com.contentsquare.android.sdk.Z5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/deeplink/DeepLinkActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/contentsquare/android/analytics/internal/features/deeplink/a$a;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0})
public final class DeepLinkActivity extends AppCompatActivity implements a.InterfaceC0026a {

    @NotNull
    public final Logger a = new Logger(null, 1, null);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.contentsquare.android.analytics.internal.features.deeplink.a.InterfaceC0026a
    public final void a() {
        startActivity(new Intent((Context) this, (Class<?>) ClientModeTutorialActivity.class));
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
        Logger logger = Z5.a;
        if (CsRuntimeModule.getInstance() != null) {
            CoreModule.Companion companion = CoreModule.INSTANCE;
            Application application = getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "application");
            CoreModule coreModuleSafeInstance = companion.safeInstance(application);
            a aVar = new a(this, this, coreModuleSafeInstance.getConfiguration(), new C0361y0(coreModuleSafeInstance.getPreferencesStore()));
            Intent intent = getIntent();
            String action = intent.getAction();
            Uri data = intent.getData();
            if (action != null && data != null) {
                aVar.a(data);
            }
        } else {
            this.a.p("In-app features could not be enabled because start() was not called.");
        }
        finish();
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
