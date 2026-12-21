package apptentive.com.android.feedback.link.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import apptentive.com.android.feedback.link.R;
import apptentive.com.android.ui.HideSoftKeyboardKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.google.android.material.appbar.MaterialToolbar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.WebViewInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigateTolinkActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fH\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/link/view/NavigateTolinkActivity;", "Lapptentive/com/android/feedback/link/view/BaseNavigateToLinkActivity;", "()V", "fileChooserLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "uploadMessage", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "webView", "Landroid/webkit/WebView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onSaveInstanceState", "outState", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class NavigateTolinkActivity extends BaseNavigateToLinkActivity {
    private ActivityResultLauncher<Intent> fileChooserLauncher;
    private ValueCallback<Uri[]> uploadMessage;
    private WebView webView;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.ui.ApptentiveViewModelActivity, apptentive.com.android.ui.ApptentiveActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_navigate_to_link);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: apptentive.com.android.feedback.link.view.NavigateTolinkActivity$$ExternalSyntheticLambda0
            public final void onActivityResult(Object obj) {
                NavigateTolinkActivity.onCreate$lambda$0(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…dMessage = null\n        }");
        this.fileChooserLauncher = activityResultLauncherRegisterForActivityResult;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        final MaterialToolbar materialToolbarFindViewById = findViewById(R.id.apptentive_top_app_bar);
        materialToolbarFindViewById.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.link.view.NavigateTolinkActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigateTolinkActivity.onCreate$lambda$1(this.f$0, view);
            }
        });
        View viewFindViewById = findViewById(R.id.apptentive_webview_navigate_to_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<WebView>(R.…webview_navigate_to_link)");
        WebView webView = (WebView) viewFindViewById;
        this.webView = webView;
        WebView webView2 = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        WebSettings settings = webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "webView.settings");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSafeBrowsingEnabled(true);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView3 = null;
        }
        webView3.setWebChromeClient(new WebChromeClient() { // from class: apptentive.com.android.feedback.link.view.NavigateTolinkActivity.onCreate.3
            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView4, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                if (NavigateTolinkActivity.this.uploadMessage != null) {
                    ValueCallback valueCallback = NavigateTolinkActivity.this.uploadMessage;
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                    NavigateTolinkActivity.this.uploadMessage = null;
                }
                Log.i(LogTags.INSTANCE.getSURVEY(), "Detected file upload using alchemer survey");
                NavigateTolinkActivity.this.uploadMessage = filePathCallback;
                Intent intentCreateIntent = fileChooserParams != null ? fileChooserParams.createIntent() : null;
                try {
                    ActivityResultLauncher activityResultLauncher = NavigateTolinkActivity.this.fileChooserLauncher;
                    if (activityResultLauncher == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fileChooserLauncher");
                        activityResultLauncher = null;
                    }
                    activityResultLauncher.launch(intentCreateIntent);
                    return true;
                } catch (Exception e) {
                    Log.e(LogTags.INSTANCE.getSURVEY(), "Error launching file chooser", e);
                    NavigateTolinkActivity.this.uploadMessage = null;
                    return false;
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                if (title != null) {
                    materialToolbarFindViewById.setTitle(title);
                }
            }
        });
        String stringExtra = getIntent().getStringExtra("linkUrl");
        if (savedInstanceState != null) {
            WebView webView4 = this.webView;
            if (webView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            } else {
                webView2 = webView4;
            }
            webView2.restoreState(savedInstanceState);
            return;
        }
        if (stringExtra != null) {
            WebView webView5 = this.webView;
            if (webView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            } else {
                webView2 = webView5;
            }
            if (webView2 == null) {
                webView2.loadUrl(stringExtra);
            } else {
                WebViewInstrumentation.loadUrl(webView2, stringExtra);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(NavigateTolinkActivity navigateTolinkActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(navigateTolinkActivity, "this$0");
        ValueCallback<Uri[]> valueCallback = navigateTolinkActivity.uploadMessage;
        if (valueCallback == null) {
            return;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(activityResult.getResultCode(), activityResult.getData()));
        }
        navigateTolinkActivity.uploadMessage = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$1(NavigateTolinkActivity navigateTolinkActivity, View view) {
        Intrinsics.checkNotNullParameter(navigateTolinkActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        HideSoftKeyboardKt.hideSoftKeyboard(view);
        navigateTolinkActivity.finish();
    }

    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.saveState(outState);
    }

    protected void onDestroy() {
        super.onDestroy();
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.clearHistory();
        webView.clearCache(true);
        webView.onPause();
        webView.removeAllViews();
        webView.destroy();
    }
}
