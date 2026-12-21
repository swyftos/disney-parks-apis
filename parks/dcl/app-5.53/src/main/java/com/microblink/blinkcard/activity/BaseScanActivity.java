package com.microblink.blinkcard.activity;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import com.microblink.blinkcard.fragment.RecognizerRunnerFragment;
import com.microblink.blinkcard.fragment.overlay.ScanningOverlay;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import com.microblink.blinkcard.resources.Layouts;
import com.microblink.blinkcard.uisettings.BlinkCardUISettings;
import com.microblink.blinkcard.uisettings.UISettings;
import com.microblink.blinkcard.view.recognition.ScanResultListener;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
abstract class BaseScanActivity extends AppCompatActivity implements RecognizerRunnerFragment.ScanningOverlayBinder, TraceFieldInterface {
    protected UISettings IlIllIlIIl;
    protected ScanningOverlay IllIIIllII;
    public Trace _nr_trace;
    private Throwable llIIIlllll;
    protected RecognizerRunnerFragment llIIlIlIIl;

    /* JADX INFO: renamed from: com.microblink.blinkcard.activity.BaseScanActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] llIIlIlIIl;

        static {
            int[] iArr = new int[RecognitionSuccessType.values().length];
            llIIlIlIIl = iArr;
            try {
                iArr[RecognitionSuccessType.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                llIIlIlIIl[RecognitionSuccessType.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                llIIlIlIIl[RecognitionSuccessType.STAGE_SUCCESSFUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                llIIlIlIIl[RecognitionSuccessType.UNSUCCESSFUL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: line */
    public class ResultListener implements ScanResultListener {
        ResultListener() {
        }

        @Override // com.microblink.blinkcard.view.recognition.ScanResultListener
        public void onScanningDone(RecognitionSuccessType recognitionSuccessType) {
            BaseScanActivity.this.llIIlIlIIl(recognitionSuccessType);
        }

        @Override // com.microblink.blinkcard.view.recognition.ScanResultListener
        public void onUnrecoverableError(Throwable th) {
            BaseScanActivity.this.llIIIlllll = th;
        }
    }

    BaseScanActivity() {
    }

    protected abstract void IlIllIlIIl(Intent intent);

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // com.microblink.blinkcard.fragment.RecognizerRunnerFragment.ScanningOverlayBinder
    public ScanningOverlay getScanningOverlay() {
        return this.IllIIIllII;
    }

    protected abstract BlinkCardUISettings llIIlIlIIl(Intent intent);

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (this.llIIIlllll != null) {
            Intent intent = new Intent();
            intent.putExtra("com.microblink.blinkcard.scanexception", this.llIIIlllll);
            setResult(0, intent);
        } else {
            setResult(0);
        }
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BaseScanActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BaseScanActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "BaseScanActivity#onCreate", null);
        }
        BlinkCardUISettings blinkCardUISettingsLlIIlIlIIl = llIIlIlIIl(getIntent());
        this.IlIllIlIIl = blinkCardUISettingsLlIIlIlIIl;
        this.IllIIIllII = blinkCardUISettingsLlIIlIlIIl.createOverlayController((Activity) this, (ScanResultListener) new ResultListener());
        int activityTheme = this.IlIllIlIIl.getActivityTheme();
        if (activityTheme != 0) {
            setTheme(activityTheme);
        }
        llIIlIlIIl();
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        setContentView(Layouts.llIIlIlIIl);
        setVolumeControlStream(3);
        if (this.IlIllIlIIl.getUsingFlagSecure()) {
            getWindow().setFlags(8192, 8192);
        }
        findViewById(R.id.content).getRootView().setFilterTouchesWhenObscured(this.IlIllIlIIl.getFilterTouchesWhenObscured());
        if (bundle == null) {
            this.llIIlIlIIl = new RecognizerRunnerFragment();
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(com.microblink.blinkcard.library.R.id.recognizer_runner_view_container, this.llIIlIlIIl);
            fragmentTransactionBeginTransaction.commit();
        } else {
            this.llIIlIlIIl = (RecognizerRunnerFragment) getSupportFragmentManager().findFragmentById(com.microblink.blinkcard.library.R.id.recognizer_runner_view_container);
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    final void llIIlIlIIl() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true);
        if (typedValue.data == 0) {
            setTheme(com.microblink.blinkcard.library.R.style.MB_theme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void llIIlIlIIl(RecognitionSuccessType recognitionSuccessType) {
        this.llIIlIlIIl.getRecognizerRunnerView().pauseScanning();
        Intent intent = new Intent();
        int i = AnonymousClass1.llIIlIlIIl[recognitionSuccessType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            setResult(-1, intent);
        } else if (i == 4) {
            setResult(0);
        }
        IlIllIlIIl(intent);
        finish();
    }
}
