package p073x7;

import android.view.View;
import android.webkit.WebView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;

/* JADX INFO: renamed from: x7.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInGuideBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1983d2 extends ViewDataBinding {
    public final OlcWebViewErrorView w;
    public final WebView x;

    protected AbstractC1983d2(Object obj, View view, int i, OlcWebViewErrorView olcWebViewErrorView, WebView webView) {
        super(obj, view, i);
        this.w = olcWebViewErrorView;
        this.x = webView;
    }
}
