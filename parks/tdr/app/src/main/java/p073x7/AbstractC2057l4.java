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

/* JADX INFO: renamed from: x7.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotPhotoConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2057l4 extends ViewDataBinding {
    public final ImageView A;
    public final TextView B;
    public final Button w;
    public final RealtimeBlurView x;
    public final TextView y;
    public final Button z;

    protected AbstractC2057l4(Object obj, View view, int i, Button button, RealtimeBlurView realtimeBlurView, TextView textView, Button button2, ImageView imageView, TextView textView2) {
        super(obj, view, i);
        this.w = button;
        this.x = realtimeBlurView;
        this.y = textView;
        this.z = button2;
        this.A = imageView;
        this.B = textView2;
    }

    public static AbstractC2057l4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2057l4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2057l4) ViewDataBinding.q(layoutInflater, R$layout.dialog_ride_shot_photo_confirm, (ViewGroup) null, false, obj);
    }
}
