package p256t7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final NestedScrollView f52016A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52017B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f52018C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final OlcToolbar f52019D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final View f52020w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final OlcWebViewErrorView f52021x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LinearLayout f52022y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ProgressBar f52023z;

    protected D5(Object obj, View view, int i10, View view2, OlcWebViewErrorView olcWebViewErrorView, LinearLayout linearLayout, ProgressBar progressBar, NestedScrollView nestedScrollView, TextView textView, TextView textView2, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52020w = view2;
        this.f52021x = olcWebViewErrorView;
        this.f52022y = linearLayout;
        this.f52023z = progressBar;
        this.f52016A = nestedScrollView;
        this.f52017B = textView;
        this.f52018C = textView2;
        this.f52019D = olcToolbar;
    }

    public static D5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static D5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (D5) ViewDataBinding.q(layoutInflater, R$layout.fragment_online_check_in_notice, viewGroup, z10, obj);
    }
}
