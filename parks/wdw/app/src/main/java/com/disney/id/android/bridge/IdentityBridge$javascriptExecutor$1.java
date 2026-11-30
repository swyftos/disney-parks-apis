package com.disney.id.android.bridge;

import android.webkit.WebView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/disney/id/android/bridge/IdentityBridge$javascriptExecutor$1", "Lcom/disney/id/android/bridge/JavascriptExecutor;", "executeJavascript", C4Constants.LogDomain.DEFAULT, "js", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class IdentityBridge$javascriptExecutor$1 implements JavascriptExecutor {
    final /* synthetic */ IdentityBridge this$0;

    IdentityBridge$javascriptExecutor$1(IdentityBridge identityBridge) {
        this.this$0 = identityBridge;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeJavascript$lambda$0(IdentityBridge identityBridge, String str) {
        WebView webView = identityBridge.webView;
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl("javascript:" + str);
    }

    @Override // com.disney.id.android.bridge.JavascriptExecutor
    public void executeJavascript(final String js) {
        Intrinsics.checkNotNullParameter(js, "js");
        Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), IdentityBridge.TAG, "SDK -> UI // executeJavascript\n" + js, null, null, 12, null);
        WebView webView = this.this$0.webView;
        final IdentityBridge identityBridge = this.this$0;
        webView.post(new Runnable() { // from class: com.disney.id.android.bridge.a
            @Override // java.lang.Runnable
            public final void run() {
                IdentityBridge$javascriptExecutor$1.executeJavascript$lambda$0(identityBridge, js);
            }
        });
    }
}
