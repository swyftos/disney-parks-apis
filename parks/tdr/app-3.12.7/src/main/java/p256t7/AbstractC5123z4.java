package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAuthorizeWebViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5123z4 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ProgressBar f54424w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final OlcToolbar f54425x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final WebView f54426y;

    protected AbstractC5123z4(Object obj, View view, int i10, ProgressBar progressBar, OlcToolbar olcToolbar, WebView webView) {
        super(obj, view, i10);
        this.f54424w = progressBar;
        this.f54425x = olcToolbar;
        this.f54426y = webView;
    }

    public static AbstractC5123z4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5123z4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5123z4) ViewDataBinding.q(layoutInflater, R$layout.fragment_authorize_web_view, viewGroup, z10, obj);
    }
}
