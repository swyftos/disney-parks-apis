package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPurchaseHistoryBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2124t0 extends ViewDataBinding {
    public final View A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final OlcToolbar E;
    public final ConstraintLayout w;
    public final View x;
    public final TextView y;
    public final View z;

    protected AbstractC2124t0(Object obj, View view, int i, ConstraintLayout constraintLayout, View view2, TextView textView, View view3, View view4, TextView textView2, TextView textView3, TextView textView4, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = view2;
        this.y = textView;
        this.z = view3;
        this.A = view4;
        this.B = textView2;
        this.C = textView3;
        this.D = textView4;
        this.E = olcToolbar;
    }
}
