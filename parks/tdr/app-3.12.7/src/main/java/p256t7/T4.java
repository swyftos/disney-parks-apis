package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;

/* JADX INFO: compiled from: FragmentEntryRequestDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class T4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final LinearLayout f52857A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LinearLayout f52858B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final LinearLayout f52859C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final LinearLayout f52860D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f52861E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f52862F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final LinearLayout f52863G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final LinearLayout f52864H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextView f52865I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final TextView f52866J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final TextView f52867K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final FacilityDetailTopView f52868L;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageButton f52869w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Button f52870x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Space f52871y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ScrollView f52872z;

    protected T4(Object obj, View view, int i10, ImageButton imageButton, Button button, Space space, ScrollView scrollView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView3, TextView textView4, TextView textView5, FacilityDetailTopView facilityDetailTopView) {
        super(obj, view, i10);
        this.f52869w = imageButton;
        this.f52870x = button;
        this.f52871y = space;
        this.f52872z = scrollView;
        this.f52857A = linearLayout;
        this.f52858B = linearLayout2;
        this.f52859C = linearLayout3;
        this.f52860D = linearLayout4;
        this.f52861E = textView;
        this.f52862F = textView2;
        this.f52863G = linearLayout5;
        this.f52864H = linearLayout6;
        this.f52865I = textView3;
        this.f52866J = textView4;
        this.f52867K = textView5;
        this.f52868L = facilityDetailTopView;
    }

    public static T4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static T4 E(LayoutInflater layoutInflater, Object obj) {
        return (T4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_detail, null, false, obj);
    }
}
