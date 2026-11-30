package com.snap.camerakit.diagnostics;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.snap.camerakit.internal.fu0;
import com.snap.camerakit.internal.r90;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/diagnostics/DiagnosticsExportActivity;", "Landroid/app/Activity;", "<init>", "()V", "com/snap/camerakit/internal/pr1", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class DiagnosticsExportActivity extends Activity implements TraceFieldInterface {
    public static final /* synthetic */ int b = 0;
    public Trace a;

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1 && i2 == -1) {
            Intent intent2 = new Intent("com.snap.camerakit.diagnostics.export.uri.RECEIVE");
            intent2.setPackage(getPackageName());
            intent2.setDataAndType(intent != null ? intent.getData() : null, intent != null ? intent.getType() : null);
            sendBroadcast(intent2);
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("DiagnosticsExportActivity");
        try {
            TraceMachine.enterMethod(this.a, "DiagnosticsExportActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DiagnosticsExportActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        r90 r90Var = fu0.a;
        r90Var.a("DiagnosticsRecordExportActivity", "onCreate", new Object[0]);
        if (bundle != null && getLastNonConfigurationInstance() == null) {
            r90Var.a("DiagnosticsRecordExportActivity", "Detected restore after process death, finishing due to initiator not available to listen for the broadcast results", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        String stringExtra = getIntent().getStringExtra("file_name");
        String stringExtra2 = getIntent().getStringExtra("mime_type");
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(stringExtra2);
        intent.putExtra("android.intent.extra.TITLE", stringExtra);
        startActivityForResult(intent, 1);
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        fu0.a.a("DiagnosticsRecordExportActivity", "onDestroy", new Object[0]);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        fu0.a.a("DiagnosticsRecordExportActivity", "onRetainNonConfigurationInstance", new Object[0]);
        return new Object();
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
}
