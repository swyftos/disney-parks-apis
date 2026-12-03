package p073x7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Z0 extends ViewDataBinding {
    public final NestedScrollView A;
    public final OlcToolbar B;
    public final TextView w;
    public final ImageView x;
    public final ImageView y;
    public final TextView z;

    protected Z0(Object obj, View view, int i, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, NestedScrollView nestedScrollView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = textView;
        this.x = imageView;
        this.y = imageView2;
        this.z = textView2;
        this.A = nestedScrollView;
        this.B = olcToolbar;
    }

    public static Z0 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static Z0 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (Z0) ViewDataBinding.q(layoutInflater, R$layout.bottom_sheet_route_step_detail, viewGroup, z, obj);
    }
}
