package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityOtherInformationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1999f0 extends ViewDataBinding {
    public final TextView A;
    public final Group B;
    public final TextView C;
    public final TextView D;
    public final OlcToolbar E;
    public final TextView w;
    public final ConstraintLayout x;
    public final TextView y;
    public final View z;

    protected AbstractC1999f0(Object obj, View view, int i, TextView textView, ConstraintLayout constraintLayout, TextView textView2, View view2, TextView textView3, Group group, TextView textView4, TextView textView5, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = textView;
        this.x = constraintLayout;
        this.y = textView2;
        this.z = view2;
        this.A = textView3;
        this.B = group;
        this.C = textView4;
        this.D = textView5;
        this.E = olcToolbar;
    }
}
