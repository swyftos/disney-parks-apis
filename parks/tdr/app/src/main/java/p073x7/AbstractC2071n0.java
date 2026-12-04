package p073x7;

import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoTutorialBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2071n0 extends ViewDataBinding {
    public final WebView A;
    public final TextView w;
    public final ConstraintLayout x;
    public final I6 y;
    public final OlcToolbar z;

    protected AbstractC2071n0(Object obj, View view, int i, TextView textView, ConstraintLayout constraintLayout, I6 i9, OlcToolbar olcToolbar, WebView webView) {
        super(obj, view, i);
        this.w = textView;
        this.x = constraintLayout;
        this.y = i9;
        this.z = olcToolbar;
        this.A = webView;
    }
}
