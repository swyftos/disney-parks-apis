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
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;

/* JADX INFO: renamed from: t7.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFacilitySelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5018n5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final SwipeRefreshLayout f53792A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ContentFacilityView f53793B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f53794C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final LinearLayout f53795D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final OlcToolbar f53796E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final LinearLayout f53797F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final LinearLayout f53798G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final TextView f53799H;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f53800w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f53801x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53802y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53803z;

    protected AbstractC5018n5(Object obj, View view, int i10, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, SwipeRefreshLayout swipeRefreshLayout, ContentFacilityView contentFacilityView, TextView textView3, LinearLayout linearLayout3, OlcToolbar olcToolbar, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView4) {
        super(obj, view, i10);
        this.f53800w = linearLayout;
        this.f53801x = linearLayout2;
        this.f53802y = textView;
        this.f53803z = textView2;
        this.f53792A = swipeRefreshLayout;
        this.f53793B = contentFacilityView;
        this.f53794C = textView3;
        this.f53795D = linearLayout3;
        this.f53796E = olcToolbar;
        this.f53797F = linearLayout4;
        this.f53798G = linearLayout5;
        this.f53799H = textView4;
    }

    public static AbstractC5018n5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5018n5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5018n5) ViewDataBinding.q(layoutInflater, R$layout.fragment_facility_select, null, false, obj);
    }
}
