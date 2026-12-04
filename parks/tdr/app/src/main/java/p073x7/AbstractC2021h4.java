package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotAutoLinkConfirmationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2021h4 extends ViewDataBinding {
    public final Button A;
    public final TextView B;
    public final Button w;
    public final Button x;
    public final RealtimeBlurView y;
    public final TextView z;

    protected AbstractC2021h4(Object obj, View view, int i, Button button, Button button2, RealtimeBlurView realtimeBlurView, TextView textView, Button button3, TextView textView2) {
        super(obj, view, i);
        this.w = button;
        this.x = button2;
        this.y = realtimeBlurView;
        this.z = textView;
        this.A = button3;
        this.B = textView2;
    }

    public static AbstractC2021h4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2021h4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2021h4) ViewDataBinding.q(layoutInflater, R$layout.dialog_ride_shot_auto_link_confirmation, (ViewGroup) null, false, obj);
    }
}
