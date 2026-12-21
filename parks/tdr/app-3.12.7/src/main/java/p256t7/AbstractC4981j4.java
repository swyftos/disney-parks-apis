package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotPhotoConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4981j4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ImageView f53539A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53540B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f53541w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RealtimeBlurView f53542x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53543y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Button f53544z;

    protected AbstractC4981j4(Object obj, View view, int i10, Button button, RealtimeBlurView realtimeBlurView, TextView textView, Button button2, ImageView imageView, TextView textView2) {
        super(obj, view, i10);
        this.f53541w = button;
        this.f53542x = realtimeBlurView;
        this.f53543y = textView;
        this.f53544z = button2;
        this.f53539A = imageView;
        this.f53540B = textView2;
    }

    public static AbstractC4981j4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4981j4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4981j4) ViewDataBinding.q(layoutInflater, R$layout.dialog_ride_shot_photo_confirm, null, false, obj);
    }
}
