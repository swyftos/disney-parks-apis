package p256t7;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView;

/* JADX INFO: compiled from: ActivityTpsWebViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class F0 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RelativeLayout f52069w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ProgressBar f52070x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final OlcToolbar f52071y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TpsWebView f52072z;

    protected F0(Object obj, View view, int i10, RelativeLayout relativeLayout, ProgressBar progressBar, OlcToolbar olcToolbar, TpsWebView tpsWebView) {
        super(obj, view, i10);
        this.f52069w = relativeLayout;
        this.f52070x = progressBar;
        this.f52071y = olcToolbar;
        this.f52072z = tpsWebView;
    }
}
