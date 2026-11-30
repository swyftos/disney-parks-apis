package com.threatmetrix.TrustDefenderMobile;

import android.content.Context;
import android.os.AsyncTask;
import android.webkit.WebView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class SingletonWebView {
    private static volatile WebView s_webView;
    private static final Lock s_lock = new ReentrantLock();
    private static Context m_context = null;
    private static final String TAG = SingletonWebView.class.getName();

    /* JADX INFO: renamed from: com.threatmetrix.TrustDefenderMobile.SingletonWebView$1, reason: invalid class name */
    @Instrumented
    static class AnonymousClass1 extends AsyncTask implements TraceFieldInterface {
        public Trace _nr_trace;
        private WebView m_webview;

        AnonymousClass1() {
        }

        private void onPostExecute$a83c79c() {
            this.m_webview.removeAllViews();
            this.m_webview.destroy();
        }

        public void _nr_setTrace(Trace trace) {
            try {
                this._nr_trace = trace;
            } catch (Exception unused) {
            }
        }

        @Override // android.os.AsyncTask
        protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "SingletonWebView$1#doInBackground", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "SingletonWebView$1#doInBackground", (ArrayList) null);
            }
            this.m_webview = ((WebView[]) objArr)[0];
            TraceMachine.exitMethod();
            return null;
        }

        @Override // android.os.AsyncTask
        protected final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "SingletonWebView$1#onPostExecute", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "SingletonWebView$1#onPostExecute", (ArrayList) null);
            }
            this.m_webview.removeAllViews();
            this.m_webview.destroy();
            TraceMachine.exitMethod();
        }

        private Void doInBackground(WebView... webViewArr) {
            this.m_webview = webViewArr[0];
            return null;
        }
    }

    private SingletonWebView() {
    }

    public static void clearWebView() {
        try {
            s_lock.lock();
            if (s_webView != null) {
                AsyncTaskInstrumentation.execute(new AnonymousClass1(), new WebView[]{s_webView});
            }
            s_webView = null;
        } finally {
            s_lock.unlock();
        }
    }

    public static WebView getInstance(Context context) {
        Context context2 = m_context;
        if (context2 != null && context2 != context) {
            LogInstrumentation.e(TAG, "Mismatched context: Only application context should be used, and it should always be consistent between calls");
            return null;
        }
        if (s_webView == null) {
            try {
                s_lock.lock();
                if (s_webView == null) {
                    s_webView = new WebView(context);
                    m_context = context;
                }
            } finally {
                s_lock.unlock();
            }
        }
        return s_webView;
    }

    public static boolean hasWebView() {
        try {
            s_lock.lock();
            return s_webView != null;
        } finally {
            s_lock.unlock();
        }
    }
}
