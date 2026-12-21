package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectView;

/* JADX INFO: compiled from: FragmentEntryRequestSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class X4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final SwipeRefreshLayout f53028A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LinearLayout f53029B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final EntryRequestSelectView f53030C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f53031D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final OlcToolbar f53032E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final LinearLayout f53033F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final LinearLayout f53034G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final TextView f53035H;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f53036w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f53037x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53038y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53039z;

    protected X4(Object obj, View view, int i10, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, SwipeRefreshLayout swipeRefreshLayout, LinearLayout linearLayout3, EntryRequestSelectView entryRequestSelectView, TextView textView3, OlcToolbar olcToolbar, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView4) {
        super(obj, view, i10);
        this.f53036w = linearLayout;
        this.f53037x = linearLayout2;
        this.f53038y = textView;
        this.f53039z = textView2;
        this.f53028A = swipeRefreshLayout;
        this.f53029B = linearLayout3;
        this.f53030C = entryRequestSelectView;
        this.f53031D = textView3;
        this.f53032E = olcToolbar;
        this.f53033F = linearLayout4;
        this.f53034G = linearLayout5;
        this.f53035H = textView4;
    }

    public static X4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static X4 E(LayoutInflater layoutInflater, Object obj) {
        return (X4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_select, null, false, obj);
    }
}
