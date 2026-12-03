package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotAutoPhotoConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2039j4 extends ViewDataBinding {
    public final ImageView A;
    public final TextView B;
    public final RealtimeBlurView w;
    public final Button x;
    public final Button y;
    public final TextView z;

    protected AbstractC2039j4(Object obj, View view, int i, RealtimeBlurView realtimeBlurView, Button button, Button button2, TextView textView, ImageView imageView, TextView textView2) {
        super(obj, view, i);
        this.w = realtimeBlurView;
        this.x = button;
        this.y = button2;
        this.z = textView;
        this.A = imageView;
        this.B = textView2;
    }

    public static AbstractC2039j4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2039j4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2039j4) ViewDataBinding.q(layoutInflater, R$layout.dialog_ride_shot_auto_photo_confirm, (ViewGroup) null, false, obj);
    }
}
