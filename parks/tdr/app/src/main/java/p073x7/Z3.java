package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: DialogOlcRealtimeBlurBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Z3 extends ViewDataBinding {
    public final TextView A;
    public final Space B;
    public final TextView C;
    public final Barrier w;
    public final LinearLayout x;
    public final ImageButton y;
    public final RealtimeBlurView z;

    protected Z3(Object obj, View view, int i, Barrier barrier, LinearLayout linearLayout, ImageButton imageButton, RealtimeBlurView realtimeBlurView, TextView textView, Space space, TextView textView2) {
        super(obj, view, i);
        this.w = barrier;
        this.x = linearLayout;
        this.y = imageButton;
        this.z = realtimeBlurView;
        this.A = textView;
        this.B = space;
        this.C = textView2;
    }

    public static Z3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static Z3 E(LayoutInflater layoutInflater, Object obj) {
        return (Z3) ViewDataBinding.q(layoutInflater, R$layout.dialog_olc_realtime_blur, (ViewGroup) null, false, obj);
    }
}
