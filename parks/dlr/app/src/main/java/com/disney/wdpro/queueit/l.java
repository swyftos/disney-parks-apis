package com.disney.wdpro.queueit;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.provider.Settings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Instrumented
public class l {
    private Context _context;
    private final QueueItEngineOptions _options;
    private final m _queueListener;
    private final com.disney.wdpro.queueit.c _stateBroadcaster;
    private int _delayInterval = 0;
    private final BroadcastReceiver _queuePassedBroadcastReceiver = new b();
    private final BroadcastReceiver _queueErrorBroadcastReceiver = new c();
    private final BroadcastReceiver _queueUrlChangedBroadcastReceiver = new d();
    private final BroadcastReceiver _queueUserExitedBroadcastReceiver = new e();
    private final BroadcastReceiver _webViewClosedBroadcastReceiver = new f();
    private final BroadcastReceiver _webViewOnSessionRestartReceiver = new g();
    private final BroadcastReceiver _queueActivityClosedBroadcastReceiver = new h();

    class a implements Runnable {
        final /* synthetic */ o val$queueTryPassResult;
        final /* synthetic */ String val$webViewUserAgent;

        a(o oVar, String str) {
            this.val$queueTryPassResult = oVar;
            this.val$webViewUserAgent = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.z(this.val$queueTryPassResult.b(), this.val$queueTryPassResult.d(), this.val$webViewUserAgent);
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this.t(intent.getStringExtra("queue-it-token"));
        }
    }

    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this._queueListener.onError(com.disney.wdpro.queueit.a.SSL_ERROR, intent.getStringExtra("error-message"));
        }
    }

    class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this.u(intent.getExtras().getString("url"));
        }
    }

    class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this.w();
        }
    }

    class f extends BroadcastReceiver {
        f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this.x();
        }
    }

    class g extends BroadcastReceiver {
        g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this.s();
        }
    }

    class h extends BroadcastReceiver {
        h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this.r();
            l.this._stateBroadcaster.h(l.this._queuePassedBroadcastReceiver, l.this._queueUrlChangedBroadcastReceiver, l.this._queueActivityClosedBroadcastReceiver, l.this._queueUserExitedBroadcastReceiver, l.this._queueErrorBroadcastReceiver, l.this._webViewClosedBroadcastReceiver, l.this._webViewOnSessionRestartReceiver);
        }
    }

    public l(Activity activity, m mVar, QueueItEngineOptions queueItEngineOptions) {
        queueItEngineOptions = queueItEngineOptions == null ? QueueItEngineOptions.a() : queueItEngineOptions;
        v.b(activity);
        this._context = activity;
        this._queueListener = mVar;
        this._stateBroadcaster = new w(activity);
        this._options = queueItEngineOptions;
    }

    private String q() {
        return Settings.Secure.getString(this._context.getContentResolver(), "android_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this._queueListener.onQueueActivityClosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this._queueListener.onSessionRestart(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str) {
        this._queueListener.onQueuePassed(new n(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(String str) {
        this._queueListener.onQueueUrlChanged(str);
    }

    private void v() {
        this._queueListener.onQueueViewWillOpen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        this._queueListener.onUserExited();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        this._queueListener.onWebViewClosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(String str, String str2, String str3) {
        this._stateBroadcaster.b(this._queuePassedBroadcastReceiver, this._queueUrlChangedBroadcastReceiver, this._queueActivityClosedBroadcastReceiver, this._queueUserExitedBroadcastReceiver, this._queueErrorBroadcastReceiver, this._webViewClosedBroadcastReceiver, this._webViewOnSessionRestartReceiver);
        Intent intent = new Intent(this._context, (Class<?>) QueueActivity.class);
        intent.putExtra("queueUrl", str);
        intent.putExtra("targetUrl", str2);
        intent.putExtra("webViewUserAgent", str3);
        intent.putExtra("userId", q());
        intent.putExtra("options", this._options);
        this._context.startActivity(intent);
    }

    public void y(o oVar, String str) {
        if (oVar == null) {
            LogInstrumentation.e("QueueITWaitingRoomView", "queuePassedInfo parameter is empty");
        } else {
            v();
            new Handler().postDelayed(new a(oVar, str), this._delayInterval);
        }
    }
}
