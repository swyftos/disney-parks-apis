package p073x7;

import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: renamed from: x7.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivitySpotlightDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2178z0 extends ViewDataBinding {
    public final ImageView w;
    public final ConstraintLayout x;
    public final TextView y;
    public final WebView z;

    protected AbstractC2178z0(Object obj, View view, int i, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, WebView webView) {
        super(obj, view, i);
        this.w = imageView;
        this.x = constraintLayout;
        this.y = textView;
        this.z = webView;
    }
}
