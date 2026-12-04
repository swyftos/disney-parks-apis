package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityUserAgreementAndCommercialItemsBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class L0 extends ViewDataBinding {
    public final TextView A;
    public final View B;
    public final TextView C;
    public final TextView D;
    public final OlcToolbar E;
    public final ConstraintLayout w;
    public final Guideline x;
    public final Guideline y;
    public final View z;

    protected L0(Object obj, View view, int i, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, View view2, TextView textView, View view3, TextView textView2, TextView textView3, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = guideline;
        this.y = guideline2;
        this.z = view2;
        this.A = textView;
        this.B = view3;
        this.C = textView2;
        this.D = textView3;
        this.E = olcToolbar;
    }
}
