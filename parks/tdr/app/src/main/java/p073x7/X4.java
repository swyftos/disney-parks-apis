package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentEntryRequestPreConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class X4 extends ViewDataBinding {
    public final ImageView A;
    public final RadioGroup B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final OlcToolbar G;
    public final Group w;
    public final TextView x;
    public final ImageView y;
    public final TextView z;

    protected X4(Object obj, View view, int i, Group group, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, RadioGroup radioGroup, TextView textView3, TextView textView4, TextView textView5, TextView textView6, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = group;
        this.x = textView;
        this.y = imageView;
        this.z = textView2;
        this.A = imageView2;
        this.B = radioGroup;
        this.C = textView3;
        this.D = textView4;
        this.E = textView5;
        this.F = textView6;
        this.G = olcToolbar;
    }

    public static X4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static X4 E(LayoutInflater layoutInflater, Object obj) {
        return (X4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_pre_confirm, (ViewGroup) null, false, obj);
    }
}
