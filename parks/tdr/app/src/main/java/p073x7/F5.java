package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;

/* JADX INFO: compiled from: FragmentOnlineCheckInNoticeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class F5 extends ViewDataBinding {
    public final NestedScrollView A;
    public final TextView B;
    public final TextView C;
    public final OlcToolbar D;
    public final View w;
    public final OlcWebViewErrorView x;
    public final LinearLayout y;
    public final ProgressBar z;

    protected F5(Object obj, View view, int i, View view2, OlcWebViewErrorView olcWebViewErrorView, LinearLayout linearLayout, ProgressBar progressBar, NestedScrollView nestedScrollView, TextView textView, TextView textView2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = view2;
        this.x = olcWebViewErrorView;
        this.y = linearLayout;
        this.z = progressBar;
        this.A = nestedScrollView;
        this.B = textView;
        this.C = textView2;
        this.D = olcToolbar;
    }

    public static F5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static F5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (F5) ViewDataBinding.q(layoutInflater, R$layout.fragment_online_check_in_notice, viewGroup, z, obj);
    }
}
