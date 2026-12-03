package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogOlcScrollableBlurBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1967b4 extends ViewDataBinding {
    public final TextView A;
    public final NestedScrollView B;
    public final Space C;
    public final TextView D;
    public final Barrier w;
    public final LinearLayout x;
    public final ImageButton y;
    public final RealtimeBlurView z;

    protected AbstractC1967b4(Object obj, View view, int i, Barrier barrier, LinearLayout linearLayout, ImageButton imageButton, RealtimeBlurView realtimeBlurView, TextView textView, NestedScrollView nestedScrollView, Space space, TextView textView2) {
        super(obj, view, i);
        this.w = barrier;
        this.x = linearLayout;
        this.y = imageButton;
        this.z = realtimeBlurView;
        this.A = textView;
        this.B = nestedScrollView;
        this.C = space;
        this.D = textView2;
    }

    public static AbstractC1967b4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC1967b4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC1967b4) ViewDataBinding.q(layoutInflater, R$layout.dialog_olc_scrollable_blur, (ViewGroup) null, false, obj);
    }
}
