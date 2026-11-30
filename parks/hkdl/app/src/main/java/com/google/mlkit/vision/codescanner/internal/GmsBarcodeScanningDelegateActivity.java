package com.google.mlkit.vision.codescanner.internal;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.s;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.internal.mlkit_code_scanner.zzoz;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import g.a;
import h.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public class GmsBarcodeScanningDelegateActivity extends s implements TraceFieldInterface {
    public Trace a;

    /* JADX WARN: Multi-variable type inference failed */
    protected final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("GmsBarcodeScanningDelegateActivity");
        try {
            TraceMachine.enterMethod(this.a, "GmsBarcodeScanningDelegateActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GmsBarcodeScanningDelegateActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        Intent action = new Intent().setPackage("com.google.android.gms").setAction("com.google.android.gms.mlkit.ACTION_SCAN_BARCODE");
        ApplicationInfo applicationInfo = getApplicationInfo();
        int i = applicationInfo.labelRes;
        registerForActivityResult(new i(), new a() { // from class: pd0.f
            public final void a(Object obj) {
                TraceFieldInterface traceFieldInterface = this.a;
                ActivityResult activityResult = (ActivityResult) obj;
                Intent intentA = activityResult.a();
                if (activityResult.b() == -1 && intentA != null && intentA.hasExtra("extra_barcode_result")) {
                    e.d(new ld0.a(new a(SafeParcelableSerializer.deserializeFromBytes((byte[]) Preconditions.checkNotNull(intentA.getByteArrayExtra("extra_barcode_result")), zzoz.CREATOR))), 0);
                } else {
                    e.d(null, intentA != null ? intentA.getIntExtra("extra_error_code", 13) : 13);
                }
                traceFieldInterface.finish();
            }
        }).a(action.putExtra("extra_calling_app_name", i != 0 ? getString(i) : getPackageManager().getApplicationLabel(applicationInfo).toString()).putExtra("extra_supported_formats", getIntent().getIntExtra("extra_supported_formats", 0)).putExtra("extra_allow_manual_input", getIntent().getBooleanExtra("extra_allow_manual_input", false)).putExtra("extra_enable_auto_zoom", getIntent().getBooleanExtra("extra_enable_auto_zoom", false)));
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*android.app.Activity*/.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super/*android.app.Activity*/.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
