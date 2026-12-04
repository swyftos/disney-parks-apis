package p073x7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTwoButtonRadioGroup;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;

/* JADX INFO: compiled from: FragmentOrderConfirmationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class L5 extends ViewDataBinding {
    public final TextView A;
    public final OlcTwoButtonRadioGroup B;
    public final View C;
    public final FrameLayout D;
    public final PaymentOptionsRadioGroupView E;
    public final ScrollView F;
    public final TextView G;
    public final TextView H;
    public final OlcToolbar I;
    public final ConstraintLayout w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    protected L5(Object obj, View view, int i, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, OlcTwoButtonRadioGroup olcTwoButtonRadioGroup, View view2, FrameLayout frameLayout, PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, ScrollView scrollView, TextView textView5, TextView textView6, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
        this.B = olcTwoButtonRadioGroup;
        this.C = view2;
        this.D = frameLayout;
        this.E = paymentOptionsRadioGroupView;
        this.F = scrollView;
        this.G = textView5;
        this.H = textView6;
        this.I = olcToolbar;
    }
}
