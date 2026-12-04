package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogSeatSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2075n4 extends ViewDataBinding {
    public final LinearLayout w;
    public final ImageButton x;
    public final RealtimeBlurView y;
    public final TextView z;

    protected AbstractC2075n4(Object obj, View view, int i, LinearLayout linearLayout, ImageButton imageButton, RealtimeBlurView realtimeBlurView, TextView textView) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = imageButton;
        this.y = realtimeBlurView;
        this.z = textView;
    }

    public static AbstractC2075n4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2075n4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2075n4) ViewDataBinding.q(layoutInflater, R$layout.dialog_seat_select, (ViewGroup) null, false, obj);
    }
}
