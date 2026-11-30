package com.cyberfend.cyfsecurity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import xr0.d0;
import xr0.f0;
import xr0.s0;

/* JADX INFO: loaded from: classes32.dex */
@Instrumented
public class CCADialogActivity extends androidx.appcompat.app.d implements TraceFieldInterface {
    private TextView a;
    private TextView b;
    private Button c;
    private CircleProgressBar d;
    private d0.a e = new com.cyberfend.cyfsecurity.a(this);
    public Trace f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d0.k().i();
        }
    }

    public void onBackPressed() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("CCADialogActivity");
        try {
            TraceMachine.enterMethod(this.f, "CCADialogActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CCADialogActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        try {
            setContentView(h.activity_ccadialog);
            setFinishOnTouchOutside(false);
            this.d = (CircleProgressBar) findViewById(g.dialogActivity_dialog_progressBar);
            String stringExtra = getIntent().getStringExtra(s0.b("b^Y/akUOO"));
            String stringExtra2 = getIntent().getStringExtra(s0.b("b^Y/xgRPKNM"));
            String stringExtra3 = getIntent().getStringExtra(s0.b("b^Y/vcO@OE\be[YXDm"));
            TextView textView = (TextView) findViewById(g.dialogActivity_dialog_title);
            this.a = textView;
            textView.setText(stringExtra);
            TextView textView2 = (TextView) findViewById(g.dialogActivity_dialog_message);
            this.b = textView2;
            textView2.setText(stringExtra2);
            Button button = (Button) findViewById(g.dialogActivity_dialog_button);
            this.c = button;
            button.setText(stringExtra3);
            this.c.setOnClickListener(new a());
            int intExtra = getIntent().getIntExtra(s0.b("uu}bP\"bLFFZ"), androidx.core.content.a.getColor(this, f.akamaiCCAcolorPrimary));
            this.c.setTextColor(intExtra);
            this.d.setProgressBarColor(intExtra);
            d0.k().l(this.e);
        } catch (Exception e) {
            f0.b(e);
        }
        TraceMachine.exitMethod();
    }

    protected void onDestroy() {
        super.onDestroy();
        try {
            this.e = null;
            d0.k().j();
        } catch (Exception e) {
            f0.b(e);
        }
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
