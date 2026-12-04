package p073x7;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: LayoutContentConflictBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B6 extends ViewDataBinding {
    public final View A;
    public final TextView B;
    public final TextView C;
    public final View D;
    public final BoldTimeTextView E;
    public final TextView F;
    public final View G;
    public final FacilityIconView w;
    public final TextView x;
    public final TextView y;
    public final LinearLayout z;

    protected B6(Object obj, View view, int i, FacilityIconView facilityIconView, TextView textView, TextView textView2, LinearLayout linearLayout, View view2, TextView textView3, TextView textView4, View view3, BoldTimeTextView boldTimeTextView, TextView textView5, View view4) {
        super(obj, view, i);
        this.w = facilityIconView;
        this.x = textView;
        this.y = textView2;
        this.z = linearLayout;
        this.A = view2;
        this.B = textView3;
        this.C = textView4;
        this.D = view3;
        this.E = boldTimeTextView;
        this.F = textView5;
        this.G = view4;
    }
}
