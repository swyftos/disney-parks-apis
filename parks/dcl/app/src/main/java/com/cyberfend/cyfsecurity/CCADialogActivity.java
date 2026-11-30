package com.cyberfend.cyfsecurity;

import YU.Un;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class CCADialogActivity extends AppCompatActivity implements TraceFieldInterface {
    private Un.Fi FwhWKE = new Un.Fi() { // from class: com.cyberfend.cyfsecurity.CCADialogActivity.1
        @Override // YU.Un.Fi
        public void onFinished() {
            CCADialogActivity.this.XHdScM.progressFinished();
            CCADialogActivity.this.finish();
        }

        @Override // YU.Un.Fi
        public void updateCountdown(final float f) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.cyberfend.cyfsecurity.CCADialogActivity.1.1
                @Override // java.lang.Runnable
                public void run() {
                    CCADialogActivity.this.XHdScM.setProgress(f);
                }
            });
        }
    };
    private Button UkJOHn;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private CircleProgressBar XHdScM;
    public Trace _nr_trace;
    private TextView ijhFqi;
    private TextView xQYxnx;

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("CCADialogActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "CCADialogActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "CCADialogActivity#onCreate", null);
        }
        super.onCreate(bundle);
        setContentView(R$layout.activity_ccadialog);
        setFinishOnTouchOutside(false);
        this.XHdScM = (CircleProgressBar) findViewById(R$id.dialogActivity_dialog_progressBar);
        String stringExtra = getIntent().getStringExtra(CircleProgressBar.zw("ZF^/y@XGG"));
        String stringExtra2 = getIntent().getStringExtra(CircleProgressBar.zw("ZF^/`L_XCFE"));
        String stringExtra3 = getIntent().getStringExtra(CircleProgressBar.zw("ZF^/nHBHGM\u0000]sPVLD"));
        TextView textView = (TextView) findViewById(R$id.dialogActivity_dialog_title);
        this.ijhFqi = textView;
        textView.setText(stringExtra);
        TextView textView2 = (TextView) findViewById(R$id.dialogActivity_dialog_message);
        this.xQYxnx = textView2;
        textView2.setText(stringExtra2);
        Button button = (Button) findViewById(R$id.dialogActivity_dialog_button);
        this.UkJOHn = button;
        button.setText(stringExtra3);
        this.UkJOHn.setOnClickListener(new View.OnClickListener() { // from class: com.cyberfend.cyfsecurity.CCADialogActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Un.getInstance().ccaCancel();
            }
        });
        int intExtra = getIntent().getIntExtra(CircleProgressBar.zw("MmzbH\toDNNR"), getResources().getColor(R$color.akamaiCCAcolorPrimary));
        this.UkJOHn.setTextColor(intExtra);
        this.XHdScM.setProgressBarColor(intExtra);
        Un.getInstance().setCCAPresenterCallback(this.FwhWKE);
        TraceMachine.exitMethod();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
