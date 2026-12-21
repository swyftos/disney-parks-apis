package p256t7;

import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityWebViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class P0 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RelativeLayout f52623w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ProgressBar f52624x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final OlcToolbar f52625y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final WebView f52626z;

    protected P0(Object obj, View view, int i10, RelativeLayout relativeLayout, ProgressBar progressBar, OlcToolbar olcToolbar, WebView webView) {
        super(obj, view, i10);
        this.f52623w = relativeLayout;
        this.f52624x = progressBar;
        this.f52625y = olcToolbar;
        this.f52626z = webView;
    }
}
