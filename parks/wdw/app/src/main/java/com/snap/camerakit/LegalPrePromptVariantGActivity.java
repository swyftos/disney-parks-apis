package com.snap.camerakit;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.snap.camerakit.LegalPrePromptVariantGActivity;
import com.snap.camerakit.internal.fu0;
import com.snap.camerakit.internal.r90;
import com.snap.camerakit.internal.vc0;
import java.util.ArrayList;
import kotlin.Metadata;
import wl0.m;
import wl0.n;
import wl0.p;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/LegalPrePromptVariantGActivity;", "Landroid/app/Activity;", "<init>", "()V", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class LegalPrePromptVariantGActivity extends Activity implements TraceFieldInterface {
    public static final /* synthetic */ int c = 0;
    public int a;
    public Trace b;

    public static final void b(LegalPrePromptVariantGActivity legalPrePromptVariantGActivity, View view) {
        vc0.j(legalPrePromptVariantGActivity, "this$0");
        Intent intent = new Intent("com.snap.camerakit.legal.coppa.pre.prompt.DONE");
        intent.putExtra("pre_prompt_variant_g_result", 1);
        legalPrePromptVariantGActivity.sendBroadcast(intent);
        legalPrePromptVariantGActivity.finish();
    }

    public static final void c(LegalPrePromptVariantGActivity legalPrePromptVariantGActivity, View view) {
        vc0.j(legalPrePromptVariantGActivity, "this$0");
        Intent intent = new Intent("com.snap.camerakit.legal.coppa.pre.prompt.DONE");
        intent.putExtra("pre_prompt_variant_g_result", 0);
        legalPrePromptVariantGActivity.sendBroadcast(intent);
        legalPrePromptVariantGActivity.finish();
    }

    public static final void d(LegalPrePromptVariantGActivity legalPrePromptVariantGActivity, View view) {
        vc0.j(legalPrePromptVariantGActivity, "this$0");
        Intent intent = new Intent(legalPrePromptVariantGActivity.getIntent());
        intent.putExtra("prePromptState", 1);
        legalPrePromptVariantGActivity.startActivity(intent);
    }

    public static final void e(LegalPrePromptVariantGActivity legalPrePromptVariantGActivity, View view) {
        vc0.j(legalPrePromptVariantGActivity, "this$0");
        Intent intent = new Intent("com.snap.camerakit.legal.coppa.pre.prompt.DONE");
        intent.putExtra("pre_prompt_variant_g_result", 1);
        legalPrePromptVariantGActivity.sendBroadcast(intent);
        legalPrePromptVariantGActivity.finish();
    }

    public static final void f(LegalPrePromptVariantGActivity legalPrePromptVariantGActivity, View view) {
        vc0.j(legalPrePromptVariantGActivity, "this$0");
        Intent intent = new Intent(legalPrePromptVariantGActivity.getIntent());
        intent.putExtra("prePromptState", 0);
        legalPrePromptVariantGActivity.startActivity(intent);
    }

    public final void a(int i) {
        if (i == 0) {
            ((TextView) findViewById(m.legal_pre_prompt_variant_g_title)).setText(getString(p.camera_kit_pre_prompt_variant_g_adult_or_child));
            Button button = (Button) findViewById(m.legal_pre_prompt_variant_g_accept);
            button.setText(getString(p.camera_kit_pre_prompt_variant_g_adult));
            button.setOnClickListener(new View.OnClickListener() { // from class: wl0.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LegalPrePromptVariantGActivity.b(this.a, view);
                }
            });
            ((Button) findViewById(m.legal_pre_prompt_variant_g_negative)).setVisibility(8);
            Button button2 = (Button) findViewById(m.legal_pre_prompt_variant_g_neutral);
            button2.setVisibility(0);
            button2.setOnClickListener(new View.OnClickListener() { // from class: wl0.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LegalPrePromptVariantGActivity.d(this.a, view);
                }
            });
        } else if (i == 1) {
            ((TextView) findViewById(m.legal_pre_prompt_variant_g_title)).setText(getString(p.camera_kit_pre_prompt_variant_g_find_your_parent));
            Button button3 = (Button) findViewById(m.legal_pre_prompt_variant_g_accept);
            button3.setText(getString(p.camera_kit_pre_prompt_variant_g_i_am_guardian));
            button3.setOnClickListener(new View.OnClickListener() { // from class: wl0.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LegalPrePromptVariantGActivity.e(this.a, view);
                }
            });
            ((Button) findViewById(m.legal_pre_prompt_variant_g_neutral)).setVisibility(8);
            Button button4 = (Button) findViewById(m.legal_pre_prompt_variant_g_negative);
            button4.setVisibility(0);
            button4.setOnClickListener(new View.OnClickListener() { // from class: wl0.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LegalPrePromptVariantGActivity.f(this.a, view);
                }
            });
        }
        findViewById(m.legal_prompt_close).setOnClickListener(new View.OnClickListener() { // from class: wl0.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LegalPrePromptVariantGActivity.c(this.a, view);
            }
        });
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        Intent intent = new Intent("com.snap.camerakit.legal.coppa.pre.prompt.DONE");
        intent.putExtra("pre_prompt_variant_g_result", 0);
        sendBroadcast(intent);
        finish();
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("LegalPrePromptVariantGActivity");
        try {
            TraceMachine.enterMethod(this.b, "LegalPrePromptVariantGActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "LegalPrePromptVariantGActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        r90 r90Var = fu0.a;
        r90Var.a("LegalPrePromptVariantGActivity", "onCreate", new Object[0]);
        if (bundle != null && getLastNonConfigurationInstance() == null) {
            r90Var.a("LegalPrePromptVariantGActivity", "Detected restore after process death, finishing due to initiator not available to listen for the broadcast results", new Object[0]);
            finish();
            TraceMachine.exitMethod();
        } else {
            this.a = getIntent().getIntExtra("prePromptState", 0);
            setContentView(n.camera_kit_legal_pre_prompt_variant_g_layout);
            a(this.a);
            TraceMachine.exitMethod();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        fu0.a.a("LegalPrePromptVariantGActivity", "onDestroy", new Object[0]);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        vc0.j(intent, "intent");
        super.onNewIntent(intent);
        fu0.a.a("LegalPrePromptVariantGActivity", "onNewIntent", new Object[0]);
        int intExtra = intent.getIntExtra("prePromptState", 0);
        if (intExtra != this.a) {
            this.a = intExtra;
            a(intExtra);
        }
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        fu0.a.a("LegalPrePromptVariantGActivity", "onRetainNonConfigurationInstance", new Object[0]);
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
