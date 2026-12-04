package p073x7;

import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityWebViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class P0 extends ViewDataBinding {
    public final RelativeLayout w;
    public final ProgressBar x;
    public final OlcToolbar y;
    public final WebView z;

    protected P0(Object obj, View view, int i, RelativeLayout relativeLayout, ProgressBar progressBar, OlcToolbar olcToolbar, WebView webView) {
        super(obj, view, i);
        this.w = relativeLayout;
        this.x = progressBar;
        this.y = olcToolbar;
        this.z = webView;
    }
}
