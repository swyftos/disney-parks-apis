package com.disney.wdpro.mstemplate.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.databinding.ActivityWebviewBinding;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/WebViewActivity;", "Lcom/disney/wdpro/mstemplate/base/BaseActivity;", "Lcom/disney/wdpro/mstemplate/databinding/ActivityWebviewBinding;", "<init>", "()V", "mUrl", "", "initData", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initListener", "backPressed", "onDestroy", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebViewActivity extends BaseActivity<ActivityWebviewBinding> {
    private String mUrl = "";

    public static final /* synthetic */ ActivityWebviewBinding access$getMBinding(WebViewActivity webViewActivity) {
        return webViewActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$1(WebViewActivity webViewActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        webViewActivity.backPressed();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        if (((ActivityWebviewBinding) getMBinding()).webviewMain.canGoBack()) {
            ((ActivityWebviewBinding) getMBinding()).webviewMain.goBack();
        } else {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle savedInstanceState) {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("previewUrl")) == null) {
            return;
        }
        this.mUrl = stringExtra;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initListener() {
        super.initListener();
        ExtendedKt.clickWithTrigger$default(getMBinding().includeBaseTitle.icBaseBack, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.WebViewActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebViewActivity.initListener$lambda$1(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initView() {
        WebSettings settings = getMBinding().webviewMain.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setDomStorageEnabled(true);
        WebView webView = getMBinding().webviewMain;
        WebViewClient webViewClient = new WebViewClient();
        if (webView == null) {
            webView.setWebViewClient(webViewClient);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, webViewClient);
        }
        getMBinding().webviewMain.setWebChromeClient(new WebChromeClient() { // from class: com.disney.wdpro.mstemplate.ui.WebViewActivity.initView.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                WebViewActivity.access$getMBinding(WebViewActivity.this).progressBar.setProgress(newProgress);
                if (newProgress == 100) {
                    WebViewActivity.access$getMBinding(WebViewActivity.this).progressBar.setVisibility(8);
                } else {
                    WebViewActivity.access$getMBinding(WebViewActivity.this).progressBar.setVisibility(0);
                }
            }
        });
        WebView webView2 = getMBinding().webviewMain;
        String str = this.mUrl;
        JSHookAop.loadUrl(webView2, str);
        if (webView2 == null) {
            webView2.loadUrl(str);
        } else {
            NBSWebLoadInstrument.loadUrl((View) webView2, str);
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        getMBinding().webviewMain.destroy();
        super.onDestroy();
    }
}
