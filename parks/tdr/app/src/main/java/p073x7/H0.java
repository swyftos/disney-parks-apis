package p073x7;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView;

/* JADX INFO: compiled from: ActivityTvc2WebViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class H0 extends ViewDataBinding {
    public final RelativeLayout w;
    public final ProgressBar x;
    public final OlcToolbar y;
    public final Tvc2WebView z;

    protected H0(Object obj, View view, int i, RelativeLayout relativeLayout, ProgressBar progressBar, OlcToolbar olcToolbar, Tvc2WebView tvc2WebView) {
        super(obj, view, i);
        this.w = relativeLayout;
        this.x = progressBar;
        this.y = olcToolbar;
        this.z = tvc2WebView;
    }
}
