package apptentive.com.android.feedback.link.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import apptentive.com.android.feedback.link.R;
import apptentive.com.android.ui.j;
import com.google.android.material.appbar.MaterialToolbar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import fb.d;
import fb.g;
import g.c;
import h.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/link/view/NavigateTolinkActivity;", "Lapptentive/com/android/feedback/link/view/BaseNavigateToLinkActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroy", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Landroid/view/View;", "root", "Landroid/view/View;", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "uploadMessage", "Landroid/webkit/ValueCallback;", "Lg/c;", "Landroid/content/Intent;", "fileChooserLauncher", "Lg/c;", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class NavigateTolinkActivity extends BaseNavigateToLinkActivity {
    private c<Intent> fileChooserLauncher;
    private View root;

    @Nullable
    private ValueCallback<Uri[]> uploadMessage;
    private WebView webView;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(NavigateTolinkActivity navigateTolinkActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(navigateTolinkActivity, "this$0");
        ValueCallback<Uri[]> valueCallback = navigateTolinkActivity.uploadMessage;
        if (valueCallback == null) {
            return;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(activityResult.b(), activityResult.a()));
        }
        navigateTolinkActivity.uploadMessage = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$1(NavigateTolinkActivity navigateTolinkActivity, View view) {
        Intrinsics.checkNotNullParameter(navigateTolinkActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        j.a(view);
        navigateTolinkActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.ui.h, apptentive.com.android.ui.b
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_navigate_to_link);
        View viewFindViewById = findViewById(R.id.navigate_to_link_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<View>(R.id.navigate_to_link_root)");
        this.root = viewFindViewById;
        c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new i(), new g.a() { // from class: apptentive.com.android.feedback.link.view.a
            public final void a(Object obj) {
                NavigateTolinkActivity.onCreate$lambda$0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResul…dMessage = null\n        }");
        this.fileChooserLauncher = cVarRegisterForActivityResult;
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.k();
        }
        final MaterialToolbar materialToolbarFindViewById = findViewById(R.id.apptentive_top_app_bar);
        materialToolbarFindViewById.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.link.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigateTolinkActivity.onCreate$lambda$1(this.a, view);
            }
        });
        View viewFindViewById2 = findViewById(R.id.apptentive_webview_navigate_to_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById<WebView>(R.…webview_navigate_to_link)");
        WebView webView = (WebView) viewFindViewById2;
        this.webView = webView;
        View view = null;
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
        int i = Build.VERSION.SDK_INT;
        settings.setSafeBrowsingEnabled(true);
        if (i < 30) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        WebView webView2 = this.webView;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView2 = null;
        }
        webView2.setWebChromeClient(new WebChromeClient() { // from class: apptentive.com.android.feedback.link.view.NavigateTolinkActivity.onCreate.3
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(@Nullable WebView view2, @Nullable String title) {
                super.onReceivedTitle(view2, title);
                if (title != null) {
                    materialToolbarFindViewById.setTitle(title);
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(@Nullable WebView webView3, @Nullable ValueCallback<Uri[]> filePathCallback, @Nullable WebChromeClient.FileChooserParams fileChooserParams) {
                if (NavigateTolinkActivity.this.uploadMessage != null) {
                    ValueCallback valueCallback = NavigateTolinkActivity.this.uploadMessage;
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                    NavigateTolinkActivity.this.uploadMessage = null;
                }
                d.h(g.a.B(), "Detected file upload using alchemer survey");
                NavigateTolinkActivity.this.uploadMessage = filePathCallback;
                Intent intentCreateIntent = fileChooserParams != null ? fileChooserParams.createIntent() : null;
                try {
                    c cVar = NavigateTolinkActivity.this.fileChooserLauncher;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fileChooserLauncher");
                        cVar = null;
                    }
                    cVar.a(intentCreateIntent);
                    return true;
                } catch (Exception e) {
                    d.e(g.a.B(), "Error launching file chooser", e);
                    NavigateTolinkActivity.this.uploadMessage = null;
                    return false;
                }
            }
        });
        String stringExtra = getIntent().getStringExtra("linkUrl");
        if (savedInstanceState != null) {
            WebView webView3 = this.webView;
            if (webView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView3 = null;
            }
            webView3.restoreState(savedInstanceState);
        } else if (stringExtra != null) {
            WebView webView4 = this.webView;
            if (webView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView4 = null;
            }
            WebViewInstrumentationCallbacks.loadUrlCalled(webView4);
            webView4.loadUrl(stringExtra);
        }
        View view2 = this.root;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            view = view2;
        }
        applyWindowInsets(view);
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

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*androidx.activity.s*/.onSaveInstanceState(outState);
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.saveState(outState);
    }
}
