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

/* JADX INFO: renamed from: x7.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectChildSeatBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2041j6 extends ViewDataBinding {
    public final TextView A;
    public final ImageView B;
    public final RadioGroup C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final OlcToolbar G;
    public final Group w;
    public final TextView x;
    public final TextView y;
    public final ImageView z;

    protected AbstractC2041j6(Object obj, View view, int i, Group group, TextView textView, TextView textView2, ImageView imageView, TextView textView3, ImageView imageView2, RadioGroup radioGroup, TextView textView4, TextView textView5, TextView textView6, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = group;
        this.x = textView;
        this.y = textView2;
        this.z = imageView;
        this.A = textView3;
        this.B = imageView2;
        this.C = radioGroup;
        this.D = textView4;
        this.E = textView5;
        this.F = textView6;
        this.G = olcToolbar;
    }

    public static AbstractC2041j6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2041j6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2041j6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_select_child_seat, (ViewGroup) null, false, obj);
    }
}
