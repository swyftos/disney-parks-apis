package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.media3.ui.PlayerView;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverPalpaloozaBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2128t4 extends ViewDataBinding {
    public final ConstraintLayout A;
    public final TextView B;
    public final Guideline C;
    public final Guideline D;
    public final View E;
    public final TextView F;
    public final PlayerView G;
    public final TextView w;
    public final CardView x;
    public final ImageView y;
    public final RealtimeBlurView z;

    protected AbstractC2128t4(Object obj, View view, int i, TextView textView, CardView cardView, ImageView imageView, RealtimeBlurView realtimeBlurView, ConstraintLayout constraintLayout, TextView textView2, Guideline guideline, Guideline guideline2, View view2, TextView textView3, PlayerView playerView) {
        super(obj, view, i);
        this.w = textView;
        this.x = cardView;
        this.y = imageView;
        this.z = realtimeBlurView;
        this.A = constraintLayout;
        this.B = textView2;
        this.C = guideline;
        this.D = guideline2;
        this.E = view2;
        this.F = textView3;
        this.G = playerView;
    }

    public static AbstractC2128t4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2128t4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2128t4) ViewDataBinding.q(layoutInflater, R$layout.dialog_take_over_palpalooza, (ViewGroup) null, false, obj);
    }
}
