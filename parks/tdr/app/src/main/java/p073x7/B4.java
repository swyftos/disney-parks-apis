package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentAuthorizeWebViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B4 extends ViewDataBinding {
    public final ProgressBar w;
    public final OlcToolbar x;
    public final WebView y;

    protected B4(Object obj, View view, int i, ProgressBar progressBar, OlcToolbar olcToolbar, WebView webView) {
        super(obj, view, i);
        this.w = progressBar;
        this.x = olcToolbar;
        this.y = webView;
    }

    public static B4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static B4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (B4) ViewDataBinding.q(layoutInflater, R$layout.fragment_authorize_web_view, viewGroup, z, obj);
    }
}
