package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: BottomSheetRouteStepDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Z0 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final NestedScrollView f53084A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f53085B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f53086w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f53087x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f53088y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53089z;

    protected Z0(Object obj, View view, int i10, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, NestedScrollView nestedScrollView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53086w = textView;
        this.f53087x = imageView;
        this.f53088y = imageView2;
        this.f53089z = textView2;
        this.f53084A = nestedScrollView;
        this.f53085B = olcToolbar;
    }

    public static Z0 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static Z0 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Z0) ViewDataBinding.q(layoutInflater, R$layout.bottom_sheet_route_step_detail, viewGroup, z10, obj);
    }
}
