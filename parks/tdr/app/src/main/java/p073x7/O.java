package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityMessageDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class O extends ViewDataBinding {
    public final NestedScrollView A;
    public final TextView B;
    public final TextView C;
    public final OlcToolbar D;
    public final View w;
    public final ConstraintLayout x;
    public final Button y;
    public final TextView z;

    protected O(Object obj, View view, int i, View view2, ConstraintLayout constraintLayout, Button button, TextView textView, NestedScrollView nestedScrollView, TextView textView2, TextView textView3, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = view2;
        this.x = constraintLayout;
        this.y = button;
        this.z = textView;
        this.A = nestedScrollView;
        this.B = textView2;
        this.C = textView3;
        this.D = olcToolbar;
    }
}
