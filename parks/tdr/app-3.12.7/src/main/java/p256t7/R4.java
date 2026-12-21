package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentEntryRequestConflictBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class R4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final LinearLayout f52778A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final View f52779B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f52780C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f52781D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final FacilityIconView f52782E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f52783F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final View f52784G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final OlcToolbar f52785H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final View f52786I;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Barrier f52787w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52788x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52789y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final BoldTimeTextView f52790z;

    protected R4(Object obj, View view, int i10, Barrier barrier, TextView textView, TextView textView2, BoldTimeTextView boldTimeTextView, LinearLayout linearLayout, View view2, TextView textView3, TextView textView4, FacilityIconView facilityIconView, TextView textView5, View view3, OlcToolbar olcToolbar, View view4) {
        super(obj, view, i10);
        this.f52787w = barrier;
        this.f52788x = textView;
        this.f52789y = textView2;
        this.f52790z = boldTimeTextView;
        this.f52778A = linearLayout;
        this.f52779B = view2;
        this.f52780C = textView3;
        this.f52781D = textView4;
        this.f52782E = facilityIconView;
        this.f52783F = textView5;
        this.f52784G = view3;
        this.f52785H = olcToolbar;
        this.f52786I = view4;
    }

    public static R4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static R4 E(LayoutInflater layoutInflater, Object obj) {
        return (R4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_conflict, null, false, obj);
    }
}
