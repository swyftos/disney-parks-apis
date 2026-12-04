package p073x7;

import android.view.View;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView;

/* JADX INFO: compiled from: ActivityMobileOrderWebViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class V extends ViewDataBinding {
    public final I6 w;
    public final ProgressBar x;
    public final OlcToolbar y;
    public final MobileOrderWebView z;

    protected V(Object obj, View view, int i, I6 i9, ProgressBar progressBar, OlcToolbar olcToolbar, MobileOrderWebView mobileOrderWebView) {
        super(obj, view, i);
        this.w = i9;
        this.x = progressBar;
        this.y = olcToolbar;
        this.z = mobileOrderWebView;
    }
}
