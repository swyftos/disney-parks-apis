package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCreditInfoInputScreenBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2072n1 extends ViewDataBinding {
    public final ConstraintLayout A;
    public final OlcEditTextView B;
    public final TextView C;
    public final Button D;
    public final OlcEditTextView E;
    public final TextView F;
    public final OlcToolbar G;
    public final ClearEditTextView w;
    public final TextView x;
    public final ClearEditTextView y;
    public final TextView z;

    protected AbstractC2072n1(Object obj, View view, int i, ClearEditTextView clearEditTextView, TextView textView, ClearEditTextView clearEditTextView2, TextView textView2, ConstraintLayout constraintLayout, OlcEditTextView olcEditTextView, TextView textView3, Button button, OlcEditTextView olcEditTextView2, TextView textView4, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = clearEditTextView;
        this.x = textView;
        this.y = clearEditTextView2;
        this.z = textView2;
        this.A = constraintLayout;
        this.B = olcEditTextView;
        this.C = textView3;
        this.D = button;
        this.E = olcEditTextView2;
        this.F = textView4;
        this.G = olcToolbar;
    }
}
