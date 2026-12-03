package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.CircleProgressView;

/* JADX INFO: renamed from: x7.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPhotoDownloadBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2003f4 extends ViewDataBinding {
    public final FrameLayout A;
    public final TextView B;
    public final Button w;
    public final CircleProgressView x;
    public final RealtimeBlurView y;
    public final ImageView z;

    protected AbstractC2003f4(Object obj, View view, int i, Button button, CircleProgressView circleProgressView, RealtimeBlurView realtimeBlurView, ImageView imageView, FrameLayout frameLayout, TextView textView) {
        super(obj, view, i);
        this.w = button;
        this.x = circleProgressView;
        this.y = realtimeBlurView;
        this.z = imageView;
        this.A = frameLayout;
        this.B = textView;
    }

    public static AbstractC2003f4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2003f4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2003f4) ViewDataBinding.q(layoutInflater, R$layout.dialog_photo_download, (ViewGroup) null, false, obj);
    }
}
