package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2110r4 extends ViewDataBinding {
    public final Guideline A;
    public final Guideline B;
    public final ImageView C;
    public final ConstraintLayout D;
    public final TextView E;
    public final TextView w;
    public final ImageView x;
    public final RealtimeBlurView y;
    public final TextView z;

    protected AbstractC2110r4(Object obj, View view, int i, TextView textView, ImageView imageView, RealtimeBlurView realtimeBlurView, TextView textView2, Guideline guideline, Guideline guideline2, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView3) {
        super(obj, view, i);
        this.w = textView;
        this.x = imageView;
        this.y = realtimeBlurView;
        this.z = textView2;
        this.A = guideline;
        this.B = guideline2;
        this.C = imageView2;
        this.D = constraintLayout;
        this.E = textView3;
    }

    public static AbstractC2110r4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2110r4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2110r4) ViewDataBinding.q(layoutInflater, R$layout.dialog_take_over, (ViewGroup) null, false, obj);
    }
}
