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

/* JADX INFO: renamed from: t7.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotAutoPhotoConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4963h4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ImageView f53462A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53463B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RealtimeBlurView f53464w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Button f53465x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Button f53466y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53467z;

    protected AbstractC4963h4(Object obj, View view, int i10, RealtimeBlurView realtimeBlurView, Button button, Button button2, TextView textView, ImageView imageView, TextView textView2) {
        super(obj, view, i10);
        this.f53464w = realtimeBlurView;
        this.f53465x = button;
        this.f53466y = button2;
        this.f53467z = textView;
        this.f53462A = imageView;
        this.f53463B = textView2;
    }

    public static AbstractC4963h4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4963h4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4963h4) ViewDataBinding.q(layoutInflater, R$layout.dialog_ride_shot_auto_photo_confirm, null, false, obj);
    }
}
