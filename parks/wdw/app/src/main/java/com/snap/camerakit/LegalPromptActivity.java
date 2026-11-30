package com.snap.camerakit;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.snap.camerakit.LegalPromptActivity;
import com.snap.camerakit.internal.fu0;
import com.snap.camerakit.internal.o5;
import com.snap.camerakit.internal.r90;
import com.snap.camerakit.internal.vc0;
import java.util.ArrayList;
import kotlin.Metadata;
import wl0.m;
import wl0.n;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/LegalPromptActivity;", "Landroid/app/Activity;", "<init>", "()V", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class LegalPromptActivity extends Activity implements TraceFieldInterface {
    public static final /* synthetic */ int c = 0;
    public o5 a;
    public Trace b;

    public static final void a(LegalPromptActivity legalPromptActivity, o5 o5Var, View view) {
        vc0.j(legalPromptActivity, "this$0");
        vc0.j(o5Var, "$promptInput");
        String str = (String) o5Var.a;
        Intent intent = new Intent("com.snap.camerakit.legal.prompt.DONE");
        intent.setPackage(legalPromptActivity.getPackageName());
        intent.putExtra("prompt_id", str);
        intent.putExtra("prompt_result", 1);
        legalPromptActivity.sendBroadcast(intent);
        legalPromptActivity.finish();
    }

    public static final void c(LegalPromptActivity legalPromptActivity, o5 o5Var, View view) {
        vc0.j(legalPromptActivity, "this$0");
        vc0.j(o5Var, "$promptInput");
        String str = (String) o5Var.a;
        Intent intent = new Intent("com.snap.camerakit.legal.prompt.DONE");
        intent.setPackage(legalPromptActivity.getPackageName());
        intent.putExtra("prompt_id", str);
        intent.putExtra("prompt_result", 0);
        legalPromptActivity.sendBroadcast(intent);
        legalPromptActivity.finish();
    }

    public final void b(final o5 o5Var) {
        TextView textView = (TextView) findViewById(m.legal_prompt_summary);
        textView.setText(v4.b.a((String) o5Var.b, 63));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        findViewById(m.legal_prompt_accept).setOnClickListener(new View.OnClickListener() { // from class: wl0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LegalPromptActivity.a(this.a, o5Var, view);
            }
        });
        findViewById(m.legal_prompt_close).setOnClickListener(new View.OnClickListener() { // from class: wl0.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LegalPromptActivity.c(this.a, o5Var, view);
            }
        });
        if (((String) o5Var.c).length() <= 0) {
            findViewById(m.legal_prompt_ghostface).setVisibility(0);
            findViewById(m.legal_prompt_title).setVisibility(8);
        } else {
            findViewById(m.legal_prompt_ghostface).setVisibility(8);
            TextView textView2 = (TextView) findViewById(m.legal_prompt_title);
            textView2.setVisibility(0);
            textView2.setText((String) o5Var.c);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        o5 o5Var = this.a;
        if (o5Var == null) {
            vc0.h("promptInput");
            throw null;
        }
        String str = (String) o5Var.a;
        Intent intent = new Intent("com.snap.camerakit.legal.prompt.DONE");
        intent.setPackage(getPackageName());
        intent.putExtra("prompt_id", str);
        intent.putExtra("prompt_result", 0);
        sendBroadcast(intent);
        finish();
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("LegalPromptActivity");
        try {
            TraceMachine.enterMethod(this.b, "LegalPromptActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "LegalPromptActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        r90 r90Var = fu0.a;
        r90Var.a("LegalPromptActivity", "onCreate", new Object[0]);
        if (bundle != null && getLastNonConfigurationInstance() == null) {
            r90Var.a("LegalPromptActivity", "Detected restore after process death, finishing due to initiator not available to listen for the broadcast results", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        Intent intent = getIntent();
        vc0.i(intent, "intent");
        String stringExtra = intent.getStringExtra("prompt_id");
        if (stringExtra == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing [prompt_id] extra in the intent");
            TraceMachine.exitMethod();
            throw illegalStateException;
        }
        String stringExtra2 = intent.getStringExtra("prompt_message");
        if (stringExtra2 == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing [prompt_message] extra in the intent");
            TraceMachine.exitMethod();
            throw illegalStateException2;
        }
        String stringExtra3 = intent.getStringExtra("prompt_title");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.a = new o5(stringExtra, stringExtra2, stringExtra3);
        setContentView(n.camera_kit_legal_prompt_layout);
        o5 o5Var = this.a;
        if (o5Var != null) {
            b(o5Var);
            TraceMachine.exitMethod();
        } else {
            vc0.h("promptInput");
            TraceMachine.exitMethod();
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        fu0.a.a("LegalPromptActivity", "onDestroy", new Object[0]);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        vc0.j(intent, "intent");
        super.onNewIntent(intent);
        r90 r90Var = fu0.a;
        r90Var.a("LegalPromptActivity", "onNewIntent", new Object[0]);
        String stringExtra = intent.getStringExtra("prompt_id");
        if (stringExtra == null) {
            throw new IllegalStateException("Missing [prompt_id] extra in the intent");
        }
        String stringExtra2 = intent.getStringExtra("prompt_message");
        if (stringExtra2 == null) {
            throw new IllegalStateException("Missing [prompt_message] extra in the intent");
        }
        String stringExtra3 = intent.getStringExtra("prompt_title");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        o5 o5Var = new o5(stringExtra, stringExtra2, stringExtra3);
        o5 o5Var2 = this.a;
        if (o5Var2 == null) {
            vc0.h("promptInput");
            throw null;
        }
        if (o5Var.equals(o5Var2)) {
            return;
        }
        StringBuilder sb = new StringBuilder("Received a prompt input:\n\t");
        sb.append(o5Var);
        sb.append("\ndifferent from the current prompt input:\n\t[");
        o5 o5Var3 = this.a;
        if (o5Var3 == null) {
            vc0.h("promptInput");
            throw null;
        }
        sb.append(o5Var3);
        sb.append(']');
        r90Var.a("LegalPromptActivity", sb.toString(), new Object[0]);
        this.a = o5Var;
        b(o5Var);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        fu0.a.a("LegalPromptActivity", "onRetainNonConfigurationInstance", new Object[0]);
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
