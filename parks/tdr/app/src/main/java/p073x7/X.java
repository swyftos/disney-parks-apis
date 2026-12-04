package p073x7;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;

/* JADX INFO: compiled from: ActivityNewsDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class X extends ViewDataBinding {
    public final ProgressBar A;
    public final TextView B;
    public final TextView C;
    public final OlcToolbar D;
    public final ConstraintLayout w;
    public final OlcWebViewErrorView x;
    public final NestedScrollView y;
    public final LinearLayout z;

    protected X(Object obj, View view, int i, ConstraintLayout constraintLayout, OlcWebViewErrorView olcWebViewErrorView, NestedScrollView nestedScrollView, LinearLayout linearLayout, ProgressBar progressBar, TextView textView, TextView textView2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = olcWebViewErrorView;
        this.y = nestedScrollView;
        this.z = linearLayout;
        this.A = progressBar;
        this.B = textView;
        this.C = textView2;
        this.D = olcToolbar;
    }
}
